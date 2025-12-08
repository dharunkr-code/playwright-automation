package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Common_Methods {
	WebDriver driver;
	WebDriverWait wait;
	
	public Common_Methods(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(50));
	}
	
	@FindBy(xpath = "//span[text()='Submit']")
    WebElement Submitbutton;
    
    @FindBy(xpath = "//div[contains(@class, 'p-dialog-content ng-star-inserted')]")
    WebElement Submitpopup;
    
    @FindBy(xpath = "//img[@src='assets/images/positive-confirmation.svg']")
    WebElement PositiveConfirmationIcon;
    
    @FindBy(xpath = "//span[text()='Affirmation']")
    WebElement Affirmationtext;
    
    @FindBy(xpath = "//span[text()='Do you wish to proceed?']")
    WebElement Doyouwishtoproceedtext;
    
    @FindBy(xpath = "//button[text()='No, Go Back']")
    WebElement NoGoBackButton;
  
    @FindBy(xpath = "//button[text()='Yes, Confirm']")
    WebElement YesConfirmButton;
    
    //success toast
    
    
    @FindBy(xpath = "//div[contains(@class, 'p-toast-message-content ng-star-inserted')]")
    WebElement Toast;
    
    @FindBy(xpath = "//div[text()='Campaign Created']")
    WebElement GroupCreatedtext;
  
    @FindBy(xpath = "//checkicon[contains(@class,'p-component p-iconwrapper')]//*[name()='svg']")
    WebElement Tickicon;
    
    @FindBy(xpath = "//timesicon[contains(@class, 'p-component p-iconwrapper ')]//*[name()='svg']")
    WebElement Canceltoasticon;
    
    //----------------------Cancel
    
    @FindBy(xpath = "//span[text()='Cancel']")
    WebElement Cancelbutton;
    
    @FindBy(xpath = "//div[contains(@class, 'p-dialog-content ng-star-inserted')]")
    WebElement cancelpopup;
    
    @FindBy(xpath = "//img[@src='assets/images/negative-confirmation.svg']")
    WebElement NegativeConfirmationIcon;
    
    public void ClickSubmit(String Choose)
	{
		wait.until(ExpectedConditions.visibilityOf(Submitbutton));
		Assert.assertTrue(Submitbutton.isDisplayed(),"Submitbutton is not displayed");
		Submitbutton.click();
		wait.until(ExpectedConditions.visibilityOf(Submitpopup));
		Assert.assertTrue(Submitpopup.isDisplayed(),"Submitpopup is not displayed");
		wait.until(ExpectedConditions.visibilityOf(PositiveConfirmationIcon));
		Assert.assertTrue(PositiveConfirmationIcon.isDisplayed(),"PositiveConfirmationIcon is not displayed");
		switch(Choose)
		{
		case "NoGoBackButton":
			wait.until(ExpectedConditions.visibilityOf(NoGoBackButton));
			Assert.assertTrue(NoGoBackButton.isDisplayed(),"NoGoBackButton is not displayed");
			NoGoBackButton.click();
			break;
			
		case "YesConfirmButton":
			wait.until(ExpectedConditions.visibilityOf(YesConfirmButton));
			Assert.assertTrue(YesConfirmButton.isDisplayed(),"YesConfirmButton is not displayed");
			YesConfirmButton.click();
			break;	
			
		default:
	        Assert.fail("Invalid option passed: " + Choose);	
		}
	}
	
	public void ValidateSuccessToast(String text, String Msg)
	{
		 WebElement Successtext = driver.findElement(By.xpath("//div[text()='" + text + "']"));
		 WebElement GroupCreatedtext = driver.findElement(By.xpath("//div[text()='" + Msg + "']"));
		wait.until(ExpectedConditions.visibilityOf(Toast));
		Assert.assertTrue(Toast.isDisplayed(),"Toast is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Successtext));
		Assert.assertTrue(Successtext.isDisplayed(),"Successtext is not displayed");
		wait.until(ExpectedConditions.visibilityOf(GroupCreatedtext));
		Assert.assertTrue(GroupCreatedtext.isDisplayed(),"GroupCreatedtext is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Tickicon));
		Assert.assertTrue(Tickicon.isDisplayed(),"Tickicon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(Canceltoasticon));
		Assert.assertTrue(Canceltoasticon.isDisplayed(),"Canceltoasticon is not displayed");
		Canceltoasticon.click();
	}
	
	
	public void Clickcancelbutton(String Choose, String URL, String URLText)
	{
		wait.until(ExpectedConditions.visibilityOf(Cancelbutton));
		Assert.assertTrue(Cancelbutton.isDisplayed(),"Cancelbutton is not displayed");
		Cancelbutton.click();
		wait.until(ExpectedConditions.visibilityOf(cancelpopup));
		Assert.assertTrue(cancelpopup.isDisplayed(),"cancelpopup is not displayed");
		wait.until(ExpectedConditions.visibilityOf(NegativeConfirmationIcon));
		Assert.assertTrue(NegativeConfirmationIcon.isDisplayed(),"NegativeConfirmationIcon is not displayed");
		switch(Choose)
		{
		case "NoGoBackButton":
			wait.until(ExpectedConditions.visibilityOf(NoGoBackButton));
			Assert.assertTrue(NoGoBackButton.isDisplayed(),"NoGoBackButton is not displayed");
			NoGoBackButton.click();
			break;
			
		case "YesConfirmButton":
			wait.until(ExpectedConditions.visibilityOf(YesConfirmButton));
			Assert.assertTrue(YesConfirmButton.isDisplayed(),"YesConfirmButton is not displayed");
			YesConfirmButton.click();
			wait.until(ExpectedConditions.urlContains(URL));
			Assert.assertTrue(driver.getCurrentUrl().contains(URL),
			        "User not navigated to "+URLText+" list!");
			break;	
			
		default:
	        Assert.fail("Invalid option passed: " + Choose);	
		}
	}

}
