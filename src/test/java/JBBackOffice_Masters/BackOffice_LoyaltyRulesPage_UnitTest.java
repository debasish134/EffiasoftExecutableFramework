package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_LoyaltyRules;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_LoyaltyRulesPage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_LoyaltyRules refLoyaltyRulesBackOffice;
	WebDriverUtility webDriverUtility;

	public BackOffice_LoyaltyRulesPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Do_Login_And_Open_brand_page() {
		webDriverUtility = new WebDriverUtility();

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refLoyaltyRulesBackOffice = new BackOffice_LoyaltyRules();
		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Loyalty Rules_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Loyalty Rules");

		GenericMethods.fnwait(5);
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {

		try {
			refDashboardBackOffice.fn_Verify_Logout_Process();
		} catch (Exception e) {
			// BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}
	}

	@Test(priority = 1, enabled = true, groups = { "UnitTesting" })
	public void fn_Check_LoyaltyRules_Page_Elements_Display_Status() {

		// BaseTest.getLogger(getClass()).info("Check_LoyaltyRules_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);
		GenericMethods.fnwait(2);
		refLoyaltyRulesBackOffice.Check_Element_Display();
		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 2, enabled = true, groups = { "UnitTesting" })
	public void fn_Check_LoyaltyRules_Page_Elements_Enable_Status() {
		// BaseTest.getLogger(getClass()).info("Check_LoyaltyRules_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);
		GenericMethods.fnwait(2);
		refLoyaltyRulesBackOffice.Check_Element_Enable();
		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 3, enabled = true)
	public void fn_Verify_LoyaltyRules_Creations() {

		// BaseTest.getLogger(getClass()).info("Verify_LoyaltyRules_Creations");

		refLoyaltyRulesBackOffice.fn_Create_Multiple_Loyalty_Rules(1, 4);

		// 
	}

	@Test(priority = 4, enabled = true)
	public void fn_Verify_Created_LoyaltyRules_Fields_Value_Saved_Or_Not() {

		// BaseTest.getLogger(getClass()).info("Verify_Created_LoyaltyRules_Fields_Value_Saved_Or_Not");

		refLoyaltyRulesBackOffice.fn_Verify_Multiple_Created_Loyalty_Rules(1, 4);

		// 
	}

	@Test(priority = 5, enabled = true)
	public void fn_Verify_Multiple_Delete_process() {

		// BaseTest.getLogger(getClass()).info("Verify_Multiple_Delete_process");

		try {
			refLoyaltyRulesBackOffice.fn_Verify_Multiple_Delete_Loyalty_Rules(1, 4);
			// BaseTest.getLogger(getClass()).info("Fail", "Record(s) deleted");
		} catch (Exception e) {
			// BaseTest.getLogger(getClass()).info("Fail", "Record(s) not deleted");
		}

		// 
	}

}
