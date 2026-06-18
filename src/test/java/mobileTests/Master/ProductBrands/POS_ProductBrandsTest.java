package mobileTests.Master.ProductBrands;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import commonClass.GenericMethods;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_ProductBrandsTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductBrandCreationPage pbc;
	ProductBrandListPage pbl;
	ProductCreationPage pcp;
	ProductListPage plp;

	@Parameters("platformType")
	@BeforeMethod
	public void before(String platformType) {

		if (platformType.equalsIgnoreCase("android")) {

			// AndroidDriver androidDriver = (AndroidDriver)
			// DriverManager.getMobileDriver();
			putil = new PropertyFileUtility();
			// androidDriver.activateApp(putil.getPropertyFileData("androidApppackage",
			// IpathConstant.propertyFIlepath));
			DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
			wutil = new WebDriverUtility();
			eutil = new ExcelFileUtility();
			sp = new SignInPage();
			dbp = new DashboardPage();
			pbc = new ProductBrandCreationPage();
			pbl = new ProductBrandListPage();
			pcp = new ProductCreationPage();
			plp = new ProductListPage();
			srutil.startRecording();
		} else {

		}

	}

	@Parameters("platformType")
	@Test
	public void CreateNew_ProductBrand_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			// click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
			// String BrandName =GenericMethods.generateBrandName();
			String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 1);
			String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 2);
			String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 3);
			// create Brand with all details
			pbc.BrandCreation_withAllData(BrandName, Manufacturer, DiscountName, Description, BaseTest.platformType);
			// click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName);
			// validate created product brand
			pbl.selectProductBrand(BrandName, BaseTest.platformType);
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void CreateNew_ProductBrand_WithMandatoryDetails_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			// click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
			// String BrandName =GenericMethods.generateBrandName();
			// create Brand with all details
			pbc.BrandCreation_withMandatoryData(BrandName, BaseTest.platformType);
			// click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName);
			// validate created product brand
			pbl.selectProductBrand(BrandName, BaseTest.platformType);
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void validateErrorMessageFor_MandatoryFields(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			pbl.clickOnBrandAddIcon();
			// click on add button
			pbc.clickProductBrandSaveIcon();
			pbc.BrandNameMandatoryFieldValidation(BaseTest.platformType);
			pbl.clickOnBrandBackIcon();
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void editcreatedBrand_withAlldetails_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			// click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
			// String BrandName =GenericMethods.generateBrandName();
			String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 3, 1);
			String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 3, 2);
			String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 3, 3);
			// create Brand with all details
			pbc.BrandCreation_withAllData(BrandName, Manufacturer, DiscountName, Description, BaseTest.platformType);
			// click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName);
			// validate created product brand
			pbl.selectProductBrand(BrandName, BaseTest.platformType);
			pbl.clickOnselectedProductBrand(BrandName, BaseTest.platformType);

			// String BrandName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "productBrands", 7, 0);
			String BrandName1 = GenericMethods.generateBrandName();
			String Manufacturer1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 7, 1);
			String DiscountName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 7, 2);
			String Description1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 7, 3);
			pbc.EditBrand_withAllData(BrandName1, Manufacturer1, DiscountName1, Description1, BaseTest.platformType);
			pbl.clearSearchBar();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName1);
			// validate created product brand
			pbl.selectProductBrand(BrandName1, BaseTest.platformType);
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void delete_ProductBrand_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			// click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
			// String BrandName =GenericMethods.generateBrandName();
			String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 11, 1);
			String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 11, 2);
			String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 11, 3);
			// create Brand with all details
			pbc.BrandCreation_withAllData(BrandName, Manufacturer, DiscountName, Description, BaseTest.platformType);
			// click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			pbl.enterDataIntoSearchBar(BrandName);
			pbl.deleteProductBrand(BrandName, BaseTest.platformType);
			pbl.brandValidationAfterDelete(BrandName, BaseTest.platformType, false); // validate created product brand
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void delete_ProductBrand_WhichisMappedToProduct_ValidateErrorMessage(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			// click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
			// String BrandName =GenericMethods.generateBrandName();
			String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 19, 1);
			String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 19, 2);
			String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 19, 3);
			// create Brand with all details
			pbc.BrandCreation_withAllData(BrandName, Manufacturer, DiscountName, Description, BaseTest.platformType);
			// click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName);
			// validate created product brand
			pbl.selectProductBrand(BrandName, BaseTest.platformType);
			pbl.clickOnBrandBackIcon();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);
