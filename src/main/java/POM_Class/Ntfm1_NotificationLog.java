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

public class Ntfm1_NotificationLog {
	WebDriver driver;
    WebDriverWait wait;

    public Ntfm1_NotificationLog(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

   
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement NAsearch;
    
    @FindBy(xpath="//i[text()='close']")
   	WebElement  CloseSearchField;
    
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement napapproved;
    
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement nappendingrecords;

    @FindBy(xpath = "(//tr[@class='each-table-row row-clickable ng-star-inserted'])[1]")
    WebElement nap1stelement;
    
    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
   	WebElement  NotificationLogBreadgrums;
       
      @FindBy(xpath="//button[contains(@class,'next-btn')]")
   	WebElement  Paginationgreaterthanarrow;
   	
   	@FindBy(xpath="//select[@id='items-per-page']")
   	WebElement  Itemperpage;

   	
   	
	public void ClickApprovedRecordStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(napapproved));
		Assert.assertTrue(napapproved.isDisplayed(),"Approved Records Statuscard is not displayed");
		napapproved.click();
	}
	
	public void ClickPendingRecordsStatuscard()
	{
		wait.until(ExpectedConditions.visibilityOf(nappendingrecords));
		Assert.assertTrue(nappendingrecords.isDisplayed(),"Pending Records Statuscard is not displayed");
		nappendingrecords.click();
	}
	
	public void Searchrecord(String data)
	{
		wait.until(ExpectedConditions.visibilityOf(NAsearch));
		Assert.assertTrue(NAsearch.isDisplayed(),"SearchField is not displayed");
		NAsearch.sendKeys(data);
		wait.until(ExpectedConditions.visibilityOf(CloseSearchField));
		Assert.assertTrue(CloseSearchField.isDisplayed(),"Close SearchField is not displayed");
		CloseSearchField.click();
	}
	
	public void ClickRecord1()
	{
		wait.until(ExpectedConditions.visibilityOf(nap1stelement));
		Assert.assertTrue(nap1stelement.isDisplayed(),"Record1 is not displayed");
		nap1stelement.click();
	}
	
	
	
	public void ClickNotificationLogBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(NotificationLogBreadgrums));
		Assert.assertTrue(NotificationLogBreadgrums.isDisplayed(),"Notification Log Breadgrums is not displayed");
		NotificationLogBreadgrums.click();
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
