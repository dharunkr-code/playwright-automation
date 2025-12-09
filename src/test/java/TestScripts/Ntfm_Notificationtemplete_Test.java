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
import POM_Class.Ntfm1_Notificationtemplete;
import POM_Class.Ntfm2_Notificationtemplete;

public class Ntfm_Notificationtemplete_Test extends Base{
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Notificationtemplete Ntf_Template;
	Common_Methods Com_Meth;
	Ntf2_Dashboard Ntf2_Dash;
	WindowHandling Wind_Handle;
	Ntfm2_Notificationtemplete Ntf2_Template;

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
		Ntf_Template = new Ntfm1_Notificationtemplete(driver);
		Com_Meth = new Common_Methods(driver);
		Ntf2_Template = new Ntfm2_Notificationtemplete(driver);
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
    	Ntf_Menu.Click_NotificationTemplate();
    }
    
    @Test(priority = 3)
    public void NewNotificationTemplate() {
    	Ntf_Template.ClickNewTemplate();
    	Ntf_Template.NewTemplateDetails();
    	Com_Meth.ClickSubmit("YesConfirmButton");
    	Com_Meth.ValidateSuccessToast(" Success ", "Notification template created sent for approval");
    }
    
    @Test(priority = 4)
    public void Approved() {
    	Ntf_Template.ClickApprovedRecordStatuscard();
    	Ntf_Template.Searchrecord("Dharun");
    	Ntf_Template.ClickRecord1();
    	Ntf_Template.ClickStatus();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	Ntf_Template.ClickModifyButton();
    	Ntf_Template.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	Ntf_Template.ClickPaginationRight();
    	Ntf_Template.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	Ntf_Template.ClickPendingRecordsStatuscard();
    	Ntf_Template.Searchrecord("Dharun");
    	Ntf_Template.ClickRecord1();
    	Ntf_Template.ClickStatus();
    	Ntf_Template.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	Ntf_Template.ClickPendingRecordsStatuscard();
    	Ntf_Template.ClickPaginationRight();
    	Ntf_Template.Clickandselect_Itemperpage(1);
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
    	Ntf_Menu.Click_NotificationTemplate();
    }
    
    @Test(priority = 13)
    public void NewNotificationTemplate2() {
    	Ntf2_Template.ClickNewTemplate();
    	Ntf2_Template.NewTemplateDetails();
    	Com_Meth.Clickcancelbutton("YesConfirmButton", "/notification-template/list", "notification-template");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	Ntf2_Template.ClickApprovedRecordStatuscard();
    	Ntf2_Template.Searchrecord("Dharun");
    	Ntf2_Template.ClickRecord1();
    	Ntf2_Template.ClickStatus();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	Ntf2_Template.ClickModifyButton();
    	Ntf2_Template.ClickNotificationControlBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	Ntf2_Template.ClickPaginationRight();
    	Ntf2_Template.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	Ntf2_Template.ClickPendingRecordsStatuscard();
    	Ntf2_Template.Searchrecord("Dharun");
    	Ntf2_Template.ClickRecord1();
    	Ntf2_Template.ClickStatus();
    	//Reject
        try {
            if (Com_Meth.PassReject().isDisplayed()) {
            	Com_Meth.ClickRejectButton();
            	Com_Meth.VerifyApproveStatusButtonReject();
            	Com_Meth.VerifyRejectToast("/notification-template/list", "notification-template");
            	Ntf2_Template.ClickPendingRecordsStatuscard();
            	Ntf2_Template.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Com_Meth.PassApprove().isDisplayed()) {
            	Com_Meth.ClickApproveButton();
            	Com_Meth.VerifyApproveStatusButtonApprove();
            	Com_Meth.VerifyApproveToast("/notification-template/list", "notification-template");
            }
        } catch (Exception e) {
           
        }   
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	Ntf2_Template.ClickPendingRecordsStatuscard();
    	Ntf2_Template.ClickPaginationRight();
    	Ntf2_Template.Clickandselect_Itemperpage(1);
    }
}
