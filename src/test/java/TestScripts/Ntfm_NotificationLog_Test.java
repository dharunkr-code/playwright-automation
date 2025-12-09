package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntf2_Dashboard;
import POM_Class.Ntfm1_NotificationLog;
import POM_Class.Ntfm2_NotificationLog;

public class Ntfm_NotificationLog_Test extends Base{
	LoginScreen login;
	Ntf1_Dashboard Ntf1_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_NotificationLog Ntf_NotLog;
	Ntf2_Dashboard Ntf2_Dash;
	WindowHandling Wind_Handle;
	Ntfm2_NotificationLog Ntf2_NotLog;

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
		Ntf_NotLog = new Ntfm1_NotificationLog(driver);
		Ntf2_NotLog = new Ntfm2_NotificationLog(driver);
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
    	Ntf_Menu.Click_Reports();
    	Ntf_Menu.Click_NotificationLog();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Ntf_NotLog.ClickApprovedRecordStatuscard();
    	Ntf_NotLog.Searchrecord("Dharun");
    	Ntf_NotLog.ClickRecord1();
    	Ntf_NotLog.ClickNotificationLogBreadgrums();
    }

    @Test(priority = 4)
    public void Pagination1() throws Exception{
    	Ntf_NotLog.ClickPaginationRight();
    	Ntf_NotLog.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 5)
    public void Pending() {
    	Ntf_NotLog.ClickPendingRecordsStatuscard();
//    	Ntf_NotLog.Searchrecord("Dharun");
//    	Ntf_NotLog.ClickRecord1();
//    	Ntf_NotLog.ClickStatus();
    	//Ntf_NotLog.ClickNotificationLogBreadgrums();
    }
    
//    @Test(priority = 5)
//    public void Pagination2() throws Exception{
//    	Ntf_NotLog.ClickPendingRecordsStatuscard();
//    	Ntf_NotLog.ClickPaginationRight();
//    	Ntf_NotLog.Clickandselect_Itemperpage(1);
//    }

    @Test(priority = 6)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 7)
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 8)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 9)
    public void Navigation2() {
    	Ntf_Menu.Click_Reports();
    	Ntf_Menu.Click_NotificationLog();
    }
    
    @Test(priority = 10)
    public void Approved2() {
    	Ntf2_NotLog.ClickApprovedRecordStatuscard();
    	Ntf2_NotLog.Searchrecord("Dharun");
    	Ntf2_NotLog.ClickRecord1();
    	Ntf2_NotLog.ClickNotificationLogBreadgrums();
    }

    @Test(priority = 11)
    public void Pagination2() throws Exception{
    	Ntf2_NotLog.ClickPaginationRight();
    	Ntf2_NotLog.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 12)
    public void Pending2() {
    	Ntf2_NotLog.ClickPendingRecordsStatuscard();
//    	Ntf_NotLog.Searchrecord("Dharun");
//    	Ntf_NotLog.ClickRecord1();
//    	Ntf_NotLog.ClickStatus();
    	//Ntf_NotLog.ClickNotificationLogBreadgrums();
    }
}
