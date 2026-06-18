package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_GiftVouchers;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_GiftVouchers_UnitTest extends BaseTest {
	public BackOffice_Retail_GiftVouchers_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_GiftVouchers refBackOfficeGiftVouchers;

	@BeforeMethod
	public void fn_Login_And_Open_GiftVouchers_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeGiftVouchers = new BackOffice_Retail_GiftVouchers();
		BaseTest.getLogger(getClass()).info("Login_And_Open_GiftVouchers_Page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Gift Vouchers");
		DriverManager.getWebDriver().switchTo().frame("SAL_GiftVouchers");
		BaseTest.getLogger(getClass())
				.info("************Login_And_Open_GiftVouchers_Page-Completed**********************");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_BO_GV_001() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BO_RR_001");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_RR_001**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Gift Vouchers";
		int intRowNumber = 11;
		String strVoucherPrefix = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strNoofVouchers = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDateofIssue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strMinimumSalesAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strExpirationDate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strIssuedtoCustomer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strUserOrganizationBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				7);
		refBackOfficeGiftVouchers.fn_Click_On_New_Button();
		// DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		refBackOfficeGiftVouchers.fn_Send_Values_GiftVouchers(strVoucherPrefix, strNoofVouchers, strDateofIssue,
				strMinimumSalesAmount, strExpirationDate, strAmount, strIssuedtoCustomer,
				strUserOrganizationBranchName);
		refBackOfficeGiftVouchers.fn_Click_On_Save_Button();
		String actual = DriverManager.getWebDriver().findElement(By.xpath("//td[@id='body_txt_NoOfVouchers_ETC']"))
				.getText();
		System.out.println(actual);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_RR_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BO_RR_001");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_BO_GV_002To008() {
		boolean actual = false;
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Validation_BO_GV_002To008");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_GV_002To008**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Gift Vouchers";
		int intRowNumber = 13;
		String strVoucherPrefix = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strNoofVouchers = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDateofIssue = GenericMethods.getPropertyValue("strDateofIssue");
		String strMinimumSalesAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strExpirationDate = GenericMethods.getPropertyValue("strExpirationDate");
		String strAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strIssuedtoCustomer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strUserOrganizationBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				7);
		int act = refBackOfficeGiftVouchers.fn_Check_GiftVouchers();
		System.out.println(act);

		refBackOfficeGiftVouchers.fn_Click_On_New_Button();

		refBackOfficeGiftVouchers.fn_Send_Values_GiftVouchers(strVoucherPrefix, strNoofVouchers, strDateofIssue,
				strMinimumSalesAmount, strExpirationDate, strAmount, strIssuedtoCustomer,
				strUserOrganizationBranchName);
		GenericMethods.fnwait(2);
		refBackOfficeGiftVouchers.fn_Click_On_Save_Button();

		GenericMethods.fnwait(4);
		DriverManager.getWebDriver().switchTo().parentFrame();
		int strvalu = refBackOfficeGiftVouchers.fn_Check_GiftVouchers();
		System.out.println(strvalu);
		if (act <= strvalu) {
			actual = true;
		}
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Validation_BO_GV_002To008-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Validation_BO_GV_002To008");

	}

	@Test
	public void fn_Verifly_Delete_GiftVochers_20() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_GiftVochers_20");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_GiftVochers_20**********************");
		String strDateofIssue = GenericMethods.getPropertyValue("strDeleteDateOfIssue");
		boolean actual = refBackOfficeGiftVouchers.fn_Delete_GiftVochers1(strDateofIssue);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Delete_GiftVochers_20-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_GiftVochers_20");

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
