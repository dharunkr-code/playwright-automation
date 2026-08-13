// fixtures/baseFixture.js
// =====================================================
// WHAT GOES HERE?
// Login setup before tests + cleanup after tests
//
// SELENIUM EQUIVALENT:
// @BeforeSuite → startSuiteRecording() → login()
// @AfterSuite  → stopSuiteRecording()  → driver.quit()
//
// WHY FIXTURE?
// In Playwright, 'fixtures' are how you share
// setup/teardown across all tests — like @BeforeSuite
// but more powerful and reusable!
// =====================================================

const { test: base, expect } = require('@playwright/test');
const { LoginPage }          = require('../Pages/LoginPage');
const { Common_Meth }        = require('../Pages/Common_Meth');
const testData               = require('../Resources/testData.json');

/**
 * SELENIUM  → public class Base { @BeforeSuite ... @AfterSuite }
 * PLAYWRIGHT→ base.extend({ ... }) — extends the default test
 *
 * Think of it like:
 * Every test that uses this fixture AUTOMATICALLY gets:
 *   - Page already opened
 *   - Already logged in
 *   - loginPage and comMeth objects ready to use
 */
const test = base.extend({

  // ── 'loginPage' fixture ────────────────────────────
  // This runs BEFORE every test that uses it
  // and AFTER every test (teardown)
  loginPage: async ({ page }, use) => {

    // ══════════════════════════════════════════════════
    // BEFORE TEST — Equivalent to @BeforeSuite
    // ══════════════════════════════════════════════════

    // SELENIUM → driver.get(ConfigReader.get("app.url"))
    // PLAYWRIGHT → await page.goto(url)
    await page.goto(testData.appUrl);
    console.log('✅ App URL opened successfully');

    // SELENIUM → login = new LoginScreen(driver)
    //            login.login(user, pass)
    // PLAYWRIGHT → loginPage = new LoginPage(page)
    //              await loginPage.login(user, pass)
    const loginPage = new LoginPage(page);
    await loginPage.login(testData.Admin1, testData.Password);
    console.log('✅ Login done successfully');

    // SELENIUM → Com_Meth.Toast(getSuccessToasticon(), "Login", "Login Successful")
    // PLAYWRIGHT → await comMeth.Toast(...)
    const comMeth = new Common_Meth(page);
    await comMeth.Toast(comMeth.getSuccessToasticon(), 'Login', 'Login Successful');

    // ── Hand over to the test ─────────────────────────
    // 'use(loginPage)' means:
    // "Give this loginPage object to the test that asked for it"
    // Everything ABOVE runs BEFORE the test
    // Everything BELOW runs AFTER the test
    await use(loginPage);

    // ══════════════════════════════════════════════════
    // AFTER TEST — Equivalent to @AfterSuite
    // ══════════════════════════════════════════════════

    // SELENIUM → driver.quit()
    // PLAYWRIGHT → No need! Playwright closes browser automatically
    //              after each test context
    console.log('✅ Test completed — browser will close automatically');

    // Note: Video saving also happens automatically
    // because we configured it in playwright.config.ts
    // No VideoRecorderUtility.stopRecording() needed!
  },

  // ── 'comMeth' fixture ──────────────────────────────
  // Gives Common_Meth object to any test that needs it
  comMeth: async ({ page }, use) => {
    const comMeth = new Common_Meth(page);
    await use(comMeth);
  },
});

// ── Export ─────────────────────────────────────────
// SELENIUM  → Other test classes extend Base
// PLAYWRIGHT→ Other test files import { test } from fixture
module.exports = { test, expect };