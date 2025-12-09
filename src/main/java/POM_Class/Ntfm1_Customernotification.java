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

public class Ntfm1_Customernotification {
    WebDriver driver;
    WebDriverWait wait;
    Common_Methods com_meth;

    public Ntfm1_Customernotification(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        com_meth = new Common_Methods(driver);
    }

    
    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement Ntfnewcustomernotification;
    
    @FindBy(xpath = "//div[@class='radio-btns-cont']//div[1]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement individual_CustomerType;
    
    @FindBy(xpath = "//select[@id='we-select']")
    WebElement CustomerSegnment_individual;
    
    @FindBy(xpath = "//div[@class='fields']//div[2]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement AllBranches_NotificationBranch;
    
    @FindBy(xpath = "(//span[@class='checkmark'])[1]")
    WebElement email_ZanzibarRevolution;

    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[2]/div[1]/app-new-customer-notification[1]/form[1]/div[1]/div[3]/div[1]/table[1]/tbody[1]/tr[1]/td[6]")
    WebElement PreviewButton_CustomerNotification;
    
    @FindBy(xpath = "//span[text()='Notification Template']")
    WebElement NotificationTemplatepopuptext;
  
    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[2]/div[1]/app-new-customer-notification[1]/form[1]/div[1]/div[4]/div[1]/table[1]/tbody[1]/tr[1]/td[2]/label[1]/span[1]")
    WebElement email_Fundtransfer;
    		
    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[2]/div[1]/app-new-customer-notification[1]/form[1]/div[1]/div[4]/div[1]/table[1]/tbody[1]/tr[1]/td[6]")
    WebElement PreviewButton_AccountNotification;
  
    
    
    
    
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Ntfsearch;
    
    @FindBy(xpath="//i[text()='close']")
   	WebElement  CloseSearchField;
    
    //Common Approve Records
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement Ntfapproved;

    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement Ntfpendingrecords;

    //Select 1st item
    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-customer-notifications[@class='ng-star-inserted']/div[@id='list-cust-noti']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]/div[1]")
    WebElement Ntfcustprofile1st;

    //Expand profile
    @FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;

    //Click modify
    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement Ntfcustprofile1stmodify;
    
    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  CustomerProfileBreadgrums;

    @FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;

//    @FindBy(xpath = "//span[normalize-space()='Submit']")
//    WebElement NtfSubmit;
//
//    @FindBy(xpath = "//span[normalize-space()='Cancel']")
//    WebElement Ntfcancel;

    
	public void ClickNewCustomerNotification()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfnewcustomernotification));
		Assert.assertTrue(Ntfnewcustomernotification.isDisplayed(),"New Customer Notification button is not displayed");
		Ntfnewcustomernotification.click();
	}
	
	public void NewCustomerNotificationDetails()
	{
		wait.until(ExpectedConditions.visibilityOf(individual_CustomerType));
		Assert.assertTrue(individual_CustomerType.isDisplayed(),"individual radio button is not displayed");
		individual_CustomerType.click();
		wait.until(ExpectedConditions.visibilityOf(CustomerSegnment_individual));
		Assert.assertTrue(CustomerSegnment_individual.isDisplayed(),"CustomerSegnment_individual dropdown is not displayed");
		com_meth.Select(CustomerSegnment_individual).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(AllBranches_NotificationBranch));
		Assert.assertTrue(AllBranches_NotificationBranch.isDisplayed(),"AllBranches_NotificationBranch radio button is not displayed");
		AllBranches_NotificationBranch.click();
		wait.until(ExpectedConditions.visibilityOf(email_ZanzibarRevolution));
		Assert.assertTrue(email_ZanzibarRevolution.isDisplayed(),"email_ZanzibarRevolution Check box is not displayed");
		email_ZanzibarRevolution.click();
		wait.until(ExpectedConditions.visibilityOf(PreviewButton_CustomerNotification));
		Assert.assertTrue(PreviewButton_CustomerNotification.isDisplayed(),"PreviewButton_CustomerNotification is not displayed");
		PreviewButton_CustomerNotification.click();
		com_meth.popupisDisplayed();
		wait.until(ExpectedConditions.visibilityOf(NotificationTemplatepopuptext));
		Assert.assertTrue(NotificationTemplatepopuptext.isDisplayed(),"NotificationTemplatepopuptext is not displayed");
		com_meth.closePopup();
		wait.until(ExpectedConditions.urlContains("/customer-notifications/new-customer-notifications"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/customer-notifications/new-customer-notifications"),
		        "User not navigated to customer-notifications list!");
		//email_Fundtransfer
		wait.until(ExpectedConditions.visibilityOf(email_Fundtransfer));
		Assert.assertTrue(email_Fundtransfer.isDisplayed(),"email_Fundtransfer Check box is not displayed");
		email_Fundtransfer.click();
		wait.until(ExpectedConditions.visibilityOf(PreviewButton_AccountNotification));
		Assert.assertTrue(PreviewButton_AccountNotification.isDisplayed(),"PreviewButton_AccountNotification is not displayed");
		PreviewButton_AccountNotification.click();
		com_meth.popupisDisplayed();
		wait.until(ExpectedConditions.visibilityOf(NotificationTemplatepopuptext));
		Assert.assertTrue(NotificationTemplatepopuptext.isDisplayed(),"NotificationTemplatepopuptext is not displayed");
		com_meth.closePopup();
		wait.until(ExpectedConditions.urlContains("/customer-notifications/new-customer-notifications"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/customer-notifications/new-customer-notifications"),
		        "User not navigated to customer-notifications list!");
	}
	
	public void ClickApprovedRecordStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfapproved));
		Assert.assertTrue(Ntfapproved.isDisplayed(),"Approved Records Statuscard is not displayed");
		Ntfapproved.click();
	}
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfpendingrecords));
		Assert.assertTrue(Ntfpendingrecords.isDisplayed(),"Pending Records Statuscard is not displayed");
		Ntfpendingrecords.click();
	}
	
	public void Searchrecord(String data)
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfsearch));
		Assert.assertTrue(Ntfsearch.isDisplayed(),"SearchField is not displayed");
		Ntfsearch.sendKeys(data);
		wait.until(ExpectedConditions.visibilityOf(CloseSearchField));
		Assert.assertTrue(CloseSearchField.isDisplayed(),"Close SearchField is not displayed");
		CloseSearchField.click();
	}
	
	public void ClickRecord1()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfcustprofile1st));
		Assert.assertTrue(Ntfcustprofile1st.isDisplayed(),"Record1 is not displayed");
		Ntfcustprofile1st.click();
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
		wait.until(ExpectedConditions.visibilityOf(Ntfcustprofile1stmodify));
		Assert.assertTrue(Ntfcustprofile1stmodify.isDisplayed(),"Modify button is not displayed");
		Ntfcustprofile1stmodify.click();
	}
	
	public void ClickCustomerNotificationBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(CustomerProfileBreadgrums));
		Assert.assertTrue(CustomerProfileBreadgrums.isDisplayed(),"Customer Profile Breadgrums is not displayed");
		CustomerProfileBreadgrums.click();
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
