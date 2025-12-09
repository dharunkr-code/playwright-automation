package POM_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Admin1_Dashboard {
	WebDriver driver;
	WebDriverWait wait;
	
	public Admin1_Dashboard(WebDriver driver)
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
	
	@FindBy(xpath = "//div[@id='users-cont']//div[@class='header']")
	WebElement UsersTab;
	
	@FindBy(xpath = "//div[@id='users-cont']//span[@class='material-symbols-outlined'][normalize-space()='keyboard_arrow_right']")
	WebElement UsersRightArrow;
	
	@FindBy(xpath = "//div[@id='job-sts-cont']//div[@class='header']")
	WebElement JobStatustab;
	
	@FindBy(xpath = "//div[@id='job-sts-cont']//span[@class='material-symbols-outlined'][normalize-space()='keyboard_arrow_right']")
	WebElement JobStatusRightArrow;
	
	@FindBy(xpath = "//div[@id='header']")
	WebElement RolesTab;

	@FindBy(xpath = "//div[@id='header']//span[@class='material-symbols-outlined'][normalize-space()='keyboard_arrow_right']")
	WebElement RolesRightArrow;
	
	@FindBy(xpath = "//app-admin-dashboard-app-config//div[@class='content']//div[1]")
	WebElement EmailConfigurationtab;
	
	@FindBy(xpath = "//div[@id='admin-dshbrd-app-config-cont']//div[1]//span[2]")
	WebElement EmailConfigurationRightArrow;
	
	@FindBy(xpath = "//app-admin-dashboard-app-config//div[@class='content']//div[2]")
	WebElement SMSConfigurationtab;
	
	@FindBy(xpath = "//app-admin-dashboard-app-config//div[@class='content']//div[2]//span[2]")
	WebElement SMSConfigurationRightArrow;
	
	@FindBy(xpath = "//body//app-root//app-admin-dashboard-app-config//div[3]")
	WebElement SecurityParametertab;
	
	@FindBy(xpath = "//app-admin-dashboard-app-config//div[3]//span[2]")
	WebElement SecurityParameterRightArrow;
	
	@FindBy(xpath = "//body//app-root//app-admin-dashboard-app-config//div[4]")
	WebElement JobControlTab;
	
	@FindBy(xpath = "//app-admin-dashboard-app-config//div[4]//span[2]")
	WebElement JobControlRightArrow;
	
	@FindBy(xpath = "//body//app-root//app-admin-dashboard-app-config//div[5]")
	WebElement AppPropertiesTab;
	
	@FindBy(xpath = "//app-admin-dashboard-app-config//div[5]//span[2]")
	WebElement AppPropertiesRightArrow;
	
	public void valid_Toast()
    {
    	wait.until(ExpectedConditions.visibilityOf(LoginToastText));
    	Assert.assertTrue(LoginToastText.isDisplayed(), "Login toast is not displayed");
    	Assert.assertTrue(LoginSuccessfullymsg.isDisplayed(), "Login Successfully msg toast is not displayed");
    	Assert.assertTrue(CancelLoginToast.isDisplayed(), "Cancel Login Toast is not displayed");
    	CancelLoginToast.click();
    }
	
	public void ClickUser()
	{
		wait.until(ExpectedConditions.visibilityOf(UsersTab));
    	Assert.assertTrue(UsersTab.isDisplayed(), "Users Tab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(UsersRightArrow));
    	Assert.assertTrue(UsersRightArrow.isDisplayed(), "UsersRightArrow is not displayed");
    	UsersRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("/user-management/user/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/user-management/user/list"),
		        "User not navigated to User's list screen!");
	}
	
	public void ClickJobStatus()
	{
		wait.until(ExpectedConditions.visibilityOf(JobStatustab));
    	Assert.assertTrue(JobStatustab.isDisplayed(), "JobStatus Tab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(JobStatusRightArrow));
    	Assert.assertTrue(JobStatusRightArrow.isDisplayed(), "JobStatusRightArrow is not displayed");
    	JobStatusRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("/app-configuration/job-control/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/job-control/list"),
		        "User not navigated to Job control's list screen!");
	}
	
	public void ClickRoles()
	{
		wait.until(ExpectedConditions.visibilityOf(RolesTab));
    	Assert.assertTrue(RolesTab.isDisplayed(), "Roles Tab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(RolesRightArrow));
    	Assert.assertTrue(RolesRightArrow.isDisplayed(), "RolesRightArrow is not displayed");
    	RolesRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("/user-management/role/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/user-management/role/list"),
		        "User not navigated to Role's list screen!");
	}
	
	public void ClickEmailConfiguration()
	{
		wait.until(ExpectedConditions.visibilityOf(EmailConfigurationtab));
    	Assert.assertTrue(EmailConfigurationtab.isDisplayed(), "EmailConfiguration tab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(EmailConfigurationRightArrow));
    	Assert.assertTrue(EmailConfigurationRightArrow.isDisplayed(), "EmailConfigurationRightArrow is not displayed");
    	EmailConfigurationRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("/app-configuration/email-configuration/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/email-configuration/list"),
		        "User not navigated to email-configuration's list screen!");
	}
	
	public void ClickSMSConfiguration()
	{
		wait.until(ExpectedConditions.visibilityOf(SMSConfigurationtab));
    	Assert.assertTrue(SMSConfigurationtab.isDisplayed(), "SMSConfigurationtab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(SMSConfigurationRightArrow));
    	Assert.assertTrue(SMSConfigurationRightArrow.isDisplayed(), "SMSConfigurationRightArrow is not displayed");
    	SMSConfigurationRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("/app-configuration/sms-configuration/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/sms-configuration/list"),
		        "User not navigated to SMSConfiguration's list screen!");
	}
	
	public void ClickSecurityParameter()
	{
		wait.until(ExpectedConditions.visibilityOf(SecurityParametertab));
    	Assert.assertTrue(SecurityParametertab.isDisplayed(), "SecurityParametertab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(SecurityParameterRightArrow));
    	Assert.assertTrue(SecurityParameterRightArrow.isDisplayed(), "SecurityParameterRightArrow is not displayed");
    	SecurityParameterRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("/app-configuration/security-parameter/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/security-parameter/list"),
		        "User not navigated to SecurityParameter's list screen!");
	}
	
	public void ClickJobControl()
	{
		wait.until(ExpectedConditions.visibilityOf(JobControlTab));
    	Assert.assertTrue(JobControlTab.isDisplayed(), "JobControlTab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(JobControlRightArrow));
    	Assert.assertTrue(JobControlRightArrow.isDisplayed(), "JobControlRightArrow is not displayed");
    	JobControlRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("/app-configuration/job-control/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/job-control/list"),
		        "User not navigated to JobControl's list screen!");
	}
	
	public void ClickAppproperties()
	{
		wait.until(ExpectedConditions.visibilityOf(AppPropertiesTab));
    	Assert.assertTrue(AppPropertiesTab.isDisplayed(), "AppPropertiesTab is not displayed");
    	wait.until(ExpectedConditions.visibilityOf(AppPropertiesRightArrow));
    	Assert.assertTrue(AppPropertiesRightArrow.isDisplayed(), "AppPropertiesRightArrow is not displayed");
    	AppPropertiesRightArrow.click();
    	wait.until(ExpectedConditions.urlContains("app-configuration/app-properties/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("app-configuration/app-properties/list"),
		        "User not navigated to AppProperties's list screen!");
	}
	
	public void HandlePasswordtoast()
	{
		try {
			//wait.until(ExpectedConditions.alertIsPresent());
			driver.switchTo().alert().accept();
		}catch(Exception e)
		{
			
		}
		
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


	
}
