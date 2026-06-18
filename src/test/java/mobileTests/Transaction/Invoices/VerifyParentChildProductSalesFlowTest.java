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
import mobilePages.Transaction.Production.ProductionPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyParentChildProductSalesFlowTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	ProductionPage productionPage;
	InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;
	InvoiceBillingPage invoiceBillingPage;
	InvoiceCompletedPage invoiceCompletedPage;
	InvoiceListPage invoiceListPage;
	EstimationBillingPage ebp;
	CustomerCreationPage ccp;
	

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		//androidDriver.activateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		
		
		webDriverUtility = new WebDriverUtility();

		propertyFileUtility = new PropertyFileUtility();
		excelFileUtility = new ExcelFileUtility();
		signInPage = new SignInPage();
		dashboardPage = new DashboardPage();
		productCreationPage = new ProductCreationPage();
		productListPage = new ProductListPage();
		productionPage = new ProductionPage();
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
	public void verifyParentChildProductSalesFlowTest() throws Exception {
		try {
			//String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

			// Click to sign-in button
			signInPage.clickOnSignInBtn();

			// Click on menu button
			dashboardPage.clickOnMenu();

			// Click on product feature
			dashboardPage.clickOnProductFeature(BaseTest.platform);

			// Create product with mandatory details
			int unitprice = webDriverUtility.random();
			int unitprice2 = webDriverUtility.random();
			String randomChracter = webDriverUtility.randomString(4);
			String randomChracter2 = webDriverUtility.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productcode2 = unitprice + randomChracter2.toString();
			String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
					+ randomChracter;
			String productname2 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
					+ randomChracter2;
			// parent product creation
			productCreationPage.newproductCreationWithMandatoryDetails(productname, productcode,"Default", unitprice);
			
			//productcreationPage.clickOnBackIconInProductPreview();

			// create a child product
			productCreationPage.newChildPproductCreationWithMandatoryDetails(productname2, productcode2, productname,unitprice2, BaseTest.platform);
			// click on backicon in product preview screen
			//productcreationPage.clickOnBackIconInProductPreview();
			// click on back icon from product list screen
			productListPage.clickOnProductBackIcon();
			// adding stock to child
			// click on menu
			dashboardPage.clickOnMenu();

			// click on inventory Adjustment
			dashboardPage.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
			inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode2);

			int i;
			for (i = 0; i <= 5; i++) {
				inventoryAdjustmentBillingScreen.addProductIntoCart(productname2,BaseTest.platformType);
			}
			String selectedStock = String.valueOf(i);
			inventoryAdjustmentBillingScreen.clickOnReturnButtonOnKeypad();


			// click on proceed button
			inventoryAdjustmentBillingScreen.clickOnProceedButton();

			// validate the stock on hand
			String expectedValue = inventoryAdjustmentBillingScreen.getStonkOnHandTxt();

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
			AssertJUnit.assertEquals(soH, selectedStock);
			BaseTest.getLogger(VerifyParentChildProductSalesFlowTest.class)
					.info(className + "-" + "Stock matched");

			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// click on invoice
			dashboardPage.clickOnInvoice();
			// clicking on search icon
			invoiceBillingPage.clickOnProductSearchIcon();
			// sending the products
			invoiceBillingPage.enterDataProductSearchiconField(productcode2);
			int j;
			for (j = 0; j < 3; j++) {
				// add to cart
				invoiceBillingPage.addProductIntoCart(productname2,BaseTest.platform);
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
			//invoiceBillingPage.clickOnSearchedCustomer(customerMobileNo);
			// select payment mode
			invoiceBillingPage.selectPaymentMode("Cash", BaseTest.platform);
			// click on cash and enter
			//invoiceBillingPage.tapCustomKeyboardKey("enter");
			invoiceBillingPage.clickOnNumberPadEnter();

			// validation of joining bonus
			//invoiceBillingPage.joiningBonus(String.valueOf(unitprice2 * j));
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
//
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
			String soH2 = inventoryAdjustmentBillingScreen.getSOH();
			// stock validation
			AssertJUnit.assertEquals(soH2, finalSt);
			BaseTest.getLogger(VerifyParentChildProductSalesFlowTest.class)
					.info(className + "-" + "Stock matched");

			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// click on menu
			dashboardPage.clickOnMenu();

			// signoutJB
			dashboardPage.signoutJbApp();

		} catch (Exception e) {
			BaseTest.getLogger(VerifyParentChildProductSalesFlowTest.class).error(className + "-" + "Test failed due to: ", e);
			throw e;
		}
	}
}
