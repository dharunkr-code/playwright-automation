package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_Specialday;

public class Ntfm_Specialday_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Specialday Ntfm_SpeDay;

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
		Ntfm_SpeDay = new Ntfm1_Specialday(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_SpecialDays();
    }
    
//    @Test(priority = 1)
//    public void NewNotificationTemplate() {
//    	Ntfm_SpeDay.ClickNewSpecialDay();
//    	Ntfm_SpeDay.ClickNotificationControlBreadgrums();
//    }
    
    @Test(priority = 2)
    public void Approved() {
    	Ntfm_SpeDay.ClickApprovedRecordStatuscard();
    	Ntfm_SpeDay.Searchrecord("Dharun");
//    	Ntfm_SpeDay.ClickRecord1();
//    	Ntfm_SpeDay.ClickStatus();
    }
    
//    @Test(priority = 3)
//    public void Approved_Modify() {
//    	Ntfm_SpeDay.ClickModifyButton();
//    	Ntfm_SpeDay.ClickNotificationControlBreadgrums();
//    }
    
    @Test(priority = 3)
    public void Pagination1() throws Exception{
    	Ntfm_SpeDay.ClickPaginationRight();
    	Ntfm_SpeDay.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 4)
    public void Pending() {
    	Ntfm_SpeDay.ClickPendingRecordsStatuscard();
    	Ntfm_SpeDay.Searchrecord("Dharun");
//    	Ntfm_SpeDay.ClickRecord1();
//    	Ntfm_SpeDay.ClickStatus();
//    	Ntfm_SpeDay.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination2() throws Exception{
    	Ntfm_SpeDay.ClickPendingRecordsStatuscard();
    	Ntfm_SpeDay.ClickPaginationRight();
    	Ntfm_SpeDay.Clickandselect_Itemperpage(1);
    }


}
