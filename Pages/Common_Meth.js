// Pages/Common_Meth.js
// =====================================================
// COMMON METHODS - PLAYWRIGHT POM
// Converted from Selenium Java Common_Methods.java
//
// WHAT GOES HERE?
// All shared reusable UI actions across all modules
// → Toast, Submit, Cancel, Approve, Reject, Search,
//   Pagination, Status bar, Record click
//
// WHAT MOVED OUT?
// → Date verification  → utils/helpers.js
// → File upload        → utils/helpers.js
// → URL check          → Pages/BasePage.js
// =====================================================

const { expect } = require('@playwright/test');
const { verifyDate } = require('../utils/helpers');
const testData = require('../Resources/testData.json');

class Common_Meth {

  /**
   * SELENIUM  → public Common_Methods(WebDriver driver) { PageFactory.initElements(...) }
   * PLAYWRIGHT→ constructor(page) — no PageFactory needed
   *             Locators are defined as page.locator() calls
   */
  constructor(page) {
    this.page = page;

    //______ Role dropown _____
    this.role_dropdown_container = page.locator("//div[@class='role-dropdown-cont']");
    this.role_dropdown_option = page.locator("//div[contains(@class,'opt-cont ng-star-inserted open')]");

    // ─── List Screen ─────────────────────────────────
    this.Paginationgreaterthanarrow = page.locator("//button[contains(@class,'next-btn')]");
    this.Itemperpage                = page.locator("//select[@id='items-per-page']");

    // ─── Status Bar ──────────────────────────────────
    this.ApprovestatusButtonicon       = page.locator("//span[text()='Approval Status']/following-sibling::span/i[text()=' verified ']");
    this.ApprovestatusButtonText       = page.locator("//span[text()='Approval Status']/following-sibling::span/span[normalize-space()='Approved']");
    this.PendingapprovalstatusButtonicon = page.locator("//span[text()='Approval Status']/following-sibling::span/i[normalize-space()='history_toggle_off']");
    this.PendingapprovalstatusButtonText = page.locator("//span[text()='Approval Status']/following-sibling::span/span[normalize-space()='Pending']");

    this.Createdbylabel    = page.locator("//span[text()='Created By :']");
    this.Createdbyvalue    = page.locator("//span[text()='Created By :']/following-sibling::span");
    this.CreatedDatelabel  = page.locator("//span[normalize-space()='Created Date :']");
    this.CreatedDatevalue  = page.locator("//span[text()='Created Date :']/following-sibling::span");
    this.Updatedbylabel    = page.locator("//span[normalize-space()='Updated By :']");
    this.Updatedbyvalue    = page.locator("//span[normalize-space()='Updated By :']/following-sibling::span");
    this.UpdatedDatelabel  = page.locator("//span[normalize-space()='Updated Date :']");
    this.UpdatedDatevalue  = page.locator("//span[normalize-space()='Updated Date :']/following-sibling::span");
    this.ApprovedBylabel   = page.locator("//span[normalize-space()='Approved By :']");
    this.ApprovedByvalue   = page.locator("//span[normalize-space()='Approved By :']/following-sibling::span");
    this.ApprovedDatelabel = page.locator("//span[normalize-space()='Approved Date :']");
    this.ApprovedDatevalue = page.locator("//span[normalize-space()='Approved Date :']/following-sibling::span");
    this.RecordVersionlabel = page.locator("//span[normalize-space()='Record Version :']");
    this.RecordVersionvalue = page.locator("//span[normalize-space()='Record Version :']/following-sibling::span");
    this.Statusarrowright  = page.locator("//i[text()=' keyboard_arrow_right ']");

    // ─── Approve / Reject / Modify / Delete───────────────────
    this.RejectButtonicon  = page.locator("//i[normalize-space()='close']");
    this.RejectButtonText  = page.locator("//span[text()='Reject']");
    this.ApproveButtonicon = page.locator("//i[text()='check_circle']");
    this.ApproveButtonText = page.locator("//span[normalize-space()='Approve']");
    this.Modifybuttontext  = page.locator("//span[normalize-space()='Modify']");
    this.DeleteButtonicon  = pagr.locator("//i[text()='delete']");
    this.Deletebutton      = page.locator("//span[@data-testid='delete-btn']");


    // ─── Submit Popup ─────────────────────────────────
    this.Submitbutton            = page.locator("//span[@data-testid='submit-user-form']");
    this.Submitpopup             = page.locator("//div[contains(@class, 'p-dialog-content ng-star-inserted')]");
    this.PositiveConfirmationIcon = page.locator("//img[@src='assets/images/positive-confirmation.svg']");
    this.Affirmationtext         = page.locator("//span[text()='Affirmation']");
    this.Doyouwishtoproceedtext  = page.locator("//span[text()='Do you wish to proceed?']");
    this.NoGoBackButton          = page.locator("//button[text()='No, Go Back']");
    this.YesConfirmButton        = page.locator("//button[text()=' Yes, Confirm ']");

    // ─── Cancel Popup ────────────────────────────────
    this.Cancelbutton            = page.locator("//span[text()='Cancel']");
    this.cancelpopup             = page.locator("//div[contains(@class, 'p-dialog-content ng-star-inserted')]");
    this.NegativeConfirmationIcon = page.locator("//img[@src='assets/images/negative-confirmation.svg']");

    // ─── Generic Popup ───────────────────────────────
    this.popup      = page.locator("//div[contains(@class, 'p-dialog-content ng-star-inserted')]");
    this.closepopup = page.locator("//span[text()='close']");

    // ─── Toast ───────────────────────────────────────
    // SELENIUM  → @FindBy(xpath="//div[@data-pc-section='content']") WebElement ToastContainer
    // PLAYWRIGHT→ this.ToastContainer = page.locator(...)
    this.ToastContainer   = page.locator("//div[@data-pc-section='content']");
    this.ToastText        = page.locator("//div[@data-pc-section='summary']");
    this.Successfullymsg  = page.locator("//div[@data-pc-section='detail']");
    this.CloseToasticon   = page.locator("//button[@data-pc-section='closebutton']");
    this.SuccessToasticon = page.locator("//checkicon[contains(@class,'p-component p-iconwrapper')]/parent::span");
    this.CancelToasticon  = page.locator("//timescircleicon[contains(@class,'p-component p-iconwrapper')]/parent::span");
    this.WarningToasticon = page.locator("//exclamationtriangleicon[contains(@class,'p-component p-iconwrapper')]/parent::span");

    // ─── List / Search ───────────────────────────────
    this.etsearch        = page.locator("//input[@placeholder='Search Here...']");
    this.CloseSearchField = page.locator("//i[text()='close']");
    this.etapproved      = page.locator("//span[normalize-space()='Approved Records :']");
    this.etpendingrecords = page.locator("//span[normalize-space()='Pending Records :']");
    this.etcustprofile   = page.locator("(//div[contains(@class,'each-section clickable-row')])");
    this.firstRecordName = page.locator("//span[@class='main-label']");

    // ─── Status Cards ────────────────────────────────
    this.ncapproved      = page.locator("//span[normalize-space()='Approved Records :']");
    this.ncpendingrecords = page.locator("//span[normalize-space()='Pending Records :']");

    //------Role dropdown-------------------------
    this.role_dropdown = page.locator("//div[@data-pc-section='dropdown']");
    
  }

