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
import POM_Class.Ntfm1_Emailtheme;
import POM_Class.Ntfm2_Emailtheme;

public class Ntfm_Emailtheme_Test extends Base{
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Ntf2_Dashboard Ntf2_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_Emailtheme Ntf_ETheme;
	WindowHandling Wind_Handle;
	Ntfm2_Emailtheme Ntf2_ETheme;
	Common_Methods Com_Meth;

	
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
		Ntf_ETheme = new Ntfm1_Emailtheme(driver); 
		Ntf2_ETheme = new Ntfm2_Emailtheme(driver);
		Com_Meth = new Common_Methods(driver);
		Wind_Handle =  new WindowHandling(driver);
    }
	
	@Test(priority = 1)
    public void SelectRole_Verifymenus1()
	{
		Ntf_Dash.SelectRole("Notification Manager");
		Ntf_Menu.MenuCount(7);
		Ntf_Menu.VisibilityofProfilemenu1();
	}
    
    @Test(priority = 2)
    public void Navigation() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_EmailTheme();
    }
    
    @Test(priority = 3)
    public void NewEmailTheme() {
    	Ntf_ETheme.ClickNewEmailThrme();
    	Ntf_ETheme.NewEmailThemeDetails();
    	Com_Meth.ClickSubmit("YesConfirmButton");
    	Com_Meth.ValidateSuccessToast(" Success ", "Email Theme Created and sent for approval");
    }	
    
    @Test(priority = 4)
    public void Approved() {
    	Ntf_ETheme.ClickApprovedRecordStatuscard();
    	Ntf_ETheme.Searchrecord("Dharun");
    	Ntf_ETheme.ClickRecord1();
    	Ntf_ETheme.ClickStatus();
    	Ntf_ETheme.ClickDownloadButton();
    	Ntf_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	Ntf_ETheme.ClickRecord1();
    	Ntf_ETheme.ClickModifyButton();
    	Ntf_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	Ntf_ETheme.ClickPaginationRight();
    	Ntf_ETheme.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	Ntf_ETheme.ClickPendingRecordsStatuscard();
    	Ntf_ETheme.Searchrecord("Dharun");
    	Ntf_ETheme.ClickRecord1();
    	Ntf_ETheme.ClickStatus();
    	Ntf_Menu.Click_EmailTheme();
    }
    
    @Test(priority = 8, dependsOnMethods = {"Pending"})
    public void Pagination11() throws Exception{
    	Ntf_ETheme.ClickPendingRecordsStatuscard();
    	Ntf_ETheme.ClickPaginationRight();
    	Ntf_ETheme.Clickandselect_Itemperpage(1);
    }
    
    @Test(priority = 9, dependsOnMethods = {"Pagination11"})
    public void WindowHandle()
    {
    	String url = ConfigReader.get("app.url");
    	Wind_Handle.createNewWindow(WindowType.TAB);
    	driver.get(url);
    	
    }
    
    @Test(priority = 10, dependsOnMethods = {"WindowHandle"})
    public void login2() {
    	login.login(ConfigReader.get("Buzzuser2"), ConfigReader.get("Password"));
    	Ntf2_Dash = new Ntf2_Dashboard(driver);
    	Ntf2_Dash.valid_Toast();
    }
    
    @Test(priority = 11, dependsOnMethods = {"login2"})
    public void SelectRole_Verifymenus2()
	{
    	Ntf2_Dash.SelectRole("Notification Manager");
    	Ntf_Menu.MenuCount(7);
    	Ntf_Menu.VisibilityofProfilemenu2();
	}
    
    @Test(priority = 12, dependsOnMethods = {"SelectRole_Verifymenus2"})
    public void Navigation2() {
    	Ntf_Menu.Click_NotificationConfiguration();
    	Ntf_Menu.Click_EmailTheme();
    }
    
    @Test(priority = 13)
    public void NewEmailTheme2() {
    	Ntf2_ETheme.ClickNewEmailThrme();
    	Ntf2_ETheme.NewEmailThemeDetails();
    	Com_Meth.Clickcancelbutton("YesConfirmButton", "/email-theme/list", "email-theme");
    	
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	Ntf2_ETheme.ClickApprovedRecordStatuscard();
    	Ntf2_ETheme.Searchrecord("Dharun");
    	Ntf2_ETheme.ClickRecord1();
    	Ntf2_ETheme.ClickStatus();
    	Ntf2_ETheme.ClickDownloadButton();
    	Ntf2_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	Ntf2_ETheme.ClickRecord1();
    	Ntf2_ETheme.ClickModifyButton();
    	Ntf2_ETheme.ClickEmailThemeBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	Ntf2_ETheme.ClickPaginationRight();
    	Ntf2_ETheme.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	Ntf2_ETheme.ClickPendingRecordsStatuscard();
    	Ntf2_ETheme.Searchrecord("Dharun");
    	Ntf2_ETheme.ClickRecord1();
    	Ntf2_ETheme.ClickStatus();
    	//Reject
        try {
            if (Com_Meth.PassReject().isDisplayed()) {
            	Com_Meth.ClickRejectButton();
            	Com_Meth.VerifyApproveStatusButtonReject();
            	Com_Meth.VerifyRejectToast("/email-theme/list", "email-theme");
            	Ntf2_ETheme.ClickPendingRecordsStatuscard();
            	Ntf2_ETheme.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Com_Meth.PassApprove().isDisplayed()) {
            	Com_Meth.ClickApproveButton();
            	Com_Meth.VerifyApproveStatusButtonApprove();
            	Com_Meth.VerifyApproveToast("/email-theme/list", "email-theme");
            }
        } catch (Exception e) {
           
        }    	 
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	Ntf2_ETheme.ClickPendingRecordsStatuscard();
    	Ntf2_ETheme.ClickPaginationRight();
    	Ntf2_ETheme.Clickandselect_Itemperpage(1);
    }


}
