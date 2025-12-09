package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.AboutUS;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign2_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;

public class AboutUS_CampaignTest extends Base{
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Camp1_Dash;
	AboutUS aboutus;
	Campaign2_Dashboard Camp2_Dash;
	WindowHandling Wind_Handle;
	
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
        Wind_Handle =  new WindowHandling(driver);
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
    
    @Test(priority = 4)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 5)
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser4"), ConfigReader.get("Password"));
    	Camp2_Dash = new Campaign2_Dashboard(driver);
    	Camp2_Dash.valid_Toast();
    }
    
    @Test(priority = 6)
    public void SelectRole_Verifymenus2()
	{
	Camp1_Dash.SelectRole("Marketing");
	Cam_Menu.MenuCount(3);
	Cam_Menu.VisibilityofProfilemenu4();
	}
    
    @Test(priority = 7)
    public void Navigation2() {
    	Cam_Menu.Click_aboutus();
    }
    
    @Test(priority = 8)
    public void Aboutuspopup2() {
    	aboutus.AboutusPOPUPisdisplayed();
    	aboutus.AboutusPOPUPTextisdisplayed();
    	aboutus.CloseAboutusPOPUP();
    }
}
