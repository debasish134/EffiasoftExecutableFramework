package mobileTests.Transaction.Orders;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobileTests.Transaction.Invoices.VerifyBatchProductInvoiceStockValidationTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifySerialProductOrderToInvoiceTest extends BaseTest {

	
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCreationPage pcp;
	ProductListPage pls;
	InventoryAdjustmentBillingScreen invBp;

	ProductCategoriesListPage pclp;
	ProductCategoryCreationPage pccp;
	OrdersBillingPage obp;
	OrdersListPage olp;

	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		pcp = new ProductCreationPage();
		pls = new ProductListPage();
		invBp = new InventoryAdjustmentBillingScreen();

		pclp = new ProductCategoriesListPage();

		pccp = new ProductCategoryCreationPage();
		obp = new OrdersBillingPage();

		olp = new OrdersListPage();
		// srutil.startRecording();
	}

	@Test
	public void validateBatchProductInvoiceAndStockValidation() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.Clickproductfeature();

		String productName = wutil.getRandomDishName();
		int unitprice = wutil.random();
		String productcode = wutil.generateRandomProductCode();
		String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

		// create an batch product
		pcp.batchProductCreationWithSalesPrice(productName, productcode, "Default", "Serial Numbers", unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		// click on order icon
		dbp.clickOnOrder();

		// Create order and convert to invoice through order payment icon
		//obp.createTakeAwayOrder(productcode, productName, customerMobileNo, unitprice);
		
		obp.clickOnProductSearchIcon();
		obp.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i < 1; i++) {
			obp.addProductIntoCart(productName);
		}
		String ActualOrderAmnt = String.valueOf(unitprice * i);
		String expectedOrderPrice = obp.fetchSalesOrderPrice();
		try {
			Assert.assertEquals(ActualOrderAmnt, expectedOrderPrice);
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(className + "-" + "Product price and Sales order price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales order price mismatch",e);
			throw e;
		}

		obp.clickOnProductCheckoutIcon();
		obp.clickOnChooseCustomerIconInModifyScreen();
		obp.enterDataIntocustomerSearchBarField(customerMobileNo);
		obp.clickOnSearchedCustomer(customerMobileNo);
		obp.clickOnOrderBackIcon();
		
		
		
		
		
		

		// click on menu
		dbp.clickOnMenu();
		
		// click on order feature
				dbp.ClickOrderFeature();

				// validate recently place order status and order type
				olp.clickRecentlyPlacedOrderWithValidation("Order Confirmed ", "Take Away");

				// click on invoice icon
				olp.invoiceHeaderValidation();
				olp.clickOnInvoiceicon();

				// warning popup validation and click on Ok in wanrning popup
				olp.warningPopupValidation();
				olp.clickOnWarningPopupOkBtn();

				// click on back icon
				olp.clickOnOrderBackIcon();
				olp.clickOnOrderBackIcon();

				// Add stock to batch product
				// click on menu
				dbp.clickOnMenu();

				// click on inventory Adjustment
				dbp.ClickOnInventoryFeature();

				// select Adjustment type from the dropdown
				invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

				// search product
				invBp.clickOnProductSearchIcon();
				invBp.enterDataProductSearchiconField(productcode);

				// add product into cart
				invBp.addProductIntoCart(productName);
				
				// click on plus icon to increase quantity
				int j;
				for (j = 0; j < 1; j++) {
					invBp.clickOnPlusIconToIncreaseProductInModifyScreen();
				}

				String actualAddedStock = String.valueOf(j);

				// Apply header validation and click on Apply
				invBp.applyHeaderValidation();
				invBp.clickOnApplyicon();

				// click on Add batch icon
				invBp.clickOnAddbatchicon();
				
				//Serial No header validation and Enter data into serial No field
				invBp.serialNoHeaderHeaderValidation();
				invBp.enterDataIntoSerialNoField(actualAddedStock);

				// click on save icon with validation
				invBp.SaveBtnHeaderValidation();
				invBp.clickOnSaveIconToAddStockToBatch();

				// click on proceed
				invBp.clickOnProductCheckoutIcon();

				// stock in hand validation
				String expectedStock = invBp.fetchSOHNumber();

				try {
					Assert.assertEquals(actualAddedStock, expectedStock);
					BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
							.info(className + "-" + "Added stock and stock in hand matching");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className + "-" + "Added stock and stock in hand mismatch",e);
					throw e;
				}

				// click on back icon
				invBp.clickOnBackIcon();

				// close the popup
				invBp.clickPopupcancelBtn();
				
				wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

				// click on menu
				dbp.clickOnMenu();

				// click on order feature
				dbp.ClickOrderFeature();

				// validate recently place order status and order type
				olp.clickRecentlyPlacedOrderWithValidation("Order Confirmed ", "Take Away");

				// click on invoice icon
				olp.invoiceHeaderValidation();
				olp.clickOnInvoiceicon();

				// click on batch and serial icon
				olp.clickOnBatchAndSerialicon();
				
				//select radio button
				olp.clickOnSerialRadioBtn();
				
				// save header validation and click on save icon
				olp.SaveBtnHeaderValidation();
				olp.clickOnSaveIconToAddStockToBatch();

				// click on save icon
				olp.clickOnSaveIconInBatchAndSerialPopup();

				// completed payment and give feedback
				olp.selectPaymentMode("Cash");
				olp.tapCustomKeyboardKey("enter");
				olp.nextInvoiceHeaderValidation();
				olp.clickOnNextInvoiceicon();
				olp.selectStars(3);
				olp.enterDataIntoFeedbackField("good product");
				olp.clickFeedbackSubmitBTN();
				olp.clickOnOrderBackIcon();

				// click on menu
				dbp.clickOnMenu();

				// signoutJB
				dbp.signoutJbApp();
				wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			}

			@AfterMethod(alwaysRun = true)
			public void after() {
				// srutil.stopRecording("warning popup");
				AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

				androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
			}

		
		
	
	
	
	
	
}
