package mobileTests.Transaction.Orders;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Agents.AgentsListPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.Discount.DiscountCreationPage;
import mobilePages.Master.Discount.DiscountListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Settinigs.AppSettings.AppSettingsPage;
import mobilePages.Transaction.DeliveryOrders.DeliveryOrdersPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobileTests.Transaction.VerifyPurchaseInvoiceCreationTest;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class Pos_SalesOrderTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	OrdersListPage olp;
	OrdersBillingPage obp;
	CustomerCreationPage ccp;
	CustomerListPage clp;
	InvoiceBillingPage ibp;
	ProductCreationPage pcp;
	ProductListPage plp;
	InvoiceListPage invlp;
	InventoryAdjustmentBillingScreen invBp;
	InvoiceCompletedPage invcp;
	DeliveryOrdersPage deliveryOrdersPage;
	AgentsListPage agentsListPage;
	ProductCategoriesListPage pclp;
	ProductCategoryCreationPage pccp;
	DiscountCreationPage dcp;
	DiscountListPage dlp;
	AppSettingsPage aps;

	@Parameters("platformType")
	@BeforeMethod
	public void before(String platformType) {

		if (platformType.equalsIgnoreCase("android")) {

			// AndroidDriver androidDriver = (AndroidDriver)
			// DriverManager.getMobileDriver();
			putil = new PropertyFileUtility();
			// androidDriver.activateApp(putil.getPropertyFileData("androidApppackage",
			// IpathConstant.propertyFIlepath));
//			DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
//					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
//					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));

			wutil = new WebDriverUtility();
			eutil = new ExcelFileUtility();
			sp = new SignInPage();
			dbp = new DashboardPage();
			olp = new OrdersListPage();
			obp = new OrdersBillingPage();
			ccp = new CustomerCreationPage();
			pcp = new ProductCreationPage();
			clp = new CustomerListPage();
			ibp = new InvoiceBillingPage();
			plp = new ProductListPage();
			invlp = new InvoiceListPage();
			invBp = new InventoryAdjustmentBillingScreen();
			invcp = new InvoiceCompletedPage();
			deliveryOrdersPage = new DeliveryOrdersPage();
			agentsListPage = new AgentsListPage();
			pclp = new ProductCategoriesListPage();

			pccp = new ProductCategoryCreationPage();
			dcp = new DiscountCreationPage();
			dlp = new DiscountListPage();
			aps = new AppSettingsPage();

		} else {

		}

	}

//1
	@Parameters("platformType")
	@Test(priority = 1)
	public void orderCreationWith_B2B_andConvertIntoInvoice_ForTakeAwayOrder(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(companyName);
			olp.verifyOrderStatus(companyName, "Take Away");
			olp.clickOnSFirstOrder();
			// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();

			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

//2
	@Parameters("platformType")
	@Test(priority = 2)
	public void orderCreationWith_B2C_andConvertIntoInvoice_ForTakeAwayOrder(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerName);
			olp.verifyOrderStatus(customerName, "Take Away");
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);

			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");

			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();

			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

