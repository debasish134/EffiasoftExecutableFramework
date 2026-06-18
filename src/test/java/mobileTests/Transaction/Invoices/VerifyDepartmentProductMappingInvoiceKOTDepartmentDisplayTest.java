package mobileTests.Transaction.Invoices;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Departments.DepartmentCreationPage;
import mobilePages.Master.Departments.DepartmentListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Estimations.EstimationBillingPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.KitchenOrders.KitchenOrdersPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCreationPage pcp;
	ProductListPage pls;
	InventoryAdjustmentBillingScreen invBp;
	InvoiceBillingPage ibp;
	InvoiceCompletedPage invcp;
	InvoiceListPage invlp;
	DepartmentListPage dlp;
	DepartmentCreationPage dcp;
	KitchenOrdersPage kop;
	EstimationBillingPage ebp;

	AndroidDriver androidDriver;
	@BeforeMethod
	public void before() {
		//androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		pcp = new ProductCreationPage();
		pls = new ProductListPage();
		invBp = new InventoryAdjustmentBillingScreen();
		ibp = new InvoiceBillingPage();
		invcp = new InvoiceCompletedPage();
		invlp = new InvoiceListPage();
		dlp = new DepartmentListPage();
		dcp = new DepartmentCreationPage();
		kop=new KitchenOrdersPage();
		ebp= new 	EstimationBillingPage ();


	}

	@Test
	public void validateModifierProductInvoiceAndStockValidation() throws Exception {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to department feature and click on that
		dbp.clickOnDepartmentFeature(BaseTest.platformType);

		// click on department creation add icon
		dlp.clickOnDepartmentAddIcon();

		// Validate department name header
		dcp.departmentHeaderValidation(BaseTest.platform);

		// Enter department name into text field
		String productDepartmentname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 1)
				+ wutil.randomString(2);

		dcp.enterDataIntoDepartmentnameField(productDepartmentname);

		// click on department save icon
		dcp.clickDepartmentSaveIcon();

		// click on back icon from department list screen
		dlp.clickOnDepartmentBackIcon();

		// click on menu
		dbp.clickOnMenu();
		
		dbp.swipe("down", DriverManager.getMobileDriver());

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;

		// create a product with department mapping
		pcp.newproductCreationWithMandatoryDetailsWithDepartment(productname, productcode, "Default",
				productDepartmentname, unitprice);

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

		int invoiceAmnt = unitprice * i;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		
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
		ebp.clickOnAddNewCustomerBtn();
		String[] customerData = ibp.randomCustomer();
		ibp.addNewRandomCustomer(customerData[0], customerData[1], BaseTest.platform);

		// search customer
		// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
		// 4);
		//String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		//ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		//ibp.clickOnSearchedCustomer(customerMobileNo);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platform);
		// ibp.clickOnPaymentEnterIconWithTap();
		//ibp.tapCustomKeyboardKey("enter");u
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
		
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));


		// click on menu icon
		dbp.clickOnMenu();
		
		//click on kitchen order feature
		dbp.clickOnKitchenOrderFeature();
		
		//fetch webview context
		//String context = kop.getContext();
		
		//swicth to web view
		//androidDriver.context(context);
		
		//BaseTest.getLogger(VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest.class).info(className+"-"+context);
		
		//click on department
		kop.clickOndepartmenticon();
		
		//department validation
		kop.departmentValidationInKOT(productDepartmentname, BaseTest.platform);
		
		//click on kitchen order back icon
		kop.clickOnKitchOrderBackIcon();
		
		//click on menu
		dbp.clickOnMenu();
				
		//signoutJB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		
		
		

		
		

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
