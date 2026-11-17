const { test, expect } = require('@playwright/test');
const { LoginPage } = require('../Pages/LoginPage.js');
const testData = require('../Resources/testData.json');
const { Common_Meth } = require('../Pages/Common_Meth.js');
const { RolePage } = require('../Pages/RolePage.js');
const { WindowHandling } = require('../Pages/WindowHandling.js');
const { Menus } = require('../Pages/Menus.js');

const APP_URL = testData.appUrl + '/login'; 
const ROLE_NAME = "roledharun54";

test.describe.serial('WeEngage Role Page Tests', () => {
  let page, loginPage, CommonMeth, RoleScreen, TabHandling, menus;
  let checkerTab, checkerLoginPage, checkerCommonMeth, checkerRoleScreen, checkerMenus;

  test.beforeAll(async ({ browser }) => {
    const context = await browser.newContext();
    page = await context.newPage();

    loginPage = new LoginPage(page);
    RoleScreen = new RolePage(page);
    CommonMeth = new Common_Meth(page);
    TabHandling = new WindowHandling(context); 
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
    await RoleScreen.Create(ROLE_NAME, "Administrator");   // ← no extra spaces
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "Role Created Successfully");
});

  test('TC03 - Maker cannot approve or reject own record, then delete', async () => {
      await CommonMeth.ClickPendingRecordsStatuscard();
      await CommonMeth.Searchrecord(ROLE_NAME);
      await CommonMeth.ClickRecord(ROLE_NAME);
  
      await CommonMeth.ClickApproveButton();
      await CommonMeth.Toast_approve_sameuser();
  
      await CommonMeth.ClickRejectButton();
      await CommonMeth.Toast_reject_sameuser();
      await CommonMeth.ClickDeleteButton("YesConfirmButton");
      await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "Role Deleted Successfully");
    });

  test('TC04 - Create a record to approve in checker', async () => {
    await RoleScreen.NewRole(ROLE_NAME);
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Role", "Role Created Successfully");
  });

  test('TC05 - Switch tab, login as second admin, approve the record', async () => {
    checkerTab = await TabHandling.openNewTab(page, page.url());
    checkerLoginPage = new LoginPage(checkerTab);
    checkerCommonMeth = new Common_Meth(checkerTab);
    checkerRoleScreen = new RolePage(checkerTab);
    checkerMenus = new Menus(checkerTab);

    await checkerLoginPage.login(testData.Admin2, testData.Password);
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(checkerTab).toHaveURL(testData.appUrl + '/dashboard');

    await checkerCommonMeth.RoleDropdown("ADMINISTRATOR1");
    await checkerMenus.clickUserManagement();
    await checkerMenus.Click_Role();
    await checkerCommonMeth.Searchrecord(ROLE_NAME);
    await checkerCommonMeth.ClickPendingRecordsStatuscard();
    await checkerCommonMeth.ClickRecord(ROLE_NAME);
    await checkerCommonMeth.ClickApproveButton();
    await checkerCommonMeth.ClickSubmit("YesConfirmButton");
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Role", "Role Approved Successfully");
});

  test('TC06 - Modify a record', async () => {
    await CommonMeth.Searchrecord(ROLE_NAME);
    await CommonMeth.ClickRecord(ROLE_NAME);
    await CommonMeth.ClickModifyButton();
    await RoleScreen.modify();
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Role", "Role Modified Successfully");
  });
});