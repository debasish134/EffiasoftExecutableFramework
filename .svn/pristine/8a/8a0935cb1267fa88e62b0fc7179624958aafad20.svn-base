package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Product_Band;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_Product_Band_UnitTest extends BaseTest {
	public BackOffice_Retail_Product_Band_UnitTest() {
		super();
	}

	BackOffice_Login refBackOfficeLogin;
	BackOffice_Retail_Dashboard refDashBoard;
	BackOffice_Retail_Product_Band refBackRetailProductBand;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Brand_page() {

		refBackOfficeLogin = new BackOffice_Login();
		refDashBoard = new BackOffice_Retail_Dashboard();
		refBackRetailProductBand = new BackOffice_Retail_Product_Band();
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Brand_page");
		refDashBoard.fn_login_And_Open_Page("Product Brands");
		// DOMConfigurator.configure("log4j.xml");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductBrands");

	}

	@Test
	public void fn_Verify_Check_ProductBrand_Element() {
		BaseTest.getLogger(getClass()).info("Verify_Check_ProductBrand_Element");
		BaseTest.getLogger(getClass()).info("************Verify_Check_ProductBrand_Element**********************");
		refBackRetailProductBand.fn_Check_Element_Enable();
		System.out.println("Verify_Check_ProductBrand_Element-Completed");
		DriverManager.getWebDriver().switchTo().parentFrame();
		BaseTest.getLogger(getClass())
				.info("************Verify_Check_ProductBrand_Element-Completed**********************");

	}

	@Test(priority = 0)
	public void fn_Verify_Check_ProductBrand_Element_IsDisplayed() {

		BaseTest.getLogger(getClass()).info("Verify_Check_ProductBrand_Element_IsDisplayed");
		BaseTest.getLogger(getClass())
				.info("************Verify_Check_ProductBrand_Element_IsDisplayed**********************");
		refBackRetailProductBand.fn_Check_Element_Displayed();
		System.out.println("Verify_Check_ProductBrand_Element_IsDisplayed-Completed");
		BaseTest.getLogger(getClass())
				.info("************Verify_Check_ProductBrand_Element_IsDisplayed-Completed**********************");
		DriverManager.getWebDriver().switchTo().parentFrame();

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Validation_001() {
		BaseTest.getLogger(getClass()).info("Mandatory_Field_Validation_001");
		BaseTest.getLogger(getClass()).info("************Mandatory_Field_Validation_001**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";
		int intRowNumber = 1;
		String strBrand = null;
		String strManufacturer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);

		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		GenericMethods.fnwait(10);
		String errorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		Assert.assertEquals(errorMsg.trim(), "Field  'Brand' must be entered.");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Create_Product_Brand_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Create_Product_Brand_001");

	}

	@Test
	public void fn_Verifly_Mandatory_Field_Creation_002() {
		BaseTest.getLogger(getClass()).info("Verifly_Mandatory_Field_Creation_002");
		BaseTest.getLogger(getClass()).info("************Verifly_Mandatory_Field_Creation_002**********************");
//		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
//		String strSheetName = "Brands";
//		int intRowNumber = 1;
		// String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
		// intRowNumber, 0);
		String strBrand = GenericMethods.generateBrandName();
		String strManufacturer = null;
		String strDiscountName = null;
		// String strImgPath = null;
		String strDescription = null;
		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strBrand);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Mandatory_Field_Creation_002-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Mandatory_Field_Creation_002");

	}

	@Test
	public void fn_Verifly_Create_Product_Brand_003() {
		BaseTest.getLogger(getClass()).info("Verifly_Create_Product_Brand_003");
		BaseTest.getLogger(getClass()).info("************Verifly_Create_Product_Brand_003**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";
		int intRowNumber = 2;
		// String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
		// intRowNumber, 0);
		String strBrand = GenericMethods.generateBrandName();
		String strManufacturer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);

		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strBrand);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Create_Product_Brand_003-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Create_Product_Brand_003");

	}

	@Test
	public void fn_Verifly_Brand_Creation_With_Existing_BrandName() {
		BaseTest.getLogger(getClass()).info("Verifly_Brand_Creation_With_Existing_BrandName");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Brand_Creation_With_Existing_BrandName**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";

		int intRowNumber = 3;
		String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strManufacturer = null;
		String strDiscountName = null;
		// String strImgPath = null;
		String strDescription = null;
		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		GenericMethods.fnwait(3);
		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		GenericMethods.fnwait(3);
		String strErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath("//span[text()='Brand name already exists.']")).getText();
		Assert.assertEquals(strErrorMsg.trim(), "Brand name already exists.");
		System.out.println(strErrorMsg);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Brand_Creation_With_Existing_BrandName-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Brand_Creation_With_Existing_BrandName");

	}

	@Test
	public void fn_Verifly_Modifly_Entering_Product_Brand_004() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Entering_Product_Brand_004");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Modifly_Entering_Product_Brand_004**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";

		int intRowNumber1 = 2;
		// String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
		// intRowNumber1, 0);
		String strBrand1 = GenericMethods.generateBrandName();
		String strManufacturer1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 2);
		// String strImgPath1 = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 4);

		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand1, strManufacturer1, strDiscountName1, strDescription1);
		refBackRetailProductBand.fn_Click_On_SaveButton();

		int intRowNumber = 6;
		// String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
		// intRowNumber, 0);
		String strManufacturer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEditBrandName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		refBackRetailProductBand.fn_Edit_Product_Brandnew(strBrand1);
		refBackRetailProductBand.fn_Edit_Brand(strEditBrandName, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strEditBrandName);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Modifly_Entering_Product_Brand_004-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Entering_Product_Brand_004");

	}

	@Test
	public void fn_Verifly_Modifly_Changing_Product_Brand_005() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Changing_Product_Brand_005");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Modifly_Changing_Product_Brand_005**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";

		int intRowNumber1 = 2;
		// String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
		// intRowNumber1, 0);
		String strBrand1 = GenericMethods.generateBrandName();
		String strManufacturer1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 2);
		// String strImgPath1 = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 4);

		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand1, strManufacturer1, strDiscountName1, strDescription1);
		refBackRetailProductBand.fn_Click_On_SaveButton();

		int intRowNumber = 7;
		String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strManufacturer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strDescription = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		// String strEditBrandName =ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 5);
		refBackRetailProductBand.fn_Edit_Product_Brandnew(strBrand1);
		refBackRetailProductBand.fn_Edit_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strBrand);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Modifly_Changing_Product_Brand_005-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Changing_Product_Brand_005");

	}

	@Test
	public void fn_Verifly_Delete_Brand() {
		BaseTest.getLogger(getClass()).info("Verifly_Delete_Brand");
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_Brand**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";

		int intRowNumber1 = 2;
		// String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
		// intRowNumber1, 0);
		String strBrand1 = GenericMethods.generateBrandName();
		String strManufacturer1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 1);
		String strDiscountName1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 2);
		// String strImgPath1 = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strDescription1 = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber1, 4);

		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand1, strManufacturer1, strDiscountName1, strDescription1);
		refBackRetailProductBand.fn_Click_On_SaveButton();

