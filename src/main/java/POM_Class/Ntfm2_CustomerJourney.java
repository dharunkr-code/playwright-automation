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

public class Ntfm2_CustomerJourney  {
    WebDriver driver;
    WebDriverWait wait;
    Common_Methods com_meth;

    public Ntfm2_CustomerJourney (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        com_meth = new Common_Methods(driver);
    }

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement CjNewJourney;
    
    @FindBy(xpath = "(//input[@class='ng-untouched ng-pristine ng-invalid ng-star-inserted'])[1]")
    WebElement JourneyName;
    
    @FindBy(xpath = "(//input[@id='accountType-radio'])[1]")
    WebElement individualCustomertype;
    
    @FindBy(xpath = "(//input[@id='accountType-radio'])[2]")
    WebElement CorprateCustomertype;
    
    @FindBy(xpath = "//div[@class='p-multiselect-label-container']")
    WebElement CustomerSegnmentField;
    
    @FindBy(xpath = "//span[text()='NOR_IND']")
    WebElement CustomerSegnment_Option;
    
    @FindBy(xpath = "//div[@id='top-level-fields']//div[1]//we-select[1]//div[1]//div[1]//div[2]//select[1]")
    WebElement FromEmailthemedropdown;
    
    @FindBy(xpath = "//div[@class='notification-box']//div[2]//we-select[1]//div[1]//div[1]//div[2]//select[1]")
    WebElement SMSGatewaydropdown;
    
    @FindBy(xpath = "//div[3]//we-select[1]//div[1]//div[1]//div[2]//select[1]")
    WebElement Whatsappdropdown;
    
    @FindBy(xpath = "//span[normalize-space()='Add']")
    WebElement AddEventsbutton;
    
    @FindBy(xpath = "(//input[@type='text'])[2]")
    WebElement EventName;
    
    @FindBy(xpath = "(//input[@type='text'])[3]")
    WebElement NotificationTime;
    
    @FindBy(xpath = "//div[@class='event-card ng-star-inserted']//div[@id='top-level-fields']//div//select[@id='we-select']")
    WebElement NotificationTemplate;
    
    @FindBy(xpath = "//div[@class='event-card ng-star-inserted']//div[@class='we-radio']//div[1]//input[1]")
    WebElement SpecialDay_EventType;
    
    @FindBy(xpath = "//div[@class='ng-touched ng-dirty ng-invalid']//select[@id='we-select']")
    WebElement SpecialDay_EventType_dropdown;
  
    
    @FindBy(xpath = "//div[@class='field column']//div[2]//input[1]")
    WebElement TriggerBased_EventType;
    
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Cjsearch;
    
    @FindBy(xpath="//i[text()='close']")
   	WebElement  CloseSearchField;

    @FindBy(xpath = "(//tr[@class='each-table-row row-clickable ng-star-inserted'])[1]")
    WebElement ntp1stelement;

  //Expand profile
    @FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement ntpcustprofile1stmodify;
    
    @FindBy(xpath="//span[normalize-space()='Approved Records :']")
	WebElement  ApprovedRecordsStatuscard;
	
	@FindBy(xpath="//span[normalize-space()='Pending Records :']")
	WebElement  PendingRecordsStatuscard;

//    @FindBy(xpath = "//span[normalize-space()='Submit']")
//    WebElement ntpSubmit;
//
//    @FindBy(xpath = "//button[normalize-space()='No, Go Back']")
//    WebElement ntpalertclose;
//
//    @FindBy(xpath = "//button[normalize-space()='Yes, Confirm']")
//    WebElement ntpalertconfirm;
//
//    @FindBy(xpath = "//span[normalize-space()='Cancel']")
//    WebElement ntpcancel;
    
    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
   	WebElement  CustomerJourneyBreadgrums;
       
      @FindBy(xpath="//button[contains(@class,'next-btn')]")
   	WebElement  Paginationgreaterthanarrow;
   	
   	@FindBy(xpath="//select[@id='items-per-page']")
   	WebElement  Itemperpage;

   	
   	public void ClickNewTemplate()
	{
		wait.until(ExpectedConditions.visibilityOf(CjNewJourney));
		Assert.assertTrue(CjNewJourney.isDisplayed(),"New Journey button is not displayed");
		CjNewJourney.click();
	}
   	
