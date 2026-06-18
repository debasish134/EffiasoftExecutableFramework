package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_DiscountRules;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_DiscountRules_UnitTest extends BaseTest {
	//
	public BackOffice_Retail_DiscountRules_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_DiscountRules refBackOfficeDiscountRules;

	@BeforeMethod
	public void fn_Login_And_Open_DiscountRules_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeDiscountRules = new BackOffice_Retail_DiscountRules();
		BaseTest.getLogger(getClass()).info("Login_And_Open_DiscountRules_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Discount Rules");
		DriverManager.getWebDriver().switchTo().frame("SAL_DiscountRules");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_DiscountRules_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {

		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed");
		BaseTest.getLogger(getClass()).info("************Verifly_Element_Enable_And_Displayed**********************");
		refBackOfficeDiscountRules.Check_Element_Enable_Displayed();
		BaseTest.getLogger(getClass())
				.info("************Verifly_Element_Enable_And_Displayed_Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed_Completed");

	}

	@Test
	public void fn_Verifly_Invoice_Mandatory_Field_Validation_MA_084() {
		BaseTest.getLogger(getClass()).info("Verifly_Invoice_Mandatory_Field_Validation_MA_084");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Invoice_Mandatory_Field_Validation_MA_084**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 13;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strSalesQuantity = null;
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");

		boolean actual = refBackOfficeDiscountRules.fn_Check_Mandatory_Field_Validation(strRuleType, strDiscountName,
				strSalesQuantity, strFixedAmount, strPercentage);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Invoice_Mandatory_Field_Validation_MA_084-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Invoice_Mandatory_Field_Validation_MA_084");

	}

	@Test
	public void fn_Verifly_Iteam_Mandatory_Field_Validation_MA_085() {
		BaseTest.getLogger(getClass()).info("Verifly_Invoice_Mandatory_Field_Validation_MA_085");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Invoice_Mandatory_Field_Validation_MA_085**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 14;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strSalesQuantity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		boolean actual = refBackOfficeDiscountRules.fn_Check_Mandatory_Field_Validation(strRuleType, strDiscountName,
				strSalesQuantity, strFixedAmount, strPercentage);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"***************** Verifly_Invoice_Mandatory_Field_Validation_MA_085-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Invoice_Mandatory_Field_Validation_MA_085");

	}

	@Test
	public void fn_Verifly_Item_Level_Record_Creation_MA_086_93_95_97() {
		BaseTest.getLogger(getClass()).info("Verifly_Item_Level_Record_Creation_MA_086_93_95_97");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Item_Level_Record_Creation_MA_086_93_95_97**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 15;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		System.out.println(strSalesQuantity);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = null;
		String strtMaximumInvoiceAmount = null;
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strDiscountName);
		System.out.println(
);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"***************** Verifly_Item_Level_Record_Creation_MA_086_93_95_97-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Item_Level_Record_Creation_MA_086_93_95_97");

	}

	@Test
	public void fn_Verifly_Inactive_Item_Level_Record_Creation_MA_087() {
		BaseTest.getLogger(getClass()).info("Verifly_Inactive_Item_Level_Record_Creation_MA_087");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Inactive_Item_Level_Record_Creation_MA_087**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 16;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = null;
		String strtMaximumInvoiceAmount = null;
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strDiscountName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"***************** Verifly_Inactive_Item_Level_Record_Creation_MA_087-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Inactive_Item_Level_Record_Creation_MA_087");

	}

	@Test
	public void fn_Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96() {
		BaseTest.getLogger(getClass()).info("Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 17;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = null;
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strtMaximumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strDiscountName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"***************** Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96");

	}

	@Test
	public void fn_Verifly_Inactive_Invoice_Level_Discount_Creation_MA_097() {
		BaseTest.getLogger(getClass()).info("Verifly_Inactive_Invoice_Level_Discount_Creation_MA_097");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Inactive_Invoice_Level_Discount_Creation_MA_097**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 18;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = null;
		System.out.println(strSalesQuantity);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strtMaximumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strDiscountName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"***************** Verifly_Inactive_Invoice_Level_Discount_Creation_MA_097-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Inactive_Invoice_Level_Discount_Creation_MA_097");

	}

	@Test
	public void fn_Verifly_Iteam_Level_Existing_DiscountName_Creation_88() {
		

		BaseTest.getLogger(getClass()).info("Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 36;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = null;
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strtMaximumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
	
		boolean ActualResult = false;
		BaseTest.getLogger(getClass()).info("Verifly_Iteam_Level_Existing_DiscountName_Creation_88");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Iteam_Level_Existing_DiscountName_Creation_88**********************");

		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);
		WebElement ActualResult1 = DriverManager.getWebDriver().findElement(
				By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Discount name already exists.']"));
		GenericMethods.fnwait(5);

		System.out.println(ActualResult1.getText());
		if (ActualResult1.isDisplayed()) {
			ActualResult = true;
		}
		System.out.println(ActualResult);
		Assert.assertEquals(ActualResult1.getText(), "Discount name already exists.");
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(15);
		BaseTest.getLogger(getClass()).info(
				"***************** Verifly_Iteam_Level_Existing_DiscountName_Creation_88-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Iteam_Level_Existing_DiscountName_Creation_88");

	}

	
	
	
	
	@Test
	public void fn_Verifly_Invoice_Level_Existing_DiscountName_Creation_89() {
			
		BaseTest.getLogger(getClass()).info("Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 36;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(12);
		String strSalesQuantity = null;
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strtMaximumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		
		
		boolean ActualResult = false;
		BaseTest.getLogger(getClass()).info("Verifly_Invoice_Level_Existing_DiscountName_Creation_89");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Invoice_Level_Existing_DiscountName_Creation_89**********************");
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		WebElement ActualResult1 = DriverManager.getWebDriver().findElement(
				By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Discount name already exists.']"));
		GenericMethods.fnwait(5);
		System.out.println(ActualResult1.getText());
		if (ActualResult1.isDisplayed()) {
			ActualResult = true;
		}
		System.out.println(ActualResult);
		Assert.assertEquals(ActualResult1.getText(), "Discount name already exists.");
		GenericMethods.fnwait(15);
		DriverManager.getWebDriver().switchTo().parentFrame();
		BaseTest.getLogger(getClass()).info(
				"***************** Verifly_Invoice_Level_Existing_DiscountName_Creation_89-Completed**********************");
		System.out.println("Verifly_Invoice_Level_Existing_DiscountName_Creation_89-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Invoice_Level_Existing_DiscountName_Creation_89");

	}

	
	
	
	
	@Test
	public void fn_Verifly_Item_Level_Discount_Modification_240_241_244() {
		
		BaseTest.getLogger(getClass()).info("Verifly_Item_Level_Record_Creation_MA_086_93_95_97");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Item_Level_Record_Creation_MA_086_93_95_97**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 15;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(11);
		String strSalesQuantity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		System.out.println(strSalesQuantity);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = null;
		String strtMaximumInvoiceAmount = null;
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
	
		
		
		
		BaseTest.getLogger(getClass()).info("Verifly_Item_Level_Discount_Modification_240_241_244");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Item_Level_Discount_Modification_240_241_244**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Discount Rules";
		int intRowNumber1 = 25;
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode1 = GenericMethods.generateCouponCode(9);
		String strSalesQuantity1 = null;
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount1 = null;
		String strPercentage1 = null;
		String strMinimumInvoiceAmount1 = null;
		String strtMaximumInvoiceAmount1 = null;
		String isActive1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 9);
		String strEditDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 10);
		refBackOfficeDiscountRules.fn_Edit_Record(strEditDiscountName);
		GenericMethods.fnwait(5);
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_KeysEdit(strDiscountName1, strPromoCode1, strSalesQuantity1,
				strDescription1, strFixedAmount1, strPercentage1, strMinimumInvoiceAmount1, strtMaximumInvoiceAmount1,
				isActive1);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strDiscountName1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Item_Level_Discount_Modification_240_241_244_Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Item_Level_Discount_Modification_240_241_244_Completed");

	}

	@Test
	public void fn_Verifly_Item_Level_Discount_Modification_Changing_Values_242_245_243() {
		BaseTest.getLogger(getClass()).info("Verifly_Item_Level_Record_Creation_MA_086_93_95_97");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Item_Level_Record_Creation_MA_086_93_95_97**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 15;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		System.out.println(strSalesQuantity);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = null;
		String strtMaximumInvoiceAmount = null;
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
	
		
		BaseTest.getLogger(getClass()).info("Verifly_Item_Level_Discount_Modification_Changing_Values_242_245_243");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Item_Level_Discount_Modification_Changing_Values_242_245_243**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Discount Rules";
		int intRowNumber1 = 26;
		//String strRuleType = null;
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1);
		String strPromoCode1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 2);
		String strSalesQuantity1= null;
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 4);
		String strFixedAmount1 = null;
		String strPercentage1 = null;
		String strMinimumInvoiceAmount1 = null;
		String strtMaximumInvoiceAmount1 = null;
		String isActive1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 9);
		refBackOfficeDiscountRules.fn_Edit_Record(strDiscountName);
		GenericMethods.fnwait(5);
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_KeysEdit( strDiscountName1, strPromoCode1, strSalesQuantity1,
				strDescription1, strFixedAmount1, strPercentage1, strMinimumInvoiceAmount1, strtMaximumInvoiceAmount1,
				isActive1);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		//DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual1 = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strDiscountName1);
		System.out.println(actual1);
		// Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Item_Level_Discount_Modification_Changing_Values_242_245_243 _Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Item_Level_Discount_Modification_Changing_Values_242_245_243");

	}

	@Test
	public void fn_Verifly_Invoice_Level_Discount_Modification_247_248_251_253_256() {
		

		BaseTest.getLogger(getClass()).info("Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 17;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = null;
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strtMaximumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		
	
		
		BaseTest.getLogger(getClass()).info("Verifly_Invoice_Level_Discount_Modification_247_248_251_253_256");
		BaseTest.getLogger(getClass())
				.info("************ Invoice_Level_Discount_Modification_247_248_251_253_256**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Discount Rules";
		int intRowNumber1 = 27;
		String strPromoCode1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 2);
		String strSalesQuantity1 = null;
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 4);
		String strFixedAmount1 = null;
		String strPercentage1 = null;
		String strMinimumInvoiceAmount1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 7);
		String strtMaximumInvoiceAmount1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 8);
		String isActive1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 9);
		String strEditDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 10);
		refBackOfficeDiscountRules.fn_Edit_Record(strDiscountName);
		GenericMethods.fnwait(5);
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_KeysEdit(strEditDiscountName1, strPromoCode1, strSalesQuantity1,
				strDescription1, strFixedAmount1, strPercentage1, strMinimumInvoiceAmount1, strtMaximumInvoiceAmount1,
				isActive1);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual1 = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strEditDiscountName1);
		System.out.println(actual1);
		// Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Invoice_Level_Discount_Modification_247_248_251_253_256_Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"Invoice_Level_Discount_Modification_247_248_251_253_256_Completed");

	}

	@Test
	public void fn_Verifly_Invoice_Level_Discount_Modification_250_249_252_255_254_258_257() {
		BaseTest.getLogger(getClass()).info("Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Active_Invoice_Level_Discount_Creation_MA_090_92_94_96**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 17;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strPromoCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 2);
		String strPromoCode = GenericMethods.generateCouponCode(10);
		String strSalesQuantity = null;
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPercentage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strMinimumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strtMaximumInvoiceAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeDiscountRules.fn_Send_Keys(strRuleType, strDiscountName, strPromoCode, strSalesQuantity,
				strDescription, strFixedAmount, strPercentage, strMinimumInvoiceAmount, strtMaximumInvoiceAmount,
				isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		
		
		BaseTest.getLogger(getClass()).info("Verifly_Invoice_Level_Discount_Modification_250_249_252_255_254_258_257");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Invoice_Level_Discount_Modification_250_249_252_255_254_258_257**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Discount Rules";
		int intRowNumber1 = 28;
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1);
		String strPromoCode1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 2);
		String strSalesQuantity1 = null;
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 4);
		String strFixedAmount1 = null;
		String strPercentage1 = null;
		String strMinimumInvoiceAmount1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 7);
		String strtMaximumInvoiceAmount1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 8);
		String isActive1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 9);
		refBackOfficeDiscountRules.fn_Edit_Record(strDiscountName);
		GenericMethods.fnwait(5);
		refBackOfficeDiscountRules.fn_Send_KeysEdit( strDiscountName1, strPromoCode1, strSalesQuantity1,
				strDescription1, strFixedAmount1, strPercentage1, strMinimumInvoiceAmount1, strtMaximumInvoiceAmount1,
				isActive1);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeDiscountRules.fn_Check_Record_Is_Saved_Or_Not(strDiscountName1);
		System.out.println(actual);
		// Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Invoice_Level_Discount_Modification_250_249_252_255_254_258_257_Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Invoice_Level_Discount_Modification_250_249_252_255_254_258_257_Completed");

	}

	@Test
	public void fn_Verifly_Iteam_Level_Active_Record_Discount_Deletion_323_330() {
		BaseTest.getLogger(getClass()).info("Verifly_Iteam_Level_Active_Record_Discount_Deletion_323_330");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Iteam_Level_Active_Record_Discount_Deletion_323_330**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 15;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);

		String strSalesQuantity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		System.out.println(strSalesQuantity);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		refBackOfficeDiscountRules.fn_Send_Keys_Mandatory(strRuleType, strDiscountName, strFixedAmount,
				strSalesQuantity, isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeDiscountRules.fn_Delete_Record(strDiscountName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Iteam_Level_Active_Record_Discount_Deletion_323_330 _Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Iteam_Level_Active_Record_Discount_Deletion_323_330");

	}

	@Test
	public void fn_Verifly_Iteam_Level_INActive_Record_Discount_Deletion_324() {
		BaseTest.getLogger(getClass()).info("Verifly_Iteam_Level_INActive_Record_Discount_Deletion_324");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Iteam_Level_INActive_Record_Discount_Deletion_324**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 16;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);

		String strSalesQuantity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);

		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);

		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		refBackOfficeDiscountRules.fn_Send_Keys_Mandatory(strRuleType, strDiscountName, strFixedAmount,
				strSalesQuantity, isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();

		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeDiscountRules.fn_Delete_Record(strDiscountName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Iteam_Level_INActive_Record_Discount_Deletion_324 _Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Iteam_Level_INActive_Record_Discount_Deletion_324");

	}

	@Test
	public void fn_Verifly_Invoice_Level_Active_Record_Discount_Deletion_325_329() {
		BaseTest.getLogger(getClass()).info("Verifly_Invoice_Level_Active_Record_Discount_Deletion_325_329");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Invoice_Level_Active_Record_Discount_Deletion_325_329**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 17;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strSalesQuantity = null;
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);

		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);

		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		refBackOfficeDiscountRules.fn_Send_Keys_Mandatory(strRuleType, strDiscountName, strFixedAmount,
				strSalesQuantity, isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();

		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);

		boolean actual = refBackOfficeDiscountRules.fn_Delete_Record(strDiscountName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Invoice_Level_Active_Record_Discount_Deletion_325_329 _Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Invoice_Level_Active_Record_Discount_Deletion_325_329");

	}

	@Test
	public void fn_Verifly_Invoice_Level_INActive_Record_Discount_Deletion_326() {
		BaseTest.getLogger(getClass()).info("Verifly_Invoice_Level_INActive_Record_Discount_Deletion_326");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Invoice_Level_INActive_Record_Discount_Deletion_326**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Discount Rules";
		int intRowNumber = 18;
		String strRuleType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strSalesQuantity = null;
		System.out.println(strSalesQuantity);
		String strFixedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String isActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);

		refBackOfficeDiscountRules.fn_Click_On_Add_Button();
		refBackOfficeDiscountRules.fn_Send_Keys_Mandatory(strRuleType, strDiscountName, strFixedAmount,
				strSalesQuantity, isActive);
		refBackOfficeDiscountRules.fn_Click_On_Save_Button();

		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);

		boolean actual = refBackOfficeDiscountRules.fn_Delete_Record(strDiscountName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Invoice_Level_INActive_Record_Discount_Deletion_326 _Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Invoice_Level_INActive_Record_Discount_Deletion_326F");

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
