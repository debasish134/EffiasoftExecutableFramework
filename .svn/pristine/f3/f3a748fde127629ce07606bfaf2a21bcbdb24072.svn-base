package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_ExpenseCategories;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_ExpenseCategories_UnitTest extends BaseTest {
	public BackOffice_Retail_ExpenseCategories_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_ExpenseCategories refBackOfficeExpenseCategories;

	@BeforeMethod
	public void fn_Login_And_Open_ExpenseCategories_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeExpenseCategories = new BackOffice_Retail_ExpenseCategories();
		BaseTest.getLogger(getClass()).info("Login_And_Open_ExpenseCategories_Page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Expense Categories");
		DriverManager.getWebDriver().switchTo().frame("FRM_ExpenseCategories");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_ExpenseCategories_Page-Completed**********************");

	}

	@Test
	public void fn_Check_ExpenseCategories_Creation_WithOut_ExpenseCategory() {
		BaseTest.getLogger(getClass()).info("Check_ExpenseCategories_Creation_WithOut_ExpenseCategory");
		BaseTest.getLogger(getClass())
				.info("************Check_ExpenseCategories_Creation_WithOut_ExpenseCategory**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 14;
		String strExpenseCategory = null;
		String strParentExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory, strParentExpenseCategory,
				strDescription);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		String Actual = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		BaseTest.getLogger(getClass()).info(Actual);
		Assert.assertEquals("Field  'Expense Category' must be entered.", Actual.trim());

		BaseTest.getLogger(getClass()).info(
				"************Check_ExpenseCategories_Creation_WithOut_ExpenseCategory-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Check_ExpenseCategories_Creation_WithOut_ExpenseCategory");

	}

	@Test
	public void fn_Verifly_Mandatory_ExpenseCategories_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_PaymentMethods_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_PaymentMethods_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 14;
		String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory, strParentExpenseCategory,
				strDescription);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeExpenseCategories.fn_ExpenseCategories_Is_Saved_Or_Not(strExpenseCategory);
		// Assert.assertEquals(expected, actual);
		Assert.assertEquals(true, actual);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_PaymentMethods_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_PaymentMethods_Creation");

	}

	@Test
	public void fn_Verifly_ExpenseCategories_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_ExpenseCategories_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_ExpenseCategories_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 15;
		String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory, strParentExpenseCategory,
				strDescription);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeExpenseCategories.fn_ExpenseCategories_Is_Saved_Or_Not(strExpenseCategory);
		// Assert.assertEquals(expected, actual);
		Assert.assertEquals(true, actual);
		BaseTest.getLogger(getClass())
				.info("************Verifly_ExpenseCategories_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ExpenseCategories_Creation");

	}

	@Test
	public void fn_Verifly_Edit_ExpenseCategories() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_ExpenseCategories");
		BaseTest.getLogger(getClass()).info("************Verifly_Edit_ExpenseCategories**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 20;

		int intRowNumber1 = 15;
		String strExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 2);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory1, strParentExpenseCategory1,
				strDescription1);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);

		// String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEditExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4)
				+ GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeExpenseCategories.fn_Edit_ExpenseCategories(strExpenseCategory1);
		refBackOfficeExpenseCategories.fn_Edit_Expense_Categories(strEditExpenseCategory, strParentExpenseCategory,
				strDescription);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeExpenseCategories.fn_ExpenseCategories_Is_Saved_Or_Not(strEditExpenseCategory);
		Assert.assertEquals(true, actual);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_ExpenseCategories-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_ExpenseCategories");

	}

	@Test
	public void fn_Verifly_Edit_Changing_ExpenseCategories() {
		BaseTest.getLogger(getClass()).info("Verifly_Edit_Changing_ExpenseCategories");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_Changing_ExpenseCategories**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 21;

		int intRowNumber1 = 15;
		String strExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 2);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory1, strParentExpenseCategory1,
				strDescription1);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);

		// String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0);
		String strParentExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEditExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		refBackOfficeExpenseCategories.fn_Edit_ExpenseCategories(strExpenseCategory1);
		refBackOfficeExpenseCategories.fn_Edit_Expense_Categories(strEditExpenseCategory, strParentExpenseCategory,
				strDescription);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeExpenseCategories.fn_ExpenseCategories_Is_Saved_Or_Not(strEditExpenseCategory);
		Assert.assertEquals(true, actual);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_Changing_ExpenseCategories-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_Changing_ExpenseCategories");

	}

	@Test
	public void fn_Verifly_Delete_Parent_ExpenseCategories() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_Parent_ExpenseCategories");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_Parent_ExpenseCategories**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 24;
		String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);

		refBackOfficeExpenseCategories.fn_Delete_ExpenseCategories(strExpenseCategory);
		GenericMethods.fnwait(10);
		boolean actual1 = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//span[contains(text(),'The record cannot be deleted as it is being referenced in')]"))
				.isDisplayed();
		System.out.println(actual1);
		Assert.assertEquals(actual1, true, "The record cannot be deleted as it is being referenced ");
		// Assert.assertTrue("The record cannot be deleted as it is being referenced
		// in", actual1);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Edit_Changing_ExpenseCategories-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_Changing_ExpenseCategories");

	}

	@Test
	public void fn_Verifly_Delete_Child_ExpenseCategories() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_Child_ExpenseCategories");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_Child_ExpenseCategories**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
