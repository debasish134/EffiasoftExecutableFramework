package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_LuckyDrawMaster;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_LuckyDrawMaster_UnitTest extends BaseTest {
	public BackOffice_Retail_LuckyDrawMaster_UnitTest() {
		super();

	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_LuckyDrawMaster refBackOfficeLuckyDrawMaster;

	@BeforeMethod
	public void fn_Login_And_Open_LuckyDrawMaster_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeLuckyDrawMaster = new BackOffice_Retail_LuckyDrawMaster();
		BaseTest.getLogger(getClass()).info("Login_And_Open_LuckyDrawMaster_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Lucky Draw Master");
		DriverManager.getWebDriver().switchTo().frame("SAL_LuckyDraws");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_LuckyDrawMaster_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_WithOut_strLuckyDrawName() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_WithOut_strLuckyDrawName");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_WithOut_strLuckyDrawName**********************");
		String strLuckyDrawName = null;
		String strTotalOrderValue = null;
		String ddlCountry = null;
		String strTotalNoofBills = null;
		String ddlRegion = null;
		String strLoyaltyBalance = null;
		String ddlState = null;
		String ddlCity = null;
		String ddlBranch = null;
		String strDescription = null;
		refBackOfficeLuckyDrawMaster.fn_Click_On_Add_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLuckyDrawMaster.fn_Create_LuckyDraw(strLuckyDrawName, strTotalOrderValue, ddlCountry,
				strTotalNoofBills, ddlRegion, strLoyaltyBalance, ddlState, ddlCity, ddlBranch, strDescription);
		refBackOfficeLuckyDrawMaster.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		String alertMsg = DriverManager.getWebDriver().findElement(By.xpath("//td[@id='body_txt_LuckyDrawName_ETC']"))
				.getText();
		System.out.println(alertMsg);
		Assert.assertEquals(alertMsg.trim(), "Please enter lucky draw name");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Mandatory_Field_Validation_WithOut_strLuckyDrawName-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_WithOut_strLuckyDrawName");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_Mandatory_Field_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Lucky Draw Master";
		int intRowNumber = 1;
		String strLuckyDrawName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTotalOrderValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String ddlCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strTotalNoofBills = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String ddlRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strLoyaltyBalance = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String ddlState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String ddlCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String ddlBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeLuckyDrawMaster.fn_Click_On_Add_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLuckyDrawMaster.fn_Create_LuckyDraw(strLuckyDrawName, strTotalOrderValue, ddlCountry,
				strTotalNoofBills, ddlRegion, strLoyaltyBalance, ddlState, ddlCity, ddlBranch, strDescription);
		refBackOfficeLuckyDrawMaster.fn_Click_On_Save_Button();
		// DriverManager.getWebDriver().switchTo().parentFrame();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(5);
		// DriverManager.getWebDriver().switchTo().frame("body_popupReport_CIF-1");//reportViewer_Splitter_Viewer_ContentFrame
		// DriverManager.getWebDriver().switchTo().frame("reportViewer_Splitter_Viewer_ContentFrame");
		// DriverManager.getWebDriver().switchTo().frame(4);
		String alertMsg = DriverManager.getWebDriver().findElement(By.xpath("//span[@id='body_popupReport_PWH-1T']"))
				.getText();
		DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_popupReport_HCB-1']")).click();

		System.out.println(alertMsg);
		Assert.assertEquals(alertMsg.trim(), "Print Lucky Draw Certificate");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Creation");

	}

	@Test
	public void fn_Verifly_Entering_Field_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Entering_Field_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_Entering_Field_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Lucky Draw Master";
		int intRowNumber = 2;
		String strLuckyDrawName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTotalOrderValue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String ddlCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strTotalNoofBills = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String ddlRegion = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strLoyaltyBalance = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String ddlState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String ddlCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String ddlBranch = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeLuckyDrawMaster.fn_Click_On_Add_Button();
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeLuckyDrawMaster.fn_Create_LuckyDraw(strLuckyDrawName, strTotalOrderValue, ddlCountry,
				strTotalNoofBills, ddlRegion, strLoyaltyBalance, ddlState, ddlCity, ddlBranch, strDescription);
		refBackOfficeLuckyDrawMaster.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().defaultContent();
		String alertMsg = DriverManager.getWebDriver().findElement(By.xpath("//span[@id='body_popupReport_PWH-1T']"))
				.getText();
		DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_popupReport_HCB-1']")).click();

		System.out.println(alertMsg);
		Assert.assertEquals(alertMsg.trim(), "Print Lucky Draw Certificate");
		BaseTest.getLogger(getClass()).info(

				"************Verifly_Entering_Field_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Entering_Field_Creation");

	}

	@Test
	public void fn_Verifly_Receipt_Of_LuckyDrawCertificate() {
		BaseTest.getLogger(getClass()).info("Verifly_Receipt_Of_LuckyDrawCertificate");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Receipt_Of_LuckyDrawCertificate**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Lucky Draw Master";
		int intRowNumber = 2;
		String strLuckyDrawName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		refBackOfficeLuckyDrawMaster.fn_Click_On_LuckyDrawName(strLuckyDrawName);
		DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_ParentGrid_ctl00_btnReceipt_CD']//img"))
				.click();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().defaultContent();
		String alertMsg = DriverManager.getWebDriver().findElement(By.xpath("//span[@id='body_popupReport_PWH-1T']"))
				.getText();
		DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_popupReport_HCB-1']")).click();
		DriverManager.getWebDriver().switchTo().parentFrame();
		System.out.println(alertMsg);
		Assert.assertEquals(alertMsg.trim(), "Print Lucky Draw Certificate");
		BaseTest.getLogger(getClass()).info(

				"************Verifly_Receipt_Of_LuckyDrawCertificate-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Receipt_Of_LuckyDrawCertificate");

	}

	@Test
	public void fn_Verifly_Delete_LuckyDrawCertificate() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_LuckyDrawCertificate");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_LuckyDrawCertificate**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Lucky Draw Master";
		int intRowNumber = 2;
		String strLuckyDrawName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeLuckyDrawMaster.fn_Delete_LuckyDrawName(strLuckyDrawName);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(

				"************Verifly_Receipt_Of_LuckyDrawCertificate-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Receipt_Of_LuckyDrawCertificate");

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
