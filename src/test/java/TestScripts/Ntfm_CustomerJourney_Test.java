package TestScripts;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import GenericUtility.Base;
import POM_Class.LoginScreen;
import POM_Class.Notification_Menu;
import POM_Class.Ntf1_Dashboard;
import POM_Class.Ntfm1_CustomerJourney;

public class Ntfm_CustomerJourney_Test extends Base {
	LoginScreen login;
	Ntf1_Dashboard Ntf_Dash;
	Notification_Menu Ntf_Menu;
	Ntfm1_CustomerJourney Ntfm_CustJourney;

	@Parameters({"username", "password"})
    @BeforeClass
    public void loginTo(String username, String password) {//
    	login = new LoginScreen(driver);
    	login.login(username, password);
    	Ntf_Dash = new Ntf1_Dashboard(driver);
    	Ntf_Dash.valid_Toast();
    }

	@BeforeMethod
    public void init() {
		Ntf_Menu = new Notification_Menu(driver);
		Ntfm_CustJourney = new Ntfm1_CustomerJourney(driver);
    }
    
    @Test(priority = 1)
    public void Navigation() {
    	Ntf_Menu.Click_CustomerJourney();
    }
    
    @Test(priority = 2)
    public void NewNotificationTemplate() {
    	Ntfm_CustJourney.ClickNewTemplate();
    	Ntfm_CustJourney.ClickCustomerJourneyBreadgrums();
    }
    
    @Test(priority = 3)
    public void Record() {
    	Ntfm_CustJourney.ClickRecord1();
    	Ntfm_CustJourney.ClickStatus();
    }
    
    @Test(priority = 4)
    public void Approved_Modify() {
    	Ntfm_CustJourney.ClickModifyButton();
    	Ntfm_CustJourney.ClickCustomerJourneyBreadgrums();
    }
    
    @Test(priority = 5)
    public void Pagination1() throws Exception{
    	Ntfm_CustJourney.ClickPaginationRight();
    	Ntfm_CustJourney.Clickandselect_Itemperpage(1);
    }

}
