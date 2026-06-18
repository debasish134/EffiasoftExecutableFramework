package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_GiftVouchers;
import JBBackOffice.Masters.BackOffice_Login;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_GiftVouchersPage_UnitTest extends BaseTest {
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_GiftVouchers refGiftVouchersBackOffice;
	WebDriverUtility webDriverUtility;
	
	public BackOffice_GiftVouchersPage_UnitTest() {
		super();
	}


	@BeforeMethod
	public void fn_Do_Login_And_Open_brand_page() {
		
		webDriverUtility=new WebDriverUtility();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refGiftVouchersBackOffice = new BackOffice_GiftVouchers();
	
		//BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Gift Vouchers_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Gift Vouchers");


		//
		}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		
		try {
			refDashboardBackOffice.fn_Verify_Logout_Process();
		} catch (Exception e) {
			//BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
			BaseTest.getErrorLogger().error("Failed to logout from App");
		}
		
	
		}
	
	@Test(priority = 1, enabled = false, groups = { "UnitTesting" })
	public void fn_Check_Gift_Vouchers_Page_Elements_Display_Status() {

		//BaseTest.getLogger(getClass()).info("Check_Gift_Vouchers_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);
		GenericMethods.fnwait(2);
		refGiftVouchersBackOffice.Check_Element_Display();
		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 2, enabled = false, groups = { "UnitTesting" })
	public void fn_Check_Gift_Vouchers_Page_Elements_Enable_Status() {
		//BaseTest.getLogger(getClass()).info("Check_Gift_Vouchers_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);
		GenericMethods.fnwait(2);
		refGiftVouchersBackOffice.Check_Element_Enable();
		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 3, enabled = false)
	public void fn_Verify_Gift_Vouchers_Creations() {

		//BaseTest.getLogger(getClass()).info("Verify_Gift_Vouchers_Creations");

		refGiftVouchersBackOffice.fn_Create_Multiple_Gift_Vouchers(1, 2);

		//
	}

	

	@Test
	public void fn_Verifly_Delete_GiftVochers_20() {
		String strDateofIssue = GenericMethods.getPropertyValue("strDeleteDateOfIssue");

		refGiftVouchersBackOffice.fn_Delete_GiftVochers1(strDateofIssue);
	}

}
