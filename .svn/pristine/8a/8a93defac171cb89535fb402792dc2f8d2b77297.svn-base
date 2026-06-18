package JBBackOffice_Masters;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_LoyaltyTypes;
import commonClass.ApplicationVariables;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_LoyaltyTypesPage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_LoyaltyTypes refLoyaltyTypesBackOffice;
	WebDriverUtility webDriverUtility;

	public BackOffice_LoyaltyTypesPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fn_Do_Login_And_Open_LoyaltyType_page() {
		webDriverUtility = new WebDriverUtility();

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refLoyaltyTypesBackOffice = new BackOffice_LoyaltyTypes();
		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_LoyaltyType_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Loyalty Types");

		// 
	}

	@Test(priority = 0, enabled = true, groups = { "UITest", "BackOffice" })
	public void fn_Check_LoyaltyType_Page_Elements_Display_Status() {

		// BaseTest.getLogger(getClass()).info("Check_LoyaltyType_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);

		refLoyaltyTypesBackOffice.Check_Element_Display();
		System.out.println("Check_LoyaltyType_Page_Elements_Display_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 1, enabled = true, groups = { "UITest", "BackOffice" })
	public void fn_Check_LoyaltyType_Page_Elements_Enable_Status() {

		// BaseTest.getLogger(getClass()).info("Check_LoyaltyType_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refLoyaltyTypesBackOffice.Check_Element_Enable();
		System.out.println("Check_LoyaltyType_Page_Elements_Enable_Status - Completed");

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 2, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_LoyaltyType_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_LoyaltyType_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Loyalty Types";
		int intRowNumber = 7;

		String strLoyaltyType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strReedemAmountPerPoint = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strJoiningBonus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strMinimuAmountSpentForJoiningBonus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName,
				intRowNumber, 5);
		String strValidForDays = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);
		String strMaxRedeemPoints = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String strMinimumRedeemPoints = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String strStartDateTime = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		String strEndDateTime = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 11);
		String strValidityDate = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 12);
		String strDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 13);
		String strDefaultStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 14);
		String strIsAddOnStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 15);
		String strIsGroupSchemeStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 16);

		refLoyaltyTypesBackOffice.fn_Verify_New_LoyaltyType_Creation(strLoyaltyType, strReedemAmountPerPoint,
				strOrderAmountPerPoint, strDiscountName, strJoiningBonus, strMinimuAmountSpentForJoiningBonus,
				strValidForDays, strMinimumInvoiceAmount, strMaxRedeemPoints, strMinimumRedeemPoints, strStartDateTime,
				strEndDateTime, strValidityDate, strDescription, strDefaultStatus, strIsAddOnStatus,
				strIsGroupSchemeStatus);
		System.out.println("Verify_LoyaltyType_Creation - Completed");

		// 
	}

	@Test(priority = 3, enabled = true, groups = { "FuncTest", "MultipleRecord", "BackOffice" })
	public void fn_Verify_Multiple_LoyaltyType_Creation() {

		// BaseTest.getLogger(getClass()).info("Verify_LoyaltyType_Creation");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Loyalty Types";

		for (int intRowNumber = 3; intRowNumber <= 4; intRowNumber++) {

			String strLoyaltyType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
			String strReedemAmountPerPoint = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber,
					1);
			String strOrderAmountPerPoint = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
			String strDiscountName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
			String strJoiningBonus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
			String strMinimuAmountSpentForJoiningBonus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName,
					intRowNumber, 5);
			String strValidForDays = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
			String strMinimumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber,
					7);
			String strMaxRedeemPoints = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
			String strMinimumRedeemPoints = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
			String strStartDateTime = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
			String strEndDateTime = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 11);
			String strValidityDate = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 12);
			String strDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 13);
			String strDefaultStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 14);
			String strIsAddOnStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 15);
			String strIsGroupSchemeStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber,
					16);

			refLoyaltyTypesBackOffice.fn_Verify_New_LoyaltyType_Creation(strLoyaltyType, strReedemAmountPerPoint,
					strOrderAmountPerPoint, strDiscountName, strJoiningBonus, strMinimuAmountSpentForJoiningBonus,
					strValidForDays, strMinimumInvoiceAmount, strMaxRedeemPoints, strMinimumRedeemPoints,
					strStartDateTime, strEndDateTime, strValidityDate, strDescription, strDefaultStatus,
					strIsAddOnStatus, strIsGroupSchemeStatus);
		}
		System.out.println("Verify_LoyaltyType_Creation - Completed");
		// 
	}

	@Test(priority = 4, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_Export_Master_Records() {

		// BaseTest.getLogger(getClass()).info("Verify_Export_Master_Records");

		refLoyaltyTypesBackOffice.fn_Export_Master_Records("pdf");
		refLoyaltyTypesBackOffice.fn_Export_Master_Records("excel all columns");
		refLoyaltyTypesBackOffice.fn_Export_Master_Records("excel current view");
		refLoyaltyTypesBackOffice.fn_Export_Master_Records("xml");

		System.out.println("Verify_Export_Master_Records - Completed");

		// 
	}

	@Test(priority = 5, enabled = true, groups = { "FuncTest", "BackOffice" })
	public void fn_Verify_LoyaltyType_Delete_Process() {

		// BaseTest.getLogger(getClass()).info("Verify_LoyaltyType_Delete_Process");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Loyalty Types";
		int intRowNumber = 1;

		String strLoyaltyType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strReedemAmountPerPoint = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strJoiningBonus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strMinimuAmountSpentForJoiningBonus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName,
				intRowNumber, 5);
		String strValidForDays = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);
		String strMaxRedeemPoints = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String strMinimumRedeemPoints = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String strStartDateTime = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		String strEndDateTime = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 11);
		String strValidityDate = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 12);
		String strDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 13);
		String strDefaultStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 14);
		String strIsAddOnStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 15);
		String strIsGroupSchemeStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 16);

		refLoyaltyTypesBackOffice.fn_Verify_New_LoyaltyType_Creation(strLoyaltyType, strReedemAmountPerPoint,
				strOrderAmountPerPoint, strDiscountName, strJoiningBonus, strMinimuAmountSpentForJoiningBonus,
				strValidForDays, strMinimumInvoiceAmount, strMaxRedeemPoints, strMinimumRedeemPoints, strStartDateTime,
				strEndDateTime, strValidityDate, strDescription, strDefaultStatus, strIsAddOnStatus,
				strIsGroupSchemeStatus);

		refLoyaltyTypesBackOffice.fn_Search_And_Delete_Record_From_MasterData(strLoyaltyType);

		System.out.println("Verify_LoyaltyType_Delete_Process - Completed");

		// 
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		refDashboardBackOffice.fn_Verify_Logout_Process();
	}

}