  //__________Methods_______________
  async RoleDropdown(Role) {
  await this.role_dropdown_container.click();
  await expect(this.role_dropdown_option).toBeVisible();

  const roleOption = this.page.getByTestId(`${Role.toLowerCase()}-option`);
  await expect(roleOption, `${Role} is not displayed`).toBeVisible();
  await roleOption.click();
}
    
  

  // ─────────────────────────────────────────────────────
  // TOAST ICON GETTERS
  // SELENIUM  → public WebElement getSuccessToasticon() { return SuccessToasticon; }
  // PLAYWRIGHT→ getSuccessToasticon() { return this.SuccessToasticon; }
  // Same concept! Just JS syntax
  // ─────────────────────────────────────────────────────
  getSuccessToasticon() { 
    return this.SuccessToasticon;
   }
  getCancelToasticon()  { 
    return this.CancelToasticon;  }
  getWarningToasticon() { 
    return this.WarningToasticon; }

  // ─────────────────────────────────────────────────────
  // TOAST VERIFICATION
  // SELENIUM  → wait.until(visibilityOf) + Assert.assertTrue + Assert.assertEquals
  // PLAYWRIGHT→ waitFor({ state: 'visible' }) + expect().toBeVisible() + expect().toHaveText()
  // ─────────────────────────────────────────────────────
  async Toast(iconLocator, Title, Msg) {
    // SELENIUM  → wait.until(ExpectedConditions.visibilityOf(ToastContainer))
    // PLAYWRIGHT→ await locator.waitFor({ state: 'visible' })
    await this.ToastContainer.waitFor({ state: 'visible' });
    await iconLocator.waitFor({ state: 'visible' });
    await expect(iconLocator).toBeVisible({ message: 'Icon is not displayed' });

    await this.ToastText.waitFor({ state: 'visible' });
    await expect(this.ToastText).toBeVisible({ message: `${Title} toast text is not displayed` });

    // SELENIUM  → Assert.assertEquals(ToastText.getText().trim(), Title)
    // PLAYWRIGHT→ await expect(locator).toHaveText(Title)
    await expect(this.ToastText).toHaveText(Title);

    await this.Successfullymsg.waitFor({ state: 'visible' });
    await expect(this.Successfullymsg).toBeVisible({ message: `${Msg} toast description is not displayed` });
    await expect(this.Successfullymsg).toHaveText(Msg);

    await expect(this.CloseToasticon).toBeVisible({ message: 'Close icon is not displayed' });
    await this.CloseToasticon.click();
  }

