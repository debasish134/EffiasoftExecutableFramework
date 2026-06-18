package mobileTests.Master.Products;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductPreviewPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.WebDriverUtility;
//@Test(singleThreaded = true)
public class VerifyProductEditFunctionalityTest extends BaseTest{
	SignInPage sp;
	DashboardPage dp;
	ProductCreationPage pcp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	int unitprice;
	String randomChracter;
	String productname ;
	ProductListPage pls;
	ProductPreviewPage ppreview;
	
	@BeforeMethod
	public void setup() {
	//	AppiumDriver driver = DriverManager.getMobileDriver();
		
		sp=new SignInPage();
		dp=new DashboardPage();
		sp.clickOnSignInBtn();
		dp.clickOnMenu();
		dp.clickOnProductFeature(BaseTest.platform);
		pcp=new ProductCreationPage();
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		pls=new ProductListPage();
		ppreview=new ProductPreviewPage();
	}
	@Test(priority = 1)
	public void verifyproductCreationTestFunctionality() {
		 unitprice = wutil.random();
		  randomChracter = wutil.randomString(2);
		String productcode=unitprice+randomChracter.toString();
		 productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)+randomChracter;
		 pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default",unitprice);
		 pcp.clickOnSaveIcon();
		 pcp.clickOnBackIconInProductPreview();
		 pls.searchProduct(productname);
			
			pls.clickOnSearchedProduct(productname);
			ppreview.clickEditicon();
			pcp.clickOnSaveIcon();
	}
	
	

}
