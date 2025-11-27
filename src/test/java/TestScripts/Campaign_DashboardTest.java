package TestScripts;

import org.testng.Assert;
import org.testng.annotations.*;

import GenericUtility.Base;
import POM_Class.Campaign1_Dashboard;
import POM_Class.LoginScreen;

public class Campaign_DashboardTest extends Base {

	LoginScreen login;
	Campaign1_Dashboard Cdashboard;

	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {
    	login = new LoginScreen(driver);
    	login.login(username, password);
        Cdashboard = new Campaign1_Dashboard(driver);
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
