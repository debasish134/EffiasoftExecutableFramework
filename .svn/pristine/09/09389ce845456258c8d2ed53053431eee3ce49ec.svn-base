package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_DiscountRules;
import JBBackOffice.Masters.BackOffice_Login;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_DiscountRulesPage_UnitTest extends BaseTest{

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_DiscountRules refDiscountRulesBackOffice;
	WebDriverUtility webDriverUtility;
	 
	 

	public BackOffice_DiscountRulesPage_UnitTest() {
		super();
	}


	@BeforeMethod
	public void fn_Do_Login_And_Open_DiscountRules_page() {
		webDriverUtility=new WebDriverUtility();

		
		//BaseTest.getLogger(getClass()).info("Do_Login_And_Open_DiscountRules_page");
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refDiscountRulesBackOffice = new BackOffice_DiscountRules();
		refDashboardBackOffice.fn_Login_And_Open_Page("Discount Rules");

		//
	}

	@Test(priority = 0, enabled = false, groups = { "UITest", "BackOffice" })
	public void fn_Check_DiscountRules_Page_Elements_Display_Status() {

		//BaseTest.getLogger(getClass()).info("Check_DiscountRules_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);

		refDiscountRulesBackOffice.Check_Element_Display();
		System.out.println("Check_DiscountRules_Page_Elements_Display_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 1, enabled = false, groups = { "UITest", "BackOffice" })
	public void fn_Check_DiscountRules_Page_Elements_Enable_Status() {

		//BaseTest.getLogger(getClass()).info("Check_DiscountRules_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refDiscountRulesBackOffice.Check_Element_Enable();
		System.out.println("Check_DiscountRules_Page_Elements_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 2, enabled = false, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_DiscountRules_Creation() {

		//BaseTest.getLogger(getClass()).info("Verify_DiscountRules_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Discount Rules";
		int intRowNumber = 2;

		String strRuleType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strDiscountName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
		//String strPromoCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2)+GenericMethods.generateCouponCode(10);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strPercentage = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);
		String strMaximumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String strChkActiveStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);

		refDiscountRulesBackOffice.fn_Verify_New_DiscountRules_Creation(strRuleType, strDiscountName, strPromoCode,
				strSalesQuantity, strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount,
				strMaximumInvoiceAmount, strChkActiveStatus);
		System.out.println("Verify_DiscountRules_Creation - Completed");

		//
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "MultipleRecord", "BackOffice" })
	public void fn_Verify_Multiple_DiscountRules_Creation() {

		//BaseTest.getLogger(getClass()).info("Verify_DiscountRules_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Discount Rules";

		for (int intRowNumber = 3; intRowNumber <= 4; intRowNumber++) {

			String strRuleType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
			String strDiscountName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
			//String strPromoCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2)+GenericMethods.generateCouponCode(10);
			String strPromoCode = GenericMethods.generateCouponCode(10);
			String strSalesQuantity = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
			String strDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
			String strFixedAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
			String strPercentage = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
			String strMinimumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber,
					7);
			String strMaximumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber,
					8);
			String strChkActiveStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);

			refDiscountRulesBackOffice.fn_Verify_New_DiscountRules_Creation(strRuleType, strDiscountName, strPromoCode,
					strSalesQuantity, strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount,
					strMaximumInvoiceAmount, strChkActiveStatus);
		}
		System.out.println("Verify_DiscountRules_Creation - Completed");
		//
	}

	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Export_Master_Records() {

		//BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refDiscountRulesBackOffice.fn_Export_Master_Records("pdf");
		refDiscountRulesBackOffice.fn_Export_Master_Records("excel all columns");
		refDiscountRulesBackOffice.fn_Export_Master_Records("excel current view");
		refDiscountRulesBackOffice.fn_Export_Master_Records("xml");

		System.out.println("Verify_Export_Master_Records - Completed");

		//
	}

	@Test(priority = 5, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_LoyaltyType_Delete_Process() {

		//BaseTest.getLogger(getClass()).info("Verify_LoyaltyType_Delete_Process");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Discount Rules";
		int intRowNumber = 1;

		String strRuleType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strDiscountName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
		//String strPromoCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strPercentage = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);
		String strMaximumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String strChkActiveStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);

		refDiscountRulesBackOffice.fn_Verify_New_DiscountRules_Creation(strRuleType, strDiscountName, strPromoCode,
				strSalesQuantity, strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount,
				strMaximumInvoiceAmount, strChkActiveStatus);
		
		GenericMethods.fnwait(10);

		refDiscountRulesBackOffice.fn_Search_And_Delete_Record_From_MasterData(strDiscountName);

		System.out.println("Verify_LoyaltyType_Delete_Process - Completed");

		//
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		refDashboardBackOffice.fn_Verify_Logout_Process();

//		try {
//			if (result.getStatus() == ITestResult.FAILURE) {
//				//BaseTest.getLogger(getClass()).info("FAIL", result.getThrowable().getMessage());
//			}
//		} catch (Exception e) {
//			//BaseTest.getLogger(getClass()).info("INFO", "Failure logging issue: " + e.getMessage());
//		}
//
//		try {
//		} catch (Exception e) {
//			//BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
//		}
//
//		try {
//			// ✅ Flush the report even if the test failed
//			if (RefReport != null) {
//				RefReport.flush();
//			}
//		} catch (Exception e) {
//			System.out.println("Error flushing report: " + e.getMessage());
//		}
//		try {
//			if (DriverManager.getWebDriver() != null) {
//				DriverManager.getWebDriver().quit();
//			}
//		} catch (Exception e) {
//			System.out.println("Browser quit failed: " + e.getMessage());
//		}
	}

//	@AfterClass
//	public void fn_Close_Browser_Window() {
//		DriverManager.getWebDriver().close();
//	}

	
}
