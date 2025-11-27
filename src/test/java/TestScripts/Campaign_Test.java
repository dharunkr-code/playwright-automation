package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.Campaign1;
import POM_Class.Campaign1_Dashboard;
import POM_Class.Campaign_Menus;
import POM_Class.LoginScreen;

public class Campaign_Test extends Base{
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Cam_Dash;
	Campaign1 Camp;
	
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
        Camp = new Campaign1(driver);
    }

    @Test(priority = 1)
    public void Navigation() {
    	Cam_Menu.Click_Campaign_Management();
    	Cam_Menu.Click_Campaign();
    }
    
    @Test(priority = 2)
    public void New() {
    	Camp.ClickNewCampaign();
    	Camp.ClickCampaignsBreadgrums();
    }
    
    @Test(priority = 3)
    public void Approved() {
    	Camp.ClickApprovedRecordStatuscard();
    	Camp.Searchrecord("Dharun");
    	Camp.ClickRecord1();
    	Camp.ClickStatus();
    	Camp.ClickDetailedRecordsQuicklink();
    	Camp.DetailedRecordsPOPUPisdisplayed();
    	Camp.CloseDetailedRecordsPOPUP();
    	Camp.ClickMoreStatsQuicklink();
    	Camp.ClickReports();
    	Camp.ClickCampaignsBreadgrums();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Camp.ClickRecord1();
    	Camp.ClickModifyButton();
    	Camp.ClickCampaignsBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Camp.ClickPaginationRight();
    	Camp.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 6)
    public void Pending() {
    	Camp.ClickPendingRecordsStatuscard();
    	Camp.Searchrecord("Dharun");
    	Camp.ClickRecord1();
    	Camp.ClickStatus();
    	Camp.ClickDetailedRecordsQuicklink();
    	Camp.DetailedRecordsPOPUPisdisplayed();
    	Camp.CloseDetailedRecordsPOPUP();
    	Camp.ClickMoreStatsQuicklink();
    	Camp.ClickReports();
    	Camp.ClickCampaignsBreadgrums();
    }
    
    @Test(priority = 7)
    public void Pagination2() throws Exception{
    	Camp.ClickPendingRecordsStatuscard();
    	Camp.ClickPaginationRight();
    	Camp.Clickandselect_Itemperpage(1);
    }

}
