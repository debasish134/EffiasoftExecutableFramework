package mobileTests.Transaction.Orders;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobileTests.Transaction.VerifyPurchaseInvoiceCreationTest;
import mobileTests.Transaction.VerifyPurchaseInvoiceEditAndStockvalidationTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyProductWithRuntimeCustomerOrderToInvoiceTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	OrdersBillingPage obp;
	OrdersListPage olp;
	ProductCreationPage pcp;
	ProductListPage pls;
	InventoryAdjustmentBillingScreen invBp;

	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();

		obp = new OrdersBillingPage();

		olp = new OrdersListPage();
		pcp = new ProductCreationPage();

		pls = new ProductListPage();
		invBp = new InventoryAdjustmentBillingScreen();

	}

	@Test
	public void validateOrderToInvoiceCreationTest() {

		// click to signin button
		sp.clickOnSignInBtn();
		
		//click on menu
		dbp.clickOnMenu();

		// click on order icon
		dbp.Clickproductfeature();

		String productName = wutil.getRandomDishName();
		int unitprice = wutil.random();
		String productcode = wutil.generateRandomProductCode();
		// create a product with department mapping
		pcp.newproductCreationWithMandatoryDetails(productName, productcode, "Default", unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		// click on order icon
		dbp.clickOnOrder();

		obp.clickOnProductSearchIcon();
		obp.enterDataProductSearchiconField(productcode);

		// long press product
		obp.longPressProduct(productName, 2000);

		// click on show advance option
		obp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			obp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		 String invoiceQunatity = String.valueOf(j);

		// apply header validation and click on Apply
		obp.applyHeaderValidation();
		obp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = obp.fetchSalesOrderPrice();

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(className + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch",e);
			throw e;
		}

		// click on checkout btn
		obp.clickOnProductCheckoutIcon();

		// click on payment icon
		obp.clickOnOrderPaymentIconInModifyScreen();

		// click on skip customer btn
		obp.clickOnCustomerSkipBtn();

		// click on runtime customer add icon in payment screen
		obp.clickOnRuntimeCustomerAddBtnInPayment();
		
		//click on add new customer btn
		obp.clickonRuntimeCustomerAddBtn();
		
		
		String customerfirstName = wutil.genearteRandomFirstname();
		String customerMobileNo=wutil.generateRandomMobileNumber();
		//Create runtime customer
		obp.CustomerNameHeaderValidation();
		obp.enterDataIntoCustomerNameField(customerfirstName);
		obp.CustomerMobileNoHeaderValidation();
		obp.enterDataIntoCustomerMobileNoField(customerMobileNo);
		obp.clickonRuntimeCustomerSaveBtn();
		
		//complete the payment
		obp.selectPaymentMode("Cash");
		obp.tapCustomKeyboardKey("enter");
		
		//click on next order btn
		obp.clickOnNextOrder();
		
		//Give Feedback
		obp.selectStars(3);
		obp.enterDataIntoFeedbackField("good product");
		obp.clickFeedbackSubmitBTN();
		
		//click on back icon
		obp.clickOnOrderBackIcon();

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
		String stock = invBp.fetchProductStock();
		
		
		
		//stock validation
		try {
			Assert.assertEquals("-"+invoiceQunatity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class).info(className+"-"+"sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"Stock mismathced",e);
			throw e;
			//Assert.fail();
			
			
			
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
		// srutil.stopRecording("warning popup");
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
