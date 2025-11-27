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

public class Campaign1 {
	WebDriver driver;
	WebDriverWait wait;
	
	public Campaign1(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	}
	
	@FindBy(xpath="//span[normalize-space()='Approved Records :']")
	WebElement  ApprovedRecordsStatuscard;
	
	@FindBy(xpath="//span[normalize-space()='Pending Records :']")
	WebElement  PendingRecordsStatuscard;

	@FindBy(xpath="//input[@placeholder='Search Here...']")
	WebElement  SearchField;
	
	@FindBy(xpath="//i[text()='close']")
	WebElement  CloseSearchField;
	
	@FindBy(xpath="//span[text()='New Campaign']")
	WebElement  NewCampaign;
	
	@FindBy(xpath="(//tr[@class='each-table-row row-clickable ng-star-inserted'])[1]")
	WebElement  Record1;
	
	@FindBy(xpath="//span[text()='Modify']")
	WebElement  Modify;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;
	
	@FindBy(xpath="//span[normalize-space()='Detailed Records']")
	WebElement  DetailedRecordsQuicklink;
	
	@FindBy(xpath="//div[contains(@class,'p-dialog-content ng-star-inserted')]")
	WebElement  DetailedRecordsPOPUP;
	
	@FindBy(xpath="//span[text()='close']")
	WebElement  CloseDetailedRecordsPOPUP;
	
	@FindBy(xpath="//span[normalize-space()='More Stats']")
	WebElement  MoreStatsQuicklink;
	
	@FindBy(xpath="//span[text()='Campaign Statistics']")
	WebElement  CampaignStatisticsBreadgrumsTEXT;
	
	@FindBy(xpath="//span[text()='Reports']")
	WebElement  CampaignStatisticsReports;
	
	@FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	@FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  CampaignsBreadgrums;

    //Create Forms

    @FindBy(xpath = "//div[@class='main-fields three-fields-cont']//div[1]//we-input[1]//div[1]//div[1]//div[2]//input[1]")
    WebElement EntReferencenum;

    @FindBy(xpath = "//div[@class='content']//div[2]//we-select[1]//div[1]//div[1]//div[2]//select[1]")
    WebElement Selectprocess;

    @FindBy(xpath = "//div[3]//we-input[1]//div[1]//div[1]//div[2]//input[1]")
    WebElement Entcmpname;

    @FindBy(xpath = "//div[4]//we-select[1]//div[1]//div[1]//div[2]//select[1]")
    WebElement Selectcmpcat;

    //Notification To Radio button

    @FindBy(xpath = "//div[5]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement selectcustomer;
    @FindBy(xpath = "//div[5]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement selectgroup;

    //Notification Channel Radio Button

    @FindBy(xpath = "//div[6]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement Selectemail;

    @FindBy(xpath = "//div[6]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement Selectsms;

    @FindBy(xpath = "//body//app-root//div[@class='main-fields three-fields-cont']//div//div[3]//input[1]")
    WebElement SelectWhatsapp;

    //Notification Status Radio Button

    @FindBy(xpath = "//div[7]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement Selectenable;
    @FindBy(xpath = "//div[7]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement SelectDisable;

    //Schedule To Radio button

    @FindBy(xpath = "//div[8]//we-radio[1]//div[1]//div[1]//div[2]//div[1]//input[1]")
    WebElement Selectnow;
    @FindBy(xpath = "//div[8]//we-radio[1]//div[1]//div[1]//div[2]//div[2]//input[1]")
    WebElement Selectlater;









	public void ClickNewCampaign()
	{
		wait.until(ExpectedConditions.visibilityOf(NewCampaign));
		Assert.assertTrue(NewCampaign.isDisplayed(),"New Campaign button is not displayed");
		NewCampaign.click();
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
	
//	public void ClickRuleCriteriaQuicklink()
//	{
//		wait.until(ExpectedConditions.visibilityOf(RuleCriteriaQuicklink));
//		Assert.assertTrue(RuleCriteriaQuicklink.isDisplayed(),"RuleCriteria Quicklink is not displayed");
//		RuleCriteriaQuicklink.click();
//	}
//	
//	public void RuleCriteriaPOPUPisdisplayed()
//	{
//		wait.until(ExpectedConditions.visibilityOf(RuleCriteriaPOPUP));
//		Assert.assertTrue(RuleCriteriaPOPUP.isDisplayed(),"RuleCriteria POPUP is not displayed");
//	}
//	
//	public void CloseRuleCriteriaPOPUP()
//	{
//		wait.until(ExpectedConditions.visibilityOf(CloseRuleCriteriaPOPUP));
//		Assert.assertTrue(CloseRuleCriteriaPOPUP.isDisplayed(),"Close RuleCriteriaPOPUP is not displayed");
//		CloseRuleCriteriaPOPUP.click();
//	}
	
	public void ClickDetailedRecordsQuicklink()
	{
		wait.until(ExpectedConditions.visibilityOf(DetailedRecordsQuicklink));
		Assert.assertTrue(DetailedRecordsQuicklink.isDisplayed(),"DetailedRecords Quicklink is not displayed");
		DetailedRecordsQuicklink.click();
	}
	
	public void DetailedRecordsPOPUPisdisplayed()
	{
		wait.until(ExpectedConditions.visibilityOf(DetailedRecordsPOPUP));
		Assert.assertTrue(DetailedRecordsPOPUP.isDisplayed(),"DetailedRecords POPUP is not displayed");
	}
	
	public void CloseDetailedRecordsPOPUP()
	{
		wait.until(ExpectedConditions.visibilityOf(CloseDetailedRecordsPOPUP));
		Assert.assertTrue(CloseDetailedRecordsPOPUP.isDisplayed(),"CloseDetailed RecordsPOPUP is not displayed");
		CloseDetailedRecordsPOPUP.click();
	}
	
	public void ClickMoreStatsQuicklink()
	{
		wait.until(ExpectedConditions.visibilityOf(MoreStatsQuicklink));
		Assert.assertTrue(MoreStatsQuicklink.isDisplayed(),"MoreStats Quicklink is not displayed");
		MoreStatsQuicklink.click();
	}
	
	public void ClickReports()
	{
		wait.until(ExpectedConditions.visibilityOf(CampaignStatisticsBreadgrumsTEXT));
		Assert.assertTrue(CampaignStatisticsBreadgrumsTEXT.isDisplayed(),"CampaignStatistics BreadgrumsTEXT is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CampaignStatisticsReports));
		Assert.assertTrue(CampaignStatisticsReports.isDisplayed(),"CampaignStatistics Reports is not displayed");
		CampaignStatisticsReports.click();
	}
	
	public void ClickModifyButton()
	{
		wait.until(ExpectedConditions.visibilityOf(Modify));
		Assert.assertTrue(Modify.isDisplayed(),"Modify button is not displayed");
		Modify.click();
	}
	
	public void ClickCampaignsBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(CampaignsBreadgrums));
		Assert.assertTrue(CampaignsBreadgrums.isDisplayed(),"Campaigngroups Breadgrums is not displayed");
		CampaignsBreadgrums.click();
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
