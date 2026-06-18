package mobileTests.Transaction.Expenses;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Expenses.ExpenseCompletedPage;
import mobilePages.Transaction.Expenses.ExpensesCreationPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobileTests.Transaction.Invoices.POS_SalesInvoiceTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_ExpensesTest extends BaseTest {

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ExpensesListPage elp;
	ExpensesCreationPage ecp;
	ExpenseCompletedPage excomp;
	OrdersBillingPage obp;
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		/*
		 * if (DashboardPage.isAppRunning(putil.getPropertyFileData("udid",
		 * IpathConstant.propertyFIlepath),
		 * putil.getPropertyFileData("androidApppackage",
		 * IpathConstant.propertyFIlepath))) {
		 * BaseTest.getLogger(POS_SalesInvoiceTest.class) .info(className +
		 * "App is already running. Relaunching fresh...");
		 * DashboardPage.relaunchApp(putil.getPropertyFileData("udid",
		 * IpathConstant.propertyFIlepath),
		 * putil.getPropertyFileData("androidApppackage",
		 * IpathConstant.propertyFIlepath),
		 * putil.getPropertyFileData("androidAppActivity",
		 * IpathConstant.propertyFIlepath)); } else {
		 * BaseTest.getLogger(POS_SalesInvoiceTest.class).info(className +
		 * "App is not running. Launching app...");
		 * DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid",
		 * IpathConstant.propertyFIlepath),
		 * putil.getPropertyFileData("androidApppackage",
		 * IpathConstant.propertyFIlepath),
		 * putil.getPropertyFileData("androidAppActivity",
		 * IpathConstant.propertyFIlepath)); }
		 */
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		elp = new ExpensesListPage();

		ecp = new ExpensesCreationPage();

		excomp = new ExpenseCompletedPage();

	}
	// Created by Harika(24-12-2025)

	@Test
	public void expensesCreationwithMandatoryDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		// create expense with all details
		ecp.createExpensesWithMandatoryDetails(Ledgername, PaymentTo, Amount, Details, paymentmode, Keyboardbtn);

		// Fetch Expense No

		String expenseNo = excomp.fetchExpenseNumber(BaseTest.platformType);

		// click on next expense button
		excomp.clickNextExpenseBTN();

		// click on back icon
		ecp.clickBackIcon();

		// Click on search icon

		elp.clickOnSearchicon();

		// Enter data into search bar

		elp.enterdataintoSearchbar(expenseNo);

		elp.validateexpensesinlist(expenseNo);

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();
		// wutil.threadSleep(putil.getPropertyFileData("timeout",
		// IpathConstant.propertyFIlepath));
	}

	// Created by Harika(29-12-2025)

	@Test

	public void ExpensecreationwithTDS() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Tax1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 3);

		String Tax2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 4);

		String Tax3 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 5);

		String TDS = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 6);

		String state = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 7);

		String GST = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 8);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		// create expense with all details
		ecp.createExpensesWithAllDetails(Ledgername, PaymentTo, Amount, Tax1, Tax2, Tax3, TDS, state, GST, Details,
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

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	// Created by Harika(30-12-2025)

	@Test
	public void editexpenserecordwithMandatoryDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		// create expense with all details
		ecp.createdueExpensesWithMandatoryDetails(Ledgername, PaymentTo, Amount, Details, paymentmode, Keyboardbtn);

		// Fetch Expense No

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

		// Click on Edit

		elp.clickOnEditicon();

		String Ledgername1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 0);

		String PaymentTo1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 1);

		String Amount1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 2);

		String Details1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 9);

		String paymentmode1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 10);

		String Keyboardbtn1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 11);

		// create expense with all details
		ecp.editdueExpensesWithMandatoryDetails(Ledgername1, PaymentTo1, Amount1, Details1, paymentmode1, Keyboardbtn1);

		// Fetch Expense No

		String totalamount = excomp.fetchmodifiedamount(BaseTest.platformType);
		System.out.println("tds is " + totalamount);
		String expenseNo1 = excomp.fetchExpenseNumber(BaseTest.platformType);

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
		elp.validatetotalamountinlist(totalamount);

		// click on backIcon in expense record
		elp.clickOnExpenserecordBackIcon();

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	// Created by Harika(31-12-2025)

	@Test
	public void editexpenserecordwithAllDetails() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Tax1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 3);

		String Tax2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 4);

		String Tax3 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 5);

		String TDS = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 6);

		String state = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 7);

		String GST = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 8);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		// create expense with all details
		ecp.createdueExpensesWithAllDetails(Ledgername, PaymentTo, Amount, Tax1, Tax2, Tax3, TDS, state, GST, Details,
				paymentmode, Keyboardbtn);

		// Fetch Expense No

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

		// Click on Edit

		elp.clickOnEditicon();

		String Ledgername1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 0);

		String PaymentTo1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 1);

		String Amount1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 2);

		String aTax1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 3);

		String aTax2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 4);

		String aTax3 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 5);

		String TDS1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 6);

		// String state1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses",
		// 2, 7);

		String GST1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 8);

		String Details1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 9);

		String paymentmode1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 10);

		String Keyboardbtn1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 11);

		// create expense with all details
		ecp.editdueExpensesWithAllDetails(Ledgername1, PaymentTo1, Amount1, aTax1, aTax2, aTax3, TDS1, GST1, Details1,
				paymentmode1, Keyboardbtn1);

		// Fetch Expense No

		String totalamount = excomp.fetchmodifiedamount(BaseTest.platformType);
		System.out.println("tds is " + totalamount);
		String expenseNo1 = excomp.fetchExpenseNumber(BaseTest.platformType);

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
		elp.validatetotalamountinlist(totalamount);

		// click on backIcon in expense record
		elp.clickOnExpenserecordBackIcon();

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	// Created by Debasish(19-02-2026)

	@Test
	public void expensesSearchBarValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		// create expense with all details
		ecp.createExpensesWithMandatoryDetails(Ledgername, PaymentTo, Amount, Details, paymentmode, Keyboardbtn);

		// Fetch Expense No

		String expenseNo = excomp.fetchExpenseNumber(BaseTest.platformType);

		// click on next expense button
		excomp.clickNextExpenseBTN();

		// click on back icon
		ecp.clickBackIcon();

		// Click on search icon

		elp.clickOnSearchicon();

		// Enter data into search bar

		elp.enterdataintoSearchbar(expenseNo);

		elp.validateexpensesinlist(expenseNo);

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();
		// wutil.threadSleep(putil.getPropertyFileData("timeout",
		// IpathConstant.propertyFIlepath));
	}

	// Created by Debasish(20-02-2026)

	@Test
	public void expensesDeletionValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		// create expense with all details
		ecp.createExpensesWithMandatoryDetails(Ledgername, PaymentTo, Amount, Details, paymentmode, Keyboardbtn);

		// Fetch Expense No

		String expenseNo = excomp.fetchExpenseNumber(BaseTest.platformType);

		// click on next expense button
		excomp.clickNextExpenseBTN();

		// click on back icon
		ecp.clickBackIcon();

		// Click on search icon

		elp.clickOnSearchicon();

		// Enter data into search bar

		elp.enterdataintoSearchbar(expenseNo);

		// Delete Remarks
		String deleteRemark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 5);

		// delete invoice
		elp.deleteExpense(expenseNo, deleteRemark, BaseTest.platformType);

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();

	}

	// Created by Debasish(20-02-2026)
	@Test
	public void expensesFilterValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		String ledgerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);
		String ledgerName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 2, 0);
		elp.validateExpenseFilter(ledgerName);
		elp.validateExpenseFilter(ledgerName1);
		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();

	}

	// Created by Debasish(20-02-2026)
	@Test
	public void expensesCreationWithPastDateValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// Click on Expense feature
		dbp.clickOnExpenseFeature();

		// click on expense creation Add icon
		elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		//String date = "19 January 2026";
		String date =putil.getPropertyFileData("expenseDate", IpathConstant.propertyFIlepath);
		
		ecp.clickExpenseDateCalanderIcon();

		// select past date
		ecp.selectDateByClickingBackIocn(date);
		ecp.clickCalanderPopupOkIcon();

		// create expense with all details
		ecp.createExpensesWithMandatoryDetails(Ledgername, PaymentTo, Amount, Details, paymentmode, Keyboardbtn);

		// Fetch Expense No

		String expenseNo = excomp.fetchExpenseNumber(BaseTest.platformType);

		// click on next expense button
		excomp.clickNextExpenseBTN();

		// click on back icon
		ecp.clickBackIcon();

		// Click on search icon

		elp.clickOnSearchicon();

		// Enter data into search bar

		elp.enterdataintoSearchbar(expenseNo);

		elp.validateexpensesinlist(expenseNo);

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();
		// wutil.threadSleep(putil.getPropertyFileData("timeout",
		// IpathConstant.propertyFIlepath));
	}

	// Created by Debasish(20-02-2026)
	@Test(priority = 1)
	public void expensesCreationFromDashboardValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

