package mobileTests.Transaction;



import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Suppliers.SupplierListPage;
import mobilePages.Master.Suppliers.SupplierProductsPage;
import mobilePages.Master.Suppliers.SuppliersCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import mobilePages.Transaction.Purchases.PurchaseInvoicePage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
 
public class VerifySupplierIsAbleToPurchaseMappedProductsTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();
 
	SignInPage signInPage;
	DashboardPage dashboardPage;
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SupplierListPage supplierListPage;
	SuppliersCreationPage suppliersCreationPage;
	SupplierProductsPage supplierProductsPage;
	PurchaseInvoicePage purchaseInvoicePage;
	PurchaseBillingPage purchaseBillingPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	PurchaseCompletedPage purchaseCompletedPage;
	InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;
	InvoiceBillingPage invoiceBillingPage;

 
	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
 
		propertyFileUtility = new PropertyFileUtility();
		//androidDriver.activateApp(
				//propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		webDriverUtility = new WebDriverUtility();
		excelFileUtility = new ExcelFileUtility();
		signInPage = new SignInPage();
		dashboardPage = new DashboardPage();
		supplierListPage = new SupplierListPage();
		suppliersCreationPage = new SuppliersCreationPage();
		purchaseInvoicePage = new PurchaseInvoicePage();
		purchaseBillingPage = new PurchaseBillingPage();
		productCreationPage = new ProductCreationPage();
		productListPage = new ProductListPage();
		purchaseCompletedPage = new PurchaseCompletedPage();
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
		supplierProductsPage = new SupplierProductsPage();
		invoiceBillingPage = new InvoiceBillingPage();
 
	}
 
	@Test()
	public void validatePurchaseInvoiceCreationTest() throws Exception {
		try {
		// click to signin button
		signInPage.clickOnSignInBtn();
 
		// click on menu button
		dashboardPage.clickOnMenu();
 
		// click on product feature
		dashboardPage.clickOnProductFeature(BaseTest.platform);
 
		// Create product with mandatory details
		int unitprice = webDriverUtility.random();
		String randomChracter = webDriverUtility.randomString(3);
		String productcode = unitprice + randomChracter.toString();
		String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		String PriceCatalog = "Standard Purchase Price";
		productCreationPage.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				PriceCatalog);
		// pcp.clickOnSaveIcon();
 
	
		// click on back icon from product list screen
		productListPage.clickOnProductBackIcon();
 
		// click on menu button
		dashboardPage.clickOnMenu();
 
		// Scroll to supplier feature and click on supplier feature
		dashboardPage.clickOnSupplierFeature();
 
		// click on add icon in supplier list screen
		supplierListPage.clickOnSupplierAddIcon();
 
		// Create supplier with all details
		String SupplierName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ webDriverUtility.randomString(4);
		String SupplierphoneNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 2)
				+ webDriverUtility.random();
		String SupplierEmail = webDriverUtility.generateRandomEmail();
		String SupplierArea = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 4);
		String SupplierPincode = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 5);
		String SupplierDoorNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 6);
		String SupplierSTNAme = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 7);
		String SupplierAddress = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 8);
		String SupplierGSTIN = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 9);
		String SupplierVAT = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 10);
 
		suppliersCreationPage.createSupplierWithAllData(SupplierName, SupplierphoneNo, SupplierEmail, "Telangana",
				"Hyderabad", SupplierPincode, SupplierArea, SupplierSTNAme, SupplierDoorNo, SupplierAddress, "2", "100",
				SupplierVAT, SupplierGSTIN, BaseTest.platform);
		// click on supplier search icon
		supplierListPage.clickOnSupplierSearchIcon();
		// enter the data in the supplier search box
		supplierListPage.enterDataSupplierSearchiconField(SupplierName);
		
		// click on the matched supplier
		supplierListPage.clickSupplier(SupplierName,BaseTest.platform);
		// click on supplier products option
		supplierListPage.clickSupplierProducts();
		// click on add button in supplier products
		supplierProductsPage.clickOnAddProducts();
		// click on products dropdown
		supplierProductsPage.clickOnproductDropdown();
		// enter product data
		supplierProductsPage.enterProductName(productname);
		// select the searched product
		supplierProductsPage.clickOnSearchedproduct(productname, BaseTest.platform);
		// click on save button
		supplierProductsPage.clickOnSaveButton();
		// click on back button
		supplierProductsPage.clickOnBackButton();
		// click on supplier details back button
		int j;
		for (j = 0; j <= 2; j++) {
			supplierListPage.clickOnSupplierBackIcon();
		}
		
		

		// click on purchase on dashboard
		dashboardPage.clickOnPurchase();
 
		// Select Supplier and click on proceed icon
		purchaseInvoicePage.selectSupplier(SupplierName);
 
		// click on purchases search
		purchaseBillingPage.clickOnProductSearchIcon();
		// search the product
		purchaseBillingPage.enterDataProductSearchiconField(productname);
 
		int i;
		for (i = 0; i <= 1; i++) {
			purchaseBillingPage.addProductIntoCart(productname,BaseTest.platform);
		}
		String purchaseQuantity = String.valueOf(i);
 
		// click on checkout
		purchaseBillingPage.clickOnProductCheckoutIcon();
 
		// click on checkout button in modify screen
		purchaseBillingPage.clickOnProductCheckoutIconInModifyScreen();
 
		// Complete the payment
		purchaseBillingPage.selectPaymentMode("Cash", BaseTest.platform);
		//purchaseBillingPage.tapCustomKeyboardKey("enter");
		supplierListPage.clickOnNumpadEnter();
		// validation of joining bonus
		//invoiceBillingPage.joiningBonus(String.valueOf(unitprice * i));
 
		// fetch purchase invoice No
		purchaseCompletedPage.fetchPurchaseInvoiceNumber(BaseTest.platform);
 
		purchaseCompletedPage.clickNextPurchaseBTN();
 
		purchaseCompletedPage.selectStars(2);
		purchaseCompletedPage.enterDataIntoFeedbackField("Good Supplier interaction");
		purchaseCompletedPage.clickOnDoneButton();
		purchaseCompletedPage.clickFeedbackSubmitBTN();
 
		// purchaseInvoicePage.clickOnErrorPopupOkBTN();
 
		purchaseInvoicePage.clickOnCancelBTN();
 
		// click on menu
		dashboardPage.clickOnMenu();
 
		// click on inventory Adjustment
		dashboardPage.ClickOnInventoryFeature();
 
		// select Adjustment type from the dropdown
		inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");
 
		// search product
		inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);
 
		// get product stock
		String stock = inventoryAdjustmentBillingScreen.fetchProductStock(BaseTest.platform);
 
		// stock validation
 
		AssertJUnit.assertEquals(purchaseQuantity, stock);
		BaseTest.getLogger(VerifySupplierIsAbleToPurchaseMappedProductsTest.class).info(className + "-" +  "purchase stock added into product");
 
		// click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();
 
		// click on menu
		dashboardPage.clickOnMenu();
 
		// signoutJB
		dashboardPage.signoutJbApp();
		}catch (Exception e) {
			BaseTest.getLogger(VerifySupplierIsAbleToPurchaseMappedProductsTest.class).error(className + "-" + "Test failed", e);
			throw e;
		}
	}
 
	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
 
		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}
 
}
