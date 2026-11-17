const { expect } = require('@playwright/test');
const { verifyDate } = require('../utils/helpers');
const testData = require('../Resources/testData.json');
const { BasePage } = require('./BasePage');


class Common_Meth {
  constructor(page) {
    this.page = page;
    this.Base_Page = new BasePage(page);
    // ─── Pagination / Record Count ──────────────────
    this.ShowingCountText = page.locator("//div[contains(@class,'count-det')]//span[contains(@class,'count-msg')]");
    this.PageNumberButtons = page.locator("//div[contains(@class,'pages-cont')]//button[contains(@class,'page-btns')]");
    this.ApprovedRecordsValue = page.locator("//span[contains(@class,'value') and @data-testid='record-status-card-approved']");
    this.PendingRecordsValue = page.locator("//span[contains(@class,'value') and @data-testid='record-status-card-pending']");

    //--------------------

    this.role_dropdown_container = page.locator("//div[@class='role-dropdown-cont']");
    this.role_dropdown_option = page.locator("//div[contains(@class,'opt-cont ng-star-inserted open')]");

    this.Paginationgreaterthanarrow = page.locator("//button[contains(@class,'next-btn')]");
    this.Itemperpage = page.locator("//select[@id='items-per-page']");

    this.ApprovestatusButtonicon = page.locator("//span[text()='Approval Status']/following-sibling::span/i[text()=' verified ']");
    this.ApprovestatusButtonText = page.locator("//span[text()='Approval Status']/following-sibling::span/span[normalize-space()='Approved']");
    this.PendingapprovalstatusButtonicon = page.locator("//span[text()='Approval Status']/following-sibling::span/i[normalize-space()='history_toggle_off']");
    this.PendingapprovalstatusButtonText = page.locator("//span[text()='Approval Status']/following-sibling::span/span[normalize-space()='Pending']");

    this.Createdbylabel = page.locator("//span[text()='Created By :']");
    this.Createdbyvalue = page.locator("//span[text()='Created By :']/following-sibling::span");
    this.CreatedDatelabel = page.locator("//span[normalize-space()='Created Date :']");
    this.CreatedDatevalue = page.locator("//span[text()='Created Date :']/following-sibling::span");
    this.Updatedbylabel = page.locator("//span[normalize-space()='Updated By :']");
    this.Updatedbyvalue = page.locator("//span[normalize-space()='Updated By :']/following-sibling::span");
    this.UpdatedDatelabel = page.locator("//span[normalize-space()='Updated Date :']");
    this.UpdatedDatevalue = page.locator("//span[normalize-space()='Updated Date :']/following-sibling::span");
    this.ApprovedBylabel = page.locator("//span[normalize-space()='Approved By :']");
    this.ApprovedByvalue = page.locator("//span[normalize-space()='Approved By :']/following-sibling::span");
    this.ApprovedDatelabel = page.locator("//span[normalize-space()='Approved Date :']");
    this.ApprovedDatevalue = page.locator("//span[normalize-space()='Approved Date :']/following-sibling::span");
    this.RecordVersionlabel = page.locator("//span[normalize-space()='Record Version :']");
    this.RecordVersionvalue = page.locator("//span[normalize-space()='Record Version :']/following-sibling::span");
    this.Statusarrowright = page.locator("//i[text()=' keyboard_arrow_right ']");

    this.RejectButtonicon = page.locator("//i[normalize-space()='close']");
    this.RejectButtonText = page.locator("//span[text()=' Reject ']");
    this.ApproveButtonicon = page.locator("//i[text()='check_circle']");
    this.ApproveButtonText = page.locator("//span[normalize-space()='Approve']");
    this.Modifybuttontext = page.locator("//span[normalize-space()='Modify']");
    this.DeleteButtonicon = page.locator("//i[text()='delete']");
    this.Deletebutton = page.locator("//span[@data-testid='delete-btn']");

    this.Submitbutton = page.locator("//span[contains(@data-testid,'submit')]");
    this.Submitpopup = page.locator("//div[contains(@class, 'p-dialog-content ng-star-inserted')]");
    this.PositiveConfirmationIcon = page.locator("//img[@src='assets/images/positive-confirmation.svg']");
    this.Affirmationtext = page.locator("//span[text()='Affirmation']");
    this.Doyouwishtoproceedtext = page.locator("//span[text()='Do you wish to proceed?']");
    this.NoGoBackButton = page.locator("//button[@data-testid='go-back-btn']");
    this.YesConfirmButton = page.locator("//button[@data-testid='confirm-btn']");

    this.Cancelbutton = page.locator("//span[text()='Cancel']");
    this.cancelpopup = page.locator("//div[contains(@class, 'p-dialog-content ng-star-inserted')]");
    this.NegativeConfirmationIcon = page.locator("//img[@src='assets/images/negative-confirmation.svg']");

    this.popup = page.locator("//div[contains(@class, 'p-dialog-content ng-star-inserted')]");
    this.closepopup = page.locator("//span[text()='close']");

    this.ToastContainer = page.locator("//div[contains(@data-pc-section,'content')]");////div[@data-pc-section='content']
    this.ToastText = page.locator("//div[@data-pc-section='summary']");
    this.Successfullymsg = page.locator("//div[@data-pc-section='detail']");
    this.CloseToasticon = page.locator("//button[@data-pc-section='closebutton']");
    this.SuccessToasticon = page.locator("//checkicon[contains(@class,'p-component p-iconwrapper')]/parent::span");
    this.CancelToasticon = page.locator("//timescircleicon[contains(@class,'p-component p-iconwrapper')]/parent::span");
    this.WarningToasticon = page.locator("//exclamationtriangleicon[contains(@class,'p-component p-iconwrapper')]/parent::span");

    this.etsearch = page.locator("//input[@placeholder='Search Here...']");
    this.CloseSearchField = page.locator("//i[text()='close']");
    this.etapproved = page.locator("//span[normalize-space()='Approved Records :']");
    this.etpendingrecords = page.locator("//span[normalize-space()='Pending Records :']");
    this.etcustprofile = page.locator("(//div[contains(@class,'each-section clickable-row')])");
    this.firstRecordName = page.locator("//span[@class='main-label']");

    this.ncpendingrecords = page.locator("//span[normalize-space()='Pending Records :']/ancestor::div[contains(@class,'each-card')]");
    this.ncapproved = page.locator("//span[normalize-space()='Approved Records :']/ancestor::div[contains(@class,'each-card')]");
    
    this.role_dropdown = page.locator("//div[@data-pc-section='dropdown']");

    //For same user approve reject locator
    this.Sauapprove_summary = page.locator("//div[text()=' FORBIDDEN ']");
    this.sauapprove_description = page.locator("//div[text()='Maker cannot approve the record']");
    this.saureject_summary = page.locator("//div[text()=' BUSINESS_RULE_VIOLATION ']");
    this.saureject_description = page.locator("//div[text()='Maker cannot reject the record']");
  }

  getPositiveConfirmationIcon() { return this.PositiveConfirmationIcon; }
  getNegativeConfirmationIcon() { return this.NegativeConfirmationIcon; }

  async RoleDropdown(Role) {
    await this.role_dropdown_container.click();
    await expect(this.role_dropdown_option).toBeVisible();
    const roleOption = this.page.getByTestId(`${Role.toLowerCase()}-option`);
    await expect(roleOption, `${Role} is not displayed`).toBeVisible();
    await roleOption.click();
  }

  getSuccessToasticon() { return this.SuccessToasticon; }
  getCancelToasticon() { return this.CancelToasticon; }
  getWarningToasticon() { return this.WarningToasticon; }
  getApproveButtonText() { return this.ApproveButtonText; }

  async Toast_approve_sameuser() {
    const toast = this.ToastContainer.last();
    await expect(this.CancelToasticon.last(), 'Icon is not displayed').toBeVisible();
    await expect(this.Sauapprove_summary.last()).toHaveText(" FORBIDDEN ");
    await expect(this.sauapprove_description.last()).toHaveText("Maker cannot approve the record");

    try {
        await this.CloseToasticon.last().click({ timeout: 3000 });
    } catch (err) {
        
    }
    await this.waitForAllToastsToClear();
}

  async Toast_reject_sameuser()
  {
    const toast = this.ToastContainer.last();
    await expect(this.CancelToasticon.last(), 'Icon is not displayed').toBeVisible();

    await expect(this.saureject_summary.last(), `saureject_summary toast text is not displayed`).toBeVisible();
    await expect(this.saureject_summary.last()).toHaveText(" BUSINESS_RULE_VIOLATION ");

    await expect(this.saureject_description.last(), `saureject_description is not displayed`).toBeVisible();
    await expect(this.saureject_description.last()).toHaveText("Maker cannot reject the record");
    try {
        await this.CloseToasticon.last().click({ timeout: 3000 });
    } catch (err) {
        
    }
    await this.waitForAllToastsToClear();
  }

