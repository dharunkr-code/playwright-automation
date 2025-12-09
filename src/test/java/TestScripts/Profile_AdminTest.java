package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;
import POM_Class.Profile;

public class Profile_AdminTest extends Base{
	
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Profile profile;
	Admin1_Dashboard Adm1_Dash;
	WindowHandling Wind_Handle;
	Admin2_Dashboard Adm2_Dash;
	
	@BeforeClass
    public void loginTo() {
		login = new LoginScreen(driver);
		login.login(ConfigReader.get("Admin1"), ConfigReader.get("Password"));
		Adm1_Dash = new Admin1_Dashboard(driver);
		Adm1_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
    	Adm_Menu = new Admin_Menus(driver);
        profile = new Profile(driver);
        Wind_Handle =  new WindowHandling(driver);
    }
    
    @Test(priority = 1)
	 public void SelectRole_Verifymenus()
	{
    	Adm1_Dash.SelectRole("Administrator");
	    Adm_Menu.MenuCount(4);
	    Adm_Menu.VisibilityofProfilemenu1();
	}

    @Test(priority = 2)
    public void UserProfile() {
    	Adm_Menu.ClickProfileEditicon();
    	profile.ProfilepopupisDisplayed();
    	profile.ClickUserProfiletab();
    }
    
    @Test(priority = 3)
    public void Password() {
    	profile.ProfilepopupisDisplayed();
    	profile.ClickPasswordtab();
    	profile.ClickCloseicon();
    }
    
    @Test(priority = 4)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 5)
    public void login2() {
    	login.login(ConfigReader.get("Admin2"), ConfigReader.get("Password"));
    	Adm2_Dash = new Admin2_Dashboard(driver);
    	Adm2_Dash.valid_Toast();
    }
    
    @Test(priority = 6)
    public void SelectRole_Verifymenus2()
	{
    	Adm2_Dash.SelectRole("Administrator");
    	Adm_Menu.MenuCount(4);
    	Adm_Menu.VisibilityofProfilemenu2();
	}

    @Test(priority = 7)
    public void UserProfile2() {
    	Adm_Menu.ClickProfileEditicon();
    	profile.ProfilepopupisDisplayed();
    	profile.ClickUserProfiletab();
    }
    
    @Test(priority = 8)
    public void Password2() {
    	profile.ProfilepopupisDisplayed();
    	profile.ClickPasswordtab();
    	profile.ClickCloseicon();
    }

}
