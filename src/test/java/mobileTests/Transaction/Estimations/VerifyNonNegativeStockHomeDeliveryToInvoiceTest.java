package mobileTests.Transaction.Estimations;


import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Agents.AgentsListPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.DeliveryOrders.DeliveryOrdersPage;
import mobilePages.Transaction.Estimations.EstimationBillingPage;
import mobilePages.Transaction.Estimations.EstimationCompletedPage;
import mobilePages.Transaction.Estimations.EstimationListPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyNonNegativeStockHomeDeliveryToInvoiceTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	WebDriverUtility webDriverUtility;
	ExcelFileUtility excelFileUtility;
	PropertyFileUtility propertyFileUtility;
	SignInPage signInPage;
	DashboardPage dashboardPage;
	ProductCreationPage productCreationPage;
	ProductListPage productListPage;
	InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;
	EstimationBillingPage estimationBillingPage;
	EstimationListPage estimationListPage;
	EstimationCompletedPage estimationCompletedPage;
	AgentsListPage agentsListPage;
	DeliveryOrdersPage deliveryOrdersPage;
	InvoiceBillingPage invoiceBillingPage;
	InvoiceCompletedPage invoiceCompletedPage;
	InvoiceListPage invoiceListPage;
	CustomerCreationPage ccp;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		propertyFileUtility = new PropertyFileUtility();
		//androidDriver.activateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		webDriverUtility = new WebDriverUtility();
		excelFileUtility = new ExcelFileUtility();
		signInPage = new SignInPage();
		dashboardPage = new DashboardPage();
		productCreationPage = new ProductCreationPage();
		productListPage = new ProductListPage();
		inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
		estimationBillingPage = new EstimationBillingPage();
		estimationListPage = new EstimationListPage();
		estimationCompletedPage = new EstimationCompletedPage();
		agentsListPage = new AgentsListPage();
		deliveryOrdersPage = new DeliveryOrdersPage();
		invoiceBillingPage = new InvoiceBillingPage();
		invoiceCompletedPage = new InvoiceCompletedPage();
		invoiceListPage = new InvoiceListPage();
		ccp= new CustomerCreationPage();
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		// srutil.stopRecording("Customer selection page is displayed after clicking the
		// proceed button in Order page");

		androidDriver.terminateApp(
				propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyNonNegativeStockHomeDeliveryToInvoiceTest() throws Exception {
		try {
		String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		// click to signin button
		signInPage.clickOnSignInBtn();

		// click on menu button
		dashboardPage.clickOnMenu();

		// click on product feature
		dashboardPage.clickOnProductFeature(BaseTest.platform);

		// Create product with mandatory details
		int unitprice = webDriverUtility.random();
		String randomChracter = webDriverUtility.randomString(3);
		String productcode = unitprice + randomChracter.toString();
		String productname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		productCreationPage.createNonNegativeStockProductWithMandatoryDetails(productname, productcode, unitprice);
		// click on backicon in product preview screen
		//productcreationPage.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		productListPage.clickOnProductBackIcon();

		// dashboard menu
		dashboardPage.clickOnMenu();
		
		dashboardPage.swipe("down", DriverManager.getMobileDriver());
		// reach estimations
		//dashboardPage.ClickOnTransactionModule();
		
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
		//dashboardPage.ClickOnTransactionModule();
		//webDriverUtility.scrollByText("Estimations", DriverManager.getMobileDriver(), BaseTest.platform);
		// Click on Estimation feature
		dashboardPage.ClickEstimationsfeature();


		// click on add
		estimationListPage.clickOnEstimationAddIcon();
		// search the product
		estimationBillingPage.clickOnEstimationSearchIcon();
		// select the product
		estimationBillingPage.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j <= 1; j++) {
			// click on selected
			estimationBillingPage.addProductIntoCart(productname);
		}

		// checkout
		estimationBillingPage.clickOnProductCheckoutIcon();
		// home delivery
		estimationBillingPage.clickOnHomeDelivery();
		// checkout
		estimationBillingPage.clickOnEstimationCheckoutIconInModifyScreen();
		estimationBillingPage.clickOnAddNewCustomerBtn();
		String[] customerData = invoiceBillingPage.randomCustomer();
		invoiceBillingPage.addNewRandomCustomer(customerData[0], customerData[1], BaseTest.platform);
		
		// click on checkout in modify screen
		//ordersBillingPage.clickOnChooseCustomerIconInModifyScreen();
		// enter customer data in search field
		//ordersBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
		// click customer
		//ordersBillingPage.clickOnSearchedCustomer(customerMobileNo);
		// enter area

		
		ccp.customerAreaHeaderValidation();
	   String area1= ccp.enterDataIntoAreaTextField("Gachibowli");
		inventoryAdjustmentBillingScreen.clickOnReturnButtonOnKeypad();
		ccp.CustomerPincodeHeaderValidation(BaseTest.platform);
		ccp.enterDataIntoPincodeField("500089");
		ccp.CustomerPANHeaderValidation(BaseTest.platform);
		ccp.enterDataIntoPANField("ACCPZ8670L");
		for(int n=0; n<=2; n++) {
			inventoryAdjustmentBillingScreen.clickOnReturnButtonOnKeypad();}
		
		ccp.clickOnAddNewCustomerSaveIcon();
		
		
		// search customer
		//estimationBillingPage.enterDataIntocustomerSearchBarField(customerMobileNo);
		// click on customer
		//estimationBillingPage.clickOnSearchedCustomer(customerMobileNo);
		// fetch estimation number
		String estNum = estimationCompletedPage.fetchEstimationNumber();
		// click on next estimate
		estimationCompletedPage.clickNextEstimationBTN();
		// click on back
		estimationBillingPage.clickOnEstimationBackIcon();
		estimationBillingPage.clickOnEstimationBackIcon();


		dashboardPage.clickOnMenu();
		// reach estimations
		dashboardPage.ClickEstimationsfeature();

		// search the estimation number
		estimationListPage.clickOnSearchIcon();
		// enter data
		estimationListPage.enterDataIntoSearchbarField(estNum);
		// click on searched
		estimationListPage.clickOnSearchedEstimation(estNum);
		// click on order
		estimationCompletedPage.clickOnOrderBTN();
		//estimationCompletedPage.enterArea();

		// extract the text for validation
		String area = estimationCompletedPage.fetchArea(BaseTest.platform);
		String address = estimationCompletedPage.fetchAddress(BaseTest.platform);

		String expectedFullAdd = area;
		String expectedFullAddress = area1+ ", "+expectedFullAdd.trim();
		// proceed
		estimationCompletedPage.clickOnProceedButton();

		String orderNo = estimationCompletedPage.fetchOrderNumber(BaseTest.platform);

		String actualAddress = estimationCompletedPage.fetchAddressInSummary(BaseTest.platform);
		// validation of address in summary
		AssertJUnit.assertEquals(expectedFullAddress, actualAddress);
		BaseTest.getLogger(VerifyNonNegativeStockHomeDeliveryToInvoiceTest.class)
				.info(className + "-" + "Address matched");

		// click on next order
		estimationCompletedPage.clickOnNextOrder();

		// click on back
		estimationListPage.clickOnEstimationBackIcon();

		// click on menu
		dashboardPage.clickOnMenu();

		// select agent
		dashboardPage.clickAgentsFeature();
		// create agent
		String agent = agentsListPage.createNewAgent(BaseTest.platform);

		// fetch agent name
		// agentsListPage.fetchAgentName();

		// click on save
		agentsListPage.clickOnSaveButton();

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dashboardPage.clickOnMenu();
		// clikc on delivery order
		dashboardPage.clickDeliveryOrderFeature();
		//Scroll to order
		webDriverUtility.scrollByText(orderNo, DriverManager.getMobileDriver(), BaseTest.platform);

		// click on order
		deliveryOrdersPage.clickOnOrder(orderNo);
		
		// click on dispatch
		deliveryOrdersPage.clickOnDispatchButton();
		// validate
		deliveryOrdersPage.validateMsg(orderNo, BaseTest.platform);
		// ok button
		deliveryOrdersPage.clickOnOkBtn();
		// back icon
		deliveryOrdersPage.clickOnBackIcon(BaseTest.platform);

		// click onmenu
		dashboardPage.clickOnMenu();
		// click on inventory Adjustment
		dashboardPage.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productcode);

		int i;
		for (i = 0; i <= 3; i++) {
			inventoryAdjustmentBillingScreen.addProductIntoCart(productname);
		}
		String selectedStock = String.valueOf(i);
		String finalStocck = String.valueOf(i - j);
		inventoryAdjustmentBillingScreen.clickOnReturnButtonOnKeypad();

		// click on proceed button
		inventoryAdjustmentBillingScreen.clickOnProceedButton();

		// validate the stock on hand
		String expectedValue = inventoryAdjustmentBillingScreen.getStonkOnHandTxt();

		// stock validation

		AssertJUnit.assertEquals(selectedStock, expectedValue);
		BaseTest.getLogger(VerifyNonNegativeStockHomeDeliveryToInvoiceTest.class)
				.info(className + "-" + "Stock matched");

		// click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();

		// click on cancel button
		inventoryAdjustmentBillingScreen.clickOnCancelButton();

		// click on menu
		dashboardPage.clickOnMenu();
		// clikc on delivery order
		dashboardPage.clickDeliveryOrderFeature();
		webDriverUtility.scrollByText(orderNo, DriverManager.getMobileDriver(), BaseTest.platform);

		// click on order
		deliveryOrdersPage.clickOnOrder(orderNo);
		// click on dispatch
		deliveryOrdersPage.clickOnDispatchButton();

		// click on delivey person dropdown
		deliveryOrdersPage.clickOnDeliveryPerson();

		// select delivery
		deliveryOrdersPage.enterDataAgentSearchiconField(agent);
		// click on searched agent
		deliveryOrdersPage.selectAgentFromList(agent,BaseTest.platform);

		// select the agent
		deliveryOrdersPage.clickOnSaveBtnOnDispaatchDetails();

		// fetch invoice
		String invNo = deliveryOrdersPage.fetchInvoiceNumber(BaseTest.platform);

		// click on add button
		deliveryOrdersPage.clickOnAddIcon();

		invoiceBillingPage.clickOnSortingAndActionsIcon();
		// click on collect payment
		invoiceBillingPage.clickOnCollectPayment();
		webDriverUtility.scrollByText(orderNo, DriverManager.getMobileDriver(), BaseTest.platform);

		// click on payment
		invoiceBillingPage.validateAndClickOnPayment(invNo, orderNo,BaseTest.platform);

		// select payment mode
		invoiceBillingPage.selectPaymentMode("Cash", BaseTest.platform);
		// click on cash and enter
		
		invoiceBillingPage.clickOnNumberPadEnter();
		//invoiceBillingPage.tapCustomKeyboardKey("enter");
		// click on next
		invoiceCompletedPage.clickNextInvoiceBTN();
		// fetch inv no
		String inv2 = invoiceCompletedPage.fetchInvoiceNumberInCustFeedbackPage(BaseTest.platform);

		// Validating the inv no
		AssertJUnit.assertEquals(invNo, inv2);
		BaseTest.getLogger(VerifyNonNegativeStockHomeDeliveryToInvoiceTest.class)
				.info(className + "-" + "Inv No matched");

		// click on next
		//invoiceCompletedPage.clickNextInvoiceBTN();
		// Feedback
		invoiceCompletedPage.selectStars(2);
		invoiceCompletedPage.enterDataIntoFeedbackField("Thank you");
		invoiceCompletedPage.clickOnDoneButton();
		invoiceCompletedPage.clickFeedbackSubmitBTN();

		// click on back on payment
		invoiceBillingPage.clickOnPaymentBackIcon();

		//invoiceBillingPage.clickOnInvoiceBackIcon();

		//invoiceListPage.clickOnInvoiceBackIcon();

		webDriverUtility.threadSleep(
				propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		// click on menu
		dashboardPage.clickOnMenu();

		// Click on inventory adjustment
		dashboardPage.ClickOnInventoryFeature();

		// Select adjustment type from the dropdown
		inventoryAdjustmentBillingScreen.selectAdjustmentTypeFromPopup("Others - StockIn");

		// Search product
		inventoryAdjustmentBillingScreen.clickOnProductSearchIcon();
		inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productname);

		// Get stock
		String soH = inventoryAdjustmentBillingScreen.fetchSOHNumber();
		// Stock validation

		AssertJUnit.assertEquals(soH, finalStocck);
		BaseTest.getLogger(VerifyNonNegativeStockHomeDeliveryToInvoiceTest.class)
				.info(className + "-" + "Stock matched");

		// Click on back icon
		inventoryAdjustmentBillingScreen.clickOnBackIcon();
		// Click on menu
		dashboardPage.clickOnMenu();

		// Sign out JB
		dashboardPage.signoutJbApp();
		}
		catch (Exception e) {
			BaseTest.getLogger(VerifyNonNegativeStockHomeDeliveryToInvoiceTest.class)
					.error(className + "-" + "Test failed due to " , e);
			throw e;
		}

	}
	
	
	
	


}

