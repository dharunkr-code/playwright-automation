package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Ntfm1_Specialday {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm1_Specialday(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement spcnewSpecialDay;
    
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Spsearch;
    
    @FindBy(xpath="//i[text()='close']")
   	WebElement  CloseSearchField;
    
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement spcapproved;
    
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement spcpendingrecords;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-special-day[@class='ng-star-inserted']/div[@id='email-theme-list-cont']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]")
    WebElement spc1stelement;

  //Expand profile
    @FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement spccustprofile1stmodify;

//    @FindBy(xpath = "//span[normalize-space()='Submit']")
//    WebElement spcSubmit;
//
//    @FindBy(xpath = "//button[normalize-space()='No, Go Back']")
//    WebElement spcalertclose;
//
//    @FindBy(xpath = "//button[normalize-space()='Yes, Confirm']")
//    WebElement spcalertconfirm;
//
//    @FindBy(xpath = "//span[normalize-space()='Cancel']")
//    WebElement spccancel;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-controls[@class='ng-star-inserted']/div[@id='list-noti-ctrl']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement spcpending1st;
    
    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
   	WebElement  SpecialDayBreadgrums;
       
      @FindBy(xpath="//button[contains(@class,'next-btn')]")
   	WebElement  Paginationgreaterthanarrow;
   	
   	@FindBy(xpath="//select[@id='items-per-page']")
   	WebElement  Itemperpage;
   	
   	public void ClickNewSpecialDay()
	{
		wait.until(ExpectedConditions.visibilityOf(spcnewSpecialDay));
		Assert.assertTrue(spcnewSpecialDay.isDisplayed(),"New Special day button is not displayed");
		spcnewSpecialDay.click();
	}
	
	public void ClickApprovedRecordStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(spcapproved));
		Assert.assertTrue(spcapproved.isDisplayed(),"Approved Records Statuscard is not displayed");
		spcapproved.click();
	}
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(spcpendingrecords));
		Assert.assertTrue(spcpendingrecords.isDisplayed(),"Pending Records Statuscard is not displayed");
		spcpendingrecords.click();
	}
	
	public void Searchrecord(String data)
	{
		wait.until(ExpectedConditions.visibilityOf(Spsearch));
		Assert.assertTrue(Spsearch.isDisplayed(),"SearchField is not displayed");
		Spsearch.sendKeys(data);
		wait.until(ExpectedConditions.visibilityOf(CloseSearchField));
		Assert.assertTrue(CloseSearchField.isDisplayed(),"Close SearchField is not displayed");
		CloseSearchField.click();
	}
	
	public void ClickRecord1()
	{
		wait.until(ExpectedConditions.visibilityOf(spcpending1st));
		Assert.assertTrue(spcpending1st.isDisplayed(),"Record1 is not displayed");
		spcpending1st.click();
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
		wait.until(ExpectedConditions.visibilityOf(spccustprofile1stmodify));
		Assert.assertTrue(spccustprofile1stmodify.isDisplayed(),"Modify button is not displayed");
		spccustprofile1stmodify.click();
	}
	
	public void ClickNotificationControlBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(SpecialDayBreadgrums));
		Assert.assertTrue(SpecialDayBreadgrums.isDisplayed(),"Special Day Breadgrums is not displayed");
		SpecialDayBreadgrums.click();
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
