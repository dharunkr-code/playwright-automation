// playwright.config.js
// =====================================================
// WHAT GOES HERE?
// Everything related to BROWSER SETTINGS & BEHAVIOR
//
// SELENIUM EQUIVALENT:
// ChromeOptions + isHeadless + window.maximize()
// + implicitlyWait + VideoRecorderUtility
// =====================================================

const { defineConfig, devices } = require('@playwright/test');

module.exports = defineConfig({

  // ── Where are your test files? ─────────────────────
  // SELENIUM → TestNG suite XML points to test classes
  // PLAYWRIGHT → testDir tells playwright where tests are
  testDir: './tests',

  // ── Run tests in parallel? ──────────────────────────
  fullyParallel: false, // Keep false if your tests depend on login state

  // ── How many retries on failure? ───────────────────
  retries: 0,

  // ── Timeout for each test ──────────────────────────
  // SELENIUM → implicitlyWait(Duration.ofSeconds(50))
  // PLAYWRIGHT → timeout here (no implicit wait needed!)
  timeout: 60000, // 60 seconds per test

  // ── Expect timeout (for assertions) ────────────────
  expect: {
    timeout: 10000, // 10 seconds for expect() assertions
  },

  // ── Reporter (replaces your video + reports) ───────
  // SELENIUM → VideoRecorderUtility (external library)
  // PLAYWRIGHT → Built-in reporters!
  reporter: [
    ['html', { outputFolder: 'reports/html-report', open: 'never' }],
    ['list'], // shows test results in terminal
  ],

  // ── Shared settings for ALL tests ──────────────────
  use: {

    // SELENIUM → driver.get(ConfigReader.get("app.url"))
    // PLAYWRIGHT → baseURL here, then page.goto('/') in tests
    // Note: URL should come from testData.json, this is just a fallback
    baseURL: process.env.APP_URL || '',

    // ── Browser Args ─────────────────────────────────
    // SELENIUM → options.addArguments("--disable-save-password-bubble")
    // PLAYWRIGHT → launchOptions.args
    launchOptions: {
      args: [
        '--disable-save-password-bubble',
        '--disable-features=PasswordLeakDetection',
        '--disable-features=PasswordManagerOnAuthentication',
        '--disable-features=PasswordManagerEnabledForDomains',
      ],
    },

    // ── Headless Mode ────────────────────────────────
    // SELENIUM → Boolean.parseBoolean(System.getProperty("headless","false"))
    // PLAYWRIGHT → headless: true/false OR read from env
    headless: process.env.HEADLESS === 'true',

    // ── Viewport (replaces --window-size=1920,1080) ──
    // SELENIUM → driver.manage().window().maximize()
    // PLAYWRIGHT → No maximize needed, set viewport size
    viewport: { width: 1920, height: 1080 },

    // ── Video Recording ──────────────────────────────
    // SELENIUM → VideoRecorderUtility.startRecording()
    // PLAYWRIGHT → Built-in! 'on', 'off', 'retain-on-failure'
    video: 'retain-on-failure', // saves video only when test fails

    // ── Screenshot on failure ────────────────────────
    screenshot: 'only-on-failure',

    // ── Ignore HTTPS errors ──────────────────────────
    ignoreHTTPSErrors: true,

    // ── Downloads path ───────────────────────────────
    // SELENIUM → downloadFilepath = System.getProperty("user.dir") + "/downloads"
    // PLAYWRIGHT → acceptDownloads + downloadsPath
    acceptDownloads: true,

    // ── Context options (replaces ChromeOptions prefs) ──
    // SELENIUM → prefs.put("profile.password_manager_enabled", false)
    // PLAYWRIGHT → handled via context permissions
    permissions: [], // block notifications etc.
  },

  // ── Output folder for videos/screenshots ───────────
  outputDir: 'test-results/',

  // ── Browser Projects ───────────────────────────────
  // SELENIUM → driver = new ChromeDriver() / FirefoxDriver()
  // PLAYWRIGHT → Define projects for each browser
  projects: [
    {
      name: 'chromium',
      use: { ...devices['Desktop Chrome'] },
    },
    // Uncomment to enable other browsers
    // {
    //   name: 'firefox',
    //   use: { ...devices['Desktop Firefox'] },
    // },
    // {
    //   name: 'webkit',
    //   use: { ...devices['Desktop Safari'] },
    // },
  ],
});