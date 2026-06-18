package mobileTests.Transaction.Orders;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Tables.TableCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.DineIn.DineInBillingPage;
import mobilePages.Transaction.DineIn.TableAvailabilityPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.KitchenOrders.KitchenOrdersPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyDineInOrderWithTableShiftKOTAndStockTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	OrdersBillingPage obp;
	OrdersListPage olp;
	ProductCreationPage pcp;
	ProductListPage pls;
	InventoryAdjustmentBillingScreen invBp;
	CustomerListPage clp;
	CustomerCreationPage crp;
	TableCreationPage tableCreationPage;
	TableAvailabilityPage tableAvailabilityPage;
	DineInBillingPage dineInBillingPage;
	KitchenOrdersPage kop;

	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();

		obp = new OrdersBillingPage();

		olp = new OrdersListPage();
		pcp = new ProductCreationPage();

		pls = new ProductListPage();
		invBp = new InventoryAdjustmentBillingScreen();
		clp = new CustomerListPage();
		crp = new CustomerCreationPage();
		tableCreationPage = new TableCreationPage();
		tableAvailabilityPage = new TableAvailabilityPage();
		dineInBillingPage = new DineInBillingPage();
		kop = new KitchenOrdersPage();
		// srutil.startRecording();
	}

	@Test
	public void validateDineInOrderWithKOTAndStockTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu
		dbp.clickOnMenu();

		// click on order icon
		dbp.Clickproductfeature();

		String productName = wutil.getRandomDishName();
		int unitprice = wutil.random();
		String productcode = wutil.generateRandomProductCode();
		// create a product with department mapping
		pcp.newproductCreationWithMandatoryDetails(productName, productcode, "Default", unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

		// click on menu
		dbp.clickOnMenu();

		// click on Table feature
		dbp.ClickTablefeature();

		// click on table Add icon to create table
		// Family,General
		int TableNo = wutil.random();
		String TN = String.valueOf(TableNo);
		tableCreationPage.createNewTable("Family", TN);

		int TableNo1 = wutil.random();
		String TN1 = String.valueOf(TableNo1);
		tableCreationPage.createNewTable("Family", TN1);

		tableCreationPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on Dine In feature
		dbp.clickOnDineInFeature();

		// select table through table No
		tableAvailabilityPage.selectTableBasedOnTableNo(TN1);

		// placed an dinein order
		dineInBillingPage.clickOnProductSearchIcon();
		dineInBillingPage.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 2; i++) {
			dineInBillingPage.addProductIntoCart(productName);
		}
		String ActualOrderAmnt = String.valueOf(unitprice * i);
		String expectedOrderPrice = dineInBillingPage.fetchSalesOrderPrice();
		try {
			Assert.assertEquals(ActualOrderAmnt, expectedOrderPrice);
			BaseTest.getLogger(VerifyDineInOrderWithKOTAndStockTest.class)
					.info(className + "-" + "Product price and Sales order price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales order price mismatch",e);
			throw e;
		}
		dineInBillingPage.clickOnProductCheckoutIcon();
		dineInBillingPage.clickOnChooseCustomerIconInModifyScreen();
		dineInBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
		dineInBillingPage.clickOnSearchedCustomer(customerMobileNo);

		// click on back icon from table availability page
		tableAvailabilityPage.clickOnTableAvailabilityBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// KOT Validation

		// click on menu icon
		dbp.clickOnMenu();

		// click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();

		// validate KOT
		String actual1 = kop.kotListCustomerName(TN1);

		try {
			Assert.assertEquals(actual1, TN1);
			BaseTest.getLogger(VerifyDineInOrderWithKOTAndStockTest.class).info("Order KOt is  displaying");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Order KOT record reflecting in Kitchen order screen ",e);
			throw e;
		}

		// click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on Dine In feature
		dbp.clickOnDineInFeature();

		// shift order
		tableAvailabilityPage.shiftOneTableOrderIntoOther(TN1, TN,5000);

		// click on back icon from table availability page
		tableAvailabilityPage.clickOnTableAvailabilityBackIcon();

		// KOT Validation

		// click on menu icon
		dbp.clickOnMenu();

		// click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// validate KOT
		String actual2 = kop.kotListCustomerName(TN);

		try {
			Assert.assertEquals(actual2, TN);
			BaseTest.getLogger(VerifyDineInOrderWithKOTAndStockTest.class).info("Order KOt is  displaying");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Order KOT record reflecting in Kitchen order screen ",e);
			throw e;
		}

		// click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on Dine In feature
		dbp.clickOnDineInFeature();

		// select table through table No
		tableAvailabilityPage.selectTableBasedOnTableNo(TN);

		// click on order recall btn
		tableAvailabilityPage.clickOnDineOrderRecallBtn();

		// click on checkout icon
		dineInBillingPage.clickOnProductCheckoutIcon();

		// click on payment icon
		dineInBillingPage.clickOnPaymentIconInCheckoutScreen();

		// complete the payment
		dineInBillingPage.selectPaymentMode("Cash");
		dineInBillingPage.tapCustomKeyboardKey("enter");

		// click on next order and submit feedback
		dineInBillingPage.clickOnNextOrder();
		dineInBillingPage.selectStars(3);
		dineInBillingPage.enterDataIntoFeedbackField("good product");
		dineInBillingPage.clickFeedbackSubmitBTN();

		// click on back icon from table availability page
		tableAvailabilityPage.clickOnTableAvailabilityBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// validate KOT
		// String actual1 = kop.kotListCustomerName(CustomerFIrstname);

		try {
			Assert.assertNotSame(actual1, TN1);
			BaseTest.getLogger(VerifyDineInOrderWithKOTAndStockTest.class).info("Order KOt is  displaying");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Order KOT record reflecting in Kitchen order screen ",e);
			throw e;
		}

		// click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();

		String orderQuantity = String.valueOf(i);
		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock1 = invBp.fetchProductStock();

		// stock validation
		try {
			Assert.assertEquals("-" + orderQuantity, stock1);
			BaseTest.getLogger(VerifyDineInOrderWithKOTAndStockTest.class)
					.info(className + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Stock mismathced",e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		// srutil.stopRecording("DineIn Recall");
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
