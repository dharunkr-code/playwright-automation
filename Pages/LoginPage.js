class LoginPage {

  constructor(page) {
    this.page = page;

    // All elements on login page
    this.usernameInput  = page.locator('input[placeholder="Username"]');
    this.passwordInput  = page.locator('input[placeholder="Password"]');
    this.loginButton    = page.locator('button:has-text("Login")');
    this.forgotPassword = page.locator('text=Forgot Password ?');
    this.eyeIcon        = page.locator('button[aria-label="toggle password"]');
    this.errorMessage   = page.locator('.error-message');
  }

  async goto(url) {
    await this.page.goto(url);
  }

  async enterUsername(username) {
    await this.usernameInput.fill(username);
  }

  async enterPassword(password) {
    await this.passwordInput.fill(password);
  }

  async clickLogin() {
    await this.loginButton.click();
  }

  async login(username, password) {
    await this.enterUsername(username);
    await this.enterPassword(password);
    await this.clickLogin();
  }

  async clickForgotPassword() {
    await this.forgotPassword.click();
  }

  async togglePasswordVisibility() {
    await this.eyeIcon.click();
  }

  async pressEnter() {
    await this.page.keyboard.press('Enter');
  }

}

module.exports = { LoginPage }; // ✅ Export here