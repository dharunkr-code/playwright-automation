const { expect } = require('@playwright/test');
const { Menus } = require('../Pages/Menus.js');
class RolePage {
  constructor(page) {
    this.page = page;
    this.menus = new Menus(page);

    this.logo = page.getByRole('img', { name: 'WeEngage' });
    this.Campaignbutton = page.getByRole('button', { name: '1' });

    this.NewRole = page.locator("//span[text()=' New Role ']");
    this.newroleicon = page.locator("//i[text()='add']");
    this.RoleID = page.locator("//input[@data-testid='role-name-input']");
    this.roleTypeDropdown = page.locator("//select[@data-testid='select-role-type']");
    this.Description = page.locator("//textarea[@data-testid='role-description']");
    this.Selectall_Viewaccess = page.locator("//span[@data-testid='role-view-access-header-checkbox']");
    this.Selectall_Createaccess = page.locator("//span[@data-testid='role-create-access-header-checkbox']");
    this.selectall_Approveaccess = page.locator("//span[@data-testid='role-approve-access-header-checkbox']");
    this.rolebreadgreams = page.locator("//span[@data-testid='roles-remaining-breadcrumb']");



    }
async Create(rolename, roleName) {
    await this.menus.clickUserManagement();
    await this.menus.Click_Role();

    await expect(this.newroleicon).toBeVisible();
    await expect(this.NewRole).toBeVisible();
    await this.NewRole.click();


    await expect(this.RoleID).toBeVisible();
    await this.RoleID.fill(rolename);

    await expect(this.roleTypeDropdown, 'Role type dropdown is not displayed').toBeVisible();

    // Wait for actual <option> elements to be populated before selecting
    await expect.poll(async () => {
        return await this.roleTypeDropdown.locator('option').count();
    }, { timeout: 10000, message: 'Role type dropdown never populated with options' })
    .toBeGreaterThan(1); // >1 because there's usually a disabled "Select" placeholder option too

    await this.roleTypeDropdown.selectOption({ label: roleName });

    await expect(this.Description).toBeVisible();
    await this.Description.fill("Demo role for Testing");

    await expect(this.Selectall_Viewaccess).toBeVisible();
    await this.Selectall_Viewaccess.click();
    
    await expect(this.Selectall_Createaccess).toBeVisible();
    await this.Selectall_Createaccess.click();
    
    await expect(this.selectall_Approveaccess).toBeVisible();
    await this.selectall_Approveaccess.click();
}

  async modify() {
    await this.Description.waitFor({ state: 'visible' });
    await this.Description.clear();
    await this.Description.fill("For testing");
  }

async ClickRoleBreadgrums() {
    await expect(this.rolebreadgreams).toBeVisible();
    await this.rolebreadgreams.click();
}

  }

module.exports = { RolePage };