const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../Pages/LoginPage.js');
const testData = require('../Resources/testData.json');
const { Common_Meth } = require('../Pages/Common_Meth.js');

const APP_URL = testData.appUrl + '/login'; 

test.describe('WeEngage Login Page Tests', () => {

  let loginPage;
  let CommonMeth;

  test.beforeEach(async ({ page }) => {
    loginPage = new LoginPage(page);
    CommonMeth = new Common_Meth(page);
    await loginPage.goto(APP_URL);
  });

  // ✅ TC01
  test('TC01 - Login page should load successfully', async () => {
    await loginPage.clickCampaignButton();
    await loginPage.clickAnalysisButton();
    await loginPage.clickCustomersButton();
    await expect(loginPage.logo).toBeVisible();
    await expect(loginPage.usernameInput).toBeVisible();
    await expect(loginPage.passwordInput).toBeVisible();
    await expect(loginPage.passwordVisibility).toBeVisible();
    await expect(loginPage.forgotPassword).toBeVisible();
    await expect(loginPage.loginButton).toBeVisible();
  });

  // ✅ TC02
  test('TC02 - Valid credentials should login successfully', async () => {
    await loginPage.login(testData.Admin1, testData.Password);
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(loginPage.page).toHaveURL(testData.appUrl+'/dashboard'); // ✅ loginPage.page
  });

  // ✅ TC03
  test('TC03 - Invalid credentials should show error', async () => {
    await loginPage.login('wrongUser@gmail.com', 'wrongPassword');
    await CommonMeth.Toast(CommonMeth.getCancelToasticon(), " UNAUTHORIZED ", "Invalid username or password");
  });

  // ✅ TC04
  test('TC04 - Empty fields should not allow login', async () => {
    await expect(loginPage.loginButton).toBeDisabled();
    //await loginPage.clickLogin();
    await expect(loginPage.page).toHaveURL(APP_URL); // ✅ loginPage.page
  });

  // ✅ TC05
  test('TC05 - Empty username should block login', async () => {
    await loginPage.enterPassword('somePassword123');
    await expect(loginPage.loginButton).toBeDisabled();
    //await loginPage.clickLogin();
    await expect(loginPage.page).toHaveURL(APP_URL); // ✅ loginPage.page
  });

  // ✅ TC06
  test('TC06 - Empty password should block login', async () => {
    await loginPage.enterUsername('validUser@gmail.com');
    await expect(loginPage.loginButton).toBeDisabled();
    //await loginPage.clickLogin();
    await expect(loginPage.page).toHaveURL(APP_URL); // ✅ loginPage.page
  });

  // ✅ TC07
  test('TC07 - Eye icon should toggle password visibility', async () => {
    await loginPage.enterPassword('myPassword123');
    await expect(loginPage.passwordInput).toHaveAttribute('type', 'password');
    await expect (loginPage.passwordVisibility_viewOff_Icon).toBeVisible();
    await loginPage.passwordVisibility_viewOff_Icon.click();
    await expect(loginPage.passwordVisibility_view_Icon).toBeVisible();
    await loginPage.passwordVisibility_view_Icon.click();
  });

  // ✅ TC08
  test('TC08 - Forgot Password link should navigate', async () => {
    await loginPage.clickForgotPassword();
    await expect(loginPage.page).toHaveURL(APP_URL); // ✅ loginPage.page
  });
  

});