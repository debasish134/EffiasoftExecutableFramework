package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_MeasurementUnit;
import JBBackOffice.Masters.BackOffice_Products;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_MeasurementUnitPage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_MeasurementUnit refMeasurementUnitBackOffice;
	BackOffice_Products refProductsBackOffice;
	WebDriverUtility webDriverUtility;

	public BackOffice_MeasurementUnitPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Do_Login_And_Open_Brand_page() {

		webDriverUtility = new WebDriverUtility();

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refMeasurementUnitBackOffice = new BackOffice_MeasurementUnit();
		refProductsBackOffice = new BackOffice_Products();
		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Brand_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Measurement Units");

		// 
	}

	@Test(priority = 0, enabled = true, groups = { "UITesting", "BackOffice" })
	public void fn_Check__Measurement_Unit_Page_Elements_Display_Status() {

		// BaseTest.getLogger(getClass()).info("Check__Measurement_Unit_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);

		refMeasurementUnitBackOffice.Check_Element_Display();
		System.out.println("Check_Measurement_Unit_Page_Elements_Display_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 1, enabled = true, groups = { "UITesting", "BackOffice" })
	public void fn_Check__Measurement_Unit_Page_Elements_Enable_Status() {
		// BaseTest.getLogger(getClass()).info("Check__Measurement_Unit_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refMeasurementUnitBackOffice.Check_Element_Enable();
		System.out.println("Check_Measurement_Unit_Page_Elements_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 2, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_verify_MeasurementUnits_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_MeasurementUnits_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 2;

		// String strUnitCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBaseUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strFactor = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strUQC = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strCheckBoxAllowFractionalStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName,
				intRowNumber, 5);
		String strCheckBoxActiveStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);

		refMeasurementUnitBackOffice.fn_Verify_New_MeasurementUnits_Creation(strUnitCode, strUnit, strBaseUnit,
				strFactor, strUQC, strCheckBoxAllowFractionalStatus, strCheckBoxActiveStatus);
		System.out.println("Verify_MeasurementUnits_Creation - Completed");

		// 
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "MultipleRecord", "BackOffice" })
	public void fn_Verify_Multiple_Brand_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_Multiple_MeasurementUnits_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";

		for (int intRowNumber = 3; intRowNumber <= 4; intRowNumber++) {

			// String strUnitCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
			// StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
			String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
			String strUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
					+ GenericMethods.fnGenRandNumber(999, 1);
			String strBaseUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
			String strFactor = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
			String strUQC = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
			String strCheckBoxAllowFractionalStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName,
					intRowNumber, 5);
			String strCheckBoxActiveStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber,
					6);

			refMeasurementUnitBackOffice.fn_Verify_New_MeasurementUnits_Creation(strUnitCode, strUnit, strBaseUnit,
					strFactor, strUQC, strCheckBoxAllowFractionalStatus, strCheckBoxActiveStatus);
			System.out.println("Verify_MeasurementUnits_Creation - Completed");

		}
		System.out.println("Verify_Multiple_MeasurementUnits_Creation - Completed");
		// 
	}

	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Delete_process() {

		// BaseTest.getLogger(getClass()).info("Verify_Delete_process");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 1;

		// String strUnitCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBaseUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strFactor = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strUQC = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strCheckBoxAllowFractionalStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName,
				intRowNumber, 5);
		String strCheckBoxActiveStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);

		refMeasurementUnitBackOffice.fn_Verify_New_MeasurementUnits_Creation(strUnitCode, strUnit, strBaseUnit,
				strFactor, strUQC, strCheckBoxAllowFractionalStatus, strCheckBoxActiveStatus);

		refMeasurementUnitBackOffice.fn_Search_And_Delete_Record_From_MasterData(strUnitCode);

		System.out.println("Verify_Delete_process - Completed");
		// 
	}

	@Test(priority = 5, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Export_Master_Records() {

		// BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refMeasurementUnitBackOffice.fn_Export_Master_Records("pdf");
		refMeasurementUnitBackOffice.fn_Export_Master_Records("excel all columns");
		refMeasurementUnitBackOffice.fn_Export_Master_Records("excel current view");
		refMeasurementUnitBackOffice.fn_Export_Master_Records("xml");
		System.out.println("Verify_Export_Master_Records - Completed");

		// 
	}

	@Test(priority = 6, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Created_Product_Unit_In_Product_Page() {

		// BaseTest.getLogger(getClass()).info("Verify_Created_Product_Categories_In_Product_Page");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 2;

		// String strUnitCode = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBaseUnit = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strFactor = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strUQC = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strCheckBoxAllowFractionalStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName,
				intRowNumber, 5);
		String strCheckBoxActiveStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);

		refMeasurementUnitBackOffice.fn_Verify_New_MeasurementUnits_Creation(strUnitCode, strUnit, strBaseUnit,
				strFactor, strUQC, strCheckBoxAllowFractionalStatus, strCheckBoxActiveStatus);

		refDashboardBackOffice.fn_Open_Page("Products");

		refProductsBackOffice.fn_Check_Created_Field_Values("Unit", strUnit, "Add Product");

		System.out.println("Verify_Created_MeasurementUnit_In_Product_Page - Completed");

		// 
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		try {
			refDashboardBackOffice.fn_Verify_Logout_Process();
		} catch (Exception e) {
			// BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}
	}

}
