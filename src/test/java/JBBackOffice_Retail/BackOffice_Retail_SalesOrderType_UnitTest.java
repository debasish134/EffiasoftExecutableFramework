package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_SalesOrderType;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_SalesOrderType_UnitTest extends BaseTest {
	public BackOffice_Retail_SalesOrderType_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_SalesOrderType refBackOfficeSalesOrderType;

	@BeforeMethod
	public void fn_Login_And_Open_SalesOrderType_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeSalesOrderType = new BackOffice_Retail_SalesOrderType();
		BaseTest.getLogger(getClass()).info("Login_And_Open_SalesOrderType_Page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Sales Order Types");
		DriverManager.getWebDriver().switchTo().frame("SAL_SalesOrderTypes");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_SalesOrderType_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {
		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed");
		boolean actual = refBackOfficeSalesOrderType.Check_Element_Enable_Displayed();
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed");

	}

	@Test
	public void fn_Verifly_Entering_SalesOrderType_Standard_SO_001_004_007_009_012_015_018_023() {
		BaseTest.getLogger(getClass())
				.info("Verifly_Entering_SalesOrderType_Standard_SO_001_004_007_009_012_015_018_023");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 1;
		String strSalesOrderTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPackagingProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDeliveryProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strNoofInvoicePrint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strRoundingMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderTypeCode);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeSalesOrderType.fn_SalesOrderType_Saved_Or_Not(strSalesOrderTypeCode);
		// BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Entering_SalesOrderType_Standard_SO_001_004_007_009_012_015_018_023");

	}

	@Test
	public void fn_Verifly_Removing_Standard_SalesOrderType_SO_003_006_011_014_017_020() {
		BaseTest.getLogger(getClass()).info("Verifly_Removing_Standard_SalesOrderType_SO_003_006_011_014_017_020");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 2;
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPackagingProduct = null;
		String strDiscountName1 = null;
		String strDeliveryProduct = null;
		String strTaxGroupName = null;
		String strNoofInvoicePrint = null;
		String strDescription = null;
		String strRoundingMethod = null;
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderType);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeSalesOrderType.fn_SalesOrderType_Saved_Or_Not(strSalesOrderType);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Removing_Standard_SalesOrderType_SO_003_006_011_014_017_020");

	}

	@Test (enabled = false)
	public void fn_Verifly_Existing_Standard_SalesOrderTypeName_SO_008() {
		BaseTest.getLogger(getClass()).info("Verifly_Existing_Standard_SalesorderTypeName_SO_008");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 6;
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEditSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPackagingProduct = null;
		String strDiscountName1 = null;
		String strDeliveryProduct = null;
		String strTaxGroupName = null;
		String strNoofInvoicePrint = null;
		String strDescription = null;
		String strRoundingMethod = null;
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderType);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strEditSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		String actual = DriverManager.getWebDriver().findElement(By.xpath(
				"//img[@src='https://bitkemy.justbilling.co/Images/MsgIcons/error.png']//parent::div//following-sibling::div//span"))
				.getText();
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, "Cannot save duplicate record for the column SalesOrderType");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Existing_Standard_SalesorderTypeName_SO_008");

	}

	@Test
	public void fn_Verifly_Changing_Standard_SalesOrderType_SO_002_005_010_013_016_019() {
		BaseTest.getLogger(getClass()).info("Verifly_Changing_Standard_SalesOrderType_SO_002_005_010_013_016_019");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 3;
		String strSalesOrderTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPackagingProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDeliveryProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strNoofInvoicePrint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strRoundingMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderTypeCode);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeSalesOrderType.fn_SalesOrderType_Saved_Or_Not(strSalesOrderType);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Changing_Standard_SalesOrderType_SO_002_005_010_013_016_019");

	}

	@Test
	public void fn_Verifly_Standard_SalesOrderTypeCode_Modification_024() {
		BaseTest.getLogger(getClass()).info("Verifly_Standard_SalesOrderTypeCode_Modification_024");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 4;
		String strSalesOrderTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderTypeCode);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		boolean actual = refBackOfficeSalesOrderType.fn_Try_Modify_StandardSalesOrderType();
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, false);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Standard_SalesOrderTypeCode_Modification_024");

	}

	@Test (enabled = false)
	public void fn_Verifly_Homedelivery_Existing_SalesOrderType_BO_SO_032() {
		BaseTest.getLogger(getClass()).info("Verifly_Homedelivery_Existing_SalesOrderType_BO_SO_032");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 7;
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEditSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPackagingProduct = null;
		String strDiscountName1 = null;
		String strDeliveryProduct = null;
		String strTaxGroupName = null;
		String strNoofInvoicePrint = null;
		String strDescription = null;
		String strRoundingMethod = null;
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderType);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strEditSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		String actual = DriverManager.getWebDriver().findElement(By.xpath(
				"//img[@src='https://bitkemy.justbilling.co/Images/MsgIcons/error.png']//parent::div//following-sibling::div//span"))
				.getText();
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, "Cannot save duplicate record for the column SalesOrderType");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Homedelivery_Existing_SalesOrderType_BO_SO_032");

	}

	@Test
	public void fn_Verifly_Entering_Homedelivery_OrderType_25_28_31_33_36_39_42_46() {
		BaseTest.getLogger(getClass()).info("Verifly_Homedelivery_OrderType_25_28_31_33_36_39_42_46");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 8;
		// String strSalesOrderTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0);
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPackagingProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDeliveryProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strNoofInvoicePrint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strRoundingMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderType);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeSalesOrderType.fn_SalesOrderType_Saved_Or_Not(strSalesOrderType);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Homedelivery_OrderType_25_28_31_33_36_39_42_46");

	}

	@Test
	public void fn_Verifly_Homedelivery_OrderType_Changing_26_29_34_37_40_43() {
		BaseTest.getLogger(getClass()).info("Verifly_Homedelivery_OrderType_Changing_26_29_34_37_40_43");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 10;
		// String strSalesOrderTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0);
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPackagingProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strDeliveryProduct = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strNoofInvoicePrint = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strRoundingMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderType);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeSalesOrderType.fn_SalesOrderType_Saved_Or_Not(strSalesOrderType);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Homedelivery_OrderType_Changing_26_29_34_37_40_43");

	}

	@Test
	public void fn_Verifly_Homedelivery_Removing_SalesOrderType27_30_35_38_41_44() {
		BaseTest.getLogger(getClass()).info("Verifly_Homedelivery_Removing_SalesOrderType27_30_35_38_41_44");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 9;
		String strSalesOrderType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPackagingProduct = null;
		String strDiscountName1 = null;
		String strDeliveryProduct = null;
		String strTaxGroupName = null;
		String strNoofInvoicePrint = null;
		String strDescription = null;
		String strRoundingMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDefault = null;
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderType);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		refBackOfficeSalesOrderType.fn_Send_Values_SalesOrderType(strSalesOrderType, strPackagingProduct,
				strDiscountName1, strDeliveryProduct, strTaxGroupName, strNoofInvoicePrint, strDescription,
				strRoundingMethod, strDefault);
		refBackOfficeSalesOrderType.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeSalesOrderType.fn_SalesOrderType_Saved_Or_Not(strSalesOrderType);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Homedelivery_Removing_SalesOrderType27_30_35_38_41_44");

	}

	@Test
	public void fn_Verifly_Homedelivery_SalesOrderType_Modification_045() {
		BaseTest.getLogger(getClass()).info("Verifly_Homedelivery_SalesOrderType_Modification_045");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 11;
		String strSalesOrderTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderTypeCode);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		boolean actual = refBackOfficeSalesOrderType.fn_Try_Modify_StandardSalesOrderType();
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, false);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Homedelivery_SalesOrderType_Modification_045");

	}

	@Test
	public void fn_Verifly_Homedelivery_SalesOrderType_Modification_047() {
		BaseTest.getLogger(getClass()).info("Verifly_Homedelivery_SalesOrderType_Modification_047");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "SalesOrder Type";
		int intRowNumber = 12;
		String strSalesOrderTypeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeSalesOrderType.fn_Edit_SalesOrderType(strSalesOrderTypeCode);
		DriverManager.getWebDriver().switchTo().frame("body_popupEntry_CIF-1");
		boolean actual = refBackOfficeSalesOrderType.fn_Check_Active_Box();
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Homedelivery_SalesOrderType_Modification_047");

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
