package mobileTests.Transaction;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Suppliers.SupplierListPage;
import mobilePages.Master.Suppliers.SuppliersCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import mobilePages.Transaction.Purchases.PurchaseInvoicePage;
import mobilePages.Transaction.Purchases.PurchaseListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyClearPurchaseDueWithSupplierMassPaymentTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	SupplierListPage slp;
	SuppliersCreationPage scp;
	PurchaseInvoicePage pip;
	PurchaseBillingPage pb;
	ProductCreationPage pcp;
	ProductListPage pls;
	PurchaseCompletedPage purcp;
	InventoryAdjustmentBillingScreen invBp;
	PurchaseListPage plp;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		slp = new SupplierListPage();
		scp = new SuppliersCreationPage();
		pip = new PurchaseInvoicePage();
		pb = new PurchaseBillingPage();
		pcp = new ProductCreationPage();
		pls = new ProductListPage();
		purcp = new PurchaseCompletedPage();
		invBp = new InventoryAdjustmentBillingScreen();
		plp = new PurchaseListPage();
	}

	@Test
	public void validateClearPurchaseDueWithSupplierMassPaymentTest() throws Exception {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		// Create product with mandatory details
		int unitprice = wutil.random();
		String productcode = WebDriverUtility.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		String PriceCatalog = "Standard Purchase Price";
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice, PriceCatalog);
		// pcp.clickOnSaveIcon();

		// click on backicon in product preview screen
		//pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// Scroll to supplier feature and click on supplier feature
		dbp.clickOnSupplierFeature();

		// click on add icon in supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier with all details
		/*String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);*/
		String SupplierName =wutil.genearteRandomFirstname();
		
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		String SupplierEmail = wutil.generateRandomEmail();
		String SupplierArea = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 4);
		String SupplierPincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 5);
		String SupplierDoorNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 6);
		String SupplierSTNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 7);
		String SupplierAddress = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 8);
		String SupplierGSTIN = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 9);
		String SupplierVAT = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 10);

		scp.createSupplierWithAllData(SupplierName, SupplierphoneNo, SupplierEmail, "Telangana", "Hyderabad",
				SupplierPincode, SupplierArea, SupplierSTNAme, SupplierDoorNo, SupplierAddress, "2", "100", SupplierVAT,
				SupplierGSTIN,BaseTest.platform);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		dbp.clickOnPurchase();

		// Select Supplier and click on proceed icon
		pip.selectSupplier(SupplierName);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platform);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platform);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(className + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("On Account", BaseTest.platform);
		pb.clickOnOkButton();


		// fetch purchase invoice No
		String purchaseInvoiceNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platform);

		// click on nextPurchase Btn
		purcp.clickNextPurchaseBTN();
		
		//click on cancel icon
		pip.clickOnCancelBTN();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu
		dbp.clickOnMenu();

		// Scroll to supplier feature and click on supplier feature
		dbp.clickOnSupplierFeature();

		// click on supplier search icon
		slp.clickOnSupplierSearchIcon();

		// search supplier using mobile no
		slp.enterDataIntoSupplierSearchBarField(SupplierName);

		// click on searched supplier
		slp.clickOnSearchedSupplier(SupplierName,BaseTest.platform);

		// click on supplier mass payment icon
		slp.clickOnSupplierMassPaymemtIcon();

		// click on popup ok icon
		slp.clickOnSupplierMassPaymemtPopupOkIcon();

		// click on cash and complete the payment
		// Complete the payment
		slp.selectPaymentMode("Cash", BaseTest.platform);
		slp.clickOnNumpadEnter();

		slp.clickOnSupplierSearchIcon();
		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on purchase
		dbp.ClickPurchasefeature();
		
		//click on search icon
		plp.clickOnSearchIcon();
		
		//enter purchase invoice no into search bar
		plp.enterDataIntoSearchbarField(purchaseInvoiceNo);
		
		//validate status
		plp.purchaseInvoiceStatusvalidation();
		
		//click on back icon
		plp.clickOnPurchaseInvoiceBackIcon();
		
		//click on menu
		dbp.clickOnMenu();
				
		//signoutJB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		 

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
