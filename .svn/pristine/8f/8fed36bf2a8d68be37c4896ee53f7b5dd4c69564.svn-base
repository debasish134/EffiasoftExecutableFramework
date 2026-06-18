package JBBackOffice_Retail;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import reusableComponents.BaseTest;

public class BackOffice_Retail_Dashboard_UnitTest extends BaseTest {
	BackOffice_Retail_Login refLoginRetail;
	BackOffice_Retail_Dashboard refDashboardRetail;

	public BackOffice_Retail_Dashboard_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Login_application() {
		BaseTest.getLogger(getClass()).info("Login_application");

		// DOMConfigurator.configure("log4j.xml");
		refLoginRetail = new BackOffice_Retail_Login();
		refDashboardRetail = new BackOffice_Retail_Dashboard();

		String Username = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is:" + Username);

		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password is: " + Password);
		refLoginRetail.fnVerifly_Login(Username, Password);

	}

	@Test
	public void fn_Verify_Check_DashBoard_Element() {
		BaseTest.getLogger(getClass()).info("Check_Dashboard_Page_Elements_Enabled_Status");
		System.out.println("Verify_Successful_Login - Completed");
		refDashboardRetail.Check_Element_EnabledIn_Dashboard();
		System.out.println("Checking the Enabled Status of Elements in the DashBoard- Completed");

	}

	@Test
	public void fn_Verify_Check_DashBoard_Element_IsDisplayed() {
		BaseTest.getLogger(getClass()).info("Check_Dashboard_Page_Elements_Display_Status");
		refDashboardRetail.Check_Element_DisplayIn_Dashboard();
		System.out.println("Checking the Display Status of Elements in the DashBoard- Completed");

	}

	@Test
	public void fn_Verify_check_SearchPage() {
		BaseTest.getLogger(getClass()).info("Verify_Open_Page_from_QuickSearch");
		refDashboardRetail.fn_login_And_Open_Page("Ledger Types");
		System.out.println("Verify_Open_Page_from_SearchBox");

	}

	@Test
	public void fn_Verifly_MenuClose() {
		BaseTest.getLogger(getClass()).info("Verifly Menu Close");
		refDashboardRetail.fn_closeMenuList();
		System.out.println("Verifly close the Menu-Completed");

	}

	@Test
	public void fn_Verifly_Notification() {
		BaseTest.getLogger(getClass()).info("Verifly Notification");
		refDashboardRetail.fn_openNotification();
		System.out.println("Verifly Click in the Notification -Completed");

	}

	@Test
	public void fn_Verifly_Help() {
		BaseTest.getLogger(getClass()).info("Verifly Help");
		refDashboardRetail.fn_clickHelp();
		System.out.println("Verifly Click  in the Help Menu-Completed");

	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		try {
			refDashboardRetail.fn_Logout_Application();
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}
	}

}
