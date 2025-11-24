package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf_Dashboard;
import POM_Class.Ntfm_Emailtheme;

public class Ntfm_Emailtheme_Test extends Base{
	LoginScreen login;
	Ntf_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm_Emailtheme Ntf_ETheme;

	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {//
    	login = new LoginScreen(driver);
    	login.login(username, password);
    	Ntf_Dash = new Ntf_Dashboard(driver);
    	Ntf_Dash.valid_Toast();
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntf_ETheme = new Ntfm_Emailtheme(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_EmailTheme();
    }
    
    @Test(priority = 2)
    public void NewEmailTheme() {
    	Ntf_ETheme.ClickNewEmailThrme();
    	Ntf_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Ntf_ETheme.ClickApprovedRecordStatuscard();
    	Ntf_ETheme.Searchrecord("Dharun");
    	Ntf_ETheme.ClickRecord1();
    	Ntf_ETheme.ClickStatus();
    	Ntf_ETheme.ClickDownloadButton();
    	Ntf_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved_Modify() {
    	Ntf_ETheme.ClickRecord1();
    	Ntf_ETheme.ClickModifyButton();
    	Ntf_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 4)
    public void Pagination1() throws Exception{
    	Ntf_ETheme.ClickPaginationRight();
    	Ntf_ETheme.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 5)
    public void Pending() {
    	Ntf_ETheme.ClickPendingRecordsStatuscard();
    	Ntf_ETheme.Searchrecord("Dharun");
    	Ntf_ETheme.ClickRecord1();
    	Ntf_ETheme.ClickStatus();
    	Ntf_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination2() throws Exception{
    	Ntf_ETheme.ClickPendingRecordsStatuscard();
    	Ntf_ETheme.ClickPaginationRight();
    	Ntf_ETheme.Clickandselect_Itemperpage(1);
    }


}
