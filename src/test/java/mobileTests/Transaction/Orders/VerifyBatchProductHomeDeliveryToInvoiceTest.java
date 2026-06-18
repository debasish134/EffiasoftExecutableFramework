package mobileTests.Transaction.Orders;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Agents.AgentsListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.DeliveryOrders.DeliveryOrdersPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyBatchProductHomeDeliveryToInvoiceTest extends BaseTest {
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
	AgentsListPage agentsListPage;
	DeliveryOrdersPage deliveryOrdersPage;
	InvoiceBillingPage invoiceBillingPage;
	InvoiceListPage invoiceListPage;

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
		agentsListPage = new AgentsListPage();
		deliveryOrdersPage = new DeliveryOrdersPage();
		invoiceBillingPage = new InvoiceBillingPage();
		invoiceListPage = new InvoiceListPage();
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
	public void verifyBatchProductHomeDeliveryToInvoiceTest() throws Exception {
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
		productCreationPage.batchProductCreationWithSalesPrice(productname, productcode, "Default", "Batch Numbers",
				unitprice);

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
		// click on home delivery
		ordersBillingPage.clickOnHomeDelivery();
		// click on checkout in modify screen
		ordersBillingPage.clickOnChooseCustomerIconInModifyScreen();
		// enter customer data in search field
		ordersBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
		// click customer
		ordersBillingPage.clickOnSearchedCustomer(customerMobileNo);
		// enter area
		ordersBillingPage.enterArea();

		// extract the text for validation
		String area = ordersBillingPage.fetchArea();
		String address = ordersBillingPage.fetchAddress();

		String expectedFullAddress = area + "," + address;

		// click on proceed button
		ordersBillingPage.clickOnProceedButton();
		// click on proceed button
		ordersBillingPage.clickOnProceedButton();
		// fetch order no
		String orderNo = ordersBillingPage.fetchOrderNumber();

		String actualAddress = ordersBillingPage.fetchAddressInSummary();
		// validation of address in summary
		Assert.assertEquals(expectedFullAddress, actualAddress);
		BaseTest.getLogger(VerifyBatchProductHomeDeliveryToInvoiceTest.class)
				.info(className + "-" + "Address matched");

		// click on next order
		ordersBillingPage.clickOnNextOrder();

		// click on back button
		ordersBillingPage.clickOnOrderBackIcon();

		// click on menu
		dashboardPage.clickOnMenu();

		// select agent
		dashboardPage.clickAgentsFeature();
		// create agent
		String agent = agentsListPage.createNewAgent();

		// click on save
		agentsListPage.clickOnSaveButton();

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dashboardPage.clickOnMenu();
		// clikc on delivery order
		dashboardPage.clickDeliveryOrderFeature();
		// click on order
		deliveryOrdersPage.clickOnOrder(orderNo);
		// click on dispatch
		deliveryOrdersPage.clickOnDispatchButton();
		// validating order number in warning message
		deliveryOrdersPage.validateMsg(orderNo);
		// click on ok button

		deliveryOrdersPage.clickOnOkBtn();
		// click on back icon
		deliveryOrdersPage.clickOnBackIcon();
		
		webDriverUtility
		.threadSleep(propertyFileUtility.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

		// click on menu
		dashboardPage.clickOnMenu();
		// click on inventory Adjustment
		dashboardPage.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);
		inventoryAdjustmentBillingScreen.addProductIntoCart(productname);

		// click on plus icon to increase quantity
		int i;
		for (i = 0; i <= 1; i++) {
			inventoryAdjustmentBillingScreen.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		String actualAddedStock = String.valueOf(i);

		// Apply header validation and click on Apply
		inventoryAdjustmentBillingScreen.applyHeaderValidation();
		inventoryAdjustmentBillingScreen.clickOnApplyicon();

		// click on Add batch icon
		inventoryAdjustmentBillingScreen.clickOnAddbatchicon();

		// BatchNo Header validation And Enterbatch No
		inventoryAdjustmentBillingScreen.batchNoHeaderHeaderValidation();
		inventoryAdjustmentBillingScreen.enterDataIntoBatchNoField("B" + webDriverUtility.randomString(2));

		// Lotsize Header validation and Enter lot size into text field
		inventoryAdjustmentBillingScreen.lotSizeHeaderHeaderValidation();
		inventoryAdjustmentBillingScreen.enterDataIntoLotSizeField(actualAddedStock);

		// click on save icon with validation
		inventoryAdjustmentBillingScreen.SaveBtnHeaderValidation();
		inventoryAdjustmentBillingScreen.clickOnSaveIconToAddStockToBatch();

		// click on proceed button
		inventoryAdjustmentBillingScreen.clickOnProceedButton();

		// validate the stock on hand
		String expectedValue = inventoryAdjustmentBillingScreen.getStonkOnHandTxt();

		// stock validation
		Assert.assertEquals(actualAddedStock, expectedValue);
		BaseTest.getLogger(VerifyBatchProductHomeDeliveryToInvoiceTest.class)
				.info(className + "-" + "Stock matched");

		// click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();

		// click on cancel button
		inventoryAdjustmentBillingScreen.clickOnCancelButton();

		// click on menu
		dashboardPage.clickOnMenu();
		// clikc on delivery order
		dashboardPage.clickDeliveryOrderFeature();
		// click on order
		deliveryOrdersPage.clickOnOrder(orderNo);

		// click on batch and serial icon
		deliveryOrdersPage.clickOnBatchAndSerialicon();

		// enter data into selected quantity field
		deliveryOrdersPage.enterDataIntoSelectedQuantityField(actualAddedStock);

		// save header validation and click on save icon
		deliveryOrdersPage.SaveBtnHeaderValidation();
		deliveryOrdersPage.clickOnSaveIconToAddStockToBatch();

		// click on save icon
		deliveryOrdersPage.clickOnSaveIconInBatchAndSerialPopup();

		// click on dispatch
		deliveryOrdersPage.clickOnDispatchButton();

		// click on delivey person dropdown
		deliveryOrdersPage.clickOnDeliveryPerson();

		// select delivery
		deliveryOrdersPage.enterDataAgentSearchiconField(agent);
		// click on searched agent
		deliveryOrdersPage.selectAgentFromList(agent);

		// select the agent
		deliveryOrdersPage.clickOnSaveBtn();

		// fetch invoice
		String invNo = deliveryOrdersPage.fetchInvoiceNumber();

		// click on add button
		deliveryOrdersPage.clickOnAddIcon();

		// click on sort
		invoiceBillingPage.clickOnSortingAndActionsIcon();
		// click on collect payment
		invoiceBillingPage.clickOnCollectPayment();
		// click on payment
		invoiceBillingPage.validateAndClickOnPayment(invNo, orderNo);

		// select payment mode
		invoiceBillingPage.selectPaymentMode("Cash");

		// click on cash and enter
		invoiceBillingPage.tapCustomKeyboardKey("enter");
		// click on next
		invoiceCompletedPage.clickNextInvoiceBTN();
		// fetch inv no
		String inv2 = invoiceCompletedPage.fetchInvoiceNumber();

		// Validating the inv no
		Assert.assertEquals(invNo, inv2);
		BaseTest.getLogger(VerifyBatchProductHomeDeliveryToInvoiceTest.class)
				.info(className + "-" + "Inv No matched");

		// click on next
		invoiceCompletedPage.clickNextInvoiceBTN();
		// Feedback
		invoiceCompletedPage.selectStars(2);
		invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
		invoiceCompletedPage.clickFeedbackSubmitBTN();

		// click on back on payment
		invoiceBillingPage.clickOnPaymentBackIcon();

		invoiceBillingPage.clickOnInvoiceBackIcon();

		invoiceListPage.clickOnInvoiceBackIcon();

		// click on menu
		dashboardPage.clickOnMenu();

		// signoutJB
		dashboardPage.signoutJbApp();
		}catch (Exception e) {
			BaseTest.getLogger(VerifyBatchProductHomeDeliveryToInvoiceTest.class)
					.error(className + "-" + "Test failed due to " + e.getMessage());
			throw e;
		}
		
	}
}