//		// click on menu button
//		dbp.clickOnMenu();
//
//		// Click on Expense feature
//		dbp.clickOnExpenseFeature();
		String expenseTabLayout =putil.getPropertyFileData("dashboardExpenseTabLayout", IpathConstant.propertyFIlepath);
		
		//scroll to expenseTabLayout
		//dbp.scrollToDashboardTabLayoutOption(expenseTabLayout);
		dbp.selectDashboardTabLayout(expenseTabLayout);
		dbp.clickOnAddExpenseButton();
		
		// click on expense creation Add icon
		//elp.clickOnExpenseAddIcon();

		String Ledgername = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 0);

		String PaymentTo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 1);

		String Amount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 2);

		String Details = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 9);

		String paymentmode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 10);

		String Keyboardbtn = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Expenses", 1, 11);

		

		// create expense with all details
		ecp.createExpensesWithMandatoryDetails(Ledgername, PaymentTo, Amount, Details, paymentmode, Keyboardbtn);

		// Fetch Expense No

		String expenseNo = excomp.fetchExpenseNumber(BaseTest.platformType);

		// click on next expense button
		excomp.clickNextExpenseBTN();

		// click on back icon
		ecp.clickBackIcon();

		// Click on search icon

		elp.clickOnSearchicon();

		// Enter data into search bar

		elp.enterdataintoSearchbar(expenseNo);

		elp.validateexpensesinlist(expenseNo);

		// Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signout jb
		dbp.signoutJbApp();
		// wutil.threadSleep(putil.getPropertyFileData("timeout",
		// IpathConstant.propertyFIlepath));
	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		// srutil.stopRecording("BalanceDueAmount");
		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();

		// androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));
		/*
		 * DashboardPage.forceStopApp(putil.getPropertyFileData("udid",
		 * IpathConstant.propertyFIlepath),
		 * putil.getPropertyFileData("androidApppackage",
		 * IpathConstant.propertyFIlepath)); ApplicationState state = ((AndroidDriver)
		 * DriverManager.getMobileDriver())
		 * .queryAppState(putil.getPropertyFileData("androidApppackage",
		 * IpathConstant.propertyFIlepath));
		 * BaseTest.getLogger(POS_SalesInvoiceTest.class).
		 * info("App state after force-stop: " + state);
		 */

	}

}
