package mobileTests.Transaction.Returns;

import org.testng.Assert;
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
import mobilePages.Transaction.SalesReturns.ReturnCompletedPage;
import mobilePages.Transaction.SalesReturns.SalesReturnBillingPage;
import mobilePages.Transaction.SalesReturns.SalesReturnsListPage;
import mobilePages.Transaction.SalesReturns.SelectInvoicePage;
import mobileTests.Transaction.Invoices.VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest;
import mobileTests.Transaction.Orders.VerifyDineInOrderWithKOTAndStockTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifySalesReturnWalletStockTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	SalesReturnsListPage slp;
	SelectInvoicePage sip;
	SalesReturnBillingPage sbp;
	ReturnCompletedPage rcp;
	ProductCreationPage pcp;
	ProductListPage pls;
	InvoiceBillingPage ibp;
	InvoiceCompletedPage invcp;
	InventoryAdjustmentBillingScreen invBp;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		slp = new SalesReturnsListPage();
		sip = new SelectInvoicePage();
		sbp = new SalesReturnBillingPage();

		rcp = new ReturnCompletedPage();

		pcp = new ProductCreationPage();
		pls = new ProductListPage();

		ibp = new InvoiceBillingPage();

		invcp = new InvoiceCompletedPage();
		invBp = new InventoryAdjustmentBillingScreen();

		//srutil.startRecording();
	}

	@Test
	public void validateSalesReturnWalletStockTest() throws Exception {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		// Create product with mandatory details
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 1) + randomChracter;
		String productcode = wutil.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);
		// pcp.clickOnSaveIcon();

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

		// click on plus icon to increase quantity
		int i;
		for (i = 0; i <= 1; i++) {
			invBp.addProductIntoCart(productname);
		}

		String actualAddedStock = String.valueOf(i);
		
		invBp.clickOnReturnButtonOnKeypad();

		// click on proceed
		invBp.clickOnProductCheckoutIcon();

		// stock in hand validation
		String expectedStock = invBp.fetchSOHNumber();
		Assert.assertEquals(actualAddedStock, expectedStock);
		BaseTest.getLogger(VerifySalesReturnCashStockTest.class)
				.info(className + "-" + "Added stock and stock in hand matching");

		// click on back icon
		invBp.clickOnBackIcon();

		// close the popup
		invBp.clickPopupcancelBtn();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.addProductIntoCart(productname,BaseTest.platform);
		}
		int amnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(amnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest.class)
					.info(className + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch",e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// search customer
		// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
		ibp.clickOnNewCustomer();

		// generating customer data
		String[] customerData = ibp.randomCustomer();
		ibp.addNewRandomCustomer(customerData[0], customerData[1], BaseTest.platform);

		// 4);
		//String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		//ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		//ibp.clickOnSearchedCustomer(customerMobileNo);

		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platform);
		// ibp.clickOnPaymentEnterIconWithTap();
		//ibp.tapCustomKeyboardKey("enter");
		ibp.clickOnNumberPadEnter();

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platform);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickOnDoneButton();
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Estimation feature
		dbp.ClickSalesReturnsfeature();

		// click on Estimation creation Add icon
		slp.clickOnSalesReturnsAddIcon();

		// search invoice and select invoice
		sip.clickOnSearchIcon(BaseTest.platform);
		// String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data",
		// 1, 5);
		sip.enterDataIntoSearchbarField(invNo);
		sip.clickOnSearchedInvoice(invNo,BaseTest.platform);
		// sip.clickOnRecentCreatedInvoice();

		// addd product into cart
		sbp.clickOnSalesReturnProductSearchIcon();
		// String productcode1 = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "data", 1, 6);
		// String productname1 = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "data", 1, 0);
		sbp.enterDataProductSearchiconField(productcode);
		int k;
		for (k = 0; k <= 1; k++) {
			sbp.addProductIntoCart(productname,BaseTest.platform);
		}

		int retnAmnt = unitprice * k;
		String SalesReturnAmount = String.valueOf(retnAmnt);
		
		System.out.println("Value to sales " +SalesReturnAmount);

		String ExpectedreturnAmnt = sbp.fetchSalesReturnInvoicePrice(BaseTest.platform);

		try {
			Assert.assertEquals(SalesReturnAmount, ExpectedreturnAmnt);
			BaseTest.getLogger(VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest.class)
					.info(className + "-" + "Product price and Sales invoice returns price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice return price mismatch",e);
			throw e;
		}

		// Click on Checkout Btn
		sbp.clickOnProductCheckoutIcon();

		// click on refund button after validation
		sbp.refundHeaderValidation(BaseTest.platform);
		sbp.clickOnRefundBTNicon();

		// Invoice amount and refund amount validation in refund popup
		String invoiceAmountInRefundPopup = sbp.fetchInvoiceAmountInRefundPopup(BaseTest.platform);
		String refundAmountInRefundPopup = sbp.fetchRefundAmountInRefundPopup(BaseTest.platform);

		Assert.assertEquals(invoiceAmountInRefundPopup, actualInvoiceAmnt);
		Assert.assertEquals(refundAmountInRefundPopup, SalesReturnAmount);

		// click on cash refund option
		sbp.walletHeaderValidation(BaseTest.platform);
		sbp.clickOnWalletBTNicon();

		String informationPopupPrice = sbp.fetchReturnWalletPriceInInformationPopup();
		
		System.out.println("price of Wallet value" +informationPopupPrice);

		// price validation in inforamtion popup
		Assert.assertEquals(informationPopupPrice, SalesReturnAmount);

		// click on OK in information popup
		sbp.clickOnInformationPopupYesBTN();

		String payableAmnt = rcp.fetchPayalbleAmnt(BaseTest.platform);
		Assert.assertEquals(payableAmnt, SalesReturnAmount);

		// click on next return icon
		rcp.clickOnNextReturnIcon();

		// click on back icon
		slp.clickOnSalesReturnsBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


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
		String stock1 = invBp.fetchProductStock(BaseTest.platform);

		// stock validation
		try {
			Assert.assertEquals(actualAddedStock, stock1);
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

		// Signout JB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		//srutil.stopRecording("invoice refresh");
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
