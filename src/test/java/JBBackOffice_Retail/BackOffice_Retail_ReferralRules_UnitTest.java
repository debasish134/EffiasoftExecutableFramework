package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_ReferralRules;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_ReferralRules_UnitTest extends BaseTest {
	public BackOffice_Retail_ReferralRules_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_ReferralRules refBackOfficeReferralRules;
	public static String branch;

	@BeforeMethod(alwaysRun = true)
	public void fn_Login_And_Open_ReferralRules_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeReferralRules = new BackOffice_Retail_ReferralRules();
		BaseTest.getLogger(getClass()).info("Login_And_Open_ReferralRules_Page");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Referral Rules");
		DriverManager.getWebDriver().switchTo().frame("CRM_ReferralRules");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_ReferralRules_Page-Completed**********************");

	}

	@Test(priority = 1)
	public void fn_Verifly_Mandatory_Field_Validation_BO_RR_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BO_RR_001");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_RR_001**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 12;
		String strStartDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		refBackOfficeReferralRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, strBranch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		boolean act = DriverManager.getWebDriver()
				.findElement(By.xpath("// td[@id='body_date_StartDate_ETC'][text()='Please select start date']"))
				.isDisplayed();
		String actual = DriverManager.getWebDriver()
				.findElement(By.xpath("// td[@id='body_date_StartDate_ETC'][text()='Please select start date']"))
				.getText();
		System.out.println(actual);
		System.out.println(act);
		Assert.assertEquals(actual, "Please select start date");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_RR_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BO_RR_001");

	}

	@Test(priority = 2)
	public void fn_Verifly_ReferralRules_Mandatory_Field_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_ReferralRules_Mandatory_Field_Creation");
		BaseTest.getLogger(getClass())
				.info("************Verifly_ReferralRules_Mandatory_Field_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 14;
		String strStartDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		//startDate=strStartDate;
		String strEndDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		refBackOfficeReferralRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, strBranch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
//		boolean actual = refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(strCity);
//		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_ReferralRules_Mandatory_Field_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ReferralRules_Mandatory_Field_Creation");

	}

	@Test(priority = 3)
	public void fn_Verifly_ReferralRules_Creation_BO_RR_002_To_BO_RR_010() {
		BaseTest.getLogger(getClass()).info("Verifly_ReferralRules_Creation_BO_RR_002_To_BO_RR_010");
		BaseTest.getLogger(getClass())
				.info("************Verifly_ReferralRules_Creation_BO_RR_002_To_BO_RR_010**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 13;
		String strStartDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		System.out.println(strStartDate);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		//String strEndDate = GenericMethods.getPropertyValue("strEndDateRefRules");
		String strEndDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		branch=strBranch;
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		refBackOfficeReferralRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, strBranch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(branch);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_ReferralRules_Creation_BO_RR_002_To_BO_RR_010-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_ReferralRules_Creation_BO_RR_002_To_BO_RR_010");

	}

	@Test(priority = 4)
	public void fn_Verifly_Verifly_Existing_ReferralRules_Creation_RR_28() {
		BaseTest.getLogger(getClass()).info("Verifly_Verifly_Existing_ReferralRules_Creation_RR_28");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Verifly_Existing_ReferralRules_Creation_RR_28**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 13;
		String strStartDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		System.out.println(strStartDate);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		//String strEndDate = GenericMethods.getPropertyValue("strEndDateRefRules");
		String strEndDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		refBackOfficeReferralRules.fn_Click_On_New_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, branch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		GenericMethods.fnwait(5);
//		String actual = DriverManager.getWebDriver()
//				.findElement(
//						By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Referral rule already exists']"))
//				.getText();
		String actual = refBackOfficeReferralRules.getErrorMsg();
		Assert.assertEquals(actual, "Referral rule already exists");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Verifly_Existing_ReferralRules_Creation_RR_28-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Verifly_Existing_ReferralRules_Creation_RR_28");

	}

	@Test(priority = 5)
	public void fn_Verifly_ReferralRules_Modification_012_013_014_015_018_021_24() {
		BaseTest.getLogger(getClass()).info("Verifly_Verifly_ReferralRules_Modification_012_013_014_015_018_021_24");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Verifly_ReferralRules_Modification_012_013_014_015_018_021_24**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 20;
		//String strEditStartDate = GenericMethods.getPropertyValue("strEditStartDateRef");
		// String strStartDate = GenericMethods.getPropertyValue("strEditStartDateRef");
		// String editStrReferralEarnedAmount =
		// ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);

		//String strStartDate = GenericMethods.getPropertyValue("strEditStartDateRef");
		//System.out.println(strStartDate);
		
		String EditstrCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 21, 5);
		
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		//String strEndDate = GenericMethods.getPropertyValue("strEndDateEdit");
		String strStartDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strEndDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		// String strEndDate =null;
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		//refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(branch);
		refBackOfficeReferralRules.fn_Check_ClickReferralRule(EditstrCountry);
		refBackOfficeReferralRules.fn_Click_On_Edit_Button();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, strBranch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(strCountry);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Verifly_ReferralRules_Modification_012_013_014_015_018_021_24-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"Verifly_Verifly_ReferralRules_Modification_012_013_014_015_018_021_24");

	}

	@Test(priority = 6)
	public void fn_Verifly_Changing_ReferralRules_Modification_16_19_22_25() {
		BaseTest.getLogger(getClass()).info("Verifly_Changing_ReferralRules_Modification_16_19_22_25");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Changing_ReferralRules_Modification_16_19_22_25**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 21;
		String EditstrCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 20, 5);

		String strStartDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		System.out.println(strStartDate);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		//String strEndDate = GenericMethods.getPropertyValue("strEndDateEdit");
		String strEndDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		//refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(branch);
		refBackOfficeReferralRules.fn_Check_ClickReferralRule(EditstrCountry);
		refBackOfficeReferralRules.fn_Click_On_Edit_Button();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, strBranch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(strCountry);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Changing_ReferralRules_Modification_16_19_22_25-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Changing_ReferralRules_Modification_16_19_22_25");

	}

	@Test(priority = 7)
	public void fn_Verifly_Removing_ReferralRules_018_020_023_026_017() {
		BaseTest.getLogger(getClass()).info("Verifly_Removing_ReferralRules_018_020_023_026_017");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Removing_ReferralRules_018_020_023_026_017************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
		int intRowNumber = 22;
		
		String EditstrCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 21, 5);

		//String strStartDate = GenericMethods.getPropertyValue("StartDateRefRules");
		//System.out.println(strStartDate);
		String strStartDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEndDate = null;
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		//refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(branch);
		refBackOfficeReferralRules.fn_Check_ClickReferralRule(EditstrCountry);
		refBackOfficeReferralRules.fn_Click_On_Edit_Button();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refBackOfficeReferralRules.fn_Send_Values_Referral_Rules(strStartDate, strBranch, strEndDate, strCountry,
				strReferralEarnedAmount, strRegion, strRefereeEarnedAmount, strState, strCity);
		refBackOfficeReferralRules.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		refBackOfficeReferralRules.fn_Check_ReferralRule_Is_Saved_Or_Not(EditstrCountry);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Removing_ReferralRules_018_020_023_026_017-Completed************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Removing_ReferralRules_018_020_023_026_017");

	}

	@Test(priority = 8)
	public void fn_Verifly_Delete_ReferralRules_029() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_ReferralRules_029");
		BaseTest.getLogger(getClass()).info("**********Verifly_Delete_ReferralRules_029**********");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Referral Rules";
	//	int intRowNumber = 20;
		//String strStartDate =ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String EditstrCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 21, 5);

		boolean actual = refBackOfficeReferralRules.fn_Delete_ReferralRule(EditstrCountry);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_ReferralRules_029-Completed************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_ReferralRules_029");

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
