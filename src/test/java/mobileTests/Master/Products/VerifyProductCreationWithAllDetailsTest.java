package mobileTests.Master.Products;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyProductCreationWithAllDetailsTest extends BaseTest {
	
	
	SignInPage sp;
	DashboardPage dp;
	ProductCreationPage pcp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	
	ProductListPage plp;

	@BeforeMethod
	public void before() {
		//dmanager=new DriverManager();
		putil=new PropertyFileUtility();
		AndroidDriver driver = (AndroidDriver)DriverManager.getMobileDriver();
		driver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		sp=new SignInPage();
		dp=new DashboardPage();
		pcp=new ProductCreationPage();
		plp= new ProductListPage();

	}
	
	
	
	@Test
	public void validateProductCreationwithAllDetailsTest() throws InterruptedException {
		
		
		sp.clickOnSignInBtn();
		dp.clickOnMenu();
		dp.clickOnProductFeature(BaseTest.platform);
		int unitprice = wutil.random();
		 String randomChracter = wutil.randomString(2);
		String productcode=unitprice+randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)+randomChracter;
	//	pcp.productCreationWithAllDetails(productname, productcode, unitprice, "default", "brand", "department","desc", "BUY","yggh");
		pcp.clickOnSaveIcon();
		plp.clickOnProductBackIcon();
		dp.clickOnMenu();
		 dp.signoutJbApp();
		 
		 
	  String text = pcp.productcreationvalidation(productcode);
	    Assert.assertEquals(productcode, text);
		

}
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver driver = (AndroidDriver)DriverManager.getMobileDriver();
		driver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}
}
