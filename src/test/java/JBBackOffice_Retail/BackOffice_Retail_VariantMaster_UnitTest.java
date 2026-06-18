package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_VariantMaster;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_VariantMaster_UnitTest extends BaseTest {
	public BackOffice_Retail_VariantMaster_UnitTest() {
		super();
	}
 public static String optionaName;
 public static String optionValue;
 
	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_VariantMaster refBackOfficeVariantMaster;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Varient_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeVariantMaster = new BackOffice_Retail_VariantMaster();
		System.out.println("========================================================================================");
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_VariantMaster_page");
		System.out.println("Do_Login_And_Open_VariantMaster_page");
		// DOMConfigurator.configure("log4j.xml");
		BaseTest.getLogger(getClass()).info("*****************-User Login Completed-*****************");

		refBackOfficeDashBoard.fn_login_And_Open_Page("Variant Master");
		//TakeScreenshots.fn_take_Screenshot_Web("khbcw");

		BaseTest.getLogger(getClass()).info("*****************-Variant Master page is Opened-*****************");
		DriverManager.getWebDriver().switchTo().frame("INV_VariantOptions");
		System.out.println("Do_Login_And_Open_VariantMaster-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "fn_Do_Login_And_Open_VariantMaster_page");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {

		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed");
		BaseTest.getLogger(getClass()).info("*****************-Verify_Check_Unit_Element-*****************");
		// DriverManager.getWebDriver().switchTo().frame("INV_MeasurementUnits");
		refBackOfficeVariantMaster.fn_Check_Element_Enable_And_Displayed();
		System.out.println("Verified_Element_Enable_And_Displayed-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-_Check_ProductBrand_Element-Completed-*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Element_Enable_And_Displayed");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_001");
		BaseTest.getLogger(getClass()).info("*****************-Verifly_Mandatory_Field_Validation-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 1;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		boolean actual = refBackOfficeVariantMaster.fn_Mandatory_Validation_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_CloseButton();
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		System.out.println("Verified_Verifly_Mandatory_Field_Validation_001-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_001");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Mandatory_Field_Validation_001-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_002() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_002");
		BaseTest.getLogger(getClass()).info("*****************-Verifly_Mandatory_Field_Validation-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 1;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		System.out.println("Verified_Verifly_Mandatory_Field_Validation_002-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_002");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Mandatory_Field_Validation_002-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_002");
		BaseTest.getLogger(getClass()).info("*****************-Verifly_Mandatory_Field_Validation-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 2;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		System.out.println("Verified_Verifly_Mandatory_Field_Validation-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Mandatory_Field_Validation-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Record_Creation_With_Existing_Validation_003() {
		BaseTest.getLogger(getClass()).info("Verifly_Record_Creation_With_Existing_Validation_003");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Creation_With_Existing_Validation_003-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 1;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		
		BaseTest.getLogger(getClass()).info("Verifly_Record_Creation_With_Existing_Validation_003");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Creation_With_Existing_Validation_003-*****************");
		String StrExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName1 = "Variant Master";
		int intRowNumber1 = 1;
		String strOptionName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath1, StrSheetName1, intRowNumber1, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName1);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		
		GenericMethods.fnwait(10);
		WebElement ErrorMsg = DriverManager.getWebDriver().findElement(By.xpath(
				"//tr[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"));
		System.out.println(ErrorMsg.getText());

		// refBackOfficeVariantMaster.fn_Click_On_CloseButton();
		Assert.assertEquals(ErrorMsg.getText().trim(), "Option Name already exists");
		System.out.println("Verifly_Record_Creation_With_Existing_Validation_003-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Record_Creation_With_Existing_Validation_003");
		
		System.out.println("fn_Verifly_Record_Creation_With_Existing_Validation_003-Completed");
		BaseTest.getLogger(getClass()).info(
				"*****************-Verifly_Record_Creation_With_Existing_Validation_003-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Edit_Record_With_Existing_OptionName_113() {
		
		
		BaseTest.getLogger(getClass()).info("Verifly_Record_Creation_With_Existing_Validation_003");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Creation_With_Existing_Validation_003-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 9;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		
		
		BaseTest.getLogger(getClass()).info("Verifly_Edit_Record_With_Existing_OptionName_113");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Edit_Record_With_Existing_OptionName_113-*****************");
		String StrExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName1 = "Variant Master";
		int intRowNumber1 = 9;
		String strOptionName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath1, StrSheetName1, intRowNumber1, 0);
		String strOptionNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath1, StrSheetName1, intRowNumber1, 1);
		boolean edit = refBackOfficeVariantMaster.fn_Click_On_NewEdit_Record(strOptionName1);
		System.out.println(edit);
		refBackOfficeVariantMaster.fn_Edit_Record_With_OptionName(strOptionNameEdit);
		// Assert.fail();
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(10);
		WebElement ErrorMsg = DriverManager.getWebDriver().findElement(By.xpath(
				"//tr[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"));
		System.out.println(ErrorMsg.getText());
		refBackOfficeVariantMaster.fn_Click_On_CloseButton();
		System.out.println("fn_Verifly_Edit_Record_With_Existing_OptionName_113-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_Record_With_Existing_OptionName_113");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Edit_Record_With_Existing_OptionName_113-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Edit_Record_With_OptionName_112() {
		BaseTest.getLogger(getClass()).info("Verifly_Record_Creation_With_Existing_Validation_003");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Creation_With_Existing_Validation_003-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 10;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		
		BaseTest.getLogger(getClass()).info("Verifly_Edit_Record_With_OptionName_112");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Edit_Record_With_OptionName_112-*****************");
		String StrExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName1 = "Variant Master";
		int intRowNumber1 = 10;
		String strOptionName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath1, StrSheetName1, intRowNumber1, 0);
		String strEditOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath1, StrSheetName1, intRowNumber1, 1);
		refBackOfficeVariantMaster.fn_Click_On_NewEdit_Record(strOptionName1);
		refBackOfficeVariantMaster.fn_Edit_Record_With_OptionName(strEditOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(10);
		boolean actual = refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strEditOptionName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		System.out.println("Verifly_Edit_Record_With_OptionName_112-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_Record_With_OptionName_112");
		System.out.println("fn_Verifly_Edit_Record_With_OptionName_112-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Edit_Record_With_OptionName_112-Completed-*****************");

	}

	@Test
	public void fn_Delete_OptionNameWithOptionValue_PM_159() {
		BaseTest.getLogger(getClass()).info("Verifly_Record_Creation_With_Existing_Validation_003");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Record_Creation_With_Existing_Validation_003-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 12;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		
		//String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_Delete_Record_OptionName(strOptionName);

		// for different domain just change the domain name in the xpath
		WebElement DeleteMsg = DriverManager.getWebDriver().findElement(By.xpath(
				"//img[@src='https://justtake.justbilling.co/Images/MsgIcons/error.png']//parent::div//following-sibling::div//span"));
		System.out.println(DeleteMsg.getText());

		BaseTest.getLogger(getClass()).info("Pass", "Delete_OptionNameWithOptionValue_PM_159");
		BaseTest.getLogger(getClass())
				.info("*************Delete_OptionNameWithOptionValue_PM_159*************************");

	}

	@Test
	public void fn_Delete_OptionNameWithOutOptionValue_PM_160() {
		BaseTest.getLogger(getClass()).info("Delete_OptionNameWithOutOptionValue_PM_160");
		BaseTest.getLogger(getClass())
				.info("*********************Delete_OptionNameWithOptionValue_PM_160*******************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 12;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeVariantMaster.fn_Click_On_Delete_Record_OptionName(strOptionName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Delete_OptionNameWithOutOptionValue_PM_160");
		BaseTest.getLogger(getClass())
				.info("*******************Delete_OptionNameWithOutOptionValue_PM_160_Completed****************");

	}

	@Test
	public void fn_Verifly_Option_Values_Element_Enable_And_Displayed_004() {
		BaseTest.getLogger(getClass()).info("Verifly_Option_Values_Element_Enable_And_Displayed_004");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Option_Values_Element_Enable_And_Displayed_004-*****************");
		refBackOfficeVariantMaster.fn_Check_Element_Enable_And_Displayed_For_OptionValue();

		System.out.println("Verifly_Option_Values_Element_Enable_And_Displayed_004-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Option_Values_Element_Enable_And_Displayed_004");
		BaseTest.getLogger(getClass()).info(
				"*****************-Verifly_Option_Values_Element_Enable_And_Displayed_004-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_Option_Value_114() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_Option_Value_114");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Mandatory_Field_Validation_Option_Value_114-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 18;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String StrOptionValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		refBackOfficeVariantMaster.fn_Click_On_Button_For_OptionValue();
		boolean actual = refBackOfficeVariantMaster.fn_Mandatory_Validation_Option_Value(strOptionName, StrOptionValue);
		refBackOfficeVariantMaster.fn_Click_On_CloseButton();
		Assert.assertEquals(actual, true);

		System.out.println("Verifly_Mandatory_Field_Validation_Option_Value_114-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_Option_Value_114");
		BaseTest.getLogger(getClass()).info(
				"*****************-Verifly_Mandatory_Field_Validation_Option_Value_114-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Option_Value_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Option_Value_Creation_005");
		BaseTest.getLogger(getClass()).info("*****************-Verifly_Option_Value_Creation_005-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 18;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String StrOptionValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
		optionValue=StrOptionValue;
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_Button_For_OptionValue();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionNameAnd_OptionValue(strOptionName, StrOptionValue);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		boolean Actual = refBackOfficeVariantMaster.fn_Option_Value_Record_Is_Saved_Or_Not(StrOptionValue);
		System.out.println(Actual);
		System.out.println("Verifly_Option_Value_Creation_005-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Option_Value_Creation_005");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Option_Value_Creation_005-Completed-*****************");

	}

	@Test
	public void fn_Verifly_Option_Value_Creation_With_Existing_Record_006() {
		BaseTest.getLogger(getClass()).info("Verifly_Option_Value_Creation_With_Existing_Record_006");
		BaseTest.getLogger(getClass())
				.info("*****************-Verifly_Option_Value_Creation_With_Existing_Record_006-*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 18;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		//String StrOptionValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_Button_For_OptionValue();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionNameAnd_OptionValue(strOptionName, optionValue);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(10);
//		WebElement ErrorMsg = DriverManager.getWebDriver().findElement(By.xpath(
//				"//tr[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"));
		String errorMsg = refBackOfficeVariantMaster.getErrorMessage();
		System.out.println(errorMsg);
		Assert.assertEquals(errorMsg, "Option value already exists");
		refBackOfficeVariantMaster.fn_Click_On_CloseButton();

		System.out.println("Verifly_Option_Value_Creation_With_Existing_Record_006-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Option_Value_Creation_With_Existing_Record_006");
		BaseTest.getLogger(getClass()).info(
				"*****************-Verifly_Option_Value_Creation_With_Existing_Record_006-Completed-*****************");

	}

	@Test
	public void fn_Delete_OptionValue_PM_161() {
		BaseTest.getLogger(getClass()).info("**************Delete_OptionNameOptionValue_PM_161*******************");
		BaseTest.getLogger(getClass()).info("fn_Delete_OptionValue_PM_161");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 18;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		//String strOptionvalue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		boolean actual = refBackOfficeVariantMaster.fn_Click_On_Delete_Record_OptionValue(optionValue);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "fn_sDelete_OptionValue_PM_161");
		BaseTest.getLogger(getClass()).info("**********Delete_OptionValue_PM_161_Completed*********************");

	}

	@Test
	public void create_Varient_Master_OptionName_Creation_B_PM_005() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_B_PM_005");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 23;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		optionaName=strOptionName;
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation-Completed");

	}

	@Test
	public void create_Varient_Master_OptionValueNameName_Creation_B_PM_006() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_B_PM_006");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 24;
		//String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String StrOptionValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(optionaName);
		GenericMethods.fnwait(5);
		refBackOfficeVariantMaster.fn_Click_On_Button_For_OptionValue();
		refBackOfficeVariantMaster.Create_Record_With_OptionNameAnd_OptionValue(StrOptionValue);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual1 = refBackOfficeVariantMaster.fn_Option_Value_Record_Is_Saved_Or_Not(StrOptionValue);
		Assert.assertEquals(actual1, true);
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation-Completed");

	}

	@Test
	public void create_Varient_Master_OptionValueNameName_More_Than_6_Vairents() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionValueNameName_More_Than_6_Vairents");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionValueNameName_More_Than_6_Vairents");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 24;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);

		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		for (int i = 25; i < 30; i++) {
			String StrOptionValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, i, 1)+GenericMethods.fnGenRandNumber(999, 1);
			GenericMethods.fnwait(5);
			refBackOfficeVariantMaster.fn_Click_On_Button_For_OptionValue();
			refBackOfficeVariantMaster.Create_Record_With_OptionNameAnd_OptionValue(StrOptionValue);
			refBackOfficeVariantMaster.fn_Click_On_SaveButton();
			boolean actual1 = refBackOfficeVariantMaster.fn_Option_Value_Record_Is_Saved_Or_Not(StrOptionValue);
			Assert.assertEquals(actual1, true);
		}
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionValueNameName_More_Than_6_Vairents-Completed");

	}

	@Test
	public void create_Varient_Master_OptionName_Creation_For_Existing() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_For_Existing");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_For_Existing");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 3;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation-Completed");

	}

	@Test
	public void create_Varient_Master_OptionName_Creation_For_ExistingName() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_For_ExistingName");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_For_ExistingName");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 3;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strExistingOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, 24, 0);
		refBackOfficeVariantMaster.fn_Click_On_NewEdit_Record(strExistingOptionName);
		refBackOfficeVariantMaster.fn_Edit_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		GenericMethods.fnwait(8);
