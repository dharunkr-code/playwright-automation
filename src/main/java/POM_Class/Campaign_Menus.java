package POM_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Campaign_Menus {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public Campaign_Menus(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
}
	
	@FindBy(xpath = "//div[@class='family ng-star-inserted']")
	List<WebElement> Menus;
	
	@FindBy(xpath = "//span[text()='dashboard']")
	WebElement Dashboardicon;
	
	@FindBy(xpath = "//span[text()='Dashboard']")
	WebElement Dashboard;
	
	@FindBy(xpath = "//span[text()='switch_account']")
	WebElement Campaign_Managementicon;
	
	@FindBy(xpath = "//span[text()='Campaign Management']")
	WebElement Campaign_Management;
	
	@FindBy(xpath = "//span[text()='groups']")
	WebElement Campaign_groupicon;
	
	@FindBy(xpath = "//div[text()='Campaign Groups']")
	WebElement Campaign_group;
	
	@FindBy(xpath = "//span[text()='campaign']")
	WebElement Campaignicon;
	
	@FindBy(xpath = "//div[text()='Campaign']")
	WebElement Campaign;
	
	@FindBy(xpath = "//span[text()='About Us']")
	WebElement aboutus;
	
	@FindBy(xpath = "//img[@alt='Profile']")
	WebElement ProfilePhoto;
	
	@FindBy(xpath = "//span[text()='BUZZUSER3']")
	WebElement Profilename3;
	
	@FindBy(xpath = "//span[text()='BUZZUSER4']")
	WebElement Profilename4;
	
	@FindBy(xpath = "//span[normalize-space()='buzzuser3@wecodee.com']")
	WebElement Profileemail3;
	
	@FindBy(xpath = "//span[normalize-space()='buzzuser4@wecodee.com']")
	WebElement Profileemail4;
	
	@FindBy(xpath = "//i[text()='mode_edit']")
	WebElement ProfileEditicon;
	
	@FindBy(xpath = "//i[text()='logout']")
	WebElement Signouticon;
	
	@FindBy(xpath = "//span[text()='Sign Out']")
	WebElement Signout;
	
	public void MenuCount(int num)
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(Menus));
		int count = Menus.size();
		Assert.assertEquals(count, num, "The Campaign menu counts are not matched");
	}
	
	public void Click_Dashboard()
	{
		wait.until(ExpectedConditions.visibilityOf(Dashboardicon));
		Assert.assertTrue(Dashboardicon.isDisplayed(),"Dashboard icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Dashboard));
		Assert.assertTrue(Dashboard.isDisplayed(),"Dashboard text is not displayed");
		Dashboard.click();
		wait.until(ExpectedConditions.urlContains("dashboard-campaign"));
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard-campaign"),
		        "User not navigated to campaign dashboard!");
	}
	
	public void Click_Campaign_Management()
	{
		wait.until(ExpectedConditions.visibilityOf(Campaign_Managementicon));
		Assert.assertTrue(Campaign_Managementicon.isDisplayed(),"Campaign Management icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Campaign_Management));
		Campaign_Management.click();
	}
	
	public void Click_Campaign_group()
	{
		wait.until(ExpectedConditions.visibilityOf(Campaign_groupicon));
		Assert.assertTrue(Campaign_groupicon.isDisplayed(),"Campaign group icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Campaign_group));
		Campaign_group.click();
		wait.until(ExpectedConditions.urlContains("/campaign-groups/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/campaign-groups/list"),
		        "User not navigated to Campaign group list!");
	}
	
	public void Click_Campaign()
	{
		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Campaign));
		Campaign.click();
		wait.until(ExpectedConditions.urlContains("campaigns/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("campaigns/list"),
		        "User not navigated to Campaign list!");
	}
	
	public void Click_aboutus()
	{
		wait.until(ExpectedConditions.visibilityOf(aboutus));
		aboutus.click();
		wait.until(ExpectedConditions.urlContains("/about-us"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/about-us"),
		        "User not navigated to aboutus!");
	}
	
	public void VisibilityofProfilemenu3()
	{
		wait.until(ExpectedConditions.visibilityOf(ProfilePhoto));
		Assert.assertTrue(ProfilePhoto.isDisplayed(),"Profile Photo is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profilename3));
		Assert.assertTrue(Profilename3.isDisplayed(),"Profile name is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profileemail3));
		Assert.assertTrue(Profileemail3.isDisplayed(),"Profile email is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ProfileEditicon));
		Assert.assertTrue(ProfileEditicon.isDisplayed(),"Profile Edit icon is not displayed");
	}
	
	public void VisibilityofProfilemenu4()
	{
		wait.until(ExpectedConditions.visibilityOf(ProfilePhoto));
		Assert.assertTrue(ProfilePhoto.isDisplayed(),"Profile Photo is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profilename4));
		Assert.assertTrue(Profilename4.isDisplayed(),"Profile name is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profileemail4));
		Assert.assertTrue(Profileemail4.isDisplayed(),"Profile email is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ProfileEditicon));
		Assert.assertTrue(ProfileEditicon.isDisplayed(),"Profile Edit icon is not displayed");
	}
	
	public void ClickProfileEditicon()
	{
		wait.until(ExpectedConditions.visibilityOf(ProfileEditicon));
		Assert.assertTrue(ProfileEditicon.isDisplayed(),"Profile Edit icon is not displayed");
		ProfileEditicon.click();
	}
	
	public void ClickonSignout()
	{
		wait.until(ExpectedConditions.visibilityOf(Signouticon));
		Assert.assertTrue(Signouticon.isDisplayed(),"Signout icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Signout));
		Signout.click();
		
	}
	
	
	
	

}
