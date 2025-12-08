package POM_Class;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;


public class Campaign2 {
	WebDriver driver;
	WebDriverWait wait;
	
	public Campaign2(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	}
	
	@FindBy(xpath="//span[normalize-space()='Approved Records :']")
	WebElement  ApprovedRecordsStatuscard;
	
	@FindBy(xpath="//span[normalize-space()='Pending Records :']")
	WebElement  PendingRecordsStatuscard;

	@FindBy(xpath="//input[@placeholder='Search Here...']")
	WebElement  SearchField;
	
	@FindBy(xpath="//i[text()='close']")
	WebElement  CloseSearchField;
	
	@FindBy(xpath="//span[text()='New Campaign']")
	WebElement  NewCampaign;
	
	@FindBy(xpath="(//tr[@class='each-table-row row-clickable ng-star-inserted'])[1]")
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
	
	@FindBy(xpath="//span[normalize-space()='Detailed Records']")
	WebElement  DetailedRecordsQuicklink;
	
	@FindBy(xpath="//div[contains(@class,'p-dialog-content ng-star-inserted')]")
	WebElement  DetailedRecordsPOPUP;
	
	@FindBy(xpath="//span[text()='close']")
	WebElement  CloseDetailedRecordsPOPUP;
	
	@FindBy(xpath="//span[normalize-space()='More Stats']")
	WebElement  MoreStatsQuicklink;
	
	@FindBy(xpath="//span[text()='Campaign Statistics']")
	WebElement  CampaignStatisticsBreadgrumsTEXT;
	
	@FindBy(xpath="//span[text()='Reports']")
	WebElement  CampaignStatisticsReports;
	
	@FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	@FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  CampaignsBreadgrums;

	//Create Forms

    @FindBy(xpath = "(//input[@type='text'])[1]")
    WebElement EntReferencenum;

    @FindBy(xpath = "(//select[@id='we-select'])[1]")
    WebElement Selectprocess;

    @FindBy(xpath = "(//input[@type='text'])[2]")
    WebElement Entcmpname;

    @FindBy(xpath = "(//select[@id='we-select'])[2]")
    WebElement Selectcmpcat;

    //Notification To Radio button

    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[2]/div[1]/app-new-campaign[1]/div[1]/form[1]/div[1]/div[1]/div[5]/we-radio[1]/div[1]/div[1]/div[2]/div[1]/input[1]")
    WebElement selectcustomer;
    @FindBy(xpath = "//div[5]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement selectgroup;

    //Notification Channel Radio Button

    @FindBy(xpath = "//div[6]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement Selectemail;

    @FindBy(xpath = "//div[6]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement Selectsms;

    @FindBy(xpath = "//body//app-root//div[@class='main-fields three-fields-cont']//div//div[3]//input[1]")
    WebElement SelectWhatsapp;

    //Notification Status Radio Button

    @FindBy(xpath = "//div[7]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement Selectenable;
    @FindBy(xpath = "//div[7]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement SelectDisable;

    //Schedule To Radio button

    @FindBy(xpath = "//div[8]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement Selectnow;
    @FindBy(xpath = "//div[8]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement Selectlater;
    
    //Customer Dropdown lable
    
    @FindBy(xpath = "//span[text()='Customer Id']")
    WebElement CustomeridLabel;
    
    @FindBy(xpath = "//span[text()='Group Id']")
    WebElement GroupidLabel;
    
    @FindBy(xpath = "//div[@id='inp-cont']/input")
    WebElement Customerid_and_Groupidsearchfield;
    
    @FindBy(xpath = "//span[@class='material-symbols-outlined search-icon']")
    WebElement SearchCustomerid_and_Groupid;
    
    @FindBy(xpath = "//div[contains(@class, 'p-dialog-content ng-star-inserted')]")
    WebElement popup;
    
    @FindBy(xpath = "//span[text()='close']")
    WebElement CloseSearchCustomerid_and_Groupid_popup;
  
    @FindBy(xpath = "//div[@class='config-section ng-star-inserted']")
    WebElement Container;

    @FindBy(xpath = "//span[text()='Email Configuration']")
    WebElement ContainerEmailText;
  
    //Email Configuration
    @FindBy(xpath = "(//select[@id='we-select'])[3]")
    WebElement Language_dropdown;
    
    @FindBy(xpath = "(//select[@id='we-select'])[4]")
    WebElement Emailtheme_dropdown;
    
    @FindBy(xpath = "//div[@class='config-section ng-star-inserted']//div[3]//we-input[1]//div[1]//div[1]//div[2]//input[1]")
    WebElement FromEmail;
    
    @FindBy(xpath = "//div[4]//we-input[1]//div[1]//div[1]//div[2]//input[1]")
    WebElement Emailsubject;
    
    @FindBy(xpath = "//button[normalize-space()='Email Identifier']")
    WebElement EmailIdentifier;
  
    @FindBy(xpath = "//button[normalize-space()='Meso me shume mbi ofertat']")
    WebElement Emailclick;
    
    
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
    
    @FindBy(xpath = "//div[text()=' Created ']")
    WebElement Successtext;
    
    @FindBy(xpath = "//div[text()='Campaign Created']")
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
	
	public void ClickNewCampaign()
	{
		wait.until(ExpectedConditions.visibilityOf(NewCampaign));
		Assert.assertTrue(NewCampaign.isDisplayed(),"New Campaign button is not displayed");
		NewCampaign.click();
	}
	
	public void NewCampaignDetails(String NotificationTo, String Notificationchannel)
	{
		wait.until(ExpectedConditions.visibilityOf(EntReferencenum));
		Assert.assertTrue(EntReferencenum.isDisplayed(),"Reference number field is not displayed");
		EntReferencenum.sendKeys("BN2399");
		wait.until(ExpectedConditions.visibilityOf(Selectprocess));
		Assert.assertTrue(Selectprocess.isDisplayed(),"Selectprocess dropdown is not displayed");
		if(Selectprocess.isEnabled())
		{
			Select s = new Select(Selectprocess);
			s.selectByContainsVisibleText("Initiated");
			Assert.assertEquals(Selectprocess.getText().trim(), "Initiated", "The selected option is not displayed for process field");
		}
		else {
			
		}
		wait.until(ExpectedConditions.visibilityOf(Entcmpname));
		Assert.assertTrue(Entcmpname.isDisplayed(),"campaign name is not displayed");
		Entcmpname.sendKeys("IT Hike process info");
		wait.until(ExpectedConditions.visibilityOf(Selectcmpcat));
		Assert.assertTrue(Selectcmpcat.isDisplayed(),"campaign Category field is not displayed");
		if(Selectcmpcat.isEnabled())
		{
			Select ss = new Select(Selectcmpcat);
			ss.selectByContainsVisibleText("Insurance Campaign");
			//Assert.assertEquals(Selectcmpcat.getText().trim(), "Insurance Campaign", "The selected option is not displayed for campaign category");
		}
		else {
			
		}
		
		switch(NotificationTo)
		{
		case "Customer":
			wait.until(ExpectedConditions.visibilityOf(selectcustomer));
			Assert.assertTrue(selectcustomer.isDisplayed(),"selectcustomer is not displayed");
			selectcustomer.click();
			wait.until(ExpectedConditions.visibilityOf(CustomeridLabel));
			Assert.assertTrue(CustomeridLabel.isDisplayed(),"Customerid Label is not displayed");
			wait.until(ExpectedConditions.visibilityOf(Customerid_and_Groupidsearchfield));
			Assert.assertTrue(Customerid_and_Groupidsearchfield.isDisplayed(),"Customerid search field is not displayed");
			Customerid_and_Groupidsearchfield.sendKeys("Dharun", Keys.ENTER);
			wait.until(ExpectedConditions.visibilityOf(SearchCustomerid_and_Groupid));
			Assert.assertTrue(SearchCustomerid_and_Groupid.isDisplayed(),"SearchCustomerid_and_Groupid is not displayed");
			SearchCustomerid_and_Groupid.click();
			wait.until(ExpectedConditions.visibilityOf(popup));
			Assert.assertTrue(popup.isDisplayed(),"popup is not displayed");
			wait.until(ExpectedConditions.visibilityOf(CloseSearchCustomerid_and_Groupid_popup));
			Assert.assertTrue(CloseSearchCustomerid_and_Groupid_popup.isDisplayed(),"CloseSearchCustomerid_and_Groupid_popup is not displayed");
			CloseSearchCustomerid_and_Groupid_popup.click();
			break;
			
		case "Group":
			wait.until(ExpectedConditions.visibilityOf(selectgroup));
			Assert.assertTrue(selectgroup.isDisplayed(),"selectcustomer is not displayed");
			selectgroup.click();
			wait.until(ExpectedConditions.visibilityOf(GroupidLabel));
			Assert.assertTrue(GroupidLabel.isDisplayed(),"Groupid Label is not displayed");
			wait.until(ExpectedConditions.visibilityOf(Customerid_and_Groupidsearchfield));
			Assert.assertTrue(Customerid_and_Groupidsearchfield.isDisplayed(),"Groupidsearch field is not displayed");
			Customerid_and_Groupidsearchfield.sendKeys("Dharun", Keys.ENTER);
			break;
			
		default:
			break;
		}
		//Notification control
		switch(Notificationchannel)
		{
		case "Email":
			wait.until(ExpectedConditions.visibilityOf(Selectemail));
			Assert.assertTrue(Selectemail.isDisplayed(),"Email radio button is not displayed");
			Selectemail.click();
			wait.until(ExpectedConditions.visibilityOf(Container));
			Assert.assertTrue(Container.isDisplayed(),"Container is not displayed");
			wait.until(ExpectedConditions.visibilityOf(ContainerEmailText));
			Assert.assertTrue(ContainerEmailText.isDisplayed(),"Container EmailText is not displayed");
			//Enter Details
			wait.until(ExpectedConditions.visibilityOf(Language_dropdown));
			Assert.assertTrue(Language_dropdown.isDisplayed(),"Language dropdown is not displayed");
			Select s = new Select(Language_dropdown);
			s.selectByVisibleText("English");
			wait.until(ExpectedConditions.visibilityOf(Emailtheme_dropdown));
			Assert.assertTrue(Emailtheme_dropdown.isDisplayed(),"Emailtheme dropdown is not displayed");
			Select ss = new Select(Emailtheme_dropdown);
			ss.selectByVisibleText("Current Account Theme");
			wait.until(ExpectedConditions.visibilityOf(FromEmail));
			Assert.assertTrue(FromEmail.isDisplayed(),"From Email field is not displayed");
			FromEmail.sendKeys("dharunprasad.kr@wecodee.com");
			wait.until(ExpectedConditions.visibilityOf(Emailsubject));
			Assert.assertTrue(Emailsubject.isDisplayed(),"Emailsubject field is not displayed");
			Emailsubject.sendKeys("Demo");
			wait.until(ExpectedConditions.visibilityOf(EmailIdentifier));
			Assert.assertTrue(EmailIdentifier.isDisplayed(),"EmailIdentifier button is not displayed");
			EmailIdentifier.click();
			wait.until(ExpectedConditions.visibilityOf(Emailclick));
			Assert.assertTrue(Emailclick.isDisplayed(),"Emailclick button is not displayed");
			Emailclick.click();
			
		default:
			break;	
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
			break;
			
		case "YesConfirmButton":
			wait.until(ExpectedConditions.visibilityOf(YesConfirmButton));
			Assert.assertTrue(YesConfirmButton.isDisplayed(),"YesConfirmButton is not displayed");
			YesConfirmButton.click();
			wait.until(ExpectedConditions.urlContains("/campaigns/list"));
			Assert.assertTrue(driver.getCurrentUrl().contains("/campaigns/list"),
			        "User not navigated to campaign list!");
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
	
	public void ClickDetailedRecordsQuicklink()
	{
		wait.until(ExpectedConditions.visibilityOf(DetailedRecordsQuicklink));
		Assert.assertTrue(DetailedRecordsQuicklink.isDisplayed(),"DetailedRecords Quicklink is not displayed");
		DetailedRecordsQuicklink.click();
	}
	
	public void DetailedRecordsPOPUPisdisplayed()
	{
		wait.until(ExpectedConditions.visibilityOf(DetailedRecordsPOPUP));
		Assert.assertTrue(DetailedRecordsPOPUP.isDisplayed(),"DetailedRecords POPUP is not displayed");
	}
	
	public void CloseDetailedRecordsPOPUP()
	{
		wait.until(ExpectedConditions.visibilityOf(CloseDetailedRecordsPOPUP));
		Assert.assertTrue(CloseDetailedRecordsPOPUP.isDisplayed(),"CloseDetailed RecordsPOPUP is not displayed");
		CloseDetailedRecordsPOPUP.click();
	}
	
	public void ClickMoreStatsQuicklink()
	{
		wait.until(ExpectedConditions.visibilityOf(MoreStatsQuicklink));
		Assert.assertTrue(MoreStatsQuicklink.isDisplayed(),"MoreStats Quicklink is not displayed");
		MoreStatsQuicklink.click();
	}
	
	public void ClickReports()
	{
		wait.until(ExpectedConditions.visibilityOf(CampaignStatisticsBreadgrumsTEXT));
		Assert.assertTrue(CampaignStatisticsBreadgrumsTEXT.isDisplayed(),"CampaignStatistics BreadgrumsTEXT is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CampaignStatisticsReports));
		Assert.assertTrue(CampaignStatisticsReports.isDisplayed(),"CampaignStatistics Reports is not displayed");
		CampaignStatisticsReports.click();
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
		wait.until(ExpectedConditions.urlContains("/campaigns/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/campaigns/list"),
		        "User not navigated to campaigns list Screen!");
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
		wait.until(ExpectedConditions.urlContains("/campaigns/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/campaigns/list"),
		        "User not navigated to campaigns List Screen!");
	}
	
	public void ClickCampaignsBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(CampaignsBreadgrums));
		Assert.assertTrue(CampaignsBreadgrums.isDisplayed(),"Campaigngroups Breadgrums is not displayed");
		CampaignsBreadgrums.click();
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
