package TestScripts;

import org.testng.Assert;
import org.testng.annotations.*;

import GenericUtility.Base;
import POM_Class.Campaign_Dashboard;
import POM_Class.LoginScreen;

public class Campaign_DashboardTest extends Base {

	LoginScreen login;
	Campaign_Dashboard Cdashboard;

    @BeforeClass
    public void loginTo() {
    	login = new LoginScreen(driver);
        login.login("Buzzuser3", "Password@123");
        Cdashboard = new Campaign_Dashboard(driver);
        Cdashboard.valid_Toast();
    }

    @BeforeMethod
    public void init() {
        
    }
    
    @Test(priority = 1)
    	public void CustomerEngagementGraph()
    	{
    	Cdashboard.CustomerEngagement();
    	}

   
}
