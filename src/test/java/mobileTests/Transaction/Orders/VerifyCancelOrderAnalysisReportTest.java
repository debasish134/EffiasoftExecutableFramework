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

public class VerifyCancelOrderAnalysisReportTest extends BaseTest {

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

			// creating 2nd product
			int unitprice2 = webDriverUtility.random();
			String randomChracter2 = webDriverUtility.randomString(2);
			String productcode2 = unitprice2 + randomChracter2.toString();
			String productname2 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
					+ randomChracter2;

			productCreationPage.clickProductAddIcon();
			productCreationPage.newproductCreationAtInvoice(productname2, productcode2, unitprice2);
			// clicking back button on Product preview page
			productCreationPage.clickOnBackIconInProductPreview();
			// click Back button on Product list page
			productListPage.clickOnProductBackIcon();

			// click on orders
			dashboardPage.clickOnOrder();
			// search product
			ordersBillingPage.clickOnProductSearchIcon();
			// enter the product 1 into search bar
			ordersBillingPage.enterDataProductSearchiconField(productcode);
			// add product first into cart
			ordersBillingPage.addProductIntoCart(productname);
			// search product 2nd
			ordersBillingPage.enterMultipleProductSearchiconField(productcode2);
			ordersBillingPage.addProductIntoCart(productname2);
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
			// click on more option in order page
			ordersBillingPage.clickOnMoreOption();
			// click on cancel oder
			ordersBillingPage.clickOncancelOrder();
			// click on remark fiels
			ordersBillingPage.clickOnRemark();
			// enter remark
			ordersBillingPage.enterDataIntoRemarkField("Order cancelled successfully");
			// click on back icon
			ordersBillingPage.clickOnOkButtonOnRemarkPopUp();
			// click on back button
			ordersListPage.clickOnOrderBackIcon();
			// click on menu
			dashboardPage.clickOnMenu();
			// click on Cancel Order Analysi sReport Feature
			dashboardPage.ClickOnCancelOrderAnalysisReport();
			// validating cancel order with product one
			cancelOrderAnalaysisReport.VerifyCancelOrderDetailsAnalaysisReportListingPage(productcode, productname);
			// validating cancel order with product two
			cancelOrderAnalaysisReport.VerifyCancelOrderDetailsAnalaysisReportListingPage(productcode2, productname2);
			// click on back icon
			cancelOrderAnalaysisReport.ClickOnBackIcon();
			// click on menu
			dashboardPage.clickOnMenu();
			dashboardPage.signoutJbApp();
		}
		catch (Exception e) {
			BaseTest.getLogger(VerifyCancelOrderAnalysisReportTest.class)
					.error(className + "-" + "Test failed due to exception: ", e);
			throw e;
		}

	}
}