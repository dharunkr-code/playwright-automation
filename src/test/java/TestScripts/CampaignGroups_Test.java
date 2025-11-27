package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.CampaignGroups1;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;

public class CampaignGroups_Test extends Base {
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Cam_Dash;
	CampaignGroups1 Cam_Group;
	
	@Parameters({"username", "password"})
	@BeforeClass
    public void loginTo(String username, String password) {
		login = new LoginScreen(driver);
		login.login(username, password);
        Cam_Dash = new Campaign1_Dashboard(driver);
        Cam_Dash.valid_Toast();
        
    }

    @BeforeMethod
    public void init() {
        Cam_Menu = new Campaign_Menus(driver);
        Cam_Group = new CampaignGroups1(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Cam_Menu.Click_Campaign_Management();
    	Cam_Menu.Click_Campaign_group();
    }
    
    @Test(priority = 2)
    public void New() {
    	Cam_Group.ClickNewgroup();
    	Cam_Group.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Cam_Group.ClickApprovedRecordStatuscard();
    	Cam_Group.Searchrecord("Dharun");
    	Cam_Group.ClickRecord1();
    	Cam_Group.ClickStatus();
    	Cam_Group.ClickRuleCriteriaQuicklink();
    	Cam_Group.RuleCriteriaPOPUPisdisplayed();
    	Cam_Group.CloseRuleCriteriaPOPUP();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Cam_Group.ClickModifyButton();
    	Cam_Group.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Cam_Group.ClickPaginationRight();
    	Cam_Group.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Cam_Group.ClickPendingRecordsStatuscard();
    	Cam_Group.Searchrecord("Dharun");
    	Cam_Group.ClickRecord1();
    	Cam_Group.ClickStatus();
    	Cam_Group.ClickCampaigngroupsBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	Cam_Group.ClickPendingRecordsStatuscard();
    	Cam_Group.ClickPaginationRight();
    	Cam_Group.Clickandselect_Itemperpage(1);
    }
    

}
