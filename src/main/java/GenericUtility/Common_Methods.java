package GenericUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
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
	
	//Approve and Reject
	
	//Checker
	
		@FindBy(xpath="//i[@class='material-symbols-outlined icon-styles icon-filled'][normalize-space()='verified']")
		WebElement  ApproveButtonicon;
		
		@FindBy(xpath="//span[text()='Approve']")
		WebElement  ApproveButtonText;
		
		@FindBy(xpath="//checkicon[contains(@class, 'p-component p-iconwrapper')]//*[name()='svg']")
		WebElement  ApproveToasticon;
		
		@FindBy(xpath="//div[text()=' Approved ']")
		WebElement  ApproveToasttext;
		
		@FindBy(xpath="//div[text()='This record has been approved']")
		WebElement  ApproveToastmsg;
		
		@FindBy(xpath="//timesicon[contains(@class, 'p-component p-iconwrapper')]//*[name()='svg']")
		WebElement  CloseApproveToast;
		
		@FindBy(xpath="//i[normalize-space()='close']")
		WebElement  RejectButtonicon;
		
		@FindBy(xpath="//span[text()='Reject']")
		WebElement  RejectButtonText;
		
		@FindBy(xpath="//timescircleicon[contains(@class, 'p-component p-iconwrapper ng-tns-')]//*[name()='svg']")
		WebElement  RejectToasticon;
		
		@FindBy(xpath="//div[text()=' Rejected ']")
		WebElement  RejectToasttext;
		
		@FindBy(xpath="//div[text()='This record has been rejected']")
		WebElement  RejectToastmsg;
		
		@FindBy(xpath="//timesicon[contains(@class, 'p-component p-iconwrapper')]//*[name()='svg']")
		WebElement  CloseRejectToast;

		@FindBy(xpath="//div[@class='fields']//div[1]//span[2]")
		WebElement  ApproveStatusbutton;
			
		//---------------------------------------
	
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
    
    //--------------popup
    @FindBy(xpath = "//div[contains(@class, 'p-dialog-content ng-star-inserted')]")
    WebElement popup;
    
    @FindBy(xpath = "//span[text()='close']")
    WebElement closepopup;
  
  
    
    //Approve and reject
    
    public WebElement PassReject()
	{
		return RejectButtonText;
	}
	
	public WebElement PassApprove()
	{
		return ApproveButtonText;
	}
    
    public void ClickRejectButton()
	{
		wait.until(ExpectedConditions.visibilityOf(RejectButtonicon));
		Assert.assertTrue(RejectButtonicon.isDisplayed(),"Reject Button icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(RejectButtonText));
		Assert.assertTrue(RejectButtonText.isDisplayed(),"Reject Button Text is not displayed");
		RejectButtonText.click();
	}
	
	public void VerifyApproveStatusButtonReject()
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveStatusbutton));
		Assert.assertTrue(ApproveStatusbutton.isDisplayed(),"ApproveStatus button is not displayed");
		String Reject = ApproveStatusbutton.getText();
		Assert.assertTrue(Reject.contains("Rejected"),"ApproveStatus button is not updates as Rejected");
	}
	
	public void VerifyRejectToast(String URL, String URLName)
	{
		wait.until(ExpectedConditions.visibilityOf(RejectToasticon));
		Assert.assertTrue(RejectToasticon.isDisplayed(),"Reject Toast icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(RejectToasttext));
		Assert.assertTrue(RejectToasttext.isDisplayed(),"Reject Toast text is not displayed");
		wait.until(ExpectedConditions.visibilityOf(RejectToastmsg));
		Assert.assertTrue(RejectToastmsg.isDisplayed(),"Reject Toast msg is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CloseRejectToast));
		Assert.assertTrue(CloseRejectToast.isDisplayed(),"Close Reject Toast is not displayed");
		CloseRejectToast.click();
		wait.until(ExpectedConditions.urlContains(URL));
		Assert.assertTrue(driver.getCurrentUrl().contains(URL),
		        "User not navigated to "+URLName+" list Screen!");
	}
	
	public void ClickApproveButton()
	{
//		wait.until(ExpectedConditions.visibilityOf(ApproveButtonicon));
//		Assert.assertTrue(ApproveButtonicon.isDisplayed(),"Approve Button icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ApproveButtonText));
		Assert.assertTrue(ApproveButtonText.isDisplayed(),"Approve Button Text is not displayed");
		ApproveButtonText.click();
	}
	
	public void VerifyApproveStatusButtonApprove()
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveStatusbutton));
		Assert.assertTrue(ApproveStatusbutton.isDisplayed(),"ApproveStatus button is not displayed");
		String Reject = ApproveStatusbutton.getText();
		Assert.assertTrue(Reject.contains("Approved"),"ApproveStatus button is not updates as Approved");
	}
	
	public void VerifyApproveToast(String URL, String URLName)
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveToasticon));
		Assert.assertTrue(ApproveToasticon.isDisplayed(),"Approve Toast icon is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ApproveToasttext));
		Assert.assertTrue(ApproveToasttext.isDisplayed(),"Approve Toast text is not displayed");
		wait.until(ExpectedConditions.visibilityOf(ApproveToastmsg));
		Assert.assertTrue(ApproveToastmsg.isDisplayed(),"Approve Toast msg is not displayed");
		wait.until(ExpectedConditions.visibilityOf(CloseApproveToast));
		Assert.assertTrue(CloseApproveToast.isDisplayed(),"Close Approve Toast is not displayed");
		CloseApproveToast.click();
		wait.until(ExpectedConditions.urlContains(URL));
		Assert.assertTrue(driver.getCurrentUrl().contains(URL),
		        "User not navigated to "+URLName+" List Screen!");
	}
	
    
    //New
    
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
	
	public void fileupload(WebElement fileInput)
	{
		String filePath = System.getProperty("user.dir") + "/src/test/resources/Email Theme.pdf.crdownload";
	    fileInput.sendKeys(filePath);
	}
	
	public Select Select(WebElement Select)
	{
		Select s = new Select(Select);
		return s;
	}
	
	public void popupisDisplayed()
	{
		wait.until(ExpectedConditions.visibilityOf(popup));
		Assert.assertTrue(popup.isDisplayed(),"popup is not displayed");
	}
	
	public void closePopup()
	{
		wait.until(ExpectedConditions.visibilityOf(closepopup));
		Assert.assertTrue(closepopup.isDisplayed(),"closepopup is not displayed");
		closepopup.click();
	}
	

}
