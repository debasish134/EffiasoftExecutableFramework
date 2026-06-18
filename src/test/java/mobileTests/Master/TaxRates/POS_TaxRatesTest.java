package mobileTests.Master.Taxrates;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.TaxRates.TaxRatesCreationPage;
import mobilePages.Master.TaxRates.TaxRatesListPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Expenses.ExpenseCompletedPage;
import mobilePages.Transaction.Expenses.ExpensesCreationPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobileTests.Transaction.Invoices.POS_SalesInvoiceTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_TaxRatesTest extends BaseTest {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	TaxRatesListPage taxRatesListPage;
	TaxRatesCreationPage taxRatesCreationPage;
	ExpensesListPage elp;
	ExpensesCreationPage ecp;
	ExpenseCompletedPage excomp;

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
		taxRatesListPage = new TaxRatesListPage();
		taxRatesCreationPage = new TaxRatesCreationPage();
		elp = new ExpensesListPage();

		ecp = new ExpensesCreationPage();

		excomp = new ExpenseCompletedPage();

	}

	// Created By Debasish on 26/02/2026
	@Test
	public void verifyTaxRatesCreationWithMandatoryDetailsTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		// String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 10);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithMandatoryInformation(taxName, inputLedger, taxRates);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, true);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 26/02/2026
	@Test
	public void verifyTaxRatesCreationWithAllDetailsTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 0);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithAllInformation(taxName, taxType, inputLedger, taxRates);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, true);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 26/02/2026
	@Test
	public void verifyTaxRatesCreationWithAllDetailsAndWithReturnableRateTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 0);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 2, 2);
		String returnableTaxRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithAllInformationAndReturnable(taxName, taxType, inputLedger, taxRates,
				returnableTaxRate);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, true);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 27/02/2026
	@Test
	public void verifyInActiveTaxRatesCreationWithMandatoryDetailsTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		// String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 10);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createInActiveTaxRatesWithMandatoryInformation(taxName, inputLedger, taxRates);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, true);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 27/02/2026
	@Test
	public void verifyDeleteTaxRatesTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		// String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 10);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithMandatoryInformation(taxName, inputLedger, taxRates);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// Delete tax rates
		taxRatesListPage.deleteTaxRates(taxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, false);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 27/02/2026
	@Test
	public void verifySortingTaxRatesFunctionalityTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// sorting functionality
		taxRatesListPage.validateSortingAgentRecordA_zORZ_A();

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 04/03/2026
	@Test
	public void verifyTaxRatesMandatoryFieldValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		// String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 10);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		// String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 2);
		// click on save button
		taxRatesCreationPage.taxRatesMandatoryFieldValidation(taxName, inputLedger);

		// taxRatesCreationPage.existingTaxNameErrorMsgValidation();

		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 04/03/2026
	@Test
	public void createdTaxRatesWithSameTaxNameAndVarifyErrorMessageTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		// String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 10);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithMandatoryInformation(taxName, inputLedger, taxRates);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, true);

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithMandatoryInformation(taxName, inputLedger, taxRates);

		taxRatesCreationPage.existingTaxNameErrorMsgValidation();

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 04/03/2026
	@Test
	public void editTaxRatesValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		// String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 10);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithMandatoryInformation(taxName, inputLedger, taxRates);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// validate
		//taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, true);

		// click on searched tax rates
		taxRatesListPage.selectSearchedTaxRates(taxName);

		String editTaxName = taxRatesCreationPage.generateRandomTaxName();
		// Enter tax rates name
		taxRatesCreationPage.editTaxRates(editTaxName);

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(editTaxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(editTaxName, BaseTest.platformType, true);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 05/03/2026
	@Test
	public void deleteTaxRatesAfterMappingToAnyTransactionValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on add icon
		taxRatesListPage.clickOnTaxRatesAddIcon();

		// create tax rates with all details
		String taxName = taxRatesCreationPage.generateRandomTaxName();
		// String taxType = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "TaxRates", 1, 10);
		String inputLedger = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 1);
		String taxRates = eutil.fetchExcelData(IpathConstant.excelFIlepath, "TaxRates", 1, 2);

		// create tax rates with mandatory details
		taxRatesCreationPage.createTaxRatesWithMandatoryInformation(taxName, inputLedger, taxRates);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		// String Tax1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses",
		// 1, 3);

		String Tax2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 4);

		String Tax3 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 5);

		String TDS = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 6);

		String state = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 7);

		String GST = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 8);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		// create expense with all details
		ecp.createExpensesWithAllDetails(Ledgername, PaymentTo, Amount, taxName, Tax2, Tax3, TDS, state, GST, Details,
				paymentmode, Keyboardbtn);

		// Fetch Expense No

		String tdsamount = excomp.fetchTDSAmount(BaseTest.platformType);
		System.out.println("tds is " + tdsamount);
		String expenseNo = excomp.fetchExpenseNumber(BaseTest.platformType);

		// click on next expense button
		excomp.clickNextExpenseBTN();

		// click on back icon
		ecp.clickBackIcon();

		// Click on search icon

		elp.clickOnSearchicon();

		// Enter data into search bar

		elp.enterdataintoSearchbar(expenseNo);

		// Click the record

		elp.clickOnselectedrecord(expenseNo);

		// Validate expense number
		elp.validateTDSinlist(tdsamount);

		// click on backIcon in expense record
		elp.clickOnExpenserecordBackIcon();

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu
		dbp.clickOnMenu();

		// click on tax rates feature
		dbp.clickTaxRatesFeature();

		// click on search icon
		taxRatesListPage.clickOnSearchIcon();

		// enter tax name into search bar
		taxRatesListPage.enterDataIntoSearchBar(taxName);

		// Delete tax rates
		taxRatesListPage.deleteTaxRates(taxName);

		// validate
		taxRatesListPage.taxRatesValidationAfterDelete(taxName, BaseTest.platformType, true);

		// click on back icon
		taxRatesListPage.clickOnTaxRatesBackIcon();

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