//		int intRowNumber = 11;
//		String strBrand = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackRetailProductBand.fn_Delete_Product_Brand(strBrand1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Verifly_Delete_Brand-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_Brand");

	}

	// Brand page image icon is not exist
	/*
	 * @Test public void fn_Verifly_Delete_Brand_With_Img() {
	 * BaseTest.getLogger(getClass()).info("Verifly_Delete_Brand_With_Img");
	 * log.info("************Verifly_Delete_Brand_With_Img**********************");
	 * String strExcelPath = ApplicationVariables.bOTestMasterExcelPath; String
	 * strSheetName = "Brands"; int intRowNumber = 12; String strBrand =
	 * ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
	 * boolean actual=refBackRetailProductBand.fn_Delete_Product_Brand(strBrand);
	 * Assert.assertEquals(actual, true); log.info(
	 * "************Verifly_Delete_Brand_With_Img-Completed**********************");
	 * BaseTest.getLogger(getClass()).info("Pass", "Verifly_Delete_Brand_With_Img");
	 * 
	 * }
	 */
	@Test
	public void fn_Verifly_Brand_Creation_For_Product() {
//		BaseTest.getLogger(getClass()).info("Verifly_Brand_Creation_For_Product");
//		BaseTest.getLogger(getClass()).info("************Verifly_Brand_Creation_For_Product**********************");
//		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
//		String strSheetName = "Brands";
//		int intRowNumber = 15;
		String strBrand = GenericMethods.generateBrandName();
		String strManufacturer = null;
		String strDiscountName = null;
		// String strImgPath = null;
		String strDescription = null;
		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strBrand);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Brand_Creation_For_Product-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Brand_Creation_For_Product");

	}

	@Test
	public void fn_Verifly_Brand_Creation_RefProduct() {
		BaseTest.getLogger(getClass()).info("Verifly_Brand_Creation_RefProduct");
		BaseTest.getLogger(getClass()).info("************Verifly_Brand_Creation_RefProduct**********************");
//		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
//		String strSheetName = "Brands";
//		int intRowNumber = 16;
		String strBrand = GenericMethods.generateBrandName();
		String strManufacturer = null;
		String strDiscountName = null;
		// String strImgPath = null;
		String strDescription = null;
		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strBrand);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_Brand_Creation_RefProduct-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Brand_Creation_RefProduct");

	}

	@Test
	public void create_Brand_WithOut_Discount() {
		BaseTest.getLogger(getClass()).info("create_Brand_WithOut_Discount");
		BaseTest.getLogger(getClass()).info("************create_Brand_WithOut_Discount**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";
		int intRowNumber = 17;
		String strBrand = GenericMethods.generateBrandName();
		String strManufacturer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		// String strImgPath = null;
		String strDescription = null;
		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strBrand);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_Brand_WithOut_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Brand_WithOut_Discount");

	}

	@Test
	public void create_Brand_With_Discount() {
		BaseTest.getLogger(getClass()).info("create_Brand_With_Discount");
		BaseTest.getLogger(getClass()).info("************create_Brand_With_Discount**********************");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "Brands";
		int intRowNumber = 18;
		String strBrand = GenericMethods.generateBrandName();
		String strManufacturer = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		// String strImgPath = null;
		String strDescription = null;
		refBackRetailProductBand.fn_Click_On_Add_Button();
		refBackRetailProductBand.fn_Create_Brand(strBrand, strManufacturer, strDiscountName, strDescription);
		refBackRetailProductBand.fn_Click_On_SaveButton();
		boolean actual = refBackRetailProductBand.fn_Check_Validation_Record_SavedOr_Not(strBrand);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************create_Brand_With_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Brand_With_Discount");

	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		DriverManager.getWebDriver().switchTo().defaultContent();
		try {
			refDashBoard.fn_Logout_Application();
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}

	}

}
