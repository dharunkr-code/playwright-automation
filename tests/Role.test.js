const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../Pages/LoginPage.js');
const testData = require('../Resources/testData.json');
const { Common_Meth } = require('../Pages/Common_Meth.js');
const { RolePage } = require('../Pages/RolePage.js');
const { WindowHandling } = require('../Pages/WindowHandling.js');
const { Menus } = require('../Pages/Menus.js');

const APP_URL = testData.appUrl + '/login';

test.describe.serial('WeEngage Role Page Tests', () => {
  let page, loginPage, CommonMeth, RoleScreen, TabHandling, menus;

  test.beforeAll(async ({ browser }) => {
    const context = await browser.newContext();
    page = await context.newPage();

    loginPage = new LoginPage(page);
    RoleScreen = new RolePage(page);
    CommonMeth = new Common_Meth(page);
    TabHandling = new WindowHandling(page);
    menus = new Menus(page);

    await loginPage.goto(APP_URL);
  });

  test('TC01 - Valid credentials should login successfully', async () => {
    await loginPage.login(testData.Admin1, testData.Password);
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(page).toHaveURL(testData.appUrl + '/dashboard');
  });

  test('TC02 - Role Create', async () => {
    await CommonMeth.RoleDropdown("ADMINISTRATOR1");
    await RoleScreen.NewRole("RoleDharun");
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "Role Created Successfully");
  });
  test('TC03 - Maker cannot approve or reject own record, then delete', async () => {
    await CommonMeth.Searchrecord("RoleDharun");
    await CommonMeth.ClickPendingRecordsStatuscard();
    await CommonMeth.ClickRecord("RoleDharun");

    await CommonMeth.ClickApproveButton();
    // TODO: confirm real toast text + icon for this forbidden case
    await CommonMeth.Toast(CommonMeth.getWarningToasticon(), "Forbidden", "Maker cannot approve the record");

    await CommonMeth.ClickRejectButton();
    // TODO: confirm real toast text + icon for this forbidden case
    await CommonMeth.Toast(CommonMeth.getWarningToasticon(), "Forbidden", "Maker cannot reject the record");

    await CommonMeth.ClickDeleteButton();
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Role", "Role Deleted Successfully");
  });

  test('TC04 - Create a record to approve in checker', async () => {
    await RoleScreen.NewRole("RoleDharun");
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Role", "Role Created Successfully");
  });

  test('TC05 - Switch tab, login as second admin, approve the record', async () => {
    await TabHandling.openNewTab(page, page.url());
    await loginPage.login(testData.Admin2, testData.Password);
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(page).toHaveURL(testData.appUrl + '/dashboard');

    await CommonMeth.RoleDropdown("ADMINISTRATOR1");
    await RoleScreen.Click_Usermaagement();
    await menus.Click_Role();
    await CommonMeth.Searchrecord("RoleDharun");
    await CommonMeth.ClickPendingRecordsStatuscard();
    await CommonMeth.ClickRecord("RoleDharun");
    await CommonMeth.ClickApproveButton();
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Role", "Role Approved Successfully");
  });

  test('TC06 - Modify a record', async () => {
    await CommonMeth.Searchrecord("RoleDharun");
    await CommonMeth.ClickRecord("RoleDharun");
    await CommonMeth.ClickModifyButton();
    await RoleScreen.modify();
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Role", "Role Modified Successfully");
  });
});