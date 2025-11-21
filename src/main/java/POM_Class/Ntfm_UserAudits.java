package POM_Class;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ntfm_UserAudits   {
    WebDriver driver;
    WebDriverWait wait;

    public Ntfm_UserAudits  (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    @FindBy(xpath = "//i[@class='material-symbols-outlined icon-styles icon-filled']")
    WebElement uaadvsearch;

    @FindBy(xpath = "//button[@class='secondary download-btn']")
    WebElement uadownload;

    @FindBy(xpath = "//aside[@class='menu-cont flex flex-row justify-center scroll-align scrollbar-thin scrollbar-thumb-gray-300']//button[@class='menuNav flex items-center justify-between w-full rounded-md transition hover:bg-gray-100 custom-design-menu active bg-[#E3F2FF] ng-star-inserted']")
    WebElement uaReports;

}
