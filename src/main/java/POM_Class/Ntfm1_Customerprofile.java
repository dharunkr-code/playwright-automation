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

public class Ntfm1_Customerprofile {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm1_Customerprofile(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    //Common Approve Records
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement Ntfapproved;
    
    //Common Pending records
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement Ntfpendingrecords;
    
  //Search
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Ntfsearch;
    
    @FindBy(xpath="//i[text()='close']")
	WebElement  CloseSearchField;

    //Select 1st item
    @FindBy(xpath = "//tbody/tr[2]/td[1]")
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
//        WebElement NtfSubmit;
//
//    @FindBy(xpath = "//span[normalize-space()='Cancel']")
//    WebElement Ntfcancel;
//
//    //Cancel alert
//    @FindBy(xpath = "//button[@class='secondary']")
//    WebElement Ntfalertback;
//
//    //Confirm alert
//    @FindBy(xpath = "//button[@class='primary']")
//    WebElement Ntfalertconfirm;
//
//    //Common Submit
//    @FindBy(xpath = "//span[normalize-space()='Submit']")
//    WebElement Ntfcustprofile1stmodifySubmit;
//
//    //Common Cancel
//    @FindBy(xpath = "//span[normalize-space()='Cancel']")
//    WebElement Ntfcustprofile1stmodifycancel;
//
//    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
//    WebElement Ntfcustomerprofile;

	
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
	
	public void ClickCampaigngroupsBreadgrums()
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
