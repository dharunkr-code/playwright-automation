package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_NotificationControl;

public class Ntfm_NotificationControl_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_NotificationControl Ntf_Control;

	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {//
    	login = new LoginScreen(driver);
    	login.login(username, password);
    	Ntf_Dash = new Ntf1_Dashboard(driver);
    	Ntf_Dash.valid_Toast();
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntf_Control = new Ntfm1_NotificationControl(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_NotificationControl();
    }
    
    @Test(priority = 2)
    public void NewNotificationControl() {
    	Ntf_Control.ClickNewControl();
    	Ntf_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Ntf_Control.ClickApprovedRecordStatuscard();
    	Ntf_Control.Searchrecord("Dharun");
    	Ntf_Control.ClickRecord1();
    	Ntf_Control.ClickStatus();
    	Ntf_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved_Modify() {
    	Ntf_Control.ClickRecord1();
    	Ntf_Control.ClickModifyButton();
    	Ntf_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 4)
    public void Pagination1() throws Exception{
    	Ntf_Control.ClickPaginationRight();
    	Ntf_Control.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 5)
    public void Pending() {
    	Ntf_Control.ClickPendingRecordsStatuscard();
    	Ntf_Control.Searchrecord("Dharun");
    	Ntf_Control.ClickRecord1();
    	Ntf_Control.ClickStatus();
    	Ntf_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination2() throws Exception{
    	Ntf_Control.ClickPendingRecordsStatuscard();
    	Ntf_Control.ClickPaginationRight();
    	Ntf_Control.Clickandselect_Itemperpage(1);
    }
}
