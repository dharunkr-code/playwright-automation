package POM_Class;

import java.time.Duration;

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
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='dashboard']")
	WebElement Dashboardicon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='custom-design-menu menuNav flex items-center w-full rounded-md transition hover:bg-gray-100 active bg-[#E3F2FF] ng-star-inserted']")
	WebElement Dashboard;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='switch_account']")
	WebElement Campaign_Managementicon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//span[@class='flex items-center']")
	WebElement Campaign_Management;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='groups']")
	WebElement Campaign_groupicon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='custom-design-menu menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition sub-active font-semibold text-blue-600']")
	WebElement Campaign_group;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='campaign']")
	WebElement Campaignicon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition']")
	WebElement Campaign;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[3]//a[1]")
	WebElement aboutus;
	
	@FindBy(xpath = "//img[@alt='Profile']")
	WebElement ProfilePhoto;
	
	@FindBy(xpath = "//div[@class='menu-wrapper']//div[1]//div[2]//button[1]//span[1]//span[normalize-space()='BUZZUSER3']")
	WebElement Profilename;
	
	@FindBy(xpath = "//span[normalize-space()='buzzuser3@wecodee.com']")
	WebElement Profileemail;
	
	@FindBy(xpath = "//i[@class='material-symbols-outlined icon-filled']")
	WebElement ProfileEditicon;
	
	@FindBy(xpath = "//div[@class='menu-wrapper']//div[1]//div[2]//button[1]//*[name()='svg']//*[name()='path' and contains(@d,'M12.472 6.')]")
	WebElement Signouticon;
	
	@FindBy(xpath = "//div[@class='menu-wrapper']//div[1]//div[2]//button[1]//span[1]")
	WebElement Signout;
	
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
		wait.until(ExpectedConditions.urlContains("campaign-groups/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("campaign-groups/list"),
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
	
	public void VisibilityofProfilemenu()
	{
		wait.until(ExpectedConditions.visibilityOf(ProfilePhoto));
		Assert.assertTrue(ProfilePhoto.isDisplayed(),"Profile Photo is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profilename));
		Assert.assertTrue(Profilename.isDisplayed(),"Profile name is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profileemail));
		Assert.assertTrue(Profileemail.isDisplayed(),"Profile email is not displayed");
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
