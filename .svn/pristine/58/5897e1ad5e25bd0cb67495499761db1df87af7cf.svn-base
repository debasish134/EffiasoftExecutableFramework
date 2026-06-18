package JBBackOffice_Masters;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_Suppliers;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_SuppliersPage_UnitTest extends BaseTest {

	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_Suppliers refSuppliersBackOffice;
	WebDriverUtility webDriverUtility;

	public BackOffice_SuppliersPage_UnitTest() {
		super();
	}

	@BeforeMethod
	public void fnInitializetest() {

		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refSuppliersBackOffice = new BackOffice_Suppliers();
		webDriverUtility=new WebDriverUtility();
	}

	@Test(priority = 0, enabled = true)
	public void fn_Do_Login_And_Open_Suppliers_page() {
		// BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Price_Catalog_page");

		String Username = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		String Password = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		refLoginBackOffice.fn_Verify_Login(Username, Password);
		refDashboardBackOffice.fn_Close_MenuList();
		refDashboardBackOffice.fn_Open_Page("Suppliers");
		GenericMethods.fnwait(5);

		// 
	}

	@Test(priority = 1, enabled = false, groups = { "UnitTesting" })
	public void fn_Verify_AppGird_Buttons_Display_Status() {
		// BaseTest.getLogger(getClass()).info("Verify_Suppliers_Master_Page_AppGird_Buttons_Display_Status");

		webDriverUtility.frameByIndex(3);

		refSuppliersBackOffice.Check_Element_Display();

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 2, enabled = false, groups = { "UnitTesting" })
	public void fn_Verify_AppGird_Buttons_Enable_Status() {
		// BaseTest.getLogger(getClass()).info("Verify_Suppliers_Master_Page_AppGird_Buttons_Enable_Status");

		webDriverUtility.frameByIndex(3);

		refSuppliersBackOffice.Check_Element_Enable();

		DriverManager.getWebDriver().switchTo().parentFrame();

		// 
	}

	@Test(priority = 3, enabled = false)
	public void fn_Verify_Supplier_Creations() {
		// BaseTest.getLogger(getClass()).info("Verify_Supplier_Creations");

		refSuppliersBackOffice.fn_Create_multiple_Supplier_record(1, 1);

		// 
	}

	@Test(priority = 4, enabled = false)
	public void fn_Verify_Creataed_Supplier() {
		// BaseTest.getLogger(getClass()).info("Verify_Supplier_Creations");

		refSuppliersBackOffice.fn_verify_Newmultiple_created_supplier(1, 1);
		

		// 
	}

	@Test(priority = 5, enabled = true)
	public void fn_Verify_delete_Supplier() {
		// BaseTest.getLogger(getClass()).info("Verify_delete_Supplier");

		refSuppliersBackOffice.fn_Delete_NewMultiple_Created_Suppliers(1, 1);

		// 
	}

}
