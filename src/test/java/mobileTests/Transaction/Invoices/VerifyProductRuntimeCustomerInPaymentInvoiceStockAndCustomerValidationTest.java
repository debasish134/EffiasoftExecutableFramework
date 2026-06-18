package mobileTests.Transaction.Invoices;

import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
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

public class VerifyProductRuntimeCustomerInPaymentInvoiceStockAndCustomerValidationTest extends BaseTest {
	
	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	PurchaseCompletedPage purchaseCompletedPage;
	InvoiceBillingPage invoiceBillingPage;
	InvoiceCompletedPage invoiceCompletedPage;
	InvoiceListPage invoiceListPage;
	InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;


	@Parameters("platformType")
	@BeforeMethod
	public void before(String platformType) {
		if(platformType.equals("android"))
		{
			
		
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		propertyFileUtility = new PropertyFileUtility();
		androidDriver.activateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		webDriverUtility = new WebDriverUtility();
		excelFileUtility = new ExcelFileUtility();
		signInPage = new SignInPage();
		dashboardPage = new DashboardPage();
		productCreationPage = new ProductCreationPage();
		productListPage = new ProductListPage();
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
		invoiceBillingPage = new InvoiceBillingPage();
		invoiceCompletedPage = new InvoiceCompletedPage();
		invoiceListPage = new InvoiceListPage();
		
		}
		else
			if(platformType.equals("ios"))
			{
		{
			IOSDriver iosDriver = (IOSDriver) DriverManager.getMobileDriver();
			propertyFileUtility = new PropertyFileUtility();

			iosDriver.activateApp(propertyFileUtility.getPropertyFileData("iOSBundleId", IpathConstant.propertyFIlepath));

			webDriverUtility = new WebDriverUtility();
			excelFileUtility = new ExcelFileUtility();
			signInPage = new SignInPage();
			dashboardPage = new DashboardPage();
			productCreationPage = new ProductCreationPage();
			productListPage = new ProductListPage();
			inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
			invoiceBillingPage = new InvoiceBillingPage();
			invoiceCompletedPage = new InvoiceCompletedPage();
			invoiceListPage = new InvoiceListPage();
			
		}
			}
	}

	


	
	
	@Parameters("platformType")
	@Test
	public void verifyProductRuntimeCustomerInPaymentInvoiceStockAndCustomerValidationTest(String platformType) throws Exception {
		
		if(platformType.equals("android"))
		{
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
			productCreationPage.newproductCreationWithMandatoryDetails(productname, productcode, "Default",unitprice);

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
			for (i = 0; i <= 1; i++) {
				inventoryAdjustmentBillingScreen.addProductIntoCart(productname,BaseTest.platformType);
			}
			String selectedStock = String.valueOf(i);

			// click on proceed button
			inventoryAdjustmentBillingScreen.clickOnProceedButton();

			// validate the stock on hand
			String expectedValue = inventoryAdjustmentBillingScreen.getStonkOnHandTxt();

			// stock validation

			AssertJUnit.assertEquals(selectedStock, expectedValue);
			BaseTest.getLogger(VerifyProductRuntimeCustomerInPaymentInvoiceStockAndCustomerValidationTest.class)
					.info(className + "-" + "Stock matched");

			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// click on cancel button
			inventoryAdjustmentBillingScreen.clickOnCancelButton();

			// click on invoices
			dashboardPage.clickOnInvoice();

			// click on search icon
			invoiceBillingPage.clickOnProductSearchIcon();

			// enter created product name
			invoiceBillingPage.enterDataProductSearchiconField(productname);

			int j;
			for (j = 0; j < 1; j++) {
				// add to cart
				invoiceBillingPage.addProductIntoCart(productname, BaseTest.platform);
			}
			int finalStock = i - j;
			String finalSt = String.valueOf(finalStock);

			// checkout
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout modify
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();

			// click on new customer
			invoiceBillingPage.clickOnNewCustomer();

			// generating customer data
			String[] customerData = invoiceBillingPage.randomCustomer();
			invoiceBillingPage.addNewRandomCustomer(customerData[0], customerData[1],BaseTest.platform);

			// select payment mode
			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			// click on cash and enter
			invoiceBillingPage.tapCustomKeyboardKey("enter");
			// validation of joining bonus
			//invoiceBillingPage.joiningBonus(String.valueOf(unitprice * j));
			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();

			// Feedback
			invoiceCompletedPage.selectStars(2);
			invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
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
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Test failed due to ", e);
			throw e;
		}
	}
	
	else {
		if(platformType.equals("ios"))
		{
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
				productCreationPage.newproductCreationWithMandatoryDetails(productname, productcode, "Default",unitprice);

				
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
				for (i = 0; i <= 1; i++) {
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
				BaseTest.getLogger(VerifyProductRuntimeCustomerInPaymentInvoiceStockAndCustomerValidationTest.class)
						.info(className + "-" + "Stock matched");

				// click on back icon
				inventoryAdjustmentBillingScreen.clickOnBackIcon();

				// click on cancel button
				inventoryAdjustmentBillingScreen.clickOnCancelButton();

				// click on invoices
				dashboardPage.clickOnInvoice();

				// click on search icon
				invoiceBillingPage.clickOnProductSearchIcon();

				// enter created product name
				invoiceBillingPage.enterDataProductSearchiconField(productname);

				int j;
				for (j = 0; j < 1; j++) {
					// add to cart
					invoiceBillingPage.addProductIntoCart(productname, BaseTest.platform);
				}
				int finalStock = i - j;
				String finalSt = String.valueOf(finalStock);

				// checkout
				invoiceBillingPage.clickOnProductCheckoutIcon();
				// checkout modify
				invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();

				// click on new customer
				invoiceBillingPage.clickOnNewCustomer();

				// generating customer data
				String[] customerData = invoiceBillingPage.randomCustomer();
				invoiceBillingPage.addNewRandomCustomer(customerData[0], customerData[1],BaseTest.platform);

				// select payment mode
				invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
				// click on cash and enter
				invoiceBillingPage.clickOnNumberPadEnter();
				// validation of joining bonus
				//invoiceBillingPage.joiningBonus(String.valueOf(unitprice * j));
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
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "Test failed due to ", e);
				throw e;
			}		
	       }
		
		
		}
		
		
	}
	
	
	
	
	
		@Parameters("platformType")
		@AfterMethod(alwaysRun = true)
		public void after(String platformType) {
			if(platformType.equalsIgnoreCase("android"))
			{
			AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

			androidDriver.terminateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
			
		}
			else {
				if(platformType.equals("ios"))
				{
				IOSDriver iosDriver = (IOSDriver) DriverManager.getMobileDriver();

				iosDriver.terminateApp(propertyFileUtility.getPropertyFileData("iOSBundleId", IpathConstant.propertyFIlepath));

				}
			}}
}
	
	
	
