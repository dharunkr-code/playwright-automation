const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../Pages/LoginPage.js');

const BASE_URL = 'http://192.168.0.70:9090/buzz-3.0/#/login'; 

test.describe('WeEngage Login Page Tests', () => {

  let loginPage;

  test.beforeEach(async ({ page }) => {
    loginPage = new LoginPage(page);
    await loginPage.goto(BASE_URL);
  });

  // ✅ TC01
  test('TC01 - Login page should load successfully', async () => {
    await expect(loginPage.usernameInput).toBeVisible();
    await expect(loginPage.passwordInput).toBeVisible();
    await expect(loginPage.loginButton).toBeVisible();
    await expect(loginPage.forgotPassword).toBeVisible();
  });

  // ✅ TC02
  test('TC02 - Valid credentials should login successfully', async () => {
    await loginPage.login('validUser@gmail.com', 'validPassword123');
    await expect(loginPage.page).not.toHaveURL(BASE_URL); // ✅ loginPage.page
  });

  // ✅ TC03
  test('TC03 - Invalid credentials should show error', async () => {
    await loginPage.login('wrongUser@gmail.com', 'wrongPassword');
    await expect(loginPage.errorMessage).toBeVisible();
  });

  // ✅ TC04
  test('TC04 - Empty fields should not allow login', async () => {
    await loginPage.clickLogin();
    await expect(loginPage.page).toHaveURL(BASE_URL); // ✅ loginPage.page
  });

  // ✅ TC05
  test('TC05 - Empty username should block login', async () => {
    await loginPage.enterPassword('somePassword123');
    await loginPage.clickLogin();
    await expect(loginPage.page).toHaveURL(BASE_URL); // ✅ loginPage.page
  });

  // ✅ TC06
  test('TC06 - Empty password should block login', async () => {
    await loginPage.enterUsername('validUser@gmail.com');
    await loginPage.clickLogin();
    await expect(loginPage.page).toHaveURL(BASE_URL); // ✅ loginPage.page
  });

  // ✅ TC07
  test('TC07 - Eye icon should toggle password visibility', async () => {
    await loginPage.enterPassword('myPassword123');
    await expect(loginPage.passwordInput).toHaveAttribute('type', 'password');
    await loginPage.togglePasswordVisibility();
    await expect(loginPage.passwordInput).toHaveAttribute('type', 'text');
  });

  // ✅ TC08
  test('TC08 - Forgot Password link should navigate', async () => {
    await loginPage.clickForgotPassword();
    await expect(loginPage.page).not.toHaveURL(BASE_URL); // ✅ loginPage.page
  });

  // ✅ TC09
  test('TC09 - Password should be masked by default', async () => {
    await expect(loginPage.passwordInput).toHaveAttribute('type', 'password');
  });

  // ✅ TC10
  test('TC10 - Enter key should submit login form', async () => {
    await loginPage.enterUsername('validUser@gmail.com');
    await loginPage.enterPassword('validPassword123');
    await loginPage.pressEnter();
    await expect(loginPage.page).not.toHaveURL(BASE_URL); // ✅ loginPage.page
  });

});