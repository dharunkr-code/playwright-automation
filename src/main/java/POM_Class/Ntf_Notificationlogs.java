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
    //Approved
    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement nlapproved;
    //Pending
    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement nlpending;
    //Search Here
    @FindBy(xpath = "//input[@placeholder='Search Here...']")
    WebElement nlsearch;
    //To select 1st element
    @FindBy(xpath = "//tbody/tr[2]/td[1]/div[1]")
    WebElement nl1stelement;



}
