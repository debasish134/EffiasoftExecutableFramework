package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_RegionMaster;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_RegionMaster_UnitTest extends BaseTest {

	public BackOffice_Retail_RegionMaster_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_RegionMaster refBackOfficeRegionMaster;

	@BeforeMethod
	public void fn_Login_And_Open_RegionMaster_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeRegionMaster = new BackOffice_Retail_RegionMaster();
		BaseTest.getLogger(getClass()).info("Login_And_Open_RegionMaster_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Region Master");
		DriverManager.getWebDriver().switchTo().frame("COM_Regions");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_RegionMaster_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithOut_Region() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_WithOut_Region");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_WithOut_Region**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Region Master";
		int intRowNumber = 1;
		String strRegion = null;
		String strRegionAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);

		refBackOfficeRegionMaster.fn_Click_On_Add_Button();
		refBackOfficeRegionMaster.fn_Create_RegionMaster(strRegion, strRegionAddress);
		refBackOfficeRegionMaster.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		BaseTest.getLogger(getClass()).info(strErrorMsg);
		Assert.assertEquals(strErrorMsg.trim(), "Field  'Region' must be entered.");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_WithOut_Region-Completed**********************");
		System.out.println("fn_Verifly_Mandatory_Field_Validation_WithOut_Region-Completed");

		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_WithOut_Region");

	}

	@Test
	public void fn_Verifly_RegionMaster_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_RegionMaster_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_RegionMaster_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Region Master";
		int intRowNumber = 2;
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strRegionAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeRegionMaster.fn_Click_On_Add_Button();
		refBackOfficeRegionMaster.fn_Create_RegionMaster(strRegion, strRegionAddress);
		refBackOfficeRegionMaster.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeRegionMaster.fn_Check_RegionMaster_SavedOrNot(strRegion);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_RegionMaster_Creation-Completed**********************");
		System.out.println("fn_Verifly_RegionMaster_Creation-Completed");

		BaseTest.getLogger(getClass()).info("Pass", "Verifly_RegionMaster_Creation");

	}

	@Test
	public void fn_Verifly_Edit_RegionMaster() {
		BaseTest.getLogger(getClass()).info("Verifly_RegionMaster_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_RegionMaster_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Region Master";
		int intRowNumber = 14;
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strRegionAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeRegionMaster.fn_Click_On_Add_Button();
		refBackOfficeRegionMaster.fn_Create_RegionMaster(strRegion, strRegionAddress);
		refBackOfficeRegionMaster.fn_Click_On_Save_Button();
//		boolean actual = refBackOfficeRegionMaster.fn_Check_RegionMaster_SavedOrNot(strRegion);
//		Assert.assertEquals(actual, true);
//		BaseTest.getLogger(getClass())
//				.info("************Verifly_RegionMaster_Creation-Completed**********************");
//		BaseTest.getLogger(getClass()).info("Pass", "Verifly_RegionMaster_Creation");
//	
		BaseTest.getLogger(getClass()).info("Verifly_Edit_RegionMaster");
		BaseTest.getLogger(getClass()).info("************Verifly_RegionMaster_Creation**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Region Master";
		int intRowNumber1 = 10;
		String strRegion1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 0);
		String strEditRegionAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1);
		String strEditRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 2);
		refBackOfficeRegionMaster.fn_Edit_RegionMaster(strRegion);
		refBackOfficeRegionMaster.fn_Edit_RegionMaster(strEditRegion, strEditRegionAddress);
		refBackOfficeRegionMaster.fn_Click_On_Save_Button();
		boolean actual1 = refBackOfficeRegionMaster.fn_Check_RegionMaster_SavedOrNot(strEditRegion);
		Assert.assertEquals(actual1, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Edit_RegionMaster-Completed**********************");
		System.out.println("fn_Verifly_Edit_RegionMaster-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Edit_RegionMaster");

	}

	@Test
	public void fn_Verifly_Changing_RegionMaster() {
		
		BaseTest.getLogger(getClass()).info("Verifly_RegionMaster_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_RegionMaster_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Region Master";
		int intRowNumber = 16;
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strRegionAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeRegionMaster.fn_Click_On_Add_Button();
		refBackOfficeRegionMaster.fn_Create_RegionMaster(strRegion, strRegionAddress);
		refBackOfficeRegionMaster.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeRegionMaster.fn_Check_RegionMaster_SavedOrNot(strRegion);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_RegionMaster_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_RegionMaster_Creation");
	
		BaseTest.getLogger(getClass()).info("Verifly_Changing_RegionMaster");
		BaseTest.getLogger(getClass()).info("************Verifly_Changing_RegionMaster**********************");
		String strExcelPath1 = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName1 = "Region Master";
		int intRowNumber1 = 11;
		String strRegion1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 0);
		String strEditRegionAddress1 = ExcelUtils.fnGetExcelCellValue(strExcelPath1, strSheetName1, intRowNumber1, 1);
		
		refBackOfficeRegionMaster.fn_Edit_RegionMaster(strRegion);
		refBackOfficeRegionMaster.fn_Edit_RegionMaster(strRegion1, strEditRegionAddress1);
		refBackOfficeRegionMaster.fn_Click_On_Save_Button();
		boolean actual1 = refBackOfficeRegionMaster.fn_Check_RegionMaster_SavedOrNot(strRegion1);
		Assert.assertEquals(actual1, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Changing_RegionMaster-Completed**********************");
		System.out.println("fn_Verifly_Changing_RegionMaster-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Changing_RegionMaster");

	}

	@Test
	public void fn_Verifly_Delete_RegionMaster() {
		BaseTest.getLogger(getClass()).info("Verifly_RegionMaster_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_RegionMaster_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Region Master";
		int intRowNumber = 15;
		String strRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strRegionAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeRegionMaster.fn_Click_On_Add_Button();
		refBackOfficeRegionMaster.fn_Create_RegionMaster(strRegion, strRegionAddress);
		refBackOfficeRegionMaster.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeRegionMaster.fn_Check_RegionMaster_SavedOrNot(strRegion);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_RegionMaster_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_RegionMaster_Creation");		
		boolean actual1 = refBackOfficeRegionMaster.fn_Delete_RegionMaster(strRegion);
		Assert.assertEquals(actual1, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_RegionMaster-Completed**********************");
		System.out.println("fn_Verifly_Delete_RegionMaster-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_RegionMaster");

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