//		int intRowNumber = 25;
//		String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);

		int intRowNumber1 = 15;
		String strExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 2);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory1, strParentExpenseCategory1,
				strDescription1);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);

		boolean actual = refBackOfficeExpenseCategories.fn_Delete_ExpenseCategories(strExpenseCategory1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_Child_ExpenseCategories-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_Child_ExpenseCategories");

	}

	@Test
	public void fn_Verifly_Delete_ExpenseCategories() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_ExpenseCategories");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_ExpenseCategories**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
//		int intRowNumber = 26;
//		String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);

		int intRowNumber1 = 15;
		String strExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 2);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory1, strParentExpenseCategory1,
				strDescription1);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		GenericMethods.fnwait(4);

		boolean actual = refBackOfficeExpenseCategories.fn_Delete_ExpenseCategories(strExpenseCategory1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_ExpenseCategories-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_ExpenseCategories");

	}

	@Test
	public void create_ExpenseCategories_Creation() {
		BaseTest.getLogger(getClass()).info("create_ExpenseCategories_Creation");
		BaseTest.getLogger(getClass()).info("************create_ExpenseCategories_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 16;
		String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory, strParentExpenseCategory,
				strDescription);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeExpenseCategories.fn_ExpenseCategories_Is_Saved_Or_Not(strExpenseCategory);
		// Assert.assertEquals(expected, actual);
		Assert.assertEquals(true, actual);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_PaymentMethods_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_PaymentMethods_Creation");

	}

	@Test
	public void create_ExpenseCategories_Creation_Already_Exist_CategoryName() {
		BaseTest.getLogger(getClass()).info("create_ExpenseCategories_Creation_Already_Exist_CategoryName");
		BaseTest.getLogger(getClass()).info("************create_ExpenseCategories_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Expense Categories";
		int intRowNumber = 16;
		String strExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strParentExpenseCategory = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refBackOfficeExpenseCategories.fn_Click_On_Add_Button();
		refBackOfficeExpenseCategories.fn_Create_Expense_Categories(strExpenseCategory, strParentExpenseCategory,
				strDescription);
		refBackOfficeExpenseCategories.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		Assert.assertEquals(strErrorMsg.trim(), "Expense category already exists.");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_PaymentMethods_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_PaymentMethods_Creation");

	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		DriverManager.getWebDriver().switchTo().defaultContent();

		try {
			refBackOfficeDashBoard.fn_Logout_Application();
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}

	}

}
