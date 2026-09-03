const { expect } = require('@playwright/test');
const { Menus } = require('../Pages/Menus.js');

class UserPage {
  constructor(page) {
    this.page = page;
    this.menus = new Menus(page);

    this.logo = page.getByRole('img', { name: 'WeEngage' });
    this.Campaignbutton = page.getByRole('button', { name: '1' });

    this.newuser_button = page.getByRole('button', { name: 'add New User' });
    this.userid_field = page.getByTestId('user-id-input');
    this.emailid_field = page.getByTestId('email-id-input');
    this.firstname_field = page.getByTestId('first-name-input');
    this.lastname_field = page.getByTestId('last-name-input');
    this.phoneno_field = page.getByTestId('phone-no-input');
    this.password_field = page.getByTestId('user-password-input');
    this.file_input = page.locator("//input[@id='we-file']");
    this.Selectall_Branchaccess_Checkbox = page.locator("//span[@data-testid='selectAllBranches-checkbox']");
    this.Branchaccess_602 = page.locator("//span[@data-testid='602---mybucks-limbe-bureau']");
    this.Selectall_Roleaccess_Checkbox = page.locator("//span[@data-testid='selectAllRoles-checkbox']");
    this.Roleaccess_Notificationmanager = page.locator("//span[@data-testid='notificationmanager']");
    this.Roleaccess_Admin = page.locator("//span[@data-testid='administrator1']");

    // ─── Disable / Enable / Unlock ───────────────────
    this.Disablebutton = page.locator("//button[@data-testid='disable-btn']");
    this.Enablebutton = page.locator("//button[@data-testid='enable-btn']");
    this.Unlockbutton = page.locator("//button[@data-testid='unlock-user-btn']");

    //View screen
    this.lastname_value = page.locator("//span[text()='Last Name']/parent::div/following-sibling::div//span");
    this.phoneno_value = page.locator("//span[text()='Phone Number']/parent::div/following-sibling::div//span");
    this.usersBreadcrumb = page.locator("//span[@data-testid='users-remaining-breadcrumb']");
  }

  getDisablebutton() { return this.Disablebutton; }
  getEnablebutton() { return this.Enablebutton; }
  getUnlockbutton() { return this.Unlockbutton; }

async create(data) {
    await this.menus.clickUserManagement();
    await expect(this.newuser_button).toBeVisible();
    await this.newuser_button.click();

    await this.userid_field.waitFor({ state: 'visible' });
    await this.userid_field.fill(data.UserId);

    await this.emailid_field.waitFor({ state: 'visible' });
    await this.emailid_field.fill(data.Email);

    await this.firstname_field.waitFor({ state: 'visible' });
    await this.firstname_field.fill(data.FirstName);

    await this.lastname_field.waitFor({ state: 'visible' });
    await this.lastname_field.fill(data.LastName);

    await this.phoneno_field.waitFor({ state: 'visible' });
    await this.phoneno_field.fill(data.Phone);

    await this.password_field.waitFor({ state: 'visible' });
    await this.password_field.fill(data.Password);

    await this.file_input.setInputFiles('./Resources/1000003191.jpg');
    await this.Branchaccess_602.waitFor({ state: 'visible' });
    await this.Branchaccess_602.click();
    await this.Roleaccess_Admin.click();
}

async modify(createData, modifyData) {
    // Verify pre-filled values match what create() originally set
    await expect(this.firstname_field, 'First name not pre-filled').toHaveValue(createData.FirstName);
    await expect(this.lastname_field, 'Last name not pre-filled').toHaveValue(createData.LastName);
    await expect(this.phoneno_field, 'Phone number not pre-filled').toHaveValue(createData.Phone);
    await expect(this.emailid_field, 'Email not pre-filled').toHaveValue(createData.Email);

    // Apply only the fields present in modifyData
    if (modifyData.LastName) {
        await this.lastname_field.clear();
        await this.lastname_field.fill(modifyData.LastName);
    }
    if (modifyData.Phone) {
        await this.phoneno_field.clear();
        await this.phoneno_field.fill(modifyData.Phone);
    }
}

  async ClickDisableButton() {
    await expect(this.Disablebutton, 'Disable button is not displayed').toBeVisible();
    await this.Disablebutton.click();
  }

  async ClickEnableButton() {
    await expect(this.Enablebutton, 'Enable button is not displayed').toBeVisible();
    await this.Enablebutton.click();
  }

  async ClickUnlockButton() {
    await expect(this.Unlockbutton, 'Unlock button is not displayed').toBeVisible();
    await this.Unlockbutton.click();
  }

    async verifyValuesRevertedAfterReject(originalData) {
    await expect(this.lastname_value, 'Last Name value is not displayed').toBeVisible();
    await expect(this.lastname_value, 'Last Name did not revert to pre-modify value').toHaveText(originalData.LastName);

    await expect(this.phoneno_value, 'Phone Number value is not displayed').toBeVisible();
    await expect(this.phoneno_value, 'Phone Number did not revert to pre-modify value').toHaveText(originalData.Phone);
  }

  async clickUsersBreadcrumb() {
    await expect(this.usersBreadcrumb, 'Users breadcrumb is not displayed').toBeVisible();
    await this.usersBreadcrumb.click();
  }
}

module.exports = { UserPage };



