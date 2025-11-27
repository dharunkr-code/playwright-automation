package POM_Class;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Admin2_SecurityParameter {
	WebDriver driver;
	WebDriverWait wait;
	
	public Admin2_SecurityParameter(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}
	
	@FindBy(xpath="//span[text()='Modify']")
	WebElement  Modify;
	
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
	
	@FindBy(xpath="//i[text()='keyboard_arrow_right']")
	WebElement  Statusarrowright;
	
	@FindBy(xpath="//i[text()='keyboard_arrow_down']")
	WebElement  Statusarrowdown;
	
	@FindBy(xpath="//button[contains(@class,'next-btn')]")
	WebElement  Paginationgreaterthanarrow;
	
	@FindBy(xpath="//select[@id='items-per-page']")
	WebElement  Itemperpage;
	
	@FindBy(xpath="//span[@class='remaining-bc ng-star-inserted']")
	WebElement  SPBreadgrums;
	
	
	public void ClickStatus()
	{
		wait.until(ExpectedConditions.visibilityOf(Statusarrowright));
		Assert.assertTrue(Statusarrowright.isDisplayed(),"Status arrowright is not displayed");
		Statusarrowright.click();
		wait.until(ExpectedConditions.visibilityOf(Statusarrowdown));
		Assert.assertTrue(Statusarrowdown.isDisplayed(),"Status arrowdown is not displayed");
		Statusarrowdown.click();
	}
	
	public WebElement PassModify()
	{
		return Modify;
	}
	
	public void ClickModifyButton()
	{
		wait.until(ExpectedConditions.visibilityOf(Modify));
		Assert.assertTrue(Modify.isDisplayed(),"Modify button is not displayed");
		Modify.click();
	}
	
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
	
	public void VerifyRejectToast()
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
		wait.until(ExpectedConditions.urlContains("/app-configuration/security-parameter/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/security-parameter/list"),
		        "User not navigated to security-parameter list Screen!");
	}
	
	public void ClickApproveButton()
	{
		wait.until(ExpectedConditions.visibilityOf(ApproveButtonicon));
		Assert.assertTrue(ApproveButtonicon.isDisplayed(),"Approve Button icon is not displayed");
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
	
	public void VerifyApproveToast()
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
		wait.until(ExpectedConditions.urlContains("/app-configuration/security-parameter/list"));
		Assert.assertTrue(driver.getCurrentUrl().contains("/app-configuration/security-parameter/list"),
		        "User not navigated to security-parameter List Screen!");
	}
	
	public void ClickSPBreadgrums()
	{
		wait.until(ExpectedConditions.visibilityOf(SPBreadgrums));
		Assert.assertTrue(SPBreadgrums.isDisplayed(),"Security Panameter Breadgrums is not displayed");
		SPBreadgrums.click();
	}

}
