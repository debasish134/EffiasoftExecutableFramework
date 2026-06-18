package webTests.Master.VariantsMaster;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.WebDriverUtility;
import webPages.Master.VariantMasters.VariantMasterCreationPage;
import webPages.Master.VariantMasters.VariantMasterListPage;

// // Created By Deepshikha 24-03-2026
public class BackOffice_VariantsMasterTest extends BaseTest {
	
	//object creation
	
	WebDriverUtility webDriverUtility;
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	VariantMasterListPage bO_VariantMasterOptionListPage;
	VariantMasterCreationPage bO_VariantMasterCreationPage;
	ExcelFileUtility eutil;
	
	// Object intialization
	// Created By Deepshikha 24-03-2026
	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_VariantMaster_page() {
		bO_VariantMasterOptionListPage=new VariantMasterListPage();
		webDriverUtility = new WebDriverUtility();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();		
		refDashboardBackOffice.fn_Login_And_Open_Page("Variants Masters");
		bO_VariantMasterCreationPage =new VariantMasterCreationPage();
		eutil = new ExcelFileUtility();

	}

	//Test script
	
	//creation of variant option name
	// Created By Deepshikha 24-03-2026
	
	@Test
	public void variantOptionNameCreation() {
		
		String randomString=webDriverUtility.randomString(2);
		webDriverUtility.frameByIndex(3);
		bO_VariantMasterOptionListPage.clickOnAddButton();
		String optname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 10, 0)+randomString;
		bO_VariantMasterCreationPage.enterDataIntoOptionName(optname);
		bO_VariantMasterCreationPage.clickOnSaveButton();
		bO_VariantMasterOptionListPage.clearSearchPath();
		bO_VariantMasterOptionListPage.enteredDataIntoSearchBar(optname);
		//bO_VariantMasterOptionListPage.clickOnSearchButton();
		bO_VariantMasterOptionListPage.validateCreatedOptionName(optname);
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	// Created By Deepshikha 27-03-2026
	@Test
	public void variantOptionNameEdit() {
		String randomString=webDriverUtility.randomString(2);
		webDriverUtility.frameByIndex(3);
		bO_VariantMasterOptionListPage.clickOnAddButton();
		String optname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 10, 0)+randomString;
		bO_VariantMasterCreationPage.enterDataIntoOptionName(optname);
		bO_VariantMasterCreationPage.clickOnSaveButton();
		bO_VariantMasterOptionListPage.clearSearchPath();
		bO_VariantMasterOptionListPage.enteredDataIntoSearchBar(optname);
		bO_VariantMasterOptionListPage.validateCreatedOptionName(optname);
		bO_VariantMasterOptionListPage.clickOnEditBtnOptionname();
		bO_VariantMasterCreationPage.editOptionName(optname);
		bO_VariantMasterCreationPage.clickOnSaveButton();
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	// Created By Deepshikha 27-03-2026
	@Test
	public void variantOptionNameDelete() {
		String randomString=webDriverUtility.randomString(2);
		webDriverUtility.frameByIndex(3);
		bO_VariantMasterOptionListPage.clickOnAddButton();
		String optname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 10, 0)+randomString;
		bO_VariantMasterCreationPage.enterDataIntoOptionName(optname);
		bO_VariantMasterCreationPage.clickOnSaveButton();
		bO_VariantMasterOptionListPage.clearSearchPath();
		bO_VariantMasterOptionListPage.enteredDataIntoSearchBar(optname);
		bO_VariantMasterOptionListPage.validateCreatedOptionName(optname);
		bO_VariantMasterOptionListPage.clickOnDeleteButton();
		bO_VariantMasterOptionListPage.variantOptionNameValidationAfterDelete(optname, false);
		DriverManager.getWebDriver().switchTo().parentFrame();
		
	}
	
	// Logout application
	   @AfterMethod(alwaysRun = true)
	   public void fn_Logout_Application(ITestResult result) {
		refDashboardBackOffice.fn_Verify_Logout_Process();
}

}