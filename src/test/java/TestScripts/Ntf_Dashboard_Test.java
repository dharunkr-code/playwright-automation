package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Ntf1_Dashboard;

public class Ntf_Dashboard_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;

	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {
    	login = new LoginScreen(driver);
    	login.login(username, password);
    	Ntf_Dash = new Ntf1_Dashboard(driver);
    	Ntf_Dash.valid_Toast();
    }

    @BeforeMethod
    public void init() {
        
    }
    


}
