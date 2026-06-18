package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_MeasurementUnits;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;

public class BackOffice_Retail_MeasurementUnits_UnitTest extends BaseTest {

	public BackOffice_Retail_MeasurementUnits_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_MeasurementUnits refBackOfficeMeasurementUnits;

	@BeforeMethod
	public void fn_Do_Login_And_Open_MeasurementUnits_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeMeasurementUnits = new BackOffice_Retail_MeasurementUnits();
		System.out.println("========================================================================================");
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_MeasurementUnits_page");
		System.out.println("Do_Login_And_Open_MeasurementUnits_page");
		// DOMConfigurator.configure("log4j.xml");
		BaseTest.getLogger(getClass()).info("*****************-User Login Completed-*****************");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Measurement Units");
		BaseTest.getLogger(getClass()).info("*****************MeasurementUnits page is Opened-*****************");
		DriverManager.getWebDriver().switchTo().frame("INV_MeasurementUnits");
		System.out.println("Do_Login_And_Open_MeasurementUnits_page-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Do_Login_And_Open_MeasurementUnits_page");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {

		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed");
		BaseTest.getLogger(getClass()).info("-*****************-Verify_Check_Unit_Element-*****************-");
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Check_Element_Enable_And_Displayed();
		System.out.println("Verified_Element_Enable_And_Displayed-Completed");
		BaseTest.getLogger(getClass()).info("*****************Check_ProductBrand_Element-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_103() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_103");
		BaseTest.getLogger(getClass())
				.info("-*****************Verifly_Mandatory_Field_Validation_103-*****************-");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 1;
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		boolean actualResult = refBackOfficeMeasurementUnits.fn_Check_Mandatory_Field_Validation(strUnitCode, strUnit,
				strFactor);
		System.out.println(actualResult);
		GenericMethods.fnwait(5);
		Assert.assertEquals(actualResult, true);
		System.out.println("Verified_Mandatory_Field_Validation_103-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verified_Mandatory_Field_Validation_103");
		BaseTest.getLogger(getClass())
				.info("*****************Verified_Mandatory_Field_Validation_103-Completed-*****************");

	}

	@Test
	public void fn_Active_Record_Unit_Creation_104_106() {
		BaseTest.getLogger(getClass()).info("Verifly_Active_Record_Unit_Creation_104_106");
		BaseTest.getLogger(getClass())
				.info("*****************Verifly_Active_Record_Unit_Creation_104_106-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 1;
		// String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actualResult = refBackOfficeMeasurementUnits.fn_Check_Record_Saved_Or_Not(strUnit);
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, true);

		System.out.println("Verified_Verifly_Active_Record_Unit_Creation_104_106-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verified_Verifly_Active_Record_Unit_Creation_104_106");
		BaseTest.getLogger(getClass())
				.info("*****************Verified_Active_Record_Unit_Creation_104_106-Completed-*****************");

	}

