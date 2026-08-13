import { expect } from '@playwright/test';

export default class LoginPage {

    constructor(page) {
        this.page = page;

    //New Theme
    this.etNewTheme = page.locator("//span[contains(@class, 'btn-text')]");
    this.themeNameInput = page.locator("//input[contains(@class,'ng-invalid')]");
    this.themeNameMandatory = page.locator(
      "//span[text()='Theme Name']/following-sibling::span[contains(@class,'mandatory')]"
    );
    this.fileInput = page.locator("#we-file");
    this.emailThemeTextarea = page.locator("//div[@class='angular-editor-textarea']");
    this.emailThemeMandatory = page.locator(
      "//span[text()='Email Theme']/following-sibling::span[text()='*']"
    );

    //Search
    this.searchInput = page.locator("//input[@placeholder='Search Here...']");
    this.closeSearchField = page.locator("//i[text()='close']");

    //Record Counts
    this.approvedRecords = page.locator("//span[normalize-space()='Approved Records :']");
    this.pendingRecords = page.locator("//span[normalize-space()='Pending Records :']");

    //First record selection
    this.firstCustomerProfile = page.locator(
      "(//div[contains(@class, 'each-section clickable-row')])[1]"
    );

    //Expand / Collapse
    this.statusArrowRight = page.locator("//i[text()='keyboard_arrow_right']");
    this.statusArrowDown = page.locator("//i[text()='keyboard_arrow_down']");

    //Download
    this.downloadTheme = page.locator("//i[normalize-space()='download_2']");

    //Modify
    this.modifyButton = page.locator("//span[normalize-space()='Modify']");

    //Breadcrumb
    this.emailThemeBreadcrumb = page.locator("//span[contains(@class, 'remaining-bc')]");

    //Pagination
    this.paginationNext = page.locator("//button[contains(@class,'next-btn')]");
    this.itemsPerPage = page.locator("#items-per-page");

    //Warning msg
    this.warning_msg_Themename = page.locator("//span[text()='Theme Name']/parent::span/parent::div/parent::div/parent::div/parent::app-we-input/following-sibling::span[text()=' Name is required ']");
    this.warning_msg_EmailTheme = page.locator("//span[text()='Email Theme']/parent::span/parent::div/parent::div/parent::div/parent::app-we-input/following-sibling::span[text()=' Theme is required ']");
    }

    //Click New Email Theme (Critical)
    async clickNewEmailTheme() {
    await expect(this.etNewTheme, "New Email Theme button is not visible").toBeVisible();
    await this.etNewTheme.click();
    }

    //Validate & Fill Email Theme Details
    async validateEmailThemeDetails() {
        await expect(this.themeNameInput, "Theme Name field is not visible").toBeVisible();
        await expect.soft(this.themeNameMandatory,"Theme Name mandatory symbol is not visible").toBeVisible();
        const themeName = `Testing${Math.floor(10000 + Math.random() * 90000)}`;
        await this.themeNameInput.fill(themeName);
        await expect(this.fileInput, "File input is not visible").toBeVisible();
        await this.fileInput.setInputFiles("src/test/resources/emailable-report 4.html");
        await expect.soft(this.emailThemeMandatory,"Email Theme mandatory symbol is not visible").toBeVisible();
        const text = await this.emailThemeTextarea.textContent();
        if (text && text.trim().length > 0) {
        console.log("Textarea contains text");
        } else {
        console.log("Textarea is empty");
        }
    }
}
