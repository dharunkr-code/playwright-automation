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

public class Admin2_JobControl {
	WebDriver driver;
	WebDriverWait wait;
	
	public Admin2_JobControl(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}
	
	@FindBy(xpath="//tbody/tr[2]/td[5]/div[1]/span[3]/i[1]")
	WebElement  JobLog;
	
	@FindBy(xpath="//div[contains(@class,'p-dialog-content ng-star-inserted')]")
	WebElement  JobLogPOPUP;
	
	@FindBy(xpath="//i[text()='close']")
	WebElement  CloseJobLogPOPUP;
	
	@FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	
	public void ClickJobLog()
	{
		wait.until(ExpectedConditions.visibilityOf(JobLog));
		Assert.assertTrue(JobLog.isDisplayed(),"JobLog icon is not displayed");
		JobLog.click();
		wait.until(ExpectedConditions.visibilityOf(JobLogPOPUP));
		Assert.assertTrue(JobLogPOPUP.isDisplayed(),"JobLog popup is not displayed");
		
	}
	
	public void CloseJobLogpopup()
	{
		wait.until(ExpectedConditions.visibilityOf(CloseJobLogPOPUP));
		Assert.assertTrue(CloseJobLogPOPUP.isDisplayed(),"JobLog popup cancel icon is not displayed");
		CloseJobLogPOPUP.click();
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
