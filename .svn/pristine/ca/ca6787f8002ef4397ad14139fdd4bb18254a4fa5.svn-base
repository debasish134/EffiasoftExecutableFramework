package mobileTests.Master.BinLocations;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.BinLocations.BinLocationCreationPage;
import mobilePages.Master.BinLocations.BinLocationListPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_BinLocationsTest extends BaseTest {
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	BinLocationCreationPage bcp;
	BinLocationListPage blp;

	@BeforeMethod
	public void before() {
//		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
//
//		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));

		putil = new PropertyFileUtility();
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		bcp = new BinLocationCreationPage();
		blp = new BinLocationListPage();

	}

	@Test

	public void createActiveBinLocation_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to unit feature and click on that
		dbp.ClickOnBinLocationFeature();

		// click on add icon from unit list screen
		blp.clickOnBinLocationAddIcon();

		String randomChracter = wutil.randomString(2);
		String BinLocation = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BinLocation", 1, 1) + randomChracter;

		bcp.BinLocationCreationwitAllDetails(BinLocation);

		// click on search icon and do validation
		blp.clickOnBinLocationSearchIcon();
		blp.enterDataIntoBinLocationSearchField(BinLocation);
		blp.selectBinLocation(BinLocation, BaseTest.platformType);
		// click on back icon
		blp.clickOnBinLocationBackIcon();

	}

	@Test

	public void createInActiveBinLocation_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to unit feature and click on that
		dbp.ClickOnBinLocationFeature();

		// click on add icon from unit list screen
		blp.clickOnBinLocationAddIcon();

		String randomChracter = wutil.randomString(2);
		String BinLocation = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BinLocation", 1, 1) + randomChracter;

		bcp.InActiveBinLocationCreationwitAllDetails(BinLocation);

		// click on search icon and do validation
		blp.clickOnBinLocationSearchIcon();
		blp.enterDataIntoBinLocationSearchField(BinLocation);
		blp.selectBinLocation(BinLocation, BaseTest.platformType);
		// click on back icon
		blp.clickOnBinLocationBackIcon();
		// click on menu button
		dbp.clickOnMenu();
		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 05/03/2026
	@Test
	public void createDefaultBinLocation_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to binLocation feature and click on that
		dbp.ClickOnBinLocationFeature();

		// click on add icon from binLocation list screen
		blp.clickOnBinLocationAddIcon();

		String randomChracter = wutil.randomString(2);
		String BinLocation = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BinLocation", 1, 1) + randomChracter;

		// Create defaultBinlocation
		bcp.DefaultBinLocationCreationwitAllDetails(BinLocation);

		// click on search icon and do validation
		blp.clickOnBinLocationSearchIcon();
		blp.enterDataIntoBinLocationSearchField(BinLocation);
		blp.selectBinLocation(BinLocation, BaseTest.platformType);

		// click on back icon
		blp.clickOnBinLocationBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 05/03/2026
	@Test
	public void deleteActiveBinLocation_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to binLocation feature and click on that
		dbp.ClickOnBinLocationFeature();

		// click on add icon from binLocation list screen
		blp.clickOnBinLocationAddIcon();

		String randomChracter = wutil.randomString(2);
		String BinLocation = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BinLocation", 1, 1) + randomChracter;

		// Create bin location with all details
		bcp.BinLocationCreationwitAllDetails(BinLocation);

		// click on search icon and do validation
		blp.clickOnBinLocationSearchIcon();
		blp.enterDataIntoBinLocationSearchField(BinLocation);

		// Delete created bin location
		blp.deletebinLocation(BinLocation);
		blp.binLocationValidationAfterDelete(BinLocation, BaseTest.platformType, false);

		// click on back icon
		blp.clickOnBinLocationBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish on 05/03/2026
	@Test
	public void verifyConfirmationPopupForDefaultBinLocation_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to binLocation feature and click on that
		dbp.ClickOnBinLocationFeature();

		// click on add icon from binLocation list screen
		blp.clickOnBinLocationAddIcon();

		String randomChracter = wutil.randomString(2);
		String BinLocation = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BinLocation", 1, 1) + randomChracter;

		// Create default binLocation
		bcp.DefaultBinLocationCreationwitAllDetails(BinLocation);

		// Verify confirmation message for default bin location
		bcp.duplicateDefaultBinlocationMandatoryFieldValidation();

		// click on search icon and do validation
		blp.clickOnBinLocationSearchIcon();
		blp.enterDataIntoBinLocationSearchField(BinLocation);
		blp.selectBinLocation(BinLocation, BaseTest.platformType);
		// click on back icon
		blp.clickOnBinLocationBackIcon();
		// click on menu button
		dbp.clickOnMenu();
		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 06/03/2026
	@Test
	public void verifyBinLocationSortingFunctionality() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to binLocation feature and click on that
		dbp.ClickOnBinLocationFeature();

		// validate Binlocation sorting functionality
		blp.validateSortingBinLocationRecordA_zORZ_A();

		// click on back icon
		blp.clickOnBinLocationBackIcon();
		// click on menu button
		dbp.clickOnMenu();
		// signoutJB
		dbp.signoutJbApp();

	}

	@AfterMethod(alwaysRun = true)
	public void after() {

//		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
//				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
//		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
//				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
//		BaseTest.getLogger(POS_BinLocationsTest.class).info("App state after force-stop: " + state);

	}
}
