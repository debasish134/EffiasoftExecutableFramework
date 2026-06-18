package webTests.Master.Products;

import java.io.File;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_ProductCategories;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.ProductCategories.ProductCategoryCreationPage;
import webPages.Master.ProductCategories.ProductCategoryListPage;
import webPages.Master.Products.BO_ProductCreationPage;
import webPages.Master.Products.BO_ProductListPage;

public class BackOffice_ProductsTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_ProductCategories refProductCategoriesBackOffice;
	WebDriverUtility webDriverUtility;
	BO_ProductListPage bO_ProductListPage;
	BO_ProductCreationPage bO_ProductCreationPage;
	ExcelFileUtility excelFileUtility;
	ProductCategoryListPage productCategoryListPage;
	ProductCategoryCreationPage productCategoryCreationPage;
	

	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_Brand_page() {
		webDriverUtility = new WebDriverUtility();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refProductCategoriesBackOffice = new BackOffice_ProductCategories();
		bO_ProductListPage = new BO_ProductListPage();
		bO_ProductCreationPage = new BO_ProductCreationPage();
		excelFileUtility = new ExcelFileUtility();
		productCategoryCreationPage= new ProductCategoryCreationPage();
		productCategoryListPage= new ProductCategoryListPage();
		String productScreen = PropertyFileUtility.readDataFromJson(
		IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "productsScreen");
		refDashboardBackOffice.fn_Login_And_Open_Page(productScreen);
		
	}

	// Created By Priyanka Z 17-03-2026
	@Test(priority = 0)
	public void verifyElementsOnBrandListPageTest() {
		bO_ProductListPage.Check_Element_Display();
		DriverManager.getWebDriver().switchTo().parentFrame();
    }

	// Created By Priyanka Z 17-03-2026
	@Test(priority = 1)
	public void createProductWithMandatoryDetailsAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode, productName,
		unit, defaultPrice, valuationMethod);
		bO_ProductCreationPage.clickOnProductCloseButton();
		DriverManager.getWebDriver().switchTo().parentFrame();
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 17-03-2026
	@Test(priority = 2)
	public void productMandatoryFieldValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		bO_ProductCreationPage.mandatoryFieldValidationForProduct();
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	// Created By Priyanka Z 18-03-2026
	@Test(priority = 4)
	public void createBatchProductAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		String productManagedBy = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 7);
		bO_ProductCreationPage.createBatchAndSerialProductDetails(productType, productCatagory, productCode,
		productName, unit, defaultPrice, productManagedBy, valuationMethod);
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 18-03-2026
	@Test(priority = 5)
	public void createSerialProductAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		String productManagedBy = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 9, 7);
		bO_ProductCreationPage.createBatchAndSerialProductDetails(productType, productCatagory, productCode,
		productName, unit, defaultPrice, productManagedBy, valuationMethod);
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 18-03-2026
	@Test(priority = 6)
	public void createMakeProductAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		String procurementMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 8);
     	bO_ProductCreationPage.createMakeProduct(productType, productCatagory, productCode, productName, unit,
		defaultPrice, procurementMethod, valuationMethod);
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 18-03-2026
	@Test(priority = 7)
	public void createMetricProductAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 9, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
    	bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode, productName,
		unit, defaultPrice, valuationMethod);
		bO_ProductCreationPage.clickOnProductCloseButton();
		DriverManager.getWebDriver().switchTo().parentFrame();
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 18-03-2026
	@Test(priority = 8)
	public void createAllowNonNegativeStockProductAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		bO_ProductCreationPage.createAllowNegativeProduct(productType, productCatagory, productCode, productName, unit,
		defaultPrice, valuationMethod);
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 24-03-2026
	@Test(priority = 9)
	public void createInactiveProductAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		bO_ProductCreationPage.createInactiveProduct(productType, productCatagory, productCode, productName, unit,
		defaultPrice, valuationMethod);
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.clickOnFilter();
		bO_ProductListPage.clickOnFilterShowAllOption();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 24-03-2026
	@Test(priority = 10)
	public void editProductWithMandatoryDetailsAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode, productName,
		unit, defaultPrice, valuationMethod);
		bO_ProductCreationPage.clickOnProductCloseButton();
		DriverManager.getWebDriver().switchTo().parentFrame();
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
		webDriverUtility.frameByIndex(3);
		bO_ProductListPage.selectSearchedProduct();
		bO_ProductListPage.clickOnEditIcon();
		String productCatagory1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 15, 1);
		String productName1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 15, 3)
		+ webDriverUtility.random();
		String unit1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 15, 4);
		String defaultPrice1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 15, 5);
		String valuationMethod1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 15, 6);
		bO_ProductCreationPage.editProductWithMandatoryDetails(productCatagory1, productName1, unit1, defaultPrice1,
		valuationMethod1);
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName1);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName1);
	}

	// Created By Priyanka Z 24-03-2026
	@Test(priority = 11)
	public void deleteProductWithMandatoryDetailsAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode, productName,
		unit, defaultPrice, valuationMethod);
		bO_ProductCreationPage.clickOnProductCloseButton();
		DriverManager.getWebDriver().switchTo().parentFrame();
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
		webDriverUtility.frameByIndex(3);
		bO_ProductListPage.selectSearchedProduct();
		bO_ProductListPage.clickOnDeleteButton();
		bO_ProductListPage.clickOnYesBtnForDeleteProduct();
		bO_ProductListPage.productValidationAfterDelete(productName, false);
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	// Created By Priyanka Z 24-03-2026
	@Test(priority = 12)
	public void createActiveProductAndSearchValidationTest() {
		bO_ProductListPage.clickOnNewButton();
		bO_ProductListPage.clickOnProductAddButton();
		String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
		String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
		String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
		+ webDriverUtility.random();
		String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
		+ webDriverUtility.random();
		String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
		String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
		String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
		bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode, productName,
		unit, defaultPrice, valuationMethod);
		bO_ProductCreationPage.clickOnProductCloseButton();
		DriverManager.getWebDriver().switchTo().parentFrame();
		bO_ProductListPage.clearSerachBar();
		bO_ProductListPage.enterDataIntoSearchBar(productName);
		bO_ProductListPage.clickOnSearchIcon();
		bO_ProductListPage.expandSearchedProductCategory();
		bO_ProductListPage.validatedCreatedProduct(productName);
	}

	// Created By Priyanka Z 25-03-2026
		@Test(priority = 13)
		public void verifyProductCreationWithTaxGroupAndDefaultDiscountRule() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 2)
			+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 3)
			+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 5);
			String taxGroup = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 6);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 14);
			String discountRule = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 20, 15);
			bO_ProductCreationPage.createProductWithTaxGroupAndDefaultDiscountRule(productType, productCatagory, productCode, productName, unit,
			defaultPrice,taxGroup, valuationMethod,discountRule);
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}

		// Created By Priyanka Z 25-03-2026
		@Test(priority = 14)
		public void verifyMandatoryFieldValidationForProduct() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			bO_ProductCreationPage.mandatoryFieldValidationForProduct();
			DriverManager.getWebDriver().switchTo().parentFrame();
		}

		// Created By Priyanka Z 25-03-2026
		@Test(priority = 16)
		public void verifyCreationOfDocumentWithMandatoryDetailsForProductAndSearchValidationTest() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String filePath = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json",
					"productDocumnetFilePath");
			bO_ProductCreationPage.createDocumentwithMandatoryFieldsForProduct(filePath);
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}

		// Created By Priyanka Z 25-03-2026
		@Test(priority = 17)
		public void verifyCreationOfDocumentWithAllDetailsForProductAndSearchValidationTest() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String documentType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 0);
			String documentName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 1);
			String docFileTitle = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 2);
			String docFilePath = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json",
					"productDocumnetFilePath");
			String docRemark = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 3);
			bO_ProductCreationPage.createDocumentwithAllFieldsForProduct(documentType, documentName, docFileTitle,
					docFilePath, docRemark);
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}

		// Created By Priyanka Z 25-03-2026
		@Test(priority = 18)
		public void verifyClearDocumentFunctionalityForProduct() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String documentType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 0);
			String documentName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 1);
			String docFileTitle = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 2);
			String docFilePath = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json",
					"productDocumnetFilePath");
			String docRemark = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 3);
			bO_ProductCreationPage.clearDocumnet(documentType, documentName, docFileTitle, docFilePath, docRemark);
			bO_ProductCreationPage.verifyDocumentFieldsAreEmpty();
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}

		// Created By Priyanka Z 26-03-2026
		@Test(priority = 19)
		public void verifyEditDocumentFunctionalityForProduct() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String documentType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 0);
			String documentName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 1);
			String docFileTitle = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 2);
			String docFilePath = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json",
					"productDocumnetFilePath");
			String docRemark = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 3);
			bO_ProductCreationPage.createDocumentwithAllFieldsForProduct(documentType, documentName, docFileTitle,
					docFilePath, docRemark);
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
			webDriverUtility.frameByIndex(3);
			bO_ProductListPage.selectSearchedProduct();
			bO_ProductListPage.clickOnEditIcon();
			String documentType1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 25, 0);
			String documentName1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 25, 1);
			String docFileTitle1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 25, 2);
			String docFilePath1 = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json",
					"productDocumnetFilePath");
			String docRemark1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 25, 3);
			bO_ProductCreationPage.EditDocumentwithAllFieldsForProduct(documentType1, documentName1, docFileTitle1,
					docFilePath1, docRemark1);
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}

		// Created By Priyanka Z 26-03-2026
		@Test(priority = 20)
		public void verifyDeleteDocumentFunctionality() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String documentType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 0);
			String documentName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 1);
			String docFileTitle = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 2);
			String docFilePath = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json",
					"productDocumnetFilePath");
			String docRemark = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 3);
			bO_ProductCreationPage.createDocumentwithAllFieldsForProduct(documentType, documentName, docFileTitle,
					docFilePath, docRemark);
			bO_ProductCreationPage.clickOnDocumentDeleteButton();
			bO_ProductListPage.clickOnYesBtnForDeleteProduct();
			bO_ProductCreationPage.clickOnProductSaveButton();
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}

		// Created By Priyanka Z 26-03-2026
		@Test(priority = 21)
		public void verifyDownloadDocumentFunctionality() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String documentType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 0);
			String documentName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 1);
			String docFileTitle = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 2);
			String docFilePath = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json",
					"productDocumnetFilePath");
			String docRemark = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 24, 3);
			bO_ProductCreationPage.createDocumentwithAllFieldsForProduct(documentType, documentName, docFileTitle,
					docFilePath, docRemark);
			bO_ProductCreationPage.fn_Export_Master_Records("png");
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
		}

		// Created By Priyanka Z 26-03-2026
		@Test(priority = 22)
		public void verifyErrorMessage_InSalesPriceTab_By_RecreatingStandardSalesPrice() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String priceCatalog = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 29, 0);
			String unitPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 29, 2);
			bO_ProductCreationPage.validateErrorMessage(priceCatalog, unitPrice);
			bO_ProductCreationPage.clickOnProductCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();

		}

		// Created By Priyanka Z 26-03-2026
		@Test(priority = 23)
		public void verifySpecialOfferPriceCatalogCreationWithMandatoryFields() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String priceCatalog = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 30, 0);
			String unitPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 30, 2);
			bO_ProductCreationPage.createSpecialOfferPriceCatalog(priceCatalog, unitPrice);
			DriverManager.getWebDriver().switchTo().parentFrame();

		}

		// Created By Priyanka Z 26-03-2026
		@Test(priority = 24)
		public void verifyAddingNoteToProduct() {
			bO_ProductListPage.clickOnNewButton();
			bO_ProductListPage.clickOnProductAddButton();
			String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
			String productCatagory = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 1);
			String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
			String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
			String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
			String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
			String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
			// String Created productname into jSon file
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "backofficeScreen.json",
					"BO-ProductName", productName);
			bO_ProductCreationPage.createProductWithMandatoryDetails(productType, productCatagory, productCode,
					productName, unit, defaultPrice, valuationMethod);
			DriverManager.getWebDriver().switchTo().parentFrame();
			String noteSubject = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 34, 0);
			String noteBody = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 34, 1);
			bO_ProductCreationPage.createNote(noteSubject, noteBody);
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}

		// Created By Priyanka Z 26-03-2026
		@Test(priority = 25)
		public void verifyEditFunctionalityOfNoteForProduct() {
			String productName = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "BO-ProductName");
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.selectSearchedProduct();
			bO_ProductListPage.clickOnEditIcon();
			String noteSubject = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 35, 0);
			String noteBody = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 35, 1);
			bO_ProductCreationPage.editNote(noteSubject, noteBody);
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}
		
		// Created By Priyanka Z 26-03-2026
		@Test(priority = 26)
		public void verifyClearFunctionalityOfNoteForProduct() {
			String productName = PropertyFileUtility.readDataFromJson(
			IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "BO-ProductName");
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.selectSearchedProduct();
			bO_ProductListPage.clickOnEditIcon();
			String noteSubject = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 35, 0);
			String noteBody = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 35, 1);
			bO_ProductCreationPage.clearNote();
			bO_ProductListPage.clearSerachBar();
			bO_ProductListPage.enterDataIntoSearchBar(productName);
			bO_ProductListPage.clickOnSearchIcon();
			bO_ProductListPage.expandSearchedProductCategory();
			bO_ProductListPage.validatedCreatedProduct(productName);
		}
		
		
		
		// Created By Priyanka Z 26-03-2026
				@Test(priority = 27)
				public void verifyDeleteFunctionalityOfNoteForProduct() {
					String productName = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "BO-ProductName");
					bO_ProductListPage.clearSerachBar();
					bO_ProductListPage.enterDataIntoSearchBar(productName);
					bO_ProductListPage.clickOnSearchIcon();
					bO_ProductListPage.expandSearchedProductCategory();
					bO_ProductListPage.selectSearchedProduct();
					bO_ProductListPage.clickOnEditIcon();
					String noteSubject = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 35, 0);
					String noteBody = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 35, 1);
					bO_ProductCreationPage.deleteNote();
					bO_ProductListPage.clickOnYesBtnForDeleteProduct();
					bO_ProductCreationPage.clickOnProductSaveButton();
					bO_ProductCreationPage.clickOnProductCloseButton();
					DriverManager.getWebDriver().switchTo().parentFrame();
					bO_ProductListPage.clearSerachBar();
					bO_ProductListPage.enterDataIntoSearchBar(productName);
					bO_ProductListPage.clickOnSearchIcon();
					bO_ProductListPage.expandSearchedProductCategory();
					bO_ProductListPage.validatedCreatedProduct(productName);
				}
				
				
				
				// Created By Priyanka Z 27-03-2026
				@Test(priority = 28)
				public void createProductWithAssetCatagory_VerifyPurchaseAndSaleshCeckboxShouldBeDisable() {
					refDashboardBackOffice.fn_Open_Page("product catagory");
					String randomChracter = webDriverUtility.randomString(2);
					DriverManager.getWebDriver().switchTo().frame("INV_ProductCategories");
					// click on Add button
					productCategoryListPage.clickOnAddButton();

					String catrgotyName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

					String catrgotyType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
					String discount = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

					// Create category with mandatory details and image
					productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

					// validate created category in list
					productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
					productCategoryListPage.clickOnSearchIcon();
					productCategoryListPage.validateCreatedCategory(catrgotyName);
					DriverManager.getWebDriver().switchTo().parentFrame();
					String productScreen = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "productsScreen");
					refDashboardBackOffice.fn_Open_Page(productScreen);

					bO_ProductListPage.clickOnNewButton();
					bO_ProductListPage.clickOnProductAddButton();
					String productType = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 0);
					String productCode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 2)
					+ webDriverUtility.random();
					String productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 3)
					+ webDriverUtility.random();
					String unit = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 4);
					String defaultPrice = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 5);
					String valuationMethod = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 8, 6);
					bO_ProductCreationPage.createProductWithAssetCatagory(productType, catrgotyName, productCode, productName,
					unit, defaultPrice, valuationMethod);
					bO_ProductListPage.clearSerachBar();
					bO_ProductListPage.enterDataIntoSearchBar(productName);
					bO_ProductListPage.clickOnSearchIcon();
					bO_ProductListPage.expandSearchedProductCategory();
					bO_ProductListPage.validatedCreatedProduct(productName);
				}


	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		refDashboardBackOffice.fn_Verify_Logout_Process();
	    }

}
