package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.AboutUS;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntf2_Dashboard;

public class AboutUS_AdminTest extends Base{
	LoginScreen login;
	Admin_Menus Admin_Menu;
	Ntf1_Dashboard Ntf1_Dash;
	AboutUS aboutus;
	Ntf2_Dashboard Ntf2_Dash;
	WindowHandling Wind_Handle;
	
	@BeforeClass
    public void loginTo() {
		login = new LoginScreen(driver);
		login.login(ConfigReader.get("Admin1"), ConfigReader.get("Password"));
		Ntf1_Dash = new Ntf1_Dashboard(driver);
		Ntf1_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
    	Admin_Menu = new Admin_Menus(driver);
        aboutus = new AboutUS(driver);
        Wind_Handle = new WindowHandling(driver);
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
    	Ntf1_Dash.SelectRole("Administrator");
    	Admin_Menu.MenuCount(4);
    	Admin_Menu.VisibilityofProfilemenu1();
	}
    
    @Test(priority = 2)
    public void Navigation() {
    	Admin_Menu.Click_aboutus();
    }
    
    @Test(priority = 3)
    public void Aboutuspopup() {
    	aboutus.AboutusPOPUPisdisplayed();
    	aboutus.AboutusPOPUPTextisdisplayed();
    	aboutus.CloseAboutusPOPUP();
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
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 6)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Administrator");
    	Admin_Menu.MenuCount(4);
    	Admin_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 7)
    public void Navigation2() {
    	Admin_Menu.Click_aboutus();
    }
    
    @Test(priority = 8)
    public void Aboutuspopup2() {
    	aboutus.AboutusPOPUPisdisplayed();
    	aboutus.AboutusPOPUPTextisdisplayed();
    	aboutus.CloseAboutusPOPUP();
    }
}
