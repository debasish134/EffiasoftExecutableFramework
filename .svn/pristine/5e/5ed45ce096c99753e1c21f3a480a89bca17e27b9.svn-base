package JBBackOffice_Masters;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_ProductCategories;
import JBBackOffice.Masters.BackOffice_Products;
import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;

public class LoginTest extends BaseTest{
	
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_ProductCategories refProductCategoriesBackOffice;
	BackOffice_Products refProductsBackOffice;


	public LoginTest() {
		super();
	}

	@BeforeMethod
	public void fn_Do_Login_And_Open_Brand_page() {
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		refProductCategoriesBackOffice = new BackOffice_ProductCategories();
		refProductsBackOffice = new BackOffice_Products();
		//BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Brand_page");

		refDashboardBackOffice.fn_Login_And_Open_Page("Product Categories");

		//
	}
	
	@Test
	public void fnLogin()
	{
		//BaseTest.getLogger(getClass()).info("Verify_Created_Product_Categories_In_Product_Page");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Categories";
		int intRowNumber = 2;

		String strCategoryType = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1)+GenericMethods.fnGenRandNumber(999, 1);
		String strParentCategory = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strDiscount = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strSeqNo = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 4);
		String strFilePath = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 5);
		String strCategoryDescription = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 6);
		String strCheckStatus = ExcelFileUtility.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 7);

		refProductCategoriesBackOffice.fn_Verify_New_Category_Creation(strCategoryType, strCategory, strParentCategory,
				strDiscount, strSeqNo, strFilePath, strCategoryDescription, strCheckStatus);
		refDashboardBackOffice.fn_Open_Page("Products");
		//refProductsBackOffice.fn_Check_Created_Field_Values("Product Categories", strCategory);

		System.out.println("Verify_Created_Product_Categories_In_Product_Page - Completed");

		//
	}
	
	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		try {
	        refDashboardBackOffice.fn_Verify_Logout_Process();
	    } catch (Exception e) {
	        //BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
	    }
		
	}

	
}
