package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_Dashboard_Test extends Base {
	LoginScreen login;
	Admin1_Dashboard Adm1_Dash;
	Admin_Menus AMenu;
	WindowHandling Wind_Handle;
	Admin2_Dashboard Adm2_Dash;

    @BeforeClass
    public void loginTo() {//
    	login = new LoginScreen(driver);
    	login.login(ConfigReader.get("Admin1"), ConfigReader.get("Password"));
    	Adm1_Dash = new Admin1_Dashboard(driver);
    	Adm1_Dash.valid_Toast();
        Wind_Handle =  new WindowHandling(driver);
    }

    @BeforeMethod
    public void init() {
    	AMenu = new Admin_Menus(driver);
    }
    
    @Test(priority = 1)
    public void ClickUser()
    {
    	//AMenu.Click_Dashboard();
    	Adm1_Dash.ClickUser();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 2)
    public void ClickJobStatus()
    {
    	Adm1_Dash.ClickJobStatus();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 3)
    public void ClickRoles()
    {
    	Adm1_Dash.ClickRoles();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 4)
    public void ClickEmailConfiguration()
    {
    	Adm1_Dash.ClickEmailConfiguration();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 5)
    public void ClickSMSConfiguration()
    {
    	Adm1_Dash.ClickSMSConfiguration();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 6)
    public void ClickSecurityParameter()
    {
    	Adm1_Dash.ClickSecurityParameter();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 7)
    public void ClickJobControl()
    {
    	Adm1_Dash.ClickJobControl();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 8)
    public void ClickAppProperties()
    {
    	Adm1_Dash.ClickAppproperties();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 9)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 10)
    public void login2() {
    	login.login(ConfigReader.get("Admin2"), ConfigReader.get("Password"));
        Adm2_Dash = new Admin2_Dashboard(driver);
        Adm2_Dash.valid_Toast();
    }
    
    @Test(priority = 11)
    public void ClickUser2()
    {
    	//AMenu.Click_Dashboard();
    	Adm2_Dash.ClickUser();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 12)
    public void ClickJobStatus2()
    {
    	Adm2_Dash.ClickJobStatus();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 13)
    public void ClickRoles2()
    {
    	Adm2_Dash.ClickRoles();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 14)
    public void ClickEmailConfiguration2()
    {
    	Adm2_Dash.ClickEmailConfiguration();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 15)
    public void ClickSMSConfiguration2()
    {
    	Adm2_Dash.ClickSMSConfiguration();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 16)
    public void ClickSecurityParameter2()
    {
    	Adm2_Dash.ClickSecurityParameter();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 17)
    public void ClickJobControl2()
    {
    	Adm2_Dash.ClickJobControl();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 18)
    public void ClickAppProperties2()
    {
    	Adm2_Dash.ClickAppproperties();
    	AMenu.Click_Dashboard();
    }

}
