package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Admin1_AppProperties;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_AppProperties_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm_Dash;
	Admin1_AppProperties AppProperties;
	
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
    	AppProperties = new Admin1_AppProperties(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_AppProperties();
    }
    
    @Test(priority = 2)
    public void New() {
    	AppProperties.ClickNewProperties();
    	AppProperties.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	AppProperties.ClickApprovedRecordStatuscard();
    	AppProperties.Searchrecord("Dharun");
    	AppProperties.ClickRecord1();
    	AppProperties.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	AppProperties.ClickModifyButton();
    	AppProperties.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	AppProperties.ClickPaginationRight();
    	AppProperties.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	AppProperties.ClickPendingRecordsStatuscard();
    	AppProperties.Searchrecord("Dharun");
    	AppProperties.ClickRecord1();
    	AppProperties.ClickStatus();
    	AppProperties.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	AppProperties.ClickPendingRecordsStatuscard();
    	AppProperties.ClickPaginationRight();
    	AppProperties.Clickandselect_Itemperpage(1);
    }

}
