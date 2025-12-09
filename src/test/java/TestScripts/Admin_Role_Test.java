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
import POM_Class.Admin1_Role;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin2_Role;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_Role_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm1_Dash;
	Admin1_Role Role1;
	Admin2_Role Role2;
	WindowHandling Wind_Handle;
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
        Role1 = new Admin1_Role(driver);
        Role2 = new Admin2_Role(driver);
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
    	Adm_Menu.Click_User_Management();
    	Adm_Menu.Click_Role();
    }
    
    @Test(priority = 3)
    public void New() {
    	Role1.ClickNewRole();
    	Role1.NewRoleDetails();
    	com_Meth.ClickSubmit("YesConfirmButton");
    	com_Meth.ValidateSuccessToast(" Success ", "Role Created");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	Role1.ClickApprovedRecordStatuscard();
    	Role1.Searchrecord("Dharun");
    	Role1.ClickRecord1();
    	Role1.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	Role1.ClickModifyButton();
    	Role1.ClickRoleBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	Role1.ClickPaginationRight();
    	Role1.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	Role1.ClickPendingRecordsStatuscard();
    	Role1.Searchrecord("Dharun");
    	Role1.ClickRecord1();
    	Role1.ClickStatus();
    	Role1.ClickRoleBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	Role1.ClickPendingRecordsStatuscard();
    	Role1.ClickPaginationRight();
    	Role1.Clickandselect_Itemperpage(1);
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
    	Adm_Menu.Click_User_Management();
    	Adm_Menu.Click_Role();
    }
    
    @Test(priority = 13)
    public void New2() {
    	Role2.ClickNewRole();
    	Role2.NewRoleDetails();
    	com_Meth.Clickcancelbutton("YesConfirmButton", "/user-management/role/list", "user-management");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	Role2.ClickApprovedRecordStatuscard();
    	Role2.Searchrecord("Dharun");
    	Role2.ClickRecord1();
    	Role2.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	Role2.ClickModifyButton();
    	Role2.ClickRoleBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	Role2.ClickPaginationRight();
    	Role2.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	Role2.ClickPendingRecordsStatuscard();
    	Role2.Searchrecord("Dharun");
    	Role2.ClickRecord1();
    	Role2.ClickStatus();
//Reject
    	
        try {
            if (Role2.PassReject().isDisplayed()) {
            	Role2.ClickRejectButton();
            	Role2.VerifyApproveStatusButtonReject();
            	Role2.VerifyRejectToast();
            	Role2.ClickPendingRecordsStatuscard();
            	Role2.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Role2.PassApprove().isDisplayed()) {
            	Role2.ClickApproveButton();
            	Role2.VerifyApproveStatusButtonApprove();
            	Role2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	Adm_Menu.Click_Role();
    	Role2.ClickPendingRecordsStatuscard();
    	Adm_Menu.Click_Role();
    	Role2.ClickPaginationRight();
    	Role2.Clickandselect_Itemperpage(1);
    }
}
