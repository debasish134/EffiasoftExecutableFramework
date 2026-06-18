package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_ShiftConfiguration;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_ShiftConfiguration_UnitTest extends BaseTest {
	public BackOffice_Retail_ShiftConfiguration_UnitTest() {
		super();
	}

	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_ShiftConfiguration refShiftConfiguration;

	@BeforeMethod
	public void loginAndOpenShiftConfigurationPage() {

		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refShiftConfiguration = new BackOffice_Retail_ShiftConfiguration();
		BaseTest.getLogger(getClass()).info("Browser is initialized");
		BaseTest.getLogger(getClass()).info("Login and Open the Shift Configuration Page...");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Shift Configuration");
		BaseTest.getLogger(getClass()).info("login successful");
		DriverManager.getWebDriver().switchTo().frame("COM_ShiftConfiguration");
		BaseTest.getLogger(getClass()).info("Login and Open the Shift Configuration Page-Done...");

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

	@Test
	public void create_ConfigurationPage_WithOut_MandatoryField_Validation() {
		BaseTest.getLogger(getClass()).info("create_ConfigurationPage_WithOut_MandatoryField_Validation");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		int intRowNumber = 1;
		String strShift = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strUserNameType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strUseName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		refShiftConfiguration.click_On_ADD_Button();
		refShiftConfiguration.create_And_Modifly_ShifConfiguration(strShift, strBranch, strUserNameType, strUseName);
		// refShiftConfiguration.click_On_Save_Button(strSaveButton);
		refShiftConfiguration.clickOnSaveBtn();
		GenericMethods.fnwait(9);
//		String strMsg = DriverManager.getWebDriver()
//				.findElement(By.xpath("//td[@id='body_lookup_ShiftName_callbackFields_txt_TextField_ETC']")).getText();
//		String strMsg1 = DriverManager.getWebDriver()
//				.findElement(By.xpath("//td[@id='body_lookup_Branch_callbackFields_txt_TextField_ETC']")).getText();
//		System.out.println(strMsg);
//		Assert.assertEquals(strMsg1.trim(), "Please select branch name");
//		Assert.assertEquals(strMsg, "Please select shift");
		refShiftConfiguration.branchErrorMessageValidation("Please select branch name");
		refShiftConfiguration.shiftErrorMessageValidation("Please select shift");
		refShiftConfiguration.clickOnCloseBtn();
		BaseTest.getLogger(getClass()).info("Pass", "create_ConfigurationPage_WithOut_MandatoryField_Validation-Done");

	}

	@Test
	public void create_Configuration_Record_By_Clicking_On_SaveButton() {
		BaseTest.getLogger(getClass()).info("create_Configuration_Record_By_Clicking_On_SaveButton");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		int intRowNumber = 2;
		String strShift = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strUserNameType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strUseName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		refShiftConfiguration.click_On_ADD_Button();
		refShiftConfiguration.create_And_Modifly_ShifConfiguration(strShift, strBranch, strUserNameType, strUseName);
		refShiftConfiguration.click_On_Save_Button(strSaveButton);
		// refShiftConfiguration.click_On_Close_Button();
		boolean actual = refShiftConfiguration.check_ShiftName_Record_Is_Created_Or_Not(strShift);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "create_Configuration_Record_By_Clicking_On_SaveButton-Done");

	}

	@Test
	public void try_To_Create_Record_With_Duplicate_Configuration() {
		BaseTest.getLogger(getClass()).info("try_To_Create_Record_With_Duplicate_Configuration");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		int intRowNumber = 5;
		String strShift = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strUserNameType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strUseName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		refShiftConfiguration.click_On_ADD_Button();
		refShiftConfiguration.create_And_Modifly_ShifConfiguration(strShift, strBranch, strUserNameType, strUseName);
		refShiftConfiguration.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(5);
		String strText = DriverManager.getWebDriver().findElement(By.xpath(
				"//span[contains(text(),'Cannot save duplicate record for the combination of shift, branch and user.')]"))
				.getText();
		System.out.println(strText);
		Assert.assertEquals(strText.trim(),
				"Cannot save duplicate record for the combination of shift, branch and user.");
		BaseTest.getLogger(getClass()).info("Pass", "try_To_Create_Record_With_Duplicate_Configuration-Done");

	}

	@Test
	public void create_Configuration_Record_By_Clicking_On_SaveAndCreateButton() {
		BaseTest.getLogger(getClass()).info("create_Configuration_Record_By_Clicking_On_SaveAndCreateButton");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		int intRowNumber = 3;
		String strShift = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strUserNameType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strUseName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		refShiftConfiguration.click_On_ADD_Button();
		refShiftConfiguration.create_And_Modifly_ShifConfiguration(strShift, strBranch, strUserNameType, strUseName);
		refShiftConfiguration.click_On_Save_Button(strSaveButton);
		// refShiftConfiguration.click_On_Close_Button();
		boolean actual = refShiftConfiguration.check_ShiftName_Record_Is_Created_Or_Not(strShift);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass",
				"create_Configuration_Record_By_Clicking_On_SaveAndCreateButton-Done");

	}

	@Test
	public void delete_The_Record_Selecting_SingleUser() {
		BaseTest.getLogger(getClass()).info("delete_The_Record_Selecting_SingleUser");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		int intRowNumber = 3;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		refShiftConfiguration.click_Existing_User_Record(strShiftMaster);
		GenericMethods.fnwait(5);
		refShiftConfiguration.click_On_Delete_Button();
		boolean actual = refShiftConfiguration.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, false);

		BaseTest.getLogger(getClass()).info("Pass", "delete_The_Record_Selecting_SingleUser-Done");

	}

	@Test
	public void create_Configuration_Record_By_Clicking_On_SaveAndCloseButton_By_Selecting_MutlipleUsers() {
		BaseTest.getLogger(getClass())
				.info("create_Configuration_Record_By_Clicking_On_SaveAndCloseButton_By_Selecting_MutlipleUsers");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		int intRowNumber = 4;
		String strShift = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strUserNameType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strUseName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strUser1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 12, 0);
		String strUser3 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 13, 0);
		String strUser2 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 14, 0);
		refShiftConfiguration.click_On_ADD_Button();
		refShiftConfiguration.create_And_Modifly_ShifConfiguration(strShift, strBranch, strUserNameType, strUseName);
		refShiftConfiguration.click_On_Save_Button(strSaveButton);
		// refShiftConfiguration.click_On_Close_Button();
		boolean actual = refShiftConfiguration.check_ShiftName_With_UserDetails_Record_Is_Created_Or_Not(strShift,
				strUser1);
		Assert.assertEquals(actual, true);
		boolean actual2 = refShiftConfiguration.check_ShiftName_With_UserDetails_Record_Is_Created_Or_Not(strShift,
				strUser2);
		Assert.assertEquals(actual2, true);
		boolean actual3 = refShiftConfiguration.check_ShiftName_With_UserDetails_Record_Is_Created_Or_Not(strShift,
				strUser3);
		Assert.assertEquals(actual3, true);
		BaseTest.getLogger(getClass()).info("Pass",
				"create_Configuration_Record_By_Clicking_On_SaveAndCloseButton_By_Selecting_MutlipleUsers-Done");

	}

	@Test
	public void delete_The_Record_Which_Has_Been_Created_By_Selecting_Multple_Users() {
		BaseTest.getLogger(getClass()).info("delete_The_Record_Which_Has_Been_Created_By_Selecting_Multple_Users");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		int intRowNumber = 4;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		refShiftConfiguration.search_User_Record(strShiftMaster);
		GenericMethods.fnwait(6);
		DriverManager.getWebDriver()
				.findElement(By.xpath("//span[@id='body_ParentGrid_appGrid_header0_cbCheckAll_0_S_D']")).click();
		GenericMethods.fnwait(5);
		refShiftConfiguration.click_On_Delete_Button();
		boolean actual = refShiftConfiguration.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, false);

		BaseTest.getLogger(getClass()).info("Pass",
				"delete_The_Record_Which_Has_Been_Created_By_Selecting_Multple_Users-Done");

	}

	@Test
	public void verify_Users_After_Selecting_Branch() {
		BaseTest.getLogger(getClass()).info("verify_Users_After_Selecting_Branch");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Configuration";
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 2, 1);
		String strUser1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 12, 0);
		String strUser3 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 13, 0);
		String strUser2 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 14, 0);
		refShiftConfiguration.click_On_ADD_Button();
		refShiftConfiguration.check_SelectedUsers(strBranch);
		boolean ac = refShiftConfiguration.check_MutipleCheckBox(strUser1);
		boolean ac1 = refShiftConfiguration.check_MutipleCheckBox(strUser2);
		boolean ac2 = refShiftConfiguration.check_MutipleCheckBox(strUser3);
		System.out.println(ac);
		System.out.println(ac1);
		System.out.println(ac2);
		Assert.assertEquals(ac, true);
		Assert.assertEquals(ac2, true);
		BaseTest.getLogger(getClass()).info("Pass", "verify_Users_After_Selecting_Branch-Done");

	}

}
