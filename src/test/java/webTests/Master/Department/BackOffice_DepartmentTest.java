package webTests.Master.Department;

import java.io.File;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.Department.BODepartmentCreationPage;
import webPages.Master.Department.BODepartmentListPage;

public class BackOffice_DepartmentTest extends BaseTest {
	
	BackOffice_Login backOffice_Login;
	WebDriverUtility webDriverUtility;
   BackOffice_Dashboard backOffice_Dashboard;
   BODepartmentListPage bO_DepartmentListPage;
   BODepartmentCreationPage bO_DepartmentCreationPage;
   ExcelFileUtility excelFileUtility;
	
	@BeforeMethod(alwaysRun=true)
	public void loginAppAndClickonPage()
	{
		webDriverUtility = new WebDriverUtility();
		backOffice_Login = new BackOffice_Login();
		backOffice_Dashboard = new BackOffice_Dashboard();
	    bO_DepartmentListPage = new BODepartmentListPage();
		bO_DepartmentCreationPage = new BODepartmentCreationPage();
		excelFileUtility = new ExcelFileUtility();
		String departmentsScreen = PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "backofficescreen.Json" , "departmentsScreen");
		backOffice_Dashboard.fn_Login_And_Open_Page(departmentsScreen);
	}
	// Created By Mohan on 24/03/2026
	@Test(priority = 0)
public void verifyAllDepartmentElementsDisplayedTest() {
		webDriverUtility.frameByIndex(3);
		//verify category screen Element display or not
	bO_DepartmentListPage.checkDepartmentListElementDisplay();
    DriverManager.getWebDriver().switchTo().parentFrame();

	}
	// Created By Mohan on 24/03/2026
	@Test(priority = 1)
	
	public void verifyDepartmentMandatoryFieldValidationTest() {
			webDriverUtility.frameByIndex(3);
			
			//click on Add button
			bO_DepartmentListPage.clickOnAddButton();
			bO_DepartmentCreationPage.clickSaveButton();
			bO_DepartmentCreationPage.mandatroyErrorMessageValidation();
		    DriverManager.getWebDriver().switchTo().parentFrame();
	}	
	// Created By Mohan on 26/03/2026
	
	@Test(priority = 2)
	public void verifyDepartmentCreationWithSameName() {
		String departmentname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,0);
		webDriverUtility.frameByIndex(3);
		bO_DepartmentListPage.clickOnAddButton();
		bO_DepartmentCreationPage.enterDepartmentName(departmentname);
		bO_DepartmentCreationPage.clickSaveButton();
		bO_DepartmentListPage.clickOnAddButton();
		bO_DepartmentCreationPage.enterDepartmentName(departmentname);
		bO_DepartmentCreationPage.clickSaveButton();
		bO_DepartmentCreationPage.departmentWithSameNameErrorMessageValidation();
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	// Created By Mohan on 24/03/2026
	@Test(priority = 3)
	public void createDepartmentWithMandatoryDetails()
	{
		
		String Random = webDriverUtility.randomString(2);
		String departmentname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,0) + Random;
		String discountrule = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,1);
		webDriverUtility.frameByIndex(3);
		bO_DepartmentListPage.clickOnAddButton();
		bO_DepartmentCreationPage.enterDepartmentName(departmentname);
		bO_DepartmentCreationPage.selectDiscount(discountrule);
		System.out.println("Driver: " + DriverManager.getWebDriver());
		bO_DepartmentCreationPage.clickSaveButton();
		bO_DepartmentListPage.enterDataInSearchBar(departmentname);
		bO_DepartmentListPage.validateCreatedDepartment(departmentname);
        DriverManager.getWebDriver().switchTo().parentFrame();
	}
	// Created By Mohan on 26/03/2026
	
	@Test(priority = 4)
	public void createDepartmentWithAllDetails()
	{	
		String Random = webDriverUtility.randomString(2);
		String departmentname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,0)+ Random;
		String discountrule = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,1);
		String parentdept = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,2);
		String depthead = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,3);
		String deptdis = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,4);
		webDriverUtility.frameByIndex(3);
		bO_DepartmentListPage.clickOnAddButton();
		bO_DepartmentCreationPage.enterDepartmentName(departmentname);
		bO_DepartmentCreationPage.selectDiscount(discountrule);
		bO_DepartmentCreationPage.selectParentDepartment(parentdept);
		bO_DepartmentCreationPage.selectDepartmentHead(depthead);
		bO_DepartmentCreationPage.enterDepartmentDescription(deptdis);
		System.out.println("Driver: " + DriverManager.getWebDriver());
		bO_DepartmentCreationPage.clickSaveButton();
		
		bO_DepartmentListPage.enterDataInSearchBar(departmentname);
		bO_DepartmentListPage.validateCreatedDepartment(departmentname);
        DriverManager.getWebDriver().switchTo().parentFrame();
	}
	// Created By Mohan on 27/03/2026
	@Test(priority = 5)
	
	public void verifyDepartmentDeleteFunctionalityTest() {
		String Random = webDriverUtility.randomString(2);
		String departmentname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,0) + Random;
		webDriverUtility.frameByIndex(3);
		bO_DepartmentListPage.clickOnAddButton();
		bO_DepartmentCreationPage.enterDepartmentName(departmentname);
		bO_DepartmentCreationPage.clickSaveButton();
		bO_DepartmentListPage.enterDataInSearchBar(departmentname);
		bO_DepartmentListPage.validateCreatedDepartment(departmentname);
		bO_DepartmentListPage.clickOnDeleteIcon();
		bO_DepartmentListPage.clickOnYesBtnForDeleteDepartment();
		bO_DepartmentListPage.departmentValidationAfterDelete(departmentname , false);
	     DriverManager.getWebDriver().switchTo().parentFrame();
		
	}
	// Created By Mohan on 30/03/2026
	@Test(priority = 6)
	public void modifyExistingDepartmentTest() {
		String Random = webDriverUtility.randomString(2);
		String departmentname = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",1,0)+ Random;
		String departmentname1 = excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "BODept",2,0)+ Random;
		webDriverUtility.frameByIndex(3);
		bO_DepartmentListPage.clickOnAddButton();
		bO_DepartmentCreationPage.enterDepartmentName(departmentname);
		System.out.println("Driver: " + DriverManager.getWebDriver());
		bO_DepartmentCreationPage.clickSaveButton();
		bO_DepartmentListPage.enterDataInSearchBar(departmentname);
		bO_DepartmentListPage.validateCreatedDepartment(departmentname);
		bO_DepartmentListPage.clickOnEditIcon();	
		bO_DepartmentCreationPage.clearDataInDepartmentNameTextField();	
		bO_DepartmentCreationPage.enterDataInDepartmentNameTextField(departmentname1);
		bO_DepartmentCreationPage.clickSaveButton();
		bO_DepartmentListPage.enterDataInSearchBar(departmentname1);
		bO_DepartmentListPage.validateCreatedDepartment(departmentname1);
		   DriverManager.getWebDriver().switchTo().parentFrame();

	}
	@AfterMethod()
	public void fn_LogoutApplication()
	{
      backOffice_Dashboard.fn_Verify_Logout_Process();
}}
