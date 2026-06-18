package JBBackOffice_Retail;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import reusableComponents.BaseTest;

public class BackOffice_Retail_Login_UnitTest extends BaseTest {

	public BackOffice_Retail_Login_UnitTest() {
		super();
	}

	BackOffice_Retail_Login reflogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;

	@BeforeMethod
	public void fn_Login_And_Open_GiftVouchers_Page() {

		reflogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		BaseTest.getLogger(getClass()).info("Login_And_Open_GiftVouchers_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		// refBackOfficeDashBoard.fn_login_And_Open_Page("Gift Vouchers");
		// DriverManager.getWebDriver().switchTo().frame("SAL_GiftVouchers");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_GiftVouchers_Page-Completed**********************");

	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		// DriverManager.getWebDriver().switchTo().defaultContent();
		try {
			// refBackOfficeDashBoard.fn_Logout_Application();
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}

	}

	@Test
	public void fn_Verifly_LoginPage_ElementEnabled() {
		BaseTest.getLogger(getClass()).info("Verifly_LoginPage_ElementEnabled");

		reflogin.fnCheckElement_Enabled();
		System.out.println("Verifly_LoginPage_ElementEnabled_Completed");

	}

	@Test
	public void fn_Verifly_LoginPage_ElementDisplay() {
		BaseTest.getLogger(getClass()).info("Verifly_LoginPage_ElementDisplay");
		reflogin.fnCheckElement_Display();
		System.out.println("Verifly_LoginPage_ElementDisplay_Completed ");

	}

	@Test
	public void fn_Verifly_LoginPage_WithOut_UserNameAndPassword() {
		BaseTest.getLogger(getClass()).info("Verifly_LoginPage_WithOut_UserNameAndPassword");
		reflogin.fnLoginWithOut_UserNameAndPassword();
		boolean ActualValue = reflogin.fnLoginWithOut_UserNameAndPassword();
		Assert.assertEquals(ActualValue, true);
		System.out.println("Verifly_LoginPage_WithOut_UserNameAndPassword-Completed");

	}

	@Test
	public void fn_Verifly_LoginPage_WithOut_UserName() {
		BaseTest.getLogger(getClass()).info("Verifly_LoginPage_WithOut_UserName");
		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Password");

		reflogin.fnLoginWithOut_UserName(Password);
		boolean ActualValue = reflogin.fnLoginWithOut_UserName(Password);
		Assert.assertEquals(ActualValue, true);
		System.out.println("Verifly_LoginPage_WithOut_UserName-Completed");

	}

	@Test
	public void fn_Verifly_LoginPage_WithOut_Password() {
		BaseTest.getLogger(getClass()).info("Verifly_LoginPage_WithOut_Password");
		String UserName = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");

		reflogin.fnLoginWithOut_Password(UserName);
		boolean actualValue = reflogin.fnLoginWithOut_Password(UserName);
		Assert.assertEquals(actualValue, true);
		System.out.println("Verify_Successful_Login - Completed");

	}

	@Test
	public void fn_Verifly_Login() {
		BaseTest.getLogger(getClass()).info("Verify_Successful_Login");

		String UserName = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is : " + UserName);
		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		reflogin.fnVerifly_Login(UserName, Password);
		boolean ActualValue = reflogin.fnVerifly_Login(UserName, Password);
		// Assert.assertEquals(actual, expected);
		Assert.assertEquals(ActualValue, true);
		System.out.println("Verifly_LoginPage_WithOut_UserName-Completed");

	}

	@Test
	public void checking_RecoveryPasswordLink_In_LoginPage() {
		BaseTest.getLogger(getClass()).info("checking_RecoveryPasswordLink_In_LoginPage");
		String strRecoveryMail = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		String strMsg = reflogin.check_Recovery_Password(strRecoveryMail);
		Assert.assertEquals(strMsg.trim(), "Password retrieval details have been sent to your configured email ID.");
		BaseTest.getLogger(getClass()).info("checking_RecoveryPasswordLink_In_LoginPage_Done");
		System.out.println("checking_RecoveryPasswordLink_In_LoginPage");

	}
}
