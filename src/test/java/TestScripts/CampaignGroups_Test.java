package TestScripts;

import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;
import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign2_Dashboard;
import POM_Class.CampaignGroups1;
import POM_Class.CampaignGroups2;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;

public class CampaignGroups_Test extends Base {
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Cam1_Dash;
	CampaignGroups1 Cam1_Group;
	WindowHandling Wind_Handle;
	Campaign2_Dashboard Cam2_Dash;
	CampaignGroups2 Cam2_Group;
	
	@BeforeClass
    public void loginTo() {
		login = new LoginScreen(driver);
		login.login(ConfigReader.get("Buzzuser3"), ConfigReader.get("Password"));
		Cam1_Dash = new Campaign1_Dashboard(driver);
		Cam1_Dash.valid_Toast();
        Wind_Handle =  new WindowHandling(driver);
    }

    @BeforeMethod
    public void init() {
        Cam_Menu = new Campaign_Menus(driver);
        Cam1_Group = new CampaignGroups1(driver);
        Cam2_Group = new CampaignGroups2(driver);
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
	Cam1_Dash.SelectRole("Marketing");
	Cam_Menu.MenuCount(3);
	Cam_Menu.VisibilityofProfilemenu3();
	}

    @Test(priority = 2)
    public void Navigation() {
    	Cam_Menu.Click_Campaign_Management();
    	Cam_Menu.Click_Campaign_group();
    }
    
    @Test(priority = 3)
    public void New() {
    	Cam1_Group.ClickNewgroup();
    	Cam1_Group.NewgroupDetails("WE0025", "All IT Groups", "Fixed");
    	Cam1_Group.ClickSubmit("YesConfirmButton");
    	Cam1_Group.ValidateSuccessToast();
    }
    
    @Test(priority = 4)
    public void Approved() {
    	Cam1_Group.ClickApprovedRecordStatuscard();
    	Cam1_Group.Searchrecord("Dharun");
    	Cam1_Group.ClickRecord1();
    	Cam1_Group.ClickStatus();
    	Cam1_Group.ClickRuleCriteriaQuicklink();
    	Cam1_Group.RuleCriteriaPOPUPisdisplayed();
    	Cam1_Group.CloseRuleCriteriaPOPUP();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	Cam1_Group.ClickModifyButton();
    	Cam1_Group.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	Cam1_Group.ClickPaginationRight();
    	Cam1_Group.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	Cam1_Group.ClickPendingRecordsStatuscard();
    	Cam1_Group.Searchrecord("Dharun");
    	Cam1_Group.ClickRecord1();
    	Cam1_Group.ClickStatus();
    	Cam1_Group.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	Cam1_Group.ClickPendingRecordsStatuscard();
    	Cam1_Group.ClickPaginationRight();
    	Cam1_Group.Clickandselect_Itemperpage(1);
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
    	login.login(ConfigReader.get("Buzzuser4"), ConfigReader.get("Password"));
    	Cam2_Dash = new Campaign2_Dashboard(driver);
    	Cam2_Dash.valid_Toast();
    }
    
    @Test(priority = 11)
    public void SelectRole_Verifymenus2()
	{
	Cam2_Dash.SelectRole("Marketing");
	Cam_Menu.MenuCount(3);
	Cam_Menu.VisibilityofProfilemenu4();
	}
    
    @Test(priority = 12)
    public void Navigation2() {
    	Cam_Menu.Click_Campaign_Management();
    	Cam_Menu.Click_Campaign_group();
    }
    
    @Test(priority = 13)
    public void New2() {
    	Cam2_Group.ClickNewgroup();
    	Cam2_Group.NewgroupDetails("WE0025", "All IT Groups", "Fixed");
    	Cam2_Group.Clickcancelbutton("YesConfirmButton");
    }
    
    @Test(priority = 14)
    public void Approved2() {
    	Cam2_Group.ClickApprovedRecordStatuscard();
    	Cam2_Group.Searchrecord("Dharun");
    	Cam2_Group.ClickRecord1();
    	Cam2_Group.ClickStatus();
    	Cam2_Group.ClickRuleCriteriaQuicklink();
    	Cam2_Group.RuleCriteriaPOPUPisdisplayed();
    	Cam2_Group.CloseRuleCriteriaPOPUP();
    }
    
    @Test(priority = 15)
    public void Approved_Modify2() {
    	Cam2_Group.ClickModifyButton();
    	Cam2_Group.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 16)
    public void Pagination2() throws Exception{
    	Cam2_Group.ClickPaginationRight();
    	Cam2_Group.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 17)
    public void Pending2() {
    	Cam2_Group.ClickPendingRecordsStatuscard();
    	Cam2_Group.Searchrecord("Dharun");
    	Cam2_Group.ClickRecord1();
    	Cam2_Group.ClickStatus();
       
    	//Reject
        try {
            if (Cam2_Group.PassReject().isDisplayed()) {
            	Cam2_Group.ClickRejectButton();
            	Cam2_Group.VerifyApproveStatusButtonReject();
            	Cam2_Group.VerifyRejectToast();
            	Cam2_Group.ClickPendingRecordsStatuscard();
            	Cam2_Group.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Cam2_Group.PassApprove().isDisplayed()) {
            	Cam2_Group.ClickApproveButton();
            	Cam2_Group.VerifyApproveStatusButtonApprove();
            	Cam2_Group.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }    	  
    }
    
    @Test(priority = 18)
    public void Pagination22() throws Exception{
    	Cam2_Group.ClickPendingRecordsStatuscard();
    	Cam2_Group.ClickPaginationRight();
    	Cam2_Group.Clickandselect_Itemperpage(1);
    }
    

}
