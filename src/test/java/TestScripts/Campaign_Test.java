package TestScripts;

import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.*;
import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;

public class Campaign_Test extends Base{
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Cam_Dash;
	Campaign1 Camp;
    Campaign2 Camp2;
    WindowHandling Wind_Handle;
	
	@Parameters({"username", "password"})
	@BeforeClass
    public void loginTo(String username, String password) {
		login = new LoginScreen(driver);
        login.login(username, password);
        Cam_Dash = new Campaign1_Dashboard(driver);
        Cam_Dash.valid_Toast();
        Wind_Handle =  new WindowHandling(driver);
        
    }

    @BeforeMethod
    public void init() {
        Cam_Menu = new Campaign_Menus(driver);
        Camp = new Campaign1(driver);
        Camp2 = new Campaign2(driver);;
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
    public void Pagination11() throws Exception{
    	Camp.ClickPendingRecordsStatuscard();
    	Camp.ClickPaginationRight();
    	Camp.Clickandselect_Itemperpage(1);
    }

    @Test(priority = 8)
    public void WindowHandle()
    {
        String url = ConfigReader.get("app.url");
        Wind_Handle.createNewWindow(WindowType.TAB);
        driver.get(url);

    }


    @Test(priority = 9)
    public void Navigation2() {
        Cam_Menu.Click_Campaign_Management();
        Cam_Menu.Click_Campaign();
    }

    @Test(priority = 10)
    public void New2() {
        Camp2.ClickNewCampaign();
        Camp2.ClickCampaignsBreadgrums();
    }

    @Test(priority = 11)
    public void Approved2() {
        Camp2.ClickApprovedRecordStatuscard();
        Camp2.Searchrecord("Dharun");
        Camp2.ClickRecord1();
        Camp2.ClickStatus();
        Camp2.ClickDetailedRecordsQuicklink();
        Camp2.DetailedRecordsPOPUPisdisplayed();
        Camp2.CloseDetailedRecordsPOPUP();
        Camp2.ClickMoreStatsQuicklink();
        Camp2.ClickReports();
        Camp2.ClickCampaignsBreadgrums();
    }

    @Test(priority = 12)
    public void Approved_Modify2() {
        Camp2.ClickRecord1();
        Camp2.ClickModifyButton();
        Camp2.ClickCampaignsBreadgrums();
    }

    @Test(priority = 13)
    public void Pagination2() throws Exception {
        Camp2.ClickPaginationRight();
        Camp2.Clickandselect_Itemperpage(1);

    }
    //Pending
    @Test(priority = 14)
    public void Pending2() {
        Camp2.ClickPendingRecordsStatuscard();
        Camp2.Searchrecord("Dharun");
        Camp2.ClickRecord1();
        Camp2.ClickStatus();
        Camp2.ClickDetailedRecordsQuicklink();
        Camp2.DetailedRecordsPOPUPisdisplayed();
        Camp2.CloseDetailedRecordsPOPUP();
        Camp2.ClickMoreStatsQuicklink();
        Camp2.ClickReports();
        Camp2.ClickCampaignsBreadgrums();
    }

    @Test(priority = 15)
    public void Pagination22() throws Exception{
        Camp2.ClickPendingRecordsStatuscard();
        Camp2.ClickPaginationRight();
        Camp2.Clickandselect_Itemperpage(1);
    }


}
