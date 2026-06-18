package mobileTests.Master.Products;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import commonClass.GenericMethods;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Departments.DepartmentCreationPage;
import mobilePages.Master.Departments.DepartmentListPage;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductPreviewPage;
import mobilePages.Master.VariantMaster.OptionNameCreationPage;
import mobilePages.Master.VariantMaster.OptionValueCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_ProductsTest extends BaseTest {

	ProductCreationPage pcp;
	ProductListPage plp;
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductBrandCreationPage pbc;
	ProductBrandListPage pbl;
	DepartmentListPage dlp;
	DepartmentCreationPage dcp;
	// ProductListPage pls;
	ProductPreviewPage ppreview;
	OptionNameCreationPage optionNameCreationPage;
	OptionValueCreationPage optionValueCreationPage;

	@BeforeMethod()
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		pcp = new ProductCreationPage();
		plp = new ProductListPage();
		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.startAppUsingAdb(
				putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
 
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		pbc = new ProductBrandCreationPage();
		pbl = new ProductBrandListPage();
		dlp = new DepartmentListPage();
		dcp = new DepartmentCreationPage();
		// pls = new ProductListPage();
		ppreview = new ProductPreviewPage();
		optionNameCreationPage = new OptionNameCreationPage();

		optionValueCreationPage = new OptionValueCreationPage();
	}

	@Test
	public void createProductWithMandatoryDetails_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createProductWithAllDetails_SearchValidationTest() {

		// create brand
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on Product brand feature
		dbp.clickOnProductBrandsFeature(BaseTest.platformType);
		// click on add button
		pbl.clickOnBrandAddIcon();
		// String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "productBrands", 2, 0);
		String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
		// create Brand with all details
		pbc.BrandCreation_withMandatoryData(BrandName, BaseTest.platformType);
		// click on search icon in Brand Listing page
		pbl.clickOnBrandBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnDepartmentFeature(BaseTest.platformType);
		dlp.clickOnDepartmentAddIcon();
		String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 2, 0) + wutil.random();
		dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);
		dlp.clickOnDepartmentBackIcon();

		// create product with all details

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		int MRP = unitprice + 10;
		int MSP = unitprice;
		String productcode = WebDriverUtility.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String productDesc = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 7);
		String SalesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);
		String SpecialPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 9);
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		pcp.productCreationWithAllDetails(productname, productcode, unitprice, categoryname, BrandName, departmentName,
				productDesc, SalesPriceCatalog, purchasePriceCatalog, SpecialPriceCatalog, MRP, MSP);

		pcp.validationInProductPreview(productcode, categoryname, unitprice, MRP, MSP, SpecialPriceCatalog,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void editProduct_ModifyFields_ValidateSearch_ValidateNonClickableFieldsTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
		pcp.clickOnBackIconInProductPreview();
		plp.searchProduct(productname);
		String Editproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + wutil.random();
		plp.clickOnSearchedProduct(productname);
		ppreview.clickEditicon();
		pcp.productEditFunctionality(Editproductname);

		pcp.clickOnSaveIcon();
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// pls.clickOnSearchedProduct(Editproductname);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		// plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void deleteProduct_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
		pcp.clickOnBackIconInProductPreview();
		plp.searchProduct(productcode);
		plp.deleteproduct(productname);
		plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, false);

		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createBatchProduct_ValidateAllowNegativeStockNotCheckedTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String batch = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 11);

		pcp.batchProductCreationWithSalesPrice(productname, productcode, categoryname, batch, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createNonAllowNegativeStockProductCreation_ValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		// String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "Category", 1, 3);

		try {
			pcp.createNonNegativeStockProductWithMandatoryDetails(productname, productcode, unitprice);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createSerialProductAndVerifyAllowNegativeStockIsUncheckedTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String serial = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 11);
		pcp.batchProductCreationWithSalesPrice(productname, productcode, categoryname, serial, unitprice);
		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createRawMaterialProduct_WithMandatoryDetailsTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String productType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 12);

		// create raw material product
		try {
			pcp.rawMaterial(productname, productcode, unitprice, productType, BaseTest.platformType);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createFixedPriceProduct_WithMandatoryDetailsTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// create fixed price product
		pcp.createFixedPriceProduct(productname, productcode, categoryname, unitprice);
		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifyErrorOnDuplicateProductCodeCreationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		pcp.verifyErrorPopupOnDuplicateProductCode(productname, productcode);
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		pcp.clickOnBackIconInProductPreview();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifyUnitPriceAndMRPValidations_AgainstMSPTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;

		pcp.UnitPriceAndMRPValidations_AgainstMSP(productname, productcode);

		// verify unit price morethan MRP error msg
		String upp = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 13);
		String MRPp = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 13);
		int up = Integer.parseInt(upp);
		int MRP = Integer.parseInt(MRPp);

		// int up=100, MRP=99;
		pcp.unitPriceMorethanMrp(up, MRP);

		// Verify unit price lessthan MSP error MSG
		String upp1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 13);
		String MRPp1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 4, 13);
		int up1 = Integer.parseInt(upp1);
		int MSP = Integer.parseInt(MRPp1);

		// int up1=102,MSP=103;
		pcp.unitPriceLesshanMSP(up1, MSP);

		// Verify MRP less than MSP

		String upp2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 5, 13);
		String MRPp2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 6, 13);
		int MRP1 = Integer.parseInt(upp2);
		int MSP1 = Integer.parseInt(MRPp2);
		// int MRP1=100,MSP1=101;
		pcp.mrpLessthanMSP(MSP1, MRP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		pcp.clickOnBackIconInProductPreview();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifySalesPriceCatalogHidden_ForPurchasePriceOnlyProductTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);

		// productCreationWithMandatoryDetailsWithPurchasePrice
		pcp.createPurchasePriceProductByDeselectingSalesRadioButton(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifyPurchasePriceCatalogHidden_ForSalesPricePriceOnlyProductTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String salesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);

		// productCreationWithMandatoryDetailsWithPurchasePrice
		pcp.createSalesPriceProductByDeselectingPurchaseRadioButton(productname, productcode, unitprice,
				salesPriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createReturnableProductWithMandatoryDetails_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createFractionalProductWithMandatoryDetails_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String unit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 5);
		pcp.newFractionalproductCreationWithMandatoryDetails(productname, productcode, categoryname, unit, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createTaxInclusiveProductWithMandatoryDetails_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String taxGroup = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 14);
		pcp.newTaxInclusiveproductCreationWithMandatoryDetails(productname, productcode, categoryname, taxGroup,
				unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createProductWithImageEditThenRemoveImage_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		pcp.createProductWithImageEditRemoveImage(productname, productcode, unitprice);

//		pcp.clickOnBackIconInProductPreview();
//		plp.searchProduct(productname);			
//		plp.clickOnSearchedProduct(productname);
		ppreview.clickEditicon();

		pcp.deleteUploadedProductImage();

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createMakeProduct_ValidatePurchaseItemRadioDisabled_AndPurchasePriceCatalogHiddenTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String salesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);

		// productCreationWithMandatoryDetailsWithPurchasePrice
		pcp.createSalesPriceProductByDeselectingPurchaseRadioButton(productname, productcode, unitprice,
				salesPriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void verifyValidationMessage_ForUnitPriceGreaterThanMSP_WithDiscountTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		String unitprice = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 13);
		String MSP = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 13);

		int up = Integer.parseInt(unitprice);
		int ms = Integer.parseInt(MSP);
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 10);

		// productCreationWithMandatoryDetailsWithPurchasePrice
		pcp.newproductCreationWithunitPriceMSPAndDiscountvalidation(productname, productcode, categoryname, up, ms,
				discount);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createInActiveProductWithMandatoryDetails_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newInActiveproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// search validation
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void mandatoryFieldValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		String productname = wutil.getRandomDishName();
		// mandatory Field validation
		pcp.mandatoryFieldValidation(productname);
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createModifierProductWithModifierMapping_SearchValidationTest() {
		String randomChracter = wutil.randomString(4);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		// Create batch product with mandatory details
		int unitprice = wutil.random();

		String modifierproductcode = unitprice + randomChracter.toString();
		String modifierproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		String modifierCategoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 3);

		// create an modifier product
		pcp.createModifierProduct(modifierproductname, modifierproductcode, modifierCategoryname, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// create a product mapping with modifier product
		String mrandomChracter = wutil.randomString(4);
		String modifiermappedproductcode = unitprice + mrandomChracter.toString();
		String modifiermappedproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);
		pcp.createProductByMappingModifierProduct(modifiermappedproductname, modifiermappedproductcode, categoryname,
				modifierproductname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, modifiermappedproductcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// search validation
		plp.searchProduct(modifiermappedproductname);
		plp.productValidationAfterDelete(modifiermappedproductname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createServiceItemProduct_WithMandatoryDetailsTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String productType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 12);

		// create raw material product
		try {
			pcp.createServiceItemProduct(productname, productcode, unitprice, productType, BaseTest.platformType);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createChildProductWithParentProductMapping_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		String childproductcode = wutil.random() + randomChracter.toString();
		String childproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + wutil.random()
				+ randomChracter;
		// String childcategoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "Category", 1, 3);

		try {
			pcp.newChildPproductCreationWithMandatoryDetails(childproductname, childproductcode, productname, unitprice,
					BaseTest.platformType);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createGSTexemptedProductWithMandatoryDetails_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String taxGroup = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 4, 13);
		pcp.newGSTexemptedproductCreationWithMandatoryDetails(productname, productcode, categoryname, taxGroup,
				unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void verifyProductsSortingFunctionalityBynameTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		plp.validateSortingProductRecordA_zORZ_A();
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	@Test
	public void verifyProductsSortingFunctionalityByAmountTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		plp.validateAmountSortingLowToHigh();
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	

	@Test (enabled= false)
	public void createAMetricProductAndMapPriceToVariantsTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String optionvalue = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 2)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.selectSearchedOptionName(optionName, BaseTest.platformType);

		optionValueCreationPage.createoptionValue(optionName, optionvalue);

		optionValueCreationPage.clickOnOptionValueSearchIcon();
		optionValueCreationPage.enterDataIntoOptionvalueSearchField(optionvalue);
		optionValueCreationPage.selectOptionValue(optionvalue, BaseTest.platformType);

		optionValueCreationPage.clickOnOptionValueBackIcon();
		optionNameCreationPage.clickOnOptionNameBackIcon();
		
		//create a metric produc and map option value
		
		String randomChracter = wutil.randomString(2);
		

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		//String productType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 12);

		// create raw material product
		try {
			pcp.createMetricItemProduct(productname, productcode, unitprice, BaseTest.platformType);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		pcp.clickOnBackIconInProductPreview();
		plp.searchProduct(productname);
		plp.clickOnSearchedProduct(productname);
		ppreview.clickEditicon();
		
		pcp.addVariantsToMetricProductAndMapPrice(optionName, optionvalue,unitprice);
		
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		
		
		
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		
		
	}
	
	
	
	
	@Test(enabled= false)
	public void verifyMetricProductVariantMappingAndUnmappingFlowTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String optionvalue = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 2)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.selectSearchedOptionName(optionName, BaseTest.platformType);

		optionValueCreationPage.createoptionValue(optionName, optionvalue);

		optionValueCreationPage.clickOnOptionValueSearchIcon();
		optionValueCreationPage.enterDataIntoOptionvalueSearchField(optionvalue);
		optionValueCreationPage.selectOptionValue(optionvalue, BaseTest.platformType);

		optionValueCreationPage.clickOnOptionValueBackIcon();
		optionNameCreationPage.clickOnOptionNameBackIcon();
		
		//create a metric produc and map option value
		
		String randomChracter = wutil.randomString(2);
		

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		//String productType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 12);

		// create raw material product
		try {
			pcp.createMetricItemProduct(productname, productcode, unitprice, BaseTest.platformType);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		pcp.clickOnBackIconInProductPreview();
		plp.searchProduct(productname);
		plp.clickOnSearchedProduct(productname);
		ppreview.clickEditicon();
		
		pcp.addVariantsToMetricProductThenUnmapThenSave(optionName, optionvalue,unitprice);
		
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		
		
		
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		
		
	}
	
	@Test(enabled= false)
	public void validateMetricProductVariantAddUnmapAndPreviewTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String optionvalue = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 2)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.selectSearchedOptionName(optionName, BaseTest.platformType);

		optionValueCreationPage.createoptionValue(optionName, optionvalue);

		optionValueCreationPage.clickOnOptionValueSearchIcon();
		optionValueCreationPage.enterDataIntoOptionvalueSearchField(optionvalue);
		optionValueCreationPage.selectOptionValue(optionvalue, BaseTest.platformType);

		optionValueCreationPage.clickOnOptionValueBackIcon();
		optionNameCreationPage.clickOnOptionNameBackIcon();
		
		//create a metric produc and map option value
		
		String randomChracter = wutil.randomString(2);
		

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		//String productType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 12);

		// create raw material product
		try {
			pcp.createMetricItemProduct(productname, productcode, unitprice, BaseTest.platformType);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		pcp.clickOnBackIconInProductPreview();
		plp.searchProduct(productname);
		plp.clickOnSearchedProduct(productname);
		ppreview.clickEditicon();
		
		pcp.addVariantsToMetricProductThenUnmappingThenSave(optionName, optionvalue,unitprice);
		
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		
		
		
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		
		
	}
	
	

	@AfterMethod(alwaysRun = true)
	public void after() {

//		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
//		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		
		
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state =
			    ((AndroidDriver) DriverManager.getMobileDriver())
			        .queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_ProductsTest.class).info("App state after force-stop: " + state);
		
	}

}
