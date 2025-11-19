package TestScripts;

import org.testng.Assert;
import org.testng.annotations.*;

import GenericUtility.Base;
import POM_Class.LoginScreen;

public class LoginScreenTest extends Base {

	LoginScreen login;

    @BeforeMethod
    public void init() {
        login = new LoginScreen(driver);
    }

    @Test(priority = 1)
    public void ValidLogin() {
    	login.login("Buzzuser3", "Password@123");
    	
    }
    
    @Test(priority = 2)
    public void InvalidLogin() {
        login.enterUsername("wrong");
        login.enterPassword("wrong");
        login.clickLogin();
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
