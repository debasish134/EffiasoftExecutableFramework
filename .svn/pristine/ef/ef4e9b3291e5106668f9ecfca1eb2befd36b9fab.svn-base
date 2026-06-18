package JBBackOffice_Masters;


import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_AdjustmentsTypes;
import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_AdjustmentsTypes_UnitTest extends BaseTest {

	/*
	 * Pending list: Verify created adjustment is showing in respective pages
	 * (transaction/master)
	 */
	
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_AdjustmentsTypes refAdjustmentsTypesBackOffice;
	WebDriverUtility webDriverUtility;
	public BackOffice_AdjustmentsTypes_UnitTest() {
		super();
	}

//	@BeforeSuite
//	public void fn_Start_Report_Initialization() {
//		fnInitializeReport();
//	}

	/*@BeforeClass
	public void fn_Initialize_Driver_And_Browser() {
		
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refAdjustmentsTypesBackOffice = new BackOffice_AdjustmentsTypes();
	}*/

	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_Adjustment_Types_page() {

		//
		webDriverUtility=new WebDriverUtility();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refAdjustmentsTypesBackOffice = new BackOffice_AdjustmentsTypes();
		////BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Adjustment_Types_page");
  	 

      try {
    	  refDashboardBackOffice.fn_Login_And_Open_Page("Adjustment Types");
    	  BaseTest.getLogger(BackOffice_AdjustmentsTypes_UnitTest.class).info("login happen and Adjustment_Types_page opened");
    	  GenericMethods.fnwait(50);
	} catch (Exception e) {
		BaseTest.getErrorLogger().error("failed to login to app");
		throw e;
	}
		

		////
	}

	@Test(priority = 0, enabled = true, groups = { "UITest", "BackOffice" })
	public void fn_Check_AdjustmentsTypes_Page_Elements_Display_Status() {

		////BaseTest.getLogger(getClass()).info("Check_AdjustmentsTypes_Page_Elements_Display_Status");

		//webDriverUtility.frameByIndex(3);
		webDriverUtility.frameByIndex(3);
		
		try {
			refAdjustmentsTypesBackOffice.Check_Element_Display();
			System.out.println("");
	    	  BaseTest.getLogger(BackOffice_AdjustmentsTypes_UnitTest.class).info("Check_AdjustmentsTypes_Page_Elements_Display_Status - Completed");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Elements are not displayed");
		}
		

		//DriverManager.getWebDriver().switchTo().parentFrame();
		webDriverUtility.parentFrame();

		////
	}

	@Test(priority = 1, enabled = true, groups = { "UITest", "BackOffice" })
	public void fn_Check_AdjustmentsTypes_Page_Elements_Enable_Status() {

		//BaseTest.getLogger(getClass()).info("Check_AdjustmentsTypes_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refAdjustmentsTypesBackOffice.Check_Element_Enable();
		System.out.println("Check_AdjustmentsTypes_Page_Elements_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 2, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_AdjustmentsTypes_Creation() {

		//BaseTest.getLogger(getClass()).info("Verify_AdjustmentsTypes_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Adjustment Types";
		int intRowNumber = 2;

		//String strAdjustmentType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		//String strStockInOut = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		//String strAdjustmentTypeCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		
		
		String strAdjustmentType =ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strStockInOut =ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strAdjustmentTypeCode =ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);

		//System.out.println(strAdjustmentType+"\n"+strStockInOut+"\n"+strAdjustmentTypeCode);
		refAdjustmentsTypesBackOffice.newAdjustmentTypeCreation(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);
		System.out.println("Verify_AdjustmentTypes_Creation - Completed");

		//
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "MultipleRecord", "BackOffice" })
	public void fn_Verify_Multiple_AdjustmentTypes_Creation() {

		//BaseTest.getLogger(getClass()).info("Verify_Multiple_AdjustmentTypes_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Adjustment Types";

		for (int intRowNumber = 3; intRowNumber <= 4; intRowNumber++) {

			String strAdjustmentType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
			String strStockInOut = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
			String strAdjustmentTypeCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);

			refAdjustmentsTypesBackOffice.newAdjustmentTypeCreation(strAdjustmentType, strStockInOut,
					strAdjustmentTypeCode);
		}
		System.out.println("Verify_Multiple_AdjustmentTypes_Creation - Completed");
		//
	}
	
	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Export_Master_Records() {

		//BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refAdjustmentsTypesBackOffice.fn_Export_Master_Records("pdf");
		refAdjustmentsTypesBackOffice.fn_Export_Master_Records("excel all columns");
		refAdjustmentsTypesBackOffice.fn_Export_Master_Records("excel current view");
		refAdjustmentsTypesBackOffice.fn_Export_Master_Records("xml");

		System.out.println("Verify_Export_Master_Records - Completed");
		
		//
	}

	@Test(priority = 5, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_AdjustmentTypes_Delete_Process() {

		//BaseTest.getLogger(getClass()).info("Verify_Multiple_Delete_AdjustmentTypes");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Adjustment Types";
		int intRowNumber = 1;
		
		String strAdjustmentType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strStockInOut = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strAdjustmentTypeCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);

		refAdjustmentsTypesBackOffice.newAdjustmentTypeCreation(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);

		refAdjustmentsTypesBackOffice.fn_Search_And_Delete_Record_From_MasterDataGrid(strAdjustmentType);
		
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
//		    	//BaseTest.getLogger(getClass()).info("INFO", "Failure logging issue: " + e.getMessage());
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
//		    try {
//		        if (DriverManager.getWebDriver() != null) {
//		            DriverManager.getWebDriver().quit();
//		        }
//		    } catch (Exception e) {
//		        System.out.println("Browser quit failed: " + e.getMessage());
//		    }	
	}

/*	@AfterClass
	public void fnCloseTest() {
		DriverManager.getWebDriver().close();
	}*/

}