  // ─────────────────────────────────────────────────────
  // SUBMIT POPUP
  // SELENIUM  → switch(Choose) { case "YesConfirmButton": ... }
  // PLAYWRIGHT→ Same switch logic, just async/await
  // ─────────────────────────────────────────────────────
  async ClickSubmit(Choose) {
    await this.Submitbutton.waitFor({ state: 'visible' });
    await expect(this.Submitbutton).toBeVisible({ message: 'Submitbutton is not displayed' });
    await this.Submitbutton.click();

    await this.Submitpopup.waitFor({ state: 'visible' });
    await expect(this.Submitpopup).toBeVisible({ message: 'Submitpopup is not displayed' });

    await this.PositiveConfirmationIcon.waitFor({ state: 'visible' });
    await expect(this.PositiveConfirmationIcon).toBeVisible({ message: 'PositiveConfirmationIcon is not displayed' });

    switch (Choose) {
      case 'NoGoBackButton':
        await this.NoGoBackButton.waitFor({ state: 'visible' });
        await expect(this.NoGoBackButton).toBeVisible({ message: 'NoGoBackButton is not displayed' });
        await this.NoGoBackButton.click();
        break;

      case 'YesConfirmButton':
        await this.YesConfirmButton.waitFor({ state: 'visible' });
        await expect(this.YesConfirmButton).toBeVisible({ message: 'YesConfirmButton is not displayed' });
        await this.YesConfirmButton.click();
        break;

      default:
        // SELENIUM  → Assert.fail("Invalid option passed: " + Choose)
        // PLAYWRIGHT→ throw new Error(...)
        throw new Error(`Invalid option passed: ${Choose}`);
    }
  }

  // ─────────────────────────────────────────────────────
  // CANCEL POPUP
  // ─────────────────────────────────────────────────────
  async Clickcancelbutton(Choose, URL, URLText) {
    await this.Cancelbutton.waitFor({ state: 'visible' });
    await expect(this.Cancelbutton).toBeVisible({ message: 'Cancelbutton is not displayed' });
    await this.Cancelbutton.click();

    await this.cancelpopup.waitFor({ state: 'visible' });
    await expect(this.cancelpopup).toBeVisible({ message: 'cancelpopup is not displayed' });

    await this.NegativeConfirmationIcon.waitFor({ state: 'visible' });
    await expect(this.NegativeConfirmationIcon).toBeVisible({ message: 'NegativeConfirmationIcon is not displayed' });

    switch (Choose) {
      case 'NoGoBackButton':
        await this.NoGoBackButton.waitFor({ state: 'visible' });
        await expect(this.NoGoBackButton).toBeVisible({ message: 'NoGoBackButton is not displayed' });
        await this.NoGoBackButton.click();
        break;

      case 'YesConfirmButton':
        await this.YesConfirmButton.waitFor({ state: 'visible' });
        await expect(this.YesConfirmButton).toBeVisible({ message: 'YesConfirmButton is not displayed' });
        await this.YesConfirmButton.click();

        // SELENIUM  → wait.until(ExpectedConditions.urlContains(URL))
        //             Assert.assertTrue(driver.getCurrentUrl().contains(URL))
        // PLAYWRIGHT→ await expect(page).toHaveURL(new RegExp(URL))
        await expect(this.page).toHaveURL(new RegExp(URL), {
          message: `User not navigated to ${URLText} list!`,
        });
        break;

      default:
        throw new Error(`Invalid option passed: ${Choose}`);
    }
  }

