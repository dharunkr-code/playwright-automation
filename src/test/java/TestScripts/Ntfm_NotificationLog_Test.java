package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_NotificationLog;

public class Ntfm_NotificationLog_Test extends Base{
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_NotificationLog Ntf_NotLog;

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
		Ntf_NotLog = new Ntfm1_NotificationLog(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_Reports();
    	Ntf_Menu.Click_NotificationLog();
    }
    
    @Test(priority = 2)
    public void Approved() {
    	Ntf_NotLog.ClickApprovedRecordStatuscard();
    	Ntf_NotLog.Searchrecord("Dharun");
    	Ntf_NotLog.ClickRecord1();
    	Ntf_NotLog.ClickNotificationLogBreadgrums();
    }

    @Test(priority = 3)
    public void Pagination1() throws Exception{
    	Ntf_NotLog.ClickPaginationRight();
    	Ntf_NotLog.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 4)
    public void Pending() {
    	Ntf_NotLog.ClickPendingRecordsStatuscard();
//    	Ntf_NotLog.Searchrecord("Dharun");
//    	Ntf_NotLog.ClickRecord1();
//    	Ntf_NotLog.ClickStatus();
    	//Ntf_NotLog.ClickNotificationLogBreadgrums();
    }
    
//    @Test(priority = 7)
//    public void Pagination2() throws Exception{
//    	Ntf_NotLog.ClickPendingRecordsStatuscard();
//    	Ntf_NotLog.ClickPaginationRight();
//    	Ntf_NotLog.Clickandselect_Itemperpage(1);
//    }

}
