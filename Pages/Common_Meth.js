import { expect } from '@playwright/test';

export default class Common_Meth {

    constructor(page) {
        this.page = page;

        //Toast
        this.toastContainer = page.locator("//div[@data-pc-section='content']");
        this.toastMSG = page.locator("//div[@data-pc-section='summary']");
        this.toastDesc = page.locator("//div[@data-pc-section='detail']");
        this.toasticon = page.locator("//span[@data-pc-section='icon']");
        this.toastCancel = page.locator("//button[@data-pc-section='closebutton']");
    }

     async popup(Summary, Description)
    {
        await expect(this.toastContainer).toBeVisible();
        await expect(this.toastMSG).toBeVisible();
        await expect(this.toastMSG).toHaveText(Summary);// Login 
        await expect(this.toastDesc).toBeVisible();
        await expect(this.toastDesc).toHaveText(Description);//Login Successful
        await expect(this.toasticon).toBeVisible();
        await expect(this.toastCancel).toBeVisible();
    }

     async URLCheck(expectedUrl)
    {
       await expect(this.page).toHaveURL(expectedUrl);
    }
}