package POM_Class;

import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_NotificationControl {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_NotificationControl(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement ncapproved;
    //Select 1st element
    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-controls[@class='ng-star-inserted']/div[@id='list-noti-ctrl']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement nc1stelement;

    //Expand profile
    @FindBy(xpath = "//i[@class='material-symbols-outlined']")
    WebElement nccustprofileexpand;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement nccustprofile1stmodify;

    @FindBy(xpath = "//span[normalize-space()='Submit']")
    WebElement ncSubmit;

    @FindBy(xpath = "//button[normalize-space()='No, Go Back']")
    WebElement ncalertclose;

    @FindBy(xpath = "//button[normalize-space()='Yes, Confirm']")
    WebElement ncalertconfirm;

    @FindBy(xpath = "//span[normalize-space()='Cancel']")
    WebElement nccancel;


    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement ncpendingrecords;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-controls[@class='ng-star-inserted']/div[@id='list-noti-ctrl']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement ncpending1st;

    @FindBy(xpath = "//i[normalize-space()='download_2']")
    WebElement etdownloadtheme;

}