package POM_Class;

import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_emailtheme {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_emailtheme(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement etapproved;

    //Select 1st item
    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-email-theme[@class='ng-star-inserted']/div[@id='email-theme-list-cont']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement etcustprofile1st;

    //Expand profile
    @FindBy(xpath = "//i[@class='material-symbols-outlined']")
    WebElement etcustprofileexpand;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement etcustprofile1stmodify;

    @FindBy(xpath = "//span[normalize-space()='Submit']")
    WebElement etSubmit;

    @FindBy(xpath = "//span[normalize-space()='Cancel']")
    WebElement etcancel;

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement etnewtheme;

    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement etsearch;

    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement etpendingrecords;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//a[@class='menuNav relative flex items-center px-2 py-1 rounded-md hover:bg-gray-100 transition custom-design-menu sub-active font-semibold text-blue-600']")
    WebElement etcustomernotification;

    @FindBy(xpath = "//button[normalize-space()='No, Go Back']")
    WebElement etalertclose;

    @FindBy(xpath = "//button[normalize-space()='Yes, Confirm']")
    WebElement etalertconfirm;

    @FindBy(xpath = "//i[normalize-space()='download_2']")
    WebElement etdownloadtheme;


}
