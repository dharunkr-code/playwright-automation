// Pages/LoginPage.js
// =====================================================
// LOGIN PAGE - PLAYWRIGHT POM
// Converted from Selenium Java POM to Playwright JS
// =====================================================

class LoginPage {
  /**
   * SELENIUM  → new LoginScreen(driver)
   * PLAYWRIGHT→ new LoginPage(page)
   *
   * In Playwright, 'page' replaces 'WebDriver'.
   * No PageFactory needed — locators are defined as
   * simple arrow functions using page.locator().
   */
  constructor(page) {
    this.page = page;

    // ─── Locators ────────────────────────────────────────
    // SELENIUM  → @FindBy(xpath = "...") WebElement logo;
    // PLAYWRIGHT→ this.logo = page.locator('xpath');

    this.logo = page.locator(''); // xpath is empty same as your selenium

    // Carousel buttons
    this.Campaign = page.locator("//button[@aria-label='1']");
    this.Customers = page.locator("//button[@aria-label='2']");
    this.Analysis  = page.locator("//button[@aria-label='3']");

    // Login fields
    this.usernameField = page.locator("//input[contains(@placeholder,'Username')]");
    this.passwordField = page.locator("//input[@placeholder='Password']");
    this.loginButton   = page.locator("//button[@type='submit']");

    // ─── Logout Toast Locators ───────────────────────────
    this.LogOut_toasttext          = page.locator("//div[text()=' Log Out ']");
    this.LogOutSuccessfully_toastmsg = page.locator("//div[text()='Log Out Successfully']");
    this.CancelLogoutToast         = page.locator("(//*[name()='svg' and contains(@class, 'p-icon')])[2]");

    // ─── Error Toast Locators ────────────────────────────
    this.Error          = page.locator("//div[text()=' Error ']");
    this.Invalidmsg     = page.locator("//div[text()='You have entered an invalid username or password']");
    this.CancelErrorToast = page.locator("//timesicon[contains(@class,'p-toast-close-icon')]//*[name()='svg']");
  }

  // ─────────────────────────────────────────────────────
  // ACTIONS
  // ─────────────────────────────────────────────────────

  /**
   * SELENIUM  → usernameField.clear(); usernameField.sendKeys(username);
   * PLAYWRIGHT→ await this.usernameField.clear(); await this.usernameField.fill(username);
   *
   * KEY DIFFERENCE:
   * - Playwright uses 'fill()' instead of 'sendKeys()'
   * - All actions are async/await in Playwright
   * - No need for explicit waits for basic interactions
   */
  async enterUsername(username) {
    await this.usernameField.clear();
    await this.usernameField.fill(username);
  }

  async enterPassword(password) {
    await this.passwordField.clear();
    await this.passwordField.fill(password);
  }

  async clickLogin() {
    await this.loginButton.click();
  }

  // ─────────────────────────────────────────────────────
  // COMBINED LOGIN
  // ─────────────────────────────────────────────────────

  /**
   * SELENIUM  → public void login(String user, String pass)
   * PLAYWRIGHT→ async login(user, pass)
   */
  async login(user, pass) {
    await this.enterUsername(user);
    await this.enterPassword(pass);
    await this.clickLogin();
  }

  // ─────────────────────────────────────────────────────
  // CAROUSEL / CARISAIL CLICK
  // ─────────────────────────────────────────────────────

  /**
   * SELENIUM  → wait.until(ExpectedConditions.visibilityOf(Campaign));
   *             Assert.assertTrue(Campaign.isDisplayed(), "msg");
   *
   * PLAYWRIGHT→ await expect(this.Campaign).toBeVisible();
   *
   * KEY DIFFERENCE:
   * - No explicit WebDriverWait needed
   * - Playwright auto-waits for elements to be visible before interaction
   * - Use 'expect().toBeVisible()' instead of Assert.assertTrue + isDisplayed()
   */
  async ClickCarisail() {
    await this.Campaign.waitFor({ state: 'visible' });
    await expect(this.Campaign).toBeVisible({ message: 'Campaign Carisail is not displayed' });
    await this.Campaign.click();

    await this.Customers.waitFor({ state: 'visible' });
    await expect(this.Customers).toBeVisible({ message: 'Customers Carisail is not displayed' });
    await this.Customers.click();

    await this.Analysis.waitFor({ state: 'visible' });
    await expect(this.Analysis).toBeVisible({ message: 'Analysis Carisail is not displayed' });
    await this.Analysis.click();
  }

  // ─────────────────────────────────────────────────────
  // TOAST HANDLERS
  // ─────────────────────────────────────────────────────

  /**
   * SELENIUM  → wait.until(ExpectedConditions.visibilityOf(CancelErrorToast));
   *             CancelErrorToast.click();
   *
   * PLAYWRIGHT→ await this.CancelErrorToast.waitFor({ state: 'visible' });
   *             await this.CancelErrorToast.click();
   */
  async Logout_Toast() {
    await this.CancelErrorToast.waitFor({ state: 'visible' });
    await this.CancelErrorToast.click();
  }

  async invalid_Toast() {
    await this.Error.waitFor({ state: 'visible' });
    await expect(this.Error).toBeVisible({ message: 'Error toast is not displayed' });
    await expect(this.Invalidmsg).toBeVisible({ message: 'Invalid msg toast is not displayed' });
    await this.CancelErrorToast.waitFor({ state: 'visible' });
    await this.CancelErrorToast.click();
  }

  async LogOut_Toast() {
    await this.LogOut_toasttext.waitFor({ state: 'visible' });
    await expect(this.LogOut_toasttext).toBeVisible({ message: 'Logout toast is not displayed' });
    await expect(this.LogOutSuccessfully_toastmsg).toBeVisible({ message: 'LogOut Successfully toast msg is not displayed' });
    await this.CancelLogoutToast.waitFor({ state: 'visible' });
    await this.CancelLogoutToast.click();
  }
}

module.exports = { LoginPage };