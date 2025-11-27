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

public class Ntfm2_CustomerJourney  {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm2_CustomerJourney (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement CjNewJourney;
    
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
