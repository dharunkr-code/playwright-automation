const { test, expect } = require('@playwright/test');
require('dotenv').config();
const { LoginPage } = require('../Pages/LoginPage.js');
const { Common_Meth } = require('../Pages/Common_Meth.js');
const { UserPage } = require('../Pages/UserPage.js');
const { WindowHandling } = require('../Pages/WindowHandling.js');
const { getLatestResetPassword } = require('../utils/emailHelper');
const testData = require('../Resources/testData.json');
const { Menus } = require('../Pages/Menus.js');
const { getUserDataByScenario } = require('../utils/excelReader');

const APP_URL = testData.appUrl; // + '/login'
const data  = getUserDataByScenario('Create');
const modifyData = getUserDataByScenario('Modify');

test.describe.serial('User screen', () => { //Disable / Enable / Lock-Unlock Tests
  let page, loginPage, CommonMeth, UserScreen, TabHandling, Menu;
  let loginTestTab, verifyLoginPage;
  let checkerTab, checkerLoginPage, checkerCommonMeth, checkerUserScreen, checkerMenus;

  test.beforeAll(async ({ browser }) => {
    const context = await browser.newContext();
    page = await context.newPage();

    loginPage = new LoginPage(page);
    UserScreen = new UserPage(page);
    CommonMeth = new Common_Meth(page);
    TabHandling = new WindowHandling(context);
    Menu = new Menus(page);

    await loginPage.goto(APP_URL);
  });

  test('TC01 - Valid credentials should login successfully', async () => {
    await loginPage.login(testData.Admin1, testData.Password);
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(page).toHaveURL(testData.appUrl + '/dashboard');
    await CommonMeth.RoleDropdown("ADMINISTRATOR1");
    //await Menu.clickUserManagement();
  });

  test('TC02 - User Create', async () => {
    //await CommonMeth.RoleDropdown("ADMINISTRATOR1");
    await UserScreen.create(data);
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "User Created Successfully");
  });

  test('TC03 - Maker cannot approve or reject own record, then delete', async () => {
    await CommonMeth.ClickPendingRecordsStatuscard();
    await CommonMeth.Searchrecord(data.UserId);
    await CommonMeth.ClickRecord(data.UserId);

    await CommonMeth.ClickApproveButton();
    await CommonMeth.Toast_approve_sameuser();

    await CommonMeth.ClickRejectButton();
    await CommonMeth.Toast_reject_sameuser();
    await CommonMeth.ClickDeleteButton("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "User Deleted Successfully");
  });

  test('TC04 - Create a record to approve in checker', async () => {
    await UserScreen.create(data);
    await CommonMeth.ClickSubmit("YesConfirmButton");
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "User Created Successfully");
  });

  test('TC05 - Switch tab, login as second admin, approve the record', async () => {
    checkerTab = await TabHandling.openNewTab(page, page.url());
    checkerLoginPage = new LoginPage(checkerTab);
    checkerCommonMeth = new Common_Meth(checkerTab);
    checkerUserScreen = new UserPage(checkerTab);
    checkerMenus = new Menus(checkerTab);

    await checkerLoginPage.login(testData.Admin2, testData.Password);
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(checkerTab).toHaveURL(testData.appUrl + '/dashboard');

    await checkerCommonMeth.RoleDropdown("ADMINISTRATOR1");
    await checkerMenus.clickUserManagement();
    await checkerCommonMeth.Searchrecord(data.UserId);
    await checkerCommonMeth.ClickPendingRecordsStatuscard();
    await checkerCommonMeth.ClickRecord(data.UserId);
    await checkerCommonMeth.ClickApproveButton();
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Success", "User is Approved Successfully");
});

  test('TC06 - Modify a record', async () => {
    //await checkerCommonMeth.Refresh();
    await checkerCommonMeth.Searchrecord(data.UserId);
    await checkerCommonMeth.ClickApprovedRecordStatuscard();
    await checkerCommonMeth.ClickRecord(data.UserId);
    await checkerCommonMeth.ClickModifyButton();
    await checkerUserScreen.modify(data, modifyData);
    await checkerCommonMeth.ClickSubmit("YesConfirmButton");
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Success", "User Profile Updated Successfully");
  });

  test('TC07 - Try to approve/reject same user again', async () => {
    //await checkerCommonMeth.Refresh();
    await checkerCommonMeth.Searchrecord(data.UserId);
    await checkerCommonMeth.ClickPendingRecordsStatuscard();

    await checkerCommonMeth.ClickRecord(data.UserId);
    // await CommonMeth.VerifyStatusButtonPending();
    // await CommonMeth.VerifyActive_or_InactiveStatusButtonpending();
    

    await checkerCommonMeth.ClickApproveButton();
    await checkerCommonMeth.Toast_approve_sameuser();
    await checkerCommonMeth.ClickRejectButton();
    await checkerCommonMeth.Toast_reject_sameuser();

  });

  test('TC08 - Switch back to first tab and reject the record', async () => {
    await TabHandling.switchBack();
    await CommonMeth.Refresh();
    await CommonMeth.Searchrecord(data.UserId);
    await CommonMeth.ClickPendingRecordsStatuscard();
    await CommonMeth.ClickRecord(data.UserId);
    await CommonMeth.ClickRejectButton();
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "User is Rejected Successfully");

    // Verify the modified values were rolled back to their pre-modify (original create) state
    await CommonMeth.Searchrecord(data.UserId);
    await CommonMeth.ClickRecord(data.UserId);
    await UserScreen.verifyValuesRevertedAfterReject(data);
    await Menu.Click_User();
    await page.waitForURL(testData.appUrl + '/user-management/users/list', { timeout: 15000 });
});

  test('TC09 - Pagination matches record count for each page-size option', async () => {
    const approvedCount = await CommonMeth.getApprovedRecordsCount();

    for (const size of [5, 10, 20, 50]) {
      await CommonMeth.Clickandselect_Itemperpage(size);
      await CommonMeth.waitForShowingCountToMatch(approvedCount);   // ← replaces flat 300ms wait
      await CommonMeth.VerifyPaginationMatchesRecordCount(approvedCount);
    }
});