//3
	@Parameters("platformType")
	@Test(priority = 3)
	public void orderCreation_Without_Customer_andConvertIntoInvoice_ForTakeAwayOrder(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu

			dbp.clickOnMenu();

			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 4
	@Parameters("platformType")
	@Test(priority = 89)
	public void orderCreationWith_ExistingB2C_andConvertIntoInvoice_ForTakeAwayOrder(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerMobileNo);
			// olp.verifyOrderStatus(customerMobileNo, "Take Away");
			olp.clickOnSearchedFirstOrder();
			// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

//5
	@Parameters("platformType")
	@Test(priority = 90)
	public void orderCreationWith_ExistingB2B_andConvertIntoInvoice_ForTakeAwayOrder(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			ibp.clickOnBusinessCustomerSection();
			ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerMobileNo);
			// olp.verifyOrderStatus(customerMobileNo, "Take Away");
			olp.clickOnSearchedFirstOrder();
			// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

//6
	@Parameters("platformType")
	@Test(priority = 6)
	public void orderCreationWith_B2B_BusinessandConvertIntoInvoice_ForHomeDeliveryOrder(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();

			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeAddNewCustomerBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String pincode = "908900";
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2BBusiness",
					MobileNo);
			obp.createRuntimeBusinesswithMandatoryDetailsForHomeDelivery(companyName, MobileNo, pincode,
					BaseTest.platformType);
			// obp.clickOnProceedButton(BaseTest.platformType);
			// obp.clickOnProceedButton(BaseTest.platformType);
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			ibp.clickOnNextButtonForHomeDelivery();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();

			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agent = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			dbp.clickOnMenu();
			// clikc on delivery order
			dbp.clickDeliveryOrderFeature();
			// click on ready to deliver button
			deliveryOrdersPage.clickOnReadyToDeliverBtn();
			// click on yes button on pop up
			deliveryOrdersPage.clickOnYesBtnOnReadyToDeliver();
			// click on order
			deliveryOrdersPage.clickOnOrder(OrdNo, BaseTest.platformType);
			// click on dispatch
			deliveryOrdersPage.clickOnDispatchButton();
			deliveryOrdersPage.ClickOnYesButtonOnDispatchPopUp();
			// click on delivey person dropdown
			deliveryOrdersPage.clickOnDeliveryPerson();

			// select delivery
			deliveryOrdersPage.enterDataAgentSearchiconField(agent);
			// click on searched agent
			deliveryOrdersPage.clickOnSearchedAgnrt();

			// select the agent
			deliveryOrdersPage.clickOnSaveBtn();

			// fetch invoice
			String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platformType);

			// click on add button
			deliveryOrdersPage.clickOnAddIcon();

			// click on sort
			ibp.clickOnSortingAndActionsIcon();
			// click on collect payment
			ibp.clickOnCollectPayment();
			// click on payment
			ibp.validateAndClickOnPayment(invNo, OrdNo, BaseTest.platformType);

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// click on cash and enter
			ibp.tapCustomKeyboardKey("enter");
			// click on next
			invcp.clickNextInvoiceBTN();
			// fetch inv no
			String inv2 = invcp.fetchInvoiceNumber(BaseTest.platformType);

			// Validating the inv no
			Assert.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyNonAllowNegativeStockHomeDeliveryToInvoiceTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invcp.clickNextInvoiceBTN();
			// Feedback
			invcp.selectStars(2);
			invcp.enterDataIntoFeedbackField("Thank you");
			invcp.clickFeedbackSubmitBTN();

			// click on back on payment
			ibp.clickOnPaymentBackIcon();

			ibp.clickOnInvoiceBackIcon();

			invlp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 7
	@Parameters("platformType")
	@Test(priority = 4)
	public void orderCreationWith_B2C_CustomerandConvertIntoInvoice_ForHomeDeliveryOrder(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();

			obp.clickonRuntimeAddNewCustomerBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String pincode = "908900";
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomer",
					MobileNo);
			obp.createRuntimeCustomerwithMandatoryDetailsForHomeDelivery(companyName, MobileNo, pincode,
					BaseTest.platformType);
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			ibp.clickOnNextButtonForHomeDelivery();
			obp.clickOnOrderBackIcon();

			dbp.clickOnMenu();

			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agent = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			dbp.clickOnMenu();
			// clikc on delivery order
			dbp.clickDeliveryOrderFeature();
			// click on ready to deliver button
			deliveryOrdersPage.clickOnReadyToDeliverBtn();
			// click on yes button on pop up
			deliveryOrdersPage.clickOnYesBtnOnReadyToDeliver();
			// click on order
			deliveryOrdersPage.clickOnOrder(OrdNo, BaseTest.platformType);
			// click on dispatch
			deliveryOrdersPage.clickOnDispatchButton();
			deliveryOrdersPage.ClickOnYesButtonOnDispatchPopUp();

			// click on delivey person dropdown
			deliveryOrdersPage.clickOnDeliveryPerson();

			// select delivery
			deliveryOrdersPage.enterDataAgentSearchiconField(agent);
			// click on searched agent
			deliveryOrdersPage.clickOnSearchedAgnrt();

			// select the agent
			deliveryOrdersPage.clickOnSaveBtn();

			// fetch invoice
			String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platformType);

			// click on add button
			deliveryOrdersPage.clickOnAddIcon();

			// click on sort
			ibp.clickOnSortingAndActionsIcon();
			// click on collect payment
			ibp.clickOnCollectPayment();
			// click on payment
			ibp.validateAndClickOnPayment(invNo, OrdNo, BaseTest.platformType);

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// click on cash and enter
			ibp.tapCustomKeyboardKey("enter");
			// click on next
			invcp.clickNextInvoiceBTN();
			// fetch inv no
			String inv2 = invcp.fetchInvoiceNumber(BaseTest.platformType);

			// Validating the inv no
			Assert.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyNonAllowNegativeStockHomeDeliveryToInvoiceTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invcp.clickNextInvoiceBTN();
			// Feedback
			invcp.selectStars(2);
			invcp.enterDataIntoFeedbackField("Thank you");
			invcp.clickFeedbackSubmitBTN();

			// click on back on payment
			ibp.clickOnPaymentBackIcon();

			ibp.clickOnInvoiceBackIcon();

			invlp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 8
	@Parameters("platformType")
	@Test(priority = 87)
	public void orderCreationWith_Existing_B2B_BusinessandConvertIntoInvoice_ForHomeDeliveryOrder(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();

			obp.clickOnBusinessCustomerSection();

			String customerMobileNo = PropertyFileUtility
					.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BBusiness");
			obp.enterDataIntocustomerSearchBarField(customerMobileNo);
			obp.clickOnSearchedCustomerWithMobilNumber(customerMobileNo);
			// obp.enterArea();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);

			ibp.clickOnNextButtonForHomeDelivery();

			obp.clickOnOrderBackIcon();

			dbp.clickOnMenu();

			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agent = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			dbp.clickOnMenu();
			// clikc on delivery order
			dbp.clickDeliveryOrderFeature();
			// click on ready to deliver button
			deliveryOrdersPage.clickOnReadyToDeliverBtn();
			// click on yes button on pop up
			deliveryOrdersPage.clickOnYesBtnOnReadyToDeliver();
			// click on order
			deliveryOrdersPage.clickOnOrder(OrdNo, BaseTest.platformType);
			// click on dispatch
			deliveryOrdersPage.clickOnDispatchButton();
			deliveryOrdersPage.ClickOnYesButtonOnDispatchPopUp();
			// click on delivey person dropdown
			deliveryOrdersPage.clickOnDeliveryPerson();

			// select delivery
			deliveryOrdersPage.enterDataAgentSearchiconField(agent);
			// click on searched agent
			deliveryOrdersPage.clickOnSearchedAgnrt();

			// select the agent
			deliveryOrdersPage.clickOnSaveBtn();

			// fetch invoice
			String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platformType);

			// click on add button
			deliveryOrdersPage.clickOnAddIcon();

			// click on sort
			ibp.clickOnSortingAndActionsIcon();
			// click on collect payment
			ibp.clickOnCollectPayment();
			// click on payment
			ibp.validateAndClickOnPayment(invNo, OrdNo, BaseTest.platformType);

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// click on cash and enter
			ibp.tapCustomKeyboardKey("enter");
			// click on next
			invcp.clickNextInvoiceBTN();
			// fetch inv no
			String inv2 = invcp.fetchInvoiceNumber(BaseTest.platformType);

			// Validating the inv no
			Assert.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyNonAllowNegativeStockHomeDeliveryToInvoiceTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invcp.clickNextInvoiceBTN();
			// Feedback
			invcp.selectStars(2);
			invcp.enterDataIntoFeedbackField("Thank you");
			invcp.clickFeedbackSubmitBTN();

			// click on back on payment
			ibp.clickOnPaymentBackIcon();

			ibp.clickOnInvoiceBackIcon();

			invlp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 9
	@Parameters("platformType")
	@Test(priority = 88)
	public void orderCreationWith_Existing_B2C_CustomerandConvertIntoInvoice_ForHomeDeliveryOrder(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();
			String customerMobileNo = PropertyFileUtility
					.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomer");
			obp.enterDataIntocustomerSearchBarField(customerMobileNo);
			obp.clickOnSearchedCustomerWithMobilNumber(customerMobileNo);
			// obp.enterArea();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);

			ibp.clickOnNextButtonForHomeDelivery();
			obp.clickOnOrderBackIcon();

			dbp.clickOnMenu();

			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agent = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			dbp.clickOnMenu();
			// clikc on delivery order
			dbp.clickDeliveryOrderFeature();
			// click on ready to deliver button
			deliveryOrdersPage.clickOnReadyToDeliverBtn();
			// click on yes button on pop up
			deliveryOrdersPage.clickOnYesBtnOnReadyToDeliver();
			// click on order
			deliveryOrdersPage.clickOnOrder(OrdNo, BaseTest.platformType);
			// click on dispatch
			deliveryOrdersPage.clickOnDispatchButton();
			deliveryOrdersPage.ClickOnYesButtonOnDispatchPopUp();
			// click on delivey person dropdown
			deliveryOrdersPage.clickOnDeliveryPerson();

			// select delivery
			deliveryOrdersPage.enterDataAgentSearchiconField(agent);
			// click on searched agent
			deliveryOrdersPage.clickOnSearchedAgnrt();

			// select the agent
			deliveryOrdersPage.clickOnSaveBtn();

			// fetch invoice
			String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platformType);

			// click on add button
			deliveryOrdersPage.clickOnAddIcon();

			// click on sort
			ibp.clickOnSortingAndActionsIcon();
			// click on collect payment
			ibp.clickOnCollectPayment();
			// click on payment
			ibp.validateAndClickOnPayment(invNo, OrdNo, BaseTest.platformType);

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// click on cash and enter
			ibp.tapCustomKeyboardKey("enter");
			// click on next
			invcp.clickNextInvoiceBTN();
			// fetch inv no
			String inv2 = invcp.fetchInvoiceNumber(BaseTest.platformType);

			// Validating the inv no
			Assert.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyNonAllowNegativeStockHomeDeliveryToInvoiceTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invcp.clickNextInvoiceBTN();
			// Feedback
			invcp.selectStars(2);
			invcp.enterDataIntoFeedbackField("Thank you");
			invcp.clickFeedbackSubmitBTN();

			// click on back on payment
			ibp.clickOnPaymentBackIcon();

			ibp.clickOnInvoiceBackIcon();

			invlp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

