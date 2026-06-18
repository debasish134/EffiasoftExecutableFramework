package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_Tax_Rates;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_Tax_Rates_UnitTest extends BaseTest {
	public BackOffice_Retail_Tax_Rates_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_Tax_Rates refBackOfficeTaxRate;

	@BeforeMethod
	public void fn_Login_And_Open_TaxRate_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeTaxRate = new BackOffice_Retail_Tax_Rates();
		BaseTest.getLogger(getClass()).info("Login_And_Open_TaxRate_Page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Tax Rates");
		DriverManager.getWebDriver().switchTo().frame("COM_TaxRates");
		BaseTest.getLogger(getClass()).info("Login_And_Open_TaxRate_Page-Completed");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {
		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed");
		refBackOfficeTaxRate.Check_Element_Enable_And_Displayed();
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed");

	}

	@Test
	public void fn_Verifly_MandatoryField_Validation_098() {
		BaseTest.getLogger(getClass()).info("Verifly_MandatoryField_Validation_098");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 15;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTaxType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strTaxRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strInputLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strReturnable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReturnRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		refBackOfficeTaxRate.fn_Click_On_Add_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		boolean actual = refBackOfficeTaxRate.fn_Check_MandatoryField_Validation(strTaxName, strTaxType, strTaxRate,
				strInputLedger, strReturnable, strReturnRate, strActive);
		// BaseTest.getLogger(getClass()).info(actual);
		refBackOfficeTaxRate.fn_Click_On_Save_Button();
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_MandatoryField_Validation_098");

	}

	@Test
	public void fn_Verifly_ActiveTax_Creation_099_101() {
		BaseTest.getLogger(getClass()).info("Verifly_ActiveTax_Creation_099_101 ");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 16;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTaxType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strTaxRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strInputLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strReturnable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReturnRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);

		refBackOfficeTaxRate.fn_Click_On_Add_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeTaxRate.fn_Send_Values_TaxRate(strTaxName, strTaxType, strTaxRate, strDescription, strInputLedger,
				strReturnable, strReturnRate, strActive);
		refBackOfficeTaxRate.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actual = refBackOfficeTaxRate.fn_Check_Record_Is_Saved_Or_Not(strTaxName);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ActiveTax_Creation_099_101");

	}

	@Test
	public void fn_Verifly_InActiveTax_Creation_100() {
		BaseTest.getLogger(getClass()).info("Verifly_InActiveTax_Creation_100 ");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 17;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTaxType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strTaxRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strInputLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strReturnable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReturnRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		refBackOfficeTaxRate.fn_Click_On_Add_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeTaxRate.fn_Send_Values_TaxRate(strTaxName, strTaxType, strTaxRate, strDescription, strInputLedger,
				strReturnable, strReturnRate, strActive);
		refBackOfficeTaxRate.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actual = refBackOfficeTaxRate.fn_Check_Record_Is_Saved_Or_Not(strTaxName);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_InActiveTax_Creation_100");

	}

	@Test
	public void fn_Verifly_Existing_TaxRate_Creation_102() {
		BaseTest.getLogger(getClass()).info("Verifly_Existing_TaxRate_Creation_102 ");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 16;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTaxType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strTaxRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strInputLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strReturnable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReturnRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		refBackOfficeTaxRate.fn_Click_On_Add_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeTaxRate.fn_Send_Values_TaxRate(strTaxName, strTaxType, strTaxRate, strDescription, strInputLedger,
				strReturnable, strReturnRate, strActive);
		refBackOfficeTaxRate.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);
		String ErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Tax name already exists.']"))
				.getText();
		System.out.println(ErrorMsg);
		Assert.assertEquals(ErrorMsg, "Tax name already exists.");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Existing_TaxRate_Creation_102");

	}

	@Test
	public void fn_Verifly_Modify_TaxRate_Creation_259_260_262_263_264_266_268() {
		BaseTest.getLogger(getClass()).info("Verifly_Modify_TaxRate_Creation_259_260_262_263_264_266_268");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 26;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTaxType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strTaxRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strInputLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strReturnable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReturnRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strEditTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		System.out.println(strEditTaxName);
		boolean editRecord = refBackOfficeTaxRate.fn_Check_Edit_Record(strEditTaxName);
		BaseTest.getLogger(getClass()).info(editRecord);
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeTaxRate.fn_Send_Values_TaxRate(strTaxName, strTaxType, strTaxRate, strDescription, strInputLedger,
				strReturnable, strReturnRate, strActive);
		GenericMethods.fnwait(4);
		refBackOfficeTaxRate.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actual = refBackOfficeTaxRate.fn_Check_Record_Is_Saved_Or_Not(strTaxName);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modify_TaxRate_Creation_259_260_262_263_264_266_268");

	}

	@Test
	public void fn_Verifly_Modify_TaxRate_Creation_265_267_269_270() {
		BaseTest.getLogger(getClass()).info("Verifly_Modify_TaxRate_Creation_265_267_269_270");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 27;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTaxType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strTaxRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strInputLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strReturnable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReturnRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		boolean editRecord = refBackOfficeTaxRate.fn_Check_Edit_Record(strTaxName);
		BaseTest.getLogger(getClass()).info(editRecord);
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeTaxRate.fn_Send_Values_TaxRate(strTaxName, strTaxType, strTaxRate, strDescription, strInputLedger,
				strReturnable, strReturnRate, strActive);
		refBackOfficeTaxRate.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actual = refBackOfficeTaxRate.fn_Check_Record_Is_Saved_Or_Not(strTaxName);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modify_TaxRate_Creation_265_267_269_270");

	}

	@Test
	public void fn_Verifly_Delete_TaxRate_331_333() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_TaxRate_331_333");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 32;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeTaxRate.fn_Check_Delete_Record(strTaxName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_TaxRate_331_333");

	}

	@Test
	public void fn_Verifly_Delete_Inactive_TaxRate332() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_TaxRate_332");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Tax Rates";
		int intRowNumber = 33;
		String strTaxName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeTaxRate.fn_Check_Delete_Record(strTaxName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_TaxRate_332");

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
