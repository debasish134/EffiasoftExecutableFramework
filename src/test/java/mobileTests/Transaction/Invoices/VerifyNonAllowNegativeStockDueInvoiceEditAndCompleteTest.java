package mobileTests.Transaction.Invoices;

import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Estimations.EstimationBillingPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest extends BaseTest {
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
	InvoiceBillingPage invoiceBillingPage;
	InvoiceCompletedPage invoiceCompletedPage;
	InvoiceListPage invoiceListPage;
	EstimationBillingPage ebp;
	CustomerCreationPage ccp;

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
		purchaseCompletedPage = new PurchaseCompletedPage();
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
		invoiceCompletedPage = new InvoiceCompletedPage();
		invoiceListPage = new InvoiceListPage();
		invoiceBillingPage = new InvoiceBillingPage();
		ebp= new EstimationBillingPage();
		ccp= new CustomerCreationPage();
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest() throws Exception {
		try {
			//String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

			// click to signin button
			signInPage.clickOnSignInBtn();

			// click on menu button
			dashboardPage.clickOnMenu();

			// click on product feature
			dashboardPage.clickOnProductFeature(BaseTest.platformType);

			// Create product with mandatory details
			int unitprice = webDriverUtility.random();
			String randomChracter = webDriverUtility.randomString(3);
			String productcode = unitprice + randomChracter.toString();
			String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
					+ randomChracter;
			productCreationPage.createNonNegativeStockProductWithMandatoryDetails(productname, productcode, unitprice);

			// click on backicon in product preview screen
			//productcreationPage.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			productListPage.clickOnProductBackIcon();

			// click on invoices
			dashboardPage.clickOnInvoice();

			// click on search icon
			invoiceBillingPage.clickOnProductSearchIcon();

			// enter created product name
			invoiceBillingPage.enterDataProductSearchiconField(productname);

			// click on the product
			invoiceBillingPage.addProductIntoCart(productname, BaseTest.platformType);

			// click on ok button of the warning
			invoiceBillingPage.acceptWarningForStock();

			// click on back icon
			invoiceBillingPage.clickOnInvoiceBackIcon();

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
			String expectedValue = inventoryAdjustmentBillingScreen.fetchSOHNumber();

			// stock validation

			AssertJUnit.assertEquals(selectedStock, expectedValue);
			BaseTest.getLogger(VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest.class)
					.info(className + "-" + "Stock matched");

			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// click on cancel button
			inventoryAdjustmentBillingScreen.clickOnCancelButton();

			webDriverUtility.threadSleep(
					propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			// click on invoice
			dashboardPage.clickOnInvoice();
			// clicking on search icon
			invoiceBillingPage.clickOnProductSearchIcon();
			// sending the products
			invoiceBillingPage.enterDataProductSearchiconField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				// add to cart
				invoiceBillingPage.addProductIntoCart(productname,BaseTest.platformType);
			}
			int finalStock = i - j;
			String finalSt = String.valueOf(finalStock);
			// checkout
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout modify
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			
			ebp.clickOnAddNewCustomerBtn();
			String Customername=webDriverUtility.genearteRandomFirstname();
			String customerMobileNo =webDriverUtility.generateRandomMobileNumber();
			
			ccp.addNewCustomer(Customername, customerMobileNo);
			
			
			// enter customer
			//invoiceBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
			// select the customer
			//invoiceBillingPage.clickOnSearchedCustomer(customerMobileNo,BaseTest.platform);
			// select payment mode
			invoiceBillingPage.selectPaymentMode("On Account",BaseTest.platformType);
			// click on ok button
			invoiceBillingPage.clickOnOkButtonInPaymentmode();
			// fetch invoice number
			String invNo = invoiceCompletedPage.fetchInvoiceNumber(BaseTest.platformType);
			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();
			// click on back icon
			invoiceBillingPage.clickOnInvoiceBackIcon();
			// menu
			dashboardPage.clickOnMenu();
			dashboardPage.swipe("down", DriverManager.getMobileDriver());
			// invoices
			dashboardPage.clickOnInvoiceFeature();
			// click on invoice search
			invoiceListPage.clickOnSearchIcon();
			// enyter inv no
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
			//invoiceBillingPage.tapCustomKeyboardKey("enter");
			invoiceBillingPage.clickOnNumberPadEnter();
			// validation of joining bonus
			// invoiceBillingPage.joiningBonus(String.valueOf(unitprice*j));
			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();
			// Feedback
			invoiceCompletedPage.selectStars(2);
			invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
			invoiceCompletedPage.clickOnDoneButton();
			invoiceCompletedPage.clickFeedbackSubmitBTN();
			// click on back icon
			invoiceListPage.clickOnInvoiceBackIcon();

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
		} catch (Exception e) {
			BaseTest.getLogger(VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest.class).error(
					className + "-" + "verifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest failed due to ", e);
			throw e;
		}

	}

}