test('TC09b - Pagination matches pending record count for each page-size option', async () => {
  await page.waitForTimeout(1500);
    await CommonMeth.ClickPendingRecordsStatuscard();

    const pendingCount = await CommonMeth.getPendingRecordsCount();

    if (pendingCount == 0) {
      console.log('No pending records at this point in the suite — skipping pagination check');
      return;
    }

    await CommonMeth.waitForShowingCountToMatch(pendingCount);

    for (const size of [5, 10, 20, 50]) {
      await CommonMeth.Clickandselect_Itemperpage(size);
      await CommonMeth.waitForShowingCountToMatch(pendingCount);
      await CommonMeth.VerifyPaginationMatchesRecordCount(pendingCount);
    }
});

test('TC10 - Disable the user (maker) and approve (checker)', async () => {
    await CommonMeth.Refresh();
    await CommonMeth.ClickApprovedRecordStatuscard();
    await CommonMeth.Searchrecord(data.UserId);
    await CommonMeth.waitForRecordAndClick(data.UserId);
    //await CommonMeth.ClickRecordAcrossPages(data.UserId);
    await CommonMeth.Clickpopup(UserScreen.getDisablebutton(), "YesConfirmButton", CommonMeth.getNegativeConfirmationIcon());
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "User is disabled and waiting for approval");

    await TabHandling.switchToOpenedTab(0);
    await checkerCommonMeth.Refresh();
    await checkerCommonMeth.ClickApproveButton();
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Success", "User is Approved Successfully");
});

test('TC11 - Verify disabled user cannot log in (3rd tab)', async () => {
    loginTestTab = await TabHandling.openNewTab(page, APP_URL);
    verifyLoginPage = new LoginPage(loginTestTab);

    await verifyLoginPage.login(data.UserId, testData.Password);
    // No distinct "disabled" toast — just confirm login did not succeed
    await loginTestTab.waitForTimeout(1000);
    await expect(loginTestTab, 'Disabled user should not reach dashboard').not.toHaveURL(testData.appUrl + '/dashboard');
    await loginTestTab.close();
  });

test('TC12 - Enable the user (maker) and approve (checker)', async () => {
    await TabHandling.switchBack();
    await Menu.Click_User();
    await CommonMeth.Refresh();
    await CommonMeth.Searchrecord(data.UserId);
    await CommonMeth.ClickRecord(data.UserId);
    await CommonMeth.Clickpopup(UserScreen.getEnablebutton(), "YesConfirmButton", CommonMeth.getPositiveConfirmationIcon());
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), "Success", "User is enabled and waiting for approval");

    await TabHandling.switchToOpenedTab(0);
    await checkerMenus.Click_User();
    await checkerCommonMeth.Searchrecord(data.UserId);
    await checkerCommonMeth.ClickPendingRecordsStatuscard();
    await checkerCommonMeth.ClickRecord(data.UserId);
    await checkerCommonMeth.ClickApproveButton();
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Success", "User is Approved Successfully");
  });

