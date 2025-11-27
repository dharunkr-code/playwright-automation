package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_Customerprofile;

public class Ntfm_Customerprofile_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Customerprofile Ntf_Custprofile;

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
		Ntf_Custprofile = new Ntfm1_Customerprofile(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_Notification_Management();
    	Ntf_Menu.Click_CustomerProfile();
    }
    
    @Test(priority = 2)
    public void Approved() {
    	Ntf_Custprofile.ClickApprovedRecordStatuscard();
    	Ntf_Custprofile.Searchrecord("Dharun");
    	Ntf_Custprofile.ClickRecord1();
    	Ntf_Custprofile.ClickStatus();
    }
    
    @Test(priority = 3)
    public void Approved_Modify() {
    	Ntf_Custprofile.ClickModifyButton();
    	Ntf_Custprofile.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 4)
    public void Pagination1() throws Exception{
    	Ntf_Custprofile.ClickPaginationRight();
    	Ntf_Custprofile.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 5)
    public void Pending() {
    	Ntf_Custprofile.ClickPendingRecordsStatuscard();
    	Ntf_Custprofile.Searchrecord("Dharun");
    	Ntf_Custprofile.ClickRecord1();
    	Ntf_Custprofile.ClickStatus();
    	//Ntf_Custprofile.ClickCampaigngroupsBreadgrums();
    	Ntf_Menu.Click_CustomerProfile();
    }
    
    @Test(priority = 6)
    public void Pagination2() throws Exception{
    	Ntf_Custprofile.ClickPendingRecordsStatuscard();
    	Ntf_Custprofile.ClickPaginationRight();
    	Ntf_Custprofile.Clickandselect_Itemperpage(1);
    }

}
