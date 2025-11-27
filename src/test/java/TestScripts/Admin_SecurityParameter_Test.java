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
import POM_Class.Admin1_SecurityParameter;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin2_SecurityParameter;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_SecurityParameter_Test extends Base{
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm1_Dash;
	Admin1_SecurityParameter SP1;
	Admin2_SecurityParameter SP2;
	WindowHandling Wind_Handle;
	Admin2_Dashboard Adm2_Dash;
	
	@BeforeClass
    public void loginTo() {
    	login = new LoginScreen(driver);
    	login.login(ConfigReader.get("Admin1"), ConfigReader.get("Password"));
        Adm1_Dash = new Admin1_Dashboard(driver);
        Adm1_Dash.valid_Toast();
        Wind_Handle =  new WindowHandling(driver);
    }

    @BeforeMethod
    public void init() {
    	Adm_Menu = new Admin_Menus(driver);
        SP1 = new Admin1_SecurityParameter(driver);
        SP2 = new Admin2_SecurityParameter(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_SecurityParameter();
    }
    
    @Test(priority = 2)
    public void Status() {
    	SP1.ClickStatus();
    }
    
    @Test(priority = 3)
    public void Modify() {
    	SP1.ClickModifyButton();
    	SP1.ClickSPBreadgrums();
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
        Adm2_Dash = new Admin2_Dashboard(driver);
        Adm2_Dash.valid_Toast();
    }
    
    @Test(priority = 6)
    public void Navigatio2n() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_SecurityParameter();
    }
    
    @Test(priority = 7)
    public void Status2() {
    	SP2.ClickStatus();
    }
    
    @Test(priority = 8)
    public void AppRej() {
//Reject
    	
        try {
            if (SP2.PassReject().isDisplayed()) {
            	SP2.ClickRejectButton();
            	SP2.VerifyApproveStatusButtonReject();
            	SP2.VerifyRejectToast();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (SP2.PassApprove().isDisplayed()) {
            	SP2.ClickApproveButton();
            	SP2.VerifyApproveStatusButtonApprove();
            	SP2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }    	 
    }
    
    

}
