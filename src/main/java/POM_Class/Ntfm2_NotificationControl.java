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

public class Ntfm2_NotificationControl {
    WebDriver driver;
    WebDriverWait wait;
    Common_Methods Com_Meth;

    public Ntfm2_NotificationControl(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        Com_Meth = new Common_Methods(driver);
    }

    
    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement NcNewControl;
    
    @FindBy(xpath = "//span[text()='Notification Type']/parent::label/parent::div/following-sibling::div/input")
    WebElement NotificationType;
    
    @FindBy(xpath = "//select[@id='we-select']")
    WebElement AccountType_Dropdown;
    
    @FindBy(xpath = "(//textarea[@id='we-textarea'])[1]")
    WebElement Description;
    
    @FindBy(xpath = "//div[@class='class-options']//div[@class='we-radio']//div[1]//input[1]")
    WebElement Basic_NotificationClass;
    
    @FindBy(xpath = "//div[@class='subtypes-cont']//div[@class='we-radio']//div[1]//input[1]")
    WebElement Periodic_Seduled;
    
    @FindBy(xpath = "//span[text()='Interval (Every N minutes)']/parent::label/parent::div/following-sibling::div/input")
    WebElement Interval;
    
    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[2]/div[1]/app-new-notification-control[1]/form[1]/div[1]/div[2]/div[4]/div[2]/we-radio[1]/div[1]/div[1]/div[2]/div[1]/input[1]")
    WebElement Transaction_TransactionalType;
    
    @FindBy(xpath = "//span[text()='Data Model']/parent::label/parent::div/following-sibling::div/input")
    WebElement DataModel;
    
    @FindBy(xpath = "(//textarea[@id='we-textarea'])[2]")
    WebElement RecordType;
    
    @FindBy(xpath = "//span[@class='btn-text' and text()='Validate']")
    WebElement Validate_Button;
    
    @FindBy(xpath = "//div[@id='noti-type-tag-sub-fields']")
    WebElement NotificationType_Subfield;
    //-------------------------
    
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement etsearch;
    
    @FindBy(xpath="//i[text()='close']")
   	WebElement  CloseSearchField;
    
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement ncapproved;
    
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement ncpendingrecords;
    
    //Select 1st element
    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-controls[@class='ng-star-inserted']/div[@id='list-noti-ctrl']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement nc1stelement;

    //Expand profile
    @FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement nccustprofile1stmodify;

//    @FindBy(xpath = "//span[normalize-space()='Submit']")
//    WebElement ncSubmit;
//
//    @FindBy(xpath = "//button[normalize-space()='No, Go Back']")
//    WebElement ncalertclose;
//
//    @FindBy(xpath = "//button[normalize-space()='Yes, Confirm']")
//    WebElement ncalertconfirm;
//
//    @FindBy(xpath = "//span[normalize-space()='Cancel']")
//    WebElement nccancel;

    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  NotificationControlBreadgrums;
    
    @FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
    
	
	public void ClickNewControl()
	{
		wait.until(ExpectedConditions.visibilityOf(NcNewControl));
		Assert.assertTrue(NcNewControl.isDisplayed(),"New Control button is not displayed");
		NcNewControl.click();
	}
	
	public void NewControlDetails()
	{
		wait.until(ExpectedConditions.visibilityOf(NotificationType));
		Assert.assertTrue(NotificationType.isDisplayed(),"NotificationType field is not displayed");
		NotificationType.sendKeys("IT LOAN ALERT");
		wait.until(ExpectedConditions.visibilityOf(AccountType_Dropdown));
		Assert.assertTrue(AccountType_Dropdown.isDisplayed(),"AccountType_Dropdown is not displayed");
		Com_Meth.Select(AccountType_Dropdown).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(Description));
		Assert.assertTrue(Description.isDisplayed(),"Description is not displayed");
		Description.sendKeys("IT Loan alert");
		wait.until(ExpectedConditions.visibilityOf(Basic_NotificationClass));
		Assert.assertTrue(Basic_NotificationClass.isDisplayed(),"Basic_NotificationClass Radio button is not displayed");
		Basic_NotificationClass.click();
		wait.until(ExpectedConditions.visibilityOf(Periodic_Seduled));
		Assert.assertTrue(Periodic_Seduled.isDisplayed(),"Periodic_Seduled Radio button is not displayed");
		if(Periodic_Seduled.isDisplayed())
		{
			Periodic_Seduled.click();
			wait.until(ExpectedConditions.visibilityOf(Interval));
			Assert.assertTrue(Interval.isDisplayed(),"Interval field is not displayed");
			Interval.sendKeys("60");
		}
		wait.until(ExpectedConditions.visibilityOf(Transaction_TransactionalType));
		Assert.assertTrue(Transaction_TransactionalType.isDisplayed(),"Transaction_TransactionalType radio button is not displayed");
		Transaction_TransactionalType.click();
		wait.until(ExpectedConditions.visibilityOf(DataModel));
		Assert.assertTrue(DataModel.isDisplayed(),"DataModel field is not displayed");
		DataModel.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(Validate_Button));
		Assert.assertTrue(Validate_Button.isDisplayed(),"Validate_Button is not displayed");
		
		if(Validate_Button.isDisplayed())
		{
			Validate_Button.click();
			wait.until(ExpectedConditions.visibilityOf(NotificationType_Subfield));
			Assert.assertTrue(NotificationType_Subfield.isDisplayed(),"NotificationType_Subfield is not displayed");
		}
		
	}
	
	public void ClickApprovedRecordStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(ncapproved));
		Assert.assertTrue(ncapproved.isDisplayed(),"Approved Records Statuscard is not displayed");
		ncapproved.click();
	}
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(ncpendingrecords));
		Assert.assertTrue(ncpendingrecords.isDisplayed(),"Pending Records Statuscard is not displayed");
		ncpendingrecords.click();
	}
	
	public void Searchrecord(String data)
	{
		wait.until(ExpectedConditions.visibilityOf(etsearch));
		Assert.assertTrue(etsearch.isDisplayed(),"SearchField is not displayed");
		etsearch.sendKeys(data);
		wait.until(ExpectedConditions.visibilityOf(CloseSearchField));
		Assert.assertTrue(CloseSearchField.isDisplayed(),"Close SearchField is not displayed");
		CloseSearchField.click();
	}
	
	public void ClickRecord1()
	{
		wait.until(ExpectedConditions.visibilityOf(nc1stelement));
		Assert.assertTrue(nc1stelement.isDisplayed(),"Record1 is not displayed");
		nc1stelement.click();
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
		wait.until(ExpectedConditions.visibilityOf(nccustprofile1stmodify));
		Assert.assertTrue(nccustprofile1stmodify.isDisplayed(),"Modify button is not displayed");
		nccustprofile1stmodify.click();
	}
	
	public void ClickNotificationControlBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(NotificationControlBreadgrums));
		Assert.assertTrue(NotificationControlBreadgrums.isDisplayed(),"Notification Control Breadgrums is not displayed");
		NotificationControlBreadgrums.click();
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