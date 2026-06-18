package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_ProductCategories;
import JBBackOffice.Masters.BackOffice_Products;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_Categorypage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_ProductCategories refProductCategoriesBackOffice;
	BackOffice_Products refProductsBackOffice;
	WebDriverUtility webDriverUtility;

	public BackOffice_Categorypage_UnitTest() {
		super();
	}

	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_Brand_page() {

		webDriverUtility = new WebDriverUtility();

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refProductCategoriesBackOffice = new BackOffice_ProductCategories();
		refProductsBackOffice = new BackOffice_Products();

		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Category_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Product Categories");

		// 
	}

	@Test(priority = 0, enabled = false, groups = { "UITest", "BackOffice" })
	public void fn_Verify_Category_Master_Page_AppGird_Buttons_Display_Status() {
		// BaseTest.getLogger(getClass()).info("Verify_Category_Master_Page_AppGird_Buttons_Display_Status");

		webDriverUtility.frameByIndex(3);

		refProductCategoriesBackOffice.Check_Element_Display();
		System.out.println("Verify_Category_Master_Page_AppGird_Buttons_Display_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 1, enabled = false, groups = { "UITest", "BackOffice" })
	public void fn_Verify_Category_Master_Page_AppGird_Buttons_Enable_Status() {
		// BaseTest.getLogger(getClass()).info("Verify_Category_Master_Page_AppGird_Buttons_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refProductCategoriesBackOffice.Check_Element_Enable();
		System.out.println("Verify_Category_Master_Page_AppGird_Buttons_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 2, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_ProductCategory_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_ProductCategory_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Categories";
		int intRowNumber = 2;

		String strCategoryType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSeqNo = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strFilePath = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strCategoryDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strCheckStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);

		refProductCategoriesBackOffice.fn_Verify_New_Category_Creation(strCategoryType, strCategory, strParentCategory,
				strDiscount, strSeqNo, strFilePath, strCategoryDescription, strCheckStatus);
		System.out.println("Verify_ProductCategory_Creation - Completed");

		// 
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "MultipleRecord", "BackOffice" })
	public void fn_Verify_Multiple_ProductCategory_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_Multiple_ProductCategory_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Categories";

		for (int intRowNumber = 3; intRowNumber <= 4; intRowNumber++) {

			String strCategoryType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
			String strCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
					+ GenericMethods.fnGenRandNumber(999, 1);
			String strParentCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
			String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
			String strSeqNo = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
			String strFilePath = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
			String strCategoryDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
			String strCheckStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);

			refProductCategoriesBackOffice.fn_Verify_New_Category_Creation(strCategoryType, strCategory,
					strParentCategory, strDiscount, strSeqNo, strFilePath, strCategoryDescription, strCheckStatus);

		}
		System.out.println("Verify_Export_Master_Records - Completed");
		// 
	}

	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_verify_Delete() {
		// BaseTest.getLogger(getClass()).info("Verify_Delete");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Categories";
		int intRowNumber = 1;

		String strCategoryType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strParentCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSeqNo = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strFilePath = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strCategoryDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strCheckStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);

		refProductCategoriesBackOffice.fn_Verify_New_Category_Creation(strCategoryType, strCategory, strParentCategory,
				strDiscount, strSeqNo, strFilePath, strCategoryDescription, strCheckStatus);

		refProductCategoriesBackOffice.fn_Search_And_Delete_Record_From_MasterData(strCategory);
		System.out.println("Verify_Delete - Completed");

		// 
	}

	@Test(priority = 5, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Export_Master_Records() {

		// BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refProductCategoriesBackOffice.fn_Export_Master_Records("xml");
		refProductCategoriesBackOffice.fn_Export_Master_Records("pdf");
		refProductCategoriesBackOffice.fn_Export_Master_Records("excel all columns");
		refProductCategoriesBackOffice.fn_Export_Master_Records("excel current view");
		System.out.println("Verify_Export_Master_Records - Completed");

		// 
	}

	@Test(priority = 6, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Created_Product_Categories_In_Product_Page() {

		// BaseTest.getLogger(getClass()).info("Verify_Created_Product_Categories_In_Product_Page");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Categories";
		int intRowNumber = 2;

		String strCategoryType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSeqNo = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strFilePath = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strCategoryDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strCheckStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);

		refProductCategoriesBackOffice.fn_Verify_New_Category_Creation(strCategoryType, strCategory, strParentCategory,
				strDiscount, strSeqNo, strFilePath, strCategoryDescription, strCheckStatus);
		refDashboardBackOffice.fn_Open_Page("Products");
		refProductsBackOffice.fn_Check_Created_Field_Values("Product Categories", strCategory, "Add Product");

		System.out.println("Verify_Created_Product_Categories_In_Product_Page - Completed");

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

}
