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
import POM_Class.Ntfm1_Customernotification;
import POM_Class.Ntfm2_Customernotification;

public class Ntfm_Customernotification_Test extends Base{
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Customernotification Ntf_CustNotification;
	Common_Methods com_meth;
	WindowHandling Wind_Handle;
	Ntf2_Dashboard Ntf2_Dash;
	Ntfm2_Customernotification Ntf2_CustNotification;

    @BeforeClass
    public void loginTo() {
    	login = new LoginScreen(driver);
    	login.login(ConfigReader.get("Buzzuser1"), ConfigReader.get("Password"));
    	Ntf_Dash = new Ntf1_Dashboard(driver);
    	Ntf_Dash.valid_Toast();
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntf_CustNotification = new Ntfm1_Customernotification(driver);
		com_meth = new Common_Methods(driver);
		Wind_Handle = new WindowHandling(driver);
		Ntf2_CustNotification = new Ntfm2_Customernotification(driver);
    }
	
	@Test(priority = 1)
	 public void SelectRole_Verifymenus()
	{
	    Ntf_Dash.SelectRole("Notification Manager");
	    Ntf_Menu.MenuCount(7);
	    Ntf_Menu.VisibilityofProfilemenu1();
	}
    
    @Test(priority = 2)
    public void Navigation() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_CustomerNotifications();
    }
    
    @Test(priority = 3)
    public void NewCustomerNotification() {
    	Ntf_CustNotification.ClickNewCustomerNotification();
    	Ntf_CustNotification.NewCustomerNotificationDetails();
    	com_meth.ClickSubmit("YesConfirmButton");
    	com_meth.ValidateSuccessToast(" Success ", "notification created successfully");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	Ntf_CustNotification.ClickApprovedRecordStatuscard();
    	Ntf_CustNotification.Searchrecord("Dharun");
    	Ntf_CustNotification.ClickRecord1();
    	Ntf_CustNotification.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	Ntf_CustNotification.ClickModifyButton();
    	Ntf_CustNotification.ClickCustomerNotificationBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	Ntf_CustNotification.ClickPaginationRight();
    	Ntf_CustNotification.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	Ntf_CustNotification.ClickPendingRecordsStatuscard();
    	Ntf_CustNotification.Searchrecord("Dharun");
    	Ntf_CustNotification.ClickRecord1();
    	Ntf_CustNotification.ClickStatus();
    	//Ntf_CustNotification.ClickCampaigngroupsBreadgrums();
    	Ntf_Menu.Click_CustomerNotifications();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	Ntf_CustNotification.ClickPendingRecordsStatuscard();
    	Ntf_CustNotification.ClickPaginationRight();
    	Ntf_CustNotification.Clickandselect_Itemperpage(1);
    }
    
    @Test(priority = 9)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 10)
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 11)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
    	
	}
    
    @Test(priority = 12)
    public void Navigation2() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_CustomerNotifications();
    }
    
    @Test(priority = 13)
    public void NewCustomerNotification2() {
    	Ntf2_CustNotification.ClickNewCustomerNotification();
    	Ntf2_CustNotification.NewCustomerNotificationDetails();
    	com_meth.Clickcancelbutton("YesConfirmButton", "/customer-notifications/list", "customer-notifications");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	Ntf2_CustNotification.ClickApprovedRecordStatuscard();
    	Ntf2_CustNotification.Searchrecord("Dharun");
    	Ntf2_CustNotification.ClickRecord1();
    	Ntf2_CustNotification.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	Ntf2_CustNotification.ClickModifyButton();
    	Ntf2_CustNotification.ClickCustomerNotificationBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	Ntf2_CustNotification.ClickPaginationRight();
    	Ntf2_CustNotification.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	Ntf2_CustNotification.ClickPendingRecordsStatuscard();
    	Ntf2_CustNotification.Searchrecord("Dharun");
    	Ntf2_CustNotification.ClickRecord1();
    	Ntf2_CustNotification.ClickStatus();
    	//Reject
        try {
            if (com_meth.PassReject().isDisplayed()) {
            	com_meth.ClickRejectButton();
            	com_meth.VerifyApproveStatusButtonReject();
            	com_meth.VerifyRejectToast("/customer-notifications/list", "customer-notifications");
            	Ntf2_CustNotification.ClickPendingRecordsStatuscard();
            	Ntf2_CustNotification.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (com_meth.PassApprove().isDisplayed()) {
            	com_meth.ClickApproveButton();
            	com_meth.VerifyApproveStatusButtonApprove();
            	com_meth.VerifyApproveToast("/customer-notifications/list", "customer-notifications");
            }
        } catch (Exception e) {
           
        }   
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	Ntf2_CustNotification.ClickPendingRecordsStatuscard();
    	Ntf2_CustNotification.ClickPaginationRight();
    	Ntf2_CustNotification.Clickandselect_Itemperpage(1);
    }
    

}
