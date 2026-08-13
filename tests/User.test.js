const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../Pages/LoginPage.js');
const testData = require('../Resources/testData.json');
const { Common_Meth } = require('../Pages/Common_Meth.js');
const { UserPage } = require('../Pages/UserPage.js');
const { WindowHandling } = require('../Pages/WindowHandling.js');

const APP_URL = testData.appUrl + '/login';

test.describe.serial('WeEngage User Page Tests', () => {

  let page;
  let loginPage;
  let CommonMeth;
  let UserScreen;
  let TabHandling;

  test.beforeAll(async ({ browser }) => {
  const context = await browser.newContext();
  page = await context.newPage();

  loginPage = new LoginPage(page);
  UserScreen = new UserPage(page);
  CommonMeth = new Common_Meth(page);
  TabHandling = new WindowHandling(page);
  await loginPage.goto(APP_URL);
  
});

    test('TC01 - Valid credentials should login successfully', async () => {
    await loginPage.login(testData.Admin1, testData.Password);
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(page).toHaveURL(testData.appUrl+'/dashboard'); // ✅ loginPage.page
  });

  test('TC02 - User Create', async () => {
    await CommonMeth.RoleDropdown("ADMINISTRATOR1");
    await UserScreen.create("Dharun");
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "User", "User Created Successfully");
});

test('TC03 - User Try to approve on the same user', async () => {
    await CommonMeth.Searchrecord("Dharun");
    await CommonMeth.ClickPendingRecordsStatuscard();
    await CommonMeth.VerifyStatusButtonPending();
    await CommonMeth.VerifyActive_or_InactiveStatusButtonpending();
    await CommonMeth.ClickRecord("Dharun");
    await UserPage.Try_to_Approve_or_reject();
});

test('TC4 - Create a record to approve in checker', async () => {
  await UserScreen.create("Dharun");
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "User", "User Created Successfully");
});

});
