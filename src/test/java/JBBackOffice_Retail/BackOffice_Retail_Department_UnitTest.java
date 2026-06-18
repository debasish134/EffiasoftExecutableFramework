package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Department;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_Department_UnitTest extends BaseTest {

	public BackOffice_Retail_Department_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_Department refBackOfficeDepartment;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Department_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeDepartment = new BackOffice_Retail_Department();
		System.out.println("========================================================================================");
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Department_page");
		System.out.println("Do_Login_And_Open_Department_page");
		// DOMConfigurator.configure("log4j.xml");
		BaseTest.getLogger(getClass()).info("*****************-User Login Completed-*****************");

		refBackOfficeDashBoard.fn_login_And_Open_Page("Departments");

		BaseTest.getLogger(getClass()).info("*****************-Department page is Opened-*****************");
		DriverManager.getWebDriver().switchTo().frame("COM_Departments");
		System.out.println("Do_Login_And_Open_Department_page-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Do_Login_And_Open_Department_page");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {

		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed");
		BaseTest.getLogger(getClass()).info("*****************-Verify_Check_Unit_Element-*****************");
		refBackOfficeDepartment.fn_Check_Element_Enable_And_Displayed();
		System.out.println("Verified_Element_Enable_And_Displayed-Completed");
		BaseTest.getLogger(getClass()).info("*****************-Check_Departments_Element-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed");

	}

	@Test
	public void fn_Verifly_Mandatory_Validation() {

		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Validation");
		BaseTest.getLogger(getClass()).info("*****************-Verify_Check_Unit_Element-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 1;

		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		boolean Actual = refBackOfficeDepartment.fn_Check_Mandatory_Field_Validation(strDepartment);
		refBackOfficeDepartment.fn_Click_On_Close_Button();
		System.out.println(Actual);
		Assert.assertEquals(Actual, true);
		System.out.println("Verifly_Mandatory_Validation-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Mandatory_Validation-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Validation");

	}

	@Test
	public void fn_Verifly_With_Mandatory_Validation_115() {

		BaseTest.getLogger(getClass()).info("Verifly_With_Mandatory_Validation_115");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_With_Mandatory_Validation_115-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 1;
		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule = null;
		String strDescription = null;
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		boolean Actual = refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDepartment);

		System.out.println(Actual);
		Assert.assertEquals(Actual, true);
		System.out.println("Verifly_With_Mandatory_Validation_115-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_With_Mandatory_Validation_115-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_With_Mandatory_Validation_115");

	}

	@Test
	public void fn_Verifly_With_NonMandatory_Validation_116_117() {

		BaseTest.getLogger(getClass()).info("Verifly_With_NonMandatory_Validation_116_117");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_With_NonMandatory_Validation_116_117-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 2;
		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		boolean Actual = refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDepartment);

		System.out.println(Actual);
		Assert.assertEquals(Actual, true);
		System.out.println("Verifly_With_NonMandatory_Validation_116_117-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_With_NonMandatory_Validation_116_117-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_With_NonMandatory_Validation_116_117");

	}

	@Test
	public void fn_Verifly_With_Existing_Department_118() {

		BaseTest.getLogger(getClass()).info("Verifly_With_NonMandatory_Validation_118");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_With_NonMandatory_Validation_118-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 2;
		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		String Actul = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']//td"))
				.getText();
		System.out.println(Actul);
		refBackOfficeDepartment.fn_Click_On_Close_Button();
		System.out.println("Verifly_With_NonMandatory_Validation_118-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_With_NonMandatory_Validation_118-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_With_NonMandatory_Validation_118");

	}

	@Test
	public void fn_Verifly_Record_Modification_287_288_291() {

		BaseTest.getLogger(getClass()).info("Verifly_Record_Modification_287_288_291");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Modification_287_288_291-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 12;

		int intRowNumber1 = 2;
		String strDepartment1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 1);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 2);
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment1, strDiscountRule1, strDescription1);
		refBackOfficeDepartment.fn_Click_On_Save_Button();

		// String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDescriptionEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);

		refBackOfficeDepartment.fn_Edit_Record(strDepartment1);
		refBackOfficeDepartment.fn_Enetring_Values_In_Edit(strDescriptionEdit, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDescriptionEdit);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		System.out.println("Verifly_Record_Modification_287_288_291-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Modification_287_288_291-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Record_Modification_287_288_291");

	}

	@Test
	public void fn_Verifly_Record_Modification_With_NonMandatory_287_288_291() {

		BaseTest.getLogger(getClass()).info("Verifly_Record_Modification_With_NonMandatory_287_288_291");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Modification_With_NonMandatory_287_288_291-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 13;

		int intRowNumber1 = 2;
		String strDepartment1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 1);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 2);
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment1, strDiscountRule1, strDescription1);
		refBackOfficeDepartment.fn_Click_On_Save_Button();

		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		// String strDescriptionEdit= ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 3);

		refBackOfficeDepartment.fn_Edit_Record(strDepartment1);
		refBackOfficeDepartment.fn_Enetring_Values_In_Edit(strDepartment, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDepartment);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		System.out.println("Verifly_Record_Modification_With_NonMandatory_287_288_291-Completed");
		BaseTest.getLogger(getClass()).info(
				"*****************-Verifly_Record_Modification_With_NonMandatory_287_288_291-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Record_Modification_With_NonMandatory_287_288_291");

	}

	@Test
	public void fn_Verifly_Record_Modification_With_Removing_NonMandatory_290_293() {

		BaseTest.getLogger(getClass()).info("Verifly_Record_Modification_With_Removing_NonMandatory_290_293");
		BaseTest.getLogger(getClass()).info(
				"*****************-Verifly_Record_Modification_With_Removing_NonMandatory_290_293-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 14;

		int intRowNumber1 = 2;
		String strDepartment1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 1);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 2);
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment1, strDiscountRule1, strDescription1);
		refBackOfficeDepartment.fn_Click_On_Save_Button();

		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule = null;
		String strDescription = null;

		refBackOfficeDepartment.fn_Edit_Record(strDepartment1);
		refBackOfficeDepartment.fn_Removing_Values(strDepartment, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDepartment);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		System.out.println("Verifly_Record_Modification_With_Removing_NonMandatory_290_293-Completed");
		BaseTest.getLogger(getClass()).info(
				"*****************-Verifly_Record_Modification_With_Removing_NonMandatory_290_293-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Record_Modification_With_Removing_NonMandatory_290_293");

	}

	@Test
	public void fn_Verifly_Delete_Record_339_340() {

		BaseTest.getLogger(getClass()).info("Verifly_Delete_Record_339_340");
		BaseTest.getLogger(getClass()).info("*****************-Verifly_Delete_Record_339_340-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		// int intRowNumber = 2;

		int intRowNumber1 = 2;
		String strDepartment1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 1);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 2);
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment1, strDiscountRule1, strDescription1);
		refBackOfficeDepartment.fn_Click_On_Save_Button();

		// String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		// refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDepartment);
		boolean actual = refBackOfficeDepartment.fn_Delete_Record(strDepartment1);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		System.out.println("Verifly_Delete_Record_339_340-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Delete_Record_339_340-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_Record_339_340");

	}

	@Test
	public void create_Department_WithOut_Discount() {
		BaseTest.getLogger(getClass()).info("create_Department_WithOut_Discount");
		BaseTest.getLogger(getClass()).info("*****************-create_Department_WithOut_Discount-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 4;
		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule = null;
		String strDescription = null;
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		boolean Actual = refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDepartment);

		System.out.println(Actual);
		Assert.assertEquals(Actual, true);
		System.out.println("create_Department_WithOut_Discount-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-create_Department_WithOut_Discount-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Department_WithOut_Discount");

	}

	@Test
	public void create_Department_With_Discount() {
		BaseTest.getLogger(getClass()).info("create_Department_WithOut_Discount");
		BaseTest.getLogger(getClass()).info("*****************-create_Department_WithOut_Discount-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Department";
		int intRowNumber = 5;
		String strDepartment = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		;
		String strDescription = null;
		refBackOfficeDepartment.fn_Click_On_Add_Button();
		refBackOfficeDepartment.fn_Enetring_Values(strDepartment, strDiscountRule, strDescription);
		refBackOfficeDepartment.fn_Click_On_Save_Button();
		boolean Actual = refBackOfficeDepartment.fn_Record_Is_Saved_Or_Not(strDepartment);

		System.out.println(Actual);
		Assert.assertEquals(Actual, true);
		System.out.println("create_Department_WithOut_Discount-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-create_Department_WithOut_Discount-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Department_WithOut_Discount");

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
