const { ImapFlow } = require('imapflow');
const { simpleParser } = require('mailparser');

async function getLatestResetPassword(email, appPassword, timeoutMs = 60000, pollIntervalMs = 3000) {
  const client = new ImapFlow({
    host: 'imap.gmail.com',
    port: 993,
    secure: true,
    auth: { user: email, pass: appPassword },
    logger: false,
  });

  const startTime = Date.now();
  let password = null;

  await client.connect();
  const lock = await client.getMailboxLock('INBOX');

  try {
    while (!password && (Date.now() - startTime) < timeoutMs) {
      const uids = await client.search({ seen: false, subject: 'Reset Password' }, { uid: true });

      if (uids && uids.length > 0) {
        const latestUid = uids[uids.length - 1];
        const message = await client.fetchOne(latestUid, { source: true });
        const parsed = await simpleParser(message.source);
        const bodyText = parsed.text || '';

        // Matches the code that follows "Your New Password" in the email body
        const match = bodyText.match(/Your New Password\s*[\r\n]+\s*([A-Za-z0-9]+)/i);
        if (match) {
          password = match[1];
          await client.messageFlagsAdd(latestUid, ['\\Seen'], { uid: true });
        }
      }

      if (!password) await new Promise((resolve) => setTimeout(resolve, pollIntervalMs));
    }
  } finally {
    lock.release();
    await client.logout();
  }

  if (!password) throw new Error(`Reset password email not received within ${timeoutMs}ms`);
  return password;
}

module.exports = { getLatestResetPassword };