  async Toast(iconLocator, Title, Msg) {
    const toast = this.ToastContainer.last();
    await toast.waitFor({ state: 'visible' });
    await expect(iconLocator, 'Icon is not displayed').toBeVisible();

    await expect(this.ToastText.last(), `${Title} toast text is not displayed`).toBeVisible();
    await expect(this.ToastText.last()).toHaveText(Title);

    await expect(this.Successfullymsg.last(), `${Msg} toast description is not displayed`).toBeVisible();
    await expect(this.Successfullymsg.last()).toHaveText(Msg);

    try {
        await this.CloseToasticon.last().click({ timeout: 3000 });
    } catch (err) {
        
    }
    await this.waitForAllToastsToClear();
}
async waitForAllToastsToClear(timeout = 15000) {
    await expect(this.ToastContainer).toHaveCount(0, { timeout });
}

  async ClickSubmit(Choose) {
    await expect(this.Submitbutton, 'Submitbutton is not displayed').toBeVisible();
    await this.Submitbutton.click();

    await expect(this.Submitpopup, 'Submitpopup is not displayed').toBeVisible();
    await expect(this.PositiveConfirmationIcon, 'PositiveConfirmationIcon is not displayed').toBeVisible();
    await expect(this.Doyouwishtoproceedtext,'Do you wish to proceed text is not displayed').toBeVisible();

    switch (Choose) {
      case 'NoGoBackButton':
        await expect(this.NoGoBackButton, 'NoGoBackButton is not displayed').toBeVisible();
        await this.NoGoBackButton.click();
        break;
      case 'YesConfirmButton':
        await expect(this.YesConfirmButton, 'YesConfirmButton is not displayed').toBeVisible();
        await this.YesConfirmButton.click();
        break;
      default:
        throw new Error(`Invalid option passed: ${Choose}`);
    }
  }

  async Clickcancelbutton(Choose, URL, URLText) {
    await expect(this.Cancelbutton, 'Cancelbutton is not displayed').toBeVisible();
    await this.Cancelbutton.click();

    await expect(this.cancelpopup, 'cancelpopup is not displayed').toBeVisible();
    await expect(this.NegativeConfirmationIcon, 'NegativeConfirmationIcon is not displayed').toBeVisible();
    await expect(this.Doyouwishtoproceedtext,'Do you wish to proceed text is not displayed').toBeVisible();

    switch (Choose) {
      case 'NoGoBackButton':
        await expect(this.NoGoBackButton, 'NoGoBackButton is not displayed').toBeVisible();
        await this.NoGoBackButton.click();
        break;
      case 'YesConfirmButton':
        await expect(this.YesConfirmButton, 'YesConfirmButton is not displayed').toBeVisible();
        await this.YesConfirmButton.click();
        await expect(this.page, `User not navigated to ${URLText} list!`).toHaveURL(new RegExp(URL));
        break;
      default:
        throw new Error(`Invalid option passed: ${Choose}`);
    }
  }

async Clickpopup(locator, Choose, icon) {
    await expect(locator, 'Popup button is not displayed').toBeVisible();
    await locator.click();
    await expect(icon, 'Icon is not displayed').toBeVisible();
    await expect(this.Doyouwishtoproceedtext,'Do you wish to proceed text is not displayed').toBeVisible();

    switch (Choose) {
      case 'NoGoBackButton':
        await expect(this.NoGoBackButton, 'NoGoBackButton is not displayed').toBeVisible();
        await this.NoGoBackButton.click();
        break;
      case 'YesConfirmButton':
        await expect(this.YesConfirmButton, 'YesConfirmButton is not displayed').toBeVisible();
        await this.YesConfirmButton.click();
        break;
      default:
        throw new Error(`Invalid option passed: ${Choose}`);
    }
  }

