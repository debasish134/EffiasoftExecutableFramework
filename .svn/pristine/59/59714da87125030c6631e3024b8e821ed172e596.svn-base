package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Categories;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_Categories_UnitTest extends BaseTest {

	public BackOffice_Retail_Categories_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_Categories refBackOfficeProductCategories;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Categories_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeProductCategories = new BackOffice_Retail_Categories();
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Categories_page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Product Categories");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductCategories");

	}

	@Test
	public void fn_Verifly_New_Category_Mandatory_Field_Validation_001() {
		BaseTest.getLogger(getClass()).info("Verifly_New_Category_Mandatory_Field_Validation_001");
		BaseTest.getLogger(getClass())
				.info("************Verifly_New_Category_Mandatory_Field_Validation_001**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 1;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);

		boolean ActualResult = refBackOfficeProductCategories
				.fn_Add_NewCategory_Creation_With_Mandatory_field(strCategoryType, strCategory);
		Assert.assertEquals(ActualResult, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_New_Category_Mandatory_Field_Validation_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_New_Category_Mandatory_Field_Validation_001");

	}

	@Test
	public void fn_Verifly_New_Category_Creation_001() {
		BaseTest.getLogger(getClass()).info("fn_Verifly_New_Category_Creation_001");
		BaseTest.getLogger(getClass()).info("************Verifly_New_Category_Creation_001**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 1;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************fn_Verifly_New_Category_Creation_001-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "fn_Verifly_New_Category_Creation_001");

	}

	@Test
	public void fn_Verifly_New_Category_Creation() {
		BaseTest.getLogger(getClass()).info("Verifly_New_Category_Creation");
		BaseTest.getLogger(getClass()).info("************Verifly_New_Category_Creation**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 2;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_New_Category_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_New_Category_Creation");

	}

	@Test
	public void fn_Verifly_New_Category_Creation_Img() {
		BaseTest.getLogger(getClass()).info("Verifly_New_Category_Creation_Img");
		BaseTest.getLogger(getClass()).info("************Verifly_New_Category_Creation_Img**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 3;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Verifly_New_Category_Creation_Img-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_New_Category_Creation_Img");

	}

	@Test
	public void fn_Create_Category_With_ExistingName() {
		BaseTest.getLogger(getClass()).info("Create_Category_With_ExistingName");
		BaseTest.getLogger(getClass()).info("************Create_Category_With_ExistingName**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 2;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		/*
		 * refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType,
		 * strCategory, strParentCategory, strDiscountName, strSequenceNo, strImgPath,
		 * strDescription);
		 */

		refBackOfficeProductCategories.fn_Create_Product_Category_With_MandatoryDetails(strCategoryType, strCategory);
		GenericMethods.fnwait(2);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(7);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		String ErrorMsg = DriverManager.getWebDriver()
				.findElement(By.xpath(
						"//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td"))
				.getText();
		System.out.println(ErrorMsg);
		Assert.assertEquals(ErrorMsg.trim(), "Category must be unique");
		BaseTest.getLogger(getClass())
				.info("************Create_Category_With_ExistingName-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Create_Category_With_ExistingName");

	}

	@Test
	public void fn_Edit_Category_Creation() {
		BaseTest.getLogger(getClass()).info("Edit_Category_Creation");
		BaseTest.getLogger(getClass()).info("************Edit_Category_Creation**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 9;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strCategory1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		// String strEditCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 7);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		GenericMethods.fnwait(3);
		refBackOfficeProductCategories.fn_Create_Product_Category_With_MandatoryDetails(strCategoryType, strCategory);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		refBackOfficeProductCategories.fn_Check_Validation_Record_Edit_Record(strCategory);
		refBackOfficeProductCategories.fn_Edit_Product_Category(strCategoryType, strCategory1, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Edit_Category_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Edit_Category_Creation");

	}

	@Test
	public void fn_Edit_Category_Changing_Creation() {
		BaseTest.getLogger(getClass()).info("Edit_Category_Changing_Creation");
		BaseTest.getLogger(getClass()).info("************Edit_Category_Changing_Creation**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 10;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strCategory1 = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		GenericMethods.fnwait(3);
		refBackOfficeProductCategories.fn_Create_Product_Category_With_MandatoryDetails(strCategoryType, strCategory);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		refBackOfficeProductCategories.fn_Check_Validation_Record_Edit_Record(strCategory);
		refBackOfficeProductCategories.fn_Edit_Product_Category(strCategoryType, strCategory1, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory1);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************Edit_Category_Changing_Creation-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Edit_Category_Changing_Creation");

	}

	@Test
	public void fn_Delete_Category_WithImg() {
		BaseTest.getLogger(getClass()).info("Delete_Category_WithImg");
		BaseTest.getLogger(getClass()).info("************Delete_Category_WithImg**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 10;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		refBackOfficeProductCategories.fn_Click_Add_Button();
		GenericMethods.fnwait(3);
		refBackOfficeProductCategories.fn_Create_Product_Category_With_MandatoryDetails_WithImg(strCategoryType,
				strCategory, strImgPath);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_Record_Remove_Record(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Delete_Category_WithImg-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Delete_Category_WithImg");

	}

	@Test
	public void fn_Delete_Category_WithOutsImg() {
		BaseTest.getLogger(getClass()).info("Delete_Category_WithOutsImg");
		BaseTest.getLogger(getClass()).info("************Delete_Category_WithOutsImg**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 10;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		GenericMethods.fnwait(3);
		refBackOfficeProductCategories.fn_Create_Product_Category_With_MandatoryDetails(strCategoryType, strCategory);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_Record_Remove_Record(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("************Delete_Category_WithOutsImg-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Delete_Category_WithOutsImg");

	}

	@Test
	public void Verifly_New_Category_Creation_For_Customer_Discount() {
		BaseTest.getLogger(getClass()).info("Verifly_New_Category_Creation_For_Customer_Discount");
		BaseTest.getLogger(getClass())
				.info("************Verifly_New_Category_Creation_For_Customer_Discount**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 4;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_New_Category_Creation_For_Customer_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_New_Category_Creation_For_Customer_Discount");

	}

	@Test
	public void Verifly_Category_Creation_For_Product_WithOut_CategoryDiscount() {
		BaseTest.getLogger(getClass()).info("Verifly_Category_Creation_For_Product_WithOut_CategoryDiscount");
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Category_Creation_For_Product_WithOut_CategoryDiscount**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 25;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Category_Creation_For_Product_WithOut_CategoryDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Category_Creation_For_Product_WithOut_CategoryDiscount");

	}

	@Test
	public void Verifly_Category_Creation_For_Product_With_CategoryDiscount() {
		BaseTest.getLogger(getClass()).info("Verifly_Category_Creation_For_Product_With_CategoryDiscount");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Category_Creation_For_Product_With_CategoryDiscount**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 26;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Category_Creation_For_Product_With_CategoryDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Category_Creation_For_Product_With_CategoryDiscount");

	}

	@Test
	public void Verifly_Category_Creation_For_Batch_And_SerialNumber() {
		BaseTest.getLogger(getClass()).info("Verifly_Category_Creation_For_Batch_And_SerialNumber");
		BaseTest.getLogger(getClass())
				.info("************Verifly_Category_Creation_For_Batch_And_SerialNumber**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 27;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info(
				"************Verifly_Category_Creation_For_Batch_And_SerialNumber-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Category_Creation_For_Batch_And_SerialNumber");

	}

	@Test
	public void create_Category_Creation_For_SerialNumber() {
		BaseTest.getLogger(getClass()).info("create_Category_Creation_For_SerialNumber");
		BaseTest.getLogger(getClass())
				.info("************create_Category_Creation_For_SerialNumber**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 28;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_Category_Creation_For_SerialNumber-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Category_Creation_For_SerialNumber");

	}

	@Test
	public void create_Category_Creation_For_Production() {
		BaseTest.getLogger(getClass()).info("create_Category_Creation_For_Production");
		BaseTest.getLogger(getClass())
				.info("************create_Category_Creation_For_Production**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 29;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_Category_Creation_For_Production-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Category_Creation_For_Production");

	}

	@Test
	public void create_Category_Creation_For_Production_SerialNumber() {
		BaseTest.getLogger(getClass()).info("create_Category_Creation_For_Production_SerialNumber");
		BaseTest.getLogger(getClass())
				.info("************create_Category_Creation_For_Production_SerialNumber**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Product Category";
		int intRowNumber = 30;
		String strCategoryType = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSequenceNo = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		// String strImgPath = ExcelUtils.fnGetExcelCellValue(StrExcelPath,
		// StrSheetName, intRowNumber, 5);
		String strImgPath = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strDescription = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		refBackOfficeProductCategories.fn_Click_Add_Button();
		refBackOfficeProductCategories.fn_Create_Product_Category(strCategoryType, strCategory, strParentCategory,
				strDiscountName, strSequenceNo, strImgPath, strDescription);
		refBackOfficeProductCategories.fn_Click_Save_Button();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeProductCategories.fn_Check_Validation_For_Record_SavedOrNot(strCategory);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass())
				.info("************create_Category_Creation_For_Production-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Category_Creation_For_Production");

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
