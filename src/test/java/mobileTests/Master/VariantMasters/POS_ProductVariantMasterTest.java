package mobileTests.Master.VariantMasters;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductPreviewPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.VariantMaster.OptionNameCreationPage;
import mobilePages.Master.VariantMaster.OptionValueCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_ProductVariantMasterTest extends BaseTest {

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCreationPage pcp;
	ProductListPage plp;
	OptionNameCreationPage optionNameCreationPage;
	OptionValueCreationPage optionValueCreationPage;
	ProductPreviewPage ppreview;
	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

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
		pcp = new ProductCreationPage();
		plp = new ProductListPage();
		optionNameCreationPage = new OptionNameCreationPage();

		optionValueCreationPage = new OptionValueCreationPage();
		ppreview = new ProductPreviewPage();

	}

	@Test
	public void optionName_MandatoryFieldValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		// mandatory field validatio in option name
		optionNameCreationPage.mandatoryFieldValidation();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createOptionName_SearchValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.selectOptionName(optionName, BaseTest.platformType);

		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void optionValue_MandatoryFieldValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.selectSearchedOptionName(optionName, BaseTest.platformType);

		optionValueCreationPage.mandatoryFieldValidation(optionName);

		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void createoptionValue_SearchvalidationTest() {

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

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void editOptionName_SearchvalidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String editoptionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.random();
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.editOptionName(editoptionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(editoptionName);
		optionNameCreationPage.selectOptionName(editoptionName, BaseTest.platformType);

		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	
	@Test
	public void deleteOptionValue_SearchvalidationTest() {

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
		optionValueCreationPage.deleteOptionValue(optionvalue);
		
		//optionValueCreationPage.clickOnOptionValueSearchIcon();
		optionValueCreationPage.enterDataIntoOptionvalueSearchField(optionvalue);
		optionValueCreationPage.optionValueValidationAfterDelete(optionvalue, BaseTest.platformType, false);

		optionValueCreationPage.clickOnOptionValueBackIcon();
		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	@Test
	public void verifyErrorOnCreatingDuplicateOptionName_OptionValueTest() {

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
		optionNameCreationPage.verifyExistingoptionNameErrorMsg(optionName);
		
		
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.selectSearchedOptionName(optionName, BaseTest.platformType);

		optionValueCreationPage.createoptionValue(optionName, optionvalue);
		optionValueCreationPage.createExistingoptionValue(optionName, optionvalue);
		optionValueCreationPage.clickOnOptionValueSearchIcon();
		optionValueCreationPage.enterDataIntoOptionvalueSearchField(optionvalue);
		optionValueCreationPage.selectOptionValue(optionvalue, BaseTest.platformType);

		optionValueCreationPage.clickOnOptionValueBackIcon();
		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	@Test
	public void deleteOptionNameWithoutoptionValueMapping_SearchvalidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.deleteOptionName(optionName);
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		
		optionValueCreationPage.optionValueValidationAfterDelete(optionName, BaseTest.platformType, false);
		
		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		
		
		
	}
	

	@Test
	public void deleteOptionNameWithoptionValueMapping_SearchvalidationTest() {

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
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.deleteOptionName(optionName);
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		
		optionValueCreationPage.optionValueValidationAfterDelete(optionName, BaseTest.platformType, true);
		
		
		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	
	@Test
	public void verifyErrorOnCreatingDuplicateOptionNameTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		
		
		// mandatory field validatio in option name
		optionNameCreationPage.createoptionName(optionName);
		optionNameCreationPage.verifyExistingoptionNameErrorMsg(optionName);
	
		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	@Test
	public void deleteoptionValueAfterMappingWithAProduct_SearchvalidationTest() {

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
		
		pcp.addVariantsToMetricProduct(optionName, optionvalue);
		
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();
		plp.searchProduct(productname);
		plp.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();
		
		
		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();
		
		
		
		optionNameCreationPage.clickOnOptionNameSearchIcon();
		optionNameCreationPage.enterDataIntoOptionNameSearchField(optionName);
		optionNameCreationPage.selectSearchedOptionName(optionName, BaseTest.platformType);

		optionValueCreationPage.clickOnOptionValueSearchIcon();
		optionValueCreationPage.enterDataIntoOptionvalueSearchField(optionvalue);
		optionValueCreationPage.deleteOptionValue(optionvalue);
		
		//optionValueCreationPage.clickOnOptionValueSearchIcon();
		optionValueCreationPage.enterDataIntoOptionvalueSearchField(optionvalue);
		optionValueCreationPage.optionValueValidationAfterDelete(optionvalue, BaseTest.platformType, true);

		optionValueCreationPage.clickOnOptionValueBackIcon();
		optionNameCreationPage.clickOnOptionNameBackIcon();

		// click on menu and signout from JB
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	@Test
	public void variantSortingFunctionalityTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		optionNameCreationPage.validateSortingProductRecordA_zORZ_A();
		
		optionNameCreationPage.clickOnOptionNameBackIcon();
		
		// click on menu and signout from JB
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
		BaseTest.getLogger(POS_ProductVariantMasterTest.class).info("App state after force-stop: " + state);
	
	}

}
