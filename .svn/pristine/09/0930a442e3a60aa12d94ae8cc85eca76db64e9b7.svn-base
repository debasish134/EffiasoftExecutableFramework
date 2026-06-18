package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_PriceCatalogs;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_PriceCatalogsPage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_PriceCatalogs refPriceCatalogsBackOffice;
	WebDriverUtility webDriverUtility;
	 
	

	public BackOffice_PriceCatalogsPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Do_Login_And_Open_Brand_page() {
		webDriverUtility=new WebDriverUtility();
		 

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refPriceCatalogsBackOffice = new BackOffice_PriceCatalogs();
		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Price Catalogs_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Price Catalogs");

		// 
	}

	@Test(priority = 1, enabled = true, groups = { "UITesting", "BackOffice" })
	public void fn_Verify_AppGird_Buttons_Display_Status() {
		// BaseTest.getLogger(getClass()).info("Check_PriceCatalog_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);

		refPriceCatalogsBackOffice.Check_Element_Display();
		System.out.println("Check_PriceCatalog_Page_Elements_Display_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 2, enabled = true, groups = { "UITesting", "BackOffice" })
	public void fn_Verify_AppGird_Buttons_Enable_Status() {
		// BaseTest.getLogger(getClass()).info("Check_PriceCatalog_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refPriceCatalogsBackOffice.Check_Element_Enable();
		System.out.println("Check_PriceCatalog_Page_Elements_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_PriceCatalogs_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_PriceCatalogs_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		int intRowNumber = 1;

		String strPriceCatalogName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		// String strRoundingMethod = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 1);
		String strRoundingMethod = "Avg. Sales Price";
		String strFactor = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strBasePriceCatalog = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String dateValidFrom = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);

		String dateValidTo = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strPriceCatalogRemarks = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strPriceCatalogCode = GenericMethods.fnGenRandNumber(999, 1);
		String chkStatusSalesPriceCatalog = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String chkStatusPurchasePriceCatalog = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber,
				4);

		refPriceCatalogsBackOffice.fn_Verify_New_PriceCatalog_Creations(strPriceCatalogName, strRoundingMethod,
				strFactor, strBasePriceCatalog, dateValidFrom, dateValidTo, strPriceCatalogRemarks, strPriceCatalogCode,
				chkStatusSalesPriceCatalog, chkStatusPurchasePriceCatalog);
		System.out.println("Verify_PriceCatalogs_Creation - Completed");

		// 
	}

	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Export_Master_Records() {

		// BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refPriceCatalogsBackOffice.fn_Export_Master_Records("pdf");
		refPriceCatalogsBackOffice.fn_Export_Master_Records("excel");
		refPriceCatalogsBackOffice.fn_Export_Master_Records("xml");

		System.out.println("Verify_Export_Master_Records - Completed");

		// 
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		
		 try {
		        refDashboardBackOffice.fn_Verify_Logout_Process();
		    } catch (Exception e) {
		        //BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		    	BaseTest.getErrorLogger().error("Failed to logout from app");
		    }
	}

}