  async ClickRejectButton() {
    await expect(this.RejectButtonicon, 'Reject Button icon is not displayed').toBeVisible();
    await expect(this.RejectButtonText, 'Reject Button Text is not displayed').toBeVisible();
    await this.RejectButtonText.click();
  }

  async ClickApproveButton() {
    await expect(this.ApproveButtonicon, 'Approve Button icon is not displayed').toBeVisible();
    await expect(this.ApproveButtonText, 'Approve Button Text is not displayed').toBeVisible();
    await this.ApproveButtonText.click();
  }

  async ClickModifyButton() {
    await expect(this.Modifybuttontext, 'Modify button is not displayed').toBeVisible();
    await this.Modifybuttontext.click();
  }

  async ClickDeleteButton(Choose) {
    await expect(this.DeleteButtonicon, 'Delete Button icon is not displayed').toBeVisible();
    await expect(this.Deletebutton, 'Delete button is not displayed').toBeVisible();
    await this.Deletebutton.click();
    await expect(this.NegativeConfirmationIcon, 'NegativeConfirmationIcon is not displayed').toBeVisible();
    await expect(this.Doyouwishtoproceedtext,'Do you wish to proceed text is not displayed').toBeVisible();
    switch (Choose) {
      case 'NoGoBackButton':
        await expect(this.NoGoBackButton, 'NoGoBackButton is not displayed').toBeVisible();
        await this.NoGoBackButton.click();
        break;
      case 'YesConfirmButton':
        await expect(this.YesConfirmButton, 'YesConfirmButton is not displayed').toBeVisible();
        await this.YesConfirmButton.click();
        break;
      default:
        throw new Error(`Invalid option passed: ${Choose}`);
    }
  }

  async PassReject() {
    await expect(this.RejectButtonText, 'RejectButtonText is not displayed').toBeVisible();
    return this.RejectButtonText;
  }

  async PassApprove() {
    await expect(this.ApprovestatusButtonText, 'ApproveButtonText is not displayed').toBeVisible();
    return this.ApprovestatusButtonText;
  }

  async PassSubmitbutton() {
    await expect(this.Submitbutton, 'Submitbutton is not displayed').toBeVisible();
    return this.Submitbutton;
  }

  // ─────────────────────────────────────────────────────
  // RECORD COUNT / PAGINATION VERIFICATION
  // ─────────────────────────────────────────────────────
  async getApprovedRecordsCount() {
    await expect(this.ApprovedRecordsValue, 'Approved records value is not displayed').toBeVisible();

    // Wait until the count settles to a real number — avoids reading a transient "0"
    // that some apps render briefly before the actual data loads in
    await expect.poll(async () => {
        const text = (await this.ApprovedRecordsValue.textContent()).trim();
        return parseInt(text, 10);
    }, { timeout: 10000, message: 'Approved records count stayed at 0 — data may not have loaded' })
    .not.toBe(0);

    const text = (await this.ApprovedRecordsValue.textContent()).trim();
    return parseInt(text, 10);
}

  async getPendingRecordsCount() {
    await expect(this.PendingRecordsValue, 'Pending records value is not displayed').toBeVisible();

    await expect.poll(async () => {
        const text = (await this.PendingRecordsValue.textContent()).trim();
        return parseInt(text, 10);
    }, { timeout: 10000, message: 'Pending records count stayed at 0 — data may not have loaded' })
    .not.toBe(0);

    const text = (await this.PendingRecordsValue.textContent()).trim();
    return parseInt(text, 10);
}

  async getShowingCountText() {
    await expect(this.ShowingCountText, 'Showing count text is not displayed').toBeVisible();
    return (await this.ShowingCountText.textContent()).trim();
  }

  async getTotalPageButtonsCount() {
    return await this.PageNumberButtons.count();
  }

  // Verifies "Showing X of Y" total matches expectedTotal,
  // and that the number of page buttons matches ceil(total / itemsPerPage)
  // async VerifyPaginationMatchesRecordCount(expectedTotal) {
  //   const showingText = await this.getShowingCountText();
  //   const match = showingText.match(/of\s+(\d+)\s+records/i);
  //   const totalFromText = match ? parseInt(match[1], 10) : null;
  //   expect(totalFromText, `Could not parse total from "${showingText}"`).toBe(expectedTotal);

