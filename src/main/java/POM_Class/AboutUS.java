package POM_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class AboutUS {
	WebDriver driver;
	WebDriverWait wait;
	
	public AboutUS(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}
	
	@FindBy(xpath="//div[contains(@class,'p-dialog-content ng-star-inserted')]")
	WebElement  aboutusPOPUP;
	
	@FindBy(xpath="//span[normalize-space()='About Us']")
	WebElement  AboutUsTEXTinPOPUP;
	
	@FindBy(xpath="//span[text()='close']")
	WebElement  CloseaboutusPOPUP;
	
	public void AboutusPOPUPisdisplayed()
	{
		wait.until(ExpectedConditions.visibilityOf(aboutusPOPUP));
		Assert.assertTrue(aboutusPOPUP.isDisplayed(),"aboutus POPUP is not displayed");
	}
	
	public void AboutusPOPUPTextisdisplayed()
	{
		wait.until(ExpectedConditions.visibilityOf(AboutUsTEXTinPOPUP));
		Assert.assertTrue(AboutUsTEXTinPOPUP.isDisplayed(),"AboutUsTEXT POPUP is not displayed");
	}
	
	public void CloseAboutusPOPUP()
	{
		wait.until(ExpectedConditions.visibilityOf(CloseaboutusPOPUP));
		Assert.assertTrue(CloseaboutusPOPUP.isDisplayed(),"Closeaboutus POPUP is not displayed");
		CloseaboutusPOPUP.click();
	}
}
