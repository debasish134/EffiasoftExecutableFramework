package JBBackOffice_Retail;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_CustomerDiscounts;
import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_CustomerDiscounts_UnitTest extends BaseTest {

	public BackOffice_Retail_CustomerDiscounts_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_CustomerDiscounts refBackOfficeCustomerDiscount;

	@BeforeMethod
	public void fn_Do_Login_And_Open_Categories_page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeCustomerDiscount = new BackOffice_Retail_CustomerDiscounts();
		BaseTest.getLogger(getClass()).info("Do_Login_And_Open_Categories_page");
		System.out.println("========================================================================================");
		// DOMConfigurator.configure("log4j.xml");
		refBackOfficeDashBoard.fn_login_And_Open_Page("Customer Discounts");
		DriverManager.getWebDriver().switchTo().frame("SAL_CustomerDiscounts");

	}

	@Test
	public void check_CustomerConsumer_With_Adding_DiscountRules() {
		BaseTest.getLogger(getClass()).info("check_CustomerConsumer_With_Adding_DiscountRules");
		BaseTest.getLogger(getClass())
				.info("************check_CustomerConsumer_With_Adding_DiscountRules**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 1;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();

		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass())
				.info("************check_CustomerConsumer_With_Adding_DiscountRules-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "check_CustomerConsumer_With_Adding_DiscountRules");

	}

	@Test
	public void check_CustomerConsumer_With_Adding_DiscountRules_And_Scheme() {
		BaseTest.getLogger(getClass()).info("check_CustomerConsumer_With_Adding_DiscountRules_And_Scheme");
		BaseTest.getLogger(getClass())
				.info("************check_CustomerConsumer_With_Adding_DiscountRules_And_Scheme**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 2;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************check_CustomerConsumer_With_Adding_DiscountRules_And_Scheme-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "check_CustomerConsumer_With_Adding_DiscountRules_And_Scheme");

	}

	@Test
	public void check_CustomerCorporate_With_DiscountRules() {
		BaseTest.getLogger(getClass()).info("check_CustomerCorporate_With_DiscountRules");
		BaseTest.getLogger(getClass())
				.info("************check_CustomerCorporate_With_DiscountRules**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 3;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass())
				.info("************check_CustomerCorporate_With_DiscountRules-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "check_CustomerCorporate_With_DiscountRules");

	}

	@Test
	public void edit_Customer_Discount_Rule() {
		BaseTest.getLogger(getClass()).info("edit_Customer_Discount_Rule");
		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 3;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strScheme1 = "20% Discount";
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule created**********************");
		GenericMethods.fnwait(6);
		DriverManager.getWebDriver().switchTo().parentFrame();

		refBackOfficeCustomerDiscount.newedit_Customer_Discount(strCustomer);// change edit click element

		refBackOfficeCustomerDiscount.edit_Customer_Discount(strDiscountName, strScheme1);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule edited**********************");
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "edit_Customer_Discount_Rule");

	}

	@Test
	public void edit_Customer_Discount_Rule_Removing() {
		BaseTest.getLogger(getClass()).info("edit_Customer_Discount_Rule_Removing");
		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule_Removing**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 3;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		String strScheme1 = "20% Discount";
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule created**********************");
		GenericMethods.fnwait(6);
		DriverManager.getWebDriver().switchTo().parentFrame();

		refBackOfficeCustomerDiscount.newedit_Customer_Discount(strCustomer);// change edit click element

		refBackOfficeCustomerDiscount.edit_Customer_Discount(strDiscountName, strScheme1);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule edited**********************");
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass())
				.info("************edit_Customer_Discount_Rule_Removing-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "edit_Customer_Discount_Rule_Removing");

	}

	@Test
	public void try_Modifly_Customer_Name() {
		BaseTest.getLogger(getClass()).info("try_Modifly_Customer_Name");
		BaseTest.getLogger(getClass()).info("************try_Modifly_Customer_Name**********************");
		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 3;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		// String strScheme1="20% Discount";
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		BaseTest.getLogger(getClass()).info("************edit_Customer_Discount_Rule created**********************");
		GenericMethods.fnwait(6);
		DriverManager.getWebDriver().switchTo().parentFrame();

		refBackOfficeCustomerDiscount.newedit_Customer_Discount(strCustomer);// change edit click element
		GenericMethods.fnwait(5);
		String value = refBackOfficeCustomerDiscount.try_To_Edit_Customer();

		System.out.println("*****************Customer name*********" + value);
		Assert.assertEquals(value.trim(), strCustomer);
		DriverManager.getWebDriver().switchTo().parentFrame();
		BaseTest.getLogger(getClass()).info("************try_Modifly_Customer_Name-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "try_Modifly_Customer_Name");

	}

	@Test
	public void delete_Customer_Discount() {
		BaseTest.getLogger(getClass()).info("delete_Customer_Discount");
		BaseTest.getLogger(getClass()).info("************delete_Customer_Discount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 3;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		// String strScheme1="20% Discount";
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean value = refBackOfficeCustomerDiscount.delete_Customer_Discount(strCustomer);
		System.out.println(value);

		BaseTest.getLogger(getClass()).info("************delete_Customer_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "delete_Customer_Discount");

	}

	@Test
	public void create_Customer_Discount_Product_Having_DefalutDiscount() {
		BaseTest.getLogger(getClass()).info("create_Customer_Discount_Product_Having_DefalutDiscount");
		BaseTest.getLogger(getClass())
				.info("************create_Customer_Discount_Product_Having_DefalutDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 1;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_Customer_Discount_Product_Having_DefalutDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Customer_Discount_Product_Having_DefalutDiscount");

	}

	@Test
	public void create_Customer_Discount_Product_Having_BrandDiscount() {
		BaseTest.getLogger(getClass()).info("create_Customer_Discount_Product_Having_BrandDiscount");
		BaseTest.getLogger(getClass())
				.info("************create_Customer_Discount_Product_Having_BrandDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 1;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_Customer_Discount_Product_Having_BrandDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Customer_Discount_Product_Having_BrandDiscount");

	}

	@Test
	public void create_Customer_Discount_Product_Having_CategoryDiscount() {
		BaseTest.getLogger(getClass()).info("create_Customer_Discount_Product_Having_CategoryDiscount");
		BaseTest.getLogger(getClass())
				.info("************create_Customer_Discount_Product_Having_CategoryDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 1;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_Customer_Discount_Product_Having_CategoryDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Customer_Discount_Product_Having_CategoryDiscount");

	}

	@Test
	public void create_Customer_Discount_Product_Having_DepartmentDiscount() {
		BaseTest.getLogger(getClass()).info("create_Customer_Discount_Product_Having_DepartmentDiscount");
		BaseTest.getLogger(getClass())
				.info("************create_Customer_Discount_Product_Having_DepartmentDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 1;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_Customer_Discount_Product_Having_DepartmentDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_Customer_Discount_Product_Having_DepartmentDiscount");

	}

	@Test
	public void create_CustomerConsumer_With_Adding_Product_With_Only_CustomerDiscount() {
		BaseTest.getLogger(getClass()).info("check_CustomerConsumer_With_Adding_DiscountRules");
		BaseTest.getLogger(getClass())
				.info("************check_CustomerConsumer_With_Adding_DiscountRules**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 15;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 42, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass())
				.info("************check_CustomerConsumer_With_Adding_DiscountRules-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "check_CustomerConsumer_With_Adding_DiscountRules");

	}

	@Test
	public void create_CustomerConsumer_With_Adding_Product_With_DefalutDiscount_And_CustomerDiscount() {
		BaseTest.getLogger(getClass())
				.info("create_CustomerConsumer_With_Adding_Product_With_DefalutDiscount_And_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_DefalutDiscount_And_CustomerDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 16;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 43, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_DefalutDiscount_And_CustomerDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"create_CustomerConsumer_With_Adding_Product_With_DefalutDiscount_And_CustomerDiscount");

	}

	@Test
	public void create_CustomerConsumer_With_Adding_Product_With_BrandDiscount_And_CustomerDiscount() {
		BaseTest.getLogger(getClass())
				.info("create_CustomerConsumer_With_Adding_Product_With_BrandDiscount_And_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_BrandDiscount_And_CustomerDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 17;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 44, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_BrandDiscount_And_CustomerDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"create_CustomerConsumer_With_Adding_Product_With_BrandDiscount_And_CustomerDiscount");

	}

	@Test
	public void create_CustomerConsumer_With_Adding_Product_With_CategoryDiscount_And_CustomerDiscount() {
		BaseTest.getLogger(getClass())
				.info("create_CustomerConsumer_With_Adding_Product_With_CategoryDiscount_And_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_CategoryDiscount_And_CustomerDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 18;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 45, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_CategoryDiscount_And_CustomerDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"create_CustomerConsumer_With_Adding_Product_With_CategoryDiscount_And_CustomerDiscount");

	}

	@Test
	public void create_CustomerConsumer_With_Adding_Product_With_DepartmentDiscount_And_CustomerDiscount() {
		BaseTest.getLogger(getClass())
				.info("create_CustomerConsumer_With_Adding_Product_With_DepartmentDiscount_And_CustomerDiscount");
		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_DepartmentDiscount_And_CustomerDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 19;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 46, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With_DepartmentDiscount_And_CustomerDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"create_CustomerConsumer_With_Adding_Product_With_DepartmentDiscount_And_CustomerDiscount");

	}

	@Test
	public void create_CustomerConsumer_With_Adding_Product_With__Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount() {
		BaseTest.getLogger(getClass()).info(
				"create_CustomerConsumer_With_Adding_Product_With__Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount");
		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With__Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 20;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 48, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_With_Adding_Product_With__Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"create_CustomerConsumer_With_Adding_Product_With__Defalut_Brand_Catagoery_Departmemt_Discount_Mapping_With_Customer_Discount");

	}

	@Test
	public void create_CustomerConsumer_Adding_Product_Catagoery_And_SchemeDiscount() {
		BaseTest.getLogger(getClass()).info("create_CustomerConsumer_Adding_Product_Catagoery_And_SchemeDiscount");
		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_Adding_Product_Catagoery_And_SchemeDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 21;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 49, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_Adding_Product_Catagoery_And_SchemeDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"create_CustomerConsumer_Adding_Product_Catagoery_And_SchemeDiscount");

	}

	@Test
	public void create_CustomerConsumer_Adding_Product_Department_And_SchemeDiscount() {
		BaseTest.getLogger(getClass()).info("create_CustomerConsumer_Adding_Product_Department_And_SchemeDiscount");
		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_Adding_Product_Department_And_SchemeDiscount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 22;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 50, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_Adding_Product_Department_And_SchemeDiscount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass",
				"create_CustomerConsumer_Adding_Product_Department_And_SchemeDiscount");

	}

	@Test
	public void delete_Customer_Discount_After_DoingTransaction() {
		BaseTest.getLogger(getClass()).info("delete_Customer_Discount_After_DoingTransaction");
		BaseTest.getLogger(getClass())
				.info("************delete_Customer_Discount_After_DoingTransaction**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 3;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		// String strScheme1="20% Discount";
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean value = refBackOfficeCustomerDiscount.delete_Customer_Discount(strCustomer);
		System.out.println(value);
		Assert.assertEquals(value, true);

		BaseTest.getLogger(getClass())
				.info("************delete_Customer_Discount_After_DoingTransaction-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "delete_Customer_Discount_After_DoingTransaction");

	}

	@Test
	public void create_CustomerConsumer_Adding_Product_WithOut_Discount() {
		BaseTest.getLogger(getClass()).info("create_CustomerConsumer_Adding_Product_WithOut_Discount");
		BaseTest.getLogger(getClass())
				.info("************create_CustomerConsumer_Adding_Product_WithOut_Discount**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 23;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 51, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_Adding_Product_WithOut_Discount-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_CustomerConsumer_Adding_Product_WithOut_Discount");

	}

	@Test
	public void create_CustomerConsumer_Adding_Product_With_PaymentTerms() {
		BaseTest.getLogger(getClass()).info("create_CustomerConsumer_Adding_Product_With_PaymentTerms");
		BaseTest.getLogger(getClass())
				.info("************create_CustomerConsumer_Adding_Product_With_PaymentTerms**********************");

		String StrExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String StrSheetName = "Customer Discounts";
		int intRowNumber = 24;
		String strCustomer = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTRANSACTIONEXCELPATH,
				"BO_Trans_Cust_Corp", 52, 0);
		String strProductCode = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 1);
		String strDiscountName = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 2);
		String strScheme = ExcelUtils.fnGetExcelCellValue(StrExcelPath, StrSheetName, intRowNumber, 3);
		refBackOfficeCustomerDiscount.click_On_Add_Button();
		refBackOfficeCustomerDiscount.create_Customer_Discount(strCustomer, strProductCode, strDiscountName, strScheme);
		refBackOfficeCustomerDiscount.click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		GenericMethods.fnwait(5);
		boolean actual = refBackOfficeCustomerDiscount.check_Customer_Discount(strCustomer);
		System.out.println(actual);
		Assert.assertEquals(actual, true);

		BaseTest.getLogger(getClass()).info(
				"************create_CustomerConsumer_Adding_Product_With_PaymentTerms-Completed**********************");
		BaseTest.getLogger(getClass()).info("Pass", "create_CustomerConsumer_Adding_Product_With_PaymentTerms");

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
