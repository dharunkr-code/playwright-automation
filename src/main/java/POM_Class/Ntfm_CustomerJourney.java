package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_CustomerJourney  {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_CustomerJourney (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement spcapproved;

}
