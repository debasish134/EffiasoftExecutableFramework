package mobileTests.Transaction.Estimations;

import org.testng.Assert;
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
import mobilePages.Transaction.Estimations.EstimationCompletedPage;
import mobilePages.Transaction.Estimations.EstimationListPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobileTests.Transaction.VerifyPurchaseInvoiceCreationTest;
import mobileTests.Transaction.Invoices.VerifyBatchProductInvoiceStockValidationTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyEstimationToOrderToInvoiceStockTest extends BaseTest {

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
	EstimationListPage elp;
	EstimationBillingPage ebp;
	EstimationCompletedPage ecmp;
	CustomerCreationPage ccp;


	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();

		obp = new OrdersBillingPage();

		olp = new OrdersListPage();
		pcp = new ProductCreationPage();

		pls = new ProductListPage();
		invBp = new InventoryAdjustmentBillingScreen();
		elp = new EstimationListPage();

		ebp = new EstimationBillingPage();

		ecmp = new EstimationCompletedPage();
		ccp= new 	CustomerCreationPage ();


		// srutil.startRecording();
	}

	@Test
	public void validateEstimationToOrderToInvoiceStockTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu
		dbp.clickOnMenu();

		// click on order icon
		dbp.clickOnProductFeature(BaseTest.platform);

		String productName = wutil.getRandomDishName();
		int unitprice = wutil.random();
		String productcode = wutil.generateRandomProductCode();
		// create a product with department mapping
		pcp.newproductCreationWithMandatoryDetails(productName, productcode, "Default", unitprice);

		// click on backicon in product preview screen
		//pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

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
		int i;
		for (i = 0; i <= 1; i++) {
			invBp.addProductIntoCart(productName);
		}
       invBp.clickOnReturnButtonOnKeypad();
		String actualAddedStock = String.valueOf(i);

		// click on proceed
		invBp.clickOnProductCheckoutIcon();

		// stock in hand validation
		String expectedStock = invBp.fetchSOHNumber();

		try {
			Assert.assertEquals(actualAddedStock, expectedStock);
			BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
					.info(className + "-" + "Added stock and stock in hand matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Added stock and stock in hand mismatch");
		}

		// click on back icon
		invBp.clickOnBackIcon();

		// close the popup
		invBp.clickPopupcancelBtn();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// click on menu button
		dbp.clickOnMenu();
		dbp.swipe("down", DriverManager.getMobileDriver());

		// Click on Estimation feature
		dbp.ClickEstimationsfeature();

		// click on Estimation creation Add icon
		elp.clickOnEstimationAddIcon();

		// Add product into cart
		ebp.clickOnEstimationSearchIcon();
		ebp.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j <= 1; j++) {
			ebp.addProductIntoCart(productName);
		}

		String ActualOrderAmnt = String.valueOf(unitprice * j);

		String expectedOrderPrice = ebp.fetchSalesEstimationPrice();
		try {
			Assert.assertEquals(ActualOrderAmnt, expectedOrderPrice);
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(className + "-" + "Product price and Sales order price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales order price mismatch");
		}

		// Add product into checkout screen
		ebp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ebp.clickOnEstimationCheckoutIconInModifyScreen();

		//add new customer
		ebp.clickOnAddNewCustomerBtn();
		String CustomerName=wutil.genearteRandomFirstname();
		String customerMobileNo =wutil.generateRandomMobileNumber();
		
		ccp.addNewCustomer(CustomerName, customerMobileNo);

		// search customer
		//String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		//ebp.enterDataIntocustomerSearchBarField(customerMobileNo);
		//ebp.clickOnSearchedCustomer(customerMobileNo);

		// fetch Estimation number and click on next Estimation icon
		String estNo = ecmp.fetchEstimationNumber();
		ecmp.clickNextEstimationBTN();

		// click on back icon from estimation billing screen
		ebp.clickOnEstimationBackIcon();
		ebp.clickOnEstimationBackIcon();


		// click on menu button
		dbp.clickOnMenu();

		// Click on Estimation feature
		dbp.ClickEstimationsfeature();

		// convert estimation to Order then invoice
		elp.clickOnSearchIcon();
		elp.enterDataIntoSearchbarField(estNo);
		elp.clickOnSearchedEstimation(estNo);
		elp.orderHeaderValidation(BaseTest.platform);
		elp.clickOnOrdericon();
		elp.clickOnOrderSummaryInvoiceicon();

		// completed payment and give feedback
		elp.selectPaymentMode("Cash");
		elp.clickOnNumpadEnter();
		//elp.tapCustomKeyboardKey("enter");
		//elp.nextInvoiceHeaderValidation();
		elp.clickOnNextEstimationicon();
		olp.selectStars(3);
		elp.enterDataIntoFeedbackField("good product");
		elp.clickOnDoneButton();
		elp.clickFeedbackSubmitBTN();
		
		

		// click on back icon
		obp.clickOnOrderBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
	//	wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platform);

		int stck = i - j;
		String currentStock = String.valueOf(stck);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(className + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Stock mismathced");

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// Signout JB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
