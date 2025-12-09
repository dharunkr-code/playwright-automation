package POM_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import GenericUtility.Common_Methods;

public class Ntfm2_Notificationtemplete {
    WebDriver driver;
    WebDriverWait wait;
    Common_Methods Com_Meth;

    public Ntfm2_Notificationtemplete(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        Com_Meth = new Common_Methods(driver);
    }

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement NcNewTemplate;
    
    @FindBy(xpath = "//span[text()='Notification Template Name']/parent::label/parent::div/following-sibling::div/input")
    WebElement NotificationTemplateName;
  
    @FindBy(xpath = "//label[text()='Customer Journey']/preceding-sibling::input")
    WebElement CustomerJourney;
    
    @FindBy(xpath = "//div[@class='template-name']")
    List<WebElement> TemplateName;
    
    @FindBy(xpath = "//span[text()='Language']/parent::label/parent::div/following-sibling::div/select")
    WebElement Language;
    
    @FindBy(xpath = "//span[text()='Email Theme']/parent::label/parent::div/following-sibling::div/select")
    WebElement Emailtheme;
    
    @FindBy(xpath = "//span[text()='Default CC']/parent::label/parent::div/following-sibling::div/input")
    WebElement DefaultCC;
    
    @FindBy(xpath = "//span[text()='Default BCC']/parent::label/parent::div/following-sibling::div/input")
    WebElement DefaultBCC;
    
    @FindBy(xpath = "//span[text()='Email Subject']/parent::label/parent::div/following-sibling::div/input")
    WebElement EmailSubject;
    
    @FindBy(xpath = "//button[text()='Email Identifier']")
    WebElement EmailIdentifier;
    
    //-------------------------
    
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Ncsearch;
    
    @FindBy(xpath="//i[text()='close']")
   	WebElement  CloseSearchField;
    
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement ntpapproved;
    
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement ntppendingrecords;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-templates[@class='ng-star-inserted']/div[@id='list-noti-temp']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]")
    WebElement ntp1stelement;

  //Expand profile
    @FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement ntpcustprofile1stmodify;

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

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-controls[@class='ng-star-inserted']/div[@id='list-noti-ctrl']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement ntppending1st;
    
    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
   	WebElement  NotificationControlBreadgrums;
       
      @FindBy(xpath="//button[contains(@class,'next-btn')]")
   	WebElement  Paginationgreaterthanarrow;
   	
   	@FindBy(xpath="//select[@id='items-per-page']")
   	WebElement  Itemperpage;

   	
   	public void ClickNewTemplate()
	{
		wait.until(ExpectedConditions.visibilityOf(NcNewTemplate));
		Assert.assertTrue(NcNewTemplate.isDisplayed(),"New Template button is not displayed");
		NcNewTemplate.click();
	}
   	
   	public void NewTemplateDetails()
   	{
   		wait.until(ExpectedConditions.visibilityOf(NotificationTemplateName));
		Assert.assertTrue(NotificationTemplateName.isDisplayed(),"Notification TemplateName is not displayed");
		NotificationTemplateName.sendKeys("Apply for IT Loan ");
		for (WebElement template : TemplateName) {

		    wait.until(ExpectedConditions.visibilityOf(template));

		    Assert.assertTrue(template.isDisplayed(), 
		            "Entered TemplateName is not displayed");

		    Assert.assertTrue(template.getText().trim().contains(NotificationTemplateName.getText().trim()),"Entered template name is not reflecting in the Templates");
		}
		wait.until(ExpectedConditions.visibilityOf(CustomerJourney));
		Assert.assertTrue(CustomerJourney.isDisplayed(),"CustomerJourney radio box is not displayed");
		CustomerJourney.click();
		wait.until(ExpectedConditions.visibilityOf(Language));
		Assert.assertTrue(Language.isDisplayed(),"Language Dropdown is not displayed");
		Com_Meth.Select(Language).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(Emailtheme));
		Assert.assertTrue(Emailtheme.isDisplayed(),"Emailtheme Dropdown is not displayed");
		Com_Meth.Select(Emailtheme).selectByIndex(1);
		wait.until(ExpectedConditions.visibilityOf(DefaultCC));
		Assert.assertTrue(DefaultCC.isDisplayed(),"DefaultCC field is not displayed");
		DefaultCC.sendKeys("ME");
		wait.until(ExpectedConditions.visibilityOf(DefaultBCC));
		Assert.assertTrue(DefaultBCC.isDisplayed(),"DefaultBCC field is not displayed");
		DefaultBCC.sendKeys("ME");
		wait.until(ExpectedConditions.visibilityOf(EmailSubject));
		Assert.assertTrue(EmailSubject.isDisplayed(),"Language Dropdown is not displayed");
		EmailSubject.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(EmailIdentifier));
		Assert.assertTrue(EmailIdentifier.isDisplayed(),"EmailIdentifier tag is not displayed");
		EmailIdentifier.click();
   	}
	
	public void ClickApprovedRecordStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(ntpapproved));
		Assert.assertTrue(ntpapproved.isDisplayed(),"Approved Records Statuscard is not displayed");
		ntpapproved.click();
	}
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(ntppendingrecords));
		Assert.assertTrue(ntppendingrecords.isDisplayed(),"Pending Records Statuscard is not displayed");
		ntppendingrecords.click();
	}
	
	public void Searchrecord(String data)
	{
		wait.until(ExpectedConditions.visibilityOf(Ncsearch));
		Assert.assertTrue(Ncsearch.isDisplayed(),"SearchField is not displayed");
		Ncsearch.sendKeys(data);
		wait.until(ExpectedConditions.visibilityOf(CloseSearchField));
		Assert.assertTrue(CloseSearchField.isDisplayed(),"Close SearchField is not displayed");
		CloseSearchField.click();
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
