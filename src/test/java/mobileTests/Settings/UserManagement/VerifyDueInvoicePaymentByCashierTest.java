package mobileTests.Settings.UserManagement;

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
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyDueInvoicePaymentByCashierTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage SignInPage;
	DashboardPage DashboardPage;
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility putil;
	InvoiceListPage invoiceListPage;
	InvoiceBillingPage invoiceBillingPage;
	ProductCreationPage productCreationPage;
	UsersListingPage usersListingPage;
	NewUserCreationPage newUserCreationPage;
	InvoiceCompletedPage newInvoiceCompletedPage;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		webDriverUtility = new WebDriverUtility();
		excelFileUtility = new ExcelFileUtility();
		SignInPage = new SignInPage();
		DashboardPage = new DashboardPage();
		invoiceListPage = new InvoiceListPage();
		invoiceBillingPage = new InvoiceBillingPage();
		productCreationPage = new ProductCreationPage();
		usersListingPage = new UsersListingPage();
		newUserCreationPage = new NewUserCreationPage();
		newInvoiceCompletedPage = new InvoiceCompletedPage();

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifydueinvoicepaymentbycashiertest() throws Exception {
		try {
			// Clicking on Sing in
			SignInPage.clickOnSignInBtn();
			// clicking on menu
			DashboardPage.clickOnMenu();
			// clicking on Invoices feature
			DashboardPage.clickOnInvoiceFeature();
			// clicking on add icon in Invoice Listing page
			invoiceListPage.clickOnAddIcon();
			// clicking on add icon in Invoice Billing page
			invoiceBillingPage.clickonRuntimeCustomerAddBtn();;
			// Crating new product
			int unitprice = webDriverUtility.random();
			String randomChracter = webDriverUtility.randomString(4);
			String productcode = unitprice + randomChracter.toString();
			String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
					+ randomChracter;
			// Calling newproductCreationAtInvoice method to create new product
			productCreationPage.newproductCreationAtInvoice(productname, productcode, unitprice);
			// clicking on checkout Icon
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// Clicking in Check out icon in product modify screen
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			// click on create new customer button
			invoiceBillingPage.clickOnNewCustomer();
			// Creating random customer
			invoiceBillingPage.randomCustomer();
			String[] customerData = invoiceBillingPage.randomCustomer();
			invoiceBillingPage.addNewRandomCustomer(customerData[0], customerData[1], BaseTest.platform);
			// Selecting on account payment mode
			invoiceBillingPage.selectPaymentMode("On Account",BaseTest.platform);
			// clicking on okay button after doing payment
			invoiceBillingPage.clickOnOkButton();
			String invNo = newInvoiceCompletedPage.fetchInvoiceNumber(BaseTest.platform);
			System.out.println("invoice number is " + invNo);

			// click on back button of Invoicecompleted page
			invoiceBillingPage.clickOninvoiceCompletedBckBtn();
			// clicking on back button of invoiceListPage
			invoiceListPage.clickOnInvoiceBackIcon();
			// clicking on menu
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
			DashboardPage.clickOnMenu();
			DashboardPage.clickOnInvoiceFeature();
			// click on search Icon
			invoiceListPage.clickOnSearchIcon();
			// Enter Invoiuce Number into Searchfield
			invoiceListPage.enterDataIntoSearchbarField(invNo);
			// verify invoice is due
			// invoiceListPage.fetchAndValidateStatus("Due");
			// click on inv
			invoiceListPage.clickOnSearchedInvoice(invNo);
			// click on edit
			invoiceListPage.clickOnEditIcon();
			// checkout
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout modify
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			// select payment mode
			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			// click on cash and enter
			invoiceBillingPage.clickOnNumberPadEnter();
			// clicking on back button of Invoice Completed page
			invoiceBillingPage.clickOninvoiceCompletedBckBtn();
			// clicking on back button of invoiceListPage
			invoiceListPage.clickOnInvoiceBackIcon();
			// clicking on menu
			DashboardPage.clickOnMenu();
			// clicking on logout button
			DashboardPage.signoutJbApp();
			// singing with Manager Credentials
			SignInPage.signInWithCreatedUser(putil.getPropertyFileData("username", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("passwrd", IpathConstant.propertyFIlepath));
			SignInPage.clickOnSignInBtn();
			// click on menu
			DashboardPage.clickOnMenu();
			// click on invoices feature
			DashboardPage.clickOnInvoiceFeature();
			// click on search Icon
			invoiceListPage.clickOnSearchIcon();
			// Enter Invoice Number into Searchfield
			invoiceListPage.enterDataIntoSearchbarField(invNo);
			// fetch status and validate
			invoiceListPage.fetchAndValidateStatus("Paid");
			// clicking on Back button of user listing page
			usersListingPage.clickOnUserBackIcon();
			// click on menu
			DashboardPage.clickOnMenu();
			// clicking on logout button
			DashboardPage.signoutJbApp();
		}

		catch (Exception e) {
			BaseTest.getLogger(VerifyDueInvoicePaymentByCashierTest.class)
					.error(className + "-" + "Test failed due to exception: ", e);
			throw e;
		}
	}
}