  // ─────────────────────────────────────────────────────
  // APPROVE / REJECT / MODIFY
  // ─────────────────────────────────────────────────────
  async ClickRejectButton() {
    await this.RejectButtonicon.waitFor({ state: 'visible' });
    await expect(this.RejectButtonicon).toBeVisible({ message: 'Reject Button icon is not displayed' });
    await this.RejectButtonText.waitFor({ state: 'visible' });
    await expect(this.RejectButtonText).toBeVisible({ message: 'Reject Button Text is not displayed' });
    await this.RejectButtonText.click();
  }

  async ClickApproveButton() {
    await this.ApproveButtonicon.waitFor({ state: 'visible' });
    await expect(this.ApproveButtonicon).toBeVisible({ message: 'Approve Button icon is not displayed' });
    await this.ApproveButtonText.waitFor({ state: 'visible' });
    await expect(this.ApproveButtonText).toBeVisible({ message: 'Approve Button Text is not displayed' });
    await this.ApproveButtonText.click();
  }

  async ClickModifyButton() {
    await this.Modifybuttontext.waitFor({ state: 'visible' });
    await expect(this.Modifybuttontext).toBeVisible({ message: 'Modify button is not displayed' });
    await this.Modifybuttontext.click();
  }

  async ClickDeleteButton()
  {
    await this.DeleteButtonicon.waitFor({ state: 'visible' });
    await expect(this.DeleteButtonicon).toBeVisible({ message: 'Delete Button icon is not displayed' });
    await this.Deletebutton.waitFor({ state: 'visible' });
    await expect(this.Deletebutton).toBeVisible({ message: 'Delete button is not displayed' });
    await this.Deletebutton.click();
  }

  // Pass methods (return locators for assertion in tests)
  async PassReject() {
    await this.RejectButtonText.waitFor({ state: 'visible' });
    await expect(this.RejectButtonText).toBeVisible({ message: 'RejectButtonText is not displayed' });
    return this.RejectButtonText;
  }

  async PassApprove() {
    await this.ApprovestatusButtonText.waitFor({ state: 'visible' });
    await expect(this.ApprovestatusButtonText).toBeVisible({ message: 'ApproveButtonText is not displayed' });
    return this.ApprovestatusButtonText;
  }

  async PassSubmitbutton() {
    await this.Submitbutton.waitFor({ state: 'visible' });
    await expect(this.Submitbutton).toBeVisible({ message: 'Submitbutton is not displayed' });
    return this.Submitbutton;
  }

  // ─────────────────────────────────────────────────────
  // PAGINATION
  // SELENIUM  → Thread.sleep(300) inside while loop
  // PLAYWRIGHT→ await page.waitForTimeout(300)
  //             But better: waitFor({ state: 'visible' })
  // ─────────────────────────────────────────────────────
  async Clickandselect_Itemperpage(number) {
    await this.Itemperpage.waitFor({ state: 'visible' });
    await expect(this.Itemperpage).toBeVisible({ message: 'Itemperpage is not displayed' });

    // SELENIUM  → Select s = new Select(Itemperpage); s.selectByIndex(number)
    // PLAYWRIGHT→ await locator.selectOption({ index: number })
    await this.Itemperpage.selectOption({ index: number });
  }

  async ClickPaginationRight() {
    await this.Paginationgreaterthanarrow.waitFor({ state: 'visible' });
    await expect(this.Paginationgreaterthanarrow).toBeVisible({ message: 'Paginationgreaterthanarrow is not displayed' });

    // SELENIUM  → while(isEnabled()) { click(); Thread.sleep(300); }
    // PLAYWRIGHT→ while(isEnabled()) { click(); waitForTimeout(300); }
    while (await this.Paginationgreaterthanarrow.isEnabled()) {
      await this.Paginationgreaterthanarrow.click();
      await this.page.waitForTimeout(300); // allow DOM to update
    }
  }

  // ─────────────────────────────────────────────────────
  // SEARCH
  // SELENIUM  → etsearch.sendKeys(data)
  // PLAYWRIGHT→ await this.etsearch.fill(data)
  // ─────────────────────────────────────────────────────
  async Searchrecord(data) {
    console.log(data);
    await this.etsearch.waitFor({ state: 'visible' });
    await expect(this.etsearch).toBeVisible({ message: 'SearchField is not displayed' });
    await this.etsearch.fill(data);
  }

