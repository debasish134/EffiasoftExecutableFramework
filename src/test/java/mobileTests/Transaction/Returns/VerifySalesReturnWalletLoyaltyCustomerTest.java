package mobileTests.Transaction.Returns;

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
import mobilePages.Registration.SignInPage;
import mobilePages.Reports.WalletAmountByCustomer.WalletAmountByCustomerPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.SalesReturns.ReturnCompletedPage;
import mobilePages.Transaction.SalesReturns.SalesReturnBillingPage;
import mobilePages.Transaction.SalesReturns.SalesReturnsListPage;
import mobilePages.Transaction.SalesReturns.SelectInvoicePage;
import mobileTests.Transaction.Invoices.VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest;
import mobileTests.Transaction.Invoices.VerifySalesInvoiceCreationTest;
import mobileTests.Transaction.Orders.VerifyDineInOrderWithKOTAndStockTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifySalesReturnWalletLoyaltyCustomerTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	String CustomermobileNo = "";
	int newValue;
	String CustomerFIrstname="";
	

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
	CustomerListPage clp;
	CustomerCreationPage crp;
	InventoryAdjustmentBillingScreen invBp;
	WalletAmountByCustomerPage walletAmountByCustomerPage;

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
		clp = new CustomerListPage();
		crp = new CustomerCreationPage();
		invBp = new InventoryAdjustmentBillingScreen();
		walletAmountByCustomerPage = new WalletAmountByCustomerPage();

		// srutil.startRecording();
	}

	@Test(priority = 1)
	public void validateSalesReturnsCreationTest() throws Exception {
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

		// click on menu icon
		dbp.clickOnMenu();

		// click on customer feature
		dbp.clickOnCustomerFeature();

		// click on customer add icon
		clp.clickOnCustomerAddIcon();

		// Enter customer first name
		crp.CustomerFirstnameHeaderValidation(BaseTest.platform);
		CustomerFIrstname = wutil.genearteRandomFirstname();
		crp.enterDataIntoCustomerFirstnameField(CustomerFIrstname);// consumer

		// scroll to mobile No field and enter mobile No into text field
		String CustomermobileNo = WebDriverUtility.generateRandomMobileNumber();
		crp.CustomerMobileNoHeaderValidation(BaseTest.platform);
		crp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		// click on save icon
		crp.clickSaveIcon();

		// click on back icon
		clp.clickOnCustomerBackIcon();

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

		ibp.enterDataIntocustomerSearchBarField(CustomermobileNo);
		ibp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platform);

		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platform);
		// ibp.clickOnPaymentEnterIconWithTap();
		//ibp.tapCustomKeyboardKey("enter");
		ibp.clickOnNumberPadEnter();

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platform);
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

		sbp.enterDataProductSearchiconField(productcode);
		int k;
		for (k = 0; k <= 1; k++) {
			sbp.addProductIntoCart(productname,BaseTest.platform);
		}

		int retnAmnt = unitprice * k;
		String SalesReturnAmount = String.valueOf(retnAmnt);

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

		// click on menu icon
		dbp.clickOnMenu();

		// click on customer feature
		dbp.clickOnCustomerFeature();

		// click on search icon
		clp.clickOnCustomerSearchIcon();

		// Enter customer name into search bar
		clp.enterDataIntoSearchBarField(CustomermobileNo);

		// select customer from the list
		clp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platform);

		// scroll to available wallet amount
		wutil.scrollToElementByText("Available wallet amount", DriverManager.getMobileDriver());

		// validate the wallet amount
		String expectedWalletAmnt = clp.fetchAvailableAmountFromCustomerScreen(BaseTest.platform);
		newValue = Integer.parseInt(expectedWalletAmnt);
		Assert.assertEquals(SalesReturnAmount, expectedWalletAmnt);

		// click on back icon
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// validate wallet amount in the reports
		dbp.clickOnMenu();
		dbp.ClickWalletAmountByCustomerfeature();
		String walletAmnt = walletAmountByCustomerPage.fetchAvailableAmountFromReportScreen(CustomerFIrstname);
		Assert.assertEquals(SalesReturnAmount, walletAmnt);
		walletAmountByCustomerPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// Signout JB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	@Test(priority = 2,dependsOnMethods = "validateSalesReturnsCreationTest")
	public void validateExchangeInvoiceWalletLoyaltyCustomerTest() throws Exception {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		// Create product with mandatory details
		int unitprice = 20;
		String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 1) + randomChracter;
		String productcode = wutil.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);
		// pcp.clickOnSaveIcon();

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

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

		ibp.enterDataIntocustomerSearchBarField(CustomermobileNo);
		ibp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platform);

		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platform);
		// ibp.clickOnPaymentEnterIconWithTap();
		//ibp.tapCustomKeyboardKey("enter");
		ibp.clickOnNumberPadEnter();

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platform);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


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
		String actualAddedStock = String.valueOf(j);

		// stock validation
		Assert.assertEquals("-" + actualAddedStock, stock1);
		BaseTest.getLogger(VerifyDineInOrderWithKOTAndStockTest.class)
				.info(className + "-" + "sales stock deduct into product");
		// click on back icon
		invBp.clickOnBackIcon();

		// ============================//

		// click on menu button
		dbp.clickOnMenu();

		// Click on Estimation feature
		dbp.ClickSalesReturnsfeature();

		// click on Estimation creation Add icon
		slp.clickOnSalesReturnsAddIcon();

		// search invoice and select invoice
		sip.clickOnSearchIcon(BaseTest.platform);

		sip.enterDataIntoSearchbarField(invNo);
		sip.clickOnSearchedInvoice(invNo,BaseTest.platform);

		// addd product into cart
		sbp.clickOnSalesReturnProductSearchIcon();

		sbp.enterDataProductSearchiconField(productcode);
		int k;
		for (k = 0; k <= 1; k++) {
			sbp.addProductIntoCart(productname,BaseTest.platform);
		}

		int retnAmnt = unitprice * k;
		String SalesReturnAmount = String.valueOf(retnAmnt);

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
		sbp.exchangeHeaderValidation(BaseTest.platform);
		sbp.clickOnExchangeBTNicon();

		// fetch exchange limit from the exchange amount popup
		String exchangeLimit = sbp.fetchExchangeLimitInExchangeAmountPopup(BaseTest.platform);

		// Exhange limit validation
		Assert.assertEquals(exchangeLimit, SalesReturnAmount);

		// click on ok button
		sbp.clickOnInformationPopupOkBTN();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);

		int l;
		for (l = 0; l <= 2; l++) {
			ibp.addProductIntoCart(productname,BaseTest.platform);
		}
		int RetnAmnt = Integer.parseInt(SalesReturnAmount);
		int Amnt = (unitprice * l) - RetnAmnt;

		String exchangeAmnt = String.valueOf(unitprice * l);

		// fetch exchange limit
		String exchangeLimit1 = ibp.fetchExchangeLimit(BaseTest.platform);
		Assert.assertEquals(exchangeLimit, exchangeLimit1);
		BaseTest.getLogger(VerifySalesInvoiceCreationTest.class)
				.info(className + "-" + " exchange limit price matching");

		// fetch product price and do validation
		String ExchangeinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);

		Assert.assertEquals(exchangeAmnt, ExchangeinvoicePrice);
		BaseTest.getLogger(VerifySalesInvoiceCreationTest.class)
				.info(className + "-" + "Product price and exchange invoice price matching");

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// fetch grandtotal Amount after exchange limit
		String grandTotal = ibp.fetchGrandTotalPriceAfterExchangelimit();
		String finalAmntFterExchangePrice = String.valueOf(Amnt);
		Assert.assertEquals(grandTotal, finalAmntFterExchangePrice);
		// Complete the payment
		ibp.selectPaymentMode("Redeem",BaseTest.platform);
		ibp.enterRedeemAmountIntoTextField(finalAmntFterExchangePrice);
		ibp.tapCustomKeyboardKey("enter");

		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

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
		String stock = invBp.fetchProductStock(BaseTest.platform);

		String finalstock = String.valueOf(l - j);

		// stock validation

		Assert.assertEquals("-" + finalstock, stock);
		BaseTest.getLogger(VerifyDineInOrderWithKOTAndStockTest.class)
				.info(className + "-" + "sales stock deduct into product");

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on customer feature
		dbp.clickOnCustomerFeature();

		// click on search icon
		clp.clickOnCustomerSearchIcon();

		// Enter customer name into search bar
		clp.enterDataIntoSearchBarField(CustomermobileNo);

		// select customer from the list
		clp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platform);

		// scroll to available wallet amount
		wutil.scrollToElementByText("Available wallet amount", DriverManager.getMobileDriver());

		// Object newAvailableWalletBalance =
		// expectedWalletAmnt-finalAmntFterExchangePrice;
		int AvailableWalletBalance = newValue - Amnt;
		String newAvailableWalletBalance = String.valueOf(AvailableWalletBalance);

		// validate the wallet amount
		String expectedWalletAmnt1 = clp.fetchAvailableAmountFromCustomerScreen(BaseTest.platform);
		Assert.assertEquals(newAvailableWalletBalance, expectedWalletAmnt1);

		// click on back icon
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// validate wallet amount in the reports
		dbp.clickOnMenu();
		dbp.ClickWalletAmountByCustomerfeature();
		String walletAmnt = walletAmountByCustomerPage.fetchAvailableAmountFromReportScreen(CustomerFIrstname);
		Assert.assertEquals(newAvailableWalletBalance, walletAmnt);
		walletAmountByCustomerPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// Signout JB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		// srutil.stopRecording("walletAmountBycustomer");
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