//		String strErrorMsg = DriverManager.getWebDriver().findElement(By.xpath(
//				"//tr[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
//				.getText();
		String strErrorMsg =refBackOfficeVariantMaster.getOptionaNameErrorMessage();
		Assert.assertEquals(strErrorMsg.trim(), "Option Name already exists");

		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_For_Existing-Completed");

	}

	@Test
	public void create_Varient_Master_OptionValueNameName_Creation() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_B_PM_006");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 31;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String StrOptionValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		GenericMethods.fnwait(5);
		refBackOfficeVariantMaster.fn_Click_On_Button_For_OptionValue();
		refBackOfficeVariantMaster.Create_Record_With_OptionNameAnd_OptionValue(StrOptionValue);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual1 = refBackOfficeVariantMaster.fn_Option_Value_Record_Is_Saved_Or_Not(StrOptionValue);
		Assert.assertEquals(actual1, true);
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation-Completed");

	}

	@Test
	public void create_Varient_Master_OptionName() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_For_Existing");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_For_Existing");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 4;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeVariantMaster.fn_Click_On_OptionName_Add_Button();
		refBackOfficeVariantMaster.fn_Create_Record_With_OptionName(strOptionName);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual = refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation-Completed");

	}

	@Test
	public void create_Varient_Master_OptionNameAndValue() {
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation_B_PM_006");
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 33;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String StrOptionValue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		GenericMethods.fnwait(5);
		refBackOfficeVariantMaster.fn_Click_On_Button_For_OptionValue();
		refBackOfficeVariantMaster.Create_Record_With_OptionNameAnd_OptionValue(StrOptionValue);
		refBackOfficeVariantMaster.fn_Click_On_SaveButton();
		boolean actual1 = refBackOfficeVariantMaster.fn_Option_Value_Record_Is_Saved_Or_Not(StrOptionValue);
		Assert.assertEquals(actual1, true);
		BaseTest.getLogger(getClass()).info("create_Varient_Master_OptionName_Creation-Completed");

	}

	@Test
	public void delete_OptionvalueIsPresent() {
		BaseTest.getLogger(getClass()).info("delete_Optionvalueispresent");
		BaseTest.getLogger(getClass()).info("*********************delete_Optionvalueispresent*******************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 33;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		refBackOfficeVariantMaster.fn_Click_On_Delete_Record_OptionName(strOptionName);
		GenericMethods.fnwait(5);
//		String ac = DriverManager.getWebDriver().findElement(By.xpath(
//				"//img[@src='https://jagannath1.justbilling.co/Images/MsgIcons/error.png']//parent::div//following-sibling::div//span"))
//				.getText();
		String ac =refBackOfficeVariantMaster. getDeleteErrorMessage();
		System.err.println(ac);
		Assert.assertEquals(ac.trim(),
				"The record cannot be deleted as it is being referenced in Variant Option Values");
		BaseTest.getLogger(getClass()).info("Pass", "delete_Optionvalueispresent");
		BaseTest.getLogger(getClass()).info("*******************delete_Optionvalueispresent****************");

	}

	@Test
	public void delete_OptionValue() {
		BaseTest.getLogger(getClass()).info("**************delete_OptionValue*******************");
		BaseTest.getLogger(getClass()).info("delete_OptionValue");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 33;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		//String strOptionvalue = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		refBackOfficeVariantMaster.fn_Check_Record_Is_Saved_Or_Not(strOptionName);
		boolean actual = refBackOfficeVariantMaster.fn_Click_On_Delete_Record_OptionValue(optionValue);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "fn_sDelete_OptionValue_PM_161");
		BaseTest.getLogger(getClass()).info("**********Delete_OptionValue_PM_161_Completed*********************");

	}

	@Test
	public void delete_OptionvalueIsNotPresent() {
		BaseTest.getLogger(getClass()).info("delete_OptionvalueIsNotPresent");
		BaseTest.getLogger(getClass()).info("*********************delete_Optionvalueispresent*******************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Variant Master";
		int intRowNumber = 33;
		String strOptionName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeVariantMaster.fn_Click_On_Delete_Record_OptionName(strOptionName);
		GenericMethods.fnwait(5);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "delete_Optionvalueispresent");
		BaseTest.getLogger(getClass()).info("*******************delete_Optionvalueispresent****************");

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
