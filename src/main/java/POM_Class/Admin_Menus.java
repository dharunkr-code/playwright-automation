package POM_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Admin_Menus {
	WebDriver driver;
	WebDriverWait wait;
	
	public Admin_Menus(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
}
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='dashboard']")
	WebElement Dashboardicon;
	
	@FindBy(xpath = "(//a[text()=' Dashboard '])[1]")
	WebElement Dashboard;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='switch_account']")
	WebElement User_Managementicon;
	
	@FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='menu-wrapper']/we-menu/div[@class='flex flex-col h-full justify-between']/div[@class='menuCard mt-2 space-y-2']/aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']/nav/ul[@class='space-y-2']/li[2]/button[1]/span[1]")
	WebElement User_Management;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='account_circle']")
	WebElement User_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition']")
	WebElement User;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='user_attributes']")
	WebElement Role_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition']")
	WebElement Role;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='notification_settings']")
	WebElement AppConfiguration_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//button[@class='menuNav flex items-center justify-between w-full rounded-md transition hover:bg-gray-100 ng-star-inserted']//span[@class='flex items-center']")
	WebElement AppConfiguration;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='group']")
	WebElement AppProperties_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//li[1]//a[1]")
	WebElement AppProperties;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='stacked_email']")
	WebElement EmailConfiguration_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[2]//a[1]")
	WebElement EmailConfiguration;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='chat']")
	WebElement SMSConfiguration_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//li[3]//a[1]")
	WebElement SMSConfiguration;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='security']")
	WebElement SecurityParameter_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//li[4]//a[1]")
	WebElement SecurityParameter;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='assignment_ind']")
	WebElement JobControl_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[5]//a[1]")
	WebElement JobControl;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='info']")
	WebElement aboutus_Icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[3]//a[1]")
	WebElement aboutus;
	
	@FindBy(xpath = "//img[@alt='Profile']")
	WebElement ProfilePhoto;
	
	@FindBy(xpath = "//div[@class='menu-wrapper']//div[1]//div[2]//button[1]//span[1]//span[normalize-space()='ADMIN1']")
	WebElement Profilename;
	
	@FindBy(xpath = "//span[normalize-space()='admin1@wecodee.com']")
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
	
	public void Click_User_Management()
	{
		wait.until(ExpectedConditions.visibilityOf(User_Managementicon));
		Assert.assertTrue(User_Managementicon.isDisplayed(),"User Management icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(User_Management));
		User_Management.click();
	}
	
	public void Click_User()
	{
		wait.until(ExpectedConditions.visibilityOf(User_icon));
		Assert.assertTrue(User_icon.isDisplayed(),"User icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(User));
		User.click();
		wait.until(ExpectedConditions.urlContains("/user-management/user/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/user-management/user/list"),
		        "User not navigated to User's list!");
	}
	
	public void Click_Role()
	{
		wait.until(ExpectedConditions.visibilityOf(Role_icon));
		Assert.assertTrue(Role_icon.isDisplayed(),"Role icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Role));
		Role.click();
		wait.until(ExpectedConditions.urlContains("/user-management/role/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/user-management/role/list"),
		        "User not navigated to Role's list!");
	}
	
	
	
	public void Click_AppConfiguration()
	{
		wait.until(ExpectedConditions.visibilityOf(AppConfiguration_icon));
		Assert.assertTrue(AppConfiguration_icon.isDisplayed(),"AppConfiguration icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(AppConfiguration));
		AppConfiguration.click();
	}
	
	public void Click_AppProperties()
	{
		wait.until(ExpectedConditions.visibilityOf(AppProperties_icon));
		Assert.assertTrue(AppProperties_icon.isDisplayed(),"App Properties icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(AppProperties));
		AppProperties.click();
		wait.until(ExpectedConditions.urlContains("/app-configuration/app-properties/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/app-properties/list"),
		        "User not navigated to AppProperties's list!");
	}
	
	public void Click_EmailConfiguration()
	{
		wait.until(ExpectedConditions.visibilityOf(EmailConfiguration_icon));
		Assert.assertTrue(EmailConfiguration.isDisplayed(),"EmailConfiguration icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(EmailConfiguration));
		EmailConfiguration.click();
		wait.until(ExpectedConditions.urlContains("/app-configuration/email-configuration/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/email-configuration/list"),
		        "User not navigated to EmailConfiguration's list!");
	}
	
	public void Click_SMSConfiguration()
	{
		wait.until(ExpectedConditions.visibilityOf(SMSConfiguration_icon));
		Assert.assertTrue(SMSConfiguration_icon.isDisplayed(),"SMSConfiguration icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(SMSConfiguration));
		SMSConfiguration.click();
		wait.until(ExpectedConditions.urlContains("/app-configuration/sms-configuration/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/sms-configuration/list"),
		        "User not navigated to sms-configuration's list!");
	}
	
	public void Click_SecurityParameter()
	{
		wait.until(ExpectedConditions.visibilityOf(SecurityParameter_icon));
		Assert.assertTrue(SecurityParameter_icon.isDisplayed(),"SecurityParameter icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(SecurityParameter));
		SecurityParameter.click();
		wait.until(ExpectedConditions.urlContains("/app-configuration/security-parameter/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/security-parameter/list"),
		        "User not navigated to security-parameter's list!");
	}
	
	public void Click_JobControl()
	{
		wait.until(ExpectedConditions.visibilityOf(JobControl_icon));
		Assert.assertTrue(JobControl_icon.isDisplayed(),"JobControl icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(JobControl));
		JobControl.click();
		wait.until(ExpectedConditions.urlContains("/app-configuration/job-control/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/job-control/list"),
		        "User not navigated to job-control's list!");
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