//10
	@Parameters("platformType")
	@Test(priority = 10)
	public void orderCreationWith_NewProductCreation_and_NewCustomerCreation_andConvertIntoInvoice_ForTakeAwayOrder(
			String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerName);
			olp.verifyOrderStatus(customerName, "Take Away");
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);

			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");

			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();

			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 11
	@Parameters("platformType")
	@Test(priority = 11)
	public void orderCreationWith_NewProductCreation_andNewCustomerCreation_andConvertIntoInvoice_ForHomeDeliveryOrder(
			String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();

			obp.clickonRuntimeAddNewCustomerBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String pincode = "908900";
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomer",
					MobileNo);
			obp.createRuntimeCustomerwithMandatoryDetailsForHomeDelivery(companyName, MobileNo, pincode,
					BaseTest.platformType);
			// obp.clickOnProceedButton(BaseTest.platformType);
			// obp.clickOnProceedButton(BaseTest.platformType);
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			ibp.clickOnNextButtonForHomeDelivery();
			obp.clickOnOrderBackIcon();

			dbp.clickOnMenu();

			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agent = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			dbp.clickOnMenu();
			// clikc on delivery order
			dbp.clickDeliveryOrderFeature();
			// click on ready to deliver button
			deliveryOrdersPage.clickOnReadyToDeliverBtn();
			// click on yes button on pop up
			deliveryOrdersPage.clickOnYesBtnOnReadyToDeliver();
			// click on order
			deliveryOrdersPage.clickOnOrder(OrdNo, BaseTest.platformType);
			// click on dispatch
			deliveryOrdersPage.clickOnDispatchButton();
			deliveryOrdersPage.ClickOnYesButtonOnDispatchPopUp();
			// click on delivey person dropdown
			deliveryOrdersPage.clickOnDeliveryPerson();

			// select delivery
			deliveryOrdersPage.enterDataAgentSearchiconField(agent);
			// click on searched agent
			deliveryOrdersPage.clickOnSearchedAgnrt();

			// select the agent
			deliveryOrdersPage.clickOnSaveBtn();

			// fetch invoice
			String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platformType);

			// click on add button
			deliveryOrdersPage.clickOnAddIcon();

			// click on sort
			ibp.clickOnSortingAndActionsIcon();
			// click on collect payment
			ibp.clickOnCollectPayment();
			// click on payment
			ibp.validateAndClickOnPayment(invNo, OrdNo, BaseTest.platformType);

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// click on cash and enter
			ibp.tapCustomKeyboardKey("enter");
			// click on next
			invcp.clickNextInvoiceBTN();
			// fetch inv no
			String inv2 = invcp.fetchInvoiceNumber(BaseTest.platformType);

			// Validating the inv no
			Assert.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyNonAllowNegativeStockHomeDeliveryToInvoiceTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invcp.clickNextInvoiceBTN();
			// Feedback
			invcp.selectStars(2);
			invcp.enterDataIntoFeedbackField("Thank you");
			invcp.clickFeedbackSubmitBTN();

			// click on back on payment
			ibp.clickOnPaymentBackIcon();

			ibp.clickOnInvoiceBackIcon();

			invlp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 12
	@Parameters("platformType")
	@Test(priority = 5, enabled = false)
	public void orderCreationWith_InvoiceLevelRulesDiscount_andTaxes_WithB2B_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();

			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelRulesDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = true;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			ibp.tapCustomKeyboardKey("enter");
			// obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2BCustomerMobileNo",
					MobileNo);
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// 13
	@Parameters("platformType")
	@Test(priority = 13, enabled = false)
	public void orderCreationWith_InvoiceLevelRulesDiscount_andTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();

			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelRulesDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = true;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			ibp.tapCustomKeyboardKey("enter");
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 14
	@Parameters("platformType")
	@Test(priority = 14, enabled = false)
	public void orderCreationWith_InvoiceLevelRulesDiscount_andTaxes_WithOut_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();

			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelRulesDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = true;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			ibp.tapCustomKeyboardKey("enter");
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 15
	@Parameters("platformType")
	@Test(priority = 15, enabled = false)
	public void orderCreationWith_InvoiceLevelPercentageDiscount_andTaxes_WithCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
			// dev
			// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// total

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			ibp.tapCustomKeyboardKey("enter");
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 16
	@Parameters("platformType")
	@Test(priority = 16, enabled = false)
	public void orderCreationWith_InvoiceLevelPercentageDiscount_andTaxes_WithOutCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
			// dev
			// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// total

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			ibp.tapCustomKeyboardKey("enter");
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 17
	@Parameters("platformType")
	@Test(priority = 17, enabled = false)
	public void orderCreationWith_InvoiceLevelFixedAmountDiscount_andTaxes_WithCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			// Add product into checkout screen
			ibp.clickOnProductCheckoutIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			// click on checkout icon in modify screen
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String CustomerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(CustomerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			// wutil.threadSleep(putil.getPropertyFileData("manualSync",
			// IpathConstant.propertyFIlepath));
			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();
			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);

			// get product stock
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

