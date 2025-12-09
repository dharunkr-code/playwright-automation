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
import POM_Class.Ntfm1_Specialday;
import POM_Class.Ntfm2_Specialday;

public class Ntfm_Specialday_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf1_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Specialday Ntfm_SpeDay;
	WindowHandling Wind_Handle;
	Ntf2_Dashboard Ntf2_Dash;
	Ntfm2_Specialday Ntfm2_SpeDay;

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
		Ntfm_SpeDay = new Ntfm1_Specialday(driver);
		Wind_Handle = new WindowHandling(driver);
		Ntfm2_SpeDay = new Ntfm2_Specialday(driver);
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
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_SpecialDays();
    }
    
    @Test(priority = 3)
    public void NewNotificationTemplate() {
    	Ntfm_SpeDay.ClickNewSpecialDay();
    	//Ntfm_SpeDay.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 4)
    public void Approved() {
    	Ntfm_SpeDay.ClickApprovedRecordStatuscard();
    	Ntfm_SpeDay.Searchrecord("Dharun");
    	Ntfm_SpeDay.ClickRecord1();
//    	Ntfm_SpeDay.ClickStatus();
    }
    
//    @Test(priority = 3)
//    public void Approved_Modify() {
//    	Ntfm_SpeDay.ClickModifyButton();
//    	Ntfm_SpeDay.ClickNotificationControlBreadgrums();
//    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Ntfm_SpeDay.ClickPaginationRight();
    	Ntfm_SpeDay.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Ntfm_SpeDay.ClickPendingRecordsStatuscard();
    	Ntfm_SpeDay.Searchrecord("Dharun");
    	Ntfm_SpeDay.ClickRecord1();
//    	Ntfm_SpeDay.ClickStatus();
//    	Ntfm_SpeDay.ClickNotificationControlBreadgrums();
    }
    
//    @Test(priority = 7)
//    public void Pagination11() throws Exception{
//    	Ntfm_SpeDay.ClickPendingRecordsStatuscard();
//    	Ntfm_SpeDay.ClickPaginationRight();
//    	Ntfm_SpeDay.Clickandselect_Itemperpage(1);
//    }
    
    @Test(priority = 7)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 8)
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 9)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}

    @Test(priority = 10)
    public void Navigation2() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_SpecialDays();
    }
    
    @Test(priority = 11)
    public void NewNotificationTemplate2() {
    	Ntfm2_SpeDay.ClickNewSpecialDay();
    	//Ntfm_SpeDay.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 12)
    public void Approved2() {
    	Ntfm2_SpeDay.ClickApprovedRecordStatuscard();
    	Ntfm2_SpeDay.Searchrecord("Dharun");
    	Ntfm2_SpeDay.ClickRecord1();
//    	Ntfm_SpeDay.ClickStatus();
    }
    
//    @Test(priority = 3)
//    public void Approved_Modify() {
//    	Ntfm_SpeDay.ClickModifyButton();
//    	Ntfm_SpeDay.ClickNotificationControlBreadgrums();
//    }
    
    @Test(priority = 13)
    public void Pagination2() throws Exception{
    	Ntfm2_SpeDay.ClickPaginationRight();
    	Ntfm2_SpeDay.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 14)
    public void Pending2() {
    	Ntfm2_SpeDay.ClickPendingRecordsStatuscard();
    	Ntfm2_SpeDay.Searchrecord("Dharun");
    	Ntfm2_SpeDay.ClickRecord1();
//    	Ntfm_SpeDay.ClickStatus();
//    	Ntfm_SpeDay.ClickNotificationControlBreadgrums();
    }
    
//    @Test(priority = 16)
//    public void Pagination22() throws Exception{
//    	Ntfm_SpeDay.ClickPendingRecordsStatuscard();
//    	Ntfm_SpeDay.ClickPaginationRight();
//    	Ntfm_SpeDay.Clickandselect_Itemperpage(1);
//    }
}
