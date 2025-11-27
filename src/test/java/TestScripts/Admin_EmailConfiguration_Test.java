package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin1_EmailConfiguration;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_EmailConfiguration_Test extends Base{
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm_Dash;
	Admin1_EmailConfiguration EmailConfig;
	
	//@Parameters({"EmailConfigname", "password"})
	@BeforeClass
    public void loginTo() { //String EmailConfigname, String password
		login = new LoginScreen(driver);
        login.login("ADMIN1", "Password@123");
        Adm_Dash = new Admin1_Dashboard(driver);
        Adm_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
    	Adm_Menu = new Admin_Menus(driver);
    	EmailConfig = new Admin1_EmailConfiguration(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_EmailConfiguration();
    }
    
    @Test(priority = 2)
    public void New() {
    	EmailConfig.ClickNewConfig();
    	EmailConfig.ClickEmailConfigBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	EmailConfig.ClickApprovedRecordStatuscard();
    	EmailConfig.Searchrecord("Dharun");
    	EmailConfig.ClickRecord1();
    	EmailConfig.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	EmailConfig.ClickModifyButton();
    	EmailConfig.ClickEmailConfigBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	EmailConfig.ClickPaginationRight();
    	EmailConfig.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	EmailConfig.ClickPendingRecordsStatuscard();
    	EmailConfig.Searchrecord("Dharun");
    	EmailConfig.ClickRecord1();
    	EmailConfig.ClickStatus();
    	EmailConfig.ClickEmailConfigBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	EmailConfig.ClickPendingRecordsStatuscard();
    	EmailConfig.ClickPaginationRight();
    	EmailConfig.Clickandselect_Itemperpage(1);
    }

}
