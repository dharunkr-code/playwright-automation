// utils/checkerSetup.js
async function setupCheckerTab(TabHandling, page, testData, PageClasses) {
    const checkerTab = await TabHandling.openNewTab(page, page.url());
    const checkerLoginPage = new PageClasses.LoginPage(checkerTab);
    const checkerCommonMeth = new PageClasses.Common_Meth(checkerTab);
    const checkerMenus = new PageClasses.Menus(checkerTab);

    await checkerLoginPage.login(testData.Admin2, testData.Password);
    await checkerCommonMeth.Toast(checkerCommonMeth.getSuccessToasticon(), "Login", "Login Successful");
    await expect(checkerTab).toHaveURL(testData.appUrl + '/dashboard');

    return { checkerTab, checkerLoginPage, checkerCommonMeth, checkerMenus };
}
module.exports = { setupCheckerTab };