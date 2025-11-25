package POM_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoginScreen {

    WebDriver driver;
    WebDriverWait wait;

    public LoginScreen(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }

    // Locators
    @FindBy(xpath = "")
    WebElement logo;
    
    @FindBy(xpath = "//button[@aria-label='1']")
    WebElement Campaign;
    
    @FindBy(xpath = "//button[@aria-label='2']")
    WebElement Customers;
    
    @FindBy(xpath = "//button[@aria-label='3']")
    WebElement Analysis;

    @FindBy(xpath = "//input[@placeholder='Username']")
    WebElement usernameField;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginButton;
    
    //Signout Toast
    
    @FindBy(xpath = "//div[text()=' Log Out ']")
    WebElement LogOut_toasttext;
    
    @FindBy(xpath = "//div[text()='Log Out Successfully']")
    WebElement LogOutSuccessfully_toastmsg;
  
    @FindBy(xpath="//html[1]/body[1]/app-root[1]/p-toast[1]/div[1]/p-toastitem[1]/div[1]/div[1]/div[2]/button[1]/timesicon[1]/*[name()='svg'][1]/*[name()='path'][1]")
  //html[1]/body[1]/app-root[1]/p-toast[1]/div[1]/p-toastitem[1]/div[1]/div[1]/div[2]/button[1]/timesicon[1]/*[name()='svg'][1]/*[name()='path'][1]
  //timesicon[contains(@class,'p-toast-close-icon')]//*[name()='svg']
	WebElement  CancelLogoutToast;
    
    //Error toast
    @FindBy(xpath="//div[text()=' Error ']")
    WebElement Error;
    
    @FindBy(xpath="//div[text()='You have entered an invalid username or password']")
    WebElement Invalidmsg;

    @FindBy(xpath="//timesicon[contains(@class,'p-toast-close-icon')]//*[name()='svg']")
	WebElement  CancelErrorToast;

    // Actions
    public void enterUsername(String username) {
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        loginButton.click();
    }
    
 // Combine Login Steps
    
    public void ClickCarisail()
    {
    	wait.until(ExpectedConditions.visibilityOf(Campaign));
		Assert.assertTrue(Campaign.isDisplayed(),"Campaign Carisail is not displayed");
		Campaign.click();
		wait.until(ExpectedConditions.visibilityOf(Customers));
		Assert.assertTrue(Customers.isDisplayed(),"Customers Carisail is not displayed");
		Customers.click();
		wait.until(ExpectedConditions.visibilityOf(Analysis));
		Assert.assertTrue(Analysis.isDisplayed(),"Analysis Carisail is not displayed");
		Analysis.click();
    }
    
    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }
    
    public void invalid_Toast()
    {
    	wait.until(ExpectedConditions.visibilityOf(Error));
    	Assert.assertTrue(Error.isDisplayed(), "Error toast is not displayed");
    	Assert.assertTrue(Invalidmsg.isDisplayed(), "Invalid msg toast is not displayed");
    	CancelErrorToast.click();
    }
    
    public void LogOut_Toast()
    {
    	wait.until(ExpectedConditions.visibilityOf(LogOut_toasttext));
    	Assert.assertTrue(LogOut_toasttext.isDisplayed(), "Logout toast is not displayed");
    	Assert.assertTrue(LogOutSuccessfully_toastmsg.isDisplayed(), "LogOut Successfully toast msg toast is not displayed");
    	CancelLogoutToast.click();
    }

}
