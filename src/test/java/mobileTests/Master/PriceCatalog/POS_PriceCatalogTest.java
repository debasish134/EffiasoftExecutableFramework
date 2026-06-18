package mobileTests.Master.PriceCatalog;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.PriceCatalog.PriceCatalogCreationPage;
import mobilePages.Master.PriceCatalog.PriceCatalogListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_PriceCatalogTest extends BaseTest {
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCreationPage pcp;
	ProductListPage plp;
	PriceCatalogListPage pclp;
	PriceCatalogCreationPage pccp;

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
		pclp = new PriceCatalogListPage();
		pccp = new PriceCatalogCreationPage();

	}

	@Test
	public void editPriceCatalogTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		String randomChracter = wutil.randomString(2);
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

		// scroll to price catalog feature and click on that
		dbp.ClickPriceCataloguefeature();

		// String PriceCatalogName = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "PriceCatalog", 1, 1);

		// click on search icon and do validation
		pclp.clickOnPriceCatalogSearchIcon();
		pclp.enterDataIntoPriceCatalogtSearchField(productname);
		// pclp.selectPriceCatalog(productname,BaseTest.platformType);
		pclp.selectTheSearchedProduct(productname, BaseTest.platformType);
		
		pccp.enterProductPriceIntoProductPriceTextField(unitprice);
		
		pccp.clickonSaveIcon();
		//pclp.clickOnPriceCatalogSearchIcon();
		//pclp.clickOnPriceCatalogSearchIcon();
		pclp.enterDataIntoPriceCatalogtSearchField(productname);
		
		String Unitp = pccp.fetchUnitPriceInPreview();
		
		Assert.assertEquals(Unitp, UP);
		
		
		// click on back icon
		pclp.clickOnPriceCatalogBackIcon();
		

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}
	
	@Test
	public void mrpMSPAndUnitPricevalidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		String randomChracter = wutil.randomString(2);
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

		// scroll to price catalog feature and click on that
		dbp.ClickPriceCataloguefeature();

		// String PriceCatalogName = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "PriceCatalog", 1, 1);

		// click on search icon and do validation
		pclp.clickOnPriceCatalogSearchIcon();
		pclp.enterDataIntoPriceCatalogtSearchField(productname);
		// pclp.selectPriceCatalog(productname,BaseTest.platformType);
		pclp.selectTheSearchedProduct(productname, BaseTest.platformType);
		
	

		// verify unit price morethan MRP error msg
		String upp = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 13);
		String MRPp = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 13);
		int up = Integer.parseInt(upp);
		int MRP = Integer.parseInt(MRPp);

		// int up=100, MRP=99;
		pcp.plunitPriceMorethanMrp(up, MRP);

		// Verify unit price lessthan MSP error MSG
		String upp1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 13);
		String MRPp1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 4, 13);
		int up1 = Integer.parseInt(upp1);
		int MSP = Integer.parseInt(MRPp1);

		// int up1=102,MSP=103;
		pcp.plunitPriceLesshanMSP(up1, MSP);

		// Verify MRP less than MSP

		String upp2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 5, 13);
		String MRPp2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 6, 13);
		int MRP1 = Integer.parseInt(upp2);
		int MSP1 = Integer.parseInt(MRPp2);
		// int MRP1=100,MSP1=101;
		pcp.plmrpLessthanMSP(MSP1, MRP1);

		
		// click on back icon
		pclp.clickOnPriceCatalogBackIcon();
		pclp.clickOnPriceCatalogBackIcon();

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
		BaseTest.getLogger(POS_PriceCatalogTest.class).info("App state after force-stop: " + state);

			System.out.println("App state after force-stop: " + state);
	}

	
}
