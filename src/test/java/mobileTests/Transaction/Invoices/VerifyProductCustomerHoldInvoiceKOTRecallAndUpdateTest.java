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
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyProductCustomerHoldInvoiceKOTRecallAndUpdateTest extends BaseTest {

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
	public void validateProductCustomerHoldInvoiceKOTRecallAndUpdate() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;

		// create a product with department mapping
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on customer feature
		dbp.clickOnCustomerFeature();

		// click on customer add icon
		clp.clickOnCustomerAddIcon();

		// Enter customer first name
		crp.CustomerFirstnameHeaderValidation(BaseTest.platformType);
		// String CustomerFIrstname = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "consumer", 1, 1) + randomChracter;
		String CustomerFIrstname = wutil.genearteRandomFirstname();
		crp.enterDataIntoCustomerFirstnameField(CustomerFIrstname);// consumer

		// scroll to mobile No
		// wutil.scrollToElementByText("", DriverManager.getMobileDriver());
		// Enter Mobile number
		String CustomermobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 5) + wutil.random();
		crp.CustomerMobileNoHeaderValidation(BaseTest.platformType);
		crp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		crp.clickSaveIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		// wutil.scrollToElementByText(productname, DriverManager.getMobileDriver());
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname,BaseTest.platformType);
		}

		int k = i - i;
		String currentStock = String.valueOf(k);
		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		// click on hold
		ibp.clickOnHoldIcon();

		// click on back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(className + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();

		// validate KOT
		String actual = kop.kotListCustomerName(CustomerFIrstname,BaseTest.platformType);

		try {
			Assert.assertNotSame(actual, CustomerFIrstname);
			BaseTest.getLogger(VerifyProductCustomerHoldInvoiceKOTRecallAndUpdateTest.class)
					.info("Hold Invoice KOt is not displaying");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Hold Invoice KOT record reflecting in Kitchen order screen ", e);
			throw e;
		}

		// click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click hold invoice
		invlp.clickOnRecentPlacedHoldSalesInvoice();

		// edit header validation and click on Edit
		invlp.editHeaderValidation();
		invlp.clickOnEditicon();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		// wutil.scrollToElementByText(productname, DriverManager.getMobileDriver());
		int j;
		for (j = 0; j < 1; j++) {
			ibp.addProductIntoCart(productname,BaseTest.platformType);
		}
		int salesquantity = i + j;
		String invQuantity = String.valueOf(salesquantity);
		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// search customer
		// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
		// 4);
		// String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "data", 1, 4);
		ibp.enterDataIntocustomerSearchBarField(CustomermobileNo);
		ibp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// joining bouns validation
		// ibp.joiningBonus(invQuantity);

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		// ibp.clickOnInvoiceBackIcon();
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();

		// validate KOT
		String actual1 = kop.kotListCustomerName(CustomerFIrstname,BaseTest.platformType);

		try {
			Assert.assertEquals(actual1, CustomerFIrstname);
			BaseTest.getLogger(VerifyProductCustomerHoldInvoiceKOTRecallAndUpdateTest.class)
					.info("Hold Invoice KOt is  displaying");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Hold Invoice KOT record is not reflecting in Kitchen order screen ", e);
			throw e;
		}

		// click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();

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
		String stock1 = invBp.fetchProductStock(BaseTest.platformType);

		// stock validation
		try {
			Assert.assertEquals("-" + invQuantity, stock1);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(className + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Stock mismathced", e);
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
		// srutil.stopRecording("Hold Invoice KOT");
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
