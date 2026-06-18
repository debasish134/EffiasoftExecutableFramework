package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import commonClass.ApplicationVariables;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;

public class BackOffice_DashboardPage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;

	public BackOffice_DashboardPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Initialize_Driver_And_Browser() {

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();

	}

	@Test(groups = { "UITest", "BackOffice" })
	public void fn_Check_Dashboard_Page_Elements_Display_Status() {

		// BaseTest.getLogger(getClass()).info("Check_Dashboard_Page_Elements_Display_Status");

		String Username = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is:" + Username);

		String Password = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password is: " + Password);

		refLoginBackOffice.fn_Verify_Login(Username, Password);

		System.out.println("Verify_Successful_Login - Completed");

		refDashboardBackOffice.Check_Element_Display();

		System.out.println("Check_Dashboard_Page_Elements_Display_Status - Completed");

		// 
	}

	@Test(groups = { "UITest", "BackOffice" })
	public void fn_Check_Dashboard_Page_Elements_Enable_Status() {

		// BaseTest.getLogger(getClass()).info("Check_Dashboard_Page_Elements_Enable_Status");

		String Username = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is:" + Username);

		String Password = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password is: " + Password);

		refLoginBackOffice.fn_Verify_Login(Username, Password);

		System.out.println("Verify_Successful_Login - Completed");

		refDashboardBackOffice.Check_Element_Enable();

		System.out.println("Check_Dashboard_Page_Elements_Enable_Status - Completed");

		// 
	}

	@Test(groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Application_Logout() {

		// BaseTest.getLogger(getClass()).info("Verify_Application_Logout");

		String Username = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is:" + Username);

		String Password = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password is: " + Password);

		refLoginBackOffice.fn_Verify_Login(Username, Password);

		System.out.println("Verify_Successful_Login - Completed");

		refDashboardBackOffice.fn_Verify_Logout_Process();

		System.out.println("Verify_Application_Logout - completed");

		// 
	}

	@Test(groups = { "FuncTest", "BackOffice" })
	public void fn_Open_Page_from_QuickSearch() {

		// BaseTest.getLogger(getClass()).info("Verify_Open_Page_from_QuickSearch");

		String Username = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is:" + Username);

		String Password = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password is: " + Password);

		refLoginBackOffice.fn_Verify_Login(Username, Password);

		System.out.println("Verify_Successful_Login - Completed");

		refDashboardBackOffice.fn_Open_Page("Product Categories");

		System.out.println("Verify_Open_Page_from_QuickSearch - completed");

		// 
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Close_Browser_Window(ITestResult result) {

		refDashboardBackOffice.fn_Verify_Logout_Process();
//		 try {
//		        if (result.getStatus() == ITestResult.FAILURE) {
//		            //BaseTest.getLogger(getClass()).info("FAIL", result.getThrowable().getMessage());
//		        }
//		    } catch (Exception e) {
//		        //BaseTest.getLogger(getClass()).info("INFO", "Failure logging issue: " + e.getMessage());
//		    }
//
////		    try {
////		        
////		    } catch (Exception e) {
////		        //BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
////		    }
//
//		    try {
//		        // ✅ Flush the report even if the test failed
//		        if (RefReport != null) {
//		            RefReport.flush();
//		        }
//		    } catch (Exception e) {
//		        System.out.println("Error flushing report: " + e.getMessage());
//		    }
//		    try {
//		        if (DriverManager.getWebDriver() != null) {
//		            DriverManager.getWebDriver().quit();
//		        }
//		    } catch (Exception e) {
//		        System.out.println("Browser quit failed: " + e.getMessage());
//		    }		
	}

}
