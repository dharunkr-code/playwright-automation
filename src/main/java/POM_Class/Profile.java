package POM_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Profile {
		
		WebDriver driver;
		WebDriverWait wait;
		
		public Profile(WebDriver driver)
		{
			this.driver = driver;
			PageFactory.initElements(driver, this);
			wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		}
		
		@FindBy(xpath="//div[contains(@class,'p-dialog-content')]")
		WebElement ProfilePopup;
		
		@FindBy(xpath="//span[normalize-space()='User Profile']")
		WebElement UserProfiletab;
		
		@FindBy(xpath="//span[normalize-space()='Password']")
		WebElement Passwordtab;
		
		@FindBy(xpath="//span[normalize-space()='close']")
		WebElement Closeicon;
		
		public void ProfilepopupisDisplayed()
		{
			wait.until(ExpectedConditions.visibilityOf(ProfilePopup));
			Assert.assertTrue(ProfilePopup.isDisplayed(),"Profile Popup is not displayed");
		}
		
		public void ClickUserProfiletab()
		{
			wait.until(ExpectedConditions.visibilityOf(UserProfiletab));
			Assert.assertTrue(UserProfiletab.isDisplayed(),"User Profile tab is not displayed");
			UserProfiletab.click();
		}
		
		public void ClickPasswordtab()
		{
			wait.until(ExpectedConditions.visibilityOf(Passwordtab));
			Assert.assertTrue(Passwordtab.isDisplayed(),"Password tab is not displayed");
			Passwordtab.click();
		}
		
		public void ClickCloseicon()
		{
			wait.until(ExpectedConditions.visibilityOf(Closeicon));
			Assert.assertTrue(Closeicon.isDisplayed(),"Close icon is not displayed");
			Closeicon.click();
			
		}

}
