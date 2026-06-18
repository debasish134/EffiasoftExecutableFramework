package mobileTests.Transaction.Orders;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyNonAllowNegativeStockProductOrderToInvoiceTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	PurchaseCompletedPage purchaseCompletedPage;
	InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;
	OrdersBillingPage ordersBillingPage;
	OrdersListPage ordersListPage;
	InvoiceCompletedPage invoiceCompletedPage;

	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		propertyFileUtility = new PropertyFileUtility();
		androidDriver.activateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		webDriverUtility = new WebDriverUtility();
		excelFileUtility = new ExcelFileUtility();
		signInPage = new SignInPage();
		dashboardPage = new DashboardPage();
		productCreationPage = new ProductCreationPage();
		productListPage = new ProductListPage();
		purchaseCompletedPage = new PurchaseCompletedPage();
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
		ordersBillingPage = new OrdersBillingPage();
		ordersListPage = new OrdersListPage();
		invoiceCompletedPage = new InvoiceCompletedPage();
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyNonAllowNegativeStockProductOrderToInvoiceTest() throws Exception {
		try {
		String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		// click to signin button
		signInPage.clickOnSignInBtn();

		// click on menu button
		dashboardPage.clickOnMenu();

		// click on product feature
		dashboardPage.Clickproductfeature();

		// Create product with mandatory details
		int unitprice = webDriverUtility.random();
		String randomChracter = webDriverUtility.randomString(3);
		String productcode = unitprice + randomChracter.toString();
		String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		productCreationPage.createNonNegativeStockProductWithMandatoryDetails(productname, productcode, unitprice);

		// click on backicon in product preview screen
		productCreationPage.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		productListPage.clickOnProductBackIcon();

		// click on orders
		dashboardPage.clickOnOrder();

		// search product
		ordersBillingPage.clickOnProductSearchIcon();

		// enter the product
		ordersBillingPage.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 2; j++) {
			// add to cart
			ordersBillingPage.addProductIntoCart(productname);
		}
		// click on checkout
		ordersBillingPage.clickOnProductCheckoutIcon();
		// click on checkout in modify screen
		ordersBillingPage.clickOnChooseCustomerIconInModifyScreen();
		// enter customer data in search field
		ordersBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
		// click customer
		ordersBillingPage.clickOnSearchedCustomer(customerMobileNo);
		// click on back button
		ordersBillingPage.clickOnOrderBackIcon();
		// menu
		dashboardPage.clickOnMenu();
		// click on orders
		dashboardPage.ClickOrderFeature();
		// validate the status
		ordersListPage.verifyOrderStatus(customerMobileNo, "Order Confirmed ");
		// search the order
		ordersListPage.clickOnSFirstOrder();
		// click on invoice
		ordersListPage.clickOnInvoiceicon();
		// accept warning
		ordersListPage.acceptWarningForStock();
		// click on back icon
		ordersListPage.clickOnOrderBackIcon();
		// click on back icon
		ordersListPage.clickOnOrderBackIcon();
		// click on menu button
		dashboardPage.clickOnMenu();

		// click on inventory Adjustment
		dashboardPage.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);

		int i;
		for (i = 0; i <= 5; i++) {
			inventoryAdjustmentBillingScreen.addProductIntoCart(productname);
		}
		String selectedStock = String.valueOf(i);

		// click on proceed button
		inventoryAdjustmentBillingScreen.clickOnProceedButton();

		// validate the stock on hand
		String expectedValue = inventoryAdjustmentBillingScreen.getStonkOnHandTxt();

		// stock validation

			Assert.assertEquals(selectedStock, expectedValue);
			BaseTest.getLogger(VerifyNonAllowNegativeStockProductOrderToInvoiceTest.class)
					.info(className + "-" + "Stock matched");


		// click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();

		// click on cancel button
		inventoryAdjustmentBillingScreen.clickOnCancelButton();
		// menu
		dashboardPage.clickOnMenu();
		// click on orders
		dashboardPage.ClickOrderFeature();
		// validate the status
		ordersListPage.verifyOrderStatus(customerMobileNo, "Completed ");
		// search the order
		ordersListPage.clickOnSFirstOrder();
		// click on invoice
		ordersListPage.clickOnInvoiceicon();
		// payment
		ordersListPage.selectPaymentMode("Cash");
		// enter
		ordersListPage.tapCustomKeyboardKey("enter");
		// click on next
		invoiceCompletedPage.clickNextInvoiceBTN();
		// Feedback
		invoiceCompletedPage.selectStars(2);
		invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
		invoiceCompletedPage.clickFeedbackSubmitBTN();

		// click on back button
		ordersListPage.clickOnOrderBackIcon();

		// click on menu
		dashboardPage.clickOnMenu();

		// signoutJB
		dashboardPage.signoutJbApp();
		} catch (Exception e) {
			BaseTest.getLogger(VerifyNonAllowNegativeStockProductOrderToInvoiceTest.class)
					.error(className + "-" + "Test failed due to exception: " , e);
			throw e;
		}

	}
}
