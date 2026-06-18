package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Customer;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_LoyaltyTypes;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_LoyaltyTypes_UnitTest extends BaseTest {
	public BackOffice_Retail_LoyaltyTypes_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_LoyaltyTypes refBackOfficeLoyaltyTypes;
	BackOffice_Customer refCustomerBackOffice;

	@BeforeMethod
	public void fn_Login_And_Open_TaxRate_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeLoyaltyTypes = new BackOffice_Retail_LoyaltyTypes();
		refCustomerBackOffice = new BackOffice_Customer();
		BaseTest.getLogger(getClass()).info("Login_And_Open_Loyalty Types_Page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Loyalty Types");
		DriverManager.getWebDriver().switchTo().frame("CRM_LoyaltyTypes");
		BaseTest.getLogger(getClass()).info("Login_And_Open_Loyalty_Types-Completed*************");
	}

	@Test(enabled = false)
	public void fn_Verifly_Predefined_Loyalty_Type_Validation_LT_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Predefined_Loyalty_Type_Validation_LT_001");
		String strTaxName = "Bronze";
		String strTaxName1 = "Gold";
		String strTaxName2 = "Platinum";
		String strTaxName3 = "Silver";
		boolean actual = refBackOfficeLoyaltyTypes.fn_Loyaltytype_Validation(strTaxName, strTaxName1, strTaxName2,
				strTaxName3);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Predefined_Loyalty_Type_Validation_LT_001");
	}

	@Test
	public void fn_Verifly_Entering_LoyaltyType_Mandatory_Field_LT_002() {
		BaseTest.getLogger(getClass()).info("Verifly_Entering_Mandatory_Field_LT_002");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 25;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strRedeemAmountPerPoint = null;
		String strOrderAmountPerPoint = null;
		String strDiscountName = null;
		String strJoiningBonus = null;
		String strMinAmtSpentJoiningBonus = null;
		String strValidforDays = null;
		String strMinInvoiceAmt = null;
		String strMinRedeemPoints = null;
		String strMaxRedeemPoints = null;
		String strStartDate = null;
		String strEndDate = null;
		String strValidDate = null;
		String strDescription = null;
		String strDefaultValue = null;
		String strGroupScheme = null;
		String strIsAddon = null;

		refBackOfficeLoyaltyTypes.fn_Click_On_Add_Button();
		refBackOfficeLoyaltyTypes.fn_Send_LoyaltyType(strLoyaltyType, strRedeemAmountPerPoint, strOrderAmountPerPoint,
				strDiscountName, strJoiningBonus, strMinAmtSpentJoiningBonus, strValidforDays, strMinInvoiceAmt,
				strMinRedeemPoints, strMaxRedeemPoints, strStartDate, strEndDate, strValidDate, strDescription,
				strDefaultValue, strGroupScheme, strIsAddon);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();

		boolean actual = refBackOfficeLoyaltyTypes.fn_Check_LoyaltyType_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Entering_Mandatory_Field_LT_002");
	}

	@Test
	public void fn_Verifly_Entering_LoyaltyType_Field_LT_003_004_005_006_007_008_009_010() {
		BaseTest.getLogger(getClass()).info("Verifly_Entering_Mandatory_Field_LT_003_004_005_006_007_008_009_010");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 26;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = null;
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strJoiningBonus = null;
		String strMinAmtSpentJoiningBonus = null;
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinInvoiceAmt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strMaxRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strStartDate = null;
		String strEndDate = null;
		String strValidDate = null;
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strDefaultValue = null;
		String strGroupScheme = null;
		String strIsAddon = null;
		refBackOfficeLoyaltyTypes.fn_Click_On_Add_Button();
		refBackOfficeLoyaltyTypes.fn_Send_LoyaltyType(strLoyaltyType, strRedeemAmountPerPoint, strOrderAmountPerPoint,
				strDiscountName, strJoiningBonus, strMinAmtSpentJoiningBonus, strValidforDays, strMinInvoiceAmt,
				strMinRedeemPoints, strMaxRedeemPoints, strStartDate, strEndDate, strValidDate, strDescription,
				strDefaultValue, strGroupScheme, strIsAddon);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeLoyaltyTypes.fn_Check_LoyaltyType_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Entering_Field_LT_003_004_005_006_007_008_009_010");
	}

	@Test
	public void fn_Verifly_LoyaltyType_Entering_Field_011() {
		BaseTest.getLogger(getClass()).info("Verifly_LoyaltyType_Entering_Field_011");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 27;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strMinAmtSpentJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinInvoiceAmt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strMaxRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strStartDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		// String strValidDate = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 12);
		String strValidDate = GenericMethods.getPropertyValue("loyalityDate");
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strDefaultValue = null;
		String strGroupScheme = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strIsAddon = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyTypes.fn_Click_On_Add_Button();
		refBackOfficeLoyaltyTypes.fn_Send_LoyaltyType(strLoyaltyType, strRedeemAmountPerPoint, strOrderAmountPerPoint,
				strDiscountName, strJoiningBonus, strMinAmtSpentJoiningBonus, strValidforDays, strMinInvoiceAmt,
				strMinRedeemPoints, strMaxRedeemPoints, strStartDate, strEndDate, strValidDate, strDescription,
				strDefaultValue, strGroupScheme, strIsAddon);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeLoyaltyTypes.fn_Check_LoyaltyType_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_LoyaltyType_Entering_Field_011");
	}

	@Test
	public void fn_Verifly_LoyaltyType_Entering_Field_012_13_16_19_22_25_28_29() {
		BaseTest.getLogger(getClass()).info("Verifly_LoyaltyType_Entering_Field_012_13_16_19_22_25_28_29");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 39;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strMinAmtSpentJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinInvoiceAmt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strMaxRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strStartDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		// String strValidDate = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 12);
		String strValidDate = GenericMethods.getPropertyValue("loyalityDate");
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strDefaultValue = null;
		String strGroupScheme = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strIsAddon = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		boolean ac = refBackOfficeLoyaltyTypes.fn_Check_Edit_LoyaltyType(strEditLoyaltyType);

		refBackOfficeLoyaltyTypes.fn_Send_Edit_LoyaltyType(strLoyaltyType, strRedeemAmountPerPoint,
				strOrderAmountPerPoint, strDiscountName, strJoiningBonus, strMinAmtSpentJoiningBonus, strValidforDays,
				strMinInvoiceAmt, strMinRedeemPoints, strMaxRedeemPoints, strStartDate, strEndDate, strValidDate,
				strDescription, strDefaultValue, strGroupScheme, strIsAddon);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();

		boolean actual = refBackOfficeLoyaltyTypes.fn_Check_LoyaltyType_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_LoyaltyType_Entering_Field_012_13_16_19_22_25_28_29");
	}

	@Test
	public void fn_Verifly_LoyaltyType_Removing_Field_015_018_021_23_27_28_31() {
		BaseTest.getLogger(getClass()).info("Verifly_LoyaltyType_Removing_Field_015_018_021_23_27_28_31");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 40;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strRedeemAmountPerPoint = null;
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName = null;
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strMinAmtSpentJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strValidforDays = null;
		String strMinInvoiceAmt = null;
		String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strMaxRedeemPoints = null;
		String strStartDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strValidDate = GenericMethods.getPropertyValue("loyalityDate");
		String strDescription = null;
		String strDefaultValue = null;
		String strGroupScheme = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strIsAddon = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		boolean ac = refBackOfficeLoyaltyTypes.fn_Check_Edit_LoyaltyType(strLoyaltyType);
		refBackOfficeLoyaltyTypes.fn_Send_Edit_LoyaltyType(strLoyaltyType, strRedeemAmountPerPoint,
				strOrderAmountPerPoint, strDiscountName, strJoiningBonus, strMinAmtSpentJoiningBonus, strValidforDays,
				strMinInvoiceAmt, strMinRedeemPoints, strMaxRedeemPoints, strStartDate, strEndDate, strValidDate,
				strDescription, strDefaultValue, strGroupScheme, strIsAddon);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();

		boolean actual = refBackOfficeLoyaltyTypes.fn_Check_LoyaltyType_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_LoyaltyType_Removing_Field_015_018_021_23_27_28_31");
	}

	@Test
	public void fn_Verifly_LoyaltyType_StartDayGreaterEndDay_24() {
		BaseTest.getLogger(getClass()).info("Verifly_LoyaltyType_StartDayGreaterEndDay_24");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 41;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strRedeemAmountPerPoint = null;
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName = null;
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strMinAmtSpentJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strValidforDays = null;
		String strMinInvoiceAmt = null;
		String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strMaxRedeemPoints = null;
		String strStartDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strValidDate = GenericMethods.getPropertyValue("loyalityDate");
		String strDescription = null;
		String strDefaultValue = null;
		String strGroupScheme = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strIsAddon = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		boolean ac = refBackOfficeLoyaltyTypes.fn_Check_Edit_LoyaltyType(strLoyaltyType);
		refBackOfficeLoyaltyTypes.fn_Send_Edit_LoyaltyType(strLoyaltyType, strRedeemAmountPerPoint,
				strOrderAmountPerPoint, strDiscountName, strJoiningBonus, strMinAmtSpentJoiningBonus, strValidforDays,
				strMinInvoiceAmt, strMinRedeemPoints, strMaxRedeemPoints, strStartDate, strEndDate, strValidDate,
				strDescription, strDefaultValue, strGroupScheme, strIsAddon);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		String alertMsg = DriverManager.getWebDriver()
				.findElement(By.xpath("//tr[@id='body_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td")).getText()
				.trim();
		Assert.assertEquals(alertMsg, "msg_end_date_must_be_greater_than_start_date");

		BaseTest.getLogger(getClass()).info("Pass", "Verifly_LoyaltyType_StartDayGreaterEndDay_24");
	}

	@Test
	public void fn_Verifly_Changing_LoyaltyType_014_017_20_22_26_30() {
		BaseTest.getLogger(getClass()).info("Verifly_Changing_LoyaltyType_014_017_20_22_26_30");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 42;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strMinAmtSpentJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinInvoiceAmt = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strMaxRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strStartDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strValidDate = GenericMethods.getPropertyValue("loyalityDate");
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strDefaultValue = null;
		String strGroupScheme = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strIsAddon = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		boolean ac = refBackOfficeLoyaltyTypes.fn_Check_Edit_LoyaltyType(strLoyaltyType);
		refBackOfficeLoyaltyTypes.fn_Send_Edit_LoyaltyType(strLoyaltyType, strRedeemAmountPerPoint,
				strOrderAmountPerPoint, strDiscountName, strJoiningBonus, strMinAmtSpentJoiningBonus, strValidforDays,
				strMinInvoiceAmt, strMinRedeemPoints, strMaxRedeemPoints, strStartDate, strEndDate, strValidDate,
				strDescription, strDefaultValue, strGroupScheme, strIsAddon);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();

		boolean actual = refBackOfficeLoyaltyTypes.fn_Check_LoyaltyType_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Changing_LoyaltyType_014_017_20_22_26_30");
	}

	@Test
	public void fn_Verifly_Delete_LoyaltyType_032_034_035_036_038_039() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_LoyaltyType_032_034_035_036_038_039");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 42;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeLoyaltyTypes.fn_Delete_LoyalType(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_LoyaltyType_032_034_035_036_038_039");
	}

	@Test
	public void fn_Verifly_SystemDefined_LoayaltyType_LT_033() {
		BaseTest.getLogger(getClass()).info("Verifly_SystemDefined_LoayaltyType_LT_033");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 43;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String actualResult = refBackOfficeLoyaltyTypes.fn_Delete_Defalut_LoyalType(strLoyaltyType);
		Assert.assertEquals(actualResult, "Delete Denied");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_SystemDefined_LoayaltyType_LT_033");
	}

	@Test
	public void fn_Verifly_Mapped_Customer_LoayaltyType_LT_037() {
		BaseTest.getLogger(getClass()).info("Verifly_Mapped_Customer_LoayaltyType_LT_037");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Types";
		int intRowNumber = 44;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		// creating the loyalty type
		refBackOfficeLoyaltyTypes.fn_Click_On_Add_Button();
		refBackOfficeLoyaltyTypes.fn_Send_LoyaltyType(strLoyaltyType);
		refBackOfficeLoyaltyTypes.fn_Click_On_Save_Button();
		
		DriverManager.getWebDriver().switchTo().defaultContent();
		// creating customer
		refBackOfficeDashBoard.fn_Open_SearchPage("Customers - Business");
		DriverManager.getWebDriver().switchTo().frame("CRM_CustomersB2B");

		refCustomerBackOffice.Customer_Creation_ForLoyaltyTtpes(strLoyaltyType);
		
		DriverManager.getWebDriver().switchTo().defaultContent();

		refBackOfficeDashBoard.fn_Open_SearchPage("Loyalty Types");
		DriverManager.getWebDriver().switchTo().frame("CRM_LoyaltyTypes");

		refBackOfficeLoyaltyTypes.fn_Delete_LoyalType(strLoyaltyType);
		boolean DeleteMsg = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//span[contains(text(),'The record cannot be deleted as it is being referenced in')]"))
				.isEnabled();
		Assert.assertEquals(DeleteMsg, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mapped_Customer_LoayaltyType_LT_037");
//		boolean actual = refBackOfficeLoyaltyTypes.fn_Check_LoyaltyType_Is_Saved_Or_Not(strLoyaltyType);
//		Assert.assertEquals(actual, true);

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