  //   const itemsPerPage = parseInt(await this.Itemperpage.inputValue(), 10);
  //   const expectedPages = Math.ceil(expectedTotal / itemsPerPage);
  //   const actualPages = await this.getTotalPageButtonsCount();

  //   expect(actualPages, `Expected ${expectedPages} page buttons for ${expectedTotal} records at ${itemsPerPage}/page, found ${actualPages}`).toBe(expectedPages);
  // }

  //Newlu added method to verify pagination matches record count, with polling to handle async updates
  async VerifyPaginationMatchesRecordCount(expectedTotal) {
  const showingText = await this.getShowingCountText();
  const match = showingText.match(/of\s+(\d+)\s+records/i);
  const totalFromText = match ? parseInt(match[1], 10) : null;
  expect(totalFromText, `Could not parse total from "${showingText}"`).toBe(expectedTotal);

  const itemsPerPage = parseInt(await this.Itemperpage.inputValue(), 10);
  const expectedPages = Math.ceil(expectedTotal / itemsPerPage);

  await expect.poll(() => this.getLastPageNumber(), {
    message: `Expected last page ${expectedPages} for ${expectedTotal} records at ${itemsPerPage}/page`,
  }).toBe(expectedPages);
}

// Returns the highest page number button currently displayed, or 1 if none are present
async getLastPageNumber() {
  const labels = await this.PageNumberButtons.allTextContents();
  const nums = labels.map(t => parseInt(t.trim(), 10)).filter(n => !Number.isNaN(n));
  return nums.length ? Math.max(...nums) : 1;
}

   async Clickandselect_Itemperpage(value) {
    await expect(this.Itemperpage, 'Itemperpage is not displayed').toBeVisible();
    await this.Itemperpage.selectOption({ value: String(value) });
  }

  async ClickPaginationRight() {
    await expect(this.Paginationgreaterthanarrow, 'Paginationgreaterthanarrow is not displayed').toBeVisible();
    while (await this.Paginationgreaterthanarrow.isEnabled()) {
      await this.Paginationgreaterthanarrow.click();
      await this.page.waitForTimeout(300);
    }
  }

  async Searchrecord(data) {
    await expect(this.etsearch, 'SearchField is not displayed').toBeVisible();
    await this.etsearch.fill(data);
  }

  async ClickApprovedRecordStatuscard() {
    await expect(this.ncapproved, 'Approved Records Statuscard is not displayed').toBeVisible();
    await this.ncapproved.click();
  }

  async ClickPendingRecordsStatuscard() {
    await expect(this.ncpendingrecords, 'Pending Records Statuscard is not displayed').toBeVisible();
    await this.ncpendingrecords.click();
  }

async ClickRecord(Recordname) {
    const record = this.page.locator(`//span[@data-testid='${Recordname}']`);
    await expect(record, 'Record is not displayed').toBeVisible();
    await record.click();
}

async ClickRecordAcrossPages(Recordname, maxPages = 20) {
    const record = this.page.locator(`//span[@data-testid='${Recordname}']`);
    let pageCount = 0;

    while (pageCount < maxPages) {
      if (await record.count() > 0 && await record.isVisible()) {
        await record.click();
        return;
      }

      const nextEnabled = await this.Paginationgreaterthanarrow.isEnabled();
      if (!nextEnabled) break; // reached the last page, record genuinely not present

      await this.Paginationgreaterthanarrow.click();
      await this.page.waitForTimeout(300); // let the next page render
      pageCount++;
    }

    throw new Error(`Record '${Recordname}' not found within ${maxPages} pages`);
}

  async clickRecordFromApprovedOrPending(data) {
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

    if (!recordFound) {
      await this.etapproved.click();
      const approvedCount = await this.firstRecordName.count();
      for (let i = 0; i < approvedCount; i++) {
        const text = (await this.firstRecordName.nth(i).textContent()).trim();
        if (text === data) { recordFound = true; break; }
      }
    }
  }

  async VerifyStatusButtonApprove() {
    await expect(this.ApprovestatusButtonicon, 'Approved Status button icon is not displayed').toBeVisible();
    await expect(this.ApprovestatusButtonText, 'ApproveStatus button text is not displayed').toBeVisible();
    await expect(this.ApprovestatusButtonText).toContainText('Approved');
  }

