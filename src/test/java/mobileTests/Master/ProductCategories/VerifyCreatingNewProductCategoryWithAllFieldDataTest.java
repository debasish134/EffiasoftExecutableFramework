package mobileTests.Master.ProductCategories;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import commonClass.ApplicationVariables;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyCreatingNewProductCategoryWithAllFieldDataTest extends BaseTest {

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCategoriesListPage pclp;
	ProductCategoryCreationPage pccp;
	
	
	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil=new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		sp=new SignInPage();
		dbp=new DashboardPage();
		pclp=new ProductCategoriesListPage();
		
		pccp=new ProductCategoryCreationPage();
		
		
	}
	
	@Test
	public void validateCategoryCreationTest() {
		//click to signin button
		sp.clickOnSignInBtn();
		
		//click on menu button
		dbp.clickOnMenu();
		
		//scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		
		//click on add icon from category list screen
		pclp.clickOnCategoryAddIcon();
		String randomChracter = wutil.randomString(2);
        String CatrgotyName =  eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		
		
	pccp.CategoryCreationwitAllDetails(CatrgotyName,"ITEM", "Default", "10% Discount", "Category Created Successfully",BaseTest.platform);
		
		pccp.clickProductCategorySaveIcon();
		
		pccp.clickProductCategoryBackIcon();
		
		pclp.clickOnCategoryBackIcon();
		
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		
		
		
	}
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}
	
	
}
