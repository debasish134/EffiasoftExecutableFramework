package mobileTests.Transaction.Orders;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Reports.CancelOrderAnalysisReport.CancelOrderAnalaysisReportListingPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyUpdatedPriceInDueInvoiceAfterOrderRecallTest extends BaseTest {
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
	CancelOrderAnalaysisReportListingPage cancelOrderAnalaysisReport;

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
		cancelOrderAnalaysisReport = new CancelOrderAnalaysisReportListingPage();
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
			// creating 1st product
			productCreationPage.clickProductAddIcon();
			productCreationPage.newproductCreationAtInvoice(productname, productcode, unitprice);
			productCreationPage.clickOnBackIconInProductPreview();
			productListPage.clickOnProductBackIcon();
			// click on orders
			dashboardPage.clickOnOrder();
			// search product
			ordersBillingPage.clickOnProductSearchIcon();
			// enter the product into search bar
			ordersBillingPage.enterDataProductSearchiconField(productcode);
			// add product into cart
			ordersBillingPage.addProductIntoCart(productname);
			ordersBillingPage.clickOnProductCheckoutIcon();
			ordersBillingPage.clickOnHomeDelivery();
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

		}

		catch (Exception e) {
			BaseTest.getLogger(VerifyUpdatedPriceInDueInvoiceAfterOrderRecallTest.class)
					.error(className + "-" + "Test failed due to exception: ", e);
			throw e;
		}

	}

}