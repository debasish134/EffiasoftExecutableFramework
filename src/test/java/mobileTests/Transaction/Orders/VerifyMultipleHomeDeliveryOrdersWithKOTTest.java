package mobileTests.Transaction.Orders;

import java.util.Map;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Agents.AgentsListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.DeliveryOrders.DeliveryOrdersPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.KitchenOrders.KitchenOrdersPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyMultipleHomeDeliveryOrdersWithKOTTest extends BaseTest {

    String className = Thread.currentThread().getStackTrace()[1].getClassName();
    WebDriverUtility webDriverUtility;
    ExcelFileUtility excelFileUtility;
    PropertyFileUtility propertyFileUtility;
    SignInPage signInPage;
    DashboardPage dashboardPage;
    ProductCreationPage productCreationPage;
    ProductListPage productListPage;
    PurchaseCompletedPage purchaseCompletedPage;
    InventoryAdjustmentBillingScreen inventoryAdjustmentBillingScreen;
    OrdersBillingPage ordersBillingPage;
    OrdersListPage ordersListPage;
    InvoiceCompletedPage invoiceCompletedPage;
    AgentsListPage agentsListPage;
    DeliveryOrdersPage deliveryOrdersPage;
    InvoiceBillingPage invoiceBillingPage;
    InvoiceListPage invoiceListPage;
    KitchenOrdersPage kitchenOrdersPage;

    @BeforeMethod
    public void before() {
        AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
        propertyFileUtility = new PropertyFileUtility();
        androidDriver.activateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
        webDriverUtility = new WebDriverUtility();
        excelFileUtility = new ExcelFileUtility();
        signInPage = new SignInPage();
        dashboardPage = new DashboardPage();
        productCreationPage = new ProductCreationPage();
        productListPage = new ProductListPage();
        purchaseCompletedPage = new PurchaseCompletedPage();
        inventoryAdjustmentBillingScreen = new InventoryAdjustmentBillingScreen();
        ordersBillingPage = new OrdersBillingPage();
        ordersListPage = new OrdersListPage();
        invoiceCompletedPage = new InvoiceCompletedPage();
        agentsListPage = new AgentsListPage();
        deliveryOrdersPage = new DeliveryOrdersPage();
        invoiceBillingPage = new InvoiceBillingPage();
        invoiceListPage = new InvoiceListPage();
        kitchenOrdersPage = new KitchenOrdersPage();
    }

    @AfterMethod(alwaysRun = true)
    public void after() {
        AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
        androidDriver.terminateApp(propertyFileUtility.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
    }

    @Test
    public void verifyMultipleHomeDeliveryOrdersWithKOTTest() throws Exception {
    	try {
        String customerMobileNo = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);

        // Sign in and navigate
        signInPage.clickOnSignInBtn();
        dashboardPage.clickOnMenu();
        dashboardPage.Clickproductfeature();
        productCreationPage.createMultipleProducts(3);

        // Fetch product details
        Map<String, String> firstProduct = productCreationPage.getProductDetails(0);
        String productName1 = firstProduct.get("productName");
        String productCode1 = firstProduct.get("productCode");

        Map<String, String> secondProduct = productCreationPage.getProductDetails(1);
        String productName2 = secondProduct.get("productName");
        String productCode2 = secondProduct.get("productCode");

        Map<String, String> thirdProduct = productCreationPage.getProductDetails(2);
        String productName3 = thirdProduct.get("productName");
        String productCode3 = thirdProduct.get("productCode");

        productListPage.clickOnProductBackIcon();

        // Navigate to Orders and create orders
        dashboardPage.clickOnOrder();

        Map<String, String> orderDetails1 = ordersBillingPage.createMultipleHomeDeliveryOrders(productName1, productCode1, customerMobileNo, 2);
        String orderNo1 = orderDetails1.get("orderNo");
        //String orderTime1 = orderDetails1.get("orderTime");

        Map<String, String> orderDetails2 = ordersBillingPage.createMultipleHomeDeliveryOrders(productName2, productCode2, customerMobileNo, 2);
        String orderNo2 = orderDetails2.get("orderNo");
       // String orderTime2 = orderDetails2.get("orderTime");

        Map<String, String> orderDetails3 = ordersBillingPage.createMultipleHomeDeliveryOrders(productName3, productCode3, customerMobileNo, 2);
        String orderNo3 = orderDetails3.get("orderNo");
        //String orderTime3 = orderDetails3.get("orderTime");

        ordersBillingPage.clickOnOrderBackIcon();
       
        dashboardPage.clickOnMenu();

        // Verify KOT presence before dispatch
        dashboardPage.clickOnKitchenOrderFeature();
        
        kitchenOrdersPage.firstKOT();
        
        kitchenOrdersPage.verifyKOTIsPresent(productName1);
        kitchenOrdersPage.verifyKOTIsPresent(productName2);
        kitchenOrdersPage.verifyKOTIsPresent(productName3);
        
        kitchenOrdersPage.clickOnKitchOrderBackIcon();
        
        //create agents
        dashboardPage.clickOnMenu();

        // Create agents
        dashboardPage.clickAgentsFeature();
        String agent1 = agentsListPage.createNewAgent();
        agentsListPage.clickOnSaveButton();
        String agent2 = agentsListPage.createNewAgent();
        agentsListPage.clickOnSaveButton();
        String agent3 = agentsListPage.createNewAgent();
        agentsListPage.clickOnSaveButton();
        agentsListPage.clickOnBackIcon();

        // Dispatch orders
        dashboardPage.clickOnMenu();
        dashboardPage.clickDeliveryOrderFeature();
        deliveryOrdersPage.orderDispatch(orderNo1, agent1);
        invoiceBillingPage.clickOnInvoiceBackIcon();
        invoiceListPage.clickOnInvoiceBackIcon();

        dashboardPage.clickOnMenu();
        dashboardPage.clickDeliveryOrderFeature();
        deliveryOrdersPage.orderDispatch(orderNo2, agent2);
        invoiceBillingPage.clickOnInvoiceBackIcon();
        invoiceListPage.clickOnInvoiceBackIcon();

        dashboardPage.clickOnMenu();
        dashboardPage.clickDeliveryOrderFeature();
        deliveryOrdersPage.orderDispatch(orderNo3, agent3);
        invoiceBillingPage.clickOnInvoiceBackIcon();
        invoiceListPage.clickOnInvoiceBackIcon();

        // Verify KOT absence after dispatch
        dashboardPage.clickOnMenu();
        dashboardPage.clickOnKitchenOrderFeature();
        
        kitchenOrdersPage.firstKOT();
        
        kitchenOrdersPage.verifyKOTIsAbsent(productName1);
        kitchenOrdersPage.clickOnKitchOrderBackIcon();
        dashboardPage.clickOnMenu();
        dashboardPage.clickOnKitchenOrderFeature();
        kitchenOrdersPage.firstKOT();
        kitchenOrdersPage.verifyKOTIsAbsent(productName2);
        kitchenOrdersPage.clickOnKitchOrderBackIcon();
        dashboardPage.clickOnMenu();
        dashboardPage.clickOnKitchenOrderFeature();
        kitchenOrdersPage.firstKOT();
        kitchenOrdersPage.verifyKOTIsAbsent(productName3);
        kitchenOrdersPage.clickOnKitchOrderBackIcon();
        dashboardPage.clickOnMenu();
        dashboardPage.clickOnKitchenOrderFeature();
        kitchenOrdersPage.firstKOT();

        kitchenOrdersPage.clickOnKitchOrderBackIcon();

        // Sign out
        dashboardPage.signoutJbApp();
    	} catch (Exception e) {
    		throw e;
		}
    }
}