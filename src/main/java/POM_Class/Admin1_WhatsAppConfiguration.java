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

public class Admin1_WhatsAppConfiguration {
	WebDriver driver;
	WebDriverWait wait;
	
	public Admin1_WhatsAppConfiguration(WebDriver driver)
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
	
	@FindBy(xpath="//span[text()='New Config']")
	WebElement  NewEmailConfig;
	
	//New----------------
	
	@FindBy(xpath="//span[text()='Sender Name']/parent::label/parent::div/following-sibling::div//input")
	WebElement  SenderName;
	
	@FindBy(xpath="//span[text()='WABA Id']/parent::label/parent::div/following-sibling::div//input")
	WebElement  WABAID;
	
	@FindBy(xpath="//span[text()='Phone Number Id']/parent::label/parent::div/following-sibling::div//input")
	WebElement  PhoneNumberId;
	
	@FindBy(xpath="//span[text()='API Base URL']/parent::label/parent::div/following-sibling::div//input")
	WebElement  APIBaseURL;
	
	@FindBy(xpath="//span[text()='Access Token']/parent::label/parent::div/following-sibling::div//input")
	WebElement  AccessToken;
	
	@FindBy(xpath="//span[text()='WebHook Verify Token']/parent::label/parent::div/following-sibling::div//input")
	WebElement  WebHookVerifyToken;
	//---------------------
	
	@FindBy(xpath="(//div[@class='each-section clickable-row ng-star-inserted'])[1]")
	WebElement  Record1;
	
	@FindBy(xpath="//span[text()='Modify']")
	WebElement  Modify;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;
	
	@FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	@FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  AppPropertiesBreadgrums;
	
	public void ClickNewEmailConfig()
	{
		wait.until(ExpectedConditions.visibilityOf(NewEmailConfig));
		Assert.assertTrue(NewEmailConfig.isDisplayed(),"NewEmailConfig button is not displayed");
		NewEmailConfig.click();
	}
	
	public void NewEmailConfigDetails()
	{
		wait.until(ExpectedConditions.visibilityOf(SenderName));
		Assert.assertTrue(SenderName.isDisplayed(),"SenderName field is not displayed");
		SenderName.sendKeys("Demo");
		wait.until(ExpectedConditions.visibilityOf(WABAID));
		Assert.assertTrue(WABAID.isDisplayed(),"WABAID field is not displayed");
		WABAID.sendKeys("Demo1");
		wait.until(ExpectedConditions.visibilityOf(PhoneNumberId));
		Assert.assertTrue(PhoneNumberId.isDisplayed(),"PhoneNumberId field is not displayed");
		PhoneNumberId.sendKeys("9999");
		wait.until(ExpectedConditions.visibilityOf(APIBaseURL));
		Assert.assertTrue(APIBaseURL.isDisplayed(),"APIBaseURL field is not displayed");
		APIBaseURL.sendKeys("WWW.Google.com");
		wait.until(ExpectedConditions.visibilityOf(AccessToken));
		Assert.assertTrue(AccessToken.isDisplayed(),"AccessToken field is not displayed");
		AccessToken.sendKeys("Demo1");
		wait.until(ExpectedConditions.visibilityOf(WebHookVerifyToken));
		Assert.assertTrue(WebHookVerifyToken.isDisplayed(),"WebHookVerifyToken field is not displayed");
		WebHookVerifyToken.sendKeys("Demo");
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
	
	public void ClickAppPropertiesBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(AppPropertiesBreadgrums));
		Assert.assertTrue(AppPropertiesBreadgrums.isDisplayed(),"AppProperties Breadgrums is not displayed");
		AppPropertiesBreadgrums.click();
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