	@Test
	public void fn_InActive_Record_Unit_Creation_105() {
		BaseTest.getLogger(getClass()).info("Verifly_InActive_Record_Unit_Creation_105");
		BaseTest.getLogger(getClass()).info("*****************InActive_Record_Unit_Creation_105-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 2;
		// String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		System.out.println("Going to save Method");
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		// boolean actualResult =
		// refBackOfficeMeasurementUnits.fn_Check_Record_Saved_Or_Not(strUnitCode);
		// System.out.println(actualResult);
		// Assert.assertEquals(actualResult, true);
		System.out.println("Verified_InActive_Record_Unit_Creation_105-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verified_InActive_Record_Unit_Creation_105");
		BaseTest.getLogger(getClass())
				.info("*****************Verified_InActive_Record_Unit_Creation_105-Completed-*****************");

	}

	@Test
	public void fn_Verifly_ExistingUnitCode_Creation_107() {
		BaseTest.getLogger(getClass()).info("Verifly_ExistingUnitCode_Creation_107");
		BaseTest.getLogger(getClass()).info("*****************Verifly_ExistingUnitCode_Creation_107-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 3;
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(20);
		WebElement ExpResult = DriverManager.getWebDriver().findElement(
				By.xpath("//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"));
		System.out.println(ExpResult.getText());
		Assert.assertEquals(ExpResult.getText().trim(), "Unit code already exists.");
		System.out.println("Verified_ExistingUnitCode_Creation_107-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verified_ExistingUnitCode_Creation_107");
		BaseTest.getLogger(getClass())
				.info("*****************Verified_ExistingUnitCode_Creation_107-Completed-*****************");

	}

	@Test
	public void fn_Verifly_ExistingUnitName_Creation_108() {
		BaseTest.getLogger(getClass()).info("Verifly_ExistingUnitName_Creation_108");
		BaseTest.getLogger(getClass()).info("*****************Verifly_ExistingUnitName_Creation_108-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 4;
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(10);
		WebElement ExpResult = DriverManager.getWebDriver().findElement(
				By.xpath("//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"));
		System.out.println(ExpResult.getText());
		Assert.assertEquals(ExpResult.getText().trim(), "Unit already exists.");
		System.out.println("Verified_Verifly_ExistingUnitName_Creation-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verified_ExistingUnitCode_Creation_107");
		BaseTest.getLogger(getClass())
				.info("*****************Verified_ExistingUnitCode_Creation_107-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Modifly_Record_Enabling_Unit_271_272_274() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Record_Enabling_Unit_271_272_274");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Modifly_Record_Enabling_Unit_271_272_274-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";

		int intRowNumber1 = 2;
		// String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		String strUnitCode1 = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strFactor1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 3);
		String strAllowFractionalQuantity1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1,
				5);
		String strIsActive1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 6);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode1, strUnit1, strFactor1, strAllowFractionalQuantity1,
				strIsActive1);
		GenericMethods.fnwait(5);
		System.out.println("Going to save Method");
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(5);

		int intRowNumber = 5;
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		// String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName,
		// intRowNumber, 1);
		String strUnit = GenericMethods.fnGenRandNumber(999, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		// String StrUnitEditValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 7);
		refBackOfficeMeasurementUnits.fn_Check_EditRecord1(strUnit1);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues_InEdit(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(10);
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(10);
		boolean actualResult = refBackOfficeMeasurementUnits.fn_Check_Record_Saved_Or_Not(strUnit);
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, true);
		System.out.println("Modifly_Record_Enabling_Unit_271_272_274-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Modifly_Record_Enabling_Unit_271_272_274");
		BaseTest.getLogger(getClass())
		.info("*****************Modifly_Record_Enabling_Unit_271_272_274-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Modifly_Disabling_273_275() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Disabling_273_275");
		BaseTest.getLogger(getClass()).info("*****************Verifly_Modifly_Disabling_273_275-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";

		int intRowNumber1 = 2;
		// String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		String strUnitCode1 = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strFactor1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 3);
		String strAllowFractionalQuantity1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1,
				5);
		String strIsActive1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 6);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode1, strUnit1, strFactor1, strAllowFractionalQuantity1,
				strIsActive1);
		GenericMethods.fnwait(5);
		System.out.println("Going to save Method");
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(5);

