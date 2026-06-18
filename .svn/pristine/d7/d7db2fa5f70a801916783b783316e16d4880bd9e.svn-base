package JBBackOffice_Masters;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_ZoneMaster;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_ZoneMasterPage_UnitTest extends BaseTest{

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_ZoneMaster refZoneMaster;
	WebDriverUtility webDriverUtility;
	 
	
	
	public BackOffice_ZoneMasterPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Do_Login_And_Open_brand_page() {
		webDriverUtility=new WebDriverUtility();
		 
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refZoneMaster = new BackOffice_ZoneMaster();
		
		String Username = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		String Password = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		
		refLoginBackOffice.fn_Verify_Login(Username, Password);
		
		refDashboardBackOffice.fn_Close_MenuList();
		refDashboardBackOffice.fn_Open_Page("Zone Master");
		
		GenericMethods.fnwait(5);
	}
	
	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		refDashboardBackOffice.fn_Verify_Logout_Process();
	}
	
	@Test(priority = 1, enabled = true, groups = {"UnitTesting"})
	public void fn_Check_ZoneMaster_Page_Elements_Display_Status() {
		
		//BaseTest.getLogger(getClass()).info("Check_ZoneMaster_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);
		
			refZoneMaster.check_Element_Enable();
		
		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 1, enabled = true, groups = {"UnitTesting"})
	public void fn_Check_LoyaltyType_Page_Elements_Enable_Status() {
		//BaseTest.getLogger(getClass()).info("Check_LoyaltyType_Page_Elements_Enable_Status");
		
		webDriverUtility.frameByIndex(3);
		
		refZoneMaster.check_Element_Enable();

		DriverManager.getWebDriver().switchTo().parentFrame();
		
		//
	}
}
