package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.Campaign2_Dashboard;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntf2_Dashboard;


public class Ntf_Dashboard_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf1_Dash;
	Notification_Menu Ntfm_Menu;
	WindowHandling Wind_Handle;
	Ntf2_Dashboard Ntf2_Dash;
	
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
    	Wind_Handle =  new WindowHandling(driver);
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
    	Ntf1_Dash.SelectRole("Notification Manager");
    	Ntfm_Menu.MenuCount(7);
    	Ntfm_Menu.VisibilityofProfilemenu1();
	}
    
    @Test(priority = 2)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 3)
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 4)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntfm_Menu.MenuCount(7);
    	Ntfm_Menu.VisibilityofProfilemenu2();
	}
    


}
