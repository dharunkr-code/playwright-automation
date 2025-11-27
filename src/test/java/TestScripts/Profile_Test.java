package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;
import POM_Class.Profile;

public class Profile_Test extends Base{
	
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Profile profile;
	Campaign1_Dashboard Cam_Dash;
	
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
        profile = new Profile(driver);
    }

    @Test(priority = 1)
    public void UserProfile() {
    	Cam_Menu.ClickProfileEditicon();
    	profile.ProfilepopupisDisplayed();
    	profile.ClickUserProfiletab();
    }
    
    @Test(priority = 2)
    public void Password() {
    	profile.ProfilepopupisDisplayed();
    	profile.ClickPasswordtab();
    	profile.ClickCloseicon();
    }

}
