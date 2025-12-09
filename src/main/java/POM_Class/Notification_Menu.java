package POM_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Notification_Menu {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public Notification_Menu(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        js = (JavascriptExecutor) driver;
    }
//    
    //Dashboard
    
    @FindBy(xpath = "//div[@class='family ng-star-inserted']")
	List<WebElement> Menus;
    
    @FindBy(xpath = "//div[@class='menu-cont']")
	WebElement Menuscroll;
  

	@FindBy(xpath = "//span[text()='dashboard']")
	WebElement Dashboardicon;
	
	@FindBy(xpath = "//span[text()='Dashboard']")
	WebElement Dashboard;
	
	@FindBy(xpath = "//span[normalize-space()='switch_account']")
    WebElement Ntfcustomermanagementicon;

    @FindBy(xpath = "//span[normalize-space()='Customer Management']")
    WebElement Ntfcustomermanagement;
    
    @FindBy(xpath = "//span[@class='child-icon material-symbols-outlined icon-filled']")
    WebElement Ntfcustomerprofileicon;

    @FindBy(xpath = "//div[@class='child-name']")
    WebElement Ntfcustomerprofile;

    @FindBy(xpath = "//span[normalize-space()='record_voice_over']")
    WebElement Ntfcustomernotificationicon;
    
    @FindBy(xpath = "//div[normalize-space()='Customer Notifications']")
    WebElement Ntfcustomernotification;

    @FindBy(xpath = "//span[normalize-space()='notification_settings']")
    WebElement Ntfnotificationconfigurationicon;
    
    @FindBy(xpath = "//span[text()='Notification Configuration']")
    WebElement Ntfnotificationconfiguration;

    @FindBy(xpath = "//span[normalize-space()='mail_asterisk']")
    WebElement Ntfnotificationthemeicon;
    
    @FindBy(xpath = "//div[normalize-space()='Email Theme']")
    WebElement Ntfnotificationtheme;

    @FindBy(xpath = "//span[@class='child-icon material-symbols-outlined icon-filled'][normalize-space()='notification_settings']")
    WebElement NtfnotificationControlicon;
    
    @FindBy(xpath = "//div[normalize-space()='Notification Control']")
    WebElement NtfnotificationControl;

    @FindBy(xpath = "//span[normalize-space()='notification_add']")
    WebElement Ntfnotificationtemplateicon;
    
    @FindBy(xpath = "//div[normalize-space()='Notification Template']")
    WebElement Ntfnotificationtemplate;

    @FindBy(xpath = "//span[text()='celebration']")
    WebElement Ntfspecialdayicon;
    
    @FindBy(xpath = "//div[text()='Special Day']")
    WebElement Ntfspecialday;
    
    @FindBy(xpath = "//span[normalize-space()='emoji_people']")
    WebElement CustomerAcquisitionicon;
    
    @FindBy(xpath = "//span[normalize-space()='Customer Acquisition']")
    WebElement CustomerAcquisition;
    
    @FindBy(xpath = "//span[normalize-space()='upload']")
    WebElement Bulkuploadicon;
    
    @FindBy(xpath = "//div[normalize-space()='Bulk Upload']")
    WebElement Bulkupload;
    
    @FindBy(xpath = "//span[@class='child-icon material-symbols-outlined icon-filled'][normalize-space()='manage_accounts']")
    WebElement CustomerSourcingicon;
    
    @FindBy(xpath = "//div[normalize-space()='Customer Sourcing']")
    WebElement CustomerSourcing;
  
    @FindBy(xpath = "//span[normalize-space()='manage_accounts']")
    WebElement NtfCustomerjourneyicon;
    
    @FindBy(xpath = "//span[normalize-space()='Customer Journey']")
    WebElement NtfCustomerjourney;

    @FindBy(xpath = "//span[normalize-space()='description']")
    WebElement NtfReportsicon;
    
    @FindBy(xpath = "//span[normalize-space()='Report']")
    WebElement NtfReports;

    @FindBy(xpath = "//span[normalize-space()='list_alt']")
    WebElement Ntfuserauditicon;
    
    @FindBy(xpath = "//div[normalize-space()='UserAudit Log']")
    WebElement Ntfuseraudit;

    @FindBy(xpath = "//span[normalize-space()='patient_list']")
    WebElement Ntfnotificationlogicon;
    
    @FindBy(xpath = "//div[normalize-space()='Notification Log']")
    WebElement Ntfnotificationlog;

    @FindBy(xpath = "//span[text()='About Us']")
    WebElement Ntfaboutus;
    
    @FindBy(xpath = "//img[@alt='Profile']")
	WebElement ProfilePhoto;
	
	@FindBy(xpath = "//span[normalize-space()='BUZZUSER1']")
	WebElement Profilename1;
	
	@FindBy(xpath = "//span[normalize-space()='buzzuser1@wecodee.com']")
	WebElement Profileemail1;
	
	@FindBy(xpath = "//span[text()='BUZZUSER2']")
	WebElement Profilename2;
	
	@FindBy(xpath = "//span[normalize-space()='buzzuser2@wecodee.com']")
	WebElement Profileemail2;
	
	@FindBy(xpath = "//i[normalize-space()='mode_edit']")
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
		wait.until(ExpectedConditions.urlContains("/dashboard-notification"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard-notification"),
		        "User not navigated to Notification dashboard!");
	}
	
	public void Click_Notification_Management()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomermanagementicon));
		Assert.assertTrue(Ntfcustomermanagementicon.isDisplayed(),"Notification Management icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomermanagement));
		Ntfcustomermanagement.click();
	}
	
	public void Click_CustomerProfile()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomerprofileicon));
		Assert.assertTrue(Ntfcustomerprofileicon.isDisplayed(),"customerprofile icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomerprofile));
		Ntfcustomerprofile.click();
		wait.until(ExpectedConditions.urlContains("customer-profiles/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("customer-profiles/list"),
		        "User not navigated to Customer profile list!");
	}
	
	public void Click_CustomerNotifications()
	{
		//js.executeScript("arguments[0].scrollIntoView(true);", Ntfcustomernotificationicon);
		js.executeScript("window.scrollBy(0, 500);");
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomernotificationicon));
		Assert.assertTrue(Ntfcustomernotificationicon.isDisplayed(),"customer notification icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomernotification));
		Ntfcustomernotification.click();
		wait.until(ExpectedConditions.urlContains("customer-notifications/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("customer-notifications/list"),
		        "User not navigated to Customer Notification list!");
	}
	
	public void Click_NotificationConfiguration()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationconfigurationicon));
		Assert.assertTrue(Ntfnotificationconfigurationicon.isDisplayed(),"Notification configuration icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationconfiguration));
		Ntfnotificationconfiguration.click();
	}
	
	public void Click_EmailTheme()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationthemeicon));
		Assert.assertTrue(Ntfnotificationthemeicon.isDisplayed(),"Notification theme icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationtheme));
		Ntfnotificationtheme.click();
		wait.until(ExpectedConditions.urlContains("email-theme/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("email-theme/list"),
		        "User not navigated to Email Theme list!");
	}
	
	public void Click_NotificationControl()
	{
		wait.until(ExpectedConditions.visibilityOf(NtfnotificationControlicon));
		Assert.assertTrue(NtfnotificationControlicon.isDisplayed(),"NotificationControl icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NtfnotificationControl));
		NtfnotificationControl.click();
		wait.until(ExpectedConditions.urlContains("notification-control/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("notification-control/list"),
		        "User not navigated to Notification Control list!");
	}
	
	public void Click_NotificationTemplate()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationtemplateicon));
		Assert.assertTrue(Ntfnotificationtemplateicon.isDisplayed(),"Notificationtemplate icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationtemplate));
		Ntfnotificationtemplate.click();
		wait.until(ExpectedConditions.urlContains("/notification-template/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/notification-template/list"),
		        "User not navigated to Notification Template list!");
	}
	
	public void Click_SpecialDays()
	{
		//js.executeScript("arguments[0].scrollIntoView(true);", Ntfspecialdayicon);
		js.executeScript("window.scrollBy(0, 500);");
		wait.until(ExpectedConditions.visibilityOf(Ntfspecialdayicon));
		Assert.assertTrue(Ntfspecialdayicon.isDisplayed(),"Specialday icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfspecialday));
		Ntfspecialday.click();
		wait.until(ExpectedConditions.urlContains("/special-day"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/special-day"),
		        "User not navigated to special-day list!");
	}
	
	public void Click_CustomerAcquisition()
	{
		wait.until(ExpectedConditions.visibilityOf(CustomerAcquisitionicon));
		Assert.assertTrue(CustomerAcquisitionicon.isDisplayed(),"Customer Acquisition icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CustomerAcquisition));
		CustomerAcquisition.click();
	}
	
	public void Click_Bulkupload()
	{
		wait.until(ExpectedConditions.visibilityOf(CustomerAcquisitionicon));
		Assert.assertTrue(CustomerAcquisitionicon.isDisplayed(),"Customer Acquisition icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CustomerAcquisition));
		CustomerAcquisition.click();
		wait.until(ExpectedConditions.urlContains("/bulk-upload/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/bulk-upload/list"),
		        "User not navigated to bulk-upload list!");
	}
	
	public void Click_CustomerSourcing()
	{
		wait.until(ExpectedConditions.visibilityOf(CustomerSourcingicon));
		Assert.assertTrue(CustomerSourcingicon.isDisplayed(),"Customer Sourcing icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CustomerSourcing));
		CustomerSourcing.click();
		wait.until(ExpectedConditions.urlContains("/customer-sourcing/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/customer-sourcing/list"),
		        "User not navigated to customer-sourcing list!");
	}
	
	public void Click_CustomerJourney()
	{
		wait.until(ExpectedConditions.visibilityOf(NtfCustomerjourneyicon));
		Assert.assertTrue(NtfCustomerjourneyicon.isDisplayed(),"Customerjourney icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NtfCustomerjourney));
		NtfCustomerjourney.click();
		wait.until(ExpectedConditions.urlContains("/customer-journey/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/customer-journey/list"),
		        "User not navigated to customer-journey list!");
	}
	
	public void Click_Reports()
	{
		wait.until(ExpectedConditions.visibilityOf(NtfReportsicon));
		Assert.assertTrue(NtfReportsicon.isDisplayed(),"Reports icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NtfReports));
		NtfReports.click();
	}
	
	public void Click_UserAudit()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfuserauditicon));
		Assert.assertTrue(Ntfuserauditicon.isDisplayed(),"Useraudit icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfuseraudit));
		Ntfuseraudit.click();
		wait.until(ExpectedConditions.urlContains("/user-logs/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/user-logs/list"),
		        "User not navigated to user-logs list!");
	}
	
	public void Click_NotificationLog()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationlogicon));
		Assert.assertTrue(Ntfnotificationlogicon.isDisplayed(),"Notification log icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationlog));
		Ntfnotificationlog.click();
		wait.until(ExpectedConditions.urlContains("/notification-logs/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/notification-logs/list"),
		        "User not navigated to notification-logs list!");
	}
	
	public void Click_aboutus()
	{
		js.executeScript("window.scrollBy(0, 500);");
		wait.until(ExpectedConditions.visibilityOf(Ntfaboutus));
		Ntfaboutus.click();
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
