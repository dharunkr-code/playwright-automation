package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntf_Notificationlogs   {
    WebDriver driver;
    WebDriverWait wait;

    public Ntf_Notificationlogs  (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement nlapproved;

    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement nlpending;


    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement nlsearch;

    @FindBy(xpath = "//span[normalize-space()='Loan Payment Notification']")
    WebElement nl1stelement;



}
