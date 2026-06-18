package mobileTests.Transaction.Invoices;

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
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.KitchenOrders.KitchenOrdersPage;
import mobileTests.Transaction.VerifyPurchaseInvoiceCreationTest;
import mobileTests.Transaction.VerifyPurchaseInvoiceEditAndStockvalidationTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyProductCustomerExpandProductDueInvoiceEditAndUpdateKOTTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;

	ProductCreationPage pcp;
	ProductListPage pls;
	CustomerListPage clp;
	CustomerCreationPage crp;
	InvoiceBillingPage ibp;
	InvoiceCompletedPage invcp;
	InvoiceListPage invlp;
	InventoryAdjustmentBillingScreen invBp;
	KitchenOrdersPage kop;

	//private String invoiceQunatitywithoutSrikeOff;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();

		pcp = new ProductCreationPage();

		pls = new ProductListPage();

		clp = new CustomerListPage();
		crp = new CustomerCreationPage();

		ibp = new InvoiceBillingPage();

		invcp = new InvoiceCompletedPage();

		invlp = new InvoiceListPage();
		invBp = new InventoryAdjustmentBillingScreen();
		kop = new KitchenOrdersPage();
		// srutil.startRecording();
	}

	@Test
	public void validateProductCustomerExpandProductDueInvoiceEditAndUpdateKOT() throws Exception {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		int unitprice = wutil.random();
		String productcode = wutil.generateRandomProductCode();
		String productname = wutil.getRandomDishName();

		// create a product with department mapping
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);

		// click on backicon in product preview screen
	//	pcp.clickOnBackIconInProductPreview();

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
		// String CustomerFIrstname = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "consumer", 1, 1) + randomChracter;
		String CustomerFIrstname = wutil.genearteRandomFirstname();
		crp.enterDataIntoCustomerFirstnameField(CustomerFIrstname);// consumer
		String custNum = WebDriverUtility.generateRandomMobileNumber();
		crp.clickOnReturnButton();
		crp.clickOnReturnButton();
		wutil.scrollByText("Mobile No",DriverManager.getMobileDriver() , BaseTest.platform);


		// scroll to mobile No
		// wutil.scrollToElementByText("", DriverManager.getMobileDriver());
		// Enter Mobile number
		// String CustomermobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "consumer", 1, 5) + wutil.random();
		String CustomermobileNo = WebDriverUtility.generateRandomMobileNumber();
		crp.CustomerMobileNoHeaderValidation(BaseTest.platform);
		crp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		crp.clickSaveIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platform);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		int invoiceAmnt = unitprice * j;
		//ibp.clickOnMinusIconToDecreaseProductInModifyScreen();
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		// String invoiceQunatity = String.valueOf(j);

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platform);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(className + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch",e);
			throw e;
		}
       invBp.clickOnReturnButtonOnKeypad();
		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// search customer

		ibp.enterDataIntocustomerSearchBarField(CustomermobileNo);
		ibp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platform);

		// select payment mode
		// Complete the payment
		ibp.selectPaymentMode("On Account",BaseTest.platform);
		ibp.clickBalanceDueOkPopupBtn();

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platform);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// click on menu icon
		dbp.clickOnMenu();

		// click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();

		// validate KOT
		String actual1 = kop.kotListCustomerName(CustomerFIrstname, BaseTest.platform);
		
		System.out.println("customer name is " +CustomerFIrstname );

        System.out.println("fetched customer name is " +actual1 );
		try {
			Assert.assertEquals(actual1, CustomerFIrstname);
			BaseTest.getLogger(VerifyProductCustomerHoldInvoiceKOTRecallAndUpdateTest.class)
					.info("due Invoice KOt is  displaying");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("due Invoice KOT record reflecting in Kitchen order screen ",e);
			throw e;
		}

		// click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on search icon and search created invoice
		invlp.clickOnSearchIcon();
		invlp.enterDataIntoSearchbarField(invNo);
		
		//click on searched sales invoice
		invlp.clickOnSearchedSalesInvoice(invNo);

		// edit header validation and click on Edit
		invlp.editHeaderValidation();
		invlp.clickOnDueEditicon();

		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platform);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int i;
		for (i = 0; i < 1; i++) {
			ibp.clickOnMinusIconToDecreaseProductInModifyScreen();
		}

		int invoiceAmnt1 = unitprice * i;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);
		String invoiceQunatitywithSrikeOff = String.valueOf(i);
		int strk = j-i;
		String InvoiceQuantityWithoutStrikeOff=String.valueOf(strk);

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platform);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(className + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch",e);
			throw e;
		}

		// click on checkout icon
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// search customer
		//ibp.enterDataIntocustomerSearchBarField(CustomermobileNo);
		//ibp.clickOnSearchedCustomer(CustomermobileNo);

		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platform);
		// ibp.clickOnPaymentEnterIconWithTap();
		//ibp.tapCustomKeyboardKey("enter");
		ibp.clickOnNumberPadEnter();
		
		//joining bouns validation 
		//ibp.joiningBonus(String.valueOf(invoiceAmnt1));

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber();
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickOnDoneButton();
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		// ibp.clickOnInvoiceBackIcon();
		invlp.clickOnInvoiceBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		
		// click on menu icon
		dbp.clickOnMenu();
				
		//click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();
		
		//fetch updated product stock
		//String KotProductQuantitywithoutstrikeOff = kop.fetchedUpdatedKOTWithoutStrikeOffProductQuantity(CustomerFIrstname, InvoiceQuantityWithoutStrikeOff);
		//String KotProductQuantityWithStrikeOff = kop.fetchedUpdatedKOTWithStrikeOffProductQuantity(CustomerFIrstname, invoiceQunatitywithSrikeOff);

		
	/*	//KOt validation withoutout strike off
		try {
			Assert.assertEquals(KotProductQuantitywithoutstrikeOff,InvoiceQuantityWithoutStrikeOff);
			BaseTest.getLogger(VerifyProductCustomerHoldInvoiceKOTRecallAndUpdateTest.class).info("due edit Invoice KOt product quantity matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("due edit Invoice KOt product quantity mis match");
		}
		
		//KOT validation With Strike off
		try {
			Assert.assertEquals(KotProductQuantityWithStrikeOff,invoiceQunatitywithSrikeOff);
			BaseTest.getLogger(VerifyProductCustomerHoldInvoiceKOTRecallAndUpdateTest.class).info("due edit Invoice KOt product quantity matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("due edit Invoice KOt product quantity mis match");
		}*/
		
		try {
			Assert.assertEquals(actual1, CustomerFIrstname);
			BaseTest.getLogger(VerifyProductCustomerHoldInvoiceKOTRecallAndUpdateTest.class)
					.info("due Invoice KOt is  displaying");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("due Invoice KOT record reflecting in Kitchen order screen ",e);
			throw e;
		}
		
		
		//click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		
		// click on menu icon
		dbp.clickOnMenu();
		
		//click on inventory Adjustment
		dbp.ClickOnInventoryFeature();
		
		//select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
		
		//search product 
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);
		
		//get product stock 
		String stock1 = invBp.fetchProductStock(BaseTest.platform);
		
		
		
		//stock validation
		try {
			Assert.assertEquals("-"+InvoiceQuantityWithoutStrikeOff, stock1);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class).info(className+"-"+"sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"Stock mismathced",e);
			throw e;
			
			
			
		}
		
		//click on back icon
		invBp.clickOnBackIcon();
		
		//click on menu
		dbp.clickOnMenu();
				
		//signoutJB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		
		

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		// srutil.stopRecording("Hold Invoice KOT");
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
