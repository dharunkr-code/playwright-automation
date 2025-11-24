package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Notification_Menu {
    WebDriver driver;
    WebDriverWait wait;

    public Notification_Menu(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }
//    //Search
//    @FindBy(xpath = "//input[@placeholder='Search Here...']")
//    WebElement Ntfsearch;
//
//    //Common Approve Records
//    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
//    WebElement Ntfapproved;
//
//    //Common Pending records
//    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
//    WebElement Ntfpendingrecords;
//
//    //Common Submit
//    @FindBy(xpath = "//span[normalize-space()='Submit']")
//    WebElement Ntfcustprofile1stmodifySubmit;
//
//    //Common Cancel
//    @FindBy(xpath = "//span[normalize-space()='Cancel']")
//    WebElement Ntfcustprofile1stmodifycancel;

    //Dashboard
    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='menu-wrapper']/we-menu/div[@class='flex flex-col h-full justify-between']/div[@class='menuCard mt-2 space-y-2']/aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']/nav/ul[@class='space-y-2']/li[1]/a[1]")
    WebElement NtfDashboard;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='menu-wrapper']/we-menu/div[@class='flex flex-col h-full justify-between']/div[@class='menuCard mt-2 space-y-2']/aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']/nav/ul[@class='space-y-2']/li[2]/button[1]/span[1]")
    WebElement Ntfcustomermanagement;

    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[1]/we-menu[1]/div[1]/div[1]/aside[1]/nav[1]/ul[1]/li[2]/ul[1]/li[1]/a[1]")
    WebElement Ntfcustomerprofile;

    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[1]/we-menu[1]/div[1]/div[1]/aside[1]/nav[1]/ul[1]/li[2]/ul[1]/li[2]/a[1]")
    WebElement Ntfcustomernotification;

    //New Customer Notification
//    @FindBy(xpath = "//span[@class='btn-text']")
//    WebElement Ntfnewcustomernotification;
//
//    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-customer-notifications[@class='ng-star-inserted']/div[@id='list-cust-noti']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]/div[1]")
//    WebElement Ntf;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='menu-wrapper']/we-menu/div[@class='flex flex-col h-full justify-between']/div[@class='menuCard mt-2 space-y-2']/aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']/nav/ul[@class='space-y-2']/li[3]/button[1]/span[1]")
    WebElement Ntfnotificationconfiguration;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//li[1]//a[1]")
    WebElement Ntfnotificationtheme;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[2]//a[1]")
    WebElement NtfnotificationControl;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//li[3]//a[1]")
    WebElement Ntfnotificationtemplate;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//li[4]//a[1]")
    WebElement Ntfspecialday;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='menu-wrapper']/we-menu/div[@class='flex flex-col h-full justify-between']/div[@class='menuCard mt-2 space-y-2']/aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']/nav/ul[@class='space-y-2']/li[4]/a[1]")
    WebElement NtfCustomerjourney;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='menu-wrapper']/we-menu/div[@class='flex flex-col h-full justify-between']/div[@class='menuCard mt-2 space-y-2']/aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']/nav/ul[@class='space-y-2']/li[5]/button[1]/span[1]")
    WebElement NtfReports;

    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[1]/we-menu[1]/div[1]/div[1]/aside[1]/nav[1]/ul[1]/li[5]/ul[1]/li[1]/a[1]")
    WebElement Ntfuseraudit;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition']")
    WebElement Ntfnotificationlog;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[6]//a[1]")
    WebElement Ntfaboutus;
    
    @FindBy(xpath = "//img[@alt='Profile']")
	WebElement ProfilePhoto;
	
	@FindBy(xpath = "//div[@class='menu-wrapper']//div[1]//div[2]//button[1]//span[1]//span[normalize-space()='BUZZUSER1']")
	WebElement Profilename;
	
	@FindBy(xpath = "//span[normalize-space()='buzzuser1@wecodee.com']")
	WebElement Profileemail;
	
	@FindBy(xpath = "//i[@class='material-symbols-outlined icon-filled']")
	WebElement ProfileEditicon;
	
	@FindBy(xpath = "//div[@class='menu-wrapper']//div[1]//div[2]//button[1]//*[name()='svg']//*[name()='path' and contains(@d,'M12.472 6.')]")
	WebElement Signouticon;
	
	@FindBy(xpath = "//div[@class='menu-wrapper']//div[1]//div[2]//button[1]//span[1]")
	WebElement Signout;
	
	
	public void Click_Dashboard()
	{
//		wait.until(ExpectedConditions.visibilityOf(NtfDashboard));
//		Assert.assertTrue(NtfDashboard.isDisplayed(),"Dashboard icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NtfDashboard));
		Assert.assertTrue(NtfDashboard.isDisplayed(),"Dashboard text is not displayed");
		NtfDashboard.click();
		wait.until(ExpectedConditions.urlContains("/dashboard-notification"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard-notification"),
		        "User not navigated to Notification dashboard!");
	}
	
	public void Click_Notification_Management()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaign_Managementicon));
