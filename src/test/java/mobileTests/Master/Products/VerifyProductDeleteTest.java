package mobileTests.Master.Products;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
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

@Listeners(reusableComponents.ListnerImplementation.class)
public class VerifyProductDeleteTest extends BaseTest {
	private final Logger logger=LogManager.getLogger(VerifyProductDeleteTest.class);
	private final Logger errorlogger=LogManager.getLogger(IpathConstant.error);
	
	SignInPage sp;
	DashboardPage dp;
	ProductCreationPage pcp;
	ProductListPage pls;
	DriverManager dmanager;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	@BeforeMethod
	public void before() {
		//dmanager=new DriverManager();
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil=new PropertyFileUtility();
		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		//putil=new PropertyFileUtility();
		sp=new SignInPage();
		dp=new DashboardPage();
		pcp=new ProductCreationPage();
		pls=new ProductListPage();
	}
	@Test
	public void validateProductDeleteTest() {
		try {
			logger.info("Test started: Product creation, search and deletion");
			
			//App signin
		  sp.clickOnSignInBtn();
			
			//From menu navigate to products feature
			
			dp.clickOnMenu();
			dp.clickOnProductFeature(BaseTest.platform);
			
			//Create a new product
					
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode=unitprice+randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)+randomChracter;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default",unitprice);
			pcp.clickOnSaveIcon();
			
			//Navigate to product list screen
			pcp.clickOnBackIconInProductPreview();
			
			//Search created product using product name
			pls.searchProduct(productname);
			
			//Record has been deleted Successfully
			//Delete product 
			pls.deleteproduct(productname);
			
			logger.info("Test passed: Product created, searched and deleted successfully");
		} catch (Exception e) {
			errorlogger.error("test script execution failed due to -:",e);
			Assert.fail("test script failed",e);
		}
		
	}
	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
