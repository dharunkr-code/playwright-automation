package TestScripts;

import GenericUtility.ConfigReader;
import GenericUtility.WindowHandling;
import POM_Class.*;
import org.openqa.selenium.WindowType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import GenericUtility.Base;

public class Campaign_Test extends Base{
	LoginScreen login;
	Campaign_Menus Cam_Menu;
	Campaign1_Dashboard Camp1_Dash;
	Campaign1 Camp1;
    Campaign2 Camp2;
    WindowHandling Wind_Handle;
    Campaign2_Dashboard Camp2_Dash;
	
	@BeforeClass
    public void loginTo() {
		login = new LoginScreen(driver);
		login.login(ConfigReader.get("Buzzuser3"), ConfigReader.get("Password"));
        Camp1_Dash = new Campaign1_Dashboard(driver);
        Camp1_Dash.valid_Toast();
        Wind_Handle =  new WindowHandling(driver);
        
    }

    @BeforeMethod
    public void init() {
        Cam_Menu = new Campaign_Menus(driver);
        Camp1 = new Campaign1(driver);
        Camp2 = new Campaign2(driver);;
    }
    
    @Test(priority = 1)
    public void SelectRole_Verifymenus()
	{
	Camp1_Dash.SelectRole("Marketing");
	Cam_Menu.MenuCount(3);
	Cam_Menu.VisibilityofProfilemenu3();
	}

    @Test(priority = 2)
    public void Navigation() {
    	Cam_Menu.Click_Campaign_Management();
    	Cam_Menu.Click_Campaign();
    }
    
    @Test(priority = 3)
    public void New() {
    	Camp1.ClickNewCampaign();
    	Camp1.NewCampaignDetails("Customer", "Email");
    	Camp1.ClickSubmit("YesConfirmButton");
    	Camp1.ValidateSuccessToast();
    }
    
    @Test(priority = 4)
    public void Approved() {
    	Camp1.ClickApprovedRecordStatuscard();
    	Camp1.Searchrecord("Dharun");
    	Camp1.ClickRecord1();
    	Camp1.ClickStatus();
    	Camp1.ClickDetailedRecordsQuicklink();
    	Camp1.DetailedRecordsPOPUPisdisplayed();
    	Camp1.CloseDetailedRecordsPOPUP();
    	Camp1.ClickMoreStatsQuicklink();
    	Camp1.ClickReports();
    	Camp1.ClickCampaignsBreadgrums();
    }
    
    @Test(priority = 5)
    public void Approved_Modify() {
    	Camp1.ClickRecord1();
    	Camp1.ClickModifyButton();
    	Camp1.ClickCampaignsBreadgrums();
    }
    
    @Test(priority = 6)
    public void Pagination1() throws Exception{
    	Camp1.ClickPaginationRight();
    	Camp1.Clickandselect_Itemperpage(1);
    }
    
    //Pending
    @Test(priority = 7)
    public void Pending() {
    	Camp1.ClickPendingRecordsStatuscard();
    	Camp1.Searchrecord("Dharun");
    	Camp1.ClickRecord1();
    	Camp1.ClickStatus();
    	Camp1.ClickDetailedRecordsQuicklink();
    	Camp1.DetailedRecordsPOPUPisdisplayed();
    	Camp1.CloseDetailedRecordsPOPUP();
    	Camp1.ClickMoreStatsQuicklink();
    	Camp1.ClickReports();
    	Camp1.ClickCampaignsBreadgrums();
    }
    
    @Test(priority = 8)
    public void Pagination11() throws Exception{
    	Camp1.ClickPendingRecordsStatuscard();
    	Camp1.ClickPaginationRight();
    	Camp1.Clickandselect_Itemperpage(1);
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
    	Camp2_Dash = new Campaign2_Dashboard(driver);
    	Camp2_Dash.valid_Toast();
    }
    
    @Test(priority = 11)
    public void SelectRole_Verifymenus2()
	{
	Camp1_Dash.SelectRole("Marketing");
	Cam_Menu.MenuCount(3);
	Cam_Menu.VisibilityofProfilemenu4();
	}

    @Test(priority = 12)
    public void Navigation2() {
        Cam_Menu.Click_Campaign_Management();
        Cam_Menu.Click_Campaign();
    }

    @Test(priority = 13)
    public void New2() {
        Camp2.ClickNewCampaign();
        Camp2.NewCampaignDetails("Customer", "Email");
    	Camp2.Clickcancelbutton("YesConfirmButton");
    }

    @Test(priority = 14)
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

    @Test(priority = 15)
    public void Approved_Modify2() {
        Camp2.ClickRecord1();
        Camp2.ClickModifyButton();
        Camp2.ClickCampaignsBreadgrums();
    }

    @Test(priority = 16)
    public void Pagination2() throws Exception {
        Camp2.ClickPaginationRight();
        Camp2.Clickandselect_Itemperpage(1);

    }
    //Pending
    @Test(priority = 17)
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
        Camp2.ClickPendingRecordsStatuscard();
      //Reject
        try {
            if (Camp2.PassReject().isDisplayed()) {
            	Camp2.ClickRejectButton();
            	Camp2.VerifyApproveStatusButtonReject();
            	Camp2.VerifyRejectToast();
            	Camp2.ClickPendingRecordsStatuscard();
            	Camp2.ClickRecord1();
            }
        } catch (Exception e) {
           
        }

        //Approved
        try {
            if (Camp2.PassApprove().isDisplayed()) {
            	Camp2.ClickApproveButton();
            	Camp2.VerifyApproveStatusButtonApprove();
            	Camp2.VerifyApproveToast();
            }
        } catch (Exception e) {
           
        }   
    }

    @Test(priority = 18)
    public void Pagination22() throws Exception{
        Camp2.ClickPendingRecordsStatuscard();
        Camp2.ClickPaginationRight();
        Camp2.Clickandselect_Itemperpage(1);
    }


}