  // ─────────────────────────────────────────────────────
  // STATUS CARDS
  // ─────────────────────────────────────────────────────
  async ClickApprovedRecordStatuscard() {
    await this.ncapproved.waitFor({ state: 'visible' });
    await expect(this.ncapproved).toBeVisible({ message: 'Approved Records Statuscard is not displayed' });
    await this.ncapproved.click();
  }

  async ClickPendingRecordsStatuscard() {
    await this.ncpendingrecords.waitFor({ state: 'visible' });
    await expect(this.ncpendingrecords).toBeVisible({ message: 'Pending Records Statuscard is not displayed' });
    await this.ncpendingrecords.click();
  }

  // ─────────────────────────────────────────────────────
  // CLICK RECORD BY NAME
  // SELENIUM  → driver.findElement(By.xpath("//span[@class='main-label' and text()='"+Recordname+"']"))
  // PLAYWRIGHT→ page.locator(`//span[@class='main-label' and text()='${Recordname}']`)
  //             Template literals replace Java string concat!
  // ─────────────────────────────────────────────────────
  async ClickRecord(Recordname) {
    const record = this.page.locator(`//span[@class='main-label' and text()='${Recordname}']`);
    await record.waitFor({ state: 'visible' });
    await expect(record).toBeVisible({ message: 'Record is not displayed' });
    await record.click();
  }

  // ─────────────────────────────────────────────────────
  // CLICK RECORD FROM APPROVED OR PENDING TAB
  // SELENIUM  → for(WebElement record : firstRecordName) { if(record.getText().equals(data)) }
  // PLAYWRIGHT→ const count = await locator.count()
  //             for loop with locator.nth(i).textContent()
  // ─────────────────────────────────────────────────────
  async clickRecordFromApprovedOrPending(data) {
    // Click Pending tab first
    await this.page.waitForTimeout(1000);
    await this.etpendingrecords.waitFor({ state: 'visible' });
    await this.etpendingrecords.click();

    let recordFound = false;
    const pendingCount = await this.firstRecordName.count();

    for (let i = 0; i < pendingCount; i++) {
      const text = (await this.firstRecordName.nth(i).textContent()).trim();
      if (text === data) {
        await this.firstRecordName.nth(i).click();
        recordFound = true;
        break;
      }
    }

    // If not found in Pending, check Approved tab
    if (!recordFound) {
      console.log('Record not found in Pending records tab');
      await this.etapproved.click();

      const approvedCount = await this.firstRecordName.count();
      for (let i = 0; i < approvedCount; i++) {
        const text = (await this.firstRecordName.nth(i).textContent()).trim();
        if (text === data) {
          console.log(`Record found in Approved tab: ${text}`);
          recordFound = true;
          break;
        }
      }
    }
  }

  // ─────────────────────────────────────────────────────
  // STATUS BAR VERIFICATIONS
  // ─────────────────────────────────────────────────────
  async VerifyStatusButtonApprove() {
    await this.ApprovestatusButtonicon.waitFor({ state: 'visible' });
    await expect(this.ApprovestatusButtonicon).toBeVisible({ message: 'Approved Status button icon is not displayed' });
    await this.ApprovestatusButtonText.waitFor({ state: 'visible' });
    await expect(this.ApprovestatusButtonText).toBeVisible({ message: 'ApproveStatus button text is not displayed' });

    // SELENIUM  → Assert.assertTrue(text.contains("Approved"))
    // PLAYWRIGHT→ await expect(locator).toContainText('Approved')
    await expect(this.ApprovestatusButtonText).toContainText('Approved');
  }

  async VerifyStatusButtonPending() {
    await this.PendingapprovalstatusButtonicon.waitFor({ state: 'visible' });
    await expect(this.PendingapprovalstatusButtonicon).toBeVisible({ message: 'PendingStatus button icon is not displayed' });
    await this.PendingapprovalstatusButtonText.waitFor({ state: 'visible' });
    await expect(this.PendingapprovalstatusButtonText).toBeVisible({ message: 'PendingStatus button text is not displayed' });
    await expect(this.PendingapprovalstatusButtonText).toContainText('Pending');
  }

