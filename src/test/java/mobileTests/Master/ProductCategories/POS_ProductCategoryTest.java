package mobileTests.Master.ProductCategories;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import commonClass.ApplicationVariables;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_ProductCategoryTest extends BaseTest {

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCategoriesListPage pclp;
	ProductCategoryCreationPage pccp;
	ProductCreationPage pcp;
	ProductListPage plp;

//	@BeforeClass
//	public void launchApp() {
//		
//	}
	@BeforeMethod(alwaysRun = true)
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
		pclp = new ProductCategoriesListPage();

		pccp = new ProductCategoryCreationPage();

	}

	@Test
	public void createCategoryWithMandatoryDetailsAndImage_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();

		// click on add icon from category list screen
		pclp.clickOnCategoryAddIcon();
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String ParentCatrgoty = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// create category with all details
		pccp.CategoryCreationwitAllDetails(CatrgotyName, CatrgotyType, ParentCatrgoty, CatrgotyDiscount,
				"Category Created Successfully", BaseTest.platformType);

		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.selectCategory(CatrgotyName, BaseTest.platformType);

		// pccp.clickProductCategoryBackIcon();
		// click on back icon
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createItemCategoryWithDiscount_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.selectCategory(CatrgotyName, BaseTest.platformType);

		// pccp.clickProductCategoryBackIcon();
		// click on back icon
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createServiceCategoryWithDiscount_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 2, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.selectCategory(CatrgotyName, BaseTest.platformType);

		// pccp.clickProductCategoryBackIcon();
		// click on back icon
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createAssetCategoryWithDiscount_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.selectCategory(CatrgotyName, BaseTest.platformType);

		// pccp.clickProductCategoryBackIcon();
		// click on back icon
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createChildCategoryWithAllDetails_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		String ParentCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1)
				+ randomChracter;
		String childCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + wutil.random();

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(ParentCatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwitAllDetails(childCatrgotyName, CatrgotyType, ParentCatrgotyName, CatrgotyDiscount,
				"Category Created Successfully", BaseTest.platformType); // click category save icon
		pccp.clickProductCategorySaveIcon();

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(childCatrgotyName);
		pclp.selectCategory(childCatrgotyName, BaseTest.platformType);

		// pccp.clickProductCategoryBackIcon();
		// click on back icon
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void deleteUnmappedCategory_SearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.deleteCategory(CatrgotyName);

		pclp.clickOnCategorySearchIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.categoryValidationAfterDelete(CatrgotyName, BaseTest.platformType, false);
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void deleteParentCategoryMappedToChildCategory_ValidationTest() {
		String randomChracter = wutil.randomString(2);
		String ParentCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1)
				+ randomChracter;
		String childCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + wutil.random();

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(ParentCatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwitAllDetails(childCatrgotyName, CatrgotyType, ParentCatrgotyName, CatrgotyDiscount,
				"Category Created Successfully", BaseTest.platformType); // click category save icon
		pccp.clickProductCategorySaveIcon();

		// manualSync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(ParentCatrgotyName);
		pclp.deleteCategory(ParentCatrgotyName);

		pclp.clickOnCategorySearchIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(ParentCatrgotyName);
		pclp.categoryValidationAfterDelete(ParentCatrgotyName, BaseTest.platformType, true);
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void editCategory_SearchValidationTest() {

		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		String editCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + wutil.random();
		String editCatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.selectCategoryClick(CatrgotyName, BaseTest.platformType);

		pccp.editCategory(editCatrgotyName, editCatrgotyType, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(editCatrgotyName);
		pclp.categoryValidationAfterDelete(editCatrgotyName, BaseTest.platformType, true);
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createCategoryWithExistingName_ValidationMessageTest() {

		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);

		// click category save icon
		pccp.clickProductCategorySaveIcon();

		pccp.categoryNameExistErrorMessageValidation(BaseTest.platformType);
		pclp.clickOnCategoryBackIcon();
		// DriverManager.getMobileDriver().navigate().back();
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void deleteCategoryWithImage_ValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String ParentCatrgoty = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		// create category with all details
		pccp.CategoryCreationwitAllDetails(CatrgotyName, CatrgotyType, ParentCatrgoty, CatrgotyDiscount,
				"Category Created Successfully", BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.deleteCategory(CatrgotyName);

		pclp.clickOnCategorySearchIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.categoryValidationAfterDelete(CatrgotyName, BaseTest.platformType, false);
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void editCategoryWithImage_ValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String ParentCatrgoty = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		String editCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + wutil.random();
		String editCatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		// create category with all details
		pccp.CategoryCreationwitAllDetails(CatrgotyName, CatrgotyType, ParentCatrgoty, CatrgotyDiscount,
				"Category Created Successfully", BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();
		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.selectCategoryClick(CatrgotyName, BaseTest.platformType);

		pccp.editCategory(editCatrgotyName, editCatrgotyType, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(editCatrgotyName);
		pclp.categoryValidationAfterDelete(editCatrgotyName, BaseTest.platformType, true);
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifyCategoryMandatoryFieldValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();
		pccp.clickProductCategorySaveIcon();
		pccp.mandatoryFieldErrorMsgValidation();
		pclp.clickOnCategoryBackIcon();
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void deleteCategory_MappedToProductSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.categoryValidationAfterDelete(CatrgotyName, BaseTest.platformType, true);
		pclp.clickOnCategoryBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, CatrgotyName, unitprice);
		// pcp.clickOnSaveIcon();
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		plp.clickOnProductBackIcon();

		// manualSync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();
		dbp.clickOnProductCategoriesFeature();
		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.deleteCategory(CatrgotyName);

		pclp.clickOnCategorySearchIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.categoryValidationAfterDelete(CatrgotyName, BaseTest.platformType, true);
		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifyProductMappingCountIncrementSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);

		// fetch intial product count
		String IntialProductCount = pclp.fetchIntialProductCountInCategory();
		int IntialCount = Integer.parseInt(IntialProductCount);
		pclp.clickOnCategoryBackIcon();

		int i;
		for (i = 0; i <= 1; i++) {
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, CatrgotyName, unitprice);
			// pcp.clickOnSaveIcon();
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			plp.clickOnProductBackIcon();

		}

		// manualSync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();
		dbp.clickOnProductCategoriesFeature();
		// search category to delete
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);

		// fetch final product count
		String finalProductCount = pclp.fetchIntialProductCountInCategory();
		int finalCount = Integer.parseInt(finalProductCount);

		// validation count increases or not
		Assert.assertEquals(finalCount, IntialCount + i);

		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifyCateforySortingFunctionalityTest() {
		
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();

		// verify sorting functionality
		pclp.validateSortingCategoryRecordA_zORZ_A();

		pclp.clickOnCategoryBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state =
			    ((AndroidDriver) DriverManager.getMobileDriver())
			        .queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_ProductCategoryTest.class).info("App state after force-stop: " + state);
	}

//	@AfterClass
//	public void terminateApp() {
//		
//	}

}
