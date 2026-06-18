package mobileTests.Transaction.Production;

import java.util.Map;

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

public class VerifySalesInvoiceWithBOMTest extends BaseTest {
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
	CustomerCreationPage customerCreationPage;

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
		productionPage = new ProductionPage();
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
		invoiceCompletedPage = new InvoiceCompletedPage();
		invoiceListPage = new InvoiceListPage();
		invoiceBillingPage = new InvoiceBillingPage();
		customerCreationPage= new CustomerCreationPage();
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifySalesInvoiceWithBOMTest() throws Exception {
		try {
			String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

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
			// Creating Make Product
			String makeName = productCreationPage.createMakeProduct(productname, productcode, unitprice,"MAKE", BaseTest.platform);

			//productcreationPage.clickOnBackIconInProductPreview();
			// Creating Raw materials
			String rawName = productCreationPage.rawMaterial(productname2, productcode2, unitprice2, "Raw Materials", BaseTest.platform);
			// Click on back icon in product preview screen
			//productcreationPage.clickOnBackIconInProductPreview();

			// Click on back icon from product list screen
			productListPage.clickOnProductBackIcon();

			// Click on menu
			dashboardPage.clickOnMenu();
			// Click on production
			dashboardPage.clickOnProductionFeature();
			// Click on goods
			productionPage.clickOnFinishedGoods();
			// Enter make product
			productionPage.enterDatainFinishedGoods(productname);
			// Select product
			productCreationPage.selectDropdownOption(productname,BaseTest.platform);
			// Quantity
			int i = 3; // Ensure this matches the test run
			productionPage.enterDatainQuantity(String.valueOf(i), BaseTest.platform);
			// Proceed
			productionPage.clickOnProceedBtn();
			// Click on add raw
			productionPage.clickOnAddRawMaterials();
			// Click on product search
			productionPage.clickOnProductSearch();
			// Enter data
			productionPage.enterDatainSearchProduct(productname2);
			// Select product
			productCreationPage.selectDropdownOption(productname2, BaseTest.platform);
			// Quantity
			int j = 6;
			productionPage.enterDatainRawQuantity(String.valueOf(j));
			// Save
			productionPage.clickOnSavBtn();
			// Click on proceed
			productionPage.clickOnProceedOnRawMaterials();
			// Enter the cost
			Map<String, Float> costs = productionPage.enterDatainCosts();
			float materialCost = productionPage.fetchMaterialCost(BaseTest.platform);
			float unitPrice = productionPage.fetchUnitPrice(BaseTest.platform);
			float calculatedUPrice = productionPage.calculateUnitPrice(costs, materialCost, i);

			// Assert unit price

			AssertJUnit.assertEquals(unitPrice, calculatedUPrice, 0.01f);
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class).info(className + "-" + "Unit price matched");

			productionPage.clickOnFinishBtn();
			productionPage.clickOnSaveAsBOM();

			// Fetch grand total
			float actualGrandTotal = productionPage.fetchGrandTotal(BaseTest.platform);
			float totalCost = costs.get("laborCost") + costs.get("loadingCost") + costs.get("overheadCost")
					+ costs.get("wastageCost") + materialCost;
			float expectedGrandTotal = totalCost; // Adjust based on app logic (e.g., not multiplied by i if 378.0 is
													// correct)

			// Log intermediate values for debugging
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class).info(className + "-" + "Total Cost: " + totalCost);
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class)
					.info("Expected Grand Total: " + expectedGrandTotal);
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class)
					.info("Actual Grand Total: " + actualGrandTotal);

			// Assert total

			AssertJUnit.assertEquals(actualGrandTotal, expectedGrandTotal, 0.01f);
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class).info(className + "-" + "Grand total matched");

			productionPage.clickOnBackIcon();
			productionPage.clickOnBackBtnOnProduction();

			// click on invoice
			dashboardPage.clickOnInvoice();
			// clicking on search icon
			invoiceBillingPage.clickOnProductSearchIcon();
			// sending the products
			invoiceBillingPage.enterDataProductSearchiconField(productcode);
			int click;
			for (click = 0; click < 2; click++) {
				// add to cart
				invoiceBillingPage.addProductIntoCart(productname,BaseTest.platform);
			}

			// checkout
			invoiceBillingPage.clickOnProductCheckoutIcon();
			// checkout modify
			invoiceBillingPage.clickOnProductCheckoutIconInModifyScreen();
			invoiceBillingPage.clickonRuntimeCustomerAddBtn();
			String customerName=randomChracter;
			String custmobile =WebDriverUtility.generateRandomMobileNumber();
			
			customerCreationPage.addNewCustomer(customerName, custmobile);
			// enter customer
			//invoiceBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
			// select the customer
			//invoiceBillingPage.clickOnSearchedCustomer(customerMobileNo, BaseTest.platform);
			// select paymentmode

			invoiceBillingPage.selectPaymentMode("Cash",BaseTest.platform);
			// click on cash and enter
			invoiceBillingPage.clickOnNumberPadEnter();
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

			// click on menu
			dashboardPage.clickOnMenu();

			// Click on inventory adjustment
			dashboardPage.ClickOnInventoryFeature();

			// Select adjustment type from the dropdown
			inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

			// Search product
			inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
			inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);

			String soH4 = inventoryAdjustmentBillingScreen.fetchSOHNumber();
			
			
			inventoryAdjustmentBillingScreen.clearSearchBar();
			// Search product
			inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode2);

			// Get stock
			String soH5 = inventoryAdjustmentBillingScreen.fetchSOHNumber();

			// Stock validation
			int rawPerUnit = j / i;

			AssertJUnit.assertEquals(soH4, String.valueOf(0));
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class).info(className + "-" + "Stock matched");

			AssertJUnit.assertEquals(soH5, "-" + String.valueOf(click * rawPerUnit));
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class).info(className + "-" + "Stock matched");

			// Click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// Click on menu
			dashboardPage.clickOnMenu();

			// Sign out JB
			dashboardPage.signoutJbApp();
		} catch (Exception e) {
			BaseTest.getLogger(VerifyProductionWithRawMaterialTest.class)
					.error(className + "-" + "Test failed due to: " , e);
			throw e;
		}
	}
}
