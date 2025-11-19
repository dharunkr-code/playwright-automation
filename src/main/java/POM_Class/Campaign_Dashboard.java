package POM_Class;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Campaign_Dashboard {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public Campaign_Dashboard(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}
	
	@FindBy(xpath="//span[normalize-space()='Overall Campaign Status']")
	WebElement OverallCampaignStatus;
	
	public void Validation()
	{
		assertTrue(OverallCampaignStatus.isDisplayed(), "OverallCampaignStatus is not displayed");
	}

}
