package mobileTests.Transaction.Returns;

import static org.testng.Assert.assertEquals;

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

public class VerifyExchangeInvoiceStockTest extends BaseTest {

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
	CustomerCreationPage customerCreationPage;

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
		customerCreationPage= new CustomerCreationPage();

		srutil.startRecording();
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
		AssertJUnit.assertEquals(actualAddedStock, expectedStock);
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
			ibp.addProductIntoCart(productname, BaseTest.platform);
		}
		int amnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(amnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);

		try {
			AssertJUnit.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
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
		
		ibp.clickonRuntimeCustomerAddBtn();
		String customerName=randomChracter;
		String custmobile =WebDriverUtility.generateRandomMobileNumber();
		
		customerCreationPage.addNewCustomer(customerName, custmobile);

		// search customer
		// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
		// 4);
		//String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		//ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		//ibp.clickOnSearchedCustomer(customerMobileNo,BaseTest.platform);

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
		
		sip.enterDataIntoSearchbarField(invNo);
		sip.clickOnSearchedInvoice(invNo, BaseTest.platform);
		

		// addd product into cart
		sbp.clickOnSalesReturnProductSearchIcon();
		
		sbp.enterDataProductSearchiconField(productcode);
		int k;
		for (k = 0; k <= 1; k++) {
			sbp.addProductIntoCart(productname, BaseTest.platform);
		}

		int retnAmnt = unitprice * k;
		String SalesReturnAmount = String.valueOf(retnAmnt);

		String ExpectedreturnAmnt = sbp.fetchSalesReturnInvoicePrice(BaseTest.platform);

		try {
			AssertJUnit.assertEquals(SalesReturnAmount, ExpectedreturnAmnt);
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
		
		System.out.println("Exchange limit price "+exchangeLimit );

		// Exhange limit validation
		AssertJUnit.assertEquals(exchangeLimit, SalesReturnAmount);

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
		System.out.println("exhange limit is " +exchangeLimit1);
	     assertEquals(exchangeLimit, exchangeLimit1);
		BaseTest.getLogger(VerifySalesInvoiceCreationTest.class)
				.info(className + "-" + " exchange limit price matching");

		// fetch product price and do validation
		String ExchangeinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);

		AssertJUnit.assertEquals(exchangeAmnt, ExchangeinvoicePrice);
		BaseTest.getLogger(VerifySalesInvoiceCreationTest.class)
				.info(className + "-" + "Product price and exchange invoice price matching");

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		//fetch grandtotal Amount after exchange limit
		float grandTotal = ibp.fetchGrandTotal(BaseTest.platform);
		String finalAmntFterExchangePrice = String.valueOf(Amnt+0.0);
		AssertJUnit.assertEquals(String.valueOf(grandTotal), finalAmntFterExchangePrice);
		
		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platform);
		// ibp.clickOnPaymentEnterIconWithTap();
		//ibp.tapCustomKeyboardKey("enter");
		ibp.clickOnNumberPadEnter();

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber();
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickOnDoneButton();
		invcp.clickFeedbackSubmitBTN();

		// click on back icon
		for(i=0; i<=1; i++) {
		slp.clickOnSalesReturnsBackIcon();
		}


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
		
		String finalstock = String.valueOf(l-i);

		// stock validation
		try {
			AssertJUnit.assertEquals("-"+finalstock, stock1);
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
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
