package mobileTests.Master.Agent;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Agents.AgentsListPage;
import mobilePages.Registration.SignInPage;
import mobileTests.Transaction.Invoices.POS_SalesInvoiceTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_AgentTest extends BaseTest {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	AgentsListPage agentsListPage;

	@BeforeMethod
	public void before() {
		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		// androidDriver.activateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));

		if (DashboardPage.isAppRunning(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath))) {
			BaseTest.getLogger(POS_SalesInvoiceTest.class)
					.info(CLASS_NAME + "App is already running. Relaunching fresh...");
			DashboardPage.relaunchApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		} else {
			BaseTest.getLogger(POS_SalesInvoiceTest.class).info(CLASS_NAME + "App is not running. Launching app...");
			DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		}

		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();

		agentsListPage = new AgentsListPage();

		// srutil.startRecording();
	}

	// Created By Debasish On 23/02/2026
	@Test
	public void verifyAgentCreationWithMandatoryDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		// create agent
		String agentName = agentsListPage.createNewAgentForInvoice();

		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(agentName, BaseTest.platformType, true);

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 23/02/2026
	@Test
	public void verifyAgentCreationWithAllDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		String dateOfBirth = putil.getPropertyFileData("expenseDate", IpathConstant.propertyFIlepath);
		String dateOfAnniversary = putil.getPropertyFileData("anniversaryDate", IpathConstant.propertyFIlepath);
		String area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 10);
		String streetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 11);
		String docTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 20);
		String agentName = agentsListPage.createNewAgentWithAllDetails(dateOfBirth, dateOfAnniversary, area, streetName,
				docTitle);
		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);
		String finalName = agentName + " " + agentName;

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(finalName, BaseTest.platformType, true);

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 23/02/2026
	@Test
	public void verifyAgentMandatoryFieldValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();

		// click on Add icon
		agentsListPage.clickOnAddIcon();

		// click on save
		agentsListPage.clickOnSaveButton();

		// verify Agent first name mandatory validation
		agentsListPage.agentMandatoryFieldValidation();

		// click on back icon
		agentsListPage.clickOnBackIcon();
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 23/02/2026
	@Test
	public void verifyInActiveAgentCreationWithMandatoryDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		// create agent
		String agentName = agentsListPage.createNewInActiveAgent();

		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(agentName, BaseTest.platformType, true);
		agentsListPage.agentStatusValidation();

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 23/02/2026
	@Test
	public void verifyActiveAgentDeletionWithMandatoryDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		// create agent
		String agentName = agentsListPage.createNewInActiveAgent();

		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);

		// delete agent
		agentsListPage.deleteAgent(agentName);

		// click on search icon
		agentsListPage.clickOnSearchIcon();
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(agentName, BaseTest.platformType, false);

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 24/02/2026
	@Test
	public void verifyInActiveAgentDeletionWithMandatoryDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		// create agent
		String agentName = agentsListPage.createNewInActiveAgent();

		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);

		// delete agent
		agentsListPage.deleteAgent(agentName);

		// click on search icon
		agentsListPage.clickOnSearchIcon();
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(agentName, BaseTest.platformType, false);
		// agentsListPage.agentStatusValidation();

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 24/02/2026
	@Test
	public void verifyEditAgentWithAllDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		String dateOfBirth = putil.getPropertyFileData("expenseDate", IpathConstant.propertyFIlepath);
		String dateOfAnniversary = putil.getPropertyFileData("anniversaryDate", IpathConstant.propertyFIlepath);
		String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 10);
		String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 11);
		String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 20);
		String agentName = agentsListPage.createNewAgentWithAllDetails(dateOfBirth, dateOfAnniversary, Area, StreetName,
				DocTitle);
		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);
		String finalName = agentName + " " + agentName;

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(finalName, BaseTest.platformType, true);

		// select searched agent
		agentsListPage.selectSearchedAgent(finalName);

		// edit created agent
		String editAgentName = agentsListPage.editCreatedAgent(Area, StreetName);
		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(editAgentName);
		String finalAgentName = editAgentName + " " + editAgentName;

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(finalAgentName, BaseTest.platformType, true);

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 24/02/2026
	@Test
	public void verifyAgentCreationWithExistingMobileNumber() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		// create agent
		agentsListPage.verifyErrorMessageWhileCreatingAgentWithSameMobileNumber();

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 25/02/2026
	@Test
	public void verifyAgentSortingFunctionalityTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();

		// verify agent soorting functionality
		agentsListPage.validateSortingAgentRecordA_zORZ_A();

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 25/02/2026
	@Test
	public void verifyEditAgentAndDeleteAddedDocumentTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on Agent feature
		// select agent
		dbp.clickAgentsFeature();
		String dateOfBirth = putil.getPropertyFileData("expenseDate", IpathConstant.propertyFIlepath);
		String dateOfAnniversary = putil.getPropertyFileData("anniversaryDate", IpathConstant.propertyFIlepath);
		String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 10);
		String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 11);
		String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 20);
		String agentName = agentsListPage.createNewAgentWithAllDetails(dateOfBirth, dateOfAnniversary, Area, StreetName,
				DocTitle);
		// click on save
		agentsListPage.clickOnSaveButton();

		// click on search icon
		agentsListPage.clickOnSearchIcon();

		// Enter data into search bar
		agentsListPage.enterDataIntoSearchBar(agentName);
		String finalName = agentName + " " + agentName;

		// verify created Agent
		agentsListPage.agentValidationAfterDelete(finalName, BaseTest.platformType, true);

		// select searched agent
		agentsListPage.selectSearchedAgent(finalName);

		// edit created agent and delete document
		 agentsListPage.editAgentAndDeleteAddedDocument();
		

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	
	// Created By Debasish On 23/02/2026
		@Test
		public void verifyAgentToUserConversionTest() {
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			// click on Agent feature
			// select agent
			dbp.clickAgentsFeature();
			// create agent
			String agentName = agentsListPage.createNewAgentForInvoice();

			// click on save
			agentsListPage.clickOnSaveButton();

			// click on search icon
			agentsListPage.clickOnSearchIcon();

			// Enter data into search bar
			agentsListPage.enterDataIntoSearchBar(agentName);

			// verify created Agent
			agentsListPage.agentValidationAfterDelete(agentName, BaseTest.platformType, true);
			
			// select searched agent
			agentsListPage.selectSearchedAgent(agentName);
			
			String password = wutil.random()+wutil.randomString(3);
			
			String userRole = putil.getPropertyFileData("userRole", IpathConstant.propertyFIlepath);

			//convert agent to user conversion
			agentsListPage.agentToUserConversion(password, userRole);
			
			// click on back icon
			agentsListPage.clickOnBackIcon();
			agentsListPage.clickOnBackIcon();
			
			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();
			
		}
	
	
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		// srutil.stopRecording("BalanceDueAmount");
		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();

		// androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_SalesInvoiceTest.class).info("App state after force-stop: " + state);

	}
}