//		Assert.assertTrue(Campaign_Managementicon.isDisplayed(),"Campaign Management icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomermanagement));
		Ntfcustomermanagement.click();
	}
	
	public void Click_CustomerProfile()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaign_groupicon));
//		Assert.assertTrue(Campaign_groupicon.isDisplayed(),"Campaign group icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomerprofile));
		Ntfcustomerprofile.click();
		wait.until(ExpectedConditions.urlContains("customer-profiles/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("customer-profiles/list"),
		        "User not navigated to Campaign profile list!");
	}
	
	public void Click_CustomerNotifications()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfcustomernotification));
		Ntfcustomernotification.click();
		wait.until(ExpectedConditions.urlContains("customer-notifications/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("customer-notifications/list"),
		        "User not navigated to Customer Notification list!");
	}
	
	public void Click_NotificationConfiguration()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationconfiguration));
		Ntfnotificationconfiguration.click();
	}
	
	public void Click_EmailTheme()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationtheme));
		Ntfnotificationtheme.click();
		wait.until(ExpectedConditions.urlContains("email-theme/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("email-theme/list"),
		        "User not navigated to Email Theme list!");
	}
	
	public void Click_NotificationControl()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NtfnotificationControl));
		NtfnotificationControl.click();
		wait.until(ExpectedConditions.urlContains("notification-control/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("notification-control/list"),
		        "User not navigated to Notification Control list!");
	}
	
	public void Click_NotificationTemplate()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationtemplate));
		Ntfnotificationtemplate.click();
		wait.until(ExpectedConditions.urlContains("/notification-template/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/notification-template/list"),
		        "User not navigated to Notification Template list!");
	}
	
	public void Click_SpecialDays()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfspecialday));
		Ntfspecialday.click();
		wait.until(ExpectedConditions.urlContains("/special-day"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/special-day"),
		        "User not navigated to special-day list!");
	}
	
	public void Click_CustomerJourney()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NtfCustomerjourney));
		NtfCustomerjourney.click();
		wait.until(ExpectedConditions.urlContains("/customer-journey/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/customer-journey/list"),
		        "User not navigated to customer-journey list!");
	}
	
	public void Click_Reports()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NtfReports));
		NtfReports.click();
	}
	
	public void Click_UserAudit()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfuseraudit));
		Ntfuseraudit.click();
		wait.until(ExpectedConditions.urlContains("/user-logs/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/user-logs/list"),
		        "User not navigated to user-logs list!");
	}
	
	public void Click_NotificationLog()
	{
//		wait.until(ExpectedConditions.visibilityOf(Campaignicon));
//		Assert.assertTrue(Campaignicon.isDisplayed(),"Campaign icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Ntfnotificationlog));
		Ntfnotificationlog.click();
		wait.until(ExpectedConditions.urlContains("/notification-logs/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/notification-logs/list"),
		        "User not navigated to notification-logs list!");
	}
	
	public void Click_aboutus()
	{
		wait.until(ExpectedConditions.visibilityOf(Ntfaboutus));
		Ntfaboutus.click();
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
