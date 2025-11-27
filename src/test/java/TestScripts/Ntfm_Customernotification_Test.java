package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_Customernotification;

public class Ntfm_Customernotification_Test extends Base{
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Customernotification Ntf_CustNotification;

	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {
    	login = new LoginScreen(driver);
    	login.login(username, password);
    	Ntf_Dash = new Ntf1_Dashboard(driver);
    	Ntf_Dash.valid_Toast();
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntf_CustNotification = new Ntfm1_Customernotification(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_Notification_Management();
    	Ntf_Menu.Click_CustomerNotifications();
    }
    
    @Test(priority = 2)
    public void NewCustomerNotification() {
    	Ntf_CustNotification.ClickNewCustomerNotification();
    	Ntf_CustNotification.ClickCustomerNotificationBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Ntf_CustNotification.ClickApprovedRecordStatuscard();
    	Ntf_CustNotification.Searchrecord("Dharun");
    	Ntf_CustNotification.ClickRecord1();
    	Ntf_CustNotification.ClickStatus();
//    	Ntf_CustNotification.ClickModifyButton();
//    	Ntf_CustNotification.ClickCustomerNotificationBreadgrums();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Ntf_CustNotification.ClickModifyButton();
    	Ntf_CustNotification.ClickCustomerNotificationBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Ntf_CustNotification.ClickPaginationRight();
    	Ntf_CustNotification.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Ntf_CustNotification.ClickPendingRecordsStatuscard();
    	Ntf_CustNotification.Searchrecord("Dharun");
    	Ntf_CustNotification.ClickRecord1();
    	Ntf_CustNotification.ClickStatus();
    	//Ntf_CustNotification.ClickCampaigngroupsBreadgrums();
    	Ntf_Menu.Click_CustomerNotifications();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	Ntf_CustNotification.ClickPendingRecordsStatuscard();
    	Ntf_CustNotification.ClickPaginationRight();
    	Ntf_CustNotification.Clickandselect_Itemperpage(1);
    }

}
