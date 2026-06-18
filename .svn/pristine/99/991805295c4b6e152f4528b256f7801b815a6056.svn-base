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
import JBBackOffice.Retail.BackOffice_Retail_PriceCatalog;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_PriceCatalog_UnitTest extends BaseTest {

	public BackOffice_Retail_PriceCatalog_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_PriceCatalog refPriceCatalog;

	@BeforeMethod
	public void fn_Do_Login_And_Open_PriceCatalogs_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refPriceCatalog = new BackOffice_Retail_PriceCatalog();
		System.out.println("========================================================================================");
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_PriceCatalogs_page");
		System.out.println("Do_Login_And_Open_PriceCatalogs_page");
		// DOMConfigurator.configure("log4j.xml");
		BaseTest.getLogger(getClass()).info("My info log 4 j");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Price Catalogs");

		System.out.println("Do_Login_And_Open_PriceCatalogs_page-Completed");
		BaseTest.getLogger(getClass()).info("Pass", "Do_Login_And_Open_PriceCatalogs_page");

	}

	@Test
	public void fn_Verifly_Element_Enable_And_Displayed() {

		BaseTest.getLogger(getClass()).info("Verifly_Element_Enable_And_Displayed");
		BaseTest.getLogger(getClass()).info("************Verifly_Element_Enable_And_Displayed************************");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Check_Element_Enable();
		System.out.println("Verified_Element_Enable_And_Displayed-Completed");
		BaseTest.getLogger(getClass())
				.info("**************Verified_Element_Enable_And_Displayed-Completed*************");
		BaseTest.getLogger(getClass()).info("Pass", "Verified_Element_Enable_And_Displayed");

	}

	@Test
	public void fn_Create_New_PriceCatelog_SalesPriceCatalog_036() {
		BaseTest.getLogger(getClass()).info("Create_New_PriceCatelog_SalesPriceCatalog_036");
		BaseTest.getLogger(getClass()).info("************Create_New_PriceCatelog_SalesPriceCatalog_036*************");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		int intRowNumber = 18;
		String strPriceCatalogName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strPriceCatalogCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);
		String strPurchasePriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String StrSalesPriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String StrPriceCatalogNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName, strPriceCatalogCode, strPurchasePriceCatalog,
				StrSalesPriceCatalog, StrPriceCatalogNameEdit);
		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actul = refPriceCatalog.fn_Check_Validation_Record_SavedOr_Not(strPriceCatalogCode);
		System.out.println("test case 2");
		System.out.println(actul);

		System.out.println("Create_New_PriceCatelog_SalesPriceCatalog_036-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************Create_New_PriceCatelog_SalesPriceCatalog_036-Completed****************");
		BaseTest.getLogger(getClass()).info("Pass", "Create_New_PriceCatelog_SalesPriceCatalog_036");

	}

	@Test
	public void fn_Create_New_PriceCatelog_SalesPriceCatalog_0362() {
		BaseTest.getLogger(getClass()).info("Create_New_PriceCatelog_SalesPriceCatalog_0362");
		BaseTest.getLogger(getClass()).info("************Create_New_PriceCatelog_SalesPriceCatalog_0362*************");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		int intRowNumber = 19;
		String strPriceCatalogName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String StrSalesPriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String StrPriceCatalogNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName, strPriceCatalogCode, strPurchasePriceCatalog,
				StrSalesPriceCatalog, StrPriceCatalogNameEdit);
		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actul = refPriceCatalog.fn_Check_Validation_Record_SavedOr_Not(strPriceCatalogName);
		System.out.println("test case 2");
		System.out.println(actul);

		System.out.println("Create_New_PriceCatelog_SalesPriceCatalog_0362-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************Create_New_PriceCatelog_SalesPriceCatalog_0362-Completed****************");
		BaseTest.getLogger(getClass()).info("Pass", "Create_New_PriceCatelog_SalesPriceCatalog_0362");

	}

	@Test
	public void fn_Create_New_PriceCatelog_PurchasePriceCatalog_037() {
		BaseTest.getLogger(getClass()).info("Create_New_PriceCatelog_PurchasePriceCatalog_037");
		BaseTest.getLogger(getClass())
				.info("**************Create_New_PriceCatelog_PurchasePriceCatalog_037******************");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		int intRowNumber = 20;
		String strPriceCatalogName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String StrSalesPriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String StrPriceCatalogNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName, strPriceCatalogCode, strPurchasePriceCatalog,
				StrSalesPriceCatalog, StrPriceCatalogNameEdit);

		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actul = refPriceCatalog.fn_Check_Validation_Record_SavedOr_Not(strPriceCatalogName);
		System.out.println("test case 3");
		System.out.println(actul);

		System.out.println("Verify_Create_New_PriceCatelog_PurchasePriceCatalog_037-Completed");
		BaseTest.getLogger(getClass())
				.info("****************Create_New_PriceCatelog_PurchasePriceCatalog_037-Completed*****************");
		BaseTest.getLogger(getClass()).info("Pass", "Create_New_PriceCatelog_PurchasePriceCatalog_037");

	}

	@Test
	public void fn_Create_New_PriceCatelog_PurchasePriceCatalogAndSalesPriceCatalog_038() {
		BaseTest.getLogger(getClass()).info("Create_New_PriceCatelog_PurchasePriceCatalogAndSalesPriceCatalog_038");
		BaseTest.getLogger(getClass()).info(
				"******************Create_New_PriceCatelog_PurchasePriceCatalogAndSalesPriceCatalog_038*****************");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		int intRowNumber = 21;
		String strPriceCatalogName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String StrSalesPriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String strPriceCatalogNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName, strPriceCatalogCode, strPurchasePriceCatalog,
				StrSalesPriceCatalog, strPriceCatalogNameEdit);
		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(3);
		// TakeScreenshots.fn_take_Screenshot_Web("PurchasePriceCatalogAndSalesPriceCatalog");
		WebElement Errormsg = DriverManager.getWebDriver().findElement(
				By.xpath("//span[@id='popupMessage_lblStatusMessage'][text()='Please select only one price catalog']"));
		String CaptureErrorMsg = Errormsg.getText();
		System.out.println(Errormsg.getText());
		GenericMethods.fnwait(30);
		refPriceCatalog.fn_Click_On_Close_Button();
		Assert.assertEquals(CaptureErrorMsg, "Please select only one price catalog");
		DriverManager.getWebDriver().switchTo().defaultContent();
		System.out.println("Create_New_PriceCatelog_PurchasePriceCatalogAndSalesPriceCatalog_038 -Completed");
		BaseTest.getLogger(getClass()).info(
				"***************Create_New_PriceCatelog_PurchasePriceCatalogAndSalesPriceCatalog_038-Completed*****************");
		BaseTest.getLogger(getClass()).info("Pass",
				"Create_New_PriceCatelog_PurchasePriceCatalogAndSalesPriceCatalog_038");

	}

	@Test
	public void fn_Create_Edit_PriceCatelog_SalesPriceCatalog_150_151() {
		BaseTest.getLogger(getClass()).info("Create_Edit_PriceCatelog_SalesPriceCatalog_150_151");
		BaseTest.getLogger(getClass())
				.info("*************Create_Edit_PriceCatelog_SalesPriceCatalog_150_151*****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		int intRowNumber1 = 19;
		String strPriceCatalogName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 8);
		String StrSalesPriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 9);
		String StrPriceCatalogNameEdit1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName1, strPriceCatalogCode1, strPurchasePriceCatalog1,
				StrSalesPriceCatalog1, StrPriceCatalogNameEdit1);
		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(3);

		int intRowNumber = 23;
		String strPriceCatalogName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		// String strPriceCatalogCodeCheck =
		// ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 15);
		String strPurchasePriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String StrSalesPriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String StrPriceCatalogNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		String strPriceCatalogCode =null;
		;
		refPriceCatalog.fn_Check_Validation_Edit_Record1(strPriceCatalogName1);
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName, strPriceCatalogCode, strPurchasePriceCatalog,
				StrSalesPriceCatalog, StrPriceCatalogNameEdit);
		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actul = refPriceCatalog.fn_Check_Validation_Record_SavedOr_Not(strPriceCatalogName);
		System.out.println("test case6");
		System.out.println(actul);
		System.out.println("Create_Edit_PriceCatelog_SalesPriceCatalog_150_151 _152-Completed");
		BaseTest.getLogger(getClass())
				.info("*************Create_Edit_PriceCatelog_SalesPriceCatalog_150_151-Completed******************");
		BaseTest.getLogger(getClass()).info("Pass", "Create_Edit_PriceCatelog_SalesPriceCatalog_150_151");

	}

	@Test
	public void fn_Create_Edit_PriceCatelog_PurchasePriceCatalog_152() {
		BaseTest.getLogger(getClass()).info("Create_Edit_PriceCatelog_PurchasePriceCatalog_152");
		BaseTest.getLogger(getClass()).info("****Create_Edit_PriceCatelog_PurchasePriceCatalog_152******");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";

		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");

		int intRowNumber1 = 20;
		String strPriceCatalogName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 8);
		String StrSalesPriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 9);
		String StrPriceCatalogNameEdit1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName1, strPriceCatalogCode1, strPurchasePriceCatalog1,
				StrSalesPriceCatalog1, StrPriceCatalogNameEdit1);

		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();

		int intRowNumber = 24;
		String strPriceCatalogName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		// String strPriceCatalogCodeCheck =
		// ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 15);
		String strPurchasePriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String StrSalesPriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String StrPriceCatalogNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		String strPriceCatalogCode = null;
		refPriceCatalog.fn_Check_Validation_Edit_Record1(strPriceCatalogName1);
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName, strPriceCatalogCode, strPurchasePriceCatalog,
				StrSalesPriceCatalog, StrPriceCatalogNameEdit);
		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean actul = refPriceCatalog.fn_Check_Validation_Record_SavedOr_Not(strPriceCatalogName);
		System.out.println("test case6");
		System.out.println(actul);
		System.out.println("Create_Edit_PriceCatelog_PurchasePriceCatalog_152 -Completed");
		BaseTest.getLogger(getClass())
				.info("***************Create_Edit_PriceCatelog_PurchasePriceCatalog_152-Completed****************");
		BaseTest.getLogger(getClass()).info("Pass", "Create_Edit_PriceCatelog_PurchasePriceCatalog_152");

	}

	@Test
	public void fn_Create_Edit_Adding_Some_Product_153() {
		BaseTest.getLogger(getClass()).info("Create_Edit_Adding_Some_Product_153");
		BaseTest.getLogger(getClass()).info("*************Create_Edit_Adding_Some_Product_153****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";

		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		GenericMethods.fnwait(5);
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");

		int intRowNumber1 = 20;
		String strPriceCatalogName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 8);
		String StrSalesPriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 9);
		String StrPriceCatalogNameEdit1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName1, strPriceCatalogCode1, strPurchasePriceCatalog1,
				StrSalesPriceCatalog1, StrPriceCatalogNameEdit1);

		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();

		int intRowNumber = 24;
		String strPriceCatalogCodeCheck = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 15);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 12);
		String strUnitPrice = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 13);
		String strProductCodeName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 14);
		refPriceCatalog.fn_Check_Validation_Edit_Record1(strPriceCatalogName1);
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Add_Some_Product_PriceCatalog(strProductCode, strUnitPrice, strProductCodeName);

		boolean RecordSaved = refPriceCatalog.fn_Check_Product_Saved_Not(strProductCodeName);
		System.out.println("Test page class");
		System.out.println(RecordSaved);
		refPriceCatalog.fn_Click_On_Close_Button();
		DriverManager.getWebDriver().switchTo().defaultContent();

		boolean actul = refPriceCatalog.fn_Check_Validation_Record_SavedOr_Not(strPriceCatalogName1);
		System.out.println("test case6");
		System.out.println(actul);
		Assert.assertEquals(actul, true);
		System.out.println("Create_Edit_Adding_Some_Product_153 -Completed");
		BaseTest.getLogger(getClass())
				.info("*************Create_Edit_Adding_Some_Product_153-Completed*****************");

	}

	@Test
	public void delete_PriceCatalog() {
		BaseTest.getLogger(getClass()).info("delete_PriceCatalog");
		BaseTest.getLogger(getClass()).info("*************delete_PriceCatalog****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		// int intRowNumber = 18;

		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		GenericMethods.fnwait(5);
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");

		int intRowNumber1 = 20;
		String strPriceCatalogName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 8);
		String StrSalesPriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 9);
		String StrPriceCatalogNameEdit1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName1, strPriceCatalogCode1, strPurchasePriceCatalog1,
				StrSalesPriceCatalog1, StrPriceCatalogNameEdit1);

		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();

		// String strPriceCatalogCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 7);
		// DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		boolean actual = refPriceCatalog.delete_PriceCatalog(strPriceCatalogName1);
		// Assert.assertEquals(actual, true);
		System.out.println("delete_PriceCatalog -Completed");
		BaseTest.getLogger(getClass()).info("*************delete_PriceCatalog-Completed*****************");

	}

	@Test
	public void delete_PriceCatalog_WithoutProduct() {
		BaseTest.getLogger(getClass()).info("delete_PriceCatalog_WithoutProduct");
		BaseTest.getLogger(getClass()).info("*************delete_PriceCatalog_WithoutProduct****************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";

		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		GenericMethods.fnwait(5);
		refPriceCatalog.fn_Click_On_AddButton();
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");

		int intRowNumber1 = 20;
		String strPriceCatalogName1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPriceCatalogCode1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strPurchasePriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 8);
		String StrSalesPriceCatalog1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 9);
		String StrPriceCatalogNameEdit1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber1, 10);
		refPriceCatalog.fn_Send_Keys(strPriceCatalogName1, strPriceCatalogCode1, strPurchasePriceCatalog1,
				StrSalesPriceCatalog1, StrPriceCatalogNameEdit1);

		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();

		// int intRowNumber = 19;
		// String strPriceCatalogCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 7);
		// DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		boolean actual = refPriceCatalog.delete_PriceCatalognew(strPriceCatalogName1);
		Assert.assertEquals(actual, true);

		System.out.println("delete_PriceCatalog_WithoutProduct -Completed");
		BaseTest.getLogger(getClass())
				.info("*************delete_PriceCatalog_WithoutProduct-Completed*****************");

	}

	@Test
	public void create_SalesPriceCatalog_Product() {
		BaseTest.getLogger(getClass()).info("create_SalesPriceCatalog_Product");
		BaseTest.getLogger(getClass()).info("************create_SalesPriceCatalog_Product*************");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		refPriceCatalog.fn_Click_On_AddButton();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "PriceCatalogs";
		int intRowNumber = 33;
		String strPriceCatalogName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		;
		String strPriceCatalogCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7)
				+ GenericMethods.fnGenRandNumber(999, 1);
		;
		String strPurchasePriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 8);
		String StrSalesPriceCatalog = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 9);
		String StrPriceCatalogNameEdit = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 10);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 11);
		String strPrice = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 12);
		String strDiscount = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 13);

		refPriceCatalog.fn_Send_Keys(strPriceCatalogName, strPriceCatalogCode, strPurchasePriceCatalog,
				StrSalesPriceCatalog, StrPriceCatalogNameEdit);
		GenericMethods.fnwait(3);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.click_On_Add_grid();
		refPriceCatalog.adding_product(strProductCode, strPrice, strDiscount);
		refPriceCatalog.click_On_Save_grid();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Save_Button();
		GenericMethods.fnwait(10);
		refPriceCatalog.fn_Click_On_Close_Button();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().switchTo().defaultContent();
		boolean actul = refPriceCatalog.fn_Check_Validation_Record_SavedOr_Not(strPriceCatalogCode);
		System.out.println("test case 2");
		System.out.println(actul);

		System.out.println("create_SalesPriceCatalog_Product-Completed");
		BaseTest.getLogger(getClass())
				.info("*****************create_SalesPriceCatalog_Product-Completed****************");
		BaseTest.getLogger(getClass()).info("Pass", "create_SalesPriceCatalog_Product");

	}
	/*
	 * @Test public void fn_Create_Edit_Adding_Delete_Product_154() {
	 * BaseTest.getLogger(getClass()).info("Create_Edit_Adding_Delete_Product_154");
	 * log.info("**********Create_Edit_Adding_Delete_Product_154**************");
	 * String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath; String
	 * StrSheetName = "PriceCatalogs"; int intRowNumber = 24; String
	 * strPriceCatalogCodeCheck = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
	 * StrSheetName, intRowNumber, 15);
	 * 
	 * String strProductCodeName = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
	 * StrSheetName, intRowNumber, 14);
	 * 
	 * refPriceCatalog.fn_Check_Validation_Edit_Record(strPriceCatalogCodeCheck);
	 * GenericMethods.fnwait(10);
	 * DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
	 * boolean RecordDelete=
	 * refPriceCatalog.fn_Check_Product_CodeDelte(strProductCodeName);
	 * GenericMethods.fnwait(20); refPriceCatalog.fn_Click_On_Save_Button();
	 * GenericMethods.fnwait(10); refPriceCatalog.fn_Click_On_Close_Button();
	 * DriverManager.getWebDriver().switchTo().defaultContent();
	 * Assert.assertEquals(RecordDelete, true);
	 * System.out.println("Create_Edit_Adding_Delete_Product_154 -Completed");
	 * log.info(
	 * "*************Create_Edit_Adding_Delete_Product_154-Completed****************"
	 * );
	 * 
	 * }
	 */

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
