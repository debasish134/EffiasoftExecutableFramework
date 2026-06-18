package mobileTests.Master.Loyalty;

import org.testng.AssertJUnit;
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
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobileTests.Transaction.Invoices.VerifyDepartmentProductMappingInvoiceKOTDepartmentDisplayTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyLoyaltyRuleCustomerInvoiceAndAmountTest extends BaseTest {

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
	}

	@Test
	public void validateLoyaltyRuleCustomerInvoiceAndAmountTest() throws Exception {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		// Create product with mandatory details
		//int unitprice = wutil.random();
		int unitprice =200;
		String productcode = wutil.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);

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
		String CustomerFIrstname = wutil.genearteRandomFirstname();
		crp.enterDataIntoCustomerFirstnameField(CustomerFIrstname);// consumer

		// scroll to mobile No field and enter mobile No into text field
		String CustomermobileNo = WebDriverUtility.generateRandomMobileNumber();
		crp.CustomerMobileNoHeaderValidation(BaseTest.platform);
		crp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		// click on save icon
		crp.clickSaveIcon();

		// click on search icon
		clp.clickOnCustomerSearchIcon();

		// Enter customer name into search bar
		clp.enterDataIntoSearchBarField(CustomermobileNo);

		// select customer from the list
		clp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platform);

		// get sales amount
		String customerSaleAmnt = clp.fetchCustomerSaleAmnt();

		// click on back icon
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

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

		// search customer
		ibp.enterDataIntocustomerSearchBarField(CustomermobileNo);
		ibp.clickOnSearchedCustomer(CustomermobileNo, BaseTest.platform);

		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platform);
		// ibp.clickOnPaymentEnterIconWithTap();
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

		String loyaltyPoint = clp.loyaltyPointsCalculation(amnt, customerSaleAmnt);

		// wait for auto sync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		//dbp.clickOnMenu();

		// click on customer feature
		dbp.clickOnCustomerFeature();

		// click on search icon
		clp.clickOnCustomerSearchIcon();

		// Enter customer name into search bar
		clp.enterDataIntoSearchBarField(CustomermobileNo);

		// select customer from the list
		clp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platform);

		// scroll to available wallet amount
		wutil.scrollByText("Available wallet amount", DriverManager.getMobileDriver(),BaseTest.platform);

		// validate the wallet amount
		String expectedWalletAmnt = clp.fetchAvailableAmountFromCustomerScreen(BaseTest.platform);
		// newValue = Integer.parseInt(expectedWalletAmnt);
		AssertJUnit.assertEquals(loyaltyPoint, expectedWalletAmnt);

		// click on back icon
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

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
