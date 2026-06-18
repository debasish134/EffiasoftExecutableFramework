package webTests.Master.ProductBrand;

import java.io.File;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_Products;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.ProductBrand.BO_BrandCreationPage;
import webPages.Master.ProductBrand.BO_BrandListPage;

public class POS_ProductBrandTest extends BaseTest {
	
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_Products refProductsBackOffice;
	WebDriverUtility webDriverUtility;
	BO_BrandListPage bO_BrandListPage;
	BO_BrandCreationPage bO_BrandCreationPage;
	ExcelFileUtility eutil;
	
	
	
	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_Brand_page() {
		bO_BrandListPage=new BO_BrandListPage();
		webDriverUtility = new WebDriverUtility();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		
		String productBrandScreen = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "productBrandScreen");
		refDashboardBackOffice.fn_Login_And_Open_Page(productBrandScreen);
		bO_BrandCreationPage =new BO_BrandCreationPage();
		eutil = new ExcelFileUtility();

	}
	
	
	
	//Created By Priyanka Z 10-03-2026
	@Test(priority=0)
	public void verifyElementsOnBrandListPageTest()
	{
		
		bO_BrandListPage.Check_Element_Display();
		DriverManager.getWebDriver().switchTo().parentFrame();

	}
	
	
	//Created By Priyanka Z 10-03-2026
	@Test(priority=1)
	public void verifyBrandCreationWithAllDetailsAndSearchValidationTest()
	{
		webDriverUtility.frameByIndex(3);
		bO_BrandListPage.clickOnBrandAddIcon();
		String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + webDriverUtility.random();
		String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 1);
		String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 2);
		String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 3);
		bO_BrandCreationPage.BrandCreation_withAllData(BrandName,Manufacturer,DiscountName,Description);
		bO_BrandListPage.clearSerachBar();
		bO_BrandListPage.enterDataIntoSearchBar(BrandName);
		bO_BrandListPage.clickOnSearchIcon();
		bO_BrandListPage.validatedCreatedBrand(BrandName);


		
	}
	
	
	//Created By Priyanka Z 10-03-2026
	@Test(priority=2)
	 public void createBrandWithMandatoryDetailsAndSearchValidationTest ()
	 {
		 webDriverUtility.frameByIndex(3);
			bO_BrandListPage.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + webDriverUtility.random();

			bO_BrandCreationPage.BrandCreation_withMandatoryData(BrandName);
			bO_BrandListPage.clearSerachBar();
			bO_BrandListPage.enterDataIntoSearchBar(BrandName);
			bO_BrandListPage.clickOnSearchIcon();
			bO_BrandListPage.validatedCreatedBrand(BrandName);


	 }
	
	
	//Created By Priyanka Z 10-03-2026
	@Test(priority=3)
	public void brandMandatoryFieldValidationTest()
	{
		 webDriverUtility.frameByIndex(3);
		bO_BrandListPage.clickOnBrandAddIcon();
		bO_BrandCreationPage.clickProductBrandSaveIcon();
		bO_BrandCreationPage.BrandNameMandatoryFieldValidation();
		bO_BrandCreationPage.clickProductBrandCloseIcon();
		DriverManager.getWebDriver().switchTo().parentFrame();


		
	}
	
	
	//Created By Priyanka Z 10-03-2026
	@Test(priority=4)
	public void editBrandWithAllDetailsAndSearchValidationTest()
	{
		webDriverUtility.frameByIndex(3);
		bO_BrandListPage.clickOnBrandAddIcon();
		String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + webDriverUtility.random();
		String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 1);
		String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 2);
		String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 3);
		bO_BrandCreationPage.BrandCreation_withAllData(BrandName,Manufacturer,DiscountName,Description);
		bO_BrandListPage.clearSerachBar();
		bO_BrandListPage.enterDataIntoSearchBar(BrandName);
		bO_BrandListPage.clickOnSearchIcon();
		bO_BrandListPage.validatedCreatedBrand(BrandName);	
		webDriverUtility.frameByIndex(3);
		bO_BrandListPage.clickOnEditIcon();
		String BrandName1 = GenericMethods.generateBrandName();
		String Manufacturer1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 7, 1);
		String DiscountName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 7, 2);
		String Description1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 7, 3);
		bO_BrandCreationPage.EditBrand_withAllData(BrandName1, Manufacturer1, DiscountName1, Description1);
		bO_BrandListPage.clearSerachBar();
		bO_BrandListPage.enterDataIntoSearchBar(BrandName1);
		bO_BrandListPage.clickOnSearchIcon();
		bO_BrandListPage.validatedCreatedBrand(BrandName1);	

	}
	
	
	//Created By Priyanka Z 11-03-2026
	@Test(priority=5)
	public void verifyDeleteCreatedBrandAndSearchValidationTest()
	{
		webDriverUtility.frameByIndex(3);
		bO_BrandListPage.clickOnBrandAddIcon();
		String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + webDriverUtility.random();

		bO_BrandCreationPage.BrandCreation_withMandatoryData(BrandName);
		bO_BrandListPage.clearSerachBar();
		bO_BrandListPage.enterDataIntoSearchBar(BrandName);
		bO_BrandListPage.clickOnSearchIcon();
		bO_BrandListPage.validatedCreatedBrand(BrandName);
		 webDriverUtility.frameByIndex(3);
		bO_BrandListPage.clickOnDeleteIcon();
		bO_BrandListPage.clickOnYesBtnForDeleteBrand();
		bO_BrandListPage.brandValidationAfterDelete(BrandName, false);
		DriverManager.getWebDriver().switchTo().parentFrame();

		
		
	}
	
	//Created By Priyanka Z 11-03-2026
	@Test(priority=6)
	public void CreateBrandWithExistingNameAndValidateErrorTest()
	{
		 webDriverUtility.frameByIndex(3);
			bO_BrandListPage.clickOnBrandAddIcon();
			String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + webDriverUtility.random();

			bO_BrandCreationPage.BrandCreation_withMandatoryData(BrandName);
			bO_BrandListPage.clearSerachBar();
			bO_BrandListPage.enterDataIntoSearchBar(BrandName);
			bO_BrandListPage.clickOnSearchIcon();
			bO_BrandListPage.validatedCreatedBrand(BrandName);			
			 webDriverUtility.frameByIndex(3);
			bO_BrandListPage.clickOnBrandAddIcon();
			bO_BrandCreationPage.BrandCreation_withMandatoryData(BrandName);
			bO_BrandCreationPage.BrandNameExistErrorMessageValidation();
			bO_BrandCreationPage.clickProductBrandCloseIcon();
			DriverManager.getWebDriver().switchTo().parentFrame();

		
	}
	
	//Created By Priyanka Z 11-03-2026
	@Test(priority=7)
	public void fn_Verify_Export_Master_Records() {


		bO_BrandListPage.fn_Export_Master_Records("pdf");
		bO_BrandListPage.fn_Export_Master_Records("excel all columns");
		bO_BrandListPage.fn_Export_Master_Records("excel current view");
		bO_BrandListPage.fn_Export_Master_Records("xml");


	}
	
	//Created By Priyanka Z 11-03-2026
	@Test(priority=8)

	public void VerifyViewChangeHistoryWithoutRecordSelectionAndValidateErrorMessageTest ()
	{
		
		webDriverUtility.frameByIndex(3);
		bO_BrandListPage.click_OnMiscButton();
		bO_BrandListPage.click_OnViewChangeHistory();
		bO_BrandListPage.recordSelectionErrorMessage();		
		DriverManager.getWebDriver().switchTo().parentFrame();

		
	}
	
	
	
	
	
	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		refDashboardBackOffice.fn_Verify_Logout_Process();
	}

}
