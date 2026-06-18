package mobileTests.Transaction.Invoices;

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
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyProductCustomerDiscountDueInvoiceStockValidationTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	CustomerListPage customerListPage;
	CustomerCreationPage customerCreationPage;
	InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;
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
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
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
	public void verifyProductCustomerDiscountDueInvoiceStockValidationTest() throws Exception {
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
		productCreationPage.newproductCreationWithMandatoryDetails(productname, productcode,"Default", unitprice);

		// click on backicon in product preview screen
		productCreationPage.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		productListPage.clickOnProductBackIcon();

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
			inventoryAdjustmentBillingScreen.addProductIntoCart(productname,BaseTest.platformType);
		}
		String selectedStock = String.valueOf(i);
		inventoryAdjustmentBillingScreen.clickOnReturnButtonOnKeypad();

		// click on proceed button
		inventoryAdjustmentBillingScreen.clickOnProceedButton();

		// validate the stock on hand
		String expectedValue = inventoryAdjustmentBillingScreen.getStonkOnHandTxt();

		// stock validation
		AssertJUnit.assertEquals(selectedStock, expectedValue);
		BaseTest.getLogger(VerifyProductCustomerDiscountDueInvoiceStockValidationTest.class)
				.info(className + "-" + "Stock matched");

		// click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();

		// click on cancel button
		inventoryAdjustmentBillingScreen.clickOnCancelButton();
		
		webDriverUtility
		.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));


		// click on menu button
		dashboardPage.clickOnMenu();
		// click on cutomer feature
		dashboardPage.clickOnCustomerFeature();
		// click on add button
		customerListPage.clickOnCustomerAddIcon();
		// creating new customer
		String custName = webDriverUtility.genearteRandomFirstname();
		customerCreationPage.enterDataIntoCustomerFirstnameField(custName);

		customerCreationPage.CustomerFirstnameHeaderValidation(BaseTest.platform);

		String custNum = WebDriverUtility.generateRandomMobileNumber();
		customerCreationPage.clickOnReturnButton();
		customerCreationPage.clickOnReturnButton();

		webDriverUtility.scrollByText("Mobile No",DriverManager.getMobileDriver() , BaseTest.platform);
		// create new number for customer
		customerCreationPage.enterDataIntoCustomerMobileNoField(custNum);
		// click on save
		customerCreationPage.clickSaveIcon();
		// search the created customer
		customerListPage.clickOnCustomerSearchIcon();;

		// enter data in customer search field
		customerListPage.enterDataIntoSearchBarField(custNum);

		// click on the customer
		customerListPage.clickOnFirstCustomer(custNum, BaseTest.platform);

		// click on sale icon
		customerListPage.clickOnSaleIcon();

		// click on add icon
		customerListPage.clickOnCustomerAddIcon();

		// click on product
		customerListPage.clickOnProductsDropdown();
		customerListPage.enterProductName(productname);
		customerListPage.clickOnAvailableData(productname,BaseTest.platform);

		// click on discount
		customerListPage.clickOnDiscountsDropdown();
		String discountRule = "30% Discount";
		customerListPage.enterProductName(discountRule);
		customerListPage.selectDiscountDropdownoption(discountRule, BaseTest.platform);

		// click on save
		customerListPage.saveDiscount();

		// click on back button

		customerListPage.backButton();
		customerListPage.backButton();
		customerListPage.backButton();

		// click on invoices
		dashboardPage.clickOnInvoice();
		// clicking on search icon
		invoiceBillingPage.clickOnProductSearchIcon();
		// sending the products
		invoiceBillingPage.enterDataProductSearchiconField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			// add to cart
			invoiceBillingPage.addProductIntoCart(productname, BaseTest.platform);
		}
		int finalStock = i - j;
		String finalSt = String.valueOf(finalStock);
		// checkout
		invoiceBillingPage.clickOnProductCheckoutIcon();
		// checkout modify
		invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
		// enter customer
		invoiceBillingPage.enterDataIntocustomerSearchBarField(custNum);
		// select the customer
		invoiceBillingPage.clickOnSearchedCustomer(custNum, BaseTest.platform);

		// calculate grand total
		float expectedInvAmount = invoiceBillingPage.fetchGrandTotal(BaseTest.platform);
		String trmExpectedInvAmount = String.valueOf(expectedInvAmount).replaceAll("[^0-9.]", "");
		Double actualInvAmt = invoiceBillingPage.calculateDiscountedPrice(discountRule, unitprice, j);
		String actualInvAmount = String.valueOf(actualInvAmt);
		String trmActualAmount = actualInvAmount.replaceAll("[^0-9.]", "");

		double expectedAmt = Math.round(Double.parseDouble(trmExpectedInvAmount) * 100.0) / 100.0;
		double actualAmt = Math.round(Double.parseDouble(trmActualAmount) * 100.0) / 100.0;

		AssertJUnit.assertEquals(actualAmt, expectedAmt);

		BaseTest.getLogger(VerifyProductCustomerDiscountDueInvoiceStockValidationTest.class)
				.info(className + " - Grand Total Matched: Expected = " + expectedAmt + ", Actual = " + actualAmt);

		// select payment mode
		invoiceBillingPage.selectPaymentMode("On Account", BaseTest.platform);
		// click on ok button
		invoiceBillingPage.clickOnOkButtonInPaymentmode();

		// click on next
		invoiceCompletedPage.clickNextInvoiceBTN();
		// click on back icon
		invoiceBillingPage.clickOnInvoiceBackIcon();
		
		webDriverUtility
		.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));


		// menu
		dashboardPage.clickOnMenu();

		// inventory adjustments
		dashboardPage.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);

		// get stock
		String soH = inventoryAdjustmentBillingScreen.getSOH();
		// stock validation
		AssertJUnit.assertEquals(soH, finalSt);
		BaseTest.getLogger(VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest.class)
				.info(className + "-" + "Stock matched");

		// click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();

		// click on menu
		dashboardPage.clickOnMenu();

		// signoutJB
		dashboardPage.signoutJbApp();
		
		}catch (Exception e) {
			BaseTest.getLogger(VerifyProductCustomerDiscountDueInvoiceStockValidationTest.class)
					.error(className + " - Test failed due to: " , e);
			throw e;
		}

	}

}
