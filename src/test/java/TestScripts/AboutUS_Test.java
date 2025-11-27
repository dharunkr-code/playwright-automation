package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.AboutUS;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;

public class AboutUS_Test extends Base{
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Cam_Dash;
	AboutUS aboutus;
	
	@Parameters({"username", "password"})
	@BeforeClass
    public void loginTo(String username, String password) {
		login = new LoginScreen(driver);
		login.login(username, password);
        Cam_Dash = new Campaign1_Dashboard(driver);
        Cam_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
        Cam_Menu = new Campaign_Menus(driver);
        aboutus = new AboutUS(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Cam_Menu.Click_aboutus();
    }
    
    @Test(priority = 2)
    public void Aboutuspopup() {
    	aboutus.AboutusPOPUPisdisplayed();
    	aboutus.AboutusPOPUPTextisdisplayed();
    	aboutus.CloseAboutusPOPUP();
    }
}
