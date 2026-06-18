package mobileTests.Transaction.Production;

import static org.testng.Assert.assertEquals;

import java.util.Map;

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
import mobilePages.Transaction.Production.ProductionPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyNonNegativeStockProductionTest extends BaseTest {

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

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		propertyFileUtility = new PropertyFileUtility();
		//androidDriver.activateApp(
			//	propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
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
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyNonNegativeStockProductionTest() throws Exception {
		try {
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
		String makeName = productCreationPage.createMakeProduct(productname, productcode, unitprice, "MAKE", BaseTest.platform);

		//productcreationPage.clickOnBackIconInProductPreview();

		// Creating Raw materials

		String rawName = productCreationPage.createNonAllowRawMaterial(productname2, productcode2, unitprice2,"Raw Materials", BaseTest.platform);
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
		productCreationPage.selectDropdownOption(productname, BaseTest.platform);
		// Quantity
		int i = 3; // Ensure this matches the test run
		productionPage.enterDatainQuantity(String.valueOf(i),BaseTest.platform);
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
		productionPage.spaceMethod();
		// Save
		productionPage.clickOnSavBtn();
		// Click on proceed
		productionPage.clickOnProceedOnRawMaterials();
		// Enter the cost
		Map<String, Float> costs = productionPage.enterDatainCosts();
		float materialCost = productionPage.fetchMaterialCost(BaseTest.platform);
		System.out.println("material value is " +materialCost);
		float unitPrice = productionPage.fetchUnitPrice(BaseTest.platform);
		System.out.println("unit value is " +unitPrice);
		float calculatedUPrice = productionPage.calculateUnitPrice(costs, materialCost, i);
		System.out.println("calculate value is " +calculatedUPrice);


		assertEquals(unitPrice, calculatedUPrice, 0.01f);
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Unit price matched");

		// click on finish button
		productionPage.clickOnFinishBtn();

		// click on save as production
		productionPage.clickOnSaveAsProduction();

		String errorHeager = productionPage.errorHeader(BaseTest.platform);
		String errorMsg = productionPage.errorTxt(BaseTest.platform);

		assertEquals(errorHeager, "Information");
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Error header matched");

		assertEquals(errorMsg, "Please add stock for this product(s)");
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Error header matched");

		productionPage.clickOnOkBtnOnProduction();

		productionPage.clickOnCloseBtn();
		// back on production
		productionPage.clickOnBackBtnOnProduction();
		// back on raw materials
		productionPage.clickOnBackBtnOnProduction();
		// cancel on production
		productionPage.clickOnCancelBtn();
		// click on menu button
		dashboardPage.clickOnMenu();

		// click on inventory Adjustment
		dashboardPage.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode2);

		int k;
		for (k = 0; k <= 9; k++) {
			inventoryAdjustmentBillingScreen.addProductIntoCart(productname2);
		}
		inventoryAdjustmentBillingScreen.clickOnReturnButtonOnKeypad();
		String selectedStock = String.valueOf(k);

		// click on proceed button
		inventoryAdjustmentBillingScreen.clickOnProceedButton();

		// validate the stock on hand
		String expectedValue = inventoryAdjustmentBillingScreen.fetchSOHNumber();

		// stock validation

		AssertJUnit.assertEquals(selectedStock, expectedValue);
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Stock matched");

		// click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();

		// click on cancel button
		inventoryAdjustmentBillingScreen.clickPopupcancelBtn();
		
		webDriverUtility.threadSleep(
				propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));


		// Click on menu
		dashboardPage.clickOnMenu();
		// Click on production
		dashboardPage.clickOnProductionFeature();
		// Click on goods
		productionPage.clickOnFinishedGoods();
		// Enter make product
		productionPage.enterDatainFinishedGoods(productname);
		// Select product
		productCreationPage.selectDropdownOption(productname, BaseTest.platform);
		// Quantity
		int l = 3; // Ensure this matches the test run
		productionPage.enterDatainQuantity(String.valueOf(l), BaseTest.platform);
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
		int m = 6;
		productionPage.enterDatainRawQuantity(String.valueOf(m));
		// Save
		productionPage.clickOnSavBtn();
		// Click on proceed
		productionPage.clickOnProceedOnRawMaterials();
		// Enter the cost
		Map<String, Float> costs2 = productionPage.enterDatainCosts();
		float materialCost2 = productionPage.fetchMaterialCost(BaseTest.platform);
		float unitPrice2 = productionPage.fetchUnitPrice(BaseTest.platform);
		float calculatedUPrice2 = productionPage.calculateUnitPrice(costs2, materialCost2, i);

		assertEquals(unitPrice2, calculatedUPrice2, 0.01f);
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Unit price matched");

		productionPage.clickOnFinishBtn();
		productionPage.clickOnSaveAsProduction();

		// Fetch grand total
		float actualGrandTotal = productionPage.fetchGrandTotal(BaseTest.platform);
		System.out.println("actual grand total is " + actualGrandTotal);
		float totalCost = costs2.get("laborCost") + costs2.get("loadingCost") + costs2.get("overheadCost") + costs2.get("wastageCost") + materialCost2;
		System.out.println("total cost is " + totalCost);
		float expectedGrandTotal = totalCost; // Adjust based on app logic (e.g., not multiplied by i if 378.0 is
												// correct)

		// Log intermediate values for debugging
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Total Cost: " + totalCost);
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info("Expected Grand Total: " + expectedGrandTotal);
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Actual Grand Total: " + actualGrandTotal);

		// Assert total

	assertEquals(actualGrandTotal, expectedGrandTotal, 0.01f);
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Grand total matched");

		productionPage.clickOnBackIcon();

		productionPage.clickOnBackBtnOnProduction();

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
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productname);

		// Get stock
		String soH = inventoryAdjustmentBillingScreen.fetchSOHNumber();
		// Stock validation

		assertEquals(soH, String.valueOf(l));
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Stock matched");
		inventoryAdjustmentBillingScreen.clearSearchBar();
		// Search product
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productname2);

		// Get stock
		String soH1 = inventoryAdjustmentBillingScreen.fetchSOHNumber();
		// Stock validation
		AssertJUnit.assertEquals(soH1, String.valueOf(k-m));
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Stock matched");

		// Click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();
		// Click on menu
		dashboardPage.clickOnMenu();

		// Sign out JB
		dashboardPage.signoutJbApp();
	}catch (Exception e) {
		BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).error(className + "-" + "Test failed due to: " , e);
throw e;
	}
	}
}
