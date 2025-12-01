package POM_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Campaign1_Dashboard {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public Campaign1_Dashboard(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}
	
	@FindBy(xpath="//div[text()=' Login ']")
	WebElement  LoginToastText;
	
	@FindBy(xpath="//div[text()='Login Successfully']")
	WebElement  LoginSuccessfullymsg;
	
	@FindBy(xpath="//timesicon[contains(@class,'p-toast-close-icon')]//*[name()='svg']")
	WebElement  CancelLoginToast;
	
	//New role dropdown
	
	@FindBy(xpath="//div[@class='role-dropdown-cont']")
	WebElement  RolesDropdown;
	
	@FindBy(xpath="//div[@class='each-opt ng-star-inserted']")
	List<WebElement>  DropdownoptionList;
	
	
	//Customer Engagement
	
	@FindBy(xpath = "//div[@class='header']//div//span[contains(text(),'Email')]")
	WebElement EmailTab;
	
	@FindBy(xpath = "//div[@class='header']//div//span[contains(text(),'SMS')]")
	WebElement SMSTab;
	
	@FindBy(xpath = "//div[@class='header']//div//span[contains(text(),'WhatsApp')]")
	WebElement WhatsAppTab;
	
	
	public void valid_Toast()
    {
    	wait.until(ExpectedConditions.visibilityOf(LoginToastText));
    	Assert.assertTrue(LoginToastText.isDisplayed(), "Login toast is not displayed");
    	Assert.assertTrue(LoginSuccessfullymsg.isDisplayed(), "Login Successfully msg toast is not displayed");
    	Assert.assertTrue(CancelLoginToast.isDisplayed(), "Cancel Login Toast is not displayed");
    	CancelLoginToast.click();
    }
	
	public void SelectRole(String Role)
	{
		wait.until(ExpectedConditions.visibilityOf(RolesDropdown));
    	Assert.assertTrue(RolesDropdown.isDisplayed(), "Roles Dropdown is not displayed");
    	RolesDropdown.click();

        boolean isFound = false;

        for (WebElement opt : DropdownoptionList)
        {
            if (opt.getText().trim().contains(Role))
            {
                opt.click(); 
                isFound = true;
                break;
            }
        }
    	wait.until(ExpectedConditions.visibilityOf(RolesDropdown));
    	Assert.assertTrue(RolesDropdown.isDisplayed(), "Roles Dropdown is not displayed after selecting a option");
    	Assert.assertTrue(RolesDropdown.getText().contains(Role), "The selected option  is not displayed");
	}
	
	public void CustomerEngagement()
	{
		wait.until(ExpectedConditions.visibilityOf(EmailTab));
    	Assert.assertTrue(EmailTab.isDisplayed(), "Email Tab is not displayed");
    	EmailTab.click();
    	wait.until(ExpectedConditions.visibilityOf(SMSTab));
    	Assert.assertTrue(SMSTab.isDisplayed(), "SMS Tab is not displayed");
    	SMSTab.click();
    	wait.until(ExpectedConditions.visibilityOf(WhatsAppTab));
    	Assert.assertTrue(WhatsAppTab.isDisplayed(), "WhatsApp Tab is not displayed");
    	WhatsAppTab.click();
	}

}
