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
import POM_Class.Admin1_WhatsAppConfiguration;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin2_WhatsAppConfiguration;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_WhatsAppConfiguration_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm1_Dash;
	Admin1_WhatsAppConfiguration WhatsConfig1;
	WindowHandling Wind_Handle;
	Admin2_Dashboard Adm2_Dash;
	Admin2_WhatsAppConfiguration WhatsConfig2;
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
    	WhatsConfig1 = new Admin1_WhatsAppConfiguration(driver);
    	WhatsConfig2 = new Admin2_WhatsAppConfiguration(driver);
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
    	Adm_Menu.Click_WhatsappConfiguration();
    }
    
    @Test(priority = 3)
    public void New() {
    	WhatsConfig1.ClickNewEmailConfig();
    	WhatsConfig1.NewEmailConfigDetails();
    	com_Meth.ClickSubmit("YesConfirmButton");
    	com_Meth.ValidateSuccessToast(" Success ", "Config. Created");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	WhatsConfig1.ClickApprovedRecordStatuscard();
    	WhatsConfig1.Searchrecord("Dharun");
    	WhatsConfig1.ClickRecord1();
    	WhatsConfig1.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	WhatsConfig1.ClickModifyButton();
    	WhatsConfig1.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	WhatsConfig1.ClickPaginationRight();
    	WhatsConfig1.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	WhatsConfig1.ClickPendingRecordsStatuscard();
    	WhatsConfig1.Searchrecord("Dharun");
    	WhatsConfig1.ClickRecord1();
    	WhatsConfig1.ClickStatus();
    	WhatsConfig1.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	WhatsConfig1.ClickPendingRecordsStatuscard();
    	WhatsConfig1.ClickPaginationRight();
    	WhatsConfig1.Clickandselect_Itemperpage(1);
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
    	Adm_Menu.Click_WhatsappConfiguration();
    }
    
    @Test(priority = 13)
    public void New2() {
    	WhatsConfig2.ClickNewEmailConfig();
    	WhatsConfig2.NewEmailConfigDetails();
    	com_Meth.Clickcancelbutton("YesConfirmButton", "/whatsapp-configuration/list", "whatsapp-configuration");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	WhatsConfig2.ClickApprovedRecordStatuscard();
    	WhatsConfig2.Searchrecord("Dharun");
    	WhatsConfig2.ClickRecord1();
    	WhatsConfig2.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	WhatsConfig2.ClickModifyButton();
    	WhatsConfig2.ClickWhatsAppConfigurationBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	WhatsConfig2.ClickPaginationRight();
    	WhatsConfig2.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pendin15() {
    	WhatsConfig2.ClickPendingRecordsStatuscard();
    	WhatsConfig2.Searchrecord("Dharun");
    	WhatsConfig2.ClickRecord1();
    	WhatsConfig2.ClickStatus();
//Reject
    	
        try {
            if (WhatsConfig2.PassReject().isDisplayed()) {
            	WhatsConfig2.ClickRejectButton();
            	WhatsConfig2.VerifyApproveStatusButtonReject();
            	WhatsConfig2.VerifyRejectToast();
            	WhatsConfig2.ClickPendingRecordsStatuscard();
            	WhatsConfig2.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (WhatsConfig2.PassApprove().isDisplayed()) {
            	WhatsConfig2.ClickApproveButton();
            	WhatsConfig2.VerifyApproveStatusButtonApprove();
            	WhatsConfig2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }    	    
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	WhatsConfig2.ClickPendingRecordsStatuscard();
    	WhatsConfig2.ClickPaginationRight();
    	WhatsConfig2.Clickandselect_Itemperpage(1);
    }

}
