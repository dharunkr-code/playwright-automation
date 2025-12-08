package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import POM_Class.AboutUS;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;

public class AboutUS_CampaignTest extends Base{
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Camp1_Dash;
	AboutUS aboutus;
	
	@BeforeClass
    public void loginTo() {
		login = new LoginScreen(driver);
		login.login(ConfigReader.get("Buzzuser3"), ConfigReader.get("Password"));
		Camp1_Dash = new Campaign1_Dashboard(driver);
		Camp1_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
        Cam_Menu = new Campaign_Menus(driver);
        aboutus = new AboutUS(driver);
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
	Camp1_Dash.SelectRole("Marketing");
	Cam_Menu.MenuCount(3);
	Cam_Menu.VisibilityofProfilemenu3();
	}
    
    @Test(priority = 2)
    public void Navigation() {
    	Cam_Menu.Click_aboutus();
    }
    
    @Test(priority = 3)
    public void Aboutuspopup() {
    	aboutus.AboutusPOPUPisdisplayed();
    	aboutus.AboutusPOPUPTextisdisplayed();
    	aboutus.CloseAboutusPOPUP();
    }
}
