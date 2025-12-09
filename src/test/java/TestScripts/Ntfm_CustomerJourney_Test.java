package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.Common_Methods;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntf2_Dashboard;
import POM_Class.Ntfm1_CustomerJourney;
import POM_Class.Ntfm2_CustomerJourney;

public class Ntfm_CustomerJourney_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf1_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_CustomerJourney Ntfm1_CustJourney;
	 WindowHandling Wind_Handle;
	Ntfm2_CustomerJourney Ntfm2_CustJourney;
	Ntf2_Dashboard Ntf2_Dash;
	Common_Methods Com_Meth;
	
    @BeforeClass
    public void loginTo() {
    	login = new LoginScreen(driver);
    	login.login(ConfigReader.get("Buzzuser1"), ConfigReader.get("Password"));
    	Ntf1_Dash = new Ntf1_Dashboard(driver);
    	Ntf1_Dash.valid_Toast();
    	
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntfm1_CustJourney = new Ntfm1_CustomerJourney(driver);
		Ntfm2_CustJourney = new Ntfm2_CustomerJourney(driver);
		Com_Meth = new Common_Methods(driver);
		Wind_Handle = new WindowHandling(driver);
    }
    
	
	@Test(priority = 1)
    public void SelectRole_Verifymenus1()
	{
    	Ntf1_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu1();
	}
	
    @Test(priority = 2)
    public void Navigation() {
    	Ntf_Menu.Click_CustomerJourney();
    }
    
    @Test(priority = 3)
    public void NewNotificationTemplate() {
    	Ntfm1_CustJourney.ClickNewTemplate();
    	Ntfm1_CustJourney.NewTemplateDetails();
    	Com_Meth.ClickSubmit("YesConfirmButton");
    	Com_Meth.ValidateSuccessToast(" Success ", "Journey created and sent for approval");
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Ntfm1_CustJourney.ClickRecord1();
    	Ntfm1_CustJourney.ClickStatus();
    	Ntfm1_CustJourney.ClickModifyButton();
    	Ntfm1_CustJourney.ClickCustomerJourneyBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Ntfm1_CustJourney.ClickPaginationRight();
    	Ntfm1_CustJourney.Clickandselect_Itemperpage("10");
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Ntfm1_CustJourney.ClickPendingRecordsStatuscard();
    	Ntfm1_CustJourney.Searchrecord("Dharun");
    	Ntfm1_CustJourney.ClickRecord1();
    	Ntfm1_CustJourney.ClickStatus();
    	Ntfm1_CustJourney.ClickCustomerJourneyBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination11() throws Exception{
    	Ntfm1_CustJourney.ClickPendingRecordsStatuscard();
    	Ntfm1_CustJourney.ClickPaginationRight();
    	Ntfm1_CustJourney.Clickandselect_Itemperpage("10");
    }
    
    @Test(priority = 8)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 9)
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 10)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 11)
    public void Navigation2() {
    	Ntf_Menu.Click_CustomerJourney();
    }
    
    @Test(priority = 12)
    public void NewNotificationTemplate2() {
    	Ntfm2_CustJourney.ClickNewTemplate();
    	Ntfm2_CustJourney.NewTemplateDetails();
    	Com_Meth.Clickcancelbutton("YesConfirmButton", "/customer-journey/list", "customer-journey");
    	
    }
    
    
    @Test(priority = 13)
    public void Approved_Modify2() {
    	Ntfm2_CustJourney.ClickRecord1();
    	Ntfm2_CustJourney.ClickStatus();
    	Ntfm2_CustJourney.ClickModifyButton();
    	Ntfm2_CustJourney.ClickCustomerJourneyBreadgrums();
    }
    
    @Test(priority = 14)
    public void Pagination2() throws Exception{
    	Ntfm2_CustJourney.ClickPaginationRight();
    	Ntfm2_CustJourney.Clickandselect_Itemperpage(1);
    }

  //Pending
    @Test(priority = 15)
    public void Pending2() {
    	Ntfm2_CustJourney.ClickPendingRecordsStatuscard();
    	Ntfm2_CustJourney.Searchrecord("Dharun");
    	Ntfm2_CustJourney.ClickRecord1();
    	Ntfm2_CustJourney.ClickStatus();
    	//Reject
        try {
            if (Com_Meth.PassReject().isDisplayed()) {
            	Com_Meth.ClickRejectButton();
            	Com_Meth.VerifyApproveStatusButtonReject();
            	Com_Meth.VerifyRejectToast("/customer-journey/list", "customer-journey");
            	Ntfm2_CustJourney.ClickPendingRecordsStatuscard();
            	Ntfm2_CustJourney.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Com_Meth.PassApprove().isDisplayed()) {
            	Com_Meth.ClickApproveButton();
            	Com_Meth.VerifyApproveStatusButtonApprove();
            	Com_Meth.VerifyApproveToast("/customer-journey/list", "customer-journey");
            }
        } catch (Exception e) {
           
        }   
    }
    
    @Test(priority = 16)
    public void Pagination22() throws Exception{
    	Ntfm2_CustJourney.ClickPendingRecordsStatuscard();
    	Ntfm2_CustJourney.ClickPaginationRight();
    	Ntfm2_CustJourney.Clickandselect_Itemperpage(1);
    }
}
