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
import POM_Class.Admin1_SMSConfiguration;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin2_SMSConfiguration;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_SMSConfig_Test extends Base{
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm1_Dash;
	Admin1_SMSConfiguration SMSConfig1;
	WindowHandling Wind_Handle;
	Admin2_SMSConfiguration SMSConfig2;
	Admin2_Dashboard Adm2_Dash;
	Common_Methods com_Meth;
	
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
    	SMSConfig1 = new Admin1_SMSConfiguration(driver);
    	SMSConfig2 = new Admin2_SMSConfiguration(driver);
    	com_Meth = new Common_Methods(driver);
    }

    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
    	Adm1_Dash.SelectRole("Administrator");
    	Adm_Menu.MenuCount(4);
    	Adm_Menu.VisibilityofProfilemenu1();
	}
    
    @Test(priority = 2)
    public void Navigation() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_SMSConfiguration();
    }
    
    @Test(priority = 3)
    public void New() {
    	SMSConfig1.ClickNewSMSConfig();
    	SMSConfig1.NewSMSConfigDetails();
    	com_Meth.ClickSubmit("YesConfirmButton");
    	com_Meth.ValidateSuccessToast(" Success ", "New SMS config. has been created");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	SMSConfig1.ClickApprovedRecordStatuscard();
    	SMSConfig1.Searchrecord("Dharun");
    	SMSConfig1.ClickRecord1();
    	SMSConfig1.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	SMSConfig1.ClickModifyButton();
    	SMSConfig1.ClickSMSConfigBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	SMSConfig1.ClickPaginationRight();
    	SMSConfig1.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	SMSConfig1.ClickPendingRecordsStatuscard();
    	SMSConfig1.Searchrecord("Dharun");
    	SMSConfig1.ClickRecord1();
    	SMSConfig1.ClickStatus();
    	SMSConfig1.ClickSMSConfigBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	SMSConfig1.ClickPendingRecordsStatuscard();
    	SMSConfig1.ClickPaginationRight();
    	SMSConfig1.Clickandselect_Itemperpage(1);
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
    	Adm1_Dash.SelectRole("Administrator");
    	Adm_Menu.MenuCount(4);
    	Adm_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 12)
    public void Navigation2() {
    	Adm_Menu.Click_AppConfiguration();
    	Adm_Menu.Click_SMSConfiguration();
    }
    
    @Test(priority = 13)
    public void New2() {
    	SMSConfig2.ClickNewSMSConfig();
    	SMSConfig2.NewSMSConfigDetails();
    	com_Meth.Clickcancelbutton("YesConfirmButton", "/sms-configuration/list", "sms-configuration");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	SMSConfig2.ClickApprovedRecordStatuscard();
    	SMSConfig2.Searchrecord("Dharun");
    	SMSConfig2.ClickRecord1();
    	SMSConfig2.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	SMSConfig2.ClickModifyButton();
    	SMSConfig2.ClickSMSConfigBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	SMSConfig2.ClickPaginationRight();
    	SMSConfig2.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	SMSConfig2.ClickPendingRecordsStatuscard();
    	SMSConfig2.Searchrecord("Dharun");
    	SMSConfig2.ClickRecord1();
    	SMSConfig2.ClickStatus();
//Reject
    	
        try {
            if (SMSConfig2.PassReject().isDisplayed()) {
            	SMSConfig2.ClickRejectButton();
            	SMSConfig2.VerifyApproveStatusButtonReject();
            	SMSConfig2.VerifyRejectToast();
            	SMSConfig2.ClickPendingRecordsStatuscard();
            	SMSConfig2.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (SMSConfig2.PassApprove().isDisplayed()) {
            	SMSConfig2.ClickApproveButton();
            	SMSConfig2.VerifyApproveStatusButtonApprove();
            	SMSConfig2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }    
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	SMSConfig2.ClickPendingRecordsStatuscard();
    	SMSConfig2.ClickPaginationRight();
    	SMSConfig2.Clickandselect_Itemperpage(1);
    }

}
