package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_Specialday {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_Specialday(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement spcapproved;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-controls[@class='ng-star-inserted']/div[@id='list-noti-ctrl']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement spc1stelement;

    //Expand profile
    @FindBy(xpath = "//i[@class='material-symbols-outlined']")
    WebElement spccustprofileexpand;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement spccustprofile1stmodify;

    @FindBy(xpath = "//span[normalize-space()='Submit']")
    WebElement spcSubmit;

    @FindBy(xpath = "//button[normalize-space()='No, Go Back']")
    WebElement spcalertclose;

    @FindBy(xpath = "//button[normalize-space()='Yes, Confirm']")
    WebElement spcalertconfirm;

    @FindBy(xpath = "//span[normalize-space()='Cancel']")
    WebElement spccancel;

    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement spcpendingrecords;

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement spcnewcontrol;

    @FindBy(xpath = "//body/app-root/we-container[@class='ng-star-inserted']/div[@class='main-wrapper']/div[@class='content-wrapper']/div[@class='content']/div[@class='content-main']/app-list-notification-controls[@class='ng-star-inserted']/div[@id='list-noti-ctrl']/div[@id='rcrds-content']/we-section/div[@id='we-section']/div[@class='section-cont']/div[1]/div[1]")
    WebElement spcpending1st;

}
