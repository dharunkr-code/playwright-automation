package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;
import POM_Class.Profile;

public class Profile_CampTest extends Base{
	
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Profile profile;
	Campaign1_Dashboard Camp1_Dash;
	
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
        profile = new Profile(driver);
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
	Camp1_Dash.SelectRole("Marketing");
	Cam_Menu.MenuCount(3);
	Cam_Menu.VisibilityofProfilemenu3();
	}

    @Test(priority = 2)
    public void UserProfile() {
    	Cam_Menu.ClickProfileEditicon();
    	profile.ProfilepopupisDisplayed();
    	profile.ClickUserProfiletab();
    }
    
    @Test(priority = 3)
    public void Password() {
    	profile.ProfilepopupisDisplayed();
    	profile.ClickPasswordtab();
    	profile.ClickCloseicon();
    }

}
