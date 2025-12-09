package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.Common_Methods;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.Admin1_AppProperties;
import POM_Class.Admin1_Dashboard;
import POM_Class.Admin2_AppProperties;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_AppProperties_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm1_Dash;
	Admin1_AppProperties AppProperties1;
	WindowHandling Wind_Handle;
	Admin2_Dashboard Adm2_Dash;
	Admin2_AppProperties AppProperties2;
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
    	AppProperties1 = new Admin1_AppProperties(driver);
    	AppProperties2 = new Admin2_AppProperties(driver);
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
    	Adm_Menu.Click_AppProperties();
    }
    
    @Test(priority = 3)
    public void New() {
    	AppProperties1.ClickNewProperties();
    	AppProperties1.NewPropertiesDetails();
    	com_Meth.ClickSubmit("YesConfirmButton");
    	com_Meth.ValidateSuccessToast(" Success ", "Group Created");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	AppProperties1.ClickApprovedRecordStatuscard();
    	AppProperties1.Searchrecord("Dharun");
    	AppProperties1.ClickRecord1();
    	AppProperties1.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	AppProperties1.ClickModifyButton();
    	AppProperties1.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	AppProperties1.ClickPaginationRight();
    	AppProperties1.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	AppProperties1.ClickPendingRecordsStatuscard();
    	AppProperties1.Searchrecord("Dharun");
    	AppProperties1.ClickRecord1();
    	AppProperties1.ClickStatus();
    	AppProperties1.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	AppProperties1.ClickPendingRecordsStatuscard();
    	AppProperties1.ClickPaginationRight();
    	AppProperties1.Clickandselect_Itemperpage(1);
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
    	Adm_Menu.Click_AppProperties();
    }
    
    @Test(priority = 13)
    public void New2() {
    	AppProperties2.ClickNewProperties();
    	AppProperties2.NewPropertiesDetails();
    	com_Meth.Clickcancelbutton("YesConfirmButton", "/app-properties/list", "app-properties");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	AppProperties2.ClickApprovedRecordStatuscard();
    	AppProperties2.Searchrecord("Dharun");
    	AppProperties2.ClickRecord1();
    	AppProperties2.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	AppProperties2.ClickModifyButton();
    	AppProperties2.ClickAppPropertiesBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	AppProperties2.ClickPaginationRight();
    	AppProperties2.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pendin15() {
    	AppProperties2.ClickPendingRecordsStatuscard();
    	AppProperties2.Searchrecord("Dharun");
    	AppProperties2.ClickRecord1();
    	AppProperties2.ClickStatus();
//Reject
    	
        try {
            if (AppProperties2.PassReject().isDisplayed()) {
            	AppProperties2.ClickRejectButton();
            	AppProperties2.VerifyApproveStatusButtonReject();
            	AppProperties2.VerifyRejectToast();
            	AppProperties2.ClickPendingRecordsStatuscard();
            	AppProperties2.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (AppProperties2.PassApprove().isDisplayed()) {
            	AppProperties2.ClickApproveButton();
            	AppProperties2.VerifyApproveStatusButtonApprove();
            	AppProperties2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }    	    
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	AppProperties2.ClickPendingRecordsStatuscard();
    	AppProperties2.ClickPaginationRight();
    	AppProperties2.Clickandselect_Itemperpage(1);
    }

}
