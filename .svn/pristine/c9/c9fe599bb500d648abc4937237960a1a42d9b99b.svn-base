package webTests.Master.ProductCategories;

import java.io.File;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Categories;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.ProductCategories.ProductCategoryCreationPage;
import webPages.Master.ProductCategories.ProductCategoryListPage;

public class BackOffice_ProductCategoriesTest extends BaseTest {

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_Categories refBackOfficeProductCategories;
	ProductCategoryListPage productCategoryListPage;
	BackOffice_Dashboard refDashboardBackOffice;
	WebDriverUtility wutil;
	ProductCategoryCreationPage productCategoryCreationPage;
	ExcelFileUtility eutil;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Categories_page() {

		eutil = new ExcelFileUtility();
		productCategoryCreationPage = new ProductCategoryCreationPage();
		wutil = new WebDriverUtility();
		refDashboardBackOffice = new BackOffice_Dashboard();
		productCategoryListPage = new ProductCategoryListPage();
		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeProductCategories = new BackOffice_Retail_Categories();
		BaseTest.getLogger(BackOffice_ProductCategoriesTest.class).info("Do_Login_And_Open_Categories_page");
		String categoryScreen = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "categoryScreen");
		refBackOfficeDashBoard.fn_login_And_Open_Page(categoryScreen);
		DriverManager.getWebDriver().switchTo().frame("INV_ProductCategories");

	}

	// Created By Debasish on 10/03/2026
	@Test(priority = 0)
	public void verifyAllCategoryElementsDisplayedTest() {

		// verify category screen Element display or not
		productCategoryListPage.checkProductCategoryElementDisplay();

	}

	// Created By Debasish on 10/03/2026
	@Test(priority = 1)
	public void verifyCategoryMandatoryFieldValidationTest() {

		// click on Add button
		productCategoryListPage.clickOnAddButton();

		// click on add new icon
		// verify mandatory field validation
		productCategoryCreationPage.clickOnSaveButton();
		productCategoryCreationPage.mandatroyErrorMessageValidation();

	}

	// Created By Debasish on 10/03/2026
	@Test(priority = 2)
	public void verifyCategoryCreationWithImageAndMandatoryDetailSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String imagePath = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BoCategory", 1, 5);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndImage(catrgotyType, catrgotyName, imagePath);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

	}

	// Created By Debasish on 10/03/2026
	@Test(priority = 3)
	public void verifyItemCategoryCreationWithDiscountAndSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

	}

	// Created By Debasish on 10/03/2026
	@Test(priority = 4)
	public void verifyServiceCategoryCreationWithDiscountAndSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 2, 2);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

	}

	// Created By Debasish on 11/03/2026
	@Test(priority = 5)
	public void verifyAssetCategoryCreationWithDiscountAndSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 3, 2);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

	}

	// Created By Debasish on 11/03/2026
	@Test(priority = 6)
	public void verifyChildCategoryCreationByMappingParentCategoryAndSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String childCategory = GenericMethods.generateCategoryName();
		productCategoryCreationPage.createChildCategoryWithMandatoryDetailsAndDiscount(catrgotyType, childCategory,
				discount, catrgotyName);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(childCategory);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(childCategory);
	}

	// Created By Debasish on 11/03/2026
	@Test(priority = 7)
	public void verifyDuplicateCategoryNameValidationMessageAndSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

		// click on Add button
		productCategoryListPage.clickOnAddButton();

		// Validate error message for duplicate category
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);
		productCategoryCreationPage.validateDuplicateCategoryErrorMessage();

	}

	// Created By Debasish on 11/03/2026
	@Test(priority = 8)
	public void verifyeditCategoryAndSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

		// click on Edit icon
		productCategoryListPage.clickOnSearchedCategoryEditIcon();

		String editCategory = GenericMethods.generateCategoryName();
		String editCatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String editDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Edit category
		productCategoryCreationPage.editCategoryWithMandatoryDetailsAndDiscount(editCatrgotyType, editCategory,
				editDiscount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(editCategory);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(editCategory);
	}

	// Created By Debasish on 11/03/2026
	@Test(priority = 9)
	public void verifyCategoryEditWithImageAndMandatoryDetailSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String imagePath = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BoCategory", 1, 5);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndImage(catrgotyType, catrgotyName, imagePath);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);

		// click on Edit icon
		productCategoryListPage.clickOnSearchedCategoryEditIcon();

		String editCategory = GenericMethods.generateCategoryName();
		String editCatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String editDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Edit category
		productCategoryCreationPage.editCategoryWithMandatoryDetailsAndDiscount(editCatrgotyType, editCategory,
				editDiscount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(editCategory);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(editCategory);

	}

	// Created By Debasish on 11/03/2026
	@Test(priority = 10)
	public void verifyCategoryCreationWithAllDetailsByMappingParentCategoryAndSearchValidationTest() {
		String randomChracter = wutil.randomString(2);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String catrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String catrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// Create category with mandatory details and image
		productCategoryCreationPage.createCategoryWithMandatoryDetailsAndDiscount(catrgotyType, catrgotyName, discount);

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(catrgotyName);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(catrgotyName);
		String imagePath = eutil.fetchExcelData(IpathConstant.excelFIlepath, "BoCategory", 1, 5);
		String catrgotySequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 5);
		String catrgotyDescription = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 6);
		// click on Add button
		productCategoryListPage.clickOnAddButton();

		String childCategory = GenericMethods.generateCategoryName();
		productCategoryCreationPage.createCategoryWithAllDetails(catrgotyType, childCategory,
				discount, catrgotyName,imagePath,catrgotySequenceNo,catrgotyDescription );

		// validate created category in list
		productCategoryListPage.enterCategoryNameIntoSearchbar(childCategory);
		productCategoryListPage.clickOnSearchIcon();
		productCategoryListPage.validateCreatedCategory(childCategory);
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		wutil.defaultFrame();
		refDashboardBackOffice.fn_Verify_Logout_Process();

	}

}
