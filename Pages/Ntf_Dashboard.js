import { expect } from "@playwright/test";
import test from "node:test";

export default class Ntf_Dashboard{

    constructor(page){
        this.page = page;
        this.Roledropdown = page.locator("//div[@class='role-dropdown-cont']");
        this.NotificationManager = page.locator("//div[text()=' Notification Manager ']");
    }
    async Dropdown()
    {
        await except(this.Roledropdown,"The role dropdown is not visible").toBeVisible();
        await this.Roledropdown.click();
        await except(this.NotificationManager,"The role Notification manager option is not visible").toBeVisible();
        await this.NotificationManager.click();
    }

    
}
