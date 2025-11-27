package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.Admin1_Role;
import POM_Class.LoginScreen;

public class Admin_Role_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm_Dash;
	Admin1_Role Role;
	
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
        Role = new Admin1_Role(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_User_Management();
    	Adm_Menu.Click_Role();
    }
    
    @Test(priority = 2)
    public void New() {
    	Role.ClickNewRole();
    	Role.ClickRoleBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Role.ClickApprovedRecordStatuscard();
    	Role.Searchrecord("Dharun");
    	Role.ClickRecord1();
    	Role.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Role.ClickModifyButton();
    	Role.ClickRoleBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Role.ClickPaginationRight();
    	Role.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Role.ClickPendingRecordsStatuscard();
    	Role.Searchrecord("Dharun");
    	Role.ClickRecord1();
    	Role.ClickStatus();
    	Role.ClickRoleBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	Role.ClickPendingRecordsStatuscard();
    	Role.ClickPaginationRight();
    	Role.Clickandselect_Itemperpage(1);
    }
}
