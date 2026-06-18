package mobileTests.Transaction.Orders;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyOrderToInvoiceCreationTest extends BaseTest {

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	OrdersBillingPage obp;
	OrdersListPage olp;

	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil=new PropertyFileUtility();
		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		sp=new SignInPage();
		dbp=new DashboardPage();
		
		obp=new OrdersBillingPage();
		
		olp=new OrdersListPage();
		
	}
	
	
	@Test
	public void validateOrderToInvoiceCreationTest() {
		
		//click to signin button
		sp.clickOnSignInBtn();
		
		//click on order icon
		dbp.clickOnOrder();
		
		//product code
		String productcode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 6);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 0);
		String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		String productPrice = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 1);
		int Unitprice = Integer.parseInt(productPrice);

		//Create order and convert to invoice through order payment icon
		//obp.convertOrderIntoInvoice(productcode, productname, customerMobileNo);
		obp.createTakeAwayOrder(productcode, productname, customerMobileNo,Unitprice);
		
		//click on menu
		dbp.clickOnMenu();
		
		//click on order feature
		dbp.ClickOrderFeature();
		
		//convert order to invoice
		olp.convertOrderToInvoice("Order Confirmed ","Take Away");
		
		
		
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
