package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_Notificationtemplete;

public class Ntfm_Notificationtemplete_Test extends Base{
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Notificationtemplete Ntf_Template;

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
		Ntf_Template = new Ntfm1_Notificationtemplete(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_NotificationTemplate();
    }
    
    @Test(priority = 2)
    public void NewNotificationTemplate() {
    	Ntf_Template.ClickNewTemplate();
    	Ntf_Template.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Ntf_Template.ClickApprovedRecordStatuscard();
    	Ntf_Template.Searchrecord("Dharun");
    	Ntf_Template.ClickRecord1();
    	Ntf_Template.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Ntf_Template.ClickModifyButton();
    	Ntf_Template.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Ntf_Template.ClickPaginationRight();
    	Ntf_Template.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Ntf_Template.ClickPendingRecordsStatuscard();
    	Ntf_Template.Searchrecord("Dharun");
    	Ntf_Template.ClickRecord1();
    	Ntf_Template.ClickStatus();
    	Ntf_Template.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	Ntf_Template.ClickPendingRecordsStatuscard();
    	Ntf_Template.ClickPaginationRight();
    	Ntf_Template.Clickandselect_Itemperpage(1);
    }

}
