package mobileTests.Transaction.Returns;

import org.testng.AssertJUnit;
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
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.SalesReturns.SalesReturnBillingPage;
import mobilePages.Transaction.SalesReturns.SalesReturnsListPage;
import mobilePages.Transaction.SalesReturns.SelectInvoicePage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyExchangeLimitRuntimeCustomerStockTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	InvoiceBillingPage invoiceBillingPage;
	InvoiceCompletedPage invoiceCompletedPage;
	InvoiceListPage invoiceListPage;
	InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;
	SalesReturnsListPage salesReturnsListPage;
	SalesReturnBillingPage salesReturnBillingPage;
	SelectInvoicePage selectInvoicePage;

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
		invoiceCompletedPage = new InvoiceCompletedPage();
		invoiceListPage = new InvoiceListPage();
		invoiceBillingPage = new InvoiceBillingPage();
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
		salesReturnsListPage = new SalesReturnsListPage();
		salesReturnBillingPage = new SalesReturnBillingPage();
		selectInvoicePage = new SelectInvoicePage();

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyExchangeLimitRuntimeCustomerStockTest() throws Exception {
		try {
			// Click to sign-in button
			signInPage.clickOnSignInBtn();

			// Click on menu button
			dashboardPage.clickOnMenu();

			// Click on product feature
			dashboardPage.clickOnProductFeature(BaseTest.platform);

			// Create product with mandatory details
			int unitprice = webDriverUtility.random();
			String randomChracter = webDriverUtility.randomString(3);
			String productcode = unitprice + randomChracter.toString();
			String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
					+ randomChracter;
			productCreationPage.newproductCreationWithMandatoryDetails(productname, productcode, "Default",unitprice);

			// click on backicon in product preview screen
			//productcreationPage.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			productListPage.clickOnProductBackIcon();

			// click on invoice
			dashboardPage.clickOnInvoice();
			// clicking on search icon
			invoiceBillingPage.clickOnProductSearchIcon();
			// sending the products
			invoiceBillingPage.enterDataProductSearchiconField(productcode);

			int j;
			for (j = 0; j < 2; j++) {
				// add to cart
				invoiceBillingPage.addProductIntoCart(productname, BaseTest.platform);
				}

			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout modify
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			// skip
			invoiceBillingPage.clickOnSkipStepIcon();
			// select payment mode
			invoiceBillingPage.selectPaymentMode("Cash", BaseTest.platform);
			// click on cash and enter
			//invoiceBillingPage.tapCustomKeyboardKey("enter");
			invoiceBillingPage.clickOnNumberPadEnter();
			//invoiceBillingPage.joiningBonus(String.valueOf(unitprice * j));
			// fetch invoice number
			String invNo = invoiceCompletedPage.fetchInvoiceNumber(BaseTest.platform);

			// String grandTotalInInv =
			// invoiceCompletedPage.fetchInvoicePriceInInformationPopup();

			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();
			// Feedback
			invoiceCompletedPage.selectStars(2);
			invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
			invoiceCompletedPage.clickOnDoneButton();
			invoiceCompletedPage.clickFeedbackSubmitBTN();
			// click on back icon
			invoiceBillingPage.clickOnInvoiceBackIcon();

			webDriverUtility.threadSleep(
					propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			// click on menu button
			dashboardPage.clickOnMenu();

			// click on inventory Adjustment
			dashboardPage.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
			inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);

			// get stock
			String soH = inventoryAdjustmentBillingScreen.fetchSOHNumber();

			AssertJUnit.assertEquals(soH, "-" + String.valueOf(j));
			BaseTest.getLogger(VerifyExchangeLimitRuntimeCustomerStockTest.class)
					.info(className + "-" + "Stock matched");
			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// menu
			dashboardPage.clickOnMenu();

			// click on sales return
			dashboardPage.ClickSalesReturnsfeature();

			// click on add
			salesReturnsListPage.clickOnSalesReturnsAddIcon();
			// search the invoice
			selectInvoicePage.clickOnSearchIcon(BaseTest.platform);
			// String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data",
			// 1, 5);
			selectInvoicePage.enterDataIntoSearchbarField(invNo);
			selectInvoicePage.clickOnSearchedInvoice(invNo, BaseTest.platform);
			// sip.clickOnRecentCreatedInvoice();

			// addd product into cart
			salesReturnBillingPage.clickOnSalesReturnProductSearchIcon();

			salesReturnBillingPage.enterDataProductSearchiconField(productcode);
			int k;
			for (k = 0; k <= 1; k++) {
				salesReturnBillingPage.addProductIntoCart(productname, BaseTest.platform);
			}

			int retnAmnt = unitprice * k;//600
			String SalesReturnAmount = String.valueOf(retnAmnt);

			String ExpectedreturnAmnt = salesReturnBillingPage.fetchSalesReturnInvoicePrice(BaseTest.platform);

			AssertJUnit.assertEquals(SalesReturnAmount, ExpectedreturnAmnt);
			BaseTest.getLogger(VerifyExchangeLimitRuntimeCustomerStockTest.class)
					.info(className + "-" + "Product price and Sales invoice returns price matching");

			// Click on Checkout Btn
			salesReturnBillingPage.clickOnProductCheckoutIcon();

			// click on refund button after validation
			salesReturnBillingPage.exchangeHeaderValidation(BaseTest.platform);
			salesReturnBillingPage.clickOnExchangeBTNicon();

			// fetch exchange limit from the exchange amount popup
			String exchangeLimit = salesReturnBillingPage.fetchExchangeLimitInExchangeAmountPopup(BaseTest.platform);

			// Exhange limit validation
			AssertJUnit.assertEquals(exchangeLimit, SalesReturnAmount);

			// click on ok button
			salesReturnBillingPage.clickOnInformationPopupOkBTN();

			// Add product into cart
			invoiceBillingPage.clickOnProductSearchIcon();
			invoiceBillingPage.enterDataProductSearchiconField(productcode);

			int l;
			for (l = 0; l < 1; l++) {
				invoiceBillingPage.addProductIntoCart(productname, BaseTest.platform);
			}

			invoiceBillingPage.clickOnProductCheckoutIcon();

			// validate and click on ok btn
			invoiceBillingPage.clickOnOkAfterWarningOfExchangeLimit(BaseTest.platform);
			
			invoiceBillingPage.clickOnProductSearchIcon();
			invoiceBillingPage.enterDataProductSearchiconField(productcode);

			int m;
			for (m = 0; m < 2; m++) {
				invoiceBillingPage.addProductIntoCart(productname,BaseTest.platform);
			}

			// checkout
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout in modify screen
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			// skipping the customer
			//invoiceBillingPage.clickOnSkipStepIcon();
			// click add customer in payment screen
			//invoiceCompletedPage.clickAddCustomer();
			// cerate new customer
			invoiceBillingPage.clickOnNewCustomer();

			// generating customer data
			String[] customerData = invoiceBillingPage.randomCustomer();
			invoiceBillingPage.addNewRandomCustomer(customerData[0], customerData[1], BaseTest.platform);
			// validating the price changes
			float expectedTotal = invoiceCompletedPage.fetchGrandTotal(BaseTest.platform);

			AssertJUnit.assertEquals(String.valueOf(expectedTotal), String.valueOf((((l + m) * unitprice) - retnAmnt+0.0)));
			BaseTest.getLogger(VerifyExchangeLimitRuntimeCustomerStockTest.class)
					.info(className + "-" + "Grand total matched after the exchange");

			// select payment mode
			invoiceBillingPage.selectPaymentMode("Cash", BaseTest.platform);
			// click on cash and enter
			invoiceBillingPage.clickOnNumberPadEnter();
			//invoiceBillingPage.joiningBonus(String.valueOf(unitprice * (l + m)));
			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();

			// Feedback
			invoiceCompletedPage.selectStars(2);
			invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
			invoiceCompletedPage.clickOnDoneButton();
			invoiceCompletedPage.clickFeedbackSubmitBTN();

			// back in sales list
			for(int s=0; s<=1; s++)
			{
			salesReturnsListPage.clickOnSalesReturnsBackIcon();
			}


			webDriverUtility.threadSleep(
					propertyFileUtility.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on menu button
			dashboardPage.clickOnMenu();

			// click on inventory Adjustment
			dashboardPage.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
			inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);

			// get stock
			String soH2 = inventoryAdjustmentBillingScreen.fetchSOHNumber();

			AssertJUnit.assertEquals(soH2, "-" + String.valueOf(l + m));
			BaseTest.getLogger(VerifyExchangeLimitRuntimeCustomerStockTest.class)
					.info(className + "-" + "Stock matched");
			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// click on menu
			dashboardPage.clickOnMenu();

			// signoutJB
			dashboardPage.signoutJbApp();
		}
			
		 
			catch (Exception e) {
			BaseTest.getLogger(VerifyExchangeLimitRuntimeCustomerStockTest.class).error(className + "-", e);
			throw e;
			}

}
}
