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

public class Ntfm1_Emailtheme {
    WebDriver driver;
    WebDriverWait wait;
    Common_Methods Com_Meth;

    public Ntfm1_Emailtheme(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        Com_Meth = new Common_Methods(driver);
    }
    
    
    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement etnewtheme;
    
    @FindBy(xpath = "//input[@class='ng-untouched ng-pristine ng-invalid ng-star-inserted']")
    WebElement ThemeName;
  
    @FindBy(xpath="//input[@id='we-file']")
	WebElement  fileinput;
    
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement etsearch;
    
    @FindBy(xpath="//i[text()='close']")
   	WebElement  CloseSearchField;
    
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement etapproved;

    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement etpendingrecords;
    
    //Select 1st item
    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-email-theme[@class='ng-star-inserted']/div[@id='email-theme-list-cont']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement etcustprofile1st;

  //Expand profile
    @FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;
	
	@FindBy(xpath = "//i[normalize-space()='download_2']")
    WebElement etdownloadtheme;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement etcustprofile1stmodify;
    
    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  EmailThemeBreadgrums;
    
    @FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	
	
	
	public void ClickNewEmailThrme()
	{
		wait.until(ExpectedConditions.visibilityOf(etnewtheme));
		Assert.assertTrue(etnewtheme.isDisplayed(),"New Email Theme button is not displayed");
		etnewtheme.click();
	}
	
	public void NewEmailThemeDetails()
	{
		wait.until(ExpectedConditions.visibilityOf(ThemeName));
		Assert.assertTrue(ThemeName.isDisplayed(),"ThemeName field is not displayed");
		ThemeName.sendKeys("Demo Theme");
		wait.until(ExpectedConditions.visibilityOf(fileinput));
		Assert.assertTrue(fileinput.isDisplayed(),"Fileinput field is not displayed");
		Com_Meth.fileupload(fileinput);
	}
	
	public void ClickApprovedRecordStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(etapproved));
		Assert.assertTrue(etapproved.isDisplayed(),"Approved Records Statuscard is not displayed");
		etapproved.click();
	}
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(etpendingrecords));
		Assert.assertTrue(etpendingrecords.isDisplayed(),"Pending Records Statuscard is not displayed");
		etpendingrecords.click();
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
		wait.until(ExpectedConditions.visibilityOf(etcustprofile1st));
		Assert.assertTrue(etcustprofile1st.isDisplayed(),"Record1 is not displayed");
		etcustprofile1st.click();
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
		wait.until(ExpectedConditions.visibilityOf(etcustprofile1stmodify));
		Assert.assertTrue(etcustprofile1stmodify.isDisplayed(),"Modify button is not displayed");
		etcustprofile1stmodify.click();
	}
	
	public WebElement Passmodify()
	{
		return etcustprofile1stmodify;
	}
	
	public void ClickDownloadButton()
	{
		wait.until(ExpectedConditions.visibilityOf(etdownloadtheme));
		Assert.assertTrue(etdownloadtheme.isDisplayed(),"Download button is not displayed");
		etdownloadtheme.click();
	}
	
	public void ClickEmailThemeBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(EmailThemeBreadgrums));
		Assert.assertTrue(EmailThemeBreadgrums.isDisplayed(),"Email Theme Breadgrums is not displayed");
		EmailThemeBreadgrums.click();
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
