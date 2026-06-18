package JBBackOffice_Masters;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import reusableComponents.BaseTest;

public class BackOffice_LoginPage_UnitTest extends BaseTest{

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;;
	boolean isLoggedIn = false;
	public BackOffice_LoginPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Initialize_Driver_And_Browser() {
		
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice=new BackOffice_Dashboard();
	}

	@Test(groups = { "UITest", "BackOffice" })
	public void fn_Check_Login_Page_Elements_Display_Status() {

		//BaseTest.getLogger(getClass()).info("Check_Login_Page_Elements_Display_Status");

		refLoginBackOffice.Check_Element_Display();
		System.out.println("Check_Login_Page_Elements_Display_Status - Completed");

		//
	}

	@Test(groups = { "UITest", "BackOffice" })
	public void fn_Check_Login_Page_Elements_Enable_Status() {

		//BaseTest.getLogger(getClass()).info("Check_Login_Page_Elements_Enable_Status");

		refLoginBackOffice.Check_Element_Enable();
		System.out.println("Check_Login_Page_Elements_Enable_Status - Completed");

		//
	}

	@Test(groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Login_Restriction_Without_UsernameAndPassword() {

		//BaseTest.getLogger(getClass()).info("Verify_Login_Restriction_Without_UsernameAndPassword");

		refLoginBackOffice.fn_Login_Restriction_Without_UsernameAndPassword();
		System.out.println("Verify_Login_Restriction_Without_UsernameAndPassword - Completed");

		//
	}

	@Test(groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Login_Restriction_Without_Password() {

		//BaseTest.getLogger(getClass()).info("Verify_Login_Restriction_Without_Password");

		String Username = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");

		refLoginBackOffice.fn_Login_Restriction_Without_Password(Username);

		System.out.println("Verify_Login_Restriction_Without_Password - Completed");

		//
	}

	@Test(groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Login_Restriction_Without_Username() {

		//BaseTest.getLogger(getClass()).info("Verify_Login_Restriction_Without_Username");

		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");

		refLoginBackOffice.fn_Login_Restriction_Without_Username(Password);

		System.out.println("Verify_Login_Restriction_Without_Username - Completed");

		//
	}

	@Test(groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Login() {

		//BaseTest.getLogger(getClass()).info("Verify_Successful_Login");

		String Username = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is:" + Username);

		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password is: " + Password);

		refLoginBackOffice.fn_Verify_Login(Username, Password);
		isLoggedIn = true;
		System.out.println("Verify_Successful_Login - Completed");
		refDashboardBackOffice.fn_Verify_Logout_Process();

		//
	}

//	@AfterMethod(alwaysRun = true)
//	public void fn_Close_Browser_Window(ITestResult result) {
//		
//		try {
//	        if (isLoggedIn) {
//	           
//	            refDashboardBackOffice.fn_Verify_Logout_Process();
//	        } else {
//	            System.out.println("Login not performed — skipping logout.");
//	        }
//	    }
//		catch (Exception e) {
//			BaseTest.getErrorLogger().error("failed to logout");
//		}
//	}
//		finally {
//	        DriverManager.getWebDriver().quit();
//	    }
	

//		 try {
//		        if (result.getStatus() == ITestResult.FAILURE) {
//		            //BaseTest.getLogger(getClass()).info("FAIL", result.getThrowable().getMessage());
//		        }
//		    } catch (Exception e) {
//		        //BaseTest.getLogger(getClass()).info("INFO", "Failure logging issue: " + e.getMessage());
//		    }
//
//		    try {
//		        refDashboardBackOffice.fn_Verify_Logout_Process();
//		    } catch (Exception e) {
//		        //BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
//		    }
//
//		    try {
//		        // ✅ Flush the report even if the test failed
//		        if (RefReport != null) {
//		            RefReport.flush();
//		        }
//		    } catch (Exception e) {
//		        System.out.println("Error flushing report: " + e.getMessage());
//		    }
//
//		    try {
//		        if (DriverManager.getWebDriver() != null) {
//		            DriverManager.getWebDriver().quit();
//		        }
//		    } catch (Exception e) {
//		        System.out.println("Browser quit failed: " + e.getMessage());
//		    }
	

}
