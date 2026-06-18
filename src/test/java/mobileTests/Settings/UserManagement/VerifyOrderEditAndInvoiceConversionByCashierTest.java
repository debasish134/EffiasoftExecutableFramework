package mobileTests.Settings.UserManagement;

import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Settings.UserManagement.NewUserCreationPage;
import mobilePages.Settings.UserManagement.UsersListingPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyOrderEditAndInvoiceConversionByCashierTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage SignInPage;
	DashboardPage DashboardPage;
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility putil;
	ProductCreationPage productCreationPage;
	UsersListingPage usersListingPage;
	NewUserCreationPage newUserCreationPage;
	InvoiceCompletedPage newInvoiceCompletedPage;
	OrdersListPage newOrdersListPage;
	OrdersBillingPage newOrdersBillingPage;
	InvoiceBillingPage invoiceBillingPage;
	InvoiceListPage invoiceListPage;
	PurchaseBillingPage purchaseBillingPage;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));

		webDriverUtility = new WebDriverUtility();
		excelFileUtility = new ExcelFileUtility();
		SignInPage = new SignInPage();
		DashboardPage = new DashboardPage();
		productCreationPage = new ProductCreationPage();
		usersListingPage = new UsersListingPage();
		newUserCreationPage = new NewUserCreationPage();
		newInvoiceCompletedPage = new InvoiceCompletedPage();
		newOrdersListPage = new OrdersListPage();
		newOrdersBillingPage = new OrdersBillingPage();
		invoiceBillingPage = new InvoiceBillingPage();
		invoiceListPage = new InvoiceListPage();
		purchaseBillingPage = new PurchaseBillingPage();

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyOrderEditAndInvoiceConversionByCashiertest() throws Exception {
		try {
			// Clicking on Sing in
			SignInPage.clickOnSignInBtn();
			// clicking on menu
			DashboardPage.clickOnMenu();
			DashboardPage.ClickOrderFeature();
			newOrdersListPage.clickOnAddicon();
			newOrdersBillingPage.clickOnAddicon();
			int unitprice = webDriverUtility.random();
			String randomChracter = webDriverUtility.randomString(4);
			String productcode = unitprice + randomChracter.toString();
			String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
					+ randomChracter;
			// Calling newproductCreationAtInvoice method to create new product
			productCreationPage.newproductCreationAtInvoice(productname, productcode, unitprice);
			// click on Product search bar
			newOrdersBillingPage.clickOnProductSearchIcon();
			newOrdersBillingPage.enterDataProductSearchiconField(productcode);
			int i;
			for (i = 0; i <= 1; i++) {
				purchaseBillingPage.addProductIntoCart(productname, BaseTest.platform);
			}
			String purchaseQuantity = String.valueOf(i);

			// clicking on checkout Icon
			newOrdersBillingPage.clickOnProductCheckoutIcon();
			// clicking on Choose Customer
			newOrdersBillingPage.clickOnChooseCustomerIconInModifyScreen();
			// click on create new customer button
			invoiceBillingPage.clickOnNewCustomer();
			// Creating random customer
			invoiceBillingPage.randomCustomer();
			String[] customerData = invoiceBillingPage.randomCustomer();
			invoiceBillingPage.addNewRandomCustomer(customerData[0], customerData[1],BaseTest.platform);
			// click on back icon
			newOrdersBillingPage.clickOnOrderBackIcon();
			DashboardPage.clickOnMenu();
			DashboardPage.ClickOrderFeature();
			// click on order
			newOrdersListPage.clickOnSearchicon();
			newOrdersListPage.enterDataIntoSearchbarField(customerData[1]);
			// newOrdersListPage.
			newOrdersListPage.verifyOrderStatus(customerData[1], "Order Confirmed ");
			newOrdersListPage.clickOnOrderBackIcon();
			DashboardPage.clickOnMenu();
			// click on UserManagement Module
			DashboardPage.clickOnUserManagement();
			// click on add icon to add new user
			usersListingPage.clickOnAddIcon();
			// creating new user by calling NewUserCreationPage method
			String[] userData = newUserCreationPage.createNewUser("Restaurant Cashier");
			// clickong on Back button of user listing page
			usersListingPage.clickOnUserBackIcon();
			// clicking on menu
			DashboardPage.clickOnMenu();
			// clicking on logout button
			DashboardPage.signoutJbApp();
			// Passing Created User data as Username and Password in Sing In Page
			SignInPage.signInWithCreatedUser(userData[0], userData[1]);
			// clicking on sign in page
			SignInPage.clickOnSignInBtn();
			// click on menu
			DashboardPage.clickOnMenu();
			// click on order
			DashboardPage.ClickOrderFeature();
			// click on Recent Placed order
			newOrdersListPage.clickOnRecentPlaceOrder();
			newOrdersListPage.clickOnMoreOptions();
			newOrdersListPage.clickOnEditOrder();
			newOrdersBillingPage.clickOnProductSearchIcon();
			newOrdersBillingPage.enterDataProductSearchiconField(productcode);
			int j;
			for (j = 0; j <= 1; j++) {
				purchaseBillingPage.addProductIntoCart(productname, BaseTest.platform);
			}
			String purchaseNewQuantity = String.valueOf(j);
			// newOrdersBillingPage.clickOnProductCheckoutIcon();
			AssertJUnit.assertEquals(purchaseQuantity, purchaseNewQuantity);
			newOrdersBillingPage.clickOnNextOrder();
			newOrdersBillingPage.clickOnOrderBackIcon();
			DashboardPage.clickOnMenu();
			// clicking on logout button
			// singing with Manager Credentials
			SignInPage.signInWithCreatedUser(putil.getPropertyFileData("username", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("passwrd", IpathConstant.propertyFIlepath));
			SignInPage.clickOnSignInBtn();
			// click on menu
			DashboardPage.clickOnMenu();
			DashboardPage.ClickOrderFeature();
			// click on order
			newOrdersListPage.clickOnRecentPlaceOrder();
			// click on invoice button
			newOrdersListPage.clickOnOrderToInvoice();
			// select pyment mode
			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			// click on cash and enter
			invoiceBillingPage.clickOnNumberPadEnter();
			invoiceBillingPage.clickOnNextButton();
			// click on starts (rating)
			newOrdersBillingPage.selectStars(4);
			// Enter data into feedback field
			newOrdersBillingPage.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			newOrdersBillingPage.clickFeedbackSubmitBTN();
			// click on back icon
			newOrdersListPage.clickOnOrderBackIcon();
			DashboardPage.clickOnMenu();
			DashboardPage.signoutJbApp();

		} catch (Exception e) {
			BaseTest.getLogger(VerifyOrderEditAndInvoiceConversionByCashierTest.class)
					.error(className + "-" + "Test failed due to exception: ", e);
			throw e;
		}
	}
}
