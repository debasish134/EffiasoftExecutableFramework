package JBBackOffice_Retail;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_PaymentTerms;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_PaymentTerms_UnitTest extends BaseTest {
	public BackOffice_Retail_PaymentTerms_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_PaymentTerms refPaymentTerms;

	@BeforeMethod
	public void login_And_Open_PaymentTerms_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refPaymentTerms = new BackOffice_Retail_PaymentTerms();
		BaseTest.getLogger(getClass()).info("login_And_Open_PaymentTerms_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Payment Terms");
		DriverManager.getWebDriver().switchTo().frame("COM_PaymentTerms");
		BaseTest.getLogger(getClass())
				.info("************login_And_Open_PaymentTerms_Page-Completed**********************");

	}

	@Test
	public void create_PaymentTerms_With_Discount() {
		BaseTest.getLogger(getClass()).info("create_PaymentTerms_With_Discount");
		BaseTest.getLogger(getClass()).info("************create_PaymentTerms_With_Discount**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "PaymentTerms";
		int intRowNumber = 1;

		String strPaymentTerms = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		refPaymentTerms.click_On_Add_Button();
		refPaymentTerms.create_PaymentTerms(strPaymentTerms, strDays, strDiscountName);
		refPaymentTerms.click_On_Save_Button();
		GenericMethods.fnwait(4);
		refPaymentTerms.click_On_Close_Button();
		GenericMethods.fnwait(4);
		boolean actual = refPaymentTerms.check_PaymentTerms(strPaymentTerms);

		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_PaymentTerms_With_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_PaymentTerms_With_Discount");

	}

	@Test
	public void create_PaymentTerms_With_Discount_For_SalesInvoice() {
		BaseTest.getLogger(getClass()).info("create_PaymentTerms_With_Discount_For_SalesInvoice");
		BaseTest.getLogger(getClass()).info("************create_PaymentTerms_With_Discount**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "PaymentTerms";
		int intRowNumber = 2;
		String strPaymentTerms = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		refPaymentTerms.click_On_Add_Button();
		refPaymentTerms.create_PaymentTerms(strPaymentTerms, strDays, strDiscountName);
		refPaymentTerms.click_On_Save_Button();
		GenericMethods.fnwait(4);
		refPaymentTerms.click_On_Close_Button();
		GenericMethods.fnwait(4);
		boolean actual = refPaymentTerms.check_PaymentTerms(strPaymentTerms);

		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_PaymentTerms_With_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_PaymentTerms_With_Discount");

	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		DriverManager.getWebDriver().switchTo().defaultContent();
		try {
			refBackOfficeDashBoard.fn_Logout_Application();
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}

	}

}
