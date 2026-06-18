package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_Products;
import JBBackOffice.Masters.BackOffice_ProductsBrand;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_BrandPage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_ProductsBrand refBrandBackOffice;
	BackOffice_Products refProductsBackOffice;
	WebDriverUtility webDriverUtility;

	public BackOffice_BrandPage_UnitTest() {
		super();
	}

	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_Brand_page() {

		webDriverUtility = new WebDriverUtility();

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refBrandBackOffice = new BackOffice_ProductsBrand();
		refProductsBackOffice = new BackOffice_Products();
		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Brand_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Product Brands");

		//// 
	}

	@Test(priority = 0, enabled = true, groups = { "UITest", "BackOffice" })
	public void fn_Check_Brand_Page_Elements_Display_Status() {

		// BaseTest.getLogger(getClass()).info("Check_Brand_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);

		refBrandBackOffice.Check_Element_Display();
		System.out.println("Check_Brand_Page_Elements_Display_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		//// 
	}

	@Test(priority = 1, enabled = true, groups = { "UITest", "BackOffice" })
	public void fn_Check_Brand_Page_Elements_Enable_Status() {

		// BaseTest.getLogger(getClass()).info("Check_Brand_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refBrandBackOffice.Check_Element_Enable();
		System.out.println("Check_Brand_Page_Elements_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		//// 
	}

	@Test(priority = 2, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Brand_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_Brand_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Brands";
		int intRowNumber = 2;

		// String strBrandName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strBrandName = GenericMethods.generateBrandName();
		String strManufacturerName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strFilePathToUpload = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strBrandDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);

		refBrandBackOffice.fn_Verify_New_Brand_Creation(strBrandName, strManufacturerName, strDiscount,
				strFilePathToUpload, strBrandDescription);
		System.out.println("Verify_Brand_Creation - Completed");

		//// 
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "MultipleRecord", "BackOffice" })
	public void fn_Verify_Multiple_Brand_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_Multiple_Brand_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Brands";

		for (int intRowNumber = 3; intRowNumber <= 4; intRowNumber++) {

			// String strBrandName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
			// StrSheetName, intRowNumber, 0);
			String strBrandName = GenericMethods.generateBrandName();
			String strManufacturerName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
			String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
			String strFilePathToUpload = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
			// String strBrandDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
			// StrSheetName, intRowNumber, 4);
			String strBrandDescription = "New Brand";
			/*
			 * refBrandBackOffice.fn_Verify_New_Brand_Creation(strBrandName,
			 * strManufacturerName, strDiscount, strFilePathToUpload, strBrandDescription);
			 */
			refBrandBackOffice.newBrandCreation(strBrandName, strBrandDescription);

		}
		System.out.println("Verify_Multiple_Brand_Creation - Completed");
		//// 
	}

	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Export_Master_Records() {

		// BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refBrandBackOffice.fn_Export_Master_Records("pdf");
		refBrandBackOffice.fn_Export_Master_Records("excel all columns");
		refBrandBackOffice.fn_Export_Master_Records("excel current view");
		refBrandBackOffice.fn_Export_Master_Records("xml");

		System.out.println("Verify_Export_Master_Records - Completed");

		// //
	}

	@Test(priority = 5, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Brand_Delete_Process() {

		// BaseTest.getLogger(getClass()).info("fn_Verify_Brand_Delete_Process");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Brands";
		int intRowNumber = 1;

		// String strBrandName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		String strBrandName = GenericMethods.generateBrandName();
		String strManufacturerName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strFilePathToUpload = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		// String strBrandDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 4);
		String strBrandDescription = "New Brand";
		/*
		 * refBrandBackOffice.fn_Verify_New_Brand_Creation(strBrandName,
		 * strManufacturerName, strDiscount, strFilePathToUpload, strBrandDescription);
		 */
		refBrandBackOffice.newBrandCreation(strBrandName, strBrandDescription);

		// refBrandBackOffice.fn_Search_And_Delete_Record_From_MasterData(strBrandName);
		refBrandBackOffice.deleteCreatedBrand(strBrandName);
		System.out.println("Verify_Brand_Delete_Process - Completed");

		//// 
	}

	@Test(priority = 6, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Created_Brand_In_Product_Page() {

		// BaseTest.getLogger(getClass()).info("Verify_Created_Brand_In_Product_Page");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Brands";
		int intRowNumber = 2;

		// String strBrandName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		String strBrandName = GenericMethods.generateBrandName();
		String strManufacturerName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strFilePathToUpload = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strBrandDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);

		refBrandBackOffice.fn_Verify_New_Brand_Creation(strBrandName, strManufacturerName, strDiscount,
				strFilePathToUpload, strBrandDescription);
		refDashboardBackOffice.fn_Open_Page("Products");
		refProductsBackOffice.fn_Check_Created_Field_Values("Brand", strBrandName, "Add Product");

		System.out.println("Verify_Created_Brand_In_Product_Page - Completed");

		//// 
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
//		        refDashboardBackOffice.fn_Verify_Logout_Process();
//		    } catch (Exception e) {
//		        //BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
//		    }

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
