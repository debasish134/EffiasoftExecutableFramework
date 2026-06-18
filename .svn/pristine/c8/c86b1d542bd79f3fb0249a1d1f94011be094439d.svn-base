package mobileTests.Master.Discount;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Discount.DiscountCreationPage;
import mobilePages.Master.Discount.DiscountListPage;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

//Priyanka Z----> 2-1-2026
public class POS_DiscountTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	DiscountListPage dlp;
	DiscountCreationPage dcp;
	ProductBrandListPage pbl;
	ProductBrandCreationPage pbc;


	@BeforeMethod
	public void before() {

		putil = new PropertyFileUtility();

		if (DashboardPage.isAppRunning(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath))) {
			BaseTest.getLogger(POS_DiscountTest.class).info(className + "App is already running. Relaunching fresh...");
			DashboardPage.relaunchApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		} else {
			BaseTest.getLogger(POS_DiscountTest.class).info(className + "App is not running. Launching app...");
			DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		}

		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		dlp = new DiscountListPage();
		dcp = new DiscountCreationPage();
		pbc= new ProductBrandCreationPage();
		pbl=new ProductBrandListPage();

	}

	// Priyanka Z----> 2-1-2026
	@Test(priority = 0)
	public void createInvoiceLevel_RateDiscountWithMandatoryDetails_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int price = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		// creating discount with mandatory details
		dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 2-1-2026
	@Test(priority = 1)
	public void createInvoiceLevel_FixedAmountDiscountWithMandatoryDetails_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int price = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String fixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		// creating discount with mandatory details
		dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, fixedAmount);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 2-1-2026
	@Test(priority = 2)
	public void createInvoiceLevel_DiscountRate_DiscountWithAllDetails_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();

		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		int MinAmount =50;
		int MaxAmount =100;
		// creating discount with mandatory details
		dcp.createInvoiceLevel_DisocuntWithAllDetails_DiscountRate(ruleType, discountName, discountRate, promoCode,
				MinAmount, MaxAmount);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 2-1-2026
	@Test(priority = 3)
	public void createInvoiceLevel_FixedAmount_DiscountWithAllDetails_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();

		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		int MinAmount =50;
		int MaxAmount =100;
		// creating discount with mandatory details
		dcp.createInvoiceLevel_DisocuntWithAllDetails_FixedAmount(ruleType, discountName, FixedAmount, promoCode,
				MinAmount, MaxAmount);
		// clicking on search icon in discount lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 2-1-2026
	@Test(priority = 4)
	public void createInvoiceLevel_DicountWithPromocode_ForDiscountRateValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();

		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;

		// creating discount with mandatory details
		dcp.createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 2-1-2026
	@Test(priority = 5)
	public void createInvoiceLevel_DicountWithPromocode_ForFixedAmount_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();

		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcp.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, FixedAmount, promoCode);
		// clicking on search icon in discount lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 5-1-2026
	@Test(priority = 6)
	public void createItemLevel_RateDiscount_WithSalesQuantity_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int salesQuantity = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);

		// creating discount with mandatory details
		dcp.createItemLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate,
				salesQuantity);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 5-1-2026
	@Test(priority = 7)
	public void createItemLevel_FixedAmount_WithSalesQuantity_ValidatesearchinList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int salesQuantity = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);

		// creating discount with mandatory details
		dcp.createItemLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, discountRate,
				salesQuantity);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 5-1-2026
	@Test(priority = 8)
	public void createItemLevel_RateDiscount_WithSalesQuantityAndPromoCode_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int salesQuantity = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
		// creating discount with mandatory details
		dcp.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 5-1-2026
	@Test(priority = 9)
	public void createItemLevel_FixedAmount_WithSalesQuantityAndPromoCode_ValidateSearchInListt() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int salesQuantity = wutil.random();
		String randomChracter = wutil.randomString(2);
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
		// creating discount with mandatory details
		dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 5-1-2026
	@Test(priority = 10)
	public void createInactive_Dicount_And_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		String randomChracter = wutil.randomString(2);
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcp.createInactive_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, FixedAmount);
		// clicking on search icon in discount lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		dlp.validateStatus("Inactive");
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	// Priyanka Z----> 2-1-2026
	@Test(priority = 11)
	public void deleteInvoiceLevel_DiscountAnd_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int price = wutil.random();
		String randomChracter = wutil.randomString(2);
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		// creating discount with mandatory details
		dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
		// clicking on search icon in discoint lost page
		dlp.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// deleting Created discount
		dlp.deleteDiscount(discountName, BaseTest.platformType);
		// Validating after deleting category it should not display in list
		dlp.discountValidationAfterDelete(discountName, BaseTest.platformType, false);
		// clicking on back icon
		dlp.clickOnBackIcon();
		// clicking in menu
		
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	
	
	// Priyanka Z----> 5-1-2026
	@Test(priority = 12)
	public void deleteItemLevel_Discount_And_ValidateSearchInList() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlp.clickonAddIcon();
		int salesQuantity = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		// creating discount with mandatory details
		dcp.createItemLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate,
				salesQuantity);
		// clicking on search icon in discount lost page
		dlp.clickonSearchIcon();
		// entering created discount in search bar on discountList Page
		dlp.enterDataIntoDiscountSearchField(discountName);
		// deleting Created discount
		dlp.deleteDiscount(discountName, BaseTest.platformType);
		// Validating after deleting category it should not display in list
		dlp.discountValidationAfterDelete(discountName, BaseTest.platformType, false);
		dlp.clickOnBackIcon();
		// clicking in menu
		dbp.clickOnMenu();
		// sining out from App
		dbp.signoutJbApp();
	}

	
	// Priyanka Z----> 2-1-2026
		@Test(priority = 13)
		public void delete_Discount_WhichIsMappedWithMasterData_ValidateSearchInList() {
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();
			int salesQuantity = wutil.random();
			String randomChracter = wutil.randomString(2);
			// String productcode = unitprice + randomChracter.toString();
			// Fetching data from Excel
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);

			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate,
					salesQuantity);
			
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			
			dlp.clickOnBackIcon();
			// clicking in menu
			
			dbp.clickOnMenu();
			dbp.clickOnProductBrandsFeature(BaseTest.platformType);			
			//click on add button
			pbl.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
		    //String BrandName =GenericMethods.generateBrandName();
			String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 1);
            String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 3);			
			//create Brand with all details
			pbc.BrandCreation_withAllData(BrandName,Manufacturer,discountName,Description, BaseTest.platformType);
			//click on search icon in Brand Listing page
			pbl.clickOnSearchIcon();
			// enter data into brand search bar
		   pbl.enterDataIntoSearchBar(BrandName);
		   //validate created product brand
		   pbl.selectProductBrand(BrandName,BaseTest.platformType);
		   pbl.clickOnBrandBackIcon();
		   dbp.clickOnMenu();
		   
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// clicking on DiscountFeature
			dbp.clickDiscountFeature();

			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// deleting Created discount
			dlp.deleteDiscount(discountName, BaseTest.platformType);
			// Validating after deleting category it should not display in list
			dlp.discountValidationAfterDelete(discountName, BaseTest.platformType, true);
			// clicking on back icon
			dlp.clickOnBackIcon();
			// clicking in menu
			
			dbp.clickOnMenu();
			// sining out from App
			dbp.signoutJbApp();
		}

	
	
	// Priyanka Z----> 6-1-2026
			@Test(priority = 14)
			public void createDiscountWith_ExistigDiscountNameAnd_ValidatErrorMessage() {
				sp.clickOnSignInBtn();
				// click on menu button
				dbp.clickOnMenu();
				// clicking on DiscountFeature
				dbp.clickDiscountFeature();
				// clicking on add icon in discountList Page
				dlp.clickonAddIcon();
				int price = wutil.random();
				String randomChracter = wutil.randomString(2);
				// Fetching data from Excel
				String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
				String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
				String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
				// creating discount with mandatory details
				dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
				// clicking on search icon in discoint lost page
				dlp.clickonSearchIcon();
				// entering created disocount in search bar on discountList Page
				dlp.enterDataIntoDiscountSearchField(discountName);
				dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
				// clicking on add icon in discountList Page
				dlp.clickonAddIcon();
				// creating discount with mandatory details
				dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
				//Validatinf Error Message for Existing discountName
				dcp.discountNameExistErrorMessageValidation(BaseTest.platformType);
				//clicking on back icon in discout Creation Page
				dcp.clickOnBackIcon();
				// clicking on back icon
				dlp.clickOnBackIcon();
				// clicking in menu
				dbp.clickOnMenu();
				// sining out from App
				dbp.signoutJbApp();
			}
		
		
	
			// Priyanka Z----> 6-1-2026
			@Test(priority = 15)
			public void verifyDiscountSortingFunctionalityTest() {

					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// scroll to category feature and click on that
					dbp.clickDiscountFeature();
					// verify sorting functionality
					dlp.validateSortingCategoryRecordA_zORZ_A();
					// click on back icon
					dlp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();				
		     	}

			//Modified By Debasish on 19/01/2026
			// Priyanka Z----> 6-1-2026
			@Test(priority = 16)
			public void validateErrorMessageFor_MandatoryFields_InvoiceLevelDiscount() {

					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// scroll to category feature and click on that
					dbp.clickDiscountFeature();
					// click on Add Icon
					dlp.clickonAddIcon();
					String randomChracter = wutil.randomString(2);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;

					// verifying Error Messages for Mandatory fields
				//	dcp.MandatoryFieldValidation_ForInvoiceLevelDiscount(discountName, BaseTest.platformType);
					dcp.invoiceLevelErrorMessageValidation(discountName);
					//click on back icon
					dcp.clickOnBackIcon();
					// click on back icon
					dlp.clickOnBackIcon();					
					dbp.clickOnMenu();
					dbp.signoutJbApp();
				
			}
			
		
			//Modified By Debasish on 19/01/2026
			// Priyanka Z----> 6-1-2026
			@Test(priority = 16)
			public void validateErrorMessageFor_MandatoryFields_ItemLevelDiscount() {

					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// scroll to category feature and click on that
					dbp.clickDiscountFeature();
					// click on Add Icon
					dlp.clickonAddIcon();
					String randomChracter = wutil.randomString(2);
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
					//String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);

					// verifying Error Messages for Mandatory fields
					//dcp.MandatoryFieldValidation_ForItemLevelDiscount(ruleType,discountName,discountRate, BaseTest.platformType);
					dcp.itemLevelErrorMessageValidation(ruleType, discountName);
					//click on back icon
					dcp.clickOnBackIcon();
					// click on back icon
					dlp.clickOnBackIcon();					
					dbp.clickOnMenu();
					dbp.signoutJbApp();
				
			}
			
			
			
			
			
	@AfterMethod(alwaysRun = true)
	public void after() {
		
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_DiscountTest.class).info("App state after force-stop: " + state);

	}

}
