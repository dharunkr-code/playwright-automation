package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.Common_Methods;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntf2_Dashboard;
import POM_Class.Ntfm1_Customerprofile;
import POM_Class.Ntfm2_Customerprofile;

public class Ntfm_Customerprofile_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf1_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Customerprofile Ntf1_Custprofile;
	Ntfm2_Customerprofile Ntf2_Custprofile;
	WindowHandling Wind_Handle;
	Ntf2_Dashboard Ntf2_Dash;
	Common_Methods Com_Meth;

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
		Ntf1_Custprofile = new Ntfm1_Customerprofile(driver);
		Ntf2_Custprofile = new Ntfm2_Customerprofile(driver);
		Com_Meth = new Common_Methods(driver);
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
    	Ntf_Menu.Click_Notification_Management();
    	Ntf_Menu.Click_CustomerProfile();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Ntf1_Custprofile.ClickApprovedRecordStatuscard();
    	Ntf1_Custprofile.Searchrecord("Dharun");
    	Ntf1_Custprofile.ClickRecord1();
    	Ntf1_Custprofile.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Ntf1_Custprofile.ClickModifyButton();
    	Ntf1_Custprofile.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Ntf1_Custprofile.ClickPaginationRight();
    	Ntf1_Custprofile.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Ntf1_Custprofile.ClickPendingRecordsStatuscard();
    	Ntf1_Custprofile.Searchrecord("Dharun");
    	Ntf1_Custprofile.ClickRecord1();
    	Ntf1_Custprofile.ClickStatus();
    	Ntf1_Custprofile.ClickCampaigngroupsBreadgrums();
    	//Ntf_Menu.Click_CustomerProfile();
    }
    
    @Test(priority = 7)
    public void Pagination11() throws Exception{
    	Ntf1_Custprofile.ClickPendingRecordsStatuscard();
    	Ntf1_Custprofile.ClickPaginationRight();
    	Ntf1_Custprofile.Clickandselect_Itemperpage(1);
    }

    @Test(priority = 8)
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 9)
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 10)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 11)
    public void Navigation2() {
    	Ntf_Menu.Click_Notification_Management();
    	Ntf_Menu.Click_CustomerProfile();
    }
    
    @Test(priority = 12)
    public void Approved2() {
    	Ntf2_Custprofile.ClickApprovedRecordStatuscard();
    	Ntf2_Custprofile.Searchrecord("Dharun");
    	Ntf2_Custprofile.ClickRecord1();
    	Ntf2_Custprofile.ClickStatus();
    }
    
    @Test(priority = 13)
    public void Approved_Modify2() {
    	Ntf2_Custprofile.ClickModifyButton();
    	Ntf2_Custprofile.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 14)
    public void Pagination2() throws Exception{
    	Ntf2_Custprofile.ClickPaginationRight();
    	Ntf2_Custprofile.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 15)
    public void Pending2() {
    	Ntf2_Custprofile.ClickPendingRecordsStatuscard();
    	Ntf2_Custprofile.Searchrecord("Dharun");
    	Ntf2_Custprofile.ClickRecord1();
    	Ntf2_Custprofile.ClickStatus();
    	//Reject
        try {
            if (Com_Meth.PassReject().isDisplayed()) {
            	Com_Meth.ClickRejectButton();
            	Com_Meth.VerifyApproveStatusButtonReject();
            	Com_Meth.VerifyRejectToast("/customer-profiles/list", "customer-profiles");
            	Ntf2_Custprofile.ClickPendingRecordsStatuscard();
            	Ntf2_Custprofile.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Com_Meth.PassApprove().isDisplayed()) {
            	Com_Meth.ClickApproveButton();
            	Com_Meth.VerifyApproveStatusButtonApprove();
            	Com_Meth.VerifyApproveToast("/customer-profiles/list", "customer-profiles");
            }
        } catch (Exception e) {
           
        }    	  
    }
    
    @Test(priority = 16)
    public void Pagination22() throws Exception{
    	Ntf2_Custprofile.ClickPendingRecordsStatuscard();
    	Ntf2_Custprofile.ClickPaginationRight();
    	Ntf2_Custprofile.Clickandselect_Itemperpage(1);
    }
}
