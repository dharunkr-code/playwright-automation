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
import POM_Class.Admin1_User;
import POM_Class.Admin2_Dashboard;
import POM_Class.Admin2_User;
import POM_Class.Admin_Menus;
import POM_Class.LoginScreen;

public class Admin_User_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin1_Dashboard Adm1_Dash;
	Admin1_User User1;
	Admin2_Dashboard Adm2_Dash;
	Admin2_User User2;
	WindowHandling Wind_Handle;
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
        User1 = new Admin1_User(driver);
        User2 = new Admin2_User(driver);
        com_Meth = new Common_Methods(driver);
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus1()
	{
    	Adm1_Dash.SelectRole("Administrator");
    	Adm_Menu.MenuCount(4);
    	Adm_Menu.VisibilityofProfilemenu1();
	}

    @Test(priority = 2)
    public void Navigation() {
//    	Adm1_Dash.HandlePasswordtoast();
    	Adm_Menu.Click_User_Management();
    	Adm_Menu.Click_User();
    }
    
    @Test(priority = 3)
    public void New() {
    	User1.ClickNewUser();
    	User1.NewUserDetails();
    	com_Meth.ClickSubmit("YesConfirmButton");
    	com_Meth.ValidateSuccessToast(" Success ", "User Created");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	User1.ClickApprovedRecordStatuscard();
    	User1.Searchrecord("Dharun");
    	User1.ClickRecord1();
    	User1.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	User1.ClickModifyButton();
    	User1.ClickUserBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	User1.ClickPaginationRight();
    	User1.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	User1.ClickPendingRecordsStatuscard();
    	User1.Searchrecord("Dharun");
    	User1.ClickRecord1();
    	User1.ClickStatus();
    	User1.ClickUserBreadgrums();    
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	User1.ClickPendingRecordsStatuscard();
    	User1.ClickPaginationRight();
    	User1.Clickandselect_Itemperpage(1);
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
    
    //second user
    @Test(priority = 12)
    public void Navigation2() {
    	//Adm1_Dash.HandlePasswordtoast();
    	Adm_Menu.Click_User_Management();
    	Adm_Menu.Click_User();
    }
    
    @Test(priority = 13)
    public void New2() {
    	User2.ClickNewUser();
    	User2.NewUserDetails();
    	com_Meth.Clickcancelbutton("YesConfirmButton", "/user-management/user/list", "user-management");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	User2.ClickApprovedRecordStatuscard();
    	User2.Searchrecord("Dharun");
    	User2.ClickRecord1();
    	User2.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	User2.ClickModifyButton();
    	User2.ClickUserBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	User2.ClickPaginationRight();
    	User2.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	User2.ClickPendingRecordsStatuscard();
    	User2.Searchrecord("Dharun");
    	User2.ClickRecord1();
    	User2.ClickStatus();

        //Reject
    	
        try {
            if (User2.PassReject().isDisplayed()) {
                User2.ClickRejectButton();
                User2.VerifyApproveStatusButtonReject();
                User2.VerifyRejectToast();
                User2.ClickPendingRecordsStatuscard();
                User2.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (User2.PassApprove().isDisplayed()) {
                User2.ClickApproveButton();
                User2.VerifyApproveStatusButtonApprove();
                User2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }    	    
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	User2.ClickPendingRecordsStatuscard();
    	User2.ClickPaginationRight();
    	User2.Clickandselect_Itemperpage(1);
    }

}
