package mobileTests.Master.Products;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
@Listeners(reusableComponents.ListnerImplementation.class)
public class VerifyProductCreationTest extends BaseTest  {
	SignInPage sp;
	DashboardPage dp;
	ProductCreationPage pcp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductListPage plp;
	//DriverManager dmanager;

	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil=new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		sp=new SignInPage();
		dp=new DashboardPage();
		pcp=new ProductCreationPage();
		plp= new ProductListPage();
	}
	@Test
	public void validateProductCreationTest() throws InterruptedException {
		
		
		sp.clickOnSignInBtn();
		dp.clickOnMenu();
		//dp.Clickproductfeature();
		
		int unitprice = wutil.random();
		 String randomChracter = wutil.randomString(2);
		String productcode=unitprice+randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)+randomChracter;
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default",unitprice);
		 pcp.clickOnSaveIcon();
		 plp.clickOnProductBackIcon();
		dp.clickOnMenu();
		 dp.signoutJbApp();
		 
		 
	  String text = pcp.productcreationvalidation(productcode);
	    Assert.assertEquals(productcode, text);
		
		
		
	}
	
	/*@Test
	public void checkrandomname() {
		System.out.println(wutil.genearteRandomFirstname()+" "+wutil.genearteRandomLastname());
		System.out.println(wutil.generateRandomEmail());
	}*/

	@AfterMethod(alwaysRun = true)
	public void after() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}
	
}
