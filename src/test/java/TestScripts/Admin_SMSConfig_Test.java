package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.Admin1_SMSConfiguration;
import POM_Class.LoginScreen;

public class Admin_SMSConfig_Test extends Base{
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm_Dash;
	Admin1_SMSConfiguration SMSConfig;
	
	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {//
    	login = new LoginScreen(driver);
    	login.login(username, password);
        Adm_Dash = new Admin1_Dashboard(driver);
        Adm_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
    	Adm_Menu = new Admin_Menus(driver);
    	SMSConfig = new Admin1_SMSConfiguration(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_SMSConfiguration();
    }
    
    @Test(priority = 2)
    public void New() {
    	SMSConfig.ClickNewSMSConfig();
    	SMSConfig.ClickSMSConfigBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	SMSConfig.ClickApprovedRecordStatuscard();
    	SMSConfig.Searchrecord("Dharun");
    	SMSConfig.ClickRecord1();
    	SMSConfig.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	SMSConfig.ClickModifyButton();
    	SMSConfig.ClickSMSConfigBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	SMSConfig.ClickPaginationRight();
    	SMSConfig.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	SMSConfig.ClickPendingRecordsStatuscard();
    	SMSConfig.Searchrecord("Dharun");
    	SMSConfig.ClickRecord1();
    	SMSConfig.ClickStatus();
    	SMSConfig.ClickSMSConfigBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	SMSConfig.ClickPendingRecordsStatuscard();
    	SMSConfig.ClickPaginationRight();
    	SMSConfig.Clickandselect_Itemperpage(1);
    }

}