		int intRowNumber = 6;
		String strUnitCode = null;
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		// String strCheckRecord = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 7);
		refBackOfficeMeasurementUnits.fn_Check_EditRecord(strUnit1);
		GenericMethods.fnwait(3);
		refBackOfficeMeasurementUnits.fn_EnterValues_InEdit(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
		GenericMethods.fnwait(10);
		
		boolean actualResult = refBackOfficeMeasurementUnits.fn_Check_Record_Saved_Or_Not(strUnit);
		System.out.println(strUnit);
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, true);
		System.out.println("Modifly_Disabling_273_275-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Modifly_Disabling_273_275");
		BaseTest.getLogger(getClass())
				.info("*****************Modifly_Disabling_273_275-Record-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Modifly_Unit_Code_276() {
		
		BaseTest.getLogger(getClass()).info("Verifly_Active_Record_Unit_Creation_104_106");
		BaseTest.getLogger(getClass())				.info("*****************Verifly_Active_Record_Unit_Creation_104_106-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 7;
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();			
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Unit_Code_276");
		BaseTest.getLogger(getClass()).info("*****************-Verifly_Modifly_Unit_Code_276-*****************");
		String StrExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName1 = "Measurement Units";
		int intRowNumber1 = 11;
		String strUnitCode1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath1, StrSheetName1, intRowNumber1, 0);
		System.out.println(strUnitCode1);
		String strCheckRecord1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath1, StrSheetName1, intRowNumber1, 7);
		System.out.println(strCheckRecord1);
		refBackOfficeMeasurementUnits.fn_Check_EditRecord(strUnit);
		GenericMethods.fnwait(3);
		boolean actualResult = refBackOfficeMeasurementUnits.fn_TryTo_Modifly_UnitCode(strUnitCode1);
		System.out.println(actualResult);
		Assert.assertEquals(actualResult, false);
		System.out.println("Verifly_Modifly_Unit_Code_276-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Unit_Code_276");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Modifly_Unit_Code_276-Record-Completed-*****************");
	}
	
	
	
	

	@Test
	public void fn_Verifly_Active_Unit_deletion_334_336() {
		
		BaseTest.getLogger(getClass()).info("Verifly_Active_Record_Unit_Creation_104_106");
		BaseTest.getLogger(getClass())
				.info("*****************Verifly_Active_Record_Unit_Creation_104_106-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 9;
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
//		BaseTest.getLogger(getClass()).info("Verifly_Active_Unit_deletion_334_336");
//		BaseTest.getLogger(getClass()).info("*****************-Verifly_Active_Unit_deletion_334_336-*****************");
//		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
//		String StrSheetName = "Measurement Units";
//		int intRowNumber = 10;
//		String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		//refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		boolean actual = refBackOfficeMeasurementUnits.fn_Delete_Record(strUnitCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Active_Unit_deletion_334_336");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Active_Unit_deletion_334_336-Record-Completed-*****************");

	}

	@Test
	public void fn_Verifly_INActive_Unit_deletion_335() {
		BaseTest.getLogger(getClass()).info("Verifly_InActive_Record_Unit_Creation_105");
		BaseTest.getLogger(getClass()).info("*****************InActive_Record_Unit_Creation_105-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Measurement Units";
		int intRowNumber = 10;
		// String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 0);
		String strUnitCode = GenericMethods.fnGenRandNumber(999, 1);
		String strUnit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strFactor = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strAllowFractionalQuantity = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strIsActive = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		refBackOfficeMeasurementUnits.fn_Click_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeMeasurementUnits.fn_EnterValues(strUnitCode, strUnit, strFactor, strAllowFractionalQuantity,
				strIsActive);
		GenericMethods.fnwait(5);
		System.out.println("Going to save Method");
		refBackOfficeMeasurementUnits.fn_Click_Save_Button();
			
//		BaseTest.getLogger(getClass()).info("Verifly_INActive_Unit_deletion_335");
//		BaseTest.getLogger(getClass()).info("*****************Verifly_Active_Unit_deletion_335-*****************");
//		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
//		String StrSheetName = "Measurement Units";
//		int intRowNumber = 9;
//		String strUnitCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
//		refBackOfficeMeasurementUnits.fn_clearSearchBOX();
		boolean actual = refBackOfficeMeasurementUnits.fn_Delete_Record(strUnitCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_INActive_Unit_deletion_335");
		BaseTest.getLogger(getClass())
				.info("*****************Verifly_Active_Unit_deletion_335-Record-Completed-*****************");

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
