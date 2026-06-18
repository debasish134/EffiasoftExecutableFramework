package mobileTests.Master.Department;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import commonClass.GenericMethods;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Departments.DepartmentCreationPage;
import mobilePages.Master.Departments.DepartmentListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Settinigs.AppSettings.AppSettingsPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_DepartmentTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	DepartmentListPage dlp;
	DepartmentCreationPage dcp;
	ProductCreationPage pcp;
	ProductListPage plp;
	AppSettingsPage appSettingsPage;
	@Parameters("platformType")
	@BeforeMethod
	public void before(String platformType) {

		if (platformType.equalsIgnoreCase("android")) {

			// AndroidDriver androidDriver = (AndroidDriver)
			// DriverManager.getMobileDriver();
			putil = new PropertyFileUtility();
			// androidDriver.activateApp(putil.getPropertyFileData("androidApppackage",
			// IpathConstant.propertyFIlepath));
			DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
			wutil = new WebDriverUtility();
			eutil = new ExcelFileUtility();
			sp = new SignInPage();
			dbp = new DashboardPage();
			dlp = new DepartmentListPage();
			dcp = new DepartmentCreationPage();
			pcp = new ProductCreationPage();
			plp = new ProductListPage();
			appSettingsPage=new AppSettingsPage();
			
			// srutil.startRecording();
		} else {

		}

	}

	@Parameters("platformType")
	@Test
	public void createNewDepartmentwithMandatoryDetailsandValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {
			String randomChracter = wutil.randomString(2);
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnDepartmentFeature(BaseTest.platformType);
			dlp.clickOnDepartmentAddIcon();
			String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 2, 0)+randomChracter;
			dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);
			dlp.clickOnSearchIcon();
			// enter data into brand search bar
			dlp.enterDataIntoSearchBar(departmentName);
			// validate created product brand
			dlp.validateDepartment(departmentName, BaseTest.platformType);
			dlp.clickOnDepartmentBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createNew_Department_withAllDetails_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {
			String randomChracter = wutil.randomString(2);
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnDepartmentFeature(BaseTest.platformType);
			dlp.clickOnDepartmentAddIcon();
			String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 0)+randomChracter;
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 1);
			String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 2);
			dcp.deparmationCreation_withAllDetails(BaseTest.platformType, departmentName, discountName, description);
			dlp.clickOnSearchIcon();
			// enter data into brand search bar
			dlp.enterDataIntoSearchBar(departmentName);
			// validate created product brand
			dlp.validateDepartment(departmentName, BaseTest.platformType);
			dlp.clickOnDepartmentBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void Verify_ValidationMessage_For_MandatoryFields(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnDepartmentFeature(BaseTest.platformType);
			dlp.clickOnDepartmentAddIcon();
			dcp.clickDepartmentSaveIcon();
			dcp.validationMessageForMandatoryFields(BaseTest.platformType);
			;
			dlp.clickOnDepartmentBackIcon();
			dlp.clickOnDepartmentBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	// created by Harika(16th feb 2026)
	@Parameters("platformType")
	@Test
	public void editDepartmentTest(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnDepartmentFeature(BaseTest.platformType);
			dlp.clickOnDepartmentAddIcon();

			// String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "department", 1, 0);
			String departmentName = GenericMethods.generateCategoryName();
			dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);

			// dcp.clickDepartmentSaveIcon();
			// dcp.validationMessagefor_MandatoryFields(BaseTest.platformType);;
			dlp.clickOnSearchIcon();
			// enter data into department search bar
			dlp.enterDataIntoSearchBar(departmentName);
			// validate created department
			dlp.selectDepartment(departmentName, BaseTest.platformType);

			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 1);
			String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 2);
			dcp.editdepartmentWithOtherDetails(BaseTest.platformType, discountName, description);

			dlp.clickOnSearchIcon();
			// enter data into department search bar
			dlp.clickOnSearchIcon();

			dlp.enterDataIntoSearchBar(departmentName);

			dlp.validateDepartment(departmentName, BaseTest.platformType);

			dlp.clickOnDepartmentBackIcon();

			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	// Created By Debasish on 18/02/2026
	@Test
	public void verifyCreatedDepartmentDeleteTest() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnDepartmentFeature(BaseTest.platformType);
		dlp.clickOnDepartmentAddIcon();

		// String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "department", 1, 0);
		String departmentName = GenericMethods.generateCategoryName();
		dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);

		dlp.clickOnSearchIcon();
		// enter data into department search bar
		dlp.enterDataIntoSearchBar(departmentName);

		// delete the department
		dlp.deleteDepartment(departmentName);

		dlp.clickOnDepartmentBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	// Created By Debasish on 18/02/2026
	@Test
	public void verifyCreatedDepartmentDeleteAfterMappingToProductTest() {
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnDepartmentFeature(BaseTest.platformType);
		dlp.clickOnDepartmentAddIcon();

		// String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "department", 1, 0);
		String departmentName = GenericMethods.generateCategoryName();
		dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);

		dlp.clickOnDepartmentBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);

		pcp.newproductCreationWithMandatoryDetailsAndWithDepartment(productname, productcode, categoryname,
				departmentName, unitprice);
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		plp.clickOnProductBackIcon();

		// manualSync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();
		dbp.clickOnDepartmentFeature(BaseTest.platformType);

		dlp.clickOnSearchIcon();
		// enter data into department search bar
		dlp.enterDataIntoSearchBar(departmentName);

		// delete the department
		dlp.deleteDepartment(departmentName);

		dlp.clickOnSearchIcon();
		dlp.clickOnSearchIcon();
		// enter data into department search bar
		dlp.enterDataIntoSearchBar(departmentName);
		dlp.departmentValidationAfterDelete(departmentName, categoryname, true);

		dlp.clickOnDepartmentBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	// Created By Debasish on 19/02/2026
	@Test
	public void verifyDepartmentMandatoryFieldValidationTest() {
		sp.clickOnSignInBtn();
		
		// click on menu button
		dbp.clickOnMenu();
		
		//click on department feature
		dbp.clickOnDepartmentFeature(BaseTest.platformType);
		
		//click on department add icon
		dlp.clickOnDepartmentAddIcon();
		
		//click on save icon
		dcp.clickDepartmentSaveIcon();
		
		//validate the error message
		dcp.mandatoryFieldErrorMsgValidation();
		
		//click on backicon
		dcp.clickOnDepartmentBackIcon();
		
		//click on backicon
		dlp.clickOnDepartmentBackIcon();
		
		//click on menu
		dbp.clickOnMenu();
		
		//click on logout
		dbp.signoutJbApp();
	}

	// Created By Debasish on 19/02/2026
	@Test
	public void verifyExistingDepartmentNameValidationTest() {
		String randomChracter = wutil.randomString(2);
		sp.clickOnSignInBtn();
		
		// click on menu button
		dbp.clickOnMenu();
		
		//click on department feature
		dbp.clickOnDepartmentFeature(BaseTest.platformType);
		
		//click on department add icon
		dlp.clickOnDepartmentAddIcon();
		String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 2, 0)+randomChracter;
		dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);
		dlp.clickOnDepartmentAddIcon();
		dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);
		dcp.departmentNameExistErrorMessageValidation(BaseTest.platformType);
		dcp.clickOnDepartmentBackIcon();
		dlp.clickOnDepartmentBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	// Created By Debasish on 19/02/2026
	@Test
	public void verifyDepartmentSortingFunctionalityTest() {
		sp.clickOnSignInBtn();

		dbp.clickOnMenu();
		dbp.clickOnDepartmentFeature(BaseTest.platformType);
		dlp.validateSortingDepartmentRecordA_zORZ_A();
		dlp.clickOnDepartmentBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

		
	}
	
	
	// Created By Debasish on 19/02/2026
		@Test
		public void verifyEnableKOTByDepartmentFromCRMAndCreateDepartmentTest() {
			//click on sign in button
			sp.clickOnSignInBtn();
			
			//click on menu
			//dbp.clickOnMenu();
			
			//select appsetting feature from menu
			dbp.ClickOnAppSettingsModule();
			
			//switch to crm section
			appSettingsPage.clickOnCRMSection();
			
			//enable KOT By Department toggle
			appSettingsPage.clickOnKOTByDepartmentToggle();
			
			//clcik on back icon
			appSettingsPage.clickOnBackIcon();
			
			//click on menu
			dbp.clickOnMenu();
			
			//click on department feature
			dbp.clickOnDepartmentFeature(BaseTest.platformType);
			
			//click on department add icon
			dlp.clickOnDepartmentAddIcon();
			String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 2, 0)+wutil.randomString(4);
			
			//cretae department with mandatory details
			dcp.deparmationCreation_withMandatoryDetails(BaseTest.platformType, departmentName);
			
			//click on back icon
			dlp.clickOnDepartmentBackIcon();
			
			//click on back icon
			dbp.clickOnMenu();
			
			//click on logout 
			dbp.signoutJbApp();
		}
	
	
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
//		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
//
//		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_DepartmentTest.class).info("App state after force-stop: " + state);

	}

}
