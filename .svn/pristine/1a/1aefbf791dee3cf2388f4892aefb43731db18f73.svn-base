package JBBackOffice_Masters;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_ReferralRules;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_ReferralRules;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_ReferralRulesPage_UnitTest extends BaseTest{
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_ReferralRules refReferralRulesBackOffice;
	WebDriverUtility webDriverUtility;
	 
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_ReferralRules refBackOfficeReferralRules;
	
	public BackOffice_ReferralRulesPage_UnitTest() {
		super();
	}


	@BeforeMethod
	public void fn_Do_Login_And_Open_brand_page() {
		webDriverUtility=new WebDriverUtility();
		 
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refReferralRulesBackOffice = new BackOffice_ReferralRules();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeReferralRules = new BackOffice_Retail_ReferralRules();
		String Username = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		String Password = ExcelFileUtility.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");

		refLoginBackOffice.fn_Verify_Login(Username, Password);

		refDashboardBackOffice.fn_Close_MenuList();
		refDashboardBackOffice.fn_Open_Page("Referral Rules");

		GenericMethods.fnwait(5);
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		refDashboardBackOffice.fn_Verify_Logout_Process();
	}
	
	@Test(priority = 1, enabled = false, groups = { "UnitTesting" })
	public void fn_Check_Referral_Rules_Page_Elements_Display_Status() {

		//BaseTest.getLogger(getClass()).info("Check_Referral_Rules_Page_Elements_Display_Status");

		webDriverUtility.frameByIndex(3);
		GenericMethods.fnwait(2);
		refReferralRulesBackOffice.Check_Element_Display();
		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 2, enabled = false, groups = { "UnitTesting" })
	public void fn_Check_Referral_Rules_Page_Elements_Enable_Status() {
		//BaseTest.getLogger(getClass()).info("Check_Referral_Rules_Page_Elements_Enable_Status");

		webDriverUtility.frameByIndex(3);
		GenericMethods.fnwait(2);
		refReferralRulesBackOffice.Check_Element_Enable();
		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();

		//
	}

	@Test(priority = 3, enabled = true)
	public void fn_Verify_Referral_Rules_Creations() {

		//BaseTest.getLogger(getClass()).info("Verify_Referral_Rules_Creations");

		refReferralRulesBackOffice.fn_Create_Multiple_Referral_Rules(1, 1);

		//
	}

	@Test(priority = 4, enabled = false)
	public void fn_Verify_Created_LoyaltyRules_Fields_Value_Saved_Or_Not() {

		//BaseTest.getLogger(getClass()).info("Verify_Created_LoyaltyRules_Fields_Value_Saved_Or_Not");
	}
	//@Test
	public void fn_Verifly_ReferralRules_Mandatory_Field_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_ReferralRules_Mandatory_Field_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_ReferralRules_Mandatory_Field_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 14;
		String strStartDate = GenericMethods.getPropertyValue("strStartDateRefRules1");
		System.out.println(strStartDate);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		webDriverUtility.frameByIndex(3);
		refBackOfficeReferralRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, strBranch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(strStartDate);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_ReferralRules_Mandatory_Field_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ReferralRules_Mandatory_Field_Creation");
		
	}

	@Test(priority = 5, enabled = false)
	public void fn_Verify_Multiple_Delete_process() {

		//BaseTest.getLogger(getClass()).info("Verify_Multiple_Delete_process");

		//
	}
}
