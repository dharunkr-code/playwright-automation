const { expect } = require('@playwright/test');
const { create } = require('domain');
const { Common_Meth } = require('./Common_Meth');
class UserPage
{
    constructor(page) {
    this.page = page;

    this.logo = page.getByRole('img', { name: 'WeEngage' }); 
    this.Campaignbutton = page.getByRole('button', { name: '1' });

    //this.Marketingrole = page.getByText('User Management');
   // this.Customermanagement_menu = page.getByTestId('notificationmanager-option');
    this.Usermanagement_menu = page.getByText('User Management');
    this.newuser_button = page.getByRole('button', { name: 'add New User' });
    this.userid_field = page.getByTestId('user-id-input');
    this.emailid_field = page.getByTestId('email-id-input');
    this.firstname_field = page.getByTestId('first-name-input');
    this.lastname_field = page.getByTestId('last-name-input');
    this.phoneno_field = page.getByTestId('phone-no-input');
    this.password_field = page.getByTestId('user-password-input');
    //this.choosefile_button = page.getByRole('button', { name: 'Choose File' });
    this.file_input = page.locator("//input[@id='we-file']");
    this.Selectall_Branchaccess_Checkbox = page.locator("//span[@data-testid='selectAllBranches-checkbox']");
    this.Branchaccess_602 = page.locator("//span[@data-testid='602---mybucks-limbe-bureau']");
    this.Selectall_Roleaccess_Checkbox = page.locator("//span[@data-testid='selectAllRoles-checkbox']");
    this.Roleaccess_Notificationmanager = page.locator("//span[@data-testid='notificationmanager']");
    this.Roleaccess_Admin = page.locator("label[for='accessrole-0-checkbox']");
    }

    async create(Username){
        await this.Usermanagement_menu.click();
        await expect(this.newuser_button).toBeVisible();
        await this.newuser_button.click();
        await this.userid_field.waitFor({ state: 'visible' });
        await this.userid_field.fill(Username);
        await this.emailid_field.waitFor({ state: 'visible' });
        await this.emailid_field.fill("dharunprasad.kr@wecodee.com.com");
        await this.firstname_field.waitFor({ state: 'visible' });
        await this.firstname_field.fill("Dharun");
        await this.lastname_field.waitFor({ state: 'visible' });
        await this.lastname_field.fill("Prasad");
        await this.phoneno_field.waitFor({ state: 'visible' });
        await this.phoneno_field.fill("9876543210");
        await this.password_field.waitFor({ state: 'visible' });
        await this.password_field.fill("Password@123");
        //await this.choosefile_button.waitFor({ state: 'visible' });
        await this.file_input.setInputFiles('./Resources/1000003191.jpg');
        await this.Branchaccess_602.waitFor({ state: 'visible' });
        await this.Branchaccess_602.click();
        // await this.Roleaccess_Notificationmanager.waitFor({ state: 'visible' });
        // await this.Roleaccess_Notificationmanager.click();
        // await this.Roleaccess_Admin.waitFor({ state: 'visible' });
        // await this.Roleaccess_Admin.scrole
       // await this.Roleaccess_Admin.scrollIntoViewIfNeeded();
       await this.Roleaccess_Admin.click();
    }

    async Try_to_Approve_or_reject() {
        await Common_Meth.ClickStatus_verify_lables_values_statusbar();
        await Common_Meth.ClickApproveButton();
        await Common_Meth.Toast(Common_Meth.getSuccessToasticon(), " FORBIDDEN ", "Maker cannot approve the record");
        await Common_Meth.ClickRejectButton();
        await Common_Meth.Toast(Common_Meth.getCancelToasticon(), " FORBIDDEN ", "Maker cannot reject the record");
        await Common_Meth.ClickDeleteButton();
        await Common_Meth.Toast(Common_Meth.getSuccessToasticon(), " Success ", "User Deleted Successfully");
        await expect(page).toHaveURL(testData.appUrl+'/dashboard');
    }
    
    

 


 

 
  
  
}

module.exports = { UserPage };
