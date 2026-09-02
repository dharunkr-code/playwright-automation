const { expect } = require('@playwright/test');
const { Menus } = require('../Pages/Menus.js');
class RolePage {
  constructor(page) {
    this.page = page;
    this.menus = new Menus(page);

    this.logo = page.getByRole('img', { name: 'WeEngage' });
    this.Campaignbutton = page.getByRole('button', { name: '1' });

    this.NewRole = page.locator("//span[text()='New Role']");
    this.RoleID = page.locator("//span[text()='Role ID']/parent::label/parent::div/following-sibling::div/input");
    this.Application = page.locator("//span[text()='Application']/parent::label/parent::div/following-sibling::div/select");
    this.RoleType = page.locator("//span[text()='Role Type']/parent::label/parent::div/following-sibling::div/select");
    this.Description = page.locator("//span[text()='Role Description']/parent::label/parent::div/following-sibling::div/textarea");
    this.CustomerManagementViewaccess = page.locator("(//td[text()='Customer Management']/following-sibling::td/label)[1]");
    this.rolebreadgreams = page.locator("//span[@class='remaining-bc ng-star-inserted']");



    }
async Create() {
    await this.menus.clickUserManagement();
    await this.menus.Click_Role();
    await expect(this.NewRole).toBeVisible();
    await this.NewRole.click();
}

async NewRole(rolename) {

    await expect(this.RoleID).toBeVisible();
    await this.RoleID.fill(rolename);

    await expect(this.Application).toBeVisible();
    await this.Application.selectOption({ index: 1 });

    await expect(this.RoleType).toBeVisible();
    await this.RoleType.selectOption({ index: 1 });

    await expect(this.Description).toBeVisible();
    await this.Description.fill("Demo role for Testing");

    await expect(this.CustomerManagementViewaccess).toBeVisible();
    await this.CustomerManagementViewaccess.click();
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