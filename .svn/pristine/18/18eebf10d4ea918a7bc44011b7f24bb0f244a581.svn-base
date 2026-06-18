package JBBackOffice_Retail;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_AdjustmentTypes;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_AdjustmentTypes_UnitTest extends BaseTest {
	public BackOffice_Retail_AdjustmentTypes_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_AdjustmentTypes refBackOfficeAdjustmentTypes;

	
	@BeforeMethod
	public void fn_Login_And_Open_AdjustmentTypes_Page() {
		
		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeAdjustmentTypes = new BackOffice_Retail_AdjustmentTypes();
		BaseTest.getLogger(getClass()).info("Login_And_Open_AdjustmentTypes_Page");
		System.out.println("========================================================================================");
		//DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Adjustment Types");
		DriverManager.getWebDriver().switchTo().frame("INV_AdjustmentTypes");
		BaseTest.getLogger(getClass()).info("************Login_And_Open_AdjustmentTypes_Page-Completed**********************");
		
	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithOutAdjustmentType_BO_AT_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_WithOutAdjustmentType_BO_AT_001");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_WithOutAdjustmentType_BO_AT_001**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Adjustment Type";
		int intRowNumber = 13;
		String strAdjustmentType = null;
		String strStockInOut = "OUT";
		String strAdjustmentTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		refBackOfficeAdjustmentTypes.fn_Click_On_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeAdjustmentTypes.fn_Send_Values_AdjustmentTypes(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);
		GenericMethods.fnwait(5);
		refBackOfficeAdjustmentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		boolean alertMsg = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.isDisplayed();
		/*
		 * .getText(); System.out.println(alertMsg);
		 * Assert.assertEquals(alertMsg.trim(),
		 * "Field  'Adjustment Type' must be entered.");
		 */
		Assert.assertEquals(alertMsg, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_WithOutAdjustmentType_BO_AT_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_WithOutAdjustmentType_BO_AT_001");
		
	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithOutStockInOut_BO_AT_002() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_WithOutStockInOut_BO_AT_002");
		BaseTest.getLogger(getClass()).info("************Verifly_Mandatory_Field_Validation_WithOutStockInOut_BO_AT_002**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Adjustment Type";
		int intRowNumber = 14;
		String strAdjustmentType = "Adjustment";
		String strStockInOut = null;
		String strAdjustmentTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		refBackOfficeAdjustmentTypes.fn_Click_On_Add_Button();
		GenericMethods.fnwait(5);
		refBackOfficeAdjustmentTypes.fn_Send_Values_AdjustmentTypes(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);
		GenericMethods.fnwait(5);
		refBackOfficeAdjustmentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		boolean alertMsg = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.isDisplayed();
		Assert.assertEquals(alertMsg, true);
		/*String alertMsg1 = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		System.out.println(alertMsg1);
		Assert.assertEquals(alertMsg1.trim(), "Field  'Stock In / Out' must be selected.");*/
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_WithOutStockInOut_BO_AT_002-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_WithOutStockInOut_BO_AT_002");
		
	}

	@Test
	public void fn_Verifly_Adjustment_Creation_StockOut_BO_AT_003To005() {
		BaseTest.getLogger(getClass()).info("Verifly_Adjustment_Creation_StockOut_BO_AT_003To005");
		BaseTest.getLogger(getClass()).info("************Verifly_Adjustment_Creation_StockOut_BO_AT_003To005**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Adjustment Types";
		int intRowNumber = 15;
		String strAdjustmentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		System.out.println(strAdjustmentType);
		String strStockInOut = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strAdjustmentTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeAdjustmentTypes.fn_Click_On_Add_Button();
		refBackOfficeAdjustmentTypes.fn_Send_Values_AdjustmentTypes(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);
		refBackOfficeAdjustmentTypes.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeAdjustmentTypes.fn_AdjustmentTypes_Saved_Or_Not(strAdjustmentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Adjustment_Creation_StockOut_BO_AT_003To005-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Adjustment_Creation_StockOut_BO_AT_003To005");
		
	}

	@Test
	public void fn_Verifly_Adjustment_Creation_StockIN_BO_AT_006To007() {
		BaseTest.getLogger(getClass()).info("Verifly_Adjustment_Creation_StockIN_BO_AT_006To007");
		BaseTest.getLogger(getClass()).info("************_Verifly_Adjustment_Creation_StockIN_BO_AT_006To007**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Adjustment Types";
		int intRowNumber = 16;
		String strAdjustmentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		System.out.println(strAdjustmentType);
		String strStockInOut = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strAdjustmentTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeAdjustmentTypes.fn_Click_On_Add_Button();
		refBackOfficeAdjustmentTypes.fn_Send_Values_AdjustmentTypes(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);
		refBackOfficeAdjustmentTypes.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeAdjustmentTypes.fn_AdjustmentTypes_Saved_Or_Not(strAdjustmentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Adjustment_Creation_StockIN_BO_AT_006To007-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Adjustment_Creation_StockIN_BO_AT_006To007");
		
	}

	@Test
	public void fn_Verifly_Adjustment_StockOUT_Deletion_008() {
		BaseTest.getLogger(getClass()).info("Verifly_Adjustment_Deletion_StockOUT_008");
		BaseTest.getLogger(getClass()).info("************Verifly_Adjustment_Deletion_StockOUT_008**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Adjustment Types";
		int intRowNumber = 15;
		String strAdjustmentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		System.out.println(strAdjustmentType);
		String strStockInOut = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strAdjustmentTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeAdjustmentTypes.fn_Click_On_Add_Button();
		refBackOfficeAdjustmentTypes.fn_Send_Values_AdjustmentTypes(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);
		refBackOfficeAdjustmentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		//String strAdjustmentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		boolean actual = refBackOfficeAdjustmentTypes.fn_Delete_AdjustmentTypes(strAdjustmentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Adjustment_Deletion_StockOUT_008-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Adjustment_Deletion_StockOUT_008");
		

	}

	@Test
	public void fn_Verifly_Adjustment_StockIN_Deletion_009() {
		BaseTest.getLogger(getClass()).info("Verifly_Adjustment_StockIN_Deletion_009");
		BaseTest.getLogger(getClass()).info("************Verifly_Adjustment_StockIN_Deletion_009**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Adjustment Types";
		int intRowNumber = 16;
		String strAdjustmentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		System.out.println(strAdjustmentType);
		String strStockInOut = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strAdjustmentTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeAdjustmentTypes.fn_Click_On_Add_Button();
		refBackOfficeAdjustmentTypes.fn_Send_Values_AdjustmentTypes(strAdjustmentType, strStockInOut,
				strAdjustmentTypeCode);
		refBackOfficeAdjustmentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeAdjustmentTypes.fn_Delete_AdjustmentTypes(strAdjustmentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Adjustment_StockIN_Deletion_009-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Adjustment_StockIN_Deletion_009");
		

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
