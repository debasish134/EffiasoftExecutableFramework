package JBBackOffice_Retail;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_PaymentMethods;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;


public class BackOffice_Retail_PaymentMethods_UnitTest extends BaseTest {
	public BackOffice_Retail_PaymentMethods_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_PaymentMethods refPaymentMethods;

	

	@BeforeMethod
	public void fn_Login_And_Open_PaymentMethods_Page() {
		
		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refPaymentMethods = new BackOffice_Retail_PaymentMethods();
		BaseTest.getLogger(getClass()).info("Login_And_Open_PaymentMethods_Page");
		System.out.println("========================================================================================");
		//DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Payment Methods");
		DriverManager.getWebDriver().switchTo().frame("FRM_PaymentModes");
		BaseTest.getLogger(getClass()).info("************Login_And_Open_PaymentMethods_Page-Completed**********************");
		
	}

	@Test
	public void fn_Verifly_Mandatory_PaymentMethods_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_PaymentMethods_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_PaymentMethods_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 18;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strPaymentModeType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPaymentMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBankChargesRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strBankChargesGLCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strReceivableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strPayableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refPaymentMethods.fn_Click_On_Add_Button();
		refPaymentMethods.fn_Create_PaymentMethods(strPaymentModeCode, strPaymentModeType, strPaymentMode, strLedger,
				strSequenceNo, strBankChargesRate, strBankChargesGLCode, strDescription, strReceivableMode,
				strPayableMode, strActive);
		refPaymentMethods.fn_Click_On_Save_Button();
		boolean actual = refPaymentMethods.fn_PaymentMethods_Saved_Or_Not(strPaymentModeCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Mandatory_PaymentMethods_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_PaymentMethods_Creation");
		
	}

	@Test
	public void fn_Verifly_PaymentMethods_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_PaymentMethods_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_PaymentMethods_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 19;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strPaymentModeType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPaymentMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBankChargesRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strBankChargesGLCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strReceivableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strPayableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refPaymentMethods.fn_Click_On_Add_Button();
		refPaymentMethods.fn_Create_PaymentMethods(strPaymentModeCode, strPaymentModeType, strPaymentMode, strLedger,
				strSequenceNo, strBankChargesRate, strBankChargesGLCode, strDescription, strReceivableMode,
				strPayableMode, strActive);
		refPaymentMethods.fn_Click_On_Save_Button();
		boolean actual = refPaymentMethods.fn_PaymentMethods_Saved_Or_Not(strPaymentModeCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_PaymentMethods_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_PaymentMethods_Creation");
		
	}

	@Test
	public void fn_Verifly_WithInActive_PaymentMethods_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_WithInActive_PaymentMethods_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_WithInActive_PaymentMethods_Creation**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 20;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strPaymentModeType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strPaymentMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBankChargesRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strBankChargesGLCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strReceivableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strPayableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refPaymentMethods.fn_Click_On_Add_Button();
		refPaymentMethods.fn_Create_PaymentMethods(strPaymentModeCode, strPaymentModeType, strPaymentMode, strLedger,
				strSequenceNo, strBankChargesRate, strBankChargesGLCode, strDescription, strReceivableMode,
				strPayableMode, strActive);
		refPaymentMethods.fn_Click_On_Save_Button();
		boolean actual = refPaymentMethods.fn_PaymentMethods_Saved_Or_Not(strPaymentModeCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_WithInActive_PaymentMethods_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_WithInActive_PaymentMethods_Creation");
		
	}

	@Test
	public void fn_Verifly_Modifly_PaymentMethods() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_PaymentMethods");
		BaseTest.getLogger(getClass()).info("************Verifly_Modifly_PaymentMethods**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 24;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strEditPaymentModeType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEditPaymentMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strEditLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEditSequenceNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEditBankChargesRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strEditBankChargesGLCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strEditDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strEditReceivableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strEditPayableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strEditIsActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refPaymentMethods.fn_Edit_Record_PaymentMethods(strPaymentModeCode);
		refPaymentMethods.fn_Edit_Payment_Methods(strEditPaymentModeType, strEditPaymentMode, strEditLedger,
				strEditSequenceNo, strEditBankChargesRate, strEditBankChargesGLCode, strEditDescription,
				strEditReceivableMode, strEditPayableMode, strEditIsActive);
		refPaymentMethods.fn_Click_On_Save_Button();
		boolean actual = refPaymentMethods.fn_PaymentMethods_Saved_Or_Not(strPaymentModeCode);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Modifly_PaymentMethods-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_PaymentMethods");
		
	}

