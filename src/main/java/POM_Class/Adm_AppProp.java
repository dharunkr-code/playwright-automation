package POM_Class;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.apache.poi.xddf.usermodel.text.XDDFBodyProperties;
import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Adm_AppProp {

    WebDriver driver;
    WebDriverWait wait;

    public Adm_AppProp(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath="//span[@class='btn-text']")
    WebElement  Addadmin;

    @FindBy(xpath="//input[@placeholder='Search Here...']")
    WebElement Search;

    @FindBy(xpath = "//span[normalize-space()='Approved Records :']")
    WebElement Approved;

    @FindBy(xpath = "//span[normalize-space()='Pending Records :']")
    WebElement Pending;

    @FindBy(xpath = "/html[1]/body[1]/app-root[1]/we-container[1]/div[1]/div[1]/div[2]/div[1]/app-list-app-properties[1]/div[1]/div[3]/we-section[1]/div[1]/div[1]/div[1]/div[1]/div[1]")
    WebElement Fstelementmt;

    //Expand profile
    @FindBy(xpath="//i[text()='keyboard_arrow_right']")
    WebElement  Statusarrowright;

    @FindBy(xpath="//i[text()='keyboard_arrow_down']")
    WebElement  Statusarrowdown;

    //Click modify
    @FindBy(xpath = "//span[normalize-space()='Modify']")
    WebElement ntpcustprofile1stmodify;

    @FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
    WebElement  CustomerProfileBreadgrums;

    @FindBy(xpath="//button[contains(@class,'next-btn')]")
    WebElement  Paginationgreaterthanarrow;

    @FindBy(xpath="//select[@id='items-per-page']")
    WebElement  Itemperpage;

}