  async VerifyActive_or_InactiveStatusButtonpending() {
    await this.PendingapprovalstatusButtonicon.waitFor({ state: 'visible' });
    await expect(this.PendingapprovalstatusButtonicon).toBeVisible({ message: 'PendingStatus icon is not displayed' });
    await this.PendingapprovalstatusButtonText.waitFor({ state: 'visible' });
    await expect(this.PendingapprovalstatusButtonText).toBeVisible({ message: 'PendingStatus button is not displayed' });
    await expect(this.PendingapprovalstatusButtonText).toContainText('Pending');
  }

  async ClickStatus() {
    await this.Statusarrowright.waitFor({ state: 'visible' });
    await expect(this.Statusarrowright).toBeVisible({ message: 'Status arrowright is not displayed' });
    await this.Statusarrowright.click();
    await this.Statusarrowright.waitFor({ state: 'visible' });
    await this.Statusarrowright.click();
  }

  async ClickStatus_verify_lables_values_statusbar() {
    await this.Statusarrowright.waitFor({ state: 'visible' });
    await expect(this.Statusarrowright).toBeVisible({ message: 'Status arrowright is not displayed' });
    await this.Statusarrowright.click();

    // Verify Created By label + value
    await expect(this.Createdbylabel).toBeVisible({ message: 'Createdbylabel is not displayed' });
    await expect(this.Createdbyvalue).toBeVisible({ message: 'Createdbyvalue is not displayed' });

    // SELENIUM  → Assert.assertEquals(ConfigReader.get("Admin1"), Createdbyvalue)
    // PLAYWRIGHT→ await expect(locator).toHaveText(testData.Admin1)
    await expect(this.Createdbyvalue).toHaveText(testData.Admin1);

    // Verify Created Date label + value
    await expect(this.CreatedDatelabel).toBeVisible({ message: 'CreatedDatelabel is not displayed' });
    await expect(this.CreatedDatevalue).toBeVisible({ message: 'CreatedDatevalue is not displayed' });

    // SELENIUM  → date_verification(CreatedDatevalue)
    // PLAYWRIGHT→ moved to utils/helpers.js → verifyDate()
    await verifyDate(this.CreatedDatevalue);

    // Verify Updated By / Date
    await expect(this.Updatedbylabel).toBeVisible({ message: 'Updatedbylabel is not displayed' });
    await expect(this.Updatedbyvalue).toBeVisible({ message: 'Updatedbyvalue is not displayed' });
    await expect(this.UpdatedDatelabel).toBeVisible({ message: 'UpdatedDatelabel is not displayed' });
    await expect(this.UpdatedDatevalue).toBeVisible({ message: 'UpdatedDatevalue is not displayed' });

    // Verify Approved By / Date
    await expect(this.ApprovedBylabel).toBeVisible({ message: 'ApprovedBylabel is not displayed' });
    await expect(this.ApprovedByvalue).toBeVisible({ message: 'ApprovedByvalue is not displayed' });
    await expect(this.ApprovedDatelabel).toBeVisible({ message: 'ApprovedDatelabel is not displayed' });
    await expect(this.ApprovedDatevalue).toBeVisible({ message: 'ApprovedDatevalue is not displayed' });

    // Verify Record Version
    await expect(this.RecordVersionlabel).toBeVisible({ message: 'RecordVersionlabel is not displayed' });
    await expect(this.RecordVersionvalue).toBeVisible({ message: 'RecordVersionvalue is not displayed' });

    // Close status bar
    await this.Statusarrowright.waitFor({ state: 'visible' });
    await this.Statusarrowright.click();
  }

  // ─────────────────────────────────────────────────────
  // POPUP
  // ─────────────────────────────────────────────────────
  async popupisDisplayed() {
    await this.popup.waitFor({ state: 'visible' });
    await expect(this.popup).toBeVisible({ message: 'popup is not displayed' });
  }

  async closePopup() {
    await this.closepopup.waitFor({ state: 'visible' });
    await expect(this.closepopup).toBeVisible({ message: 'closepopup is not displayed' });
    await this.closepopup.click();
  }

  // ─────────────────────────────────────────────────────
  // REFRESH
  // SELENIUM  → driver.navigate().refresh()
  // PLAYWRIGHT→ await page.reload()
  // ─────────────────────────────────────────────────────
  async Refresh() {
    await this.page.reload();
  }

  
  
}

module.exports = { Common_Meth };