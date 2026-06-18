package mobileTests.Transaction;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Expenses.ExpenseCompletedPage;
import mobilePages.Transaction.Expenses.ExpensesCreationPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyExpensesCreationTest extends BaseTest {
	
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ExpensesListPage elp;
	ExpensesCreationPage ecp;
	ExpenseCompletedPage excomp;
	
	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil=new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		sp=new SignInPage();
		dbp=new DashboardPage();
		elp=new ExpensesListPage();
		
		ecp=new ExpensesCreationPage();
		
		excomp=new ExpenseCompletedPage();
		
	}
	
	@Test
	public void validateExpenseCreationTest() {
		//click to signin button
		sp.clickOnSignInBtn();
				
		//click on menu button
		dbp.clickOnMenu();
		
		//Click on Expense feature
		dbp.clickOnExpenseFeature();
		
		//click on expense creation Add icon
		elp.clickOnExpenseAddIcon();
		
		//create expense with all details
		//ecp.createExpensesWithAllDetails("Dues and Subscriptions Expenses", "dev", "500", "SGST @ 0%", "SGST @ 0%"
		//		, "SGST @ 0%", "Telangana", "36", "dues","Cash","enter");
		
		//click on next expense button
		excomp.clickNextExpenseBTN();
		
		//click on back icon
		ecp.clickBackIcon();
		
		//Click on backicn from expense list screen
		elp.clickOnExpenseBackIcon();
		
		//click on menu
		dbp.clickOnMenu();
		
		//signout jb
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

		
		
		
	}
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
