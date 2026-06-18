package mobileTests.Transaction.Estimations;

import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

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
import mobileTests.Transaction.Production.VerifyNonNegativeStockProductionTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyHomeDeliveryEstimationToOrderStockTest extends BaseTest {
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
		//androidDriver.activateApp(
			//	propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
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
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		// srutil.stopRecording("Customer selection page is displayed after clicking the
		// proceed button in Order page");

		//androidDriver.terminateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

	@Test
	public void verifyHomeDeliveryEstimationToOrderStockTest() throws Exception {
		try {
			//String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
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
			String productName = webDriverUtility.getRandomDishName();

			productCreationPage.newproductCreationWithMandatoryDetails(productName, productcode, "Default",unitprice);

			// click on backicon in product preview screen
			//productcreationPage.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			productListPage.clickOnProductBackIcon();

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
				inventoryAdjustmentBillingScreen.addProductIntoCart(productName);
				
			}
			
			String selectedStock = String.valueOf(i);
			inventoryAdjustmentBillingScreen.clickOnReturnButtonOnKeypad();

			// click on proceed button
			inventoryAdjustmentBillingScreen.clickOnProceedButton();

			// validate the stock on hand
			String expectedValue = inventoryAdjustmentBillingScreen.getStonkOnHandTxt();

			// stock validation

			AssertJUnit.assertEquals(selectedStock, expectedValue);
			BaseTest.getLogger(VerifyHomeDeliveryEstimationToOrderStockTest.class)
					.info(className + "-" + "Stock matched");

			// click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();

			// click on cancel button
			inventoryAdjustmentBillingScreen.clickOnCancelButton();

			// dashboard menu
			dashboardPage.clickOnMenu();
			
			dashboardPage.swipe("down", DriverManager.getMobileDriver());


			// reach estimations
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
				estimationBillingPage.addProductIntoCart(productName);
			}

			String finalStock = String.valueOf(i - j);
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


			// dashboard menu 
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
			System.out.println("Value of area is " + area);
			
			
			String address = estimationCompletedPage.fetchAddress(BaseTest.platform);
			System.out.println("Value of Address is " + address);


			String expectedFullAdd = area;
			String expectedFullAddress = area1+", "+expectedFullAdd.trim();
			System.out.println("Value of FullAddress is " + expectedFullAddress);

			// proceed
			estimationCompletedPage.clickOnProceedButton();

			String orderNo = estimationCompletedPage.fetchOrderNumber(BaseTest.platform);
			System.out.println("Order number is " + orderNo);


			String actualAddress = estimationCompletedPage.fetchAddressInSummary(BaseTest.platform);
			System.out.println("Value of ActualAddress is " + actualAddress);

			
			// validation of address in summary
			AssertJUnit.assertEquals(expectedFullAddress, actualAddress);
			BaseTest.getLogger(VerifyHomeDeliveryEstimationToOrderStockTest.class)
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

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on back icon
			agentsListPage.clickOnBackIcon();

			// click on menu
			dashboardPage.clickOnMenu();
			// clikc on delivery order
			dashboardPage.clickDeliveryOrderFeature();
			// click on order
			webDriverUtility.scrollByText(orderNo, DriverManager.getMobileDriver(), BaseTest.platform);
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

			// click on sort
			invoiceBillingPage.clickOnSortingAndActionsIcon();
			// click on collect payment
			invoiceBillingPage.clickOnCollectPayment();
			webDriverUtility.scrollByText(orderNo, DriverManager.getMobileDriver(), BaseTest.platform);

			// click on payment
			invoiceBillingPage.validateAndClickOnPayment(invNo, orderNo, BaseTest.platform);

			
			invoiceBillingPage.selectPaymentMode("Cash", BaseTest.platform);
			// click on cash and enter
			invoiceBillingPage.clickOnNumberPadEnter();
			//invoiceBillingPage.tapCustomKeyboardKey("enter");
			String inv2 = invoiceCompletedPage.fetchInvoiceNumber(BaseTest.platform);
			AssertJUnit.assertEquals(invNo, inv2);
			BaseTest.getLogger(VerifyHomeDeliveryEstimationToOrderStockTest.class)
					.info(className + "-" + "Inv No matched");

			// click on next
			invoiceCompletedPage.clickNextInvoiceBTN();
			// fetch inv no

			// Validating the inv no
			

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
			inventoryAdjustmentBillingScreen.enterDataProductSearchiconField(productName);

			// Get stock
			String soH = inventoryAdjustmentBillingScreen.fetchSOHNumber();
			// Stock validation
			AssertJUnit.assertEquals(soH, finalStock);
			BaseTest.getLogger(VerifyNonNegativeStockProductionTest.class).info(className + "-" + "Stock matched");

			// Click on back icon
			inventoryAdjustmentBillingScreen.clickOnBackIcon();
			// Click on menu
			dashboardPage.clickOnMenu();

			// Sign out JB
			dashboardPage.signoutJbApp();
		} catch (Exception e) {
			BaseTest.getLogger(VerifyHomeDeliveryEstimationToOrderStockTest.class)
					.error(className + "-" + "Test failed due to ", e);
			throw e;
		}

	}
}