//18
	@Parameters("platformType")
	@Test(priority = 18, enabled = false)
	public void orderCreationWith_InvoiceLevelFixedAmountDiscount_andTaxes_WithOutCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			// Add product into checkout screen
			ibp.clickOnProductCheckoutIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			// click on checkout icon in modify screen
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			// wutil.threadSleep(putil.getPropertyFileData("manualSync",
			// IpathConstant.propertyFIlepath));
			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();
			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);

			// get product stock
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 24-12-2025--- 19
	@Parameters("platformType")
	@Test(priority = 19, enabled = false)
	public void orderCreationWith_InvoiceLevelDiscount_Promocede_andTaxes_WithCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			String randomChracter = wutil.randomString(2);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 3);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, FixedAmount, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
			// String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesOrder", 5, 1);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(FixedAmount);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			ibp.tapCustomKeyboardKey("enter");
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 24-12-2025-----> 20
	@Parameters("platformType")
	@Test(priority = 20)
	public void orderCreationWith_ItemLevelDiscount_Percentage_andTaxes_WithB2B_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant	.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
			String actualInvoiceAmnt = finalInvoiceAmount.toString();
			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 21
	@Parameters("platformType")
	@Test(priority = 21)
	public void orderCreationWith_ItemLevelDiscount_Percentage_andTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			obp.clickOnProductSearchIcon();
//			obp.enterDataProductSearchiconField(productcode);
			// obp.addProductIntoCart(productname, BaseTest.platformType);
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
			String actualInvoiceAmnt = finalInvoiceAmount.toString().replace(".00", "");
			;
			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

//22
	@Parameters("platformType")
	@Test(priority = 22)
	public void orderCreationWith_ItemLevelDiscount_Rules_andTaxes_WithOutCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);
			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);
			// product price validation in preview
			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();
			dbp.clickOnOrder();
//			obp.clickOnProductSearchIcon();
//			obp.enterDataProductSearchiconField(productcode);
			// obp.addProductIntoCart(productname, BaseTest.platformType);
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);
			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);
			// click on show advance option
			ibp.clickOnShowAdvanceOption();
			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 2; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 24-12-2025--->23
	@Parameters("platformType")
	@Test(priority = 23)
	public void orderCreationWith_ItemLevelDiscount_FixedAmount_andTaxes_WithOutCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);
			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);
			// product price validation in preview
			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();
			dbp.clickOnOrder();
//			obp.clickOnProductSearchIcon();
//			obp.enterDataProductSearchiconField(productcode);
			// obp.addProductIntoCart(productname, BaseTest.platformType);
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);
			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);
			// click on show advance option
			ibp.clickOnShowAdvanceOption();
			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 2; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			// final
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 24-12-2025---->24
	@Parameters("platformType")
	@Test(priority = 24)
	public void orderCreationWith_ItemLevelDiscount_FixedAmount_andTaxes_With_B2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);
			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);
			// product price validation in preview
			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();
			dbp.clickOnOrder();
//			obp.clickOnProductSearchIcon();
//			obp.enterDataProductSearchiconField(productcode);
			// obp.addProductIntoCart(productname, BaseTest.platformType);
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);
			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);
			// click on show advance option
			ibp.clickOnShowAdvanceOption();
			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 2; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			// final
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 24-12-2025---> 25
	@Parameters("platformType")
	@Test(priority = 25)
	public void orderCreationWith_ItemLevelDiscount_FixedAmount_andTaxes_With_B2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);
			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);
			// product price validation in preview
			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();
			dbp.clickOnOrder();
//				obp.clickOnProductSearchIcon();
//				obp.enterDataProductSearchiconField(productcode);
			// obp.addProductIntoCart(productname, BaseTest.platformType);
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);
			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);
			// click on show advance option
			ibp.clickOnShowAdvanceOption();
			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 2; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			// final
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// 24-12-2025----- > 26
	@Parameters("platformType")
	@Test(priority = 26)
	public void orderCreationWith_ItemLevelDiscount_Rules_andTaxes_With_B2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);
			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);
			// product price validation in preview
			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();
			dbp.clickOnOrder();
//				obp.clickOnProductSearchIcon();
//				obp.enterDataProductSearchiconField(productcode);
			// obp.addProductIntoCart(productname, BaseTest.platformType);
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);
			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);
			// click on show advance option
			ibp.clickOnShowAdvanceOption();
			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 2; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 25-12-2025 ----> 27
	@Parameters("platformType")
	@Test(priority = 27)
	public void orderCreationWith_ItemLevelDiscount_Rules_andTaxes_With_B2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);
			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);
			// product price validation in preview
			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();
			dbp.clickOnOrder();
