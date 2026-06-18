package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_ShiftMaster;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_ShiftMaster_UnitTest extends BaseTest {
	public BackOffice_Retail_ShiftMaster_UnitTest() {
		super();
	}

	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_ShiftMaster refShiftMaster;

	@BeforeMethod
	public void loginAndOpenShiftMasterPage() {
		refBackOfficeDashBoard= new BackOffice_Retail_Dashboard();
		refShiftMaster=new BackOffice_Retail_ShiftMaster
				();
		BaseTest.getLogger(getClass()).info("Login and Open the Shift Master Page...");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Shift Master");
		BaseTest.getLogger(getClass()).info("login successful");
		DriverManager.getWebDriver().switchTo().frame("COM_ShiftMaster");
		BaseTest.getLogger(getClass()).info("Login and Open the Shift Master Page-Done...");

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
	public void create_ShiftMaster_WithOut_MandatoryField_Validation() {
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_WithOut_MandatoryField_Validation");
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_WithOut_MandatoryField_Validation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 1;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(5);
		String strMsg = DriverManager.getWebDriver().findElement(By.xpath("//td[@id='body_txt_ShiftName_ETC']"))
				.getText();
		String strMsg1 = DriverManager.getWebDriver().findElement(By.xpath("//td[@id='body_date_StartTime_ETC']"))
				.getText();
		String strMsg2 = DriverManager.getWebDriver().findElement(By.xpath("	//td[@id='body_date_EndTime_ETC']"))
				.getText();

		System.out.println(strMsg);
		Assert.assertEquals(strMsg.trim(), "Please Enter ShiftName");
		Assert.assertEquals(strMsg1.trim(), "Please Select Start Time");
		Assert.assertEquals(strMsg2.trim(), "Please Select End Time");
		BaseTest.getLogger(getClass()).info(
				"************create_ShiftMaster_WithOut_MandatoryField_Validation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_WithOut_MandatoryField_Validation-Done");

	}

	@Test
	public void create_ShiftMaster_validation() {
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_validation");
		BaseTest.getLogger(getClass()).info("************create_ShiftMaster_validation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 2;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_validation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_validation-Done");

	}

	@Test
	public void try_To_Create_Record_With_Record_Duplicate_ShiftName() {
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_validation");
		BaseTest.getLogger(getClass()).info("************create_ShiftMaster_validation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 7;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_validation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_validation-Done");

		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(4);
		String strMsg2 = DriverManager.getWebDriver().findElement(By.xpath("//span[contains(text(),'Cannot Save')]"))
				.getText();
		Assert.assertEquals(strMsg2.trim(), "Cannot Save Duplicate Record For Shift Name");

		BaseTest.getLogger(getClass()).info(
				"************try_To_Create_Record_With_Record_Duplicate_ShiftName-Completed**********************");
		System.out.println("try_To_Create_Record_With_Record_Duplicate_ShiftName-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "try_To_Create_Record_With_Record_Duplicate_ShiftName-Done");

	}

	@Test
	public void try_To_CreateRecord_By_Giving_Shift_EndTime_LessThan_ShiftStart_Time() {
		BaseTest.getLogger(getClass()).info("try_To_CreateRecord_By_Giving_Shift_EndTime_LessThan_ShiftStart_Time");
		BaseTest.getLogger(getClass()).info(
				"************try_To_CreateRecord_By_Giving_Shift_EndTime_LessThan_ShiftStart_Time**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 3;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(4);
		String strMsg2 = DriverManager.getWebDriver()
				.findElement(By.xpath("//span[contains(text(),'Start time should be less than end time.')]")).getText();
		Assert.assertEquals(strMsg2.trim(), "Start time should be less than end time.");

		BaseTest.getLogger(getClass()).info(
				"************try_To_CreateRecord_By_Giving_Shift_EndTime_LessThan_ShiftStart_Time-Completed**********************");
		System.out.println("try_To_CreateRecord_By_Giving_Shift_EndTime_LessThan_ShiftStart_Time-Completed");
		BaseTest.getLogger(getClass()).info("Pass",
				"try_To_CreateRecord_By_Giving_Shift_EndTime_LessThan_ShiftStart_Time-Done");

	}

	@Test
	public void create_ShiftMaster_With_SaveAnNew() {
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_With_SaveAnNew");
		BaseTest.getLogger(getClass()).info("************create_ShiftMaster_With_SaveAnNew**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 4;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(4);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_With_SaveAnNew-Completed**********************");
		System.out.println("create_ShiftMaster_With_SaveAnNew-completed");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_With_SaveAnNew-Done");

	}

	@Test
	public void edit_ShiftMaster_All_Mandatory_Fields() {
		
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_validation");
		BaseTest.getLogger(getClass()).info("************create_ShiftMaster_validation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 8;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_validation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_validation-Done");
		
		BaseTest.getLogger(getClass()).info("edit_ShiftMaster_All_Mandatory_Fields");
		BaseTest.getLogger(getClass()).info("************edit_ShiftMaster_All_Mandatory_Fields**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Shift Master";
		int intRowNumber1 = 18;
		String strShiftMaster1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 0);
		String strStartTime1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1);
		String strEndTime1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 2);
		String strSaveButton1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 3);
		//String strShiftMasterEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 4);
		// refShiftMaster.edit_Existing_ShiftName_Record(strShiftMasterEdit);
		refShiftMaster.editRecord(strShiftMaster);
		// refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMasterEdit);
		GenericMethods.fnwait(4);
		refShiftMaster.click_On_Edit_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster1, strStartTime1, strEndTime1);
		refShiftMaster.click_On_Save_Button(strSaveButton1);
		GenericMethods.fnwait(4);
		refShiftMaster.click_On_Close_Button();
		boolean actual1 = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster1);
		Assert.assertEquals(actual1, true);
		BaseTest.getLogger(getClass())
				.info("************edit_ShiftMaster_All_Mandatory_Fields-Completed**********************");
		System.out.println("edit_ShiftMaster_All_Mandatory_Fields-completed");
		BaseTest.getLogger(getClass()).info("Pass", "edit_ShiftMaster_All_Mandatory_Fields-Done");

	}

	@Test
	public void try_To_Modify_The_Record_By_Giving_DuplicateShiftName() {
		
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_validation");
		BaseTest.getLogger(getClass()).info("************create_ShiftMaster_validation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 9;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_validation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_validation-Done");
		
	
		
		BaseTest.getLogger(getClass()).info("try_To_Modify_The_Record_By_Giving_DuplicateShiftName");
		BaseTest.getLogger(getClass())
				.info("************try_To_Modify_The_Record_By_Giving_DuplicateShiftName**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Shift Master";
		int intRowNumber1 = 19;
		String strShiftMaster1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 0);
		String strStartTime1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1);
		String strEndTime1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 2);
		String strSaveButton1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 3);
		//String strShiftMasterEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 4);
		// refShiftMaster.edit_Existing_ShiftName_Record(strShiftMasterEdit);
		refShiftMaster.editRecord(strShiftMaster);
		refShiftMaster.click_On_Edit_Button();
		GenericMethods.fnwait(4);
		refShiftMaster.create_Shift_Master(strShiftMaster1, strStartTime1, strEndTime1);
		refShiftMaster.click_On_Save_Button(strSaveButton1);
		GenericMethods.fnwait(4);
		String strMsg2 = DriverManager.getWebDriver()
				.findElement(By.xpath("//span[contains(text(),'Cannot Save Duplicate Record For Shift Name')]"))
				.getText();
		Assert.assertEquals(strMsg2.trim(), "Cannot Save Duplicate Record For Shift Name");
		BaseTest.getLogger(getClass()).info(
				"************try_To_Modify_The_Record_By_Giving_DuplicateShiftName-Completed**********************");
		System.out.println("try_To_Modify_The_Record_By_Giving_DuplicateShiftName-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "try_To_Modify_The_Record_By_Giving_DuplicateShiftName-Done");

	}
	
	
	

	@Test
	public void try_To_Modify_The_Record_By_Giving_Shiftendtime_LessThanShift_StartTime() {
		
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_validation");
		BaseTest.getLogger(getClass()).info("************create_ShiftMaster_validation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 11;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_validation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_validation-Done");
		
		BaseTest.getLogger(getClass()).info("try_To_Modify_The_Record_By_Giving_DuplicateShiftName");
		BaseTest.getLogger(getClass())
				.info("************try_To_Modify_The_Record_By_Giving_DuplicateShiftName**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Shift Master";
		int intRowNumber1 = 20;
		String strShiftMaster1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 0);
		String strStartTime1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1);
		String strEndTime1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 2);
		String strSaveButton1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 3);
		//String strShiftMasterEdit = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		// refShiftMaster.edit_Existing_ShiftName_Record(strShiftMasterEdit);
		refShiftMaster.editRecord(strShiftMaster);
		refShiftMaster.click_On_Edit_Button();
		GenericMethods.fnwait(4);
		refShiftMaster.create_Shift_Master(strShiftMaster1, strStartTime1, strEndTime1);
		refShiftMaster.click_On_Save_Button(strSaveButton1);
		GenericMethods.fnwait(4);
		String strMsg2 = DriverManager.getWebDriver()
				.findElement(By.xpath("//span[contains(text(),'Start time should be less than end time.')]")).getText();
		Assert.assertEquals(strMsg2.trim(), "Start time should be less than end time.");
		BaseTest.getLogger(getClass()).info(
				"************try_To_Modify_The_Record_By_Giving_DuplicateShiftName-Completed**********************");
		System.out.println("try_To_Modify_The_Record_By_Giving_Shiftendtime_LessThanShift_StartTime-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "try_To_Modify_The_Record_By_Giving_DuplicateShiftName-Done");

	}

	@Test
	public void delete_The_Record_Which_Is_Modified_ShiftMaster() {
		
		
		BaseTest.getLogger(getClass()).info("delete_The_Record_Which_Is_Modified_ShiftMaster");
		BaseTest.getLogger(getClass())
				.info("************delete_The_Record_Which_Is_Modified_ShiftMaster**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 18;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		// refShiftMaster.edit_Existing_ShiftName_Record(strShiftMaster);
		refShiftMaster.editRecord(strShiftMaster);
		refShiftMaster.click_On_Delete_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, false);

		BaseTest.getLogger(getClass())
				.info("************delete_The_Record_Whic_Is_Modified_ShiftMaster-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "delete_The_Record_Whic_Is_Modified_ShiftMaster-Done");

	}

	@Test
	public void create_ShiftMaster_For_ShiftConfiguration() {
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_For_ShiftConfiguration");
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_For_ShiftConfiguration**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 5;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_For_ShiftConfiguration-Completed**********************");
		System.out.println("create_ShiftMaster_For_ShiftConfiguration-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_For_ShiftConfiguration-Done");

	}

	@Test
	public void create_ShiftMaster_For_ShiftConfiguration2() {
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_For_ShiftConfiguration2");
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_For_ShiftConfiguration2**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 6;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_For_ShiftConfiguration2-Completed**********************");
		System.out.println("create_ShiftMaster_For_ShiftConfiguration2-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_For_ShiftConfiguration2-Done");

	}

	@Test
	public void delete_The_Record_which_Is_Mapped_To_Shift_Configuration() {
		BaseTest.getLogger(getClass()).info("create_ShiftMaster_For_ShiftConfiguration2");
		BaseTest.getLogger(getClass())
				.info("************create_ShiftMaster_For_ShiftConfiguration2**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Shift Master";
		int intRowNumber = 10;
		String strShiftMaster = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strStartTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEndTime = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strSaveButton = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		refShiftMaster.click_On_ADD_Button();
		refShiftMaster.create_Shift_Master(strShiftMaster, strStartTime, strEndTime);
		refShiftMaster.click_On_Save_Button(strSaveButton);
		GenericMethods.fnwait(3);
		refShiftMaster.click_On_Close_Button();
//		boolean actual = refShiftMaster.check_ShiftName_Record_Is_Created_Or_Not(strShiftMaster);
//		Assert.assertEquals(actual, true);
//		BaseTest.getLogger(getClass())
//				.info("************create_ShiftMaster_For_ShiftConfiguration2-Completed**********************");
//		BaseTest.getLogger(getClass()).info("Pass", "create_ShiftMaster_For_ShiftConfiguration2-Done");
	
		// refShiftMaster.edit_Existing_ShiftName_Record(strShiftMaster);
		refShiftMaster.editRecord(strShiftMaster);
		refShiftMaster.click_On_Delete_Button();
		String strMsg2 = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//span[contains(text(),'The record cannot be deleted as it is being referenced in')]"))
				.getText();
		Assert.assertEquals(strMsg2.trim(),
				"The record cannot be deleted as it is being referenced in 'Shift Configuration'");

		System.out.println(strMsg2);
		BaseTest.getLogger(getClass()).info(
				"************delete_The_Record_which_Is_Mapped_To_Shift_Configuration-Completed**********************");
		System.out.println("delete_The_Record_which_Is_Mapped_To_Shift_Configuration-completed");
		BaseTest.getLogger(getClass()).info("Pass", "delete_The_Record_which_Is_Mapped_To_Shift_Configuration	-Done");

	}

}
