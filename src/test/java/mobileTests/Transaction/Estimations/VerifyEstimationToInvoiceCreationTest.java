package mobileTests.Transaction.Estimations;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Estimations.EstimationBillingPage;
import mobilePages.Transaction.Estimations.EstimationCompletedPage;
import mobilePages.Transaction.Estimations.EstimationListPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyEstimationToInvoiceCreationTest extends BaseTest {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	EstimationListPage elp;
	EstimationBillingPage ebp;
	EstimationCompletedPage ecmp;
	ProductCreationPage pcp;
	ProductListPage pls;
	CustomerCreationPage ccp;
	InventoryAdjustmentBillingScreen invBp;


	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil=new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		sp=new SignInPage();
		dbp=new DashboardPage();
		elp=new EstimationListPage();
		
		ebp=new EstimationBillingPage();
		pcp= new ProductCreationPage ();
		ecmp=new EstimationCompletedPage();
		pls=new ProductListPage();
		ccp=new CustomerCreationPage();
		invBp= new InventoryAdjustmentBillingScreen() ;


	}
	
	@Test
	public void validateEstimationCreationTest() throws Exception {
		//click to signin button
		sp.clickOnSignInBtn();
				
		//click on menu button
		dbp.clickOnMenu();
		
		dbp.clickOnProductFeature(BaseTest.platform);

		// Create product with mandatory details
		int unitprice = wutil.random();
		String productcode = wutil.generateRandomProductCode();
		String randomChracter = wutil.randomString(4);
   
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;		//String PriceCatalog = "Standard Purchase Price";
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice, "Standard Purchase Price");
		
		

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();
		
	


		// click on menu button
		dbp.clickOnMenu();
		wutil.threadSleep(
				putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		
	//dbp.ClickOnTransactionModule();
		dbp.swipe("down", DriverManager.getMobileDriver());
	//dbp.ClickOnTransactionModule();

		
		//Click on Estimation feature
		dbp.ClickEstimationsfeature();
		
		//click on Estimation creation Add icon
		elp.clickOnEstimationAddIcon();
		
		
		
		//Add product into cart
		ebp.clickOnEstimationSearchIcon();
		ebp.enterDataProductSearchiconField(productcode);
		
		int j;
		for (j = 0; j <= 1; j++) {
		ebp.addProductIntoCart(productname);
		}
		
		String ActualOrderAmnt = String.valueOf(unitprice*j);
		
		String expectedOrderPrice = ebp.fetchSalesEstimationPrice();
		try {
			Assert.assertEquals(ActualOrderAmnt, expectedOrderPrice);
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(className + "-" + "Product price and Sales order price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "product price and Sales order price mismatch");
		}

		//Add product into checkout screen
		ebp.clickOnProductCheckoutIcon();
		
		//click on checkout icon in modify screen
		ebp.clickOnEstimationCheckoutIconInModifyScreen();
		
		
		 String Customername=wutil.genearteRandomFirstname();
		    String CustomerMobile=wutil.generateRandomMobileNumber();
		ebp.clickOnAddNewCustomerBtn();
		
		ccp.addNewCustomer(Customername, CustomerMobile);
		
	
		//search customer
		ebp.enterDataIntocustomerSearchBarField(CustomerMobile);
		ebp.clickOnSearchedCustomer(CustomerMobile);
		
		//fetch Estimation number and click on next Estimation icon
		String estNo = ecmp.fetchEstimationNumber();
		ecmp.clickNextEstimationBTN();
		
		//click on back icon from estimation billing screen
		ebp.clickOnEstimationBackIcon();
		
		//click on menu button
		dbp.clickOnMenu();
				
		//Click on Estimation feature
		dbp.ClickEstimationsfeature();
		
		//search recent created estimation and convert the estimation to invoice
		elp.convertEstimationToInvoice(estNo);
		
		//click on menu
		dbp.clickOnMenu();
		
		//Signout JB
		dbp.signoutJbApp();				
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		
	}
	
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}
	
	
}
