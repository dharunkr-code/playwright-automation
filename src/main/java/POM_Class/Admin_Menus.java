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

public class Admin_Menus {
	WebDriver driver;
	WebDriverWait wait;
	
	public Admin_Menus(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
}
	
	 @FindBy(xpath = "//div[@class='family ng-star-inserted']")
	List<WebElement> Menus;
	
	@FindBy(xpath = "//span[normalize-space()='dashboard']")
	WebElement Dashboardicon;
	
	@FindBy(xpath = "//span[normalize-space()='Dashboard']")
	WebElement Dashboard;
	
	@FindBy(xpath = "//span[normalize-space()='switch_account']")
	WebElement User_Managementicon;
	
	@FindBy(xpath = "//span[normalize-space()='User Management']")
	WebElement User_Management;
	
	@FindBy(xpath = "//span[normalize-space()='account_circle']")
	WebElement User_icon;
	
	@FindBy(xpath = "//div[normalize-space()='Users']")
	WebElement User;
	
	@FindBy(xpath = "//span[normalize-space()='user_attributes']")
	WebElement Role_icon;
	
	@FindBy(xpath = "//div[normalize-space()='Roles']")
	WebElement Role;
	
	@FindBy(xpath = "//span[normalize-space()='notification_settings']")
	WebElement AppConfiguration_icon;
	
	@FindBy(xpath = "//span[normalize-space()='App Configuration']")
	WebElement AppConfiguration;
	
	@FindBy(xpath = "//span[normalize-space()='group']")
	WebElement AppProperties_icon;
	
	@FindBy(xpath = "//div[normalize-space()='App Properties']")
	WebElement AppProperties;
	
	@FindBy(xpath = "//span[normalize-space()='stacked_email']")
	WebElement EmailConfiguration_icon;
	
	@FindBy(xpath = "//div[normalize-space()='Email Configuration']")
	WebElement EmailConfiguration;
	
	@FindBy(xpath = "//div[@class='family ng-star-inserted']//div[3]//span[1]")
	WebElement SMSConfiguration_icon;
	
	@FindBy(xpath = "//div[normalize-space()='Sms Configuration']")
	WebElement SMSConfiguration;
	
	@FindBy(xpath = "//div[@class='child ng-star-inserted']//span[@class='child-icon material-symbols-outlined icon-filled'][normalize-space()='chat']")
	WebElement WhatsappConfiguration_icon;
	
	@FindBy(xpath = "//div[normalize-space()='WhatsApp Configuration']")
	WebElement WhatsappConfiguration;
	
	@FindBy(xpath = "//span[normalize-space()='security']")
	WebElement SecurityParameter_icon;
	
	@FindBy(xpath = "//div[normalize-space()='Security Parameter']")
	WebElement SecurityParameter;
	
	@FindBy(xpath = "//span[@class='material-symbols-outlined mr-2 menu-icon icon-filled'][normalize-space()='assignment_ind']")
	WebElement JobControl_icon;
	
	@FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[5]//a[1]")
	WebElement JobControl;
	
	@FindBy(xpath = "//span[normalize-space()='info']")
	WebElement aboutus_Icon;
	
	@FindBy(xpath = "//span[normalize-space()='About Us']")
	WebElement aboutus;
	
	@FindBy(xpath = "//img[@alt='Profile']")
	WebElement ProfilePhoto;
	
	@FindBy(xpath = "//span[normalize-space()='ADMIN1']")
	WebElement Profilename1;
	
	@FindBy(xpath = "//span[normalize-space()='admin1@wecodee.com']")
	WebElement Profileemail1;
	
	@FindBy(xpath = "//span[normalize-space()='ADMIN2']")
	WebElement Profilename2;
	
	@FindBy(xpath = "//span[normalize-space()='admin2@wecodee.com']")
	WebElement Profileemail2;
	
	@FindBy(xpath = "//i[@class='material-symbols-outlined'][normalize-space()='mode_edit']")
	WebElement ProfileEditicon;
	
	@FindBy(xpath = "//i[normalize-space()='logout']")
	WebElement Signouticon;
	
	@FindBy(xpath = "//span[normalize-space()='Sign Out']")
	WebElement Signout;
	
	public void MenuCount(int num)
	{
		wait.until(ExpectedConditions.visibilityOfAllElements(Menus));
		int count = Menus.size();
		Assert.assertEquals(count, num, "The Notification menu counts are not matched");
	}
	
	public void Click_Dashboard()
	{
		wait.until(ExpectedConditions.visibilityOf(Dashboardicon));
		Assert.assertTrue(Dashboardicon.isDisplayed(),"Dashboard icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Dashboard));
		Assert.assertTrue(Dashboard.isDisplayed(),"Dashboard text is not displayed");
		Dashboard.click();
		wait.until(ExpectedConditions.urlContains("/dashboard/admin-dashboard"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard/admin-dashboard"),
		        "User not navigated to dashboard!");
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
	
	public void Click_WhatsappConfiguration()
	{
		wait.until(ExpectedConditions.visibilityOf(WhatsappConfiguration_icon));
		Assert.assertTrue(WhatsappConfiguration_icon.isDisplayed(),"WhatsappConfiguration icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(WhatsappConfiguration));
		WhatsappConfiguration.click();
		wait.until(ExpectedConditions.urlContains("/whatsapp-configuration/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/whatsapp-configuration/list"),
		        "User not navigated to WhatsappConfiguration's list!");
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
	
	public void VisibilityofProfilemenu1()
	{
		wait.until(ExpectedConditions.visibilityOf(ProfilePhoto));
		Assert.assertTrue(ProfilePhoto.isDisplayed(),"Profile Photo is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profilename1));
		Assert.assertTrue(Profilename1.isDisplayed(),"Profile name is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profileemail1));
		Assert.assertTrue(Profileemail1.isDisplayed(),"Profile email is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ProfileEditicon));
		Assert.assertTrue(ProfileEditicon.isDisplayed(),"Profile Edit icon is not displayed");
	}
	
	public void VisibilityofProfilemenu2()
	{
		wait.until(ExpectedConditions.visibilityOf(ProfilePhoto));
		Assert.assertTrue(ProfilePhoto.isDisplayed(),"Profile Photo is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profilename2));
		Assert.assertTrue(Profilename2.isDisplayed(),"Profile name is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Profileemail2));
		Assert.assertTrue(Profileemail2.isDisplayed(),"Profile email is not displayed");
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
