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
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyTakeAwayOrderStockUpdateTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	OrdersBillingPage ordersBillingPage;
	InvoiceBillingPage invoiceBillingPage;
	OrdersListPage ordersListPage;
	InventoryAdjustmentBillingScreen InveBillingPage;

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
		ordersBillingPage = new OrdersBillingPage();
		invoiceBillingPage = new InvoiceBillingPage();
		ordersListPage = new OrdersListPage();
		InveBillingPage = new InventoryAdjustmentBillingScreen();
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		// srutil.stopRecording("Customer selection page is displayed after clicking the
		// proceed button in Order page");

		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifySerialProductHomeDeliveryToInvoiceTest() throws Exception {
		try {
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
			productCreationPage.clickProductAddIcon();
			productCreationPage.newproductCreationAtInvoice(productname, productcode, unitprice);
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
			for (j = 0; j < 1; j++) {
				// add to cart
				ordersBillingPage.addProductIntoCart(productname);
			}
			String purchaseQuantity = String.valueOf(j);
			// click on checkout
			ordersBillingPage.clickOnProductCheckoutIcon();
			// clicking on Choose Customer
			ordersBillingPage.clickOnChooseCustomerIconInModifyScreen();
			// click on create new customer button
			invoiceBillingPage.clickOnNewCustomer();
			// Creating random customer
			invoiceBillingPage.randomCustomer();
			String[] customerData = invoiceBillingPage.randomCustomer();
			invoiceBillingPage.addNewRandomCustomer(customerData[0], customerData[1]);
			// click on back icon
			ordersBillingPage.clickOnOrderBackIcon();
			dashboardPage.clickOnMenu();
			dashboardPage.ClickOrderFeature();
			// click on order
			ordersListPage.clickOnSearchicon();
			ordersListPage.enterDataIntoSearchbarField(customerData[1]);
			ordersListPage.verifyOrderStatus(customerData[1], "Take Away");
			// click on First order
			ordersListPage.clickOnSFirstOrder();
			// fetch order number
			String OrdNo = ordersBillingPage.fetchOrderNumber();
			// click on back icon
			int k;
			for (k = 0; k <= 1; k++) {
				ordersListPage.clickOnOrderBackIcon();
			}
			dashboardPage.clickOnInvoice();
			invoiceBillingPage.clickOnSortingAndActionsIcon();
			invoiceBillingPage.clickOnRecallIcon();
			invoiceBillingPage.clickOnRecallOrderBtn();
			ordersListPage.clickOnSearchicon();
			ordersListPage.enterDataIntoSearchbarField(OrdNo);
			ordersListPage.clickOnOrderType();
			invoiceBillingPage.clickOnProductCheckoutIcon();
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			// select payment mode
			invoiceBillingPage.selectPaymentMode("Cash");
			// click on cash and enter
			invoiceBillingPage.tapCustomKeyboardKey("enter");
			// click on next button
			invoiceBillingPage.clickOnNextButton();
			// click on starts (rating)
			ordersBillingPage.selectStars(4);
			// Enter data into feedback field
			ordersBillingPage.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			ordersBillingPage.clickFeedbackSubmitBTN();
			// click on back icon
			ordersListPage.clickOnOrderBackIcon();
			// click on menu
			dashboardPage.clickOnMenu();
			// click on inventory Adjustment
			dashboardPage.ClickOnInventoryFeature();
			// select Adjustment type from the dropdown
			InveBillingPage.selectAdjustmentTypeFromPopup("Others - StockIn");
			// search product
			invoiceBillingPage.clickOnProductSearchIcon();
			invoiceBillingPage.enterDataProductSearchiconField(productcode);
			// get product stock
			String stock = InveBillingPage.fetchProductStock();
			// stock validation
			Assert.assertNotEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyTakeAwayOrderStockUpdateTest.class)
					.info(" product stock is not equals to actual stock");
			// click on back icon
			InveBillingPage.clickOnBackIcon();
			// click on menu
			dashboardPage.clickOnMenu();
			// signoutJB
			dashboardPage.signoutJbApp();

		} catch (Exception e) {
			BaseTest.getLogger(VerifyTakeAwayOrderStockUpdateTest.class)
					.error(className + "-" + "Test failed due to exception: ", e);
			throw e;
		}

	}

}