//						obp.clickOnProductSearchIcon();
//						obp.enterDataProductSearchiconField(productcode);
			// obp.addProductIntoCart(productname, BaseTest.platformType);
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);
			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);
			// click on show advance option
			ibp.clickOnShowAdvanceOption();
			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 2; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// 28
	@Parameters("platformType")
	@Test(priority = 28)
	public void editOrderWith_ItemLevelDiscount_Percentage_andTaxes_WithB2CCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
			String actualInvoiceAmnt = finalInvoiceAmount.toString();
			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// 29
	@Parameters("platformType")
	@Test(priority = 29)
	public void editOrderWith_ItemLevelDiscount_Percentage_andTaxes_WithB2B_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
			String actualInvoiceAmnt = finalInvoiceAmount.toString();
			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();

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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//30
	@Parameters("platformType")
	@Test(priority = 30)
	public void recallOrderWith_ItemLevelDiscount_Percentage_andTaxes_WithB2CCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
			String actualInvoiceAmnt = finalInvoiceAmount.toString();
			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//31
	@Parameters("platformType")
	@Test(priority = 31)
	public void recallOrderWith_ItemLevelDiscount_Percentage_andTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
			String actualInvoiceAmnt = finalInvoiceAmount.toString();
			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//32
	@Parameters("platformType")
	@Test(priority = 32)
	public void editOrderWith_ItemLevelDiscount_FixedAmount_andTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// 33
	@Parameters("platformType")
	@Test(priority = 33)
	public void editOrderWith_ItemLevelDiscount_FixedAmount_andTaxes_WithB2B_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//34
	@Parameters("platformType")
	@Test(priority = 34)
	public void recallOrderWith_ItemLevelDiscount_FixedAmount_andTaxes_WithB2CCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//35
	@Parameters("platformType")
	@Test(priority = 35)
	public void recallOrderWith_ItemLevelDiscount_FixedAmount_andTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//36
	@Parameters("platformType")
	@Test(priority = 36)
	public void editOrderWith_ItemLevelDiscount_Rules_andTaxes_WithB2C_Customer(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//37
	@Parameters("platformType")
	@Test(priority = 37)
	public void editOrderWith_ItemLevelDiscount_Rules_andTaxes_WithB2B_Business(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnOrderBackIconOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//38
	@Parameters("platformType")
	@Test(priority = 38)
	public void recallOrderWith_ItemLevelDiscount_Rules_andTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//39
	@Parameters("platformType")
	@Test(priority = 39)
	public void recallOrderWith_ItemLevelDiscount_Rules_andTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {
		}
	}

//40
	@Parameters("platformType")
	@Test(priority = 40)
	public void editOrderWith_ItemLevelDiscount_FixedAmount_andTaxes_WithOut_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			;
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();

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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//41

	@Parameters("platformType")
	@Test(priority = 41)
	public void recallOrderWith_ItemLevelDiscount_FixedAmount_andTaxes_WithoutCustomer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnOrderPaymentIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// 42
	@Parameters("platformType")
	@Test(priority = 42)
	public void editOrderWith_ItemLevelDiscount_Rules_andTaxes_WithoutCustomer(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			;
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();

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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

//43
	@Parameters("platformType")
	@Test(priority = 43)
	public void recallOrderWith_ItemLevelDiscount_Rules_andTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			dbp.clickOnOrder();
//			
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
			String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelRuleDiscount(DiscountType, DiscountRule);
			String rate = DiscountRule.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);

			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
														// like
														// dev
														// logic

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
					RoundingMode.DOWN); // truncate

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 4 → Final total
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																												// final
																												// tota
			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnOrderPaymentIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// 29-12-2025------>44
	@Parameters("platformType")
	@Test(priority = 44)
	public void verifyCancelOrder_forB2B_Business(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(companyName);
			olp.verifyOrderStatus(companyName, "Take Away");
			olp.clickOnSFirstOrder();
			// fetch order number
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			obp.clickOnMoreOption();
			obp.clickOncancelOrder();
			String Remark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 23, 0);
			obp.enterDataIntoRemarkField(Remark);
			obp.clickOnOkButtonOnRemarkPopUp();

			olp.clickOnSearchicon();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);
			olp.FetchCancellOrderStatus("Cancelled");
			olp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 29-12-2025 ------>45
	@Parameters("platformType")
	@Test(priority = 45)
	public void verifyCancelOrder_forB2C_Customer(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerName);
			olp.verifyOrderStatus(customerName, "Take Away");
			olp.clickOnSFirstOrder();
			// fetch order number
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			obp.clickOnMoreOption();
			obp.clickOncancelOrder();
			String Remark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 23, 0);
			obp.enterDataIntoRemarkField(Remark);
			obp.clickOnOkButtonOnRemarkPopUp();

			olp.clickOnSearchicon();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);
			olp.FetchCancellOrderStatus("Cancelled");
			olp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 29-12-2025------>46
	@Parameters("platformType")
	@Test(priority = 46)
	public void verifyCancelOrder_Without_Customer(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			// fetch order number
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			obp.clickOnMoreOption();
			obp.clickOncancelOrder();
			String Remark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 23, 0);
			obp.enterDataIntoRemarkField(Remark);
			obp.clickOnOkButtonOnRemarkPopUp();

			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);
			olp.FetchCancellOrderStatus("Cancelled");
			olp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 29-12-2025------>47
	@Parameters("platformType")
	@Test(priority = 47)
	public void verify_DeletingOrder(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			// fetch order number
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();

			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);
			String Remark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 23, 0);
			olp.deleteOrder(OrdNo, Remark, BaseTest.platformType);
			olp.clickOnSearchicon();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);
			olp.orderValidationAfterDelete(OrdNo, BaseTest.platformType, false);
			olp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 30-12-2025-----> 48
	@Parameters("platformType")
	@Test(priority = 48)
	public void verify_ReadyToDeliver_withOrderRecord(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();
			// Adding runtime customer
			obp.clickonRuntimeAddNewCustomerBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String pincode = "908900";
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomer",
					MobileNo);
			obp.createRuntimeCustomerwithMandatoryDetailsForHomeDelivery(companyName, MobileNo, pincode,
					BaseTest.platformType);
			// fetching order details
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);
			olp.clickOnSFirstOrder();
			// clicking or ready to deliver Button
			obp.clickonReadyToDeliverBtn();
			obp.clickOnYesBtnONReadyToDeliverPopUp();

			olp.clickOnSearchicon();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);
			// Verifying status of order
			olp.FetchCancellOrderStatus("Ready To Deliver");
			olp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agent = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			dbp.clickOnMenu();
			// clikc on delivery order
			dbp.clickDeliveryOrderFeature();
			// click on order
			deliveryOrdersPage.clickOnOrder(OrdNo, BaseTest.platformType);
			// click on dispatch
			deliveryOrdersPage.clickOnDispatchButton();
			deliveryOrdersPage.ClickOnYesButtonOnDispatchPopUp();
			// click on delivey person dropdown
			deliveryOrdersPage.clickOnDeliveryPerson();

			// select delivery
			deliveryOrdersPage.enterDataAgentSearchiconField(agent);
			// click on searched agent
			deliveryOrdersPage.clickOnSearchedAgnrt();

			// select the agent
			deliveryOrdersPage.clickOnSaveBtn();

			// fetch invoice
			String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platformType);

			// click on add button
			deliveryOrdersPage.clickOnAddIcon();

			// click on sort
			ibp.clickOnSortingAndActionsIcon();
			// click on collect payment
			ibp.clickOnCollectPayment();
			// click on payment
			ibp.validateAndClickOnPayment(invNo, OrdNo, BaseTest.platformType);

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// click on cash and enter
			ibp.tapCustomKeyboardKey("enter");
			// click on next
			invcp.clickNextInvoiceBTN();
			// fetch inv no
			String inv2 = invcp.fetchInvoiceNumber(BaseTest.platformType);

			// Validating the inv no
			Assert.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyNonAllowNegativeStockHomeDeliveryToInvoiceTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invcp.clickNextInvoiceBTN();
			// Feedback
			invcp.selectStars(2);
			invcp.enterDataIntoFeedbackField("Thank you");
			invcp.clickFeedbackSubmitBTN();

			// click on back on payment
			ibp.clickOnPaymentBackIcon();

			ibp.clickOnInvoiceBackIcon();

			invlp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 30-12-2025-----> 49
	@Parameters("platformType")
	@Test(priority = 49)
	public void verify_PendingDispatchPage_WithHomeDeliveryOrder(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();

			obp.clickonRuntimeAddNewCustomerBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String pincode = "908900";
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomer",
					MobileNo);
			// Creating Runtime Customer
			obp.createRuntimeCustomerwithMandatoryDetailsForHomeDelivery(companyName, MobileNo, pincode,
					BaseTest.platformType);
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agent = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			dbp.clickOnMenu();
			// click on delivery order
			dbp.clickDeliveryOrderFeature();
			// click on order
			deliveryOrdersPage.clickOnOrder(OrdNo, BaseTest.platformType);
			// click on dispatch
			deliveryOrdersPage.clickOnDispatchButton();
			deliveryOrdersPage.ClickOnYesButtonOnDispatchPopUp();
			// click on delivey person dropdown
			deliveryOrdersPage.clickOnDeliveryPerson();

			// select delivery
			deliveryOrdersPage.enterDataAgentSearchiconField(agent);
			// click on searched agent
			deliveryOrdersPage.clickOnSearchedAgnrt();

			// select the agent
			deliveryOrdersPage.clickOnSaveBtn();

			// fetch invoice
			String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platformType);

			// click on add button
			deliveryOrdersPage.clickOnAddIcon();

			// click on sort
			ibp.clickOnSortingAndActionsIcon();
			// click on collect payment
			ibp.clickOnCollectPayment();
			// click on payment
			ibp.validateAndClickOnPayment(invNo, OrdNo, BaseTest.platformType);

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// click on cash and enter
			ibp.tapCustomKeyboardKey("enter");
			// click on next
			invcp.clickNextInvoiceBTN();
			// fetch inv no
			String inv2 = invcp.fetchInvoiceNumber(BaseTest.platformType);

			// Validating the inv no
			Assert.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyNonAllowNegativeStockHomeDeliveryToInvoiceTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invcp.clickNextInvoiceBTN();
			// Feedback
			invcp.selectStars(2);
			invcp.enterDataIntoFeedbackField("Thank you");
			invcp.clickFeedbackSubmitBTN();

			// click on back on payment
			ibp.clickOnPaymentBackIcon();

			ibp.clickOnInvoiceBackIcon();

			invlp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 30-12-2025-----> 50
	@Parameters("platformType")
	@Test(priority = 50)
	public void verify_ClearCart_InOrderBillingPage(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// clicing on order feature
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			// clicking on add icon
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			// Creating New Product
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			// clicking on search icon
			obp.clickOnProductSearchIcon();
			// entering created product code into search bar
			obp.enterDataProductSearchiconField(productcode);
			// adding created product into car
			obp.addProductIntoCart(productname, BaseTest.platformType);
			// clicking on clear btn
			obp.clickonClearBtn();
			// clicking on clear cart btn
			obp.clickonClearCartBtn();
			// clicking on back buton
			obp.clickOnOrderBackIcon();
			// clicking on menu
			dbp.clickOnMenu();
			// singing out form App
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 30-12-2025-----> 51
	@Parameters("platformType")
	@Test(priority = 51)
	public void verify_CustomerSearchValidation_InOrderBillingPage(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();

			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 30-12-2025-----> 51
	@Parameters("platformType")
	@Test(priority = 52)
	public void searchBar_Verification_InOrderListPage(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();

			obp.clickOnHomeDelivery();
			obp.clickOnProductCheckoutIcon();

			obp.clickonRuntimeAddNewCustomerBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String pincode = "908900";
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomer",
					MobileNo);
			obp.createRuntimeCustomerwithMandatoryDetailsForHomeDelivery(companyName, MobileNo, pincode,
					BaseTest.platformType);
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(OrdNo);

			// 🔍 SEARCH VALIDATION
			olp.validateOrderSearchResult(OrdNo);

			olp.clickOnOrderBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 31-12-2025-----> 52

	@Parameters("platformType")
	@Test(priority = 53)

	public void verify_SortingFunctionality_ByName(String platformType) {
		if (platformType.equalsIgnoreCase("android")) {

			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button

			// scroll to category feature and click on that
			dbp.clickOnOrder();

			// verify sorting functionality
			obp.validateSortingCategoryRecordA_zORZ_A();

			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		} else {

		}

	}

	// 31-12-2025-----> 53
	@Parameters("platformType")
	@Test(priority = 54)
	public void verify_SortingFunctionality_ByPrice(String platformType) {
		if (platformType.equalsIgnoreCase("android")) {

			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button

			// scroll to category feature and click on that
			dbp.clickOnOrder();

			// verify sorting functionality
			obp.validateAmountSortingLowToHigh();

			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		} else {

		}

	}

	// 31-12-2025-----> 54
	@Parameters("platformType")
	@Test(priority = 55)
	public void orderCreationWith_BySelecting_ChildProductCategory(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductCategoriesFeature();

			// click on add icon from category list screen
			pclp.clickOnCategoryAddIcon();

			// validate category name header
			pccp.categoryNameHeaderValidation();

			// Fteching data from excel
			String productcategoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1)
					+ wutil.randomString(2);
			eutil.writeDataToNextRow("scriptdata", IpathConstant.excelFIlepath, productcategoryname, 1);
			// creating new Category
			pccp.createCategoryWithMandatoryDetails(productcategoryname);
			//
			pclp.clickOnCategoryAddIcon();

			// validate category name header
			pccp.categoryNameHeaderValidation();
			String randomChracter = wutil.randomString(2);
			String ParentCatrgotyName = productcategoryname;
			String childCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1)
					+ wutil.random();

			String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
			String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);
			pccp.CategoryCreationwitAllDetails(childCatrgotyName, CatrgotyType, ParentCatrgotyName, CatrgotyDiscount,
					"Category Created Successfully", BaseTest.platformType); // click category save icon
			pccp.clickProductCategorySaveIcon();
			pclp.clickOnCategoryBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter1 = wutil.randomString(2);
			String productcode = unitprice + randomChracter1.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, childCatrgotyName, unitprice);

			wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			obp.clickOnProductCategory(productcategoryname);
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerName);
			olp.verifyOrderStatus(customerName, "Take Away");
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);

			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");

			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();

			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 31-12-2025-----> 55
	@Parameters("platformType")
	@Test(priority = 56)
	public void orderCreationWith_BySelecting_Parent_ProductCategory(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductCategoriesFeature();

			// click on add icon from category list screen
			pclp.clickOnCategoryAddIcon();

			// validate category name header
			pccp.categoryNameHeaderValidation();

			// Fteching data from excel
			String productcategoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1)
					+ wutil.randomString(2);
			eutil.writeDataToNextRow("scriptdata", IpathConstant.excelFIlepath, productcategoryname, 1);
			// creating new Category
			pccp.createCategoryWithMandatoryDetails(productcategoryname);
			// click on back Icon
			pclp.clickOnCategoryBackIcon();
			dbp.clickOnMenu();

			// clicking on order feature
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			// click on add icon
			olp.clickOnAddiconforProduct();
			int unitprice = wutil.random();
			String randomChracter1 = wutil.randomString(2);
			String productcode = unitprice + randomChracter1.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			// creating new product with adding the created category
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, productcategoryname,
					unitprice);

			wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			// clicking on parent category
			obp.clickOnProductCategory(productcategoryname);
			// clickin on search icon
			obp.clickOnProductSearchIcon();
			// entering data into search bar
			obp.enterDataProductSearchiconField(productcode);
			obp.addProductIntoCart(productname, BaseTest.platformType);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			// clickon on add cutomer button
			obp.clickonRuntimeCustomerAddBtn();
			String randomChracter = wutil.randomString(2);
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);
			// creating new runtimt customer
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerName);
			olp.verifyOrderStatus(customerName, "Take Away");
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);

			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");

			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();

			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			invlp.clickOnInvoiceBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

	// 31-12-2025-----> 51
	@Parameters("platformType")
	@Test(priority = 57)
	public void verify_ProductSearchBar_InOrderPage(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnAddicon();
			obp.clickOnAddicon();
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			// Creating New Product
			pcp.newproductCreationWithMandatoryDetails_ForOder(productname, productcode, categoryname, unitprice);
			obp.clickOnOrderBackIcon();
			obp.clickOnYesButtonOnClearCart();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnProductSearchIcon();
			obp.enterDataProductSearchiconField(productname);
			obp.validateProductrSearchResult(productname);
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	// Priyanka Z 6-1-2026
	@Parameters("platformType")
	@Test(priority = 58)
	public void orderCreationWith_ItemLevelDiscount_Promocode_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// Priyanka Z 6-1-2026
	@Parameters("platformType")
	@Test(priority = 59)
	public void orderCreationWith_ItemLevelDiscount_Promocode_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			int salesQuantity = 2;
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					MobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// Priyanka Z 7-1-2026
	@Parameters("platformType")
	@Test(priority = 60)
	public void orderCreationWith_ItemLevelDiscount_Promocode_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// Priyanka Z 7-01-2026
	@Parameters("platformType")
	@Test(priority = 61, enabled = false)
	public void orderCreationWith_InvoiceLevelPromoCodeDiscount_andTaxes_WithB2B_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			// String randomChracter = wutil.randomString(2);
			// String productcode = unitprice + randomChracter.toString();
			// Fetching data from Excel
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 3);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, FixedAmount, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
			// String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesOrder", 5, 1);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(FixedAmount);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			// ibp.tapCustomKeyboardKey("enter");
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 7-01-2026
	@Parameters("platformType")
	@Test(priority = 62, enabled = false)
	public void orderCreationWith_InvoiceLevelPromoCodeDiscount_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			// String randomChracter = wutil.randomString(2);
			// String productcode = unitprice + randomChracter.toString();
			// Fetching data from Excel
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String FixedAmount = "50";
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, FixedAmount, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);

			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt1 = unitprice * j;
			String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

			// fetch product price and do validation
			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
			// String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesOrder", 5, 1);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(FixedAmount);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			// obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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

			// int stck = i-j;
			String currentStock = String.valueOf(j);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 7-1-2026
	@Parameters("platformType")
	@Test(priority = 63)
	public void editOrderWith_ItemLevelDiscount_Promocode_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			obp.clickOnInvoiceIcon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// Priyanka Z 7-1-2026
	@Parameters("platformType")
	@Test(priority = 64)
	public void editOrderWith_ItemLevelDiscount_Promocode_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			obp.clickOnInvoiceIcon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// Priyanka Z 7-1-2026
	@Parameters("platformType")
	@Test(priority = 65)
	public void recallOrderWith_ItemLevelDiscount_Promocode_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();
			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 8-1-2026
	@Parameters("platformType")
	@Test(priority = 66)
	public void recallOrderWith_ItemLevelDiscount_Promocode_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();
			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnNextOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 8-1-2026
	@Parameters("platformType")
	@Test(priority = 67)
	public void editOrderWith_ItemLevelDiscount_Promocode_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();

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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// Priyanka Z 8-1-2026
	@Parameters("platformType")
	@Test(priority = 68)
	public void recallOrderWith_ItemLevelDiscount_Promocode_AndTaxes_WithOut_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();
			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.clickOnOrder();

			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			// Thread.sleep(2000);
			// long press product
			obp.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j <= 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 15, 0);
			// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "SalesInvoice", 1, 3).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);
			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = false;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed
																								// amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnOrderPaymentIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();

			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();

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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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

		}

		else {

		}
	}

	// Order Types Level Scripts
	// Priyanka Z 8-1-2026
	@Parameters("platformType")
	@Test(priority = 69, enabled = false)
	public void recallOrderWith_OrderTypeLevel_PercentageDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);

			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 8-1-2026
	@Parameters("platformType")
	@Test(priority = 70, enabled = false)
	public void recallOrderWith_OrderTypeLevel_PercentageDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();
			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 13-1-2026
	@Parameters("platformType")
	@Test(priority = 71, enabled = false)
	public void editOrderWith_OrderTypeLevel_PercentageDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 13-1-2026
	@Parameters("platformType")
	@Test(priority = 72, enabled = false)
	public void editOrderWith_OrderTypeLevel_PercentageDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();
			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platform);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 13-1-2026
	@Parameters("platformType")
	@Test(priority = 73, enabled = false)
	public void editOrderWith_OrderTypeLevel_FixedAmountDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String fixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, fixedAmount);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(fixedAmount);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();
			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 13-1-2026
	@Parameters("platformType")
	@Test(priority = 74, enabled = false)
	public void editOrderWith_OrderTypeLevel_FixedAmountDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String fixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, fixedAmount);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(fixedAmount);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 13-1-2026
	@Parameters("platformType")
	@Test(priority = 75, enabled = false)
	public void recallOrderWith_OrderTypeLevel_FixedAmountDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String fixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, fixedAmount);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(fixedAmount);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platform);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();

			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 13-1-2026
	@Parameters("platformType")
	@Test(priority = 76, enabled = false)
	public void recallOrderWith_OrderTypeLevel_FixedAmountDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String fixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, fixedAmount);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(fixedAmount);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();
			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 15-1-2026
	@Parameters("platformType")
	@Test(priority = 77, enabled = false)
	public void editOrderWith_OrderTypeLevel_RulesDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();
			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 15-1-2026
	@Parameters("platformType")
	@Test(priority = 78, enabled = false)
	public void editOrderWith_OrderTypeLevel_RulesDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			ibp.tapCustomKeyboardKey("enter");
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			obp.enterDataIntoFeedbackField("Good Experience");
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 15-1-2026
	@Parameters("platformType")
	@Test(priority = 79, enabled = false)
	public void recall_OrderWith_OrderTypeLevel_RulesDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 15-1-2026
	@Parameters("platformType")
	@Test(priority = 80, enabled = false)
	public void recall_OrderWith_OrderTypeLevel_RulesDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
			ibp.mapInvoiceLeveltax(taxName);
			String rate = discountRate.split(" ")[0].replace("%", "");
			int discount = Integer.parseInt(rate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * j;

			BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

			// Step 1 → Discount amount
			BigDecimal discountValue;
			boolean isPercentageDiscount = true;
			if (isPercentageDiscount) {
				discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
						.setScale(2, RoundingMode.DOWN); // truncate
			} else {
				discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
			}

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

			// Step 3 → Tax amount
			BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN);

			// Step 4 → Final amount
			BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

			String actualInvoiceAmnt = finalInvoiceAmount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);

			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			ibp.clickOnNextButton();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 15-1-2026
	@Parameters("platformType")
	@Test(priority = 81, enabled = false)
	public void edit_OrderWith_OrderTypeLevel_PromoCodeDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;

			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();
			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnNextOrder();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();

			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 15-1-2026
	@Parameters("platformType")
	@Test(priority = 82, enabled = false)
	public void edit_OrderWith_OrderTypeLevel_PromoCodeDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;

			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();

			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 16-1-2026
	@Parameters("platformType")
	@Test(priority = 83, enabled = false)
	public void recall_OrderWith_OrderTypeLevel_PromoCodeDiscount_AndTaxes_WithB2C_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;

			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();
			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickonRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
					mobileNo);

			obp.createRuntimeCustomerwithMandatoryDetails(customerName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}

	}

	// Priyanka Z 16-1-2026
	@Parameters("platformType")
	@Test(priority = 84, enabled = false)
	public void recall_OrderWith_OrderTypeLevel_PromoCodeDiscount_AndTaxes_WithB2B_Business(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;

			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnBusinessCustomerSection();
			obp.clickonRuntimeCustomerAddBtn();
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String mobileNo = wutil.generateRandomMobileNumber();
			obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, mobileNo, BaseTest.platformType);
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 16-1-2026
	@Parameters("platformType")
	@Test(priority = 85, enabled = false)
	public void edit_OrderWith_OrderTypeLevel_PercentageDiscount_AndTaxes_WithOut_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			ibp.tapCustomKeyboardKey("enter");
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();

			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 16-1-2026
	@Parameters("platformType")
	@Test(priority = 86, enabled = false)
	public void recall_OrderWith_OrderTypeLevel_PercentageDiscount_AndTaxes_WithOut_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 16-1-2026
	@Parameters("platformType")
	@Test(priority = 87, enabled = false)
	public void edit_OrderWith_OrderTypeLevel_FixedAmountDiscount_AndTaxes_WithOut_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String fixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, fixedAmount);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(fixedAmount);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			olp.invoiceHeaderValidation();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnCustomerSkipBtn();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 16-2-2026
	@Parameters("platformType")
	@Test(priority = 91, enabled = false)
	public void recallOrderWith_OrderTypeLevel_FixedAmountDiscount_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
			String fixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(ruleType, discountName, fixedAmount);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(fixedAmount);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 16-2-2026
	@Parameters("platformType")
	@Test(priority = 92, enabled = false)
	public void recall_OrderWith_OrderTypeLevel_RulesDiscount_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 15-1-2026
	@Parameters("platformType")
	@Test(priority = 93, enabled = false)
	public void editOrderWith_OrderTypeLevel_RulesDiscount_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(ruleType, discountName, discountRate);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();

			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Priyanka Z 16-2-2026
	@Parameters("platformType")
	@Test(priority = 94, enabled = false)
	public void recall_OrderWith_OrderTypeLevel_PromoCodeDiscount_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;

			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();
			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.clickOnOrderBackIcon();
			olp.clickOnOrderBackIcon();
			dbp.clickOnOrder();
			obp.clickOnSortingandActionOption();
			obp.clickOnRecallOrderBtn();
			obp.clickOnOrderSearchIcon();
			obp.enterDataIntoOrderSearchBarField(OrdNo);
			obp.clickOnSearchedOrder(OrdNo);
			obp.clickOnProductCheckoutIcon();
			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();
			// click on back icon
			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);
			int stck = j;
			String currentStock = String.valueOf(stck);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}

	}

	// Priyanka Z 16-2-2026
	@Parameters("platformType")
	@Test(priority = 95, enabled = false)
	public void edit_OrderWith_OrderTypeLevel_PromoCodeDiscount_AndTaxes_Without_Customer(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			// String productcode =
			// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
			// "productCode");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on menu button
			dbp.clickOnMenu();
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 6, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;

			// creating discount with mandatory details
			dcp.createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();

			dbp.ClickOnAppSettingsModule();
			aps.selectDiscountFromAppSetting(discountName);

			// click on Invoice iocn in dashboard screen
			dbp.clickOnOrder();

			// Add product into cart
			ibp.clickOnProductSearchIcon();

			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			obp.clickOnProductCheckoutIcon();

			double invoiceAmnt = unitprice * j;
			int discount = Integer.parseInt(discountRate);

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate

			// Step 2 → Amount after discount
			BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue);
			String actualInvoiceAmnt = amountAfterDiscount.toString();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchSalesInvoicePriceForOrderTypeLevelDiscount();

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(Pos_SalesOrderTest.class)
						.info(className + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			obp.clickOnChooseCustomerIconInModifyScreen();
			obp.clickOnCustomerSkipBtn();
			obp.clickOnProceedButton(BaseTest.platformType);
			obp.clickOnNextOrderOnOrderSummary();
			obp.clickOnOrderBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			olp.clickOnMoreOptions();
			olp.clickOnEditOrder();
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			int i;
			for (i = 0; i < 1; i++) {
				obp.addProductIntoCart(productname, BaseTest.platformType);
			}

			obp.clickOnProductCheckoutIcon();

			obp.clickOnProductCheckoutIcon();
			obp.clickOnCustomerSkipBtn();
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			// click on next button
			ibp.clickOnNextButton();

			obp.clickOnOrderBackIcon();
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
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = j + i;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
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
		}

		else {

		}
	}

	// Debasish 06-03-2026
	@Parameters("platformType")
	@Test(priority = 96, enabled = true)
	public void verifyOrderStatusFilter(String platformType) {

		if (platformType.equalsIgnoreCase("android")) {

			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			// click on order feature
			dbp.ClickOrderFeature();

			String cancelledOrderStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 2);
			String completedOrderStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 2, 2);
			String orderConfirmedStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 3, 2);
			String outOfDeliveryStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 4, 2);
			String readyToDeliveryStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 5, 2);

			// validate cancelledOrderStatus
			olp.validateSalesOrderStatusFilter(cancelledOrderStatus);

			// Validate completedOrderStatus
			olp.validateSalesOrderStatusFilter(completedOrderStatus);

			// Validate orderConfirmedStatus
			olp.validateSalesOrderStatusFilter(orderConfirmedStatus);

			// Validate outOfDeliveryStatus
			olp.validateSalesOrderStatusFilter(outOfDeliveryStatus);

			// Validate readyToDeliveryStatus
			olp.validateSalesOrderStatusFilter(readyToDeliveryStatus);

			// back icon
			olp.clickOnOrderBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();

		}

		else {

		}
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();

		// androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));
//		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
//				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
//		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
//				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
//		BaseTest.getLogger(Pos_SalesOrderTest.class).info("App state after force-stop: " + state);

	}

}
