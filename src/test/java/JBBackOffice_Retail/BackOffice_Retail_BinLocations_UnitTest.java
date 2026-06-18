package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_BinLocations;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_BinLocations_UnitTest extends BaseTest {
	public BackOffice_Retail_BinLocations_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_BinLocations refBackOfficeBinLocation;

	@BeforeMethod
	public void fn_Login_And_Open_BinLocations_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeBinLocation = new BackOffice_Retail_BinLocations();
		BaseTest.getLogger(getClass()).info("Login_And_Open_BinLocations_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Bin Locations");
		DriverManager.getWebDriver().switchTo().frame("INV_BinLocations");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_BinLocations_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_BinLocation_WithOutBranch_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BinLocation_WithOutBranch_001");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_BinLocation_WithOutBranch_001**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 1;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();
		refBackOfficeBinLocation.fn_Send_Values_BinLocation(strBranch, strBinLocation, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		String strMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		System.out.println(strMsg);
		Assert.assertEquals(strMsg.trim(), "Field  'Branch' must be selected.");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_BinLocation_WithOutBranch_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BinLocation_WithOutBranch_001");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_BinLocation_WithOutBinLocation_002() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BinLocation_WithOutBinLocation_002");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_BinLocation_WithOutBinLocation_002**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 2;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();
		refBackOfficeBinLocation.fn_Send_Values_BinLocation(strBranch, strBinLocation, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		String strMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		System.out.println(strMsg);
		Assert.assertEquals(strMsg.trim(), "Field  'Bin Location' must be entered.");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_BinLocation_WithOutBinLocation_002-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Mandatory_Field_Validation_BinLocation_WithOutBinLocation_002");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Creation_BinLocation_003() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Creation_BinLocation_003");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Creation_BinLocation_003**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 3;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();
		refBackOfficeBinLocation.fn_Send_Values_BinLocation(strBranch, strBinLocation, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_BinLocation_Saved_Or_Not(strBinLocation);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Creation_BinLocation_003-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Creation_BinLocation_003");

	}

	@Test
	public void fn_Verifly_Active_BinLocation_Creation_004To010() {
		BaseTest.getLogger(getClass()).info("Verifly_Active_BinLocation_Creation_004To010");
		BaseTest.getLogger(getClass()).info("************Verifly_BinLocation_Creation_004To010**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 4;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();
		refBackOfficeBinLocation.fn_Send_Values_BinLocation(strBranch, strBinLocation, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_BinLocation_Saved_Or_Not(strBinLocation);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Active_BinLocation_Creation_004To010-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Active_BinLocation_Creation_004To010");

	}

	@Test
	public void fn_Verifly_InActive_BinLocation_Creation_011() {
		BaseTest.getLogger(getClass()).info("Verifly_InActive_BinLocation_Creation_011");
		BaseTest.getLogger(getClass())
				.info("************Verifly_InActive_BinLocation_Creation_011**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 5;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();
		refBackOfficeBinLocation.fn_Send_Values_BinLocation(strBranch, strBinLocation, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_BinLocation_Saved_Or_Not(strBinLocation);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_InActive_BinLocation_Creation_011-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_InActive_BinLocation_Creation_011");

	}

	@Test
	public void fn_Verifly_Edit_BinLocation_Creation_020() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_BinLocation_Creation_020");
		BaseTest.getLogger(getClass()).info("************Verifly_Edit_BinLocation_Creation_020**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 14;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBinLocation1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();

		refBackOfficeBinLocation.fn_Send_Values_BinLocation_WithMandatoryDetails(strBranch, strBinLocation);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();

		// String strEditBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 11);
		refBackOfficeBinLocation.fn_Edit_BinLocation(strBinLocation);
		refBackOfficeBinLocation.fn_Edit_Values_BinLocation(strBranch, strBinLocation1, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_BinLocation_Saved_Or_Not(strBinLocation1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_BinLocation_Creation_020-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_BinLocation_Creation_020");

	}

	@Test
	public void fn_Verifly_Changing_BinLocation_Creation_030() {
		BaseTest.getLogger(getClass()).info("Verifly_Changing_BinLocation_Creation_030");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Changing_BinLocation_Creation_030**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 15;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBinLocation1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		// String strEditBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 11);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();

		refBackOfficeBinLocation.fn_Send_Values_BinLocation_WithMandatoryDetails(strBranch, strBinLocation);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		refBackOfficeBinLocation.fn_Edit_BinLocation(strBinLocation);
		refBackOfficeBinLocation.fn_Edit_Values_BinLocation(strBranch, strBinLocation1, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_BinLocation_Saved_Or_Not(strBinLocation1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Changing_BinLocation_Creation_030-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Changing_BinLocation_Creation_030");

	}

	@Test
	public void fn_Verifly_Removing_BinLocation_Creation_040() {
		BaseTest.getLogger(getClass()).info("Verifly_Removing_BinLocation_Creation_040");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Removing_BinLocation_Creation_040**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 16;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBinLocation1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		// String strEditBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 11);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();

		refBackOfficeBinLocation.fn_Send_Values_BinLocation_WithMandatoryDetails(strBranch, strBinLocation);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		refBackOfficeBinLocation.fn_Edit_BinLocation(strBinLocation);
		refBackOfficeBinLocation.fn_Edit_Values_BinLocation(strBranch, strBinLocation1, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_BinLocation_Saved_Or_Not(strBinLocation1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Removing_BinLocation_Creation_040-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Removing_BinLocation_Creation_040");

	}

	@Test
	public void fn_Verifly_Active_Delete_BinLocation() {
		BaseTest.getLogger(getClass()).info("Verifly_Active_Delete_BinLocation");
		BaseTest.getLogger(getClass()).info("************Verifly_Active_Delete_BinLocation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 16;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);

		// String strEditBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 11);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();

		refBackOfficeBinLocation.fn_Send_Values_BinLocation_WithMandatoryDetails(strBranch, strBinLocation);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_Delete_BinLocation(strBinLocation);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Active_Delete_BinLocation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Active_Delete_BinLocation");

	}

	@Test
	public void fn_Verifly_INActive_Delete_BinLocation() {
		BaseTest.getLogger(getClass()).info("Verifly_InActive_Delete_BinLocation");
		BaseTest.getLogger(getClass()).info("************Verifly_INActive_Delete_BinLocation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "BinLocations";
		int intRowNumber = 5;
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBinLocation = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strArea = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strBinRow = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBinStack = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBinLevel = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepartment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strVoucherNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBinType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeBinLocation.fn_Click_On_Add_Button();
		refBackOfficeBinLocation.fn_Send_Values_BinLocation(strBranch, strBinLocation, strArea, strBinRow, strBinStack,
				strBinLevel, strDepartment, strVoucherNo, strBinType, strDefault, strActive);
		refBackOfficeBinLocation.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeBinLocation.fn_Delete_BinLocation(strBinLocation);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_InActive_Delete_BinLocation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_InActive_Delete_BinLocation");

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
