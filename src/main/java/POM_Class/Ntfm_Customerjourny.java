package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_Customerjourny  {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_Customerjourny (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//tbody/tr[2]/td[1]")
    WebElement cj1strecord;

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

    @FindBy(xpath = "//span[@class='btn-text']")
    WebElement Newjourny;

}
