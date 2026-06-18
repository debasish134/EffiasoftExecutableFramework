package JBBackOffice_Retail;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_Product;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_Product_UnitTest extends BaseTest {

	public BackOffice_Retail_Product_UnitTest() {
		super();
	}
	
	
	public static String productCode;
	
	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_Product refProduct;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Products_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refProduct = new BackOffice_Retail_Product();
		System.out.println("========================================================================================");
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Products_page");
		System.out.println("Do_Login_And_Open_Products_page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Products");
		BaseTest.getLogger(getClass())
				.info("************Do_Login_And_Open_Products_page-Completed**********************");
		System.out.println("Do_Login_And_Open_Products_page-Completed");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {

		BaseTest.getLogger(getClass()).info("Verify_Check_ProductBrand_Element");
		BaseTest.getLogger(getClass()).info("************Verify_Check_ProductBrand_Element**********************");
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Check_Element_Enable();
		DriverManager.getWebDriver().switchTo().parentFrame();
		BaseTest.getLogger(getClass())
				.info("************Verify_Check_ProductBrand_Element_Completed**********************");
		System.out.println("Verifly_Check_Element_Enable_And_Displayed-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Check_Element_Enable_And_Displayed");

	}

	@Test
	public void fn_Verifly_Product_Creation_Mandatory_Field() {
		System.out.println("Starting Verification_Product_Creation_Mandatory_Field");
		BaseTest.getLogger(getClass()).info("Verifly_Product_Creation_Mandatory_Field");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Product_Creation_Mandatory_Field**********************");
		boolean ActualResult = refProduct.fn_Check_Product_Creation_Mandatory_Field_Category("Add Product");
		System.out.println(ActualResult);
		Assert.assertEquals(ActualResult, true);
		System.out.println("Verifly_Product_Creation_Mandatory_Field-Completed");
		System.out.println();
		Assert.assertEquals(ActualResult, true);
		DriverManager.getWebDriver().switchTo().parentFrame();
		BaseTest.getLogger(getClass())
				.info("************Verifly_Product_Creation_Mandatory_Field_Completed**********************");
		System.out.println("Successfully Verified_Product_Creation_with_Mandatory_Field-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Product_Creation_Mandatory_Field_Completed");

	}

	@Test
	public void fn_Verifly_Product_Creation_001() {
		System.out.println("Verifly_Product_Creation_001");
		BaseTest.getLogger(getClass()).info("************Starting Verifly_Product_Creation_001**********************");
		BaseTest.getLogger(getClass()).info("Verifly_Product_Creation_001");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 72;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		productCode=strProductCode;
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 19);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image (5).png";

		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		// String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 21);
		String strBarCode = GenericMethods.fnGenRandNumber(999, 1);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26); // Dulla_Price692
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Product_Creation_001**********************");
		System.out.println("Successfully  Verifly_Product_Creation_001-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Product_Creation_001");

	}

	@Test
	public void fn_Verifly_Product_Creation_018_20() {
		System.out.println("Verifly_Product_Creation_018_20");
		BaseTest.getLogger(getClass())
				.info("************Starting Verifly_Product_Creation_018_20**********************");
		BaseTest.getLogger(getClass()).info("Verifly_Product_Creation_001");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 73;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 19);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image (5).png";
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Product_Creation_018_20**********************");
		System.out.println("Successfully  Verifly_Product_Creation_018_20-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Product_Creation_018_20");

	}

	@Test
	public void fn_Verifly_Product_Creation_With_InActive() {
		System.out.println("Verifly_Product_Creation_With_InActive");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Product_Creation_With_InActive**********************");
		BaseTest.getLogger(getClass()).info("Verifly_Product_Creation_With_InActive");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 74;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 19);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image (5).png";
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Product_Creation_With_InActive**********************");
		System.out.println("Successfully Verifly_Product_Creation_With_InActive-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Product_Creation_With_InActive");

	}

	@Test
	public void fn_Verifly_Product_Creation_With_Existing_ProductCode() {
		System.out.println("Starting Verifly_Product_Creation_With_Existing_ProductCode");
		BaseTest.getLogger(getClass()).info("Verifly_Product_Creation_With_Existing_ProductCode");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Product_Creation_With_Existing_ProductCode**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 75;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		//String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);

//		String stractual = refProduct.fn_Check_ExistingProductCodenew(strProductType, strCategory,
//				strProductCode.trim(), strProductName, strUnitCode, strDefaultPrice, strValuationMethod, "Add Product");
		String stractual = refProduct.fn_Check_ExistingProductCodenew(strProductType, strCategory,
				productCode.trim(), strProductName, strUnitCode, strDefaultPrice, strValuationMethod, "Add Product");
		
		System.out.println(stractual);
		assertEquals(stractual, "Product code already exists");
		DriverManager.getWebDriver().switchTo().defaultContent();

		System.out.println("Successfully  Verifly_Product_Creation_With_Existing_ProductCode-Completed");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_Product_Creation_With_Existing_ProductCode-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Product_Creation_With_Existing_ProductCode");

	}

	@Test
	public void fn_Verifly_Edit_Product_Entering_Values() {
		System.out.println("Verifly_Edit_Product_Entering_Values");
		BaseTest.getLogger(getClass())
				.info("************Starting Verifly_Edit_Product_Entering_Values**********************");
		BaseTest.getLogger(getClass()).info("Verifly_Edit_Product");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 81;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strProductCode1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, intRowNumber);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 19);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image (5).png";

		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		//refProduct.fn_Check_Validation_EditRecord(strCategory, strProductCode);
		refProduct.fn_Check_Validation_NewEditRecord(strCategory, strProductCode);
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreationnew(strProductType, strCategory, strProductCode1, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode1);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Edit_Product_Entering_Values**********************");
		System.out.println("Successfully Verifly_Edit_Product_Entering_Values-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_Product_Entering_Values");

	}

	@Test
	public void fn_Verifly_Changing_Values_Edit_Product() {
		System.out.println("Verifly_Changing_Values_Edit_Product");
		BaseTest.getLogger(getClass())
				.info("************Starting Verifly_Changing_Values_Edit_Product**********************");
		BaseTest.getLogger(getClass()).info("Verifly_Edit_Product");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 82;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);

		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		//refProduct.fn_Check_Validation_EditRecord(strCategory, strProductCode);
		refProduct.fn_Check_Validation_NewEditRecord(strCategory, strProductCode);
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreationnew(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Changing_Values_Edit_Product**********************");
		System.out.println("Successfully Verifly_Changing_Values_Edit_Product-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Changing_Values_Edit_Product");

	}

	@Test
	public void fn_Verifly_Removing_Values_Edit_Product() {
		System.out.println("Verifly_Removing_Values_Edit_Product");
		BaseTest.getLogger(getClass())
				.info("************Starting Verifly_Removing_Values_Edit_Product**********************");
		BaseTest.getLogger(getClass()).info("Verifly_Edit_Product");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 83;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		//refProduct.fn_Check_Validation_EditRecord(strCategory, strProductCode);
		refProduct.fn_Check_Validation_NewEditRecord(strCategory, strProductCode);
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreationnew(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Removing_Values_Edit_Product**********************");
		System.out.println("Successfully Verifly_Removing_Values_Edit_Product-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Removing_Values_Edit_Product");

	}

	@Test
	public void fn_Verifly_ProductCode_Modification() {
		BaseTest.getLogger(getClass()).info("Verifly_ProductCode_Modification");
		BaseTest.getLogger(getClass()).info("************ Verifly_ProductCode_Modification**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 84;
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		refProduct.fn_Check_Validation_NewEditRecord(strCategory, strProductCode);
		// DriverManager.getWebDriver().switchTo().defaultContent();
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		boolean actual = refProduct.fn_Modifly_Product_Code(strCategory, strProductCode);
		System.out.println(actual);
		assertEquals(actual, true);
		System.out.println("Successfully  ProductCode_Modification-Completed");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_ProductCode_Modification-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ProductCode_Modification");

	}

	@Test
	public void fn_ModifyUnitprice_PurchaseAndSalesPrice_LessThenMRPPrice() {
		BaseTest.getLogger(getClass()).info("ModifyUnitprice_PurchaseAndSalesPrice_LessThenMRPPrice");
		BaseTest.getLogger(getClass())
				.info("************ ModifyUnitprice_PurchaseAndSalesPrice_LessThenMRPPrice**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 85;
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				11);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				12);
		String strPurchaseUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		refProduct.fn_Check_Validation_NewEditRecord(strCategory, strProductCode);
		String Actual = refProduct.fn_Checking_Max_UnitPriceAndSalesPrice(strSalesPriceCatalogName,
				strSalesMaximumRetailPrice, strSalesUnitPrice, strPurchasePriceCatalogName,
				strPurchaseMaximumRetailPrice, strPurchaseUnitPrice);
		System.out.println(Actual);
		Assert.assertEquals(Actual, "Unit price should be less than or equal to maximum retail price.");
		System.out.println("Successfully  ModifyUnitprice_PurchaseAndSalesPrice_LessThenMRPPrice-Completed");
		BaseTest.getLogger(getClass()).info(
				"************ Verifly_ModifyUnitprice_PurchaseAndSalesPrice_LessThenMRPPrice-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ModifyUnitprice_PurchaseAndSalesPrice_LessThenMRPPrice");

	}

	@Test
	public void fn_ModifyUnitprice_PurchaseAndSalesPrice_MoreThenMRPPrice() {
		BaseTest.getLogger(getClass()).info("ModifyUnitprice_PurchaseAndSalesPrice_MoreThenMRPPrice");
		BaseTest.getLogger(getClass())
				.info("************ ModifyUnitprice_PurchaseAndSalesPrice_MoreThenMRPPrice**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 86;
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				11);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				12);
		String strPurchaseUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		refProduct.fn_Check_Validation_NewEditRecord(strCategory, strProductCode);
		String Actual = refProduct.fn_Checking_Max_UnitPriceAndSalesPrice(strSalesPriceCatalogName,
				strSalesMaximumRetailPrice, strSalesUnitPrice, strPurchasePriceCatalogName,
				strPurchaseMaximumRetailPrice, strPurchaseUnitPrice);
		System.out.println(Actual);
		Assert.assertEquals(Actual, "Unit price should be less than or equal to maximum retail price.");
		System.out.println("Successfully  ModifyUnitprice_PurchaseAndSalesPrice_MoreThenMRPPrice-Completed");
		BaseTest.getLogger(getClass()).info(
				"************ ModifyUnitprice_PurchaseAndSalesPrice_MoreThenMRPPrice-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "ModifyUnitprice_PurchaseAndSalesPrice_MoreThenMRPPrice");

	}

	@Test
	public void fn_Verifly_Product_Delete_Active() {
		System.out.println("Starting Verifly_Product_Delete_Active");
		BaseTest.getLogger(getClass()).info("Verifly_Product_Delete_Active");
		BaseTest.getLogger(getClass()).info("************ Verifly_Product_Delete_Active**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";

		int intRowNumber = 72;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);

		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Create_ProductWithMandatoryDetails(strProductType, strCategory, strProductCode, strProductName,
				strUnitCode, strDefaultPrice, strEditValue);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();

//		int intRowNumber = 92;
//		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
//		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);

		//boolean actual = refProduct.fn_Delete_Record(strCategory, strProductCode);
		boolean actual = refProduct.fn_NewDelete_Record(strCategory, strProductCode);
		System.out.println(actual);
		assertEquals(actual, true);
		DriverManager.getWebDriver().switchTo().defaultContent();
		System.out.println("Successfully  Verifly_Product_Delete-Completed");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Product_Delete_Active-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Product_Delete_Active");

	}

	@Test
	public void fn_Verifly_Product_Delete_INActive() {
		System.out.println("Starting Verifly_Product_Delete_INActive");
		BaseTest.getLogger(getClass()).info("Verifly_Product_Delete_INActive");
		BaseTest.getLogger(getClass()).info("************ Verifly_Product_Delete**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";

		int intRowNumber = 74;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);

		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Create_inActiveProductWithMandatoryDetails(strProductType, strCategory, strProductCode,
				strProductName, strUnitCode, strDefaultPrice, strEditValue, strActive);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();

//		int intRowNumber = 91;
//		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
//		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);

		//boolean actual = refProduct.fn_Delete_Record(strCategory, strProductCode);
		boolean actual = refProduct.fn_NewDelete_Record(strCategory, strProductCode);
		System.out.println(actual);
		assertEquals(actual, true);
		DriverManager.getWebDriver().switchTo().defaultContent();
		System.out.println("Successfully  Verifly_Product_Delete_INActive-Completed");
		BaseTest.getLogger(getClass())
				.info("************ Verifly_Product_Delete_INActive-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Product_Delete_INActive");

	}

	@Test
	public void fn_Verifly_Product_Creation_CustomerDiscount() {
		System.out.println("fn_Verifly_Product_Creation_CustomerDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting fn_Verifly_Product_Creation_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("fn_Verifly_Product_Creation_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 100;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************fn_Verifly_Product_Creation_CustomerDiscount**********************");
		System.out.println("Successfully  fn_Verifly_Product_Creation_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Product_Creation_CustomerDiscount");

	}

	@Test
	public void fn_Verifly_Product_Creation_CustomerDiscount_002() {
		System.out.println("fn_Verifly_Product_Creation_CustomerDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting fn_Verifly_Product_Creation_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("fn_Verifly_Product_Creation_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 101;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************fn_Verifly_Product_Creation_CustomerDiscount**********************");
		System.out.println("Successfully  fn_Verifly_Product_Creation_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Product_Creation_CustomerDiscount");

	}

	@Test
	public void fn_Verifly_Product_Creation_CustomerDiscount_003() {
		System.out.println("fn_Verifly_Product_Creation_CustomerDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting fn_Verifly_Product_Creation_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("fn_Verifly_Product_Creation_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 102;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strProcurementMethod, strValuationMethod,
				strDefaultDiscountRule, strActive, strBatchAndSerialNumber, strReturnAllowed, strNegativeStock,
				strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue, strImgType,
				strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage, strProductAliasName,
				strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice, strSalesUnitPrice,
				strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice, strPurchasePrice,
				strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************fn_Verifly_Product_Creation_CustomerDiscount**********************");
		System.out.println("Successfully  fn_Verifly_Product_Creation_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Product_Creation_CustomerDiscount");

	}

	@Test
	public void fn_Verifly_Product_Creation_CustomerDiscount_004() {
		System.out.println("fn_Verifly_Product_Creation_CustomerDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting fn_Verifly_Product_Creation_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("fn_Verifly_Product_Creation_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 103;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************fn_Verifly_Product_Creation_CustomerDiscount**********************");
		System.out.println("Successfully  fn_Verifly_Product_Creation_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_Product_Creation_CustomerDiscount");

	}

	// Category,department,brand doesnot having discount
	@Test
	public void product_Creation_With_DefalutDiscount() {
		System.out.println("product_Creation_With_DefalutDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_DefalutDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_DefalutDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 105;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_DefalutDiscount**********************");
		System.out.println("Successfully  product_Creation_With_DefalutDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_DefalutDiscount");

	}

	// product having catagory discount
	@Test
	public void product_Creation_Having_CatagoryDiscount() {
		System.out.println("product_Creation_Having_CatagoryDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_Having_CatagoryDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Having_CatagoryDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 106;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Having_CatagoryDiscount**********************");
		System.out.println("Successfully  product_Creation_Having_CatagoryDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Having_CatagoryDiscount");

	}

	// product having Brand discount
	@Test
	public void product_Creation_Having_Only_BrandDiscount() {
		System.out.println("product_Creation_Having_Only_BrandDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_Having_Only_BrandDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Having_Only_BrandDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 107;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");

		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Having_Only_BrandDiscount**********************");
		System.out.println("Successfully  product_Creation_Having_Only_BrandDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Having_Only_BrandDiscount");

	}

	// product having Department discount
	@Test
	public void product_Creation_Having_Only_DepartmentDiscount() {
		System.out.println("product_Creation_Having_Only_DepartmentDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_Having_Only_DepartmentDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Having_Only_DepartmentDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 108;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Having_Only_DepartmentDiscount**********************");
		System.out.println("Successfully  product_Creation_Having_Only_DepartmentDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Having_Only_DepartmentDiscount");

	}

	// product having ALL discount
	@Test
	public void product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount() {
		System.out.println("product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 109;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount**********************");
		System.out
				.println("Successfully  product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount");

	}

	@Test
	public void product_Creation_With_DefalutDiscount_Mapping_With_Customer() {
		System.out.println("product_Creation_With_DefalutDiscount_Mapping_With_Customer");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_DefalutDiscount_Mapping_With_Customer**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_DefalutDiscount_Mapping_With_Customer");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 110;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);

		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_DefalutDiscount_Mapping_With_Customer**********************");
		System.out.println("Successfully  product_Creation_With_DefalutDiscount_Mapping_With_Customer-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_DefalutDiscount_Mapping_With_Customer");

	}

	@Test
	public void product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount() {
		System.out.println("product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 111;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount**********************");
		System.out.println("Successfully  product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount");

	}

	@Test
	public void product_Creation_Only_BrandDiscount_Mapping_With_CustomerDiscount() {
		System.out.println("product_Creation_Only_BrandDiscount_Mapping_With_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Only_BrandDiscount_Mapping_With_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Only_BrandDiscount_Mapping_With_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 112;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_Only_BrandDiscount_Mapping_With_CustomerDiscount**********************");
		System.out.println("Successfully  product_Creation_Only_BrandDiscount_Mapping_With_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_Only_BrandDiscount_Mapping_With_CustomerDiscount");

	}

	@Test
	public void product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount() {
		System.out.println("product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Only_DepartmentDiscount_Mape_With_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 113;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount**********************");
		System.out.println(
				"Successfully  product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount");

	}

	@Test
	public void product_Creation_Only_PriceCatelogDiscount() {
		System.out.println("product_Creation_Only_PriceCatelogDiscount");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_Only_PriceCatelogDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Only_PriceCatelogDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 114;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Only_PriceCatelogDiscount**********************");
		System.out.println("Successfully  product_Creation_Only_PriceCatelogDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Only_PriceCatelogDiscount");

	}

	@Test
	public void product_Creation_With_Out_Any_Discount() {
		System.out.println("product_Creation_With_Out_Any_Discount");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Out_Any_Discount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Any_Discount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 115;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Out_Any_Discount**********************");
		System.out.println("Successfully  product_Creation_With_Out_Any_Discount-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Any_Discount");

	}

	@Test
	public void product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount() {
		System.out.println(
				"product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount**********************");
		BaseTest.getLogger(getClass()).info(
				"product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 116;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount**********************");
		System.out.println(
				"Successfully  product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_Having_Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount");

	}

	@Test
	public void product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount() {
		System.out.println("product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount**********************");
		BaseTest.getLogger(getClass())
				.info("product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 117;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount**********************");
		System.out.println(
				"Successfully  product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_CatagoryDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount");

	}

	@Test
	public void product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount() {
		System.out.println("product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount**********************");
		BaseTest.getLogger(getClass())
				.info("product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 118;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount**********************");
		System.out.println(
				"Successfully  product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_Only_DepartmentDiscount_Mapping_With_CustomerDiscount_And_SchemeDiscount");

	}

	@Test
	public void product_Creation_With_Out_Any_Discount_Mapping_With_CustomerDiscount() {
		System.out.println("product_Creation_With_Out_Any_Discount_Mapping_With_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Out_Any_Discount_Mapping_With_CustomerDiscount**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Any_Discount_Mapping_With_CustomerDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 119;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String ProductVariants = "a";
		String strProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_With_Out_Any_Discount_Mapping_With_CustomerDiscount**********************");
		System.out.println(
				"Successfully  product_Creation_With_Out_Any_Discount_Mapping_With_CustomerDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_With_Out_Any_Discount_Mapping_With_CustomerDiscount");

	}

	@Test
	public void product_Creation_PriceCatelogDiscount_Mapping_With_CustomerDiscountAnd_SchemeDiscount() {
		System.out.println("product_Creation_PriceCatelogDiscount_Mapping_With_CustomerDiscountAnd_SchemeDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_PriceCatelogDiscount_Mapping_With_CustomerDiscountAnd_SchemeDiscount**********************");
		BaseTest.getLogger(getClass())
				.info("product_Creation_PriceCatelogDiscount_Mapping_With_CustomerDiscountAnd_SchemeDiscount");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 120;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_PriceCatelogDiscount_Mapping_With_CustomerDiscountAnd_SchemeDiscount**********************");
		System.out.println(
				"Successfully  product_Creation_PriceCatelogDiscount_Mapping_With_CustomerDiscountAnd_SchemeDiscount-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_PriceCatelogDiscount_Mapping_With_CustomerDiscountAnd_SchemeDiscount");

	}

	@Test
	public void product_Creation_With_Batch_Number() {
		System.out.println("product_Creation_With_Batch_Number");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Batch_Number**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Batch_Number");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 130;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_With_Batch_Number-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Batch_Number");

	}

	@Test
	public void product_Creation_With_Batch_Number_Variant_Master() {
		System.out.println("product_Creation_With_Batch_Number_Variant_Master");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Batch_Number_Variant_Master**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Batch_Number_Variant_Master");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 131;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Batch_Number_Variant_Master**********************");
		System.out.println("Successfully  product_Creation_With_Batch_Number_Variant_Master-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Batch_Number_Variant_Master");

	}

	@Test
	public void product_Creation_With_Out_Batch_Number_Variant_Master() {
		System.out.println("product_Creation_With_Out_Batch_Number_Variant_Master");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Out_Batch_Number_Variant_Master**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Batch_Number_Variant_Master");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 132;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Out_Batch_Number_Variant_Master**********************");
		System.out.println("Successfully  product_Creation_With_Out_Batch_Number_Variant_Master-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Batch_Number_Variant_Master");

	}

	@Test
	public void product_Creation_With_Out_Batch_Number_For_StockTransferOut() {
		System.out.println("product_Creation_With_Out_Batch_Number_For_StockTransferOut");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Out_Batch_Number_For_StockTransferOut**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Batch_Number_For_StockTransferOut");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 133;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = "a";
		String ProductVariants = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(5);
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Out_Batch_Number_For_StockTransferOut**********************");
		System.out.println("Successfully  product_Creation_With_Out_Batch_Number_For_StockTransferOut-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Batch_Number_For_StockTransferOut");

	}

	@Test
	public void product_Creation_With_Batch_Number_For_PurchaseInvoice() {
		System.out.println("product_Creation_With_Batch_Number_For_PurchaseInvoice");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Batch_Number_For_PurchaseInvoice**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Batch_Number_For_PurchaseInvoice");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 134;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = "a";
		String ProductVariants = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(10);
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Batch_Number_For_PurchaseInvoice**********************");
		System.out.println("Successfully  product_Creation_With_Batch_Number_For_PurchaseInvoice-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Batch_Number_For_PurchaseInvoice");

	}

	@Test
	public void product_Creation_With_Out_Batch_Number_For_PurchaseInvoice() {
		System.out.println("product_Creation_With_Out_Batch_Number_For_PurchaseInvoice");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Out_Batch_Number_For_PurchaseInvoice**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Batch_Number_For_PurchaseInvoice");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 135;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = "a";
		String ProductVariants = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(10);
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Out_Batch_Number_For_PurchaseInvoice**********************");
		System.out.println("Successfully  product_Creation_With_Out_Batch_Number_For_PurchaseInvoice-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Batch_Number_For_PurchaseInvoice");

	}

	@Test
	public void product_Creation_With_Batch_Number_For_PurchaseInvoice_Existing_Name() {
		System.out.println("product_Creation_With_Batch_Number_For_PurchaseInvoice_Existing_Name");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Batch_Number_For_PurchaseInvoice_Existing_Name**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Batch_Number_For_PurchaseInvoice");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 136;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = "a";
		String ProductVariants = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(10);
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Out_Batch_Number_For_PurchaseInvoice**********************");
		System.out.println("Successfully  product_Creation_With_Out_Batch_Number_For_PurchaseInvoice-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Batch_Number_For_PurchaseInvoice");

	}

	@Test
	public void product_Creation_With_BatchNumber_ForExchange() {
		System.out.println("product_Creation_With_BatchNumber_ForExchange");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_BatchNumber_ForExchange**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_BatchNumber_ForExchange");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 137;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = "a";
		String ProductVariants = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(10);
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Out_Batch_Number_For_PurchaseInvoice**********************");
		System.out.println("Successfully  product_Creation_With_Out_Batch_Number_For_PurchaseInvoice-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Batch_Number_For_PurchaseInvoice");

	}

	@Test
	public void product_Creation_With_BatchNumber_For_Exchange() {
		System.out.println("product_Creation_With_BatchNumber_For_Exchange");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_BatchNumber_For_Echange**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_BatchNumber_For_Echange");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 138;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProductVariants = "a";
		String ProductVariants = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(10);
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Out_Batch_Number_For_PurchaseInvoice**********************");
		System.out.println("Successfully  product_Creation_With_Out_Batch_Number_For_PurchaseInvoice-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Batch_Number_For_PurchaseInvoice");

	}
	// serial number testcases

	@Test
	public void product_Creation_With_SerialNumber_TestCases() {
		System.out.println("product_Creation_With_SerialNumber_TestCases");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_SerialNumber_TestCases**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_SerialNumber_TestCases");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 146;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = null;
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_SerialNumber_TestCases**********************");
		System.out.println("Successfully  product_Creation_With_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_SerialNumber_TestCases");

	}

	@Test
	public void product_Creation_WithOut_SerialNumber_TestCases() {
		System.out.println("product_Creation_WithOut_SerialNumber_TestCases");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_WithOut_SerialNumber_TestCases**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Batch_Number");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 147;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = null;
		String strProcurementMethod = null;
		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	@Test
	public void product_Creation_With_SerialNumber_Variant_Product_TestCases() {
		System.out.println("product_Creation_With_SerialNumber_Variant_Product_TestCases");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_SerialNumber_Variant_Product_TestCases**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Batch_Number");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 148;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	@Test
	public void product_Creation_WithOut_SerialNumber_Variant_Product_TestCases() {
		System.out.println("product_Creation_WithOut_SerialNumber_Variant_Product_TestCases");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_WithOut_SerialNumber_Variant_Product_TestCases**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Batch_Number");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 149;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	@Test
	public void product_Creation_SerialNumber_Exchange() {
		System.out.println("product_Creation_SerialNumber_Exchange");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_SerialNumber_Exchange**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_SerialNumber_Exchange");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 150;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	@Test
	public void product_Creation_SerialNumber_For_Adjustment() {
		System.out.println("product_Creation_SerialNumber_For_Adjustment");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_SerialNumber_Exchange**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_SerialNumber_Exchange");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 151;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		;
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	@Test
	public void product_Creation_BatchNumber_For_Adjustment() {
		System.out.println("product_Creation_BatchNumber_For_Adjustment");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_BatchNumber_For_Adjustment**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_BatchNumber_For_Adjustment");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 139;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;
		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	// added by manju
	@Test
	public void product_Creation_BatchNumber_For_StockTransferOut() {
		System.out.println("product_Creation_BatchNumber_For_Adjustment");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_BatchNumber_For_Adjustment**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_BatchNumber_For_Adjustment");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 140;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;
		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	// added by manju
	@Test
	public void product_Creation_BatchNumber_For_StockTransferOut_For_Not_ManagedBy_BatchNumber() {
		System.out.println("product_Creation_BatchNumber_For_StockTransferOut_For_Not_ManagedBy_BatchNumber");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_BatchNumber_For_Adjustment**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_BatchNumber_For_Adjustment");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 141;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;
		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	// added by manju
	@Test
	public void product_Creation_BatchNumber_For_StockTransferOut_For_ManagedBy_BatchNumber_VariantProduct() {
		System.out
				.println("product_Creation_BatchNumber_For_StockTransferOut_For_ManagedBy_BatchNumber_VariantProduct");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_BatchNumber_For_StockTransferOut_For_ManagedBy_BatchNumber_VariantProduct**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_BatchNumber_For_Adjustment");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 142;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		;
		String strProcurementMethod = null;
		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_Batch_Number**********************");
		System.out.println("Successfully  product_Creation_WithOut_SerialNumber_TestCases-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_WithOut_SerialNumber_TestCases");

	}

	// added by manju
	@Test
	public void product_Creation_With_SerialNumber_For_StockTransferOut() {
		System.out.println("product_Creation_With_SerialNumber_For_StockTransferOut");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_SerialNumber_For_StockTransferOut**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_SerialNumber_For_StockTransferOut");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 152;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;
		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_SerialNumber_For_StockTransferOut**********************");
		System.out.println("Successfully  product_Creation_With_SerialNumber_For_StockTransferOut-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_SerialNumber_For_StockTransferOut");

	}

	// added by manju
	@Test
	public void product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut() {
		System.out.println("product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut**********************");
		BaseTest.getLogger(getClass())
				.info("product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 153;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut**********************");
		System.out.println(
				"Successfully  product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut");

	}

	// added by manju
	@Test
	public void product_Creation_WithOut_SerialNumber_For_Variant_Product_For_StockTransferOut() {
		System.out.println("product_Creation_WithOut_SerialNumber_For_Variant_Product_For_StockTransferOut");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_WithOut_SerialNumber_For_Variant_Product_For_StockTransferOut**********************");
		BaseTest.getLogger(getClass())
				.info("product_Creation_WithOut_SerialNumber_For_Variant_Product_For_StockTransferOut");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 154;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut**********************");
		System.out.println(
				"Successfully  product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_With_SerialNumber_For_Variant_Product_For_StockTransferOut");

	}

	// added by manju
	@Test
	public void product_Creation_Selecting_BatchNumber_For_Production() {
		System.out.println("product_Creation_Selecting_BatchNumber_For_Production");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Selecting_BatchNumber_For_Production**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Selecting_BatchNumber_For_Production");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 171;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 46);

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Selecting_BatchNumber_For_Production**********************");
		System.out.println("Successfully  product_Creation_Selecting_BatchNumber_For_Production-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Selecting_BatchNumber_For_Production");

	}

	// added by manju
	@Test
	public void product_Creation_Selecting_BatchNumber_For_Production_For_RawMaterials_Product() {
		System.out.println("product_Creation_Selecting_BatchNumber_For_Production_For_RawMaterials_Product");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Selecting_BatchNumber_For_Production_For_RawMaterials_Product**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Selecting_BatchNumber_For_Production");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 172;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 46);

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Selecting_BatchNumber_For_Production**********************");
		System.out.println("Successfully  product_Creation_Selecting_BatchNumber_For_Production-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Selecting_BatchNumber_For_Production");

	}

	// added by manju
	@Test
	public void product_Creation_Selecting_BatchNumber_For_Production_For_Finished_Product() {
		System.out.println("product_Creation_Selecting_BatchNumber_For_Production_For_Finished_Product");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Selecting_BatchNumber_For_Production_For_Finished_Product**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Selecting_BatchNumber_For_Production");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 173;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 46);

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Selecting_BatchNumber_For_Production**********************");
		System.out.println("Successfully  product_Creation_Selecting_BatchNumber_For_Production-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Selecting_BatchNumber_For_Production");

	}

	// added by manju
	@Test
	public void product_Creation_Selecting_SerailNumber_For_Production_For_RawMaterial_Product() {
		System.out.println("product_Creation_Selecting_SerailNumber_For_Production_For_RawMaterial_Product");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Selecting_SerailNumber_For_Production_For_RawMaterial_Product**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_Selecting_BatchNumber_For_Production");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 174;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 46);

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Selecting_BatchNumber_For_Production**********************");
		System.out.println("Successfully  product_Creation_Selecting_BatchNumber_For_Production-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Selecting_BatchNumber_For_Production");

	}

	@Test
	public void product_Creation_Selecting_SerailNumber_For_Production_For_Finished_Product() {
		System.out.println("product_Creation_Selecting_SerailNumber_For_Production_For_Finished_Product");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_Selecting_SerailNumber_For_Production_For_Finished_Product**********************");
		BaseTest.getLogger(getClass())
				.info("product_Creation_Selecting_SerailNumber_For_Production_For_Finished_Product");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 175;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 46);

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_Selecting_BatchNumber_For_Production**********************");
		System.out.println("Successfully  product_Creation_Selecting_BatchNumber_For_Production-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_Selecting_BatchNumber_For_Production");

	}

	// Transaction data
	@Test
	public void product_Creation_With_TransactionData() {
		System.out.println("product_Creation_With_TransactionData");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_TransactionData**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_TransactionData");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 195;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		;
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_With_TransactionData**********************");
		System.out.println("Successfully  product_Creation_With_TransactionData-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_TransactionData");

	}

	@Test
	public void product_Creation_With_TransactionData_Adding_Product() {
		System.out.println("product_Creation_With_TransactionData_Adding_Product");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_TransactionData_Adding_Product**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_TransactionData_Adding_Product");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 196;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		;
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_TransactionData_Adding_Product**********************");
		System.out.println("Successfully  product_Creation_With_TransactionData_Adding_Product-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_TransactionData_Adding_Product");

	}

	@Test
	public void product_Creation_With_TransactionData_For_Adding_Product() {
		System.out.println("product_Creation_With_TransactionData_For_Adding_Product");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_TransactionData_For_Adding_Product**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_TransactionData_For_Adding_Product");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 197;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		;
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_TransactionData_For_Adding_Product**********************");
		System.out.println("Successfully  product_Creation_With_TransactionData_For_Adding_Product-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_TransactionData_For_Adding_Product");

	}

//added by manjuna
	@Test
	public void product_Creation_With_TransactionData_For_Adding_Product_Sales() {
		System.out.println("product_Creation_With_TransactionData_For_Adding_Product_Sales");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_TransactionData_For_Adding_Product_Sales**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_TransactionData_For_Adding_Product_Sales");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 198;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		;
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_With_TransactionData_For_Adding_Product_Sales**********************");
		System.out.println("Successfully  product_Creation_With_TransactionData_For_Adding_Product_Sales-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_TransactionData_For_Adding_Product_Sales");

	}

	@Test
	public void product_Creation_With_TransactionData_For_Adding_Product_SalesTransations() {
		System.out.println("product_Creation_With_TransactionData_For_Adding_Product_SalesTransations");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_TransactionData_For_Adding_Product_SalesTransations**********************");
		BaseTest.getLogger(getClass())
				.info("product_Creation_With_TransactionData_For_Adding_Product_SalesTransations");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 199;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		;
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_With_TransactionData_For_Adding_Product_SalesTransations**********************");
		System.out.println(
				"Successfully  product_Creation_With_TransactionData_For_Adding_Product_SalesTransations-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_With_TransactionData_For_Adding_Product_SalesTransations");

	}

	@Test
	public void product_Creation_With_Adding_Six_Variants() {
		System.out.println("product_Creation_With_Adding_Six_Variants");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Adding_Six_Variants**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Adding_Six_Variants");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 213;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Adding_Six_Variants**********************");
		System.out.println("Successfully  product_Creation_With_Adding_Six_Variants-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Adding_Six_Variants");

	}

	// added by manju
	@Test
	public void product_Creation_With_Adding_Four_Variants() {
		System.out.println("product_Creation_With_Adding_Four_Variants");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Adding_Four_Variants**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Adding_Four_Variants");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 214;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Adding_Four_Variants**********************");
		System.out.println("Successfully  product_Creation_With_Adding_Four_Variants-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Adding_Four_Variants");

	}

	@Test
	public void product_Creation_With_Out_Variants_ProductMatrix() {
		System.out.println("product_Creation_With_Out_Variants_ProductMatrix");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Out_Variants_ProductMatrix**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Variants_ProductMatrix");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 215;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Adding_Four_Variants**********************");
		System.out.println("Successfully  product_Creation_With_Adding_Four_Variants-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Adding_Four_Variants");

	}

	@Test
	public void product_Creation_With_Out_Variants_ProductMatrix_001() {
		System.out.println("product_Creation_With_Out_Variants_ProductMatrix_001");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Out_Variants_ProductMatrix_001**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Out_Variants_ProductMatrix_001");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 216;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Out_Variants_ProductMatrix_001**********************");
		System.out.println("Successfully  product_Creation_With_Out_Variants_ProductMatrix_001-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Out_Variants_ProductMatrix_001");

	}

	@Test
	public void product_Creation_With_Variants_ProductMatrix_Adding_PurchasePrice() {
		System.out.println("product_Creation_With_Variants_ProductMatrix_Adding_PurchasePrice");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Variants_ProductMatrix_Adding_PurchasePrice**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Variants_ProductMatrix_Adding_PurchasePrice");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 217;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Adding_Four_Variants**********************");
		System.out.println("Successfully  product_Creation_With_Adding_Four_Variants-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Adding_Four_Variants");

	}

	@Test
	public void product_Creation_With_NoNVariantsProduct_ProductMatrix_Adding_PurchasePrice() {
		System.out.println("product_Creation_With_Variants_ProductMatrix_Adding_PurchasePrice");
		BaseTest.getLogger(getClass()).info(
				"************Starting product_Creation_With_Variants_ProductMatrix_Adding_PurchasePrice**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Variants_ProductMatrix_Adding_PurchasePrice");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 219;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Adding_Four_Variants**********************");
		System.out.println("Successfully  product_Creation_With_Adding_Four_Variants-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Adding_Four_Variants");

	}

	@Test
	public void product_Creation_With_Adding_Variants() {
		System.out.println("product_Creation_With_Adding_Variants");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Adding_Variants**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Adding_Six_Variants");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 220;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass())
				.info("************product_Creation_With_Adding_Six_Variants**********************");
		System.out.println("Successfully  product_Creation_With_Adding_Six_Variants-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_With_Adding_Six_Variants");

	}

	@Test
	public void edit_Product_Variants_Price_For_SalesPrice_And_PurchasePrice() {
		BaseTest.getLogger(getClass()).info("edit_Product_Variants_Price_For_SalesPrice_And_PurchasePrice");
		BaseTest.getLogger(getClass()).info(
				"************ edit_Product_Variants_Price_For_SalesPrice_And_PurchasePrice**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 223;
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refProduct.fn_Check_Validation_NewEditRecord(strCategory, strProductCode);
		refProduct.change_SalesPrice_And_PurchasePrice(strSalesPrice, strPurchasePrice);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		System.out.println("Successfully  edit_Product_Variants_Price_For_SalesPrice_And_PurchasePrice-Completed");
		BaseTest.getLogger(getClass()).info(
				"************ edit_Product_Variants_Price_For_SalesPrice_And_PurchasePrice-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "edit_Product_Variants_Price_For_SalesPrice_And_PurchasePrice");

	}

	@Test
	public void product_Creation_With_Return_Not_Allowed() {
		System.out.println("product_Creation_With_Return_Not_Allowed");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_With_Return_Not_Allowed**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_With_Return_Not_Allowed");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 201;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 42);
		String strBatchAndSerialNumber = null;
		String strProductVariants = "a";
		String ProductVariants = null;
		String strProcurementMethod = null;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info(
				"************product_Creation_With_TransactionData_For_Adding_Product_SalesTransations**********************");
		System.out.println(
				"Successfully  product_Creation_With_TransactionData_For_Adding_Product_SalesTransations-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"product_Creation_With_TransactionData_For_Adding_Product_SalesTransations");

	}

	@Test
	public void product_Creation_TCS_Applicable() {
		System.out.println("product_Creation_TCS_Applicable");
		BaseTest.getLogger(getClass())
				.info("************Starting product_Creation_TCS_Applicable**********************");
		BaseTest.getLogger(getClass()).info("product_Creation_TCS_Applicable");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Products";
		int intRowNumber = 224;
		String strProductType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strProductName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strUnitCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strDefaultPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strDepaertment = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strValuationMethod = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strReturnAllowed = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strNegativeStock = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strPurchaseItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strSalesItems = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strApplicableAllBramches = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strHSNCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strEditValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strImgType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strBarCodevalue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strBarCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		String strAlias = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 22);
		String strProductAliasLanguage = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 23);
		String strProductAliasName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 24);
		String strSalesPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 25);
		String strSalesPriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 26);
		String strSalesMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				27);
		String strSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 28);
		String strSalesDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 29);
		String strSalesTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 30);
		String strSalesTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 31);
		String strSalesFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 32);
		String strPurchasePrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 33);
		String strPurchasePriceCatalogName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				34);
		String strPurchaseMaximumRetailPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				35);
		String strPurchaseSalesUnitPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 36);
		String strPurchaseDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 37);
		String strPurchaseTaxGroupName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 38);
		String strPurchaseTaxInclusive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 39);
		String strPurchaseFixedPrice = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 40);
		String strDefaultDiscountRule = null;
		String strProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 44);
		String ProductVariants = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 45);
		String strProcurementMethod = null;

		String strBatchAndSerialNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 43);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		refProduct.fn_Click_On_Add_New_Button();
		refProduct.selectProductCreationOption("Add Product");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_My_ProductCreation(strProductType, strCategory, strProductCode, strProductName, strUnitCode,
				strDefaultPrice, strDepaertment, strBrandName, strDescription, strBatchAndSerialNumber,
				strProcurementMethod, strValuationMethod, strDefaultDiscountRule, strActive, strReturnAllowed,
				strNegativeStock, strPurchaseItems, strSalesItems, strApplicableAllBramches, strHSNCode, strEditValue,
				strImgType, strImgPath, strBarCodevalue, strBarCode, strAlias, strProductAliasLanguage,
				strProductAliasName, strSalesPrice, strSalesPriceCatalogName, strSalesMaximumRetailPrice,
				strSalesUnitPrice, strSalesDiscountName, strSalesTaxGroupName, strSalesTaxInclusive, strSalesFixedPrice,
				strPurchasePrice, strPurchasePriceCatalogName, strPurchaseMaximumRetailPrice, strPurchaseSalesUnitPrice,
				strPurchaseDiscountName, strPurchaseTaxGroupName, strPurchaseTaxInclusive, strPurchaseFixedPrice,
				strProductVariants, ProductVariants);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		refProduct.fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean Actual = refProduct.fn_Check_Validation_Record_SavedOrNot(strCategory, strProductCode);
		System.out.println(Actual);
		assertEquals(Actual, true);
		BaseTest.getLogger(getClass()).info("************product_Creation_TCS_Applicable**********************");
		System.out.println("Successfully  product_Creation_TCS_Applicable-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "product_Creation_TCS_Applicable");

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
