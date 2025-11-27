package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_Dashboard_Test extends Base {
	LoginScreen login;
	Admin1_Dashboard Adashboard;
	Admin_Menus AMenu;

	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {//
    	login = new LoginScreen(driver);
    	login.login(username, password);
        Adashboard = new Admin1_Dashboard(driver);
        Adashboard.valid_Toast();
    }

    @BeforeMethod
    public void init() {
    	AMenu = new Admin_Menus(driver);
    }
    
    @Test(priority = 1)
    public void ClickUser()
    {
    	//AMenu.Click_Dashboard();
    	Adashboard.ClickUser();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 2)
    public void ClickJobStatus()
    {
    	Adashboard.ClickJobStatus();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 3)
    public void ClickRoles()
    {
    	Adashboard.ClickRoles();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 4)
    public void ClickEmailConfiguration()
    {
    	Adashboard.ClickEmailConfiguration();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 5)
    public void ClickSMSConfiguration()
    {
    	Adashboard.ClickSMSConfiguration();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 6)
    public void ClickSecurityParameter()
    {
    	Adashboard.ClickSecurityParameter();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 7)
    public void ClickJobControl()
    {
    	Adashboard.ClickJobControl();
    	AMenu.Click_Dashboard();
    }
    
    @Test(priority = 8)
    public void ClickAppProperties()
    {
    	Adashboard.ClickAppproperties();
    	AMenu.Click_Dashboard();
    }
    

}
