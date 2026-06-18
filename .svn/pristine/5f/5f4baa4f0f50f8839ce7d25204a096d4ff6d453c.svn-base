package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_LoyaltyRules;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_LoyaltyRules_UnitTest extends BaseTest {
	public BackOffice_Retail_LoyaltyRules_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_LoyaltyRules refBackOfficeLoyaltyRules;

	@BeforeMethod
	public void fn_Login_And_Open_LoyaltyRules_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeLoyaltyRules = new BackOffice_Retail_LoyaltyRules();
		BaseTest.getLogger(getClass()).info("Login_And_Open_LoyaltyRules_Page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Loyalty Rules");
		DriverManager.getWebDriver().switchTo().frame("CRM_LoyaltyRules");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_LoyaltyRules_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {
		BaseTest.getLogger(getClass()).info("************Verifly_Element_Enable_And_Displayed**********************");
		boolean actual = refBackOfficeLoyaltyRules.Check_Element_Enable_Displayed();
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Element_Enable_And_Displayed_Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed_Completed");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_BO_LR_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BO_LR_001");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_LR_001**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 9;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);
		String actual = DriverManager.getWebDriver()
				.findElement(By.xpath("//td[@id='body_lookup_LoyaltyTypeID_callbackFields_txt_TextField_ETC']"))
				.getText();
		System.out.println(actual);
		Assert.assertEquals(actual, "Please select loyalty type");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_LR_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BO_LR_001");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithLoyaltyType_BO_LR_002() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BO_LR_002");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_LR_002**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 11;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);
		String actual = DriverManager.getWebDriver().findElement(By.xpath(
				"//span[@id='popupMessage_lblStatusMessage'][text()='Please select at least one of the fields :Branch,Country,Region,State,City']"))
				.getText();
		System.out.println(actual);
		Assert.assertEquals(actual, "Please select at least one of the fields :Branch,Country,Region,State,City");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_LR_002-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BO_LR_002");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_Mandatory_Field_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 10;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Creation");

	}

	@Test
	public void fn_Verifly_Non_Mandatory_Field_Creation_003_004_005_006_007_008_009_010_011_012() {
		BaseTest.getLogger(getClass())
				.info("Verifly_Non_Mandatory_Field_Creation_003_004_005_006_007_008_009_010_011_012");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Non_Mandatory_Field_Creation_003_004_005_006_007_008_009_010_011_012**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 12;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = GenericMethods.getPropertyValue("strValidityDate");
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = GenericMethods.getPropertyValue("strStartDateTime");
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = GenericMethods.getPropertyValue("strEndDateTime");
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************Verifly_Non_Mandatory_Field_Creation_003_004_005_006_007_008_009_010_011_012-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Non_Mandatory_Field_Creation_003_004_005_006_007_008_009_010_011_012");

	}

	@Test
	public void fn_Verifly_Non_Mandatory_Field_Creation_02() {
		BaseTest.getLogger(getClass()).info("Verifly_Non_Mandatory_Field_Creation_02");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Non_Mandatory_Field_Creation_02**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 13;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = GenericMethods.getPropertyValue("strValidityDate");
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = GenericMethods.getPropertyValue("strStartDateTime");
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = GenericMethods.getPropertyValue("strEndDateTime");
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		GenericMethods.fnwait(5);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();

		boolean actual = refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Non_Mandatory_Field_Creation_02-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Non_Mandatory_Field_Creation_02");

	}

	@Test
	public void fn_Verifly_Existing_Loyalty_Type_014() {
		BaseTest.getLogger(getClass()).info("fn_Verifly_Existing_Loyalty_Type_014");
		BaseTest.getLogger(getClass()).info("************fn_Verifly_Existing_Loyalty_Type_014**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 14;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = GenericMethods.getPropertyValue("strValidityDate");
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = GenericMethods.getPropertyValue("strStartDateTime");
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = GenericMethods.getPropertyValue("strEndDateTime");
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);
		refBackOfficeLoyaltyRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);
		boolean alertMsg = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Loyalty rule already exists']"))
				.isDisplayed();
		Assert.assertEquals(alertMsg, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Non_Mandatory_Field_Creation_014-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Non_Mandatory_Field_Creation_014");

	}

	@Test
	public void fn_Verifly_Modifly_Existing_Loyalty_Type_42() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Existing_Loyalty_Type_42");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Modifly_Existing_Loyalty_Type_42**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 26;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strEditLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = GenericMethods.getPropertyValue("strValidityDate");
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = GenericMethods.getPropertyValue("strStartDateTime");
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = GenericMethods.getPropertyValue("strEndDateTime");
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strEditLoyaltyType);
		
		refBackOfficeLoyaltyRules.fn_Click_On_Edit_Button(strEditLoyaltyType);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		/*
		 * boolean alertMsg = DriverManager.getWebDriver() .findElement( By.
		 * xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Loyalty rule already exists']"
		 * )) .isDisplayed(); System.out.println(alertMsg); String str123 =
		 * DriverManager.getWebDriver() .findElement( By.
		 * xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Loyalty rule already exists']"
		 * )) .getText(); System.out.println(str123); Assert.assertEquals(alertMsg,
		 * true);
		 */
		BaseTest.getLogger(getClass())
				.info("************Verifly_Modifly_Existing_Loyalty_Type_42-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Existing_Loyalty_Type_42");

	}

	@Test
	public void fn_Verifly_Modifly_Loyalty_Types_15_19_22_25_27_29_32_35_38() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Loyalty_Types_15_19_22_25_27_29_32_35_38");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 27;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strEditLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		System.out.println(strLoyaltyType);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = GenericMethods.getPropertyValue("strValidityDate");
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = GenericMethods.getPropertyValue("strStartDateTime");
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = GenericMethods.getPropertyValue("strEndDateTime");
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strEditLoyaltyType);
		refBackOfficeLoyaltyRules.fn_Click_On_Edit_Button(strEditLoyaltyType);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Loyalty_Types_15_19_22_25_27_29_32_35_38-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Loyalty_Types_15_19_22_25_27_29_32_35_38");

	}

	@Test
	public void fn_Verifly_Changing_Loyalty_Types_17_20_23_26_28_30_33_36_39() {
		BaseTest.getLogger(getClass()).info("Verifly_Changing_Loyalty_Types_17_20_23_26_28_30_33_36_39");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 28;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = GenericMethods.getPropertyValue("strValidityDate");
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = GenericMethods.getPropertyValue("strStartDateTime");
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = GenericMethods.getPropertyValue("strEndDateTime");
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		refBackOfficeLoyaltyRules.fn_Click_On_Edit_Button(strLoyaltyType);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Verifly_Changing_Loyalty_Types_17_20_23_26_28_30_33_36_39-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Changing_Loyalty_Types_17_20_23_26_28_30_33_36_39");

	}

	@Test
	public void fn_Verifly_Removing_Loyalty_Types_18_21_24_31_34_37_40() {
		BaseTest.getLogger(getClass()).info("Verifly_Removing_Loyalty_Types_18_21_24_31_34_37_40");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 29;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strUserBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strValidforDays = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strMinAmountSpentforJoiningBonus = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 13);
		String strValidityDate = GenericMethods.getPropertyValue("strValidityDate");
		String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strStartDateTime = GenericMethods.getPropertyValue("strStartDateTime");
		String strMinimumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strEndDateTime = GenericMethods.getPropertyValue("strEndDateTime");
		String strMaximumRedeemPoints = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		refBackOfficeLoyaltyRules.fn_Click_On_Edit_Button(strLoyaltyType);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refBackOfficeLoyaltyRules.fn_Send_LoyaltyRule(strLoyaltyType, strUserBranch, strCountry,
				strRedeemAmountPerPoint, strRegion, strOrderAmountPerPoint, strState, strDiscountRule, strCity,
				strJoiningBonus, strValidforDays, strMinAmountSpentforJoiningBonus, strValidityDate,
				strMinInvoiceAmount, strStartDateTime, strMinimumRedeemPoints, strEndDateTime, strMaximumRedeemPoints);
		refBackOfficeLoyaltyRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Is_Saved_Or_Not(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Verifly_Removing_Loyalty_Types_18_21_24_31_34_37_40-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Removing_Loyalty_Types_18_21_24_31_34_37_40");

	}

	@Test
	public void fn_Delete_Loyalty_Type_041() {
		BaseTest.getLogger(getClass()).info("Delete_Loyalty_Type_041");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Loyalty Rules";
		int intRowNumber = 30;
		String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeLoyaltyRules.fn_Check_LoyaltyRule_Delete(strLoyaltyType);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Delete_Loyalty_Type_041-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Delete_Loyalty_Type_041");

	}

	@Test
	public void fn_Checking_Shorting() {
		BaseTest.getLogger(getClass()).info("_Checking_Shorting");
		refBackOfficeLoyaltyRules.fn_Check_Shorting();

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
