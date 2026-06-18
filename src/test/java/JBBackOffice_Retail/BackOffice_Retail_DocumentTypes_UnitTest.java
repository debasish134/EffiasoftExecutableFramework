package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_DocumentTypes;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_DocumentTypes_UnitTest extends BaseTest {
	public BackOffice_Retail_DocumentTypes_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_DocumentTypes refBackOfficeDocumentTypes;

	@BeforeMethod
	public void fn_Login_And_Open_DocumentTypes_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeDocumentTypes = new BackOffice_Retail_DocumentTypes();
		BaseTest.getLogger(getClass()).info("Login_And_Open_DocumentTypes_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Document Types");
		DriverManager.getWebDriver().switchTo().frame("COM_DocumentTypes");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_DocumentTypes_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithOut_DocumentType() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_WithOut_DocumentType");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_WithOut_DocumentType**********************");
		String strDocumentType = null;
		String strShowInReceipt = null;
		refBackOfficeDocumentTypes.fn_Click_On_Add_Button();
		refBackOfficeDocumentTypes.fn_Create_DocumentTypes(strDocumentType, strShowInReceipt);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		String errorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath("//tr[@id='body_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td")).getText();
		Assert.assertEquals(errorMsg.trim(), "Field  'Document Type' must be entered.");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_WithOut_DocumentType-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_WithOut_DocumentType");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_DocumentTypeCreation() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_DocumentTypeCreation");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_DocumentTypeCreation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Document Type";
		int intRowNumber = 1;
		String strDocumentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeDocumentTypes.fn_Click_On_Add_Button();
		refBackOfficeDocumentTypes.fn_Create_DocumentTypes(strDocumentType, strShowInReceipt);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeDocumentTypes.fn_DocumentTypes_Is_SavedOrNot(strDocumentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_DocumentTypeCreation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_DocumentTypeCreation");

	}

	@Test
	public void fn_Verifly_DocumentTypeCreation() {
		BaseTest.getLogger(getClass()).info("Verifly_DocumentTypeCreation");
		BaseTest.getLogger(getClass()).info("************Verifly_DocumentTypeCreation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Document Type";
		int intRowNumber = 2;
		String strDocumentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeDocumentTypes.fn_Click_On_Add_Button();
		refBackOfficeDocumentTypes.fn_Create_DocumentTypes(strDocumentType, strShowInReceipt);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeDocumentTypes.fn_DocumentTypes_Is_SavedOrNot(strDocumentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_DocumentTypeCreation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_DocumentTypeCreation");

	}

	@Test
	public void fn_Verifly_Edit_DocumentTypeCreation() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_DocumentTypeCreation");
		BaseTest.getLogger(getClass()).info("************Verifly_Edit_DocumentTypeCreation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Document Type";
		int intRowNumber = 6;

		int intRowNumber1 = 2;
		String strDocumentType1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		refBackOfficeDocumentTypes.fn_Click_On_Add_Button();
		refBackOfficeDocumentTypes.fn_Create_DocumentTypes(strDocumentType1, strShowInReceipt1);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);

		// String strEditDocumentType = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0);
		String strDocumentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeDocumentTypes.fn_Edit_DocumentTypes(strDocumentType1);
		GenericMethods.fnwait(3);
		refBackOfficeDocumentTypes.fn_Edit_DocumentTypes(strDocumentType, strShowInReceipt);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);
		boolean actual = refBackOfficeDocumentTypes.fn_DocumentTypes_Is_SavedOrNot(strDocumentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_DocumentTypeCreation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_DocumentTypeCreation");

	}

	@Test
	public void fn_Verifly_Edit_Changing_DocumentTypeCreation() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_Changing_DocumentTypeCreation");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_Changing_DocumentTypeCreation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Document Type";
		int intRowNumber = 7;

		int intRowNumber1 = 2;
		String strDocumentType1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		refBackOfficeDocumentTypes.fn_Click_On_Add_Button();
		refBackOfficeDocumentTypes.fn_Create_DocumentTypes(strDocumentType1, strShowInReceipt1);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);

		// String strEditDocumentType = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0);
		String strDocumentType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeDocumentTypes.fn_Edit_DocumentTypes(strDocumentType1);
		refBackOfficeDocumentTypes.fn_Edit_DocumentTypes(strDocumentType, strShowInReceipt);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeDocumentTypes.fn_DocumentTypes_Is_SavedOrNot(strDocumentType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_Changing_DocumentTypeCreation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_Changing_DocumentTypeCreation");

	}

	@Test
	public void fn_Verifly_Delete_DocumentType() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_DocumentType");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_DocumentType**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Document Type";
		int intRowNumber1 = 2;
		String strDocumentType1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		refBackOfficeDocumentTypes.fn_Click_On_Add_Button();
		refBackOfficeDocumentTypes.fn_Create_DocumentTypes(strDocumentType1, strShowInReceipt1);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);

		boolean actual = refBackOfficeDocumentTypes.fn_Delete_DocumentTypes(strDocumentType1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_DocumentType-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_DocumentType");

	}

	@Test
	public void fn_Verifly_Delete_DocumentTypeWithoutShowInReceipt() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_DocumentTypeWithoutShowInReceipt");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_DocumentTypeWithoutShowInReceipt**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Document Type";
		int intRowNumber1 = 2;
		String strDocumentType1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strShowInReceipt1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		refBackOfficeDocumentTypes.fn_Click_On_Add_Button();
		refBackOfficeDocumentTypes.fn_Create_DocumentTypes(strDocumentType1, strShowInReceipt1);
		refBackOfficeDocumentTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);

		boolean actual = refBackOfficeDocumentTypes.fn_Delete_DocumentTypes(strDocumentType1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_DocumentTypeWithoutShowInReceipt-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_DocumentTypeWithoutShowInReceipt");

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
