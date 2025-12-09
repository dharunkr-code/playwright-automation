package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntf2_Dashboard;
import POM_Class.Profile;

public class Profile_NtfmTest extends Base{
	
	LoginScreen login;
	Notification_Menu Ntf_Menu;
	Profile profile;
	Ntf1_Dashboard Ntf_Dash;
	WindowHandling Wind_Handle;
	Ntf2_Dashboard Ntf2_Dash;
	
	@BeforeClass
    public void loginTo() {
		login = new LoginScreen(driver);
		login.login(ConfigReader.get("Buzzuser1"), ConfigReader.get("Password"));
		Ntf_Dash = new Ntf1_Dashboard(driver);
		Ntf_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
    	Ntf_Menu = new Notification_Menu(driver);
        profile = new Profile(driver);
        Wind_Handle =  new WindowHandling(driver);
    }
    
    @Test(priority = 1)
	 public void SelectRole_Verifymenus()
	{
	    Ntf_Dash.SelectRole("Notification Manager");
	    Ntf_Menu.MenuCount(7);
	    Ntf_Menu.VisibilityofProfilemenu1();
	}

    @Test(priority = 2)
    public void UserProfile() {
    	Ntf_Menu.ClickProfileEditicon();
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
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 6)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}

    @Test(priority = 7)
    public void UserProfile2() {
    	Ntf_Menu.ClickProfileEditicon();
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
