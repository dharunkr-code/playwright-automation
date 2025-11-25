package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Admin_Dashboard;
import POM_Class.Admin_Menus;
import POM_Class.Admin_User;
import POM_Class.LoginScreen;

public class Admin_User_Test extends Base {
	LoginScreen login;
	Admin_Menus Adm_Menu;
	Admin_Dashboard Adm_Dash;
	Admin_User User;
	
	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {
    	login = new LoginScreen(driver);
    	login.login(username, password);
        Adm_Dash = new Admin_Dashboard(driver);
        Adm_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
    	Adm_Menu = new Admin_Menus(driver);
        User = new Admin_User(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Adm_Menu.Click_User_Management();
    	Adm_Menu.Click_User();
    }
    
    @Test(priority = 2)
    public void New() {
    	User.ClickNewUser();
    	User.ClickUserBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	User.ClickApprovedRecordStatuscard();
    	User.Searchrecord("Dharun");
    	User.ClickRecord1();
    	User.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	User.ClickModifyButton();
    	User.ClickUserBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	User.ClickPaginationRight();
    	User.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	User.ClickPendingRecordsStatuscard();
    	User.Searchrecord("Dharun");
    	User.ClickRecord1();
    	User.ClickStatus();
    	try {
            if (!User.PassReject().isDisplayed()) {
                User.ClickUserBreadgrums();
            }
        } catch (Exception e) {
            User.ClickUserBreadgrums();
        }

        //Reject
        try {
            if (User.PassReject().isDisplayed()) {
                User.ClickRejectButton();
                User.VerifyApproveStatusButtonReject();
                User.VerifyRejectToast();
                User.ClickPendingRecordsStatuscard();
                User.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (User.PassApprove().isDisplayed()) {
                User.ClickApproveButton();
                User.VerifyApproveStatusButtonApprove();
                User.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }    	    
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	User.ClickPendingRecordsStatuscard();
    	User.ClickPaginationRight();
    	User.Clickandselect_Itemperpage(1);
    }

}