   	public void NewTemplateDetails()
   	{
   		wait.until(ExpectedConditions.visibilityOf(JourneyName));
		Assert.assertTrue(JourneyName.isDisplayed(),"JourneyName is not displayed");
		JourneyName.sendKeys("IT Loans");
		wait.until(ExpectedConditions.visibilityOf(individualCustomertype));
		Assert.assertTrue(individualCustomertype.isDisplayed(),"individual Customertype is not displayed");
		individualCustomertype.click();
		wait.until(ExpectedConditions.visibilityOf(CustomerSegnmentField));
		Assert.assertTrue(CustomerSegnmentField.isDisplayed(),"Customer Segnment Field is not displayed");
		CustomerSegnmentField.click();
		wait.until(ExpectedConditions.visibilityOf(CustomerSegnment_Option));
		Assert.assertTrue(CustomerSegnment_Option.isDisplayed(),"CustomerSegnment_Option is not displayed");
		CustomerSegnment_Option.click();
		CustomerSegnmentField.click();
		wait.until(ExpectedConditions.visibilityOf(FromEmailthemedropdown));
		Assert.assertTrue(FromEmailthemedropdown.isDisplayed(),"FromEmailtheme dropdown is not displayed");
		com_meth.Select(FromEmailthemedropdown).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(SMSGatewaydropdown));
		Assert.assertTrue(SMSGatewaydropdown.isDisplayed(),"SMSGatewaydropdown dropdown is not displayed");
		com_meth.Select(SMSGatewaydropdown).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(Whatsappdropdown));
		Assert.assertTrue(Whatsappdropdown.isDisplayed(),"Whatsappdropdown dropdown is not displayed");
		com_meth.Select(Whatsappdropdown).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(EventName));
		Assert.assertTrue(EventName.isDisplayed(),"EventName field is not displayed");
		EventName.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(NotificationTime));
		Assert.assertTrue(NotificationTime.isDisplayed(),"FromEmailtheme dropdown is not displayed");
		NotificationTime.sendKeys("11:11");
		wait.until(ExpectedConditions.visibilityOf(NotificationTemplate));
		Assert.assertTrue(NotificationTemplate.isDisplayed(),"NotificationTemplate dropdown is not displayed");
		com_meth.Select(NotificationTemplate).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(SpecialDay_EventType));
		Assert.assertTrue(SpecialDay_EventType.isDisplayed(),"SpecialDay_EventType radiobox is not displayed");
		SpecialDay_EventType.click();
		wait.until(ExpectedConditions.visibilityOf(SpecialDay_EventType_dropdown));
		Assert.assertTrue(SpecialDay_EventType_dropdown.isDisplayed(),"SpecialDay_EventType dropdown is not displayed");
		com_meth.Select(SpecialDay_EventType_dropdown).selectByIndex(1);
   	}
	
	public void ClickRecord1()
	{
		wait.until(ExpectedConditions.visibilityOf(ntp1stelement));
		Assert.assertTrue(ntp1stelement.isDisplayed(),"Record1 is not displayed");
		ntp1stelement.click();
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
		wait.until(ExpectedConditions.visibilityOf(ntpcustprofile1stmodify));
		Assert.assertTrue(ntpcustprofile1stmodify.isDisplayed(),"Modify button is not displayed");
		ntpcustprofile1stmodify.click();
	}
	
	public void ClickCustomerJourneyBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(CustomerJourneyBreadgrums));
		Assert.assertTrue(CustomerJourneyBreadgrums.isDisplayed(),"Customer Journey Breadgrums is not displayed");
		CustomerJourneyBreadgrums.click();
	}
	
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(PendingRecordsStatuscard));
		Assert.assertTrue(PendingRecordsStatuscard.isDisplayed(),"Pending Records Statuscard is not displayed");
		PendingRecordsStatuscard.click();
	}
	
	public void Searchrecord(String data)
	{
		wait.until(ExpectedConditions.visibilityOf(Cjsearch));
		Assert.assertTrue(Cjsearch.isDisplayed(),"SearchField is not displayed");
		Cjsearch.sendKeys(data);
		wait.until(ExpectedConditions.visibilityOf(CloseSearchField));
		Assert.assertTrue(CloseSearchField.isDisplayed(),"Close SearchField is not displayed");
		CloseSearchField.click();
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
