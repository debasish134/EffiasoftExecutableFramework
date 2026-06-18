package mobileTests.Transaction.Invoices;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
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

public class VerifyProductInvoiceDeleteInvoiceStockValidationTest extends BaseTest {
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
	public void verifyProductInvoiceDeleteInvoiceStockValidationTest(String platformType) throws Exception {
		if(platformType.equals("android"))
		{
			try {
				String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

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

				// click on invoices
				dashboardPage.clickOnInvoice();

				// click on search icon
				invoiceBillingPage.clickOnProductSearchIcon();

				// enter created product name
				invoiceBillingPage.enterDataProductSearchiconField(productname);
				int j;
				for (j = 0; j < 3; j++) {
					// add to cart
					invoiceBillingPage.addProductIntoCart(productname,BaseTest.platform);
				}
				String finalSt = String.valueOf(j);
				// checkout
				invoiceBillingPage.clickOnProductCheckoutIcon();
				// checkout modify
				invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
				// enter customer
				invoiceBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
				// select the customer
				invoiceBillingPage.clickOnSearchedCustomer(customerMobileNo,BaseTest.platform);
				// select payment mode
				invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
				// click on cash and enter
				invoiceBillingPage.tapCustomKeyboardKey("enter");
				// fetch invoice number
				String invNo = invoiceCompletedPage.fetchInvoiceNumber(BaseTest.platform);
				// click on next
				invoiceCompletedPage.clickNextInvoiceBTN();

				// Feedback
				invoiceCompletedPage.selectStars(2);
				invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
				invoiceCompletedPage.clickFeedbackSubmitBTN();
				// click on back icon
				invoiceBillingPage.clickOnInvoiceBackIcon();

				// menu
				dashboardPage.clickOnMenu();
				// invoices
				dashboardPage.clickOnInvoiceFeature();
				// click on invoice search
				invoiceListPage.clickOnSearchIcon();
				// enyter inv no
				invoiceListPage.enterDataIntoSearchbarField(invNo);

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
				String soH = inventoryAdjustmentBillingScreen.getSOH();
				// stock validation
				try {
					Assert.assertEquals(soH, "-" + finalSt);
					BaseTest.getLogger(VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest.class)
							.info(className + "-" + "Stock matched");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className + "-" + "Stock mismathced");
					throw e;
				}

				// click on back icon
				inventoryAdjustmentBillingScreen.clickOnBackIcon();

				// menu
				dashboardPage.clickOnMenu();
				// invoices
				dashboardPage.clickOnInvoiceFeature();
				// click on invoice search
				invoiceListPage.clickOnSearchIcon();
				// enyter inv no
				invoiceListPage.enterDataIntoSearchbarField(invNo);

				invoiceListPage.deleteInvoice(invNo, "Customer Want to delete the Invoice", BaseTest.platform);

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
				String soH1 = inventoryAdjustmentBillingScreen.getSOH();
				int finalSTockNum = j - j;
				String finalSTock = String.valueOf(finalSTockNum);

				// stock validation

				Assert.assertEquals(soH1, finalSTock);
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
			String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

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
			//productcreationPage.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			productListPage.clickOnProductBackIcon();

			// click on invoices
			dashboardPage.clickOnInvoice();

			// click on search icon
			invoiceBillingPage.clickOnProductSearchIcon();

			// enter created product name
			invoiceBillingPage.enterDataProductSearchiconField(productname);
			int j;
			for (j = 0; j < 3; j++) {
				// add to cart
				invoiceBillingPage.addProductIntoCart(productname, BaseTest.platform);
			}
			String finalSt = String.valueOf(j);
			// checkout
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout modify
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			// enter customer
			invoiceBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
			// select the customer
			invoiceBillingPage.clickOnSearchedCustomer(customerMobileNo, BaseTest.platform);
			// select payment mode
			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			// click on cash and enter
			//invoiceBillingPage.tapCustomKeyboardKey("enter");
			invoiceBillingPage.clickOnNumberPadEnter();
			// fetch invoice number
			String invNo = invoiceCompletedPage.fetchInvoiceNumber(BaseTest.platform);
			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();

			// Feedback
			invoiceCompletedPage.selectStars(2);
			invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
			invoiceCompletedPage.clickOnDoneButton();
			invoiceCompletedPage.clickFeedbackSubmitBTN();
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
			String soH = inventoryAdjustmentBillingScreen.getSOH();
			// stock validation
			try {
				AssertJUnit.assertEquals(soH, "-" + finalSt);
				BaseTest.getLogger(VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest.class)
						.info(className + "-" + "Stock matched");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "Stock mismathced");
				throw e;
			}

			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// menu
			dashboardPage.clickOnMenu();
			dashboardPage.swipe("down", DriverManager.getMobileDriver());
			// invoices
			dashboardPage.clickOnInvoiceFeature();
			// click on invoice search
			invoiceListPage.clickOnSearchIcon();
			// enyter inv no
			invoiceListPage.enterDataIntoSearchbarField(invNo);

			invoiceListPage.deleteInvoice(invNo, "Customer Want to delete the Invoice", BaseTest.platform);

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
			String soH1 = inventoryAdjustmentBillingScreen.getSOH();
			int finalSTockNum = j - j;
			String finalSTock = String.valueOf(finalSTockNum);

			// stock validation

			AssertJUnit.assertEquals(soH1, finalSTock);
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