  async VerifyStatusButtonPending() {
    await expect(this.PendingapprovalstatusButtonicon, 'PendingStatus button icon is not displayed').toBeVisible();
    await expect(this.PendingapprovalstatusButtonText, 'PendingStatus button text is not displayed').toBeVisible();
    await expect(this.PendingapprovalstatusButtonText).toContainText('Pending');
  }

  async VerifyActive_or_InactiveStatusButtonpending() {
    await expect(this.PendingapprovalstatusButtonicon, 'PendingStatus icon is not displayed').toBeVisible();
    await expect(this.PendingapprovalstatusButtonText, 'PendingStatus button is not displayed').toBeVisible();
    await expect(this.PendingapprovalstatusButtonText).toContainText('Pending');
  }

  async ClickStatus() {
    await expect(this.Statusarrowright, 'Status arrowright is not displayed').toBeVisible();
    await this.Statusarrowright.click();
    await this.Statusarrowright.waitFor({ state: 'visible' });
    await this.Statusarrowright.click();
  }

  async ClickStatus_verify_lables_values_statusbar() {
    await expect(this.Statusarrowright, 'Status arrowright is not displayed').toBeVisible();
    await this.Statusarrowright.click();

    await expect(this.Createdbylabel, 'Createdbylabel is not displayed').toBeVisible();
    await expect(this.Createdbyvalue, 'Createdbyvalue is not displayed').toBeVisible();
    await expect(this.Createdbyvalue).toHaveText(testData.Admin1);

    await expect(this.CreatedDatelabel, 'CreatedDatelabel is not displayed').toBeVisible();
    await expect(this.CreatedDatevalue, 'CreatedDatevalue is not displayed').toBeVisible();
    await verifyDate(this.CreatedDatevalue);

    await expect(this.Updatedbylabel, 'Updatedbylabel is not displayed').toBeVisible();
    await expect(this.Updatedbyvalue, 'Updatedbyvalue is not displayed').toBeVisible();
    await expect(this.UpdatedDatelabel, 'UpdatedDatelabel is not displayed').toBeVisible();
    await expect(this.UpdatedDatevalue, 'UpdatedDatevalue is not displayed').toBeVisible();

    await expect(this.ApprovedBylabel, 'ApprovedBylabel is not displayed').toBeVisible();
    await expect(this.ApprovedByvalue, 'ApprovedByvalue is not displayed').toBeVisible();
    await expect(this.ApprovedDatelabel, 'ApprovedDatelabel is not displayed').toBeVisible();
    await expect(this.ApprovedDatevalue, 'ApprovedDatevalue is not displayed').toBeVisible();

    await expect(this.RecordVersionlabel, 'RecordVersionlabel is not displayed').toBeVisible();
    await expect(this.RecordVersionvalue, 'RecordVersionvalue is not displayed').toBeVisible();

    await this.Statusarrowright.waitFor({ state: 'visible' });
    await this.Statusarrowright.click();
  }

  async popupisDisplayed() {
    await expect(this.popup, 'popup is not displayed').toBeVisible();
  }

  async closePopup() {
    await expect(this.closepopup, 'closepopup is not displayed').toBeVisible();
    await this.closepopup.click();
  }

async waitForRecordAndClick(Recordname, timeout = 15000) {
    const record = this.page.locator(`//span[@data-testid='${Recordname}']`);

    await expect.poll(async () => {
        return await record.count();
    }, { timeout, message: `Record '${Recordname}' never appeared in the list` })
    .toBeGreaterThan(0);

    // Guard against duplicate matches, same fix as the earlier data-testid issue
    const matchCount = await record.count();
    if (matchCount > 1) {
        console.log(`Warning: ${matchCount} elements matched data-testid='${Recordname}', clicking the first`);
    }

    await record.first().click();
}

  async Refresh() {
    await this.page.reload();
  }

  async waitForShowingCountToMatch(expectedTotal, timeout = 10000) {
    await expect.poll(async () => {
        const text = await this.getShowingCountText();
        const match = text.match(/of\s+(\d+)\s+records/i);
        return match ? parseInt(match[1], 10) : null;
    }, { timeout, message: `List never showed ${expectedTotal} total records` })
    .toBe(expectedTotal);
}
}


module.exports = { Common_Meth };