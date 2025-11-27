package TestScripts;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;

public class LoginScreenTest extends Base {

	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Cam_Dash;

    @BeforeMethod
    public void init() {
        login = new LoginScreen(driver);
        Cam_Menu = new Campaign_Menus(driver);
        Cam_Dash = new Campaign1_Dashboard(driver);
    }
    
    @Test(priority = 1)
    public void CarisailScreen() {
    	login.ClickCarisail();
    }

    @Parameters({"username", "password"})
    @Test(priority = 2)
    public void ValidLogin(String username, String password) {
    	login.login(username, password);
    	Cam_Dash.valid_Toast();
    	Cam_Menu.ClickonSignout();
    	login.LogOut_Toast();
    }
    
    @Test(priority = 3)
    public void InvalidLogin() {
        login.login("Wrong", "Wrong");
        login.invalid_Toast();
    }

//    @Test(priority = 3)
//    public void testForgotPasswordPopup() throws InterruptedException {
//        login.clickForgotPassword();
//        Assert.assertTrue(login.isForgotPopupVisible());
//        login.enterForgotDetails("A","B");
//        login.submitForgot();
//        Assert.assertTrue(login.isForgotErrorDisplayed());
//        login.cancelForgot();
//    }
}
