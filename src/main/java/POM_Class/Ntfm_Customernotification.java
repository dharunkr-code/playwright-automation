package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_Customernotification {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_Customernotification(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    //Common Approve Records
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement Ntfapproved;

    //Select 1st item
    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-customer-notifications[@class='ng-star-inserted']/div[@id='list-cust-noti']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]/div[1]")
    WebElement Ntfcustprofile1st;

    //Expand profile
    @FindBy(xpath = "//i[@class='material-symbols-outlined']")
    WebElement Ntfcustprofileexpand;

    //Click modify
    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement Ntfcustprofile1stmodify;

    @FindBy(xpath = "//span[normalize-space()='Submit']")
    WebElement NtfSubmit;

    @FindBy(xpath = "//span[normalize-space()='Cancel']")
    WebElement Ntfcancel;

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement Ntfnewcustomernotification;

    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Ntfsearch;

    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement Ntfpendingrecords;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement Ntfcustomernotification;

}