test('TC13 - Verify enabled user CAN log in (3rd tab)', async () => {
    loginTestTab = await TabHandling.openNewTab(page, APP_URL);
    verifyLoginPage = new LoginPage(loginTestTab);
    const verifyCommonMeth = new Common_Meth(loginTestTab);
    await verifyLoginPage.login(data.UserId, "Password@123");
    await loginTestTab.locator("//input[@data-testid='current-password-input']").fill("Password@123");
    await loginTestTab.locator("//input[@data-testid='new-password-input']").fill("Password@12");
    await loginTestTab.locator("//input[@data-testid='confirm-new-password-input']").fill("Password@12");
    await loginTestTab.locator("//div[@data-testid='submit-change-password']").click();
    // TODO: confirm the icon shown for "Password Updated successfully" — assumed success/tick
    await verifyCommonMeth.Toast(verifyCommonMeth.getSuccessToasticon(), "Success", "Password Updated Successfully");
    await expect(loginTestTab).toHaveURL(testData.appUrl + '/login');
    await verifyCommonMeth.Refresh();
    await verifyLoginPage.login(data.UserId, "Password@12");
    await verifyCommonMeth.Toast(verifyCommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await loginTestTab.close();
  });

test('TC14 - Lock the user via 3 failed login attempts', async () => {
    loginTestTab = await TabHandling.openNewTab(page, APP_URL);
    verifyLoginPage = new LoginPage(loginTestTab);
    const verifyCommonMeth = new Common_Meth(loginTestTab);

    // Attempts 1, 2, 3 — wrong password, expect the invalid credentials error each time
    for (let i = 0; i < 3; i++) {
      await verifyLoginPage.login(data.UserId, "WrongPassword@123");
      await verifyCommonMeth.Toast(verifyCommonMeth.getCancelToasticon(), " UNAUTHORIZED ", "Invalid username or password");
    }

    // Attempt 4 — this is the one that triggers the lock
    await verifyLoginPage.login(data.UserId, "WrongPassword@123");
    await verifyCommonMeth.Toast(verifyCommonMeth.getCancelToasticon(), " FORBIDDEN ", "User is Locked");
    await loginTestTab.close();
});

test('TC15 - Unlock via admin, reset password from email, change password', async () => {
    await TabHandling.switchBack();
    await Menu.Click_User();
    await CommonMeth.Searchrecord(data.UserId);
    await CommonMeth.ClickRecord(data.UserId);

    const unlockRequestTime = new Date();   // ← capture right before triggering the email
    await CommonMeth.Clickpopup(UserScreen.getUnlockbutton(), "YesConfirmButton", CommonMeth.getPositiveConfirmationIcon());
    await CommonMeth.Toast(CommonMeth.getSuccessToasticon(), " Success ", "User Unlocked Successfully");

    const tempPassword = await getLatestResetPassword(
      process.env.GMAIL_USER,
      process.env.GMAIL_APP_PASSWORD,
      unlockRequestTime
    );

    loginTestTab = await TabHandling.openNewTab(page, APP_URL);
    verifyLoginPage = new LoginPage(loginTestTab);
    await verifyLoginPage.login(data.UserId, tempPassword);

    // Change Password popup
    await loginTestTab.locator("//input[@data-testid='current-password-input']").fill(tempPassword);
    await loginTestTab.locator("//input[@data-testid='new-password-input']").fill("Password@123");
    await loginTestTab.locator("//input[@data-testid='confirm-new-password-input']").fill("Password@123");
    await loginTestTab.locator("//div[@data-testid='submit-change-password']").click();

    const verifyCommonMeth = new Common_Meth(loginTestTab);
    await verifyCommonMeth.Toast(verifyCommonMeth.getSuccessToasticon(), "Success", "Password Updated Successfully");
    await expect(loginTestTab).toHaveURL(testData.appUrl + '/login');
  });

test('TC16 - Verify login with new password works', async () => {
    await loginTestTab.close();
    const finalTab = await TabHandling.openNewTab(page, APP_URL);
    const finalLoginPage = new LoginPage(finalTab);
    const finalCommonMeth = new Common_Meth(finalTab);

    await finalLoginPage.login(data.UserId, "Password@123");
    await finalCommonMeth.Toast(finalCommonMeth.getSuccessToasticon(), " Login ", "Login Successful");
    await expect(finalTab).toHaveURL(testData.appUrl + '/dashboard');
  });
});