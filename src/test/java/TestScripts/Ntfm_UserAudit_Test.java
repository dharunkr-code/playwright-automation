package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntf2_Dashboard;
import POM_Class.Ntfm1_UserAudit;
import POM_Class.Ntfm2_UserAudit;

public class Ntfm_UserAudit_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf1_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_UserAudit Ntf_UsAudit;
	Ntf2_Dashboard Ntf2_Dash;
	WindowHandling Wind_Handle;
	Ntfm2_UserAudit Ntf2_UsAudit;

    @BeforeClass
    public void loginTo() {
    	login = new LoginScreen(driver);
    	login.login(ConfigReader.get("Buzzuser1"), ConfigReader.get("Password"));
    	Ntf1_Dash = new Ntf1_Dashboard(driver);
    	Ntf1_Dash.valid_Toast();
    	
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntf_UsAudit = new Ntfm1_UserAudit(driver);
		Ntf2_UsAudit = new Ntfm2_UserAudit(driver);
		Wind_Handle =  new WindowHandling(driver);
    }
    
	@Test(priority = 1)
    public void SelectRole_Verifymenus1()
	{
		Ntf1_Dash.SelectRole("Notification Manager");
		Ntf_Menu.MenuCount(7);
		Ntf_Menu.VisibilityofProfilemenu1();
	}
	
	@Test(priority = 2)
    public void Navigation() {
    	Ntf_Menu.Click_Reports();
    	Ntf_Menu.Click_UserAudit();
    }
	
    @Test(priority = 3)
    public void Pagination() throws Exception{
    	Ntf_UsAudit.ClickPaginationRight();
    	Ntf_UsAudit.Clickandselect_Itemperpage(1);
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
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 6)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 7)
    public void Navigation2() {
    	Ntf_Menu.Click_Reports();
    	Ntf_Menu.Click_UserAudit();
    }
	
    @Test(priority = 8)
    public void Pagination2() throws Exception{
    	Ntf2_UsAudit.ClickPaginationRight();
    	Ntf2_UsAudit.Clickandselect_Itemperpage(1);
    }
}
