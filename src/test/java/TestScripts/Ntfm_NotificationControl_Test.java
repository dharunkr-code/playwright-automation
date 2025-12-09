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
import POM_Class.Ntfm1_NotificationControl;
import POM_Class.Ntfm2_NotificationControl;

public class Ntfm_NotificationControl_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_NotificationControl Ntf_Control;
	Common_Methods Com_Meth;
	Ntfm2_NotificationControl Ntf2_Control;
	Ntf2_Dashboard Ntf2_Dash;
	WindowHandling Wind_Handle;
	
    @BeforeClass
    public void loginTo() {
    	login = new LoginScreen(driver);
    	login.login(ConfigReader.get("Buzzuser1"), ConfigReader.get("Password"));
    	Ntf_Dash = new Ntf1_Dashboard(driver);
    	Ntf_Dash.valid_Toast();
    	
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntf_Control = new Ntfm1_NotificationControl(driver);
		Com_Meth = new Common_Methods(driver);
		Ntf2_Control = new Ntfm2_NotificationControl(driver);
		Wind_Handle = new WindowHandling(driver);
    }
	
	 @Test(priority = 1)
	 public void SelectRole_Verifymenus()
	{
	    Ntf_Dash.SelectRole("Notification Manager");
	    Ntf_Menu.MenuCount(7);
	    Ntf_Menu.VisibilityofProfilemenu1();
	}
    
    @Test(priority = 2)
    public void Navigation() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_NotificationControl();
    }
    
    @Test(priority = 3)
    public void NewNotificationControl() {
    	Ntf_Control.ClickNewControl();
    	Ntf_Control.NewControlDetails();
    	Com_Meth.ClickSubmit("YesConfirmButton");
    	Com_Meth.ValidateSuccessToast(" Success ", "Control has been created and sent for approval");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	Ntf_Control.ClickApprovedRecordStatuscard();
    	Ntf_Control.Searchrecord("Dharun");
    	Ntf_Control.ClickRecord1();
    	Ntf_Control.ClickStatus();
    	Ntf_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	Ntf_Control.ClickRecord1();
    	Ntf_Control.ClickModifyButton();
    	Ntf_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	Ntf_Control.ClickPaginationRight();
    	Ntf_Control.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	Ntf_Control.ClickPendingRecordsStatuscard();
    	Ntf_Control.Searchrecord("Dharun");
    	Ntf_Control.ClickRecord1();
    	Ntf_Control.ClickStatus();
    	Ntf_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	Ntf_Control.ClickPendingRecordsStatuscard();
    	Ntf_Control.ClickPaginationRight();
    	Ntf_Control.Clickandselect_Itemperpage(1);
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
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 11)
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 12)
    public void Navigation2() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_NotificationControl();
    }
    
    @Test(priority = 13)
    public void NewNotificationControl2() {
    	Ntf2_Control.ClickNewControl();
    	Ntf2_Control.NewControlDetails();
    	Com_Meth.Clickcancelbutton("YesConfirmButton", "/notification-control/list", "notification-control");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	Ntf2_Control.ClickApprovedRecordStatuscard();
    	Ntf2_Control.Searchrecord("Dharun");
    	Ntf2_Control.ClickRecord1();
    	Ntf2_Control.ClickStatus();
    	Ntf2_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	Ntf2_Control.ClickRecord1();
    	Ntf2_Control.ClickModifyButton();
    	Ntf2_Control.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	Ntf2_Control.ClickPaginationRight();
    	Ntf2_Control.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	Ntf2_Control.ClickPendingRecordsStatuscard();
    	Ntf2_Control.Searchrecord("Dharun");
    	Ntf2_Control.ClickRecord1();
    	Ntf2_Control.ClickStatus();
    	//Reject
        try {
            if (Com_Meth.PassReject().isDisplayed()) {
            	Com_Meth.ClickRejectButton();
            	Com_Meth.VerifyApproveStatusButtonReject();
            	Com_Meth.VerifyRejectToast("/notification-control/list", "notification-control");
            	Ntf2_Control.ClickPendingRecordsStatuscard();
            	Ntf2_Control.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Com_Meth.PassApprove().isDisplayed()) {
            	Com_Meth.ClickApproveButton();
            	Com_Meth.VerifyApproveStatusButtonApprove();
            	Com_Meth.VerifyApproveToast("/notification-control/list", "notification-control");
            }
        } catch (Exception e) {
           
        }   
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	Ntf2_Control.ClickPendingRecordsStatuscard();
    	Ntf2_Control.ClickPaginationRight();
    	Ntf2_Control.Clickandselect_Itemperpage(1);
    }
}
