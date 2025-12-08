package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;

public class Ntf_Dashboard_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf1_Dash;
	Notification_Menu Ntfm_Menu;

	
    @BeforeClass
    public void loginTo() {
    	login = new LoginScreen(driver);
    	login.login(ConfigReader.get("Buzzuser1"), ConfigReader.get("Password"));
    	Ntf1_Dash = new Ntf1_Dashboard(driver);
    	Ntf1_Dash.valid_Toast();
    }

    @BeforeMethod
    public void init() {
    	Ntfm_Menu = new Notification_Menu(driver);
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
    	Ntf1_Dash.SelectRole("Notification Manager");
    	Ntfm_Menu.MenuCount(6);
    	Ntfm_Menu.VisibilityofProfilemenu1();
	}
    


}
