package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_CustomerSegments;
import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_CustomerSegmentsPage_UnitTest extends BaseTest {

	/*
	 * Pending list: Verify created customer segment is showing in respective pages
	 * (transaction/master)
	 */

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_CustomerSegments refCustomerSegmentsBackOffice;
	WebDriverUtility webDriverUtility;

	public BackOffice_CustomerSegmentsPage_UnitTest() {
		super();
	}

//	@BeforeClass
//	public void fnInitializetest() {
//		
//		refLoginBackOffice = new BackOffice_Login();
//		refDashboardBackOffice = new BackOffice_Dashboard();
//		
//	}

	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_Brand_page() {

		webDriverUtility = new WebDriverUtility();

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refCustomerSegmentsBackOffice = new BackOffice_CustomerSegments();
		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Customer Segments_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Customer Segments");

		//// 
	}

	@Test(priority = 0, enabled = false, groups = { "UITest", "BackOffice" })
	public void fn_Verify_CustomerSegment_Master_Page_AppGird_Buttons_Display_Status() {
		// BaseTest.getLogger(getClass()).info("Verify_CustomerSegment_Master_Page_AppGird_Buttons_Display_Status");

		webDriverUtility.frameByIndex(3);

		refCustomerSegmentsBackOffice.Check_Element_Display();
		System.out.println("Verify_CustomerSegment_Master_Page_AppGird_Buttons_Display_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 1, enabled = false, groups = { "UITest", "BackOffice" })
	public void fn_Verify_CustomerSegment_Master_Page_AppGird_Buttons_Enable_Status() {
		// BaseTest.getLogger(getClass()).info("Verify_CustomerSegment_Master_Page_AppGird_Buttons_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refCustomerSegmentsBackOffice.Check_Element_Enable();
		System.out.println("Verify_CustomerSegment_Master_Page_AppGird_Buttons_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 2, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_CustomerSegment_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_CustomerSegment_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Segments";
		int intRowNumber = 2;

		String strSegment = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strBusinessType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);

		refCustomerSegmentsBackOffice.fn_Verify_New_CustomerSegment_Creation(strSegment, strBusinessType);
		System.out.println("Verify_CustomerSegment_Creation - Completed");

		// 
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Multiple_CustomerSegment_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_Multiple_CustomerSegment_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Segments";

		for (int intRowNumber = 3; intRowNumber <= 4; intRowNumber++) {

			String strSegment = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);;
			String strBusinessType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);

			refCustomerSegmentsBackOffice.fn_Verify_New_CustomerSegment_Creation(strSegment, strBusinessType);
		}
		System.out.println("Verify_Multiple_CustomerSegment_Creation - Completed");
		// 
	}

	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_verify_Delete() {
		// BaseTest.getLogger(getClass()).info("Verify_Delete");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Segments";
		int intRowNumber = 1;

		String strSegment = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);;
		String strBusinessType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);

		refCustomerSegmentsBackOffice.fn_Verify_New_CustomerSegment_Creation(strSegment, strBusinessType);

		refCustomerSegmentsBackOffice.fn_Search_And_Delete_Record_From_MasterData(strSegment);
		System.out.println("Verify_Delete - Completed");

		// 
	}

	@Test(priority = 5, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Export_Master_Records() {

		// BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refCustomerSegmentsBackOffice.fn_Export_Master_Records("pdf");
		refCustomerSegmentsBackOffice.fn_Export_Master_Records("excel all columns");
		refCustomerSegmentsBackOffice.fn_Export_Master_Records("excel current view");
		refCustomerSegmentsBackOffice.fn_Export_Master_Records("xml");
		System.out.println("Verify_Export_Master_Records - Completed");

		// 
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		
        refDashboardBackOffice.fn_Verify_Logout_Process();

//		 try {
//		        if (result.getStatus() == ITestResult.FAILURE) {
//		            //BaseTest.getLogger(getClass()).info("FAIL", result.getThrowable().getMessage());
//		        }
//		    } catch (Exception e) {
//		        //BaseTest.getLogger(getClass()).info("INFO", "Failure logging issue: " + e.getMessage());
//		    }
//
//		    try {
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
//		    try {
//		        if (DriverManager.getWebDriver() != null) {
//		            DriverManager.getWebDriver().quit();
//		        }
//		    } catch (Exception e) {
//		        System.out.println("Browser quit failed: " + e.getMessage());
//		    }		
//
//	
	}

	
}
