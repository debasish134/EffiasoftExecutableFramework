package JBBackOffice_Retail;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_Supplier;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_Supplier_UnitTest extends BaseTest {

	public BackOffice_Retail_Supplier_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_Supplier refSupplier;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Suppliers_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refSupplier = new BackOffice_Retail_Supplier();
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Suppliers_page");
		System.out.println("Do_Login_And_Open_Suppliers_page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Suppliers");
		System.out.println("Do_Login_And_Open_Suppliers_page-Completed");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed_Supplier() {

		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed_Supplier");
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Check_Element_Enable();
		DriverManager.getWebDriver().switchTo().parentFrame();
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed_Supplier");

	}

	@Test
	public void fn_Verifly_Supplier_Mandatory_Field_Validation() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Mandatory_Field_Validation");
		// DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 35;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strStateCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCityCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		boolean ActualResult = refSupplier.fn_Check_Supplier_Creation_Mandatory_Field_Category(strOrganization,
				strStatus, strCountryCode, strStateCode, strCityCode);
		System.out.println(ActualResult);
		System.out.println("Verifly_Supplier_Mandatory_Field_Validation-Completed");
		Assert.assertEquals(ActualResult, true);
		DriverManager.getWebDriver().switchTo().defaultContent();
		System.out.println("Successfully Verifly_Supplier_Mandatory_Field_Validation-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Supplier_Mandatory_Field_Validation");

	}

	@Test
	public void fn_Verifly_Supplier_Creation_With_Mandatory_Field_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Creation_With_Mandatory_Field_Creation");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 36;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCreditDay = null;
		String strPhoneNumber = null;
		String strEmailId = null;
		String StrPinCode = null;
		String strAddresss = null;
		String strVATNo = null;
		String strGSTNo = null;
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");

		refSupplier.fn_Click_On_Add_New_Button();
		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass",
				"Successfully Verifly_Supplier_Creation_With_Mandatory_Field_Creation");

	}

	@Test
	public void fn_Verifly_Supplier_Creation_With_ActiveSupplier() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Creation_With_ActiveSupplier");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 37;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Supplier_Creation_With_ActiveSupplier");

	}

	@Test
	public void fn_Verifly_Supplier_Creation_With_Existing_Organization_Name() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Creation_With_Existing_Organization_Name");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 37;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String ActualResult = refSupplier.fn_Enter_Existing_Supplier(strOrganization);
		Assert.assertEquals(ActualResult, "Organization name must be unique");
		DriverManager.getWebDriver().switchTo().defaultContent();

		// DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Supplier_Creation_With_Existing_Organization_Name");

	}

	@Test
	public void fn_Verifly_Supplier_Creation_With_InactiveSupplier() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Creation_With_InActiveSupplier");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 36;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strOrganizationEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strOrganizationEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = "";

		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);
		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Supplier_Creation_With_InActiveSupplier");

	}

	@Test
	public void fn_Verifly_Supplier_Edit_Entering_Values() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Edit_Entering_Values");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 38;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strOrganizationEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strOrganizationEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		
		// DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Check_Record_EditRecord(strOrganization);
		GenericMethods.fnwait(5);

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganizationEdit, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();
		// System.out.println(strOrganizationEditValue);
		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganizationEdit);

		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Supplier_Edit_Entering_Values");

	}

	@Test
	public void fn_Verifly_Supplier_Edit_Changing_Values() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Edit_Changing_Values");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 39;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strOrganizationEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strOrganizationEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		// DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Check_Record_EditRecord(strOrganization);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);

		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Supplier_Edit_Changing_Values");

	}

	@Test
	public void fn_Verifly_Supplier_Removing_Values() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Removing_Values");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 40;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);

		refSupplier.fn_Check_Record_EditRecord(strOrganization);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();
		refSupplier.fn_Removing_Supplier_Values(strOrganization);

		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);

		Assert.assertEquals(ActualResult, true);
		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Supplier_Removing_Values");

	}

	@Test
	public void fn_Verifly_Supplier_Delete_Record() {
		BaseTest.getLogger(getClass()).info("fn_Verifly_Supplier_Delete_Record");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 40;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		// DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");

		refSupplier.fn_Check_Record_DeleteRecord(strOrganization);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, false);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Supplier_Delete_Record");

	}

	@Test
	public void fn_Verifly_Supplier_Delete_Record_Inactive() {
		BaseTest.getLogger(getClass()).info("Verifly_Supplier_Delete_Record_Inactive");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 36;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		// DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");

		refSupplier.fn_Check_Record_DeleteRecord(strOrganization);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, false);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Supplier_Delete_Record_Inactive");

	}

	@Test
	public void fn_Verifly_Supplier_Creation_With_InactiveSupplier_002() {
		BaseTest.getLogger(getClass()).info("fn_Verifly_Supplier_Creation_With_InactiveSupplier_002");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 36;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strOrganizationEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strOrganizationEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = "";

		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);
		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Supplier_Creation_With_InactiveSupplier_002");

	}

	@Test
	public void fn_Verifly_Supplier_Creation_With_activeSupplier_003() {
		BaseTest.getLogger(getClass()).info("fn_Verifly_Supplier_Creation_With_activeSupplier_003");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 42;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strOrganizationEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strOrganizationEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = "";
		
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);
		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Supplier_Creation_With_activeSupplier_003");

	}

	@Test
	public void create_Supplier_Creation_With_Purchase_Order() {
		BaseTest.getLogger(getClass()).info("create_Supplier_Creation_With_Purchase_Order");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 43;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "create_Supplier_Creation_With_Purchase_Order");

	}

	@Test
	public void create_Supplier_Creation_With_PurchaseModule() {
		BaseTest.getLogger(getClass()).info("create_Supplier_Creation_With_PurchaseModule");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 44;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass", "create_Supplier_Creation_With_PurchaseModule");

	}

	@Test
	public void supplier_Creation_With_TCS_Applicable_Organization_Level_For_Purchase_Invoice() {
		BaseTest.getLogger(getClass())
				.info("supplier_Creation_With_TCS_Applicable_Organization_Level_For_Purchase_Invoice");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 45;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass",
				"supplier_Creation_With_TCS_Applicable_Organization_Level_For_Purchase_Invoice");

	}

	@Test
	public void supplier_Creation_With_TCS_Applicable_Branch_Level_For_Purchase_Invoice() {
		BaseTest.getLogger(getClass())
				.info("supplier_Creation_With_TCS_Applicable_Organization_Level_For_Purchase_Invoice");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Suppliers";
		int intRowNumber = 46;
		String strOrganization = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStatus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountryCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCreditDay = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String StrPinCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strAddresss = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		refSupplier.fn_Click_On_Add_New_Button();

		refSupplier.fn_Sending_Values_To_AllTextFields(strOrganization, strCountryCode, strStatus, strCreditDay,
				strPhoneNumber, strEmailId, strState, strCity, StrPinCode, strAddresss, strVATNo, strGSTNo);
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean ActualResult = refSupplier.fn_Check_Record_SavedOrNot(strOrganization);
		Assert.assertEquals(ActualResult, true);

		DriverManager.getWebDriver().switchTo().defaultContent();
		BaseTest.getLogger(getClass()).info("Pass",
				"supplier_Creation_With_TCS_Applicable_Organization_Level_For_Purchase_Invoice");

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
