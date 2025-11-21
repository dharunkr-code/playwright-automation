package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_Customerprofile {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_Customerprofile(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    //Common Approve Records
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement Ntfapproved;

    //Select 1st item
    @FindBy(xpath = "//tbody/tr[2]/td[1]")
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

    //Cancel alert
    @FindBy(xpath = "//button[@class='secondary']")
    WebElement Ntfalertback;

    //Confirm alert
    @FindBy(xpath = "//button[@class='primary']")
    WebElement Ntfalertconfirm;

    //Search
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement Ntfsearch;

    //Common Pending records
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement Ntfpendingrecords;

    //Common Submit
    @FindBy(xpath = "//span[normalize-space()='Submit']")
    WebElement Ntfcustprofile1stmodifySubmit;

    //Common Cancel
    @FindBy(xpath = "//span[normalize-space()='Cancel']")
    WebElement Ntfcustprofile1stmodifycancel;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement Ntfcustomerprofile;


}
