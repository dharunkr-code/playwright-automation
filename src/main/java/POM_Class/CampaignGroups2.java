package POM_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CampaignGroups2 {
	WebDriver driver;
	WebDriverWait wait;
	
	public CampaignGroups2(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}
	
	@FindBy(xpath="//span[normalize-space()='Approved Records :']")
	WebElement  ApprovedRecordsStatuscard;
	
	@FindBy(xpath="//span[normalize-space()='Pending Records :']")
	WebElement  PendingRecordsStatuscard;

	@FindBy(xpath="//input[@placeholder='Search Here...']")
	WebElement  SearchField;
	
	@FindBy(xpath="//i[text()='close']")
	WebElement  CloseSearchField;
	
	@FindBy(xpath="//span[text()='New Group']")
	WebElement  NewGroup;
	
	@FindBy(xpath="(//div[@class='each-section clickable-row ng-star-inserted'])[1]")
	WebElement  Record1;
	
	@FindBy(xpath="//span[text()='Modify']")
	WebElement  Modify;
	
	//Checker
	
	@FindBy(xpath="//i[@class='material-symbols-outlined icon-styles icon-filled'][normalize-space()='verified']")
	WebElement  ApproveButtonicon;
	
	@FindBy(xpath="//span[text()='Approve']")
	WebElement  ApproveButtonText;
	
	@FindBy(xpath="//checkicon[contains(@class, 'p-component p-iconwrapper')]//*[name()='svg']")
	WebElement  ApproveToasticon;
	
	@FindBy(xpath="//div[text()=' Approved ']")
	WebElement  ApproveToasttext;
	
	@FindBy(xpath="//div[text()='This record has been approved']")
	WebElement  ApproveToastmsg;
	
	@FindBy(xpath="//timesicon[contains(@class, 'p-component p-iconwrapper')]//*[name()='svg']")
	WebElement  CloseApproveToast;
	
	@FindBy(xpath="//i[normalize-space()='close']")
	WebElement  RejectButtonicon;
	
	@FindBy(xpath="//span[text()='Reject']")
	WebElement  RejectButtonText;
	
	@FindBy(xpath="//timescircleicon[contains(@class, 'p-component p-iconwrapper ng-tns-')]//*[name()='svg']")
	WebElement  RejectToasticon;
	
	@FindBy(xpath="//div[text()=' Rejected ']")
	WebElement  RejectToasttext;
	
	@FindBy(xpath="//div[text()='This record has been rejected']")
	WebElement  RejectToastmsg;
	
	@FindBy(xpath="//timesicon[contains(@class, 'p-component p-iconwrapper')]//*[name()='svg']")
	WebElement  CloseRejectToast;

	@FindBy(xpath="//div[@class='fields']//div[1]//span[2]")
	WebElement  ApproveStatusbutton;
		
	//---------------------------------------
	
	@FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;
	
	@FindBy(xpath="//span[text()='Rule Criteria']")
	WebElement  RuleCriteriaQuicklink;
	
	@FindBy(xpath="//div[contains(@class,'p-dialog-content ng-star-inserted')]")
	WebElement  RuleCriteriaPOPUP;
	
	@FindBy(xpath="//span[text()='close']")
	WebElement  CloseRuleCriteriaPOPUP;
	
	@FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	@FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  CampaigngroupsBreadgrums;

	//Create New forms
    @FindBy(xpath = "(//input[@type='text'])[1]")
    WebElement EnterGroupId;

    @FindBy(xpath = "(//input[@type='text'])[2]")
    WebElement EnterGroupdescp;

    @FindBy(xpath = "//div[@class='we-radio']//div[1]//input[1]")
    WebElement SelectFixed;
    
   //--------SelectFixed
    @FindBy(xpath = "//span[text()='Add Customers']")
    WebElement AddCustomersbutton;
    
    @FindBy(xpath = "//div[contains(@class, 'p-dialog-content ng-star-inserted')]")
    WebElement Customerspopup;
  
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Searchfield;
    
    @FindBy(xpath = "(//input[@type='checkbox'])[1]")
    WebElement Customercheckbox1;
    
    @FindBy(xpath = "//span[text()='close']")
    WebElement Closecustomerpopup;
    
    @FindBy(xpath = "//i[text()='delete']")
    WebElement DeleteselectedCustomer;
   //----------------------
 
    @FindBy(xpath = "//div[@class='field row']//div[2]//input[1]")
    WebElement SelectRulebased;
    
    //-------------------SelectRulebased
    
    
    //-----------------------------
    
    @FindBy(xpath = "//body//app-root//div[@class='main-fields three-fields-cont']//div//div[3]//input[1]")
    WebElement Selectuploap;
    
    //------------------Selectuploap
    
    
    
    //-----------------------------Submit
    
    @FindBy(xpath = "//span[text()='Submit']")
    WebElement Submitbutton;
    
    @FindBy(xpath = "//div[contains(@class, 'p-dialog-content ng-star-inserted')]")
    WebElement Submitpopup;
    
    @FindBy(xpath = "//img[@src='assets/images/positive-confirmation.svg']")
    WebElement PositiveConfirmationIcon;
    
    @FindBy(xpath = "//span[text()='Affirmation']")
    WebElement Affirmationtext;
    
    @FindBy(xpath = "//span[text()='Do you wish to proceed?']")
    WebElement Doyouwishtoproceedtext;
    
    @FindBy(xpath = "//button[text()='No, Go Back']")
    WebElement NoGoBackButton;
  
    @FindBy(xpath = "//button[text()='Yes, Confirm']")
    WebElement YesConfirmButton;
    
    //success toast
    
    
    @FindBy(xpath = "//div[contains(@class, 'p-toast-message-content ng-star-inserted')]")
    WebElement Toast;
    
    @FindBy(xpath = "//div[text()=' Success ']")
    WebElement Successtext;
    
    @FindBy(xpath = "//div[text()='Group Created']")
    WebElement GroupCreatedtext;
  
    @FindBy(xpath = "//checkicon[contains(@class,'p-component p-iconwrapper')]//*[name()='svg']")
    WebElement Tickicon;
    
    @FindBy(xpath = "//timesicon[contains(@class, 'p-component p-iconwrapper ')]//*[name()='svg']")
    WebElement Canceltoasticon;
    
    //----------------------Cancel
    
    @FindBy(xpath = "//span[text()='Cancel']")
    WebElement Cancelbutton;
    
    @FindBy(xpath = "//div[contains(@class, 'p-dialog-content ng-star-inserted')]")
    WebElement cancelpopup;
    
    @FindBy(xpath = "//img[@src='assets/images/negative-confirmation.svg']")
    WebElement NegativeConfirmationIcon;
    
	
	public void ClickNewgroup()
	{
		wait.until(ExpectedConditions.visibilityOf(NewGroup));
		Assert.assertTrue(NewGroup.isDisplayed(),"New Group button is not displayed");
		NewGroup.click();
	}
	
	public void NewgroupDetails(String GroupId, String GroupDescription, String Grouptype)
	{
		wait.until(ExpectedConditions.visibilityOf(EnterGroupId));
		Assert.assertTrue(EnterGroupId.isDisplayed(),"GroupId is not displayed");
		EnterGroupId.sendKeys(GroupId);
		wait.until(ExpectedConditions.visibilityOf(EnterGroupdescp));
		Assert.assertTrue(EnterGroupdescp.isDisplayed(),"Groupdescription field is not displayed");
		EnterGroupdescp.sendKeys(GroupDescription);
		wait.until(ExpectedConditions.visibilityOf(SelectFixed));
		Assert.assertTrue(SelectFixed.isDisplayed(),"Fixed group type is not displayed");
		wait.until(ExpectedConditions.visibilityOf(SelectRulebased));
		Assert.assertTrue(SelectRulebased.isDisplayed(),"Rulebased group type is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Selectuploap));
		Assert.assertTrue(Selectuploap.isDisplayed(),"Uploap group type is not displayed");
		switch(Grouptype)
		{
		case "Fixed":
			SelectFixed.click();
			wait.until(ExpectedConditions.visibilityOf(AddCustomersbutton));
			Assert.assertTrue(AddCustomersbutton.isDisplayed(),"AddCustomersbutton is not displayed");
			AddCustomersbutton.click();
			wait.until(ExpectedConditions.visibilityOf(Customerspopup));
			Assert.assertTrue(Customerspopup.isDisplayed(),"Customerspopup is not displayed");
			wait.until(ExpectedConditions.visibilityOf(Searchfield));
			Assert.assertTrue(Searchfield.isDisplayed(),"Searchfield is not displayed");
			Searchfield.sendKeys("CN1001");
			wait.until(ExpectedConditions.visibilityOf(Customercheckbox1));
			Assert.assertTrue(Customercheckbox1.isDisplayed(),"Customercheckbox1 is not displayed");
			Customercheckbox1.click();
			wait.until(ExpectedConditions.visibilityOf(Closecustomerpopup));
			Assert.assertTrue(Closecustomerpopup.isDisplayed(),"Closecustomerpopup is not displayed");
			Closecustomerpopup.click();
			wait.until(ExpectedConditions.visibilityOf(DeleteselectedCustomer));
			Assert.assertTrue(DeleteselectedCustomer.isDisplayed(),"DeleteselectedCustomer is not displayed");
			wait.until(ExpectedConditions.visibilityOf(AddCustomersbutton));
			Assert.assertTrue(AddCustomersbutton.isDisplayed(),"AddCustomersbutton is not displayed");
			AddCustomersbutton.click();
			wait.until(ExpectedConditions.visibilityOf(Customerspopup));
			Assert.assertTrue(Customerspopup.isDisplayed(),"Customerspopup is not displayed");
			wait.until(ExpectedConditions.visibilityOf(Searchfield));
			Assert.assertTrue(Searchfield.isDisplayed(),"Searchfield is not displayed");
			Searchfield.sendKeys("CN1001");
			wait.until(ExpectedConditions.visibilityOf(Customercheckbox1));
			Assert.assertTrue(Customercheckbox1.isDisplayed(),"Customercheckbox1 is not displayed");
			Customercheckbox1.click();
			wait.until(ExpectedConditions.visibilityOf(Closecustomerpopup));
			Assert.assertTrue(Closecustomerpopup.isDisplayed(),"Closecustomerpopup is not displayed");
			Closecustomerpopup.click();
			break;
			
		case "Rulebased":
			SelectRulebased.click();
			break;
			
		case "uploap":
			Selectuploap.click();
			break;
			
		default:
	        System.out.println("Invalid GroupType");	
		}
	}
	
	public void ClickSubmit(String Choose)
	{
		wait.until(ExpectedConditions.visibilityOf(Submitbutton));
		Assert.assertTrue(Submitbutton.isDisplayed(),"Submitbutton is not displayed");
		Submitbutton.click();
		wait.until(ExpectedConditions.visibilityOf(Submitpopup));
		Assert.assertTrue(Submitpopup.isDisplayed(),"Submitpopup is not displayed");
		wait.until(ExpectedConditions.visibilityOf(PositiveConfirmationIcon));
		Assert.assertTrue(PositiveConfirmationIcon.isDisplayed(),"PositiveConfirmationIcon is not displayed");
		switch(Choose)
		{
		case "NoGoBackButton":
			wait.until(ExpectedConditions.visibilityOf(NoGoBackButton));
			Assert.assertTrue(NoGoBackButton.isDisplayed(),"NoGoBackButton is not displayed");
			NoGoBackButton.click();
			break;
			
		case "YesConfirmButton":
			wait.until(ExpectedConditions.visibilityOf(YesConfirmButton));
			Assert.assertTrue(YesConfirmButton.isDisplayed(),"YesConfirmButton is not displayed");
			YesConfirmButton.click();
			break;	
			
		default:
	        Assert.fail("Invalid option passed: " + Choose);	
		}
	}
	
	public void ValidateSuccessToast()
	{
		wait.until(ExpectedConditions.visibilityOf(Toast));
		Assert.assertTrue(Toast.isDisplayed(),"Toast is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Successtext));
		Assert.assertTrue(Successtext.isDisplayed(),"Successtext is not displayed");
		wait.until(ExpectedConditions.visibilityOf(GroupCreatedtext));
		Assert.assertTrue(GroupCreatedtext.isDisplayed(),"GroupCreatedtext is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Tickicon));
		Assert.assertTrue(Tickicon.isDisplayed(),"Tickicon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Canceltoasticon));
		Assert.assertTrue(Canceltoasticon.isDisplayed(),"Canceltoasticon is not displayed");
		Canceltoasticon.click();
	}
	
	public void Clickcancelbutton(String Choose)
	{
		wait.until(ExpectedConditions.visibilityOf(Cancelbutton));
		Assert.assertTrue(Cancelbutton.isDisplayed(),"Cancelbutton is not displayed");
		Cancelbutton.click();
		wait.until(ExpectedConditions.visibilityOf(cancelpopup));
		Assert.assertTrue(cancelpopup.isDisplayed(),"cancelpopup is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NegativeConfirmationIcon));
		Assert.assertTrue(NegativeConfirmationIcon.isDisplayed(),"NegativeConfirmationIcon is not displayed");
		switch(Choose)
		{
		case "NoGoBackButton":
			wait.until(ExpectedConditions.visibilityOf(NoGoBackButton));
			Assert.assertTrue(NoGoBackButton.isDisplayed(),"NoGoBackButton is not displayed");
			NoGoBackButton.click();
			wait.until(ExpectedConditions.urlContains("/campaign-groups/new"));
			Assert.assertTrue(driver.getCurrentUrl().contains("/campaign-groups/new"),
			        "User not navigated to campaign-groups new!");
			
			break;
			
		case "YesConfirmButton":
			wait.until(ExpectedConditions.visibilityOf(YesConfirmButton));
			Assert.assertTrue(YesConfirmButton.isDisplayed(),"YesConfirmButton is not displayed");
			YesConfirmButton.click();
			wait.until(ExpectedConditions.urlContains("/campaign-groups/list"));
			Assert.assertTrue(driver.getCurrentUrl().contains("/campaign-groups/list"),
			        "User not navigated to campaign-groups list!");
			break;	
			
		default:
	        Assert.fail("Invalid option passed: " + Choose);	
		}
	}
	
	public void ClickApprovedRecordStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(ApprovedRecordsStatuscard));
		Assert.assertTrue(ApprovedRecordsStatuscard.isDisplayed(),"Approved Records Statuscard is not displayed");
		ApprovedRecordsStatuscard.click();
	}
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(PendingRecordsStatuscard));
		Assert.assertTrue(PendingRecordsStatuscard.isDisplayed(),"Pending Records Statuscard is not displayed");
		PendingRecordsStatuscard.click();
	}
	
	public void Searchrecord(String data)
	{
		wait.until(ExpectedConditions.visibilityOf(SearchField));
		Assert.assertTrue(SearchField.isDisplayed(),"SearchField is not displayed");
		SearchField.sendKeys(data);
		wait.until(ExpectedConditions.visibilityOf(CloseSearchField));
		Assert.assertTrue(CloseSearchField.isDisplayed(),"Close SearchField is not displayed");
		CloseSearchField.click();
	}
	
	public void ClickRecord1()
	{
		wait.until(ExpectedConditions.visibilityOf(Record1));
		Assert.assertTrue(Record1.isDisplayed(),"Record1 is not displayed");
		Record1.click();
	}
	
	public void ClickStatus()
	{
		wait.until(ExpectedConditions.visibilityOf(Statusarrowright));
		Assert.assertTrue(Statusarrowright.isDisplayed(),"Status arrowright is not displayed");
		Statusarrowright.click();
		wait.until(ExpectedConditions.visibilityOf(Statusarrowdown));
		Assert.assertTrue(Statusarrowdown.isDisplayed(),"Status arrowdown is not displayed");
		Statusarrowdown.click();
	}
	
	public void ClickRuleCriteriaQuicklink()
	{
		wait.until(ExpectedConditions.visibilityOf(RuleCriteriaQuicklink));
		Assert.assertTrue(RuleCriteriaQuicklink.isDisplayed(),"RuleCriteria Quicklink is not displayed");
		RuleCriteriaQuicklink.click();
	}
	
	public void RuleCriteriaPOPUPisdisplayed()
	{
		wait.until(ExpectedConditions.visibilityOf(RuleCriteriaPOPUP));
		Assert.assertTrue(RuleCriteriaPOPUP.isDisplayed(),"RuleCriteria POPUP is not displayed");
	}
	
	public void CloseRuleCriteriaPOPUP()
	{
		wait.until(ExpectedConditions.visibilityOf(CloseRuleCriteriaPOPUP));
		Assert.assertTrue(CloseRuleCriteriaPOPUP.isDisplayed(),"Close RuleCriteriaPOPUP is not displayed");
		CloseRuleCriteriaPOPUP.click();
	}
	
	public void ClickModifyButton()
	{
		wait.until(ExpectedConditions.visibilityOf(Modify));
		Assert.assertTrue(Modify.isDisplayed(),"Modify button is not displayed");
		Modify.click();
	}
	
	public WebElement PassReject()
	{
		return RejectButtonText;
	}
	
	public WebElement PassApprove()
	{
		return ApproveButtonText;
	}
	
	public void ClickRejectButton()
	{
		wait.until(ExpectedConditions.visibilityOf(RejectButtonicon));
		Assert.assertTrue(RejectButtonicon.isDisplayed(),"Reject Button icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(RejectButtonText));
		Assert.assertTrue(RejectButtonText.isDisplayed(),"Reject Button Text is not displayed");
		RejectButtonText.click();
	}
	
	public void VerifyApproveStatusButtonReject()
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveStatusbutton));
		Assert.assertTrue(ApproveStatusbutton.isDisplayed(),"ApproveStatus button is not displayed");
		String Reject = ApproveStatusbutton.getText();
		Assert.assertTrue(Reject.contains("Rejected"),"ApproveStatus button is not updates as Rejected");
	}
	
	public void VerifyRejectToast()
	{
		wait.until(ExpectedConditions.visibilityOf(RejectToasticon));
		Assert.assertTrue(RejectToasticon.isDisplayed(),"Reject Toast icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(RejectToasttext));
		Assert.assertTrue(RejectToasttext.isDisplayed(),"Reject Toast text is not displayed");
		wait.until(ExpectedConditions.visibilityOf(RejectToastmsg));
		Assert.assertTrue(RejectToastmsg.isDisplayed(),"Reject Toast msg is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CloseRejectToast));
		Assert.assertTrue(CloseRejectToast.isDisplayed(),"Close Reject Toast is not displayed");
		CloseRejectToast.click();
		wait.until(ExpectedConditions.urlContains("/campaign-groups/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/campaign-groups/list"),
		        "User not navigated to campaign-groups list Screen!");
	}
	
	public void ClickApproveButton()
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveButtonicon));
		Assert.assertTrue(ApproveButtonicon.isDisplayed(),"Approve Button icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ApproveButtonText));
		Assert.assertTrue(ApproveButtonText.isDisplayed(),"Approve Button Text is not displayed");
		ApproveButtonText.click();
	}
	
	public void VerifyApproveStatusButtonApprove()
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveStatusbutton));
		Assert.assertTrue(ApproveStatusbutton.isDisplayed(),"ApproveStatus button is not displayed");
		String Reject = ApproveStatusbutton.getText();
		Assert.assertTrue(Reject.contains("Approved"),"ApproveStatus button is not updates as Approved");
	}
	
	public void VerifyApproveToast()
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveToasticon));
		Assert.assertTrue(ApproveToasticon.isDisplayed(),"Approve Toast icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ApproveToasttext));
		Assert.assertTrue(ApproveToasttext.isDisplayed(),"Approve Toast text is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ApproveToastmsg));
		Assert.assertTrue(ApproveToastmsg.isDisplayed(),"Approve Toast msg is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CloseApproveToast));
		Assert.assertTrue(CloseApproveToast.isDisplayed(),"Close Approve Toast is not displayed");
		CloseApproveToast.click();
		wait.until(ExpectedConditions.urlContains("/campaign-groups/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/campaign-groups/list"),
		        "User not navigated to campaign-groups List Screen!");
	}
	
	public void ClickCampaigngroupsBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(CampaigngroupsBreadgrums));
		Assert.assertTrue(CampaigngroupsBreadgrums.isDisplayed(),"Campaigngroups Breadgrums is not displayed");
		CampaigngroupsBreadgrums.click();
	}
	
	public void Clickandselect_Itemperpage(int number)
	{
		wait.until(ExpectedConditions.visibilityOf(Itemperpage));
		Assert.assertTrue(Itemperpage.isDisplayed(),"Itemperpage is not displayed");
		Itemperpage.click();
		Select s = new Select(Itemperpage);
		s.selectByIndex(number);
	}
	
	public void ClickPaginationRight() throws Exception
	{
		wait.until(ExpectedConditions.visibilityOf(Paginationgreaterthanarrow));
		Assert.assertTrue(Paginationgreaterthanarrow.isDisplayed(),"Paginationgreaterthanarrow is not displayed");
		while (true) {
		    if (Paginationgreaterthanarrow.isEnabled()) {
		        Paginationgreaterthanarrow.click();
		        Thread.sleep(300);  // allow DOM to update
		    } else {
		        break;  // stop when disabled
		    }
		}

	}
	
	
}
