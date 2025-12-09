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

import GenericUtility.Common_Methods;

public class Admin2_EmailConfiguration {
	WebDriver driver;
	WebDriverWait wait;
	Common_Methods com_Meth;
	
	public Admin2_EmailConfiguration(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		com_Meth = new Common_Methods(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='Approved Records :']")
	WebElement  ApprovedRecordsStatuscard;
	
	@FindBy(xpath="//span[normalize-space()='Pending Records :']")
	WebElement  PendingRecordsStatuscard;

	@FindBy(xpath="//input[@placeholder='Search Here...']")
	WebElement  SearchField;
	
	@FindBy(xpath="//i[text()='close']")
	WebElement  CloseSearchField;
	
	@FindBy(xpath="//span[text()='New Config']")
	WebElement  NewConfig;
	
	//New--------------------
	
		@FindBy(xpath="//span[text()='From Email']/parent::label/parent::div/following-sibling::div/input")
		WebElement  FromEmail;
		
		@FindBy(xpath="//span[text()='From Name']/parent::label/parent::div/following-sibling::div/input")
		WebElement  FromName;
		
		@FindBy(xpath="//label[@for='enableNotification4undefined-checkbox']//span[@class='checkmark']")
		WebElement  DefaultEmail;
		
		@FindBy(xpath="//span[text()='Mail Server User']/parent::label/parent::div/following-sibling::div/input")
		WebElement  MailServerUser;
		
		@FindBy(xpath="//span[text()='Mail Server Password']/parent::label/parent::div/following-sibling::div/input")
		WebElement  MailServerPassword;
		
		@FindBy(xpath="//span[text()='SMTP Server']/parent::label/parent::div/following-sibling::div/input")
		WebElement  SMTPServer;
		
		@FindBy(xpath="//span[text()='SMTP Server']/parent::label/parent::div/following-sibling::div/input")
		WebElement  SMTPPort;
		
		@FindBy(xpath="//span[text()='SMTP Security Type']/parent::label/parent::div/following-sibling::div/select")
		WebElement  SMTPSecurityType;
		
		//------------------------
	
	@FindBy(xpath="/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[2]/div[1]/app-list-email-configuration[1]/div[1]/div[3]/we-section[1]/div[1]/div[1]/div[1]")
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
	
	@FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	@FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  EmailConfigBreadgrums;
	
	public void ClickNewConfig()
	{
		wait.until(ExpectedConditions.visibilityOf(NewConfig));
		Assert.assertTrue(NewConfig.isDisplayed(),"NewConfig button is not displayed");
		NewConfig.click();
	}
	
	public void NewEmailCinfigDetails()
	{
		wait.until(ExpectedConditions.visibilityOf(FromEmail));
		Assert.assertTrue(FromEmail.isDisplayed(),"FromEmail field is not displayed");
		FromEmail.sendKeys("dharunprasad.kr@wecodee.com");
		wait.until(ExpectedConditions.visibilityOf(FromName));
		Assert.assertTrue(FromName.isDisplayed(),"FromName field is not displayed");
		FromName.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(DefaultEmail));
		Assert.assertTrue(DefaultEmail.isDisplayed(),"DefaultEmail checkbox is not displayed");
		DefaultEmail.click();
		wait.until(ExpectedConditions.visibilityOf(MailServerUser));
		Assert.assertTrue(MailServerUser.isDisplayed(),"MailServerUser field is not displayed");
		MailServerUser.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(MailServerPassword));
		Assert.assertTrue(MailServerPassword.isDisplayed(),"MailServerPassword field is not displayed");
		MailServerPassword.sendKeys("Password@123");
		wait.until(ExpectedConditions.visibilityOf(SMTPServer));
		Assert.assertTrue(SMTPServer.isDisplayed(),"SMTPServer field is not displayed");
		SMTPServer.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(SMTPPort));
		Assert.assertTrue(SMTPPort.isDisplayed(),"SMTPPort field is not displayed");
		SMTPPort.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(SMTPSecurityType));
		Assert.assertTrue(SMTPSecurityType.isDisplayed(),"SMTPSecurityType dropdown is not displayed");
		com_Meth.Select(SMTPSecurityType).selectByIndex(1);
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
		wait.until(ExpectedConditions.urlContains("/app-configuration/email-configuration/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/email-configuration/list"),
		        "user not navigated to email-configuration list Screen!");
	}
	
	public void ClickApproveButton()
	{
//		wait.until(ExpectedConditions.visibilityOf(ApproveButtonicon));
//		Assert.assertTrue(ApproveButtonicon.isDisplayed(),"Approve Button icon is not displayed");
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
		wait.until(ExpectedConditions.urlContains("/app-configuration/email-configuration/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/email-configuration/list"),
		        "User not navigated to email-configuration List Screen!");
	}
	
	public void ClickEmailConfigBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(EmailConfigBreadgrums));
		Assert.assertTrue(EmailConfigBreadgrums.isDisplayed(),"User Breadgrums is not displayed");
		EmailConfigBreadgrums.click();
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