	@Test
	public void fn_Verifly_Modifly_Changing_PaymentMethods() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Changing_PaymentMethods");
		BaseTest.getLogger(getClass()).info("************Verifly_Modifly_Changing_PaymentMethods**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 26;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strEditPaymentModeType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEditPaymentMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strEditLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEditSequenceNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEditBankChargesRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strEditBankChargesGLCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strEditDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strEditReceivableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strEditPayableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strEditIsActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refPaymentMethods.fn_Edit_Record_PaymentMethods(strPaymentModeCode);
		refPaymentMethods.fn_Edit_Payment_Methods(strEditPaymentModeType, strEditPaymentMode, strEditLedger,
				strEditSequenceNo, strEditBankChargesRate, strEditBankChargesGLCode, strEditDescription,
				strEditReceivableMode, strEditPayableMode, strEditIsActive);
		refPaymentMethods.fn_Click_On_Save_Button();
		boolean actual = refPaymentMethods.fn_PaymentMethods_Saved_Or_Not(strPaymentModeCode);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Modifly_Changing_PaymentMethods-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Changing_PaymentMethods");
		
	}

	@Test
	public void fn_Verifly_Modifly_Removing_PaymentMethods() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Removing_PaymentMethods");
		BaseTest.getLogger(getClass()).info("************Verifly_Modifly_Removing_PaymentMethods**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 25;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strEditPaymentModeType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strEditPaymentMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strEditLedger = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strEditSequenceNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEditBankChargesRate = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strEditBankChargesGLCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strEditDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strEditReceivableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strEditPayableMode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strEditIsActive = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refPaymentMethods.fn_Edit_Record_PaymentMethods(strPaymentModeCode);
		refPaymentMethods.fn_Edit_Payment_Methods(strEditPaymentModeType, strEditPaymentMode, strEditLedger,
				strEditSequenceNo, strEditBankChargesRate, strEditBankChargesGLCode, strEditDescription,
				strEditReceivableMode, strEditPayableMode, strEditIsActive);
		refPaymentMethods.fn_Click_On_Save_Button();
		boolean actual = refPaymentMethods.fn_PaymentMethods_Saved_Or_Not(strPaymentModeCode);
		System.out.println(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Modifly_Removing_PaymentMethods-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Removing_PaymentMethods");
		
	}

	@Test
	public void fn_Verifly_Try_To_Modifly_PaymentMethods() {
		BaseTest.getLogger(getClass()).info("Verifly_Try_To_Modifly_PaymentMethods");
		BaseTest.getLogger(getClass()).info("************Verifly_Try_To_Modifly_PaymentMethods**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 26;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		refPaymentMethods.fn_Edit_Record_PaymentMethods(strPaymentModeCode);
		boolean actual=refPaymentMethods.fn_Check_Edit_PaymentModeCode(strPaymentModeCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Try_To_Modifly_PaymentMethods-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Try_To_Modifly_PaymentMethods");
		
	}

	@Test
	public void fn_Verifly_Delete_Active_PayementMethods() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_Active_PayementMethods");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_Active_PayementMethods**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 32;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refPaymentMethods.fn_Delete_PaymentMethods(strPaymentModeCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_Active_PayementMethods-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_Active_PayementMethods");
		
	}

	@Test
	public void fn_Verifly_Delete_InActive_PayementMethods() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_InActive_PayementMethods");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_INActive_PayementMethods**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 33;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refPaymentMethods.fn_Delete_PaymentMethods(strPaymentModeCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_InActive_PayementMethods-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_INActive_PayementMethods");
		
	}

	@Test
	public void fn_Verifly_PayementMethods_Deletion() {
		BaseTest.getLogger(getClass()).info("Verifly_PayementMethods_Deletion");
		BaseTest.getLogger(getClass()).info("************Verifly_PayementMethods_Deletion**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Payment Methods";
		int intRowNumber = 34;
		String strPaymentModeCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refPaymentMethods.fn_Delete_PaymentMethods(strPaymentModeCode);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_PayementMethods_Deletion-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_PayementMethods_Deletion");
		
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
