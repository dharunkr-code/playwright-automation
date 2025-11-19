package TestScripts;

import org.testng.Assert;
import org.testng.annotations.*;

import GenericUtility.Base;
import POM_Class.Campaign_Dashboard;
import POM_Class.LoginScreen;

public class Campaign_DashboardTest extends Base {

	LoginScreen login = new LoginScreen(driver);
	Campaign_Dashboard Cdashboard;

    @BeforeClass
    public void loginTo() {
        login.login("Buzzuser3", "Password@123");
    }

    @BeforeMethod
    public void init() {
        Cdashboard = new Campaign_Dashboard(driver);
    }
    
    @Test(priority = 1)
    	public void Validation()
    	{
    		Cdashboard.Validation();
    	}

   
}
