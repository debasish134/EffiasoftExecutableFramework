
package webTests.SalesManagement;
import java.awt.AWTException;
import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.HomePagee;
import webPages.Login.LoginPage;
import webPages.SalesManagement.ConsumerCustomer.CustomerPage;
@Listeners(reusableComponents.ListnerImplementation.class)
public class VerifyConsumerCustomerCreationTest extends BaseTest {
	HomePagee hp;
	CustomerPage cp;
	LoginPage lp;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	WebDriverUtility wutil;
	@BeforeMethod
	public void before() {
		hp=new HomePagee();
		cp=new CustomerPage();
		lp=new LoginPage();
		eutil=new ExcelFileUtility();
		putil=new PropertyFileUtility();
		wutil=new WebDriverUtility();

	}
	
	@Test(priority = 1)
	public void validateLoginTest() throws AWTException  {
		//wutil.screenshotEntirePage(driver, "loginpage");
		String LoginpageUrl = DriverManager.getWebDriver().getCurrentUrl();
		//Assert.assertTrue(LoginpageUrl.contains("Login"));
		Assert.assertEquals(putil.getPropertyFileData("loginpageUrl",IpathConstant.propertyFIlepath), LoginpageUrl);
		String USERNAME = putil.getPropertyFileData("username",IpathConstant.propertyFIlepath);
		String PASSWORD = putil.getPropertyFileData("BOpassword",IpathConstant.propertyFIlepath);
		lp.login(USERNAME,PASSWORD);
		
		
	
	}
	
	@Test(priority = 2)
	public void validateConsumerCustomerCreationTest() throws IOException {
		String CustomerNm = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer",1,3)+new WebDriverUtility().random();
		String phoneNO = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer",1,5)+ new WebDriverUtility().random();
		String name = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 1);
		String middlename =eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 2);
		String workphoneNo = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 4);
		String AltPhoneNumber = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 12);
		String AlternateemailId = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 6);
		String AdharNo = eutil.getNumericCellData(IpathConstant.excelFIlepath, "consumer", 1, 7, 12);
		String panN0 = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 14);
		String Area = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 8);
		String pincode = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 9);
		String street = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 10);
		String door = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 11);
		String address = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 13);
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		String HomepageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(putil.getPropertyFileData("HomepageUrl",IpathConstant.propertyFIlepath), HomepageUrl);
		hp.TransactionsalesMangement("Customers - Consumer");
		Reporter.log("Consumer-customer-clicked",true);
		cp.newCustomerDetails(CustomerNm,phoneNO,name,middlename,workphoneNo,AltPhoneNumber,AlternateemailId,
				AdharNo,panN0,Area,pincode,street,door,address);
		Reporter.log("customer created",true);
		//wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
		//String Expected_Customer_phoneNo = cp.validateCreatedCustomer(phoneNO);
		//Assert.assertEquals(phoneNO, Expected_Customer_phoneNo);
	//	Reporter.log("Customer validation sucessful",true);
		
	}
	
	@Test(priority = 3,retryAnalyzer = reusableComponents.RetryAnalyser.class)
	public void validateLogoutTest() {
		
		//RetryAnalyser.setRetryCount(2);
		
		//hp.click_Skip(driver,1);
		//Assert.fail();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		hp.logout_JB_BO();
		Reporter.log("LogOut From App",true);
		
		
		
	}
	
	

}
