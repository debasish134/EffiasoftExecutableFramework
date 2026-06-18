package mobileTests.Master.Tables;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Tables.TableCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_TablesTest extends BaseTest {

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	TableCreationPage tcp;

	@BeforeMethod()
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.startAppUsingAdb(
				putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		tcp = new TableCreationPage();

	}

	@Test
	public void createGeneralTable_SearchValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();

		// create general table

		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);

		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);

		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);

		// click on back icon
		tcp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void createFamilyTable_SearchValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();

		// create general table

		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 5);

		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);

		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);

		// click on back icon
		tcp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void editTable_SearchValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();

		// create general table

		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 5);
		int edittableNo = wutil.random();
		String edittblNo = String.valueOf(edittableNo);

		tcp.createAndEdittable(tableType, tableNo, sequenceNo, maximumCapacity, description, edittblNo);

		// search and do validation
//		tcp.clickTableSearchIcon();
//		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(edittblNo);
		tcp.tableValidationAfterCreateOrDelete(edittblNo, BaseTest.platformType, true);

		// click on back icon
		tcp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void verifytableMadatoryFieldValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();

		// mandatory field validation
		tcp.mandatoryFieldValidation();

		// click on back icon
		tcp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@Test
	public void deleteTable_SearchValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();

		// create general table

		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 5);

		tcp.createAndDeleteTable(tableType, tableNo, sequenceNo, maximumCapacity, description);

		// search and do validation
//		tcp.clickTableSearchIcon();
//		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, false);

		// click on back icon
		tcp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	@Test
	public void sortingTableFunctionalityTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();

		tcp.validateSortingProductRecordA_zORZ_A();

		// click on back icon
		tcp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}


	@AfterMethod(alwaysRun = true)
	public void after() {

//		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state =
			    ((AndroidDriver) DriverManager.getMobileDriver())
			        .queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_TablesTest.class).info("App state after force-stop: " + state);
 
	}
}
