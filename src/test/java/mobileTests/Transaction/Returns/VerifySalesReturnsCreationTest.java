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
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.SalesReturns.ReturnCompletedPage;
import mobilePages.Transaction.SalesReturns.SalesReturnBillingPage;
import mobilePages.Transaction.SalesReturns.SalesReturnsListPage;
import mobilePages.Transaction.SalesReturns.SelectInvoicePage;
import mobileTests.Transaction.Invoices.VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifySalesReturnsCreationTest extends BaseTest {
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
		srutil.startRecording();
	}

	@Test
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
		//pcp.clickOnSaveIcon();

		// click on backicon in product preview screen
		//pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			ibp.addProductIntoCart(productname, BaseTest.platform);
		}
		int amnt=unitprice * i;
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

//Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

//click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();
		ibp.clickOnNewCustomer();

		// generating customer data
		String[] customerData = ibp.randomCustomer();
		ibp.addNewRandomCustomer(customerData[0], customerData[1], BaseTest.platform);

//search customer
		// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
		// 4);
		//String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		//ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		//ibp.clickOnSearchedCustomer(customerMobileNo);

//Complete the payment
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
		sip.clickOnSearchedInvoice(invNo,BaseTest.platform);
		

		// addd product into cart
		sbp.clickOnSalesReturnProductSearchIcon();
		sbp.enterDataProductSearchiconField(productcode);
		int j;
		for ( j = 0; j <= 1; j++) {
			sbp.addProductIntoCart(productname,BaseTest.platform);
		}
		
		int retnAmnt=unitprice*j;
		String SalesReturnAmount=String.valueOf(retnAmnt);
		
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
		
		//Invoice amount and refund amount validation in refund popup
		String invoiceAmountInRefundPopup=sbp.fetchInvoiceAmountInRefundPopup(BaseTest.platform);
		String refundAmountInRefundPopup=sbp.fetchRefundAmountInRefundPopup(BaseTest.platform);
		
		Assert.assertEquals(invoiceAmountInRefundPopup, actualInvoiceAmnt);
		Assert.assertEquals(refundAmountInRefundPopup, SalesReturnAmount);
		
		// click on cash refund option
		sbp.cashHeaderValidation(BaseTest.platform);
		sbp.clickOnCashBTNicon();
		
		String informationPopupPrice = sbp.fetchReturnPriceInInformationPopup(BaseTest.platform);
		
		//price validation in inforamtion popup
		Assert.assertEquals(informationPopupPrice, SalesReturnAmount);
		
		
		
		// click on OK in information popup
		sbp.clickOnInformationPopupYesBTN();
		
		String payableAmnt=rcp.fetchPayalbleAmnt(BaseTest.platform);
		Assert.assertEquals(payableAmnt, SalesReturnAmount);

		// click on next return icon
		rcp.clickOnNextReturnIcon();

		// click on back icon
		slp.clickOnSalesReturnsBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// Signout JB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		srutil.stopRecording("invoice refresh");
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
