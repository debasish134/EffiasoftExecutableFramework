package mobileTests.Transaction.Invoices;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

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
import mobilePages.Transaction.Production.ProductionPage;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyCustomerDueInvoiceMassPaymentTest extends BaseTest {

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
	CustomerListPage customerListPage;
	CustomerCreationPage customerCreationPage;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		//androidDriver.activateApp(
				//propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		propertyFileUtility = new PropertyFileUtility();

		webDriverUtility = new WebDriverUtility();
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
		customerListPage = new CustomerListPage();
		customerCreationPage = new CustomerCreationPage();
	}

	
	@Test
	public void verifyParentChildProductSalesFlowTest() throws Exception {
		
			// Click to sign-in button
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
			//productcreationPage.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			productListPage.clickOnProductBackIcon();

			// dashboard menu
			dashboardPage.clickOnMenu();
			// customer
			dashboardPage.clickOnCustomerFeature();
			// adding new customer
			customerListPage.clickOnCustomerAddIcon();
			// generate cusstomer data
			String[] customerData = customerCreationPage.randomCustomer();
			customerCreationPage.addNewRandomCustomerInCustomerPage(customerData[0], customerData[1]);
			// click on back button
			customerListPage.clickOnCustomerBackIcon();
			// dashboard invoices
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
			// checkout
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout modify
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			// enter customer
			invoiceBillingPage.enterDataIntocustomerSearchBarField(customerData[1]);
			// select the customer
			invoiceBillingPage.clickOnSearchedCustomer(customerData[1], BaseTest.platform);
			// select payment mode
			invoiceBillingPage.selectPaymentMode("On Account", BaseTest.platform);
			// click on ok button
			invoiceBillingPage.clickOnOkButton();
			// fetch invoice number
			String invNo = invoiceCompletedPage.fetchInvoiceNumber(BaseTest.platform);
			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();
			// click on back icon
			invoiceBillingPage.clickOnInvoiceBackIcon();
			webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			//menu
			dashboardPage.clickOnMenu();
			//customers
			dashboardPage.clickOnCustomerFeature();
			// click on customer search icon
			customerListPage.clickOnCustomerSearchIcon();
			// enter customer mobile number
			customerListPage.enterDataIntoSearchBarField(customerData[1]);
			//select customer
			customerListPage.clickOnFirstCustomer(customerData[1], BaseTest.platform);
			//click on due payments
			customerListPage.clickOnMassPaymentBtn();
			//click on due payment and ok button 
			customerListPage.clickOnDuePayment();
			
			//click on cash
			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			//enter total due
			
			
			//click on enter 
			//invoiceBillingPage.tapCustomKeyboardKey("enter");
			invoiceBillingPage.clickOnNumberPadEnter();
			
			for(int i=0; i<=2; i++)
			{
			customerListPage.backButton();
			}


			// click on menu
			dashboardPage.clickOnMenu();

			// signoutJB
			dashboardPage.signoutJbApp();

		}
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		//androidDriver.terminateApp(
			//	propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}


}