//	String department=null;

			pcp.productCreationForBrand(productname, productcode, unitprice, category, BrandName);
			pcp.clickOnSaveIcon();
			plp.clickOnProductBackIcon();
			plp.clickOnProductBackIcon();
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			dbp.clickOnMenu();
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName);
			pbl.deleteProductBrand(BrandName, BaseTest.platformType);

			pbl.brandValidationAfterDelete(BrandName, BaseTest.platformType, true); // validate created product brand
			// validate created product brand
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createBrandwithExisting_BarndName_ValidateErrorMessage(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			// click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
			// String BrandName =GenericMethods.generateBrandName();
			String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 15, 1);
			String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 15, 2);
			String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 15, 3);
			// create Brand with all details
			pbc.BrandCreation_withAllData(BrandName, Manufacturer, DiscountName, Description, BaseTest.platformType);
			// click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName);
			// validate created product brand
			pbl.selectProductBrand(BrandName, BaseTest.platformType);
			pbl.clickOnBrandAddIcon();
			// String BrandName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "productBrands", 15, 0);
			String Manufacturer1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 15, 1);
			String DiscountName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 15, 2);
			String Description1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 15, 3);
			pbc.BrandCreation_withAllData(BrandName, Manufacturer1, DiscountName1, Description1, BaseTest.platformType);
			pbc.BrandNameExistErrorMessageValidation(BaseTest.platformType);
			// validate created product brand
			pbl.clickOnBrandBackIcon();
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void verifyProductMappingCountIncrementSearchValidationTest(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on Product brand feature
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			// click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
			// String BrandName =GenericMethods.generateBrandName();
			String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 20, 1);
			String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 20, 2);
			String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 20, 3);
			// create Brand with all details
			pbc.BrandCreation_withAllData(BrandName, Manufacturer, DiscountName, Description, BaseTest.platformType);
			// click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
			pbl.enterDataIntoSearchBar(BrandName);
			// validate created product brand
			pbl.selectProductBrand(BrandName, BaseTest.platformType);
			String IntialProductCount = pbl.fetchIntialProductCountInCategory();
			int IntialCount = Integer.parseInt(IntialProductCount);
			pbl.clickOnBrandBackIcon();

			int i;
			for (i = 0; i <= 1; i++) {
				dbp.clickOnMenu();
				dbp.clickOnProductFeature(BaseTest.platformType);
				int unitprice = wutil.random();
				String randomChracter = wutil.randomString(2);
				String productcode = unitprice + randomChracter.toString();
				String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);

				String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
						+ randomChracter;
				pcp.productCreationForBrand(productname, productcode, unitprice, category, BrandName);
				pcp.clickOnSaveIcon();
				// click on backicon in product preview screen
				pcp.clickOnBackIconInProductPreview();
				// click on back icon from product list screen
				plp.clickOnProductBackIcon();

			}

			// manualSync
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
			dbp.clickOnMenu();
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);
			pbl.clickOnSearchIcon();
			pbl.enterDataIntoSearchBar(BrandName);

			String finalProductCount = pbl.fetchIntialProductCountInCategory();
			int finalCount = Integer.parseInt(finalProductCount);

			// validation count increases or not
			Assert.assertEquals(finalCount, IntialCount + i); // validate created product brand
			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void verifyCateforySortingFunctionalityTest(String platformType) {
		if (platformType.equalsIgnoreCase("android")) {

			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			// scroll to category feature and click on that
			dbp.clickOnProductCategoriesFeature();

			// verify sorting functionality
			pbl.validateSortingCategoryRecordA_zORZ_A();

			pbl.clickOnBrandBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		} else {

		}

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
//		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
//
//		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_ProductBrandsTest.class).info("App state after force-stop: " + state);
	}

}
