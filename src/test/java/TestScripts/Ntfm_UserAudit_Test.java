package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_UserAudit;

public class Ntfm_UserAudit_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_UserAudit Ntf_UsAudit;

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
		Ntf_UsAudit = new Ntfm1_UserAudit(driver);
    }
    
	@Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_Reports();
    	Ntf_Menu.Click_UserAudit();
    }
	
    @Test(priority = 2)
    public void Pagination() throws Exception{
    	Ntf_UsAudit.ClickPaginationRight();
    	Ntf_UsAudit.Clickandselect_Itemperpage(1);
    }

}
