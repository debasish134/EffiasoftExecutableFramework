package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_ZoneMaster;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_ZoneMaster_UnitTest extends BaseTest {
	public BackOffice_Retail_ZoneMaster_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_ZoneMaster refBackOfficeZoneMaster;

	@BeforeMethod
	public void fn_Login_And_Open_ZoneMaster_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeZoneMaster = new BackOffice_Retail_ZoneMaster();
		BaseTest.getLogger(getClass()).info("Login_And_Open_ZoneMaster_Page");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Zone Master");
		DriverManager.getWebDriver().switchTo().frame("COM_Zones");
		BaseTest.getLogger(getClass()).info("Login_And_Open_ZoneMaster_Page-Completed");
	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithOut_Zone() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_WithOut_Zone");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 1;
		String strZone = null;
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeZoneMaster.fn_Click_On_AddButton();
		refBackOfficeZoneMaster.fn_Create_Zone_Master(strZone, strZoneCode);
		refBackOfficeZoneMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(10);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		Assert.assertEquals(strErrorMsg.trim(), "Field  'Zone' must be entered.");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_WithOut_Zone");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithOut_ZoneCode() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_WithOut_ZoneCode");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 2;
		String strZone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strZoneCode = null;
		refBackOfficeZoneMaster.fn_Click_On_AddButton();
		refBackOfficeZoneMaster.fn_Create_Zone_Master(strZone, strZoneCode);
		refBackOfficeZoneMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(10);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		Assert.assertEquals(strErrorMsg.trim(), "Field  'Zone Code' must be entered.");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_WithOut_ZoneCode");

	}

	@Test
	public void fn_Verifly_ZoneMaster_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_ZoneMaster_Creation");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 3;
		String strZone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeZoneMaster.fn_Click_On_AddButton();
		refBackOfficeZoneMaster.fn_Create_Zone_Master(strZone, strZoneCode);
		refBackOfficeZoneMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeZoneMaster.fn_Zone_Master_Is_Saved_Or_Not(strZoneCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ZoneMaster_Creation");

	}

	@Test
	public void fn_Verifly_ZoneMaster_Creation_002() {
		BaseTest.getLogger(getClass()).info("Verifly_ZoneMaster_Creation_002");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 4;
		String strZone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeZoneMaster.fn_Click_On_AddButton();
		refBackOfficeZoneMaster.fn_Create_Zone_Master(strZone, strZoneCode);
		refBackOfficeZoneMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeZoneMaster.fn_Zone_Master_Is_Saved_Or_Not(strZoneCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ZoneMaster_Creation_002");

	}

	@Test
	public void fn_Verifly_Existing_ZoneMaster_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Existing_ZoneMaster_Creation");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 3;
		String strZone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeZoneMaster.fn_Click_On_AddButton();
		refBackOfficeZoneMaster.fn_Create_Zone_Master(strZone, strZoneCode);
		refBackOfficeZoneMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(4);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Zone code already exists.']"))
				.getText();
		System.out.println(strErrorMsg);
		Assert.assertEquals(strErrorMsg, "Zone code already exists.");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Existing_ZoneMaster_Creation");

	}

	@Test
	public void fn_Verifly_Edit_ZoneMaster_Modification() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_ZoneMaster_Modification");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 10;
		String strZone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEditZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		refBackOfficeZoneMaster.fn_Zone_Master_Edit(strZoneCode);
		refBackOfficeZoneMaster.fn_Edit_Zone_Master(strZone, strEditZoneCode);
		refBackOfficeZoneMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeZoneMaster.fn_Zone_Master_Is_Saved_Or_Not(strEditZoneCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_ZoneMaster_Modification");

	}

	@Test
	public void fn_Verifly_Edit_ZoneMaster_With_Existing_ZoneCode() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_ZoneMaster_With_Existing_ZoneCode");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 11;
		String strZone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEditZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		refBackOfficeZoneMaster.fn_Zone_Master_NewEdit(strZoneCode);
		GenericMethods.fnwait(6);
		refBackOfficeZoneMaster.fn_Edit_Zone_Master(strZone, strEditZoneCode);
		refBackOfficeZoneMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(6);
		String strErrorMSg = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Zone code already exists.']"))
				.getText();
		Assert.assertEquals(strErrorMSg.trim(), "Zone code already exists.");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_ZoneMaster_With_Existing_ZoneCode");
	}

	@Test
	public void fn_Delete_ZoneMaster_001() {
		BaseTest.getLogger(getClass()).info("Delete_ZoneMaster_001");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 14;
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeZoneMaster.fn_Zone_Master_Delete(strZoneCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Delete_ZoneMaster_001");
	}

	@Test
	public void fn_Delete_ZoneMaster_002() {
		BaseTest.getLogger(getClass()).info("Delete_ZoneMaster_002");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Zone";
		int intRowNumber = 15;
		String strZoneCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeZoneMaster.fn_Zone_Master_Delete(strZoneCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Delete_ZoneMaster_002");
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
