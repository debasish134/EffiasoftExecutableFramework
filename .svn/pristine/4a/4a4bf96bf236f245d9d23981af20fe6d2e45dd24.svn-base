package mobileTests.Master.ProductCategories;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyValidationForProductCategoryCreationwithExistingnameTest extends BaseTest {
	
	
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
		srutil.startRecording();
		

	}
	
	@Test
	public void validateExistingCategoryNameMessage() {
		//click to signin button
				sp.clickOnSignInBtn();
				
				//click on menu button
				dbp.clickOnMenu();
				
				//scroll to category feature and click on that
				dbp.clickOnProductCategoriesFeature();
				
				//click on add icon from category list screen
				pclp.clickOnCategoryAddIcon();
				
				//validate category name header
				pccp.categoryNameHeaderValidation();
				
				//read last category name from excelsheet
				String categoryname = eutil.readLastData("scriptdata", IpathConstant.excelFIlepath, 1);
				
				//Enter existing category name into category name text field
				pccp.enterDataIntoCategorynameField(categoryname);
				
				//click on save icon
				pccp.clickProductCategorySaveIcon();
				
				//Error message validation
				pccp.categoryNameExistErrorMessageValidation(BaseTest.platformType);
				
				pccp.clickProductCategoryBackIcon();
				
				pclp.clickOnCategoryBackIcon();
				
				dbp.clickOnMenu();
				dbp.signoutJbApp();

	}
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		srutil.stopRecording("Warning popup");
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
