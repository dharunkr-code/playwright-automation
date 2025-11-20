package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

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
    //Search
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Ntfsearch;

    //Common Approve Records
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement Ntfapproved;

    //Common Pending records
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement Ntfpendingrecords;

    //Common Submit
    @FindBy(xpath = "//span[normalize-space()='Submit']")
    WebElement Ntfcustprofile1stmodifySubmit;

    //Common Cancel
    @FindBy(xpath = "//span[normalize-space()='Cancel']")
    WebElement Ntfcustprofile1stmodifycancel;

    //Dashboard
    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//a[@class='menuNav flex items-center w-full rounded-md transition hover:bg-gray-100 ng-star-inserted custom-design-menu active bg-[#E3F2FF]']")
    WebElement NtfDashboard;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//button[@class='menuNav flex items-center justify-between w-full rounded-md transition hover:bg-gray-100 ng-star-inserted custom-design-menu active bg-[#E3F2FF]']")
    WebElement Ntfcustomermanagement;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='custom-design-menu menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition sub-active font-semibold text-blue-600']")
    WebElement Ntfcustomerprofile;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement Ntfcustomernotification;

    //New Customer Notification
    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement Ntfnewcustomernotification;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-customer-notifications[@class='ng-star-inserted']/div[@id='list-cust-noti']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]/div[1]")
    WebElement Ntf;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//button[@class='menuNav flex items-center justify-between w-full rounded-md transition hover:bg-gray-100 ng-star-inserted custom-design-menu active bg-[#E3F2FF]']//span[@class='flex items-center']")
    WebElement Ntfnotificationconfiguration;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='custom-design-menu menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition sub-active font-semibold text-blue-600']")
    WebElement Ntfnotificationtheme;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement NtfnotificationControl;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement Ntfnotificationtemplate;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement Ntfspecialday;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//a[@class='menuNav flex items-center w-full rounded-md transition hover:bg-gray-100 ng-star-inserted custom-design-menu active bg-[#E3F2FF]']")
    WebElement NtfCustomerjourney;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//button[@class='menuNav flex items-center justify-between w-full rounded-md transition hover:bg-gray-100 ng-star-inserted custom-design-menu active bg-[#E3F2FF]']")
    WebElement NtfReports;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='custom-design-menu menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition sub-active font-semibold text-blue-600']")
    WebElement Ntfuseraudit;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement Ntfnotificationlog;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//li[@class='ng-star-inserted']//a[@class='menuNav flex items-center w-full rounded-md transition hover:bg-gray-100 ng-star-inserted custom-design-menu active bg-[#E3F2FF]']")
    WebElement Ntfaboutus;

}
