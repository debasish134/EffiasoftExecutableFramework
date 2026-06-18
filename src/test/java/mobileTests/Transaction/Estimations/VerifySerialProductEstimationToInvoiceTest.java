package mobileTests.Transaction.Estimations;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Estimations.EstimationBillingPage;
import mobilePages.Transaction.Estimations.EstimationCompletedPage;
import mobilePages.Transaction.Estimations.EstimationListPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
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

public class VerifySerialProductEstimationToInvoiceTest extends BaseTest {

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
	InvoiceBillingPage ibp;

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
		ibp= new InvoiceBillingPage();

		// srutil.startRecording();
	}

	@Test
	public void validateSerialProductEstimationToInvoiceTest() throws Exception {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu
		dbp.clickOnMenu();

		// click on order icon
		dbp.clickOnProductFeature(BaseTest.platform);

		String productName = wutil.getRandomDishName();
		int unitprice = wutil.random();
		String productcode = wutil.generateRandomProductCode();
		String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		// create a product with department mapping
		pcp.batchProductCreationWithSalesPrice(productName, productcode, "Default", "Serial Numbers", unitprice);

		// click on backicon in product preview screen
		//pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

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

		int i;
		for (i = 0; i < 1; i++) {
			ebp.addProductIntoCart(productName);
		}

		String ActualOrderAmnt = String.valueOf(unitprice * i);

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
		ebp.clickOnAddNewCustomerBtn();
		String[] customerData = ibp.randomCustomer();
		ibp.addNewRandomCustomer(customerData[0], customerData[1], BaseTest.platform);
		

		// search customer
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

		elp.clickOnSearchIcon();
		elp.enterDataIntoSearchbarField(estNo);
		elp.clickOnSearchedEstimation(estNo);
		elp.invoiceHeaderValidation();
		elp.clickOnInvoiceicon();

		// warning popup validation and click on Ok in wanrning popup
		elp.warningPopupValidation();
		elp.clickOnWarningPopupOkBtn();

		// click on back icon
		elp.clickOnEstimationBackIcon();

		// click on back icon
		elp.clickOnEstimationBackIcon();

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
		invBp.clickOnMinusIconToIncreaseProductInModifyScreen();

		String actualAddedStock = String.valueOf(i);
		//invBp.clickOnReturnButtonOnKeypad();

		// Apply header validation and click on Apply
		invBp.applyHeaderValidation(BaseTest.platform);
		invBp.clickOnApplyicon();

		// click on Add batch icon
		invBp.clickOnAddSerialicon();

		// Serial No header validation and Enter data into serial No field
		invBp.serialNoHeaderHeaderValidation(BaseTest.platform);
		invBp.enterDataIntoSerialNoField("6");    //(actualAddedStock);
		invBp.clickOnReturnButtonOnKeypad();

		// click on save icon with validation
		//invBp.SaveBtnHeaderValidation();
		invBp.clickOnSaveIconToAddStockToSerial();
		invBp.clickOnReturnButtonOnKeypad();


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
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// click on menu
		dbp.clickOnMenu();

		// Click on Estimation feature
		dbp.ClickEstimationsfeature();

		// convert estimation to invoice
		elp.clickOnSearchIcon();
		elp.enterDataIntoSearchbarField(estNo);
		elp.clickOnSearchedEstimation(estNo);
		elp.invoiceHeaderValidation();
		elp.clickOnInvoiceicon();

		// click on batch and serial icon
		elp.clickOnBatchAndSerialicon();

		// select radio button
		//elp.clickOnSerialRadioBtn();
		elp.clickOnRadioBtnStockOutPage();

		// save header validation and click on save icon
		//elp.SaveBtnHeaderValidation();
		elp.clickOnSaveIconToAddStockToBatch();

		// click on save icon
		elp.clickOnSaveIconInBatchAndSerialPopup();

		// completed payment and give feedback
		elp.selectPaymentMode("Cash");
		elp.clickOnNumpadEnter();
		elp.nextEstimaationHeaderValidation();
		elp.clickOnNextEstimationicon();
		olp.selectStars(3);
		elp.enterDataIntoFeedbackField("good product");
		elp.clickOnDoneButton();
		elp.clickFeedbackSubmitBTN();

		// click on back icon
		elp.clickOnEstimationBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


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

		int stck = j - i;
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
