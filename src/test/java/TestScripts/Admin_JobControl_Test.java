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
import POM_Class.Admin1_JobControl;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin2_JobControl;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_JobControl_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm1_Dash;
	Admin1_JobControl JbControl1;
	Admin2_JobControl JbControl2;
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
    	JbControl1 = new Admin1_JobControl(driver);
    	JbControl2 = new Admin2_JobControl(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_JobControl();
    }
    
    @Test(priority = 2)
    public void JobControl() {
    	JbControl1.ClickJobLog();
    	JbControl1.CloseJobLogpopup();
    }

    @Test(priority = 3)
    public void Pagination1() throws Exception{
    	JbControl1.ClickPaginationRight();
    	JbControl1.Clickandselect_Itemperpage(1);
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
    public void Navigation2() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_JobControl();
    }
    
    @Test(priority = 7)
    public void JobControl2() {
    	JbControl2.ClickJobLog();
    	JbControl2.CloseJobLogpopup();
    }

    @Test(priority = 8)
    public void Pagination2() throws Exception{
    	JbControl2.ClickPaginationRight();
    	JbControl2.Clickandselect_Itemperpage(1);
    }

}
