package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin1_JobControl;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_JobControl_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm_Dash;
	Admin1_JobControl JbControl;
	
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
    	JbControl = new Admin1_JobControl(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_JobControl();
    }
    
    @Test(priority = 2)
    public void JobControl() {
    	JbControl.ClickJobLog();
    	JbControl.CloseJobLogpopup();
    }

    @Test(priority = 3)
    public void Pagination2() throws Exception{
    	JbControl.ClickPaginationRight();
    	JbControl.Clickandselect_Itemperpage(1);
    }

}
