// Pages/LoginPage.js
// =====================================================
// LOGIN PAGE - PLAYWRIGHT POM
// Converted from Selenium Java POM to Playwright JS
// =====================================================
const { expect } = require('@playwright/test');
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

    this.logo = page.getByRole('img', { name: 'WeEngage' }); 

    // Carousel buttons
    this.Campaignbutton = page.getByRole('button', { name: '1' });
    this.CampaignText = page.locator("//div[normalize-space()='Campaign']");
    this.CustomersButton = page.getByRole('button', { name: '3' });
    this.CustomersText = page.locator("//div[normalize-space()='Customers']");
    this.AnalysisButton  = page.getByRole('button', { name: '2' });
    this.AnalysisText = page.locator("//div[normalize-space()='Analysis']");

    // Login fields
    this.usernameInput = page.locator("//input[contains(@placeholder,'Username')]");
    this.passwordInput = page.locator("//input[@placeholder='Password']");
    this.passwordVisibility = page.getByTestId('password-visibility');
    this.passwordVisibility_view_Icon = page.locator("//i[text()=' visibility ']");
    this.passwordVisibility_viewOff_Icon = page.locator("//i[text()=' visibility_off ']");
    this.loginButton   = page.locator("//button[@type='submit']");
    this.forgotPassword = page.getByText('Forgot Password ?');

    // ─── Logout Toast Locators ───────────────────────────
    // this.LogOut_toasttext          = page.locator("//div[text()=' Log Out ']");
    // this.LogOutSuccessfully_toastmsg = page.locator("//div[text()='Log Out Successfully']");
    // this.CancelLogoutToast         = page.locator("(//*[name()='svg' and contains(@class, 'p-icon')])[2]");

    // ─── Error Toast Locators ────────────────────────────
    // this.Error          = page.locator("//div[text()=' Error ']");
    // this.Invalidmsg     = page.locator("//div[text()='You have entered an invalid username or password']");
    // this.CancelErrorToast = page.locator("//timesicon[contains(@class,'p-toast-close-icon')]//*[name()='svg']");
  }

  // ─────────────────────────────────────────────────────
  // ACTIONS
  // ─────────────────────────────────────────────────────

async clickCampaignButton() {
    // await this.Campaignbutton.click();
    await expect(this.CampaignText).toBeVisible();
}

async clickAnalysisButton() {
    await this.AnalysisButton.click();
    await expect(this.AnalysisText).toBeVisible();
}

async clickCustomersButton() {
    await this.CustomersButton.click();
    await expect(this.CustomersText).toBeVisible();
}

  async enterUsername(username) {
    //await this.usernameInput.clear();
    await this.usernameInput.fill(username);
  }

  async enterPassword(password) {
    //await this.passwordInput.clear();
    await this.passwordInput.fill(password);
  }

  async clickLogin() {
    await this.loginButton.click();
  }

  async login(user, pass) {
    await this.enterUsername(user);
    await this.enterPassword(pass);
    await this.clickLogin();
  }

  async goto(url) {
    await this.page.goto(url);
  }

  async pressEnter() {
    await this.passwordInput.press('Enter');
  }

  async clickForgotPassword() {
    await this.forgotPassword.click();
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
  // async Logout_Toast() {
  //   await this.CancelErrorToast.waitFor({ state: 'visible' });
  //   await this.CancelErrorToast.click();
  // }

  // async invalid_Toast() {
  //   await this.Error.waitFor({ state: 'visible' });
  //   await expect(this.Error).toBeVisible({ message: 'Error toast is not displayed' });
  //   await expect(this.Invalidmsg).toBeVisible({ message: 'Invalid msg toast is not displayed' });
  //   await this.CancelErrorToast.waitFor({ state: 'visible' });
  //   await this.CancelErrorToast.click();
  // }

  // async LogOut_Toast() {
  //   await this.LogOut_toasttext.waitFor({ state: 'visible' });
  //   await expect(this.LogOut_toasttext).toBeVisible({ message: 'Logout toast is not displayed' });
  //   await expect(this.LogOutSuccessfully_toastmsg).toBeVisible({ message: 'LogOut Successfully toast msg is not displayed' });
  //   await this.CancelLogoutToast.waitFor({ state: 'visible' });
  //   await this.CancelLogoutToast.click();
  // }
}

module.exports = { LoginPage };