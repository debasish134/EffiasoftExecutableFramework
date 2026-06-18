package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_CustomerSegments;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_CustomerSegments_UnitTest extends BaseTest {
	public BackOffice_Retail_CustomerSegments_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_CustomerSegments refCustomerSegments;

	@BeforeMethod
	public void fn_Login_And_Open_CustomerSegments_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refCustomerSegments = new BackOffice_Retail_CustomerSegments();
		BaseTest.getLogger(getClass()).info("Login_And_Open_CustomerSegments_Page");

		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Customer Segments");
		DriverManager.getWebDriver().switchTo().frame("CRM_CustomerSegments");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_CustomerSegments_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_BO_CS_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BO_CS_001");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_CS_001**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";
		int intRowNumber = 14;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath("//tr[@id='body_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td")).getText();
		Assert.assertEquals(strErrorMsg, "Field  'Business Type' must be selected.");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_CS_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BO_CS_001");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_BO_CS_002() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BO_CS_002");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_CS_002**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";
		int intRowNumber = 15;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath("//tr[@id='body_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td")).getText();
		System.out.println(strErrorMsg);
		Assert.assertEquals(strErrorMsg, "Field  'Segment' must be entered.");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_CS_002-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BO_CS_002");

	}

	@Test
	public void fn_Verifly_CustomerSegment_Creation_With_B2B_03_BO_CS_004() {
		BaseTest.getLogger(getClass()).info("Verifly_CustomerSegment_Creation_With_B2B_03_BO_CS_004");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";
		int intRowNumber = 16;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		boolean actual = refCustomerSegments.fn_CustomerSegment_Saved_Or_Not(strSegment);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_CustomerSegment_Creation_With_B2B_03_BO_CS_004-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_CustomerSegment_Creation_With_B2B_03_BO_CS_004");

	}

	@Test
	public void fn_Verifly_CustomerSegment_Creation_With_B2C_BO_CS_005() {
		BaseTest.getLogger(getClass()).info("Verifly_CustomerSegment_Creation_With_B2C_03_BO_CS_005");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";
		int intRowNumber = 17;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		boolean actual = refCustomerSegments.fn_CustomerSegment_Saved_Or_Not(strSegment);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_CustomerSegment_Creation_With_B2C_03_BO_CS_005-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_CustomerSegment_Creation_With_B2C_03_BO_CS_005");

	}

	@Test
	public void fn_Verifly_Edit_CustomerSegment_Creation_With_B2B_BO_CS_007() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_CustomerSegment_Creation_With_B2B_BO_CS_007");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_CustomerSegment_Creation_With_B2B_BO_CS_007**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";
		int intRowNumber = 20;

		int intRowNumber1 = 16;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		GenericMethods.fnwait(6);

		String strEditSegmentcustomer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strEditBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		// String strEditSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		refCustomerSegments.fn_Edit_CustomerSegment(strSegment);
		GenericMethods.fnwait(4);
		refCustomerSegments.fn_Edit_CustomerSegments(strEditSegmentcustomer, strEditBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		boolean actual = refCustomerSegments.fn_CustomerSegment_Saved_Or_Not(strEditSegmentcustomer);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Edit_CustomerSegment_Creation_With_B2B_BO_CS_007-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_CustomerSegment_Creation_With_B2B_BO_CS_007");

	}

	@Test
	public void fn_Verifly_Edit_CustomerSegment_Creation_With_B2c_BO_CS_008() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_CustomerSegment_Creation_With_B2C_BO_CS_008");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_CustomerSegment_Creation_With_B2C_BO_CS_008**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";
		int intRowNumber = 21;

		int intRowNumber1 = 17;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		GenericMethods.fnwait(6);

		String strEditSegmentcustomer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strEditBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		// String strEditSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		refCustomerSegments.fn_Edit_CustomerSegment(strSegment);
		refCustomerSegments.fn_Edit_CustomerSegments(strEditSegmentcustomer, strEditBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		boolean actual = refCustomerSegments.fn_CustomerSegment_Saved_Or_Not(strEditSegmentcustomer);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Edit_CustomerSegment_Creation_With_B2C_BO_CS_008-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_CustomerSegment_Creation_With_B2C_BO_CS_008");

	}

	@Test
	public void fn_Verifly_Delete_CustomerSegment_B2B() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_CustomerSegment_B2B");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_CustomerSegment_B2B**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";

		int intRowNumber = 16;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		GenericMethods.fnwait(6);
		boolean actual = refCustomerSegments.fn_Delete_CustomerSegment(strSegment);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_CustomerSegment_B2B-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_CustomerSegment_B2B");

	}

	@Test
	public void fn_Verifly_Delete_CustomerSegment_B2C() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_CustomerSegment_B2C");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_CustomerSegment_B2C**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Customer Segments";

		int intRowNumber1 = 17;
		String strSegment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBusinessType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		refCustomerSegments.fn_Click_On_New_Button();
		refCustomerSegments.fn_Send_Values_CustomerSegments(strSegment, strBusinessType);
		refCustomerSegments.fn_Click_On_Save_Button();
		GenericMethods.fnwait(6);
		boolean actual = refCustomerSegments.fn_Delete_CustomerSegment(strSegment);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_CustomerSegment_B2C-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_CustomerSegment_B2C");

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
