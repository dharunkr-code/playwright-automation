package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.Common_Methods;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin1_EmailConfiguration;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin2_EmailConfiguration;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_EmailConfiguration_Test extends Base{
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm_Dash;
	Admin1_EmailConfiguration EmailConfig1;
	Admin2_EmailConfiguration EmailConfig2;
	WindowHandling Wind_Handle;
	Admin2_Dashboard Adm2_Dash;
	Common_Methods com_Meth;
	
	//@Parameters({"EmailConfigname", "password"})
	@BeforeClass
    public void loginTo() { //String EmailConfigname, String password
		login = new LoginScreen(driver);
        login.login("ADMIN1", "Password@123");
        Adm_Dash = new Admin1_Dashboard(driver);
        Adm_Dash.valid_Toast();
        Wind_Handle =  new WindowHandling(driver);
    }

    @BeforeMethod
    public void init() {
    	Adm_Menu = new Admin_Menus(driver);
    	EmailConfig1 = new Admin1_EmailConfiguration(driver);
    	EmailConfig2 = new Admin2_EmailConfiguration(driver);
    	com_Meth = new Common_Methods(driver);
    }

    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
    	Adm_Dash.SelectRole("Administrator");
    	Adm_Menu.MenuCount(4);
    	Adm_Menu.VisibilityofProfilemenu1();
	}
    
    @Test(priority = 2)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_EmailConfiguration();
    }
    
    @Test(priority = 3)
    public void New() {
    	EmailConfig1.ClickNewConfig();
    	EmailConfig1.NewEmailCinfigDetails();
    	com_Meth.ClickSubmit("YesConfirmButton");
    	com_Meth.ValidateSuccessToast(" Success ", "New email config. has been created");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	EmailConfig1.ClickApprovedRecordStatuscard();
    	EmailConfig1.Searchrecord("Dharun");
    	EmailConfig1.ClickRecord1();
    	EmailConfig1.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	EmailConfig1.ClickModifyButton();
    	EmailConfig1.ClickEmailConfigBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	EmailConfig1.ClickPaginationRight();
    	EmailConfig1.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	EmailConfig1.ClickPendingRecordsStatuscard();
    	EmailConfig1.Searchrecord("Dharun");
    	EmailConfig1.ClickRecord1();
    	EmailConfig1.ClickStatus();
    	EmailConfig1.ClickEmailConfigBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	EmailConfig1.ClickPendingRecordsStatuscard();
    	EmailConfig1.ClickPaginationRight();
    	EmailConfig1.Clickandselect_Itemperpage(1);
    }
    
    @Test(priority = 9)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);	
    }
    
    @Test(priority = 10)
    public void login2() {
    	login.login(ConfigReader.get("Admin2"), ConfigReader.get("Password"));
        Adm2_Dash = new Admin2_Dashboard(driver);
        Adm2_Dash.valid_Toast();
    }
    
    @Test(priority = 11)
    public void SelectRole_Verifymenus2()
	{
    	Adm2_Dash.SelectRole("Administrator");
    	Adm_Menu.MenuCount(4);
    	Adm_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 12)
    public void Navigation2() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_EmailConfiguration();
    }
    
    @Test(priority = 13)
    public void New2() {
    	EmailConfig2.ClickNewConfig();
    	EmailConfig2.ClickEmailConfigBreadgrums();
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	EmailConfig2.ClickApprovedRecordStatuscard();
    	EmailConfig2.Searchrecord("Dharun");
    	EmailConfig2.ClickRecord1();
    	EmailConfig2.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	EmailConfig2.ClickModifyButton();
    	EmailConfig2.ClickEmailConfigBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	EmailConfig2.ClickPaginationRight();
    	EmailConfig2.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	EmailConfig2.ClickPendingRecordsStatuscard();
    	EmailConfig2.Searchrecord("Dharun");
    	EmailConfig2.ClickRecord1();
    	EmailConfig2.ClickStatus();
//Reject
    	
        try {
            if (EmailConfig2.PassReject().isDisplayed()) {
            	EmailConfig2.ClickRejectButton();
            	EmailConfig2.VerifyApproveStatusButtonReject();
            	EmailConfig2.VerifyRejectToast();
            	EmailConfig2.ClickPendingRecordsStatuscard();
            	EmailConfig2.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (EmailConfig2.PassApprove().isDisplayed()) {
            	EmailConfig2.ClickApproveButton();
            	EmailConfig2.VerifyApproveStatusButtonApprove();
            	EmailConfig2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }   
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	EmailConfig2.ClickPendingRecordsStatuscard();
    	EmailConfig2.ClickPaginationRight();
    	EmailConfig2.Clickandselect_Itemperpage(1);
    }

}
