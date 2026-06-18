package mobileTests.Master.Loyalty;

import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyLoyaltyTypeCustomerInvoiceAndAmountTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();


	// Global variables shared between both tests
	String customerMobile;
	String productName;
	String productCode;
	int unitPrice;
	String walletBalance;
	String salesTxt;

	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	CustomerListPage customerListPage;
	CustomerCreationPage customerCreationPage;
	InvoiceBillingPage invoiceBillingPage;
	InvoiceCompletedPage invoiceCompletedPage;
	InvoiceListPage invoiceListPage;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		propertyFileUtility = new PropertyFileUtility();
		//androidDriver.activateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		webDriverUtility = new WebDriverUtility();
		excelFileUtility = new ExcelFileUtility();
		signInPage = new SignInPage();
		dashboardPage = new DashboardPage();
		productCreationPage = new ProductCreationPage();
		productListPage = new ProductListPage();
		customerListPage = new CustomerListPage();
		customerCreationPage = new CustomerCreationPage();
		invoiceCompletedPage = new InvoiceCompletedPage();
		invoiceListPage = new InvoiceListPage();
		invoiceBillingPage = new InvoiceBillingPage();
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyLoyaltyTypeCustomerInvoiceAndAmountTest(String platform) throws Exception {
		if(platform.equalsIgnoreCase("android"))
			
		try {
			signInPage.clickOnSignInBtn();
			dashboardPage.clickOnMenu();
			dashboardPage.clickOnProductFeature(BaseTest.platform);

			// Product generation
			unitPrice = webDriverUtility.random() * 10;
			String randomChars = webDriverUtility.randomString(3);
			productCode = unitPrice + randomChars;
			productName = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChars;

			productCreationPage.newproductCreationWithMandatoryDetails(productName, productCode,"Default", unitPrice);
			//productcreationPage.clickOnBackIconInProductPreview();
			productListPage.clickOnProductBackIcon();

			dashboardPage.clickOnMenu();
			dashboardPage.clickOnCustomerFeature();
			customerListPage.clickOnCustomerAddIcon();

			String custName = webDriverUtility.genearteRandomFirstname();
			customerCreationPage.CustomerFirstnameHeaderValidation(BaseTest.platform);
			customerCreationPage.enterDataIntoCustomerFirstnameField(custName);
			customerCreationPage.clickOnReturnButton();
			customerCreationPage.clickOnReturnButton();			
			customerMobile = WebDriverUtility.generateRandomMobileNumber();
			customerCreationPage.enterDataIntoCustomerMobileNoField(customerMobile);
			customerCreationPage.clickSaveIcon();

			customerListPage.clickOnCustomerSearchIcon();
			customerListPage.enterDataIntoSearchBarField(customerMobile);
			customerListPage.clickOnSearchedCustomer(customerMobile,BaseTest.platform);
			
			 salesTxt = customerListPage.fetchCustomerSaleAmnt();

			//salesTxt = customerListPage.salesTxt();
			customerListPage.clickOnCustomerBackIcon();
			customerListPage.clickOnCustomerBackIcon();

			// Create invoice
			dashboardPage.clickOnInvoice();
			invoiceBillingPage.clickOnProductSearchIcon();
			invoiceBillingPage.enterDataProductSearchiconField(productCode);

			int i;
			for (i = 0; i < 3; i++) {
				invoiceBillingPage.addProductIntoCart(productName,BaseTest.platform);
			}
			invoiceBillingPage.clickOnProductCheckoutIcon();
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			invoiceBillingPage.enterDataIntocustomerSearchBarField(customerMobile);
			invoiceBillingPage.clickOnSearchedCustomer(customerMobile,BaseTest.platform);
			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			//invoiceBillingPage.tapCustomKeyboardKey("enter");
			//invoiceBillingPage.joiningBonus(String.valueOf(unitPrice * i));
			invoiceBillingPage.clickOnNumberPadEnter();

			invoiceCompletedPage.clickNextInvoiceBTN();
			invoiceCompletedPage.selectStars(2);
			invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
			invoiceCompletedPage.clickOnDoneButton();
			invoiceCompletedPage.clickFeedbackSubmitBTN();
			invoiceBillingPage.clickOnInvoiceBackIcon();

			webDriverUtility.threadSleep(
					propertyFileUtility.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			dashboardPage.clickOnMenu();

			double invoiceAmount = i * unitPrice;
			String expectedLoyaltyPoints = customerListPage.loyaltyPointsCalculation(invoiceAmount, salesTxt);
			System.out.println("expected loyalty points " +expectedLoyaltyPoints);


			dashboardPage.clickOnCustomerFeature();
			customerListPage.clickOnCustomerSearchIcon();
			customerListPage.enterDataIntoSearchBarField(customerMobile);
			customerListPage.clickOnSearchedCustomer(customerMobile,BaseTest.platform);
			walletBalance = customerListPage.walletBalance(BaseTest.platform);
			
			System.out.println("wallet balance is " +walletBalance);

			AssertJUnit.assertEquals(expectedLoyaltyPoints, walletBalance);
			getLogger(getClass()).info(className + "-" + "Fetched and compared the wallet balance with loyalty points");

			customerListPage.clickOnCustomerBackIcon();
			customerListPage.clickOnCustomerBackIcon();
			dashboardPage.clickOnMenu();
			dashboardPage.signoutJbApp();

			webDriverUtility
					.threadSleep(propertyFileUtility.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

		} catch (Exception e) {
			getErrorLogger().error(className + "-" + " Error in verifyProductCustomerDiscountDueInvoiceStockValidationTest", e);
			throw e; 
		}
	}

	@Test(dependsOnMethods = "verifyLoyaltyTypeCustomerInvoiceAndAmountTest")
	public void verifyLoyaltyPointRedemptionPaymentTest() throws Exception {
		try {
			// Sign in and navigate to product creation
			signInPage.clickOnSignInBtn();

			// Reuse existing customer and product

			// Start invoice
			dashboardPage.clickOnInvoice();
			invoiceBillingPage.clickOnProductSearchIcon();
			invoiceBillingPage.enterDataProductSearchiconField(productCode);
			int i;
			for (i = 0; i < 3; i++) {
				invoiceBillingPage.addProductIntoCart(productName,BaseTest.platform);
			}

			invoiceBillingPage.clickOnProductCheckoutIcon();
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			invoiceBillingPage.enterDataIntocustomerSearchBarField(customerMobile);
			invoiceBillingPage.clickOnSearchedCustomer(customerMobile,BaseTest.platform);

			// Redeem points
			invoiceBillingPage.selectPaymentMode("Redeem",BaseTest.platform);
			String redeemableAmount = invoiceBillingPage.redeemableAmount();
			AssertJUnit.assertEquals(walletBalance, redeemableAmount);

			invoiceBillingPage.enterAmountInRedeem(redeemableAmount);
			invoiceBillingPage.clickOnNumberPadEnter();

			// Validate calculations
			float totalDue = invoiceBillingPage.totalDue();
			float paid = invoiceBillingPage.paid();
			float balanceDue = invoiceBillingPage.balanceDue();

			AssertJUnit.assertEquals(paid, Float.parseFloat(redeemableAmount));
			AssertJUnit.assertEquals(balanceDue, totalDue - paid);

			// Complete with cash
			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			invoiceBillingPage.clickOnNumberPadEnter();

			invoiceCompletedPage.clickNextInvoiceBTN();
			invoiceCompletedPage.selectStars(2);
			invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
			invoiceCompletedPage.clickOnDoneButton();
			invoiceCompletedPage.clickFeedbackSubmitBTN();
			invoiceBillingPage.clickOnInvoiceBackIcon();

			webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on menu
			dashboardPage.clickOnMenu();

			dashboardPage.clickOnCustomerFeature();
			customerListPage.clickOnCustomerSearchIcon();
			customerListPage.enterDataIntoSearchBarField(customerMobile);
			customerListPage.clickOnSearchedCustomer(customerMobile,BaseTest.platform);
			double invoiceAmount = balanceDue;
			String expectedLoyaltyPoints = customerListPage.loyaltyPointsCalculation(invoiceAmount, "null");

			String walletBalanceAfter = customerListPage.walletBalance(BaseTest.platform);
			AssertJUnit.assertEquals(walletBalanceAfter, expectedLoyaltyPoints);

			getLogger(getClass()).info(className + "-" + "Verified wallet balance after redemption");

			customerListPage.clickOnCustomerBackIcon();
			customerListPage.clickOnCustomerBackIcon();

			// Sign out
			dashboardPage.clickOnMenu();
			dashboardPage.signoutJbApp();
			webDriverUtility
					.threadSleep(propertyFileUtility.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
		} catch (Exception e) {
			getErrorLogger().error("Error in verifyLoyaltyPointRedemptionPaymentTest", e);
			throw e;
		}
	}
}
