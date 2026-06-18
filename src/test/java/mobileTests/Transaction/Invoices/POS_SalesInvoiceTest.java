package mobileTests.Transaction.Invoices;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Agents.AgentsListPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.Departments.DepartmentCreationPage;
import mobilePages.Master.Departments.DepartmentListPage;
import mobilePages.Master.Discount.DiscountCreationPage;
import mobilePages.Master.Discount.DiscountListPage;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobileTests.Transaction.VerifyPurchaseInvoiceCreationTest;
import mobileTests.Transaction.VerifyPurchaseInvoiceEditAndStockvalidationTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_SalesInvoiceTest extends BaseTest {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCategoriesListPage pclp;
	ProductCategoryCreationPage pccp;
	ProductBrandListPage pbrlp;
	ProductBrandCreationPage pbrcp;
	DepartmentListPage dlp;
	DepartmentCreationPage dcp;
	ProductCreationPage pcp;
	ProductListPage plp;
	CustomerListPage clp;
	CustomerCreationPage ccp;
	InvoiceBillingPage ibp;
	InvoiceCompletedPage invcp;
	InvoiceListPage invlp;
	InventoryAdjustmentBillingScreen invBp;
	//String b2BMobileNo;
	//String b2CMobileNo;
	String productCode;
	ProductBrandCreationPage pbc;
	ProductBrandListPage pbl;
	DiscountListPage dlip;
	DiscountCreationPage dcip;
	AgentsListPage agentsListPage;

	@BeforeMethod
	public void before() {
		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		// androidDriver.activateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));

		if (DashboardPage.isAppRunning(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath))) {
			BaseTest.getLogger(POS_SalesInvoiceTest.class)
					.info(CLASS_NAME + "App is already running. Relaunching fresh...");
			DashboardPage.relaunchApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		} else {
			BaseTest.getLogger(POS_SalesInvoiceTest.class).info(CLASS_NAME + "App is not running. Launching app...");
			DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		}
		dlip = new DiscountListPage();
		dcip = new DiscountCreationPage();
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		pclp = new ProductCategoriesListPage();

		pccp = new ProductCategoryCreationPage();

		pbrlp = new ProductBrandListPage();

		pbrcp = new ProductBrandCreationPage();

		dlp = new DepartmentListPage();
		dcp = new DepartmentCreationPage();

		pcp = new ProductCreationPage();

		plp = new ProductListPage();

		clp = new CustomerListPage();
		ccp = new CustomerCreationPage();

		ibp = new InvoiceBillingPage();

		invcp = new InvoiceCompletedPage();

		invlp = new InvoiceListPage();
		invBp = new InventoryAdjustmentBillingScreen();
		pbc = new ProductBrandCreationPage();
		pbl = new ProductBrandListPage();
		agentsListPage = new AgentsListPage();
		// srutil.startRecording();
	}

	@Test(priority = 0)
	public void createInvoiceWithNewB2BCustomerAndCompletePaymentAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnBusinessCustomerSection();
		clp.clickOnCustomerAddIcon();

		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String b2BMobileNo = WebDriverUtility.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2BCustomerMobileNo",
				b2BMobileNo);
		ccp.createB2B_BusinesswithMandatoryDetails(companyName, b2BMobileNo, BaseTest.platformType);
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(companyName);
		clp.selectCustomer(companyName, BaseTest.platformType);
		clp.clickOnselectedCustomer(companyName, BaseTest.platformType);
		ccp.previewBusinessWithMandatoryDetails_POS(companyName, b2BMobileNo);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2BMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2BMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 1)
	public void createInvoiceWithNewB2CCustomerAndCompletePaymentAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String b2CMobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
				b2CMobileNo);
		try {
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, b2CMobileNo);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2CMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2CMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 2)
	public void createInvoiceWithExistingB2BCustomerAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 3)
	public void createInvoiceWithExistingB2CCustomerAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 4)
	public void createInvoiceWithoutCustomerAndCompletePaymentAndStockValidationTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 5)
	public void createInvoiceWithNewProductAndCustomerAndCompletePaymentAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String b2CMobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
				b2CMobileNo);
		try {
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, b2CMobileNo);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2CMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2CMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 6)
	public void createInvoiceWithNewProductAndSamePriceCatalogueAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 7)
	public void createInvoiceWithNewProductAndDifferentPriceCatalogueAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String productcode = WebDriverUtility.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String SalesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);
		String SpecialPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 9);
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		pcp.createProductWithDifferentPricecatalogue(productname, productcode, unitprice, categoryname,
				SalesPriceCatalog, purchasePriceCatalog, SpecialPriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// change price catalogue
		ibp.selectPriceCatalogueInInvoiceBillingScreen(SpecialPriceCatalog);

		// generate invoice
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 8)
	public void createInvoiceWithCustomerDiscountProductAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// customer

		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String MobileNo = WebDriverUtility.generateRandomMobileNumber();

		// String Documents="doc";

		ccp.createCustomerWithMandatoryDetails(CustomerNAme, MobileNo);
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		ccp.previewCustomerWithMandatoryDetails_POS(CustomerNAme, MobileNo);
		ccp.clickOnCustomerDiscountButton();
		ccp.clickOnDiscountAddIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 0);
		String schemediscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 1);
		String dsntRule = discountRule.split("%")[0];
		String schemedsntRule = schemediscountRule.split("%")[0];
		int finalamountInInteger = Integer.parseInt(schemedsntRule) + Integer.parseInt(dsntRule);

		ccp.newCustomer_Discount(CustomerNAme, productname, discountRule, schemediscountRule);
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(discountRule);
		ccp.verifyCreatedCustomerDiscount(discountRule, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerPreviewBackIcon();

		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();

		// Generatet Invoice
		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		int amountAfterCustomerDiscount = invoiceAmnt - (finalamountInInteger / 100);
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// price validation in completed payment screen
		String due = String.valueOf((int) amountAfterCustomerDiscount);

		try {
			ibp.totalDueValidation(due);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Total due validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Total due validation fail", e);

		}

		try {
			ibp.GrandTotalValidation(due);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Grand Total  validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Grand Total  validation fail", e);

		}

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 9)
	public void createDueInvoiceWithNewB2BCustomerAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnBusinessCustomerSection();
		clp.clickOnCustomerAddIcon();

		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String b2BMobileNo = WebDriverUtility.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2BCustomerMobileNo",
				b2BMobileNo);
		ccp.createB2B_BusinesswithMandatoryDetails(companyName, b2BMobileNo, BaseTest.platformType);
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(companyName);
		clp.selectCustomer(companyName, BaseTest.platformType);
		clp.clickOnselectedCustomer(companyName, BaseTest.platformType);
		ccp.previewBusinessWithMandatoryDetails_POS(companyName, b2BMobileNo);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2BMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2BMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 10)
	public void createDueInvoiceWithNewB2CCustomerAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String b2CMobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
				b2CMobileNo);
		try {
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, b2CMobileNo);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2CMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2CMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 11)
	public void createDueInvoiceWithExistingB2BCustomerAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 12)
	public void createDueInvoiceWithExistingB2CCustomerAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 13)
	public void createDueInvoiceWithNewItemAndB2CCustomerAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String b2CMobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
				b2CMobileNo);
		try {
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, b2CMobileNo);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2CMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2CMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 14)
	public void createHoldInvoiceWithNewItemAndWithOutCustomerTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int k = j - j;
		String currentStock = String.valueOf(k);
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		// click on hold
		ibp.clickOnHoldIcon();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 15)
	public void createHoldInvoiceWithExistingB2BCustomerAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		int k = j - j;
		String currentStock = String.valueOf(k);
		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		// click on hold
		ibp.clickOnHoldIcon();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 16)
	public void createHoldInvoiceWithExistingB2CCustomerAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		int k = j - j;
		String currentStock = String.valueOf(k);
		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		// click on hold
		ibp.clickOnHoldIcon();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 17)
	public void createPartialInvoiceWithNewB2BCustomerCompletePaymentAndValidateStockTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnBusinessCustomerSection();
		clp.clickOnCustomerAddIcon();

		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String b2BMobileNo = WebDriverUtility.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2BCustomerMobileNo",
				b2BMobileNo);
		ccp.createB2B_BusinesswithMandatoryDetails(companyName, b2BMobileNo, BaseTest.platformType);
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(companyName);
		clp.selectCustomer(companyName, BaseTest.platformType);
		clp.clickOnselectedCustomer(companyName, BaseTest.platformType);
		ccp.previewBusinessWithMandatoryDetails_POS(companyName, b2BMobileNo);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2BMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2BMobileNo, BaseTest.platformType);

		// Complete the payment
		int parAmnt = 10;
		int partialAmount = invoiceAmnt - parAmnt;
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		try {
			ibp.enterInvoicePriceIntoEnterAmountTextField(partialAmount);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ibp.tapCustomKeyboardKey("enter");

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// price validation in completed payment screen
		String due = String.valueOf((int) parAmnt);
		String grandT = String.valueOf((int) invoiceAmnt);

		try {
			ibp.dueAmountValidationInvoiceCompletedScreen(due);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Total due validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Total due validation fail", e);

		}

		try {
			ibp.GrandTotalValidationInvoiceCompletedScreen(grandT);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Grand Total  validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Grand Total  validation fail", e);

		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 18)
	public void createPartialInvoiceWithNewB2CCustomerCompletePaymentAndValidateStockTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String b2CMobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
				b2CMobileNo);
		try {
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, b2CMobileNo);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2CMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2CMobileNo, BaseTest.platformType);

		// Complete the payment
		int parAmnt = 10;
		int partialAmount = invoiceAmnt - parAmnt;
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		try {
			ibp.enterInvoicePriceIntoEnterAmountTextField(partialAmount);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ibp.tapCustomKeyboardKey("enter");

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// price validation in completed payment screen
		String due = String.valueOf((int) parAmnt);
		String grandT = String.valueOf((int) invoiceAmnt);

		try {
			ibp.dueAmountValidationInvoiceCompletedScreen(due);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Total due validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Total due validation fail", e);

		}

		try {
			ibp.GrandTotalValidationInvoiceCompletedScreen(grandT);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Grand Total  validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Grand Total  validation fail", e);

		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 19)
	public void recallDueInvoiceWithExistingB2CCustomerAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 20)
	public void createInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]//vat @ 10%

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

//		int invoiceAmnt = unitprice * j;
//		int amountAfterDiscount = invoiceAmnt - (discount / 100);
//		int finalInvoiceAmount = amountAfterDiscount + (tax / 100);
//		// ibp.clickOnMinusIconToDecreaseProductInModifyScreen();
//		String actualInvoiceAmnt = String.valueOf(finalInvoiceAmount);
		// String invoiceQunatity = String.valueOf(j);

//		double invoiceAmnt = unitprice * j;
//
//		// Step 1: Discount
//		double discountValue = invoiceAmnt * (discount / 100.0);
//		discountValue = Double.parseDouble(String.format("%.2f", discountValue));
//
//		// Step 2: Amount after discount
//		double amountAfterDiscount = invoiceAmnt - discountValue;
//		amountAfterDiscount = Double.parseDouble(String.format("%.2f", amountAfterDiscount));
//
//		// Step 3: Tax
//		double taxValue = amountAfterDiscount * (tax / 100.0);
//		taxValue = Double.parseDouble(String.format("%.2f", taxValue));
//
//		// Step 4: Final total
//		double finalInvoiceAmount = amountAfterDiscount + taxValue;
//		String actualInvoiceAmnt = String.format("%.2f", finalInvoiceAmount);

//		double invoiceAmnt = unitprice * j;
//
//		// Step 1 → Discount amount (round)
//		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
//		        .multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
//		        .setScale(2, RoundingMode.HALF_UP);
//
//		// Step 2 → Amount after discount (round)
//		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt)
//		        .subtract(discountValue)
//		        .setScale(2, RoundingMode.HALF_UP);
//
//		// Step 3 → Tax amount (round)
//		BigDecimal taxValue = amountAfterDiscount
//		        .multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
//		        .setScale(2, RoundingMode.HALF_UP);
//
//		// Step 4 → Final total (round)
//		BigDecimal finalInvoiceAmount = amountAfterDiscount
//		        .add(taxValue)
//		        .setScale(2, RoundingMode.HALF_UP);
//
//		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 21)
	public void createInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 22)
	public void createInvoiceWith_ItemLevelFixedDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 23)
	public void createInvoiceWith_ItemLevelFixedDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 24)
	public void clearCartFunctionalityTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		ibp.clickOnClearCartBtn();
		ibp.clickOnClearCartBtnAfterClear();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 25,enabled= false)
	public void createInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		//String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 26,enabled= false)
	public void createInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 27,enabled= false)
	public void createInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 28,enabled= false)
	public void createInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 29,enabled= false)
	public void createInvoiceWith_InvoiceLevelRuleDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 30,enabled= false)
	public void createInvoiceWith_InvoiceLevelRuleDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 31)
	public void recallInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 32)
	public void recallInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 33)
	public void editInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	@Test(priority = 34)
	public void editInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 09/12/2025

	@Test(priority = 35)
	public void createInvoiceWithNewProductAndDifferentPriceCatalogueCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String productcode = WebDriverUtility.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String SalesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);
		String SpecialPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 9);
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		pcp.createProductWithDifferentPricecatalogue(productname, productcode, unitprice, categoryname,
				SalesPriceCatalog, purchasePriceCatalog, SpecialPriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// change price catalogue
		ibp.selectPriceCatalogueInInvoiceBillingScreen(SpecialPriceCatalog);

		// generate invoice
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 09/12/2025
	@Test(priority = 36)
	public void createInvoiceWithExistingB2CCustomerAndPastVoucherAndPaymentDateAndStockValidationTest()
			throws ParseException {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// click on Add more information section
		ibp.clickOnAddMoreInformationIconInCompletePaymentScreen();

		// Select past date in voucher date calandar
		ibp.clickVoucherDateCalanderIcon();
		String voucherDate = "05 October 2025";
		ibp.selectDateByClickingBackIocn(voucherDate);
		ibp.clickCalanderPopupOkIcon();

//		//select payment past date
//		ibp.clickPaymentDateCalanderIcon();
//		String paymentDate = "05 October 2025";
//		ibp.selectDateByClickingBackIocn(paymentDate);
//		ibp.clickCalanderPopupOkIcon();
//		 // Input format
		SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMMM yyyy");

		// Output format (lowercase month)
		SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MMM-yy");

		Date date = inputFormat.parse(voucherDate);

		String formattedDate = outputFormat.format(date).toLowerCase();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);

		// voucher date validation in Invoice Completed Screen
		ibp.voucherDateValidationinInvoiceCompletedScreen(formattedDate);

		// click on next invoice button
		invcp.clickNextInvoiceBTN();

		// give feedback
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 09/12/2025
	@Test(priority = 37)
	public void createDueInvoiceWithExistingB2CCustomerAndCompletePaymentInInvoiceListStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);

		// click on payment
		invlp.clickOnDueSalesInvoicePaymentIcon();
		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// click on nect icon
		invcp.clickNextInvoiceBTN();

		// give feedback
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 09/12/2025

	@Test(priority = 38)
	public void createDueInvoiceWithNewB2CCustomerAndCompletePaymentInCustomerDuePaymentTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String b2CMobileNo = wutil.generateRandomMobileNumber();
//		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2CCustomerMobileNo",
//				B2CMobileNo);
		try {
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, b2CMobileNo);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2CMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2CMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// menu
		dbp.clickOnMenu();
		// customers
		dbp.clickOnCustomerFeature();
		// click on customer search icon
		clp.clickOnCustomerSearchIcon();
		// enter customer mobile number
		clp.enterDataIntoSearchBarField(CustomerNAme);
		// select customer
		clp.clickOnFirstCustomer(CustomerNAme, BaseTest.platformType);

		// click on due payments
		clp.clickOnMassPaymentBtn();
		// click on due payment and ok button
		clp.clickOnDuePayment();

		// click on cash
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// enter total due

		// click on enter
		ibp.tapCustomKeyboardKey("enter");

//		try {
//			ibp.clickOnNumberPadEnter();
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}

		for (int i = 0; i <= 2; i++) {
			clp.backButton();
		}

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 09/12/2025
	@Test(priority = 39, enabled = false)
	public void createDueInvoiceWithNewB2CCustomerAndCompletePaymentInCustomerAdvanceReceivedTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();
		// String randomChracter = wutil.randomString(3);

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String b2CMobileNo = wutil.generateRandomMobileNumber();

		// String Documents="doc";

		// String Documents="doc";

		ccp.createCustomerWithMandatoryDetails(CustomerNAme, b2CMobileNo);
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		ccp.previewCustomerWithMandatoryDetails_POS(CustomerNAme, b2CMobileNo);
		int price = unitprice + 100;

		String advanceReceivedNo = ccp.newadvanceReceivedPaymentForCustomer(price);

		String Amnt = ccp.fetchbalanceDuePrice(BaseTest.platformType);

		// balance due amount validation
		Assert.assertEquals(Amnt, String.valueOf(price));

		clp.clickOnCustomerBackIcon();

		clp.clickOnCustomerPreviewBackIcon();

		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(b2CMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(b2CMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// wait for sync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// menu
		dbp.clickOnMenu();
		// customers
		dbp.clickOnCustomerFeature();
		// click on customer search icon
		clp.clickOnCustomerSearchIcon();
		// enter customer mobile number
		clp.enterDataIntoSearchBarField(CustomerNAme);
		// select customer
		clp.clickOnFirstCustomer(CustomerNAme, BaseTest.platformType);
		// click on due payments
		clp.clickOnMassPaymentBtn();
		// click on advance payment
		clp.clickOnAdvacePayment();

		// click on advance received search icon
		ccp.clickOnAdvanceReceivedSearchicon();

		// enter advance received record into search bar
		ccp.enterAdvanceRecivedRecordNumberIntoSearchbar(advanceReceivedNo);

		// click on searched record
		ccp.clickOnAdvanceReceivedRecord();

		// click on due settlement icon
		ccp.clickOnAdvanceReceivedDueSettlementicon();

		// click on yes option
		ccp.clickOnYesOption();

		// click on Ok
		ccp.clickOnYesOption();

		for (int i = 0; i <= 2; i++) {
			clp.backButton();
		}

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 10/12/2025
	@Test(priority = 40)
	public void createPartialInvoiceWithExistingB2BCustomerCompletePaymentAndValidateStockTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		int parAmnt = 10;
		int partialAmount = invoiceAmnt - parAmnt;
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		try {
			ibp.enterInvoicePriceIntoEnterAmountTextField(partialAmount);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ibp.tapCustomKeyboardKey("enter");

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// price validation in completed payment screen
		String due = String.valueOf((int) parAmnt);
		String grandT = String.valueOf((int) invoiceAmnt);

		try {
			ibp.dueAmountValidationInvoiceCompletedScreen(due);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Total due validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Total due validation fail", e);

		}

		try {
			ibp.GrandTotalValidationInvoiceCompletedScreen(grandT);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Grand Total  validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Grand Total  validation fail", e);

		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 10/12/2025
	@Test(priority = 41)
	public void createPartialInvoiceWithExistingB2CCustomerCompletePaymentAndValidateStockTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		int parAmnt = 10;
		int partialAmount = invoiceAmnt - parAmnt;
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		try {
			ibp.enterInvoicePriceIntoEnterAmountTextField(partialAmount);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ibp.tapCustomKeyboardKey("enter");

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// price validation in completed payment screen
		String due = String.valueOf((int) parAmnt);
		String grandT = String.valueOf((int) invoiceAmnt);

		try {
			ibp.dueAmountValidationInvoiceCompletedScreen(due);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Total due validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Total due validation fail", e);

		}

		try {
			ibp.GrandTotalValidationInvoiceCompletedScreen(grandT);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Grand Total  validation completed");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Grand Total  validation fail", e);

		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 10/12/2025
	@Test(priority = 42)
	public void editDueInvoiceWithExistingB2CCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		int invoiceAmnt1 = invoiceAmnt + (unitprice * i);
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 10/12/2025
	@Test(priority = 43)
	public void recallHoldInvoiceWithoutCustomerAndStockValidationTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		// click on hold icon
		ibp.clickOnHoldIcon();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu
		dbp.clickOnMenu();
		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		String invNo = invlp.fetchFirstInvoiceNumber();
		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();
		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();
		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j - j);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 10/12/2025
	@Test(priority = 44)
	public void recallHoldInvoiceWithExistingB2BCustomerAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		int k = j - j;
		String currentStock = String.valueOf(k);
		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		// click on hold
		ibp.clickOnHoldIcon();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu
		dbp.clickOnMenu();
		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		String invNo = invlp.fetchFirstInvoiceNumber();
		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();
		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();
		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 11/12/025
	@Test(priority = 45)
	public void createInvoiceWith_ItemLevelRuleDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 11/12/025
	@Test(priority = 46)
	public void createInvoiceWith_ItemLevelRuleDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 12/12/2025
	@Test(priority = 46)
	public void createInvoiceWith_ItemLevelPercentageDiscount_And_Tax_WithCustomer_AndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 12/12/2025
	@Test(priority = 47)
	public void createInvoiceWith_ItemLevelFixedDiscount_And_Tax_WithoutCustomer_AndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish On 15/12/2025
	@Test(priority = 48)
	public void createInvoiceWith_ItemLevelRuleDiscount_And_Tax_WithoutCustomer_AndStockValidationTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish On 15/12/2025
	@Test(priority = 49,enabled= false)
	public void createInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_WithoutCustomer_AndStockValidationTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/12/2025
	@Test(priority = 50,enabled= false)
	public void createInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_WithoutCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 15/12/2025
	@Test(priority = 51,enabled= false)
	public void createInvoiceWith_InvoiceLevelRuleDiscount_And_Tax_WithoutCustomer_AndStockValidationTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/12/2025
	@Test(priority = 52)
	public void createDueInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/12/2025
	@Test(priority = 53)
	public void createDueInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 16/12/2025
	@Test(priority = 54)
	public void createDueInvoiceWith_ItemLevelFixedDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 16/12/2025
	@Test(priority = 55)
	public void createDueInvoiceWith_ItemLevelFixedDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 16/12/2025
	@Test(priority = 56)
	public void createDueInvoiceWith_ItemLevelRuleDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 16/12/2025
	@Test(priority = 57)
	public void createDueInvoiceWith_ItemLevelRuleDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/12/2025
	@Test(priority = 58,enabled= false)
	public void createDueInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/12/2025
	@Test(priority = 59,enabled= false)
	public void createDueInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/12/2025
	@Test(priority = 60,enabled= false)
	public void createDueInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/12/2025
	@Test(priority = 61,enabled= false)
	public void createDueInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/12/2025
	@Test(priority = 62,enabled= false)
	public void createDueInvoiceWith_InvoiceLevelRuleDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/12/2025
	@Test(priority = 63,enabled= false)
	public void createDueInvoiceWith_InvoiceLevelRuleDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 22/12/2025
	@Test(priority = 64)
	public void editDueInvoiceWithItemLevelFixedDiscountWithExistingB2CCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// int invoiceAmnt1 = Integer.parseInt(actualInvoiceAmnt) + (unitprice * i);
		// String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
//			String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
//
//			try {
//				Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
//				BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
//						.info(className + "-" + "Product price and Sales invoice price matching");
//			} catch (Exception e) {
//				BaseTest.getErrorLogger().error(className + "-" + "product price and Sales invoice price mismatch", e);
//				throw e;
//			}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 22/12/2025
	@Test(priority = 64)
	public void editDueInvoiceWithItemLevelFixedDiscountWithExistingB2BCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 22/12/2025
	@Test(priority = 65)
	public void recallDueInvoiceWithItemLevelFixedDiscountWithExistingB2CCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 22/12/2025
	@Test(priority = 66)
	public void recallDueInvoiceWithItemLevelFixedDiscountWithExistingB2BCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 22/12/025
	@Test(priority = 67)
	public void editDueInvoiceWith_ItemLevelRuleDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 22/12/025
	@Test(priority = 68)
	public void editDueInvoiceWith_ItemLevelRuleDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 22/12/2025
	@Test(priority = 69)
	public void recallDueInvoiceWithItemLevelRuleDiscountWithExistingB2BCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 23/12/2025
	@Test(priority = 70)
	public void recallDueInvoiceWithItemLevelRuleDiscountWithExistingB2CCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);

		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 23/12/2025
	@Test(priority = 71)
	public void recallDueInvoiceWithItemLevelPercentageDiscountWithExistingB2CCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 23/12/2025
	@Test(priority = 72)
	public void recallDueInvoiceWithItemLevelPercentageDiscountWithExistingB2BCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 23/12/025
	@Test(priority = 73)
	public void editDueInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By debasish on 23/12/025
	@Test(priority = 74)
	public void editDueInvoiceWith_ItemLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish On 24/12/2025
	@Test(priority = 75,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 24/12/2025
	@Test(priority = 76,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 24/12/2025
	@Test(priority = 77,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 24/12/2025
	@Test(priority = 78,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelPercentageDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate
																														// like
																														// dev
																														// logic

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate
																											// final
																											// total

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 24/12/2025
	@Test(priority = 79,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 24/12/2025
	@Test(priority = 80,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 29/12/2025
	@Test(priority = 81,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 29/12/2025
	@Test(priority = 82,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelFixedDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 29/12/2025
	@Test(priority = 83,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelRuleDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 29/12/2025
	@Test(priority = 84,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelRuleDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 30/12/2025
	@Test(priority = 85,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelRulesDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish On 30/12/2025
	@Test(priority = 86,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelRulesDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();

		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 4).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelRulesDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish on 30/12/2025
	@Test(priority = 87)
	public void editDueInvoiceWithExistingB2CCustomerAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		int invoiceAmnt1 = invoiceAmnt + (unitprice * i);
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 30/12/2025
	@Test(priority = 88)
	public void paymentDueInvoiceWithExistingB2CCustomerAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);

		// click on payment
		invlp.clickOnDueSalesInvoicePaymentIcon();
		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// click on nect icon
		invcp.clickNextInvoiceBTN();

		// give feedback
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 30/12/2025
	@Test(priority = 89)
	public void createInvoiceWithQuickAddProductAndWithNewRuntimeB2CCustomer_CompletePaymentAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// click on Quick Add button
		ibp.clickonRuntimeProductAddBtn();
		int j;
		for (j = 0; j < 1; j++) {
			ibp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice,
					BaseTest.platformType);
		}
		String SalesinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		String up = String.valueOf(unitprice);

		try {
			Assert.assertEquals(up, SalesinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch");
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// create run time customer
		ibp.clickonRuntimeCustomerAddBtn();

		// customer name header validation and enter customer name
		ibp.CustomerNameHeaderValidation(BaseTest.platformType);
		String CustomerFIrstname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 1) + randomChracter;
		ibp.enterDataIntoCustomerNameField(CustomerFIrstname);

		// Enter Mobile number
		String CustomermobileNo = WebDriverUtility.generateRandomMobileNumber();
		ibp.CustomerMobileNoHeaderValidation(BaseTest.platformType);
		ccp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		// click on save btn
		ibp.clickonRuntimeCustomerSaveBtn();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// click on nect icon
		invcp.clickNextInvoiceBTN();

		// give feedback
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 30/12/2025
	@Test(priority = 90)
	public void createInvoiceWithQuickAddProductAndWithNewRuntimeB2BCustomer_CompletePaymentAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// click on Quick Add button
		ibp.clickonRuntimeProductAddBtn();
		int j;
		for (j = 0; j < 1; j++) {
			ibp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice,
					BaseTest.platformType);
		}
		String SalesinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		String up = String.valueOf(unitprice);

		try {
			Assert.assertEquals(up, SalesinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch");
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.clickOnBusinessCustomerSection();

		// create run time customer
		ibp.clickonRuntimeCustomerAddBtn();

		// enter customer name

		String CustomerFIrstname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 1) + randomChracter;
		ibp.enterDataIntoCustomerNameField(CustomerFIrstname);

		// Enter Mobile number
		String CustomermobileNo = WebDriverUtility.generateRandomMobileNumber();
		ccp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		// click on save btn
		ibp.clickonRuntimeCustomerSaveBtn();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// click on nect icon
		invcp.clickNextInvoiceBTN();

		// give feedback
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 31/12/2025
	@Test(priority = 91)
	public void createInvoiceWithQuickAddProductAndWithNewRuntimeB2BCustomerInSpecialOfferPriceCatalogue_CompletePaymentAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();
		int unitprice = wutil.random();
		String productcode = unitprice + randomChracter.toString();
		String productname = wutil.getRandomDishName();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String SpecialPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 9);
		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// click on price catalog icon
		// change price catalogue
		ibp.selectPriceCatalogueInInvoiceBillingScreen(SpecialPriceCatalog);

		// click on Quick Add button
		ibp.clickonRuntimeProductAddBtn();
		int j;
		for (j = 0; j < 1; j++) {
			ibp.newproductCreationWithMandatoryDetailsInSpecialOffer(productname, productcode, categoryname, unitprice,
					SpecialPriceCatalog);
		}
		String SalesinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		String up = String.valueOf(unitprice);

		try {
			Assert.assertEquals(up, SalesinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch");
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.clickOnBusinessCustomerSection();

		// create run time customer
		ibp.clickonRuntimeCustomerAddBtn();

		// enter customer name

		String CustomerFIrstname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 1) + randomChracter;
		ibp.enterDataIntoCustomerNameField(CustomerFIrstname);

		// Enter Mobile number
		String CustomermobileNo = WebDriverUtility.generateRandomMobileNumber();
		ccp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		// click on save btn
		ibp.clickonRuntimeCustomerSaveBtn();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// click on nect icon
		invcp.clickNextInvoiceBTN();

		// give feedback
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 31/12/2025
	@Test(priority = 92)
	public void createInvoiceWithQuickAddProductAndWithNewRuntimeB2CCustomerInSpecialOfferPriceCatalogue_CompletePaymentAndStockValidationTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();
		int unitprice = wutil.random();
		String productcode = unitprice + randomChracter.toString();
		String productname = wutil.getRandomDishName();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String SalesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);
		String SpecialPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 9);
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// click on price catalog icon
		// change price catalogue
		ibp.selectPriceCatalogueInInvoiceBillingScreen(SpecialPriceCatalog);

		// click on Quick Add button
		ibp.clickonRuntimeProductAddBtn();
		int j;
		for (j = 0; j < 1; j++) {
			ibp.newproductCreationWithMandatoryDetailsInSpecialOffer(productname, productcode, categoryname, unitprice,
					SpecialPriceCatalog);
		}
		String SalesinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		String up = String.valueOf(unitprice);
		try {
			Assert.assertEquals(up, SalesinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch");
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// ibp.clickOnBusinessCustomerSection();

		// create run time customer
		ibp.clickonRuntimeCustomerAddBtn();

		// enter customer name

		String CustomerFIrstname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 1) + randomChracter;
		ibp.enterDataIntoCustomerNameField(CustomerFIrstname);

		// Enter Mobile number
		String CustomermobileNo = WebDriverUtility.generateRandomMobileNumber();
		ccp.enterDataIntoCustomerMobileNoField(CustomermobileNo);

		// click on save btn
		ibp.clickonRuntimeCustomerSaveBtn();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// click on nect icon
		invcp.clickNextInvoiceBTN();

		// give feedback
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 31/12/2025
	@Test(priority = 93)
	public void createProductWithCategoryBrandDepartmentDiscountAndValidateInvoiceAndInventoryTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");

		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnDepartmentFeature(BaseTest.platformType);
		dlp.clickOnDepartmentAddIcon();
		String departmentName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 0) + wutil.random();
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 1);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 2);
		dcp.deparmationCreation_withAllDetails(BaseTest.platformType, departmentName, discountName, description);
		dlp.clickOnSearchIcon();
		// enter data into brand search bar
		dlp.enterDataIntoSearchBar(departmentName);
		// validate created product brand
		dlp.selectDepartment(departmentName, BaseTest.platformType);
		dlp.clickOnDepartmentBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnProductBrandsFeature(BaseTest.platformType);
		// click on add button
		pbl.clickOnBrandAddIcon();
		String BrandName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1) + wutil.random();
		// String BrandName =GenericMethods.generateBrandName();
		String Manufacturer = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 1);
		String DiscountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 2);
		String Description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 1, 3);
		// create Brand with all details
		pbc.BrandCreation_withAllData(BrandName, Manufacturer, DiscountName, Description, BaseTest.platformType);
		// click on search icon in Brand Listing page
		pbl.clickOnSearchIcon();
		// enter data into brand search bar
		pbl.enterDataIntoSearchBar(BrandName);
		// validate created product brand
		pbl.selectProductBrand(BrandName, BaseTest.platformType);
		pbl.clickOnBrandBackIcon();

		String randomChracter = wutil.randomString(2);
		String CatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + randomChracter;

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		dbp.clickOnMenu();
		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(CatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(CatrgotyName);
		pclp.selectCategory(CatrgotyName, BaseTest.platformType);

		// pccp.clickProductCategoryBackIcon();
		// click on back icon
		pclp.clickOnCategoryBackIcon();

		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		int MRP = unitprice + 10;
		int MSP = unitprice;
		String productcode = unitprice + randomChracter.toString();
		;
		String productname = wutil.getRandomDishName();
		// String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "Category", 1, 3);
		String productDesc = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 7);
		String SalesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);
		String SpecialPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 9);
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		pcp.productCreationWithAllDetailsForInvoice(productname, productcode, unitprice, CatrgotyName, BrandName,
				departmentName, productDesc, SalesPriceCatalog, purchasePriceCatalog, SpecialPriceCatalog, MRP, MSP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}

	// Created By Debasish on 31/12/2025
	@Test(priority = 94)
	public void editDueInvoiceByDecreasingItemQuantityWithExistingB2CCustomerAndAddNewProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int i;
		for (i = 0; i < 1; i++) {
			ibp.clickOnMinusIconToDecreaseProductInModifyScreen();
		}

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 02/01/2026
	@Test(priority = 95)
	public void createInvoiceWithItemDiscountAndValidateMSPWarningTest() {

		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = 100;
		int MSP = unitprice;
		String productcode = WebDriverUtility.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);

		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		pcp.createProductWithMSP(productname, productcode, categoryname, unitprice, MSP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j < 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		// BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2,
		// RoundingMode.DOWN);

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// Warning message validation
		ibp.mspWarningMessageValidation(BaseTest.platformType);

		// click on Ok button
		ibp.clickOnWarningPopupOkBtn();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();
		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 02/01/2026
	@Test(priority = 96)
	public void verifyMSPWarningWhenCustomerDiscountMakesInvoiceAmountBelowMSPTest() {

		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = 100;
		int MSP = unitprice;
		String productcode = WebDriverUtility.generateRandomProductCode();
		String productname = wutil.getRandomDishName();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);

		// String discount = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "product", 1, 10);

		pcp.createProductWithMSP(productname, productcode, categoryname, unitprice, MSP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// Create a customer with product mapping

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();
		String randomChracter = wutil.randomString(3);

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
		String customerMobileNo = WebDriverUtility.generateRandomMobileNumber();

		// String Documents="doc";

		ccp.createCustomerWithMandatoryDetails(CustomerNAme, customerMobileNo);
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		ccp.previewCustomerWithMandatoryDetails_POS(CustomerNAme, customerMobileNo);
		ccp.clickOnCustomerDiscountButton();
		ccp.clickOnDiscountAddIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 0);
		String schemediscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 1);
		ccp.newCustomer_Discount(CustomerNAme, productname, discountRule, schemediscountRule);
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(discountRule);
		ccp.verifyCreatedCustomerDiscount(discountRule, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerPreviewBackIcon();

		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();

		// verify warning message
		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 1; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		ibp.mspWarningMessageValidationInCustomerScreen(BaseTest.platformType, productname);

		// click on Ok button
		ibp.clickOnWarningPopupOkBtn();

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		// invlp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 02/01/2026
	@Test(priority = 97)
	public void verifyCreditLimitWarningWhenCreatingDueInvoiceTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = 100;
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// Create a customer with Credit limit
		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.clickOnCustomerAddIcon();
		String randomChracter1 = wutil.randomString(3);

		String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter1;
		String customerMobileNo = WebDriverUtility.generateRandomMobileNumber();
		String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 18);
		ccp.createCustomerWithCreditLimit(CustomerNAme, customerMobileNo, creditLimit);
		ccp.clickSaveIcon();
		clp.clickOnCustomerSearchIcon();
		clp.enterDataIntoSearchBarField(CustomerNAme);
		clp.selectCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
		clp.clickOnCustomerBackIcon();
		clp.clickOnCustomerBackIcon();

		// Validate credit limit popup message
		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);

		String formattedCreditLimit = ibp.formatCreditLimit(creditLimit);

		ibp.creditLimitWarningMessageValidation(BaseTest.platformType, formattedCreditLimit);

		// click on Ok button
		ibp.clickOnWarningPopupOkBtn();

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 02/01/2026
	@Test(priority = 98)
	public void deleteCreatedInvoiceAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);

		// Delete Remarks
		String deleteRemark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 5);

		// delete invoice
		invlp.deleteInvoice(invNo, deleteRemark, BaseTest.platformType);

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j - j);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 02/01/2026
	@Test(priority = 99)
	public void createInvoiceWithZeroPriceProductTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetailsAndzeroPrice(productname, productCode, categoryname);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = 0 * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

	}

	// Created By Debasish on 02/01/2026
	@Test(priority = 100)
	public void deleteCreatedInvoiceTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);

		// Delete Remarks
		String deleteRemark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 5);

		// delete invoice
		invlp.deleteInvoice(invNo, deleteRemark, BaseTest.platformType);

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 06/01/2026
	@Test(priority = 101,enabled= false)
	public void createInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//		String productPriceInPreview = pcp.fetchproductPriceInPreview();
//		String UP = String.valueOf(unitprice);
//		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 06/01/2026
	@Test(priority = 102,enabled= false)
	public void createInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//			String productPriceInPreview = pcp.fetchproductPriceInPreview();
//			String UP = String.valueOf(unitprice);
//			Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 06/01/2026
	@Test(priority = 103,enabled= false)
	public void createInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_WithoutCustomer_AndStockValidationTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//					String productPriceInPreview = pcp.fetchproductPriceInPreview();
//					String UP = String.valueOf(unitprice);
//					Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 06/01/2026
	@Test(priority = 104,enabled= false)
	public void createDueInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_WithB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//						String productPriceInPreview = pcp.fetchproductPriceInPreview();
//						String UP = String.valueOf(unitprice);
//						Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 06/01/2026
	@Test(priority = 105,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_WithB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//							String productPriceInPreview = pcp.fetchproductPriceInPreview();
//							String UP = String.valueOf(unitprice);
//							Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		/*
		 * int invoiceAmnt2 = Integer.parseInt(actualInvoiceAmnt) + (unitprice * i);
		 * String actualInvoiceAmnt2 = String.valueOf(invoiceAmnt2);
		 * 
		 * // fetch product price and do validation String purchaseinvoicePrice2 =
		 * ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		 * 
		 * try { Assert.assertEquals(actualInvoiceAmnt2, purchaseinvoicePrice);
		 * BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
		 * .info(className + "-" + "Product price and Sales invoice price matching"); }
		 * catch (Exception e) { BaseTest.getErrorLogger().error(className + "-" +
		 * "product price and Sales invoice price mismatch", e); throw e; }
		 */

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 06/01/2026
	@Test(priority = 106,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_WithB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//		String productPriceInPreview = pcp.fetchproductPriceInPreview();
//		String UP = String.valueOf(unitprice);
//		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 07/01/2026
	@Test(priority = 107)
	public void createInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_ExistingB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//				String productPriceInPreview = pcp.fetchproductPriceInPreview();
//				String UP = String.valueOf(unitprice);
//				Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();
		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);

		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 07/01/2026
	@Test(priority = 108)
	public void createInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_ExistingB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//						String productPriceInPreview = pcp.fetchproductPriceInPreview();
//						String UP = String.valueOf(unitprice);
//						Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);

		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 07/01/2026
	@Test(priority = 109)
	public void createInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_WithoutCustomer_AndStockValidationTest() {

		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//						String productPriceInPreview = pcp.fetchproductPriceInPreview();
//						String UP = String.valueOf(unitprice);
//						Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);

		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 07/01/2026
	@Test(priority = 110)
	public void createDueInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_WithB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//							String productPriceInPreview = pcp.fetchproductPriceInPreview();
//							String UP = String.valueOf(unitprice);
//							Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);

		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 07/01/2026
	@Test(priority = 111)
	public void editDueInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_WithB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//								String productPriceInPreview = pcp.fetchproductPriceInPreview();
//								String UP = String.valueOf(unitprice);
//								Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);

		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 08/01/2026
	@Test(priority = 112)
	public void recallDueInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_WithB2BCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//										String productPriceInPreview = pcp.fetchproductPriceInPreview();
//										String UP = String.valueOf(unitprice);
//										Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);

		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 08/01/2026
	@Test(priority = 113,enabled= false)
	public void editDueInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_WithB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//								String productPriceInPreview = pcp.fetchproductPriceInPreview();
//								String UP = String.valueOf(unitprice);
//								Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 08/01/2026
	@Test(priority = 114,enabled= false)
	public void recallDueInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_WithB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//			String productPriceInPreview = pcp.fetchproductPriceInPreview();
//			String UP = String.valueOf(unitprice);
//			Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 08/01/2026
	@Test(priority = 115)
	public void createInvoiceWithNewBuyProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 08/01/2026
	@Test(priority = 116)
	public void searchBarValidationInListScreenTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 12/01/2026
	@Test(priority = 117,enabled= false)
	public void dueInvoiceWith_InvoiceLevelPromocodeDiscount_And_Tax_WithB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		// String randomChracter = wutil.randomString(2);
		// String productcode = unitprice + randomChracter.toString();
		// Fetching data from Excel
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 3);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapInvoiceLeveltax(taxName);
		ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = false;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchSalesInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 12/01/2026
	@Test(priority = 118)
	public void recallDueInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_WithB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//											String productPriceInPreview = pcp.fetchproductPriceInPreview();
//											String UP = String.valueOf(unitprice);
//											Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();
		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on sorting and action icon
		ibp.clickOnSortingAndActionsIcon();

		ibp.clickOnRecallIcon();
		ibp.clickonModifierProductSaveBtn();

		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		ibp.clickOnSearchedInvoice(invNo);

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ibp.clickonModifierProductSaveBtn();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 12/01/2026
	@Test(priority = 119)
	public void createDueInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_WithB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//								String productPriceInPreview = pcp.fetchproductPriceInPreview();
//								String UP = String.valueOf(unitprice);
//								Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 12/01/2026
	@Test(priority = 120)
	public void editDueInvoiceWith_ItemLevelPromocodeDiscount_And_Tax_WithB2CCustomer_AndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

//									String productPriceInPreview = pcp.fetchproductPriceInPreview();
//									String UP = String.valueOf(unitprice);
//									Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();
		// clicking on DiscountFeature
		dbp.clickDiscountFeature();
		// clicking on add icon in discountList Page
		dlip.clickonAddIcon();

		String intsalesQuantity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
		int salesQuantity = Integer.parseInt(intsalesQuantity);
		String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
		String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
		String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
		// creating discount with mandatory details
		dcip.createItemLevel_DisocuntWithPromoCode_DiscountRate(ruleType, discountName, discountRate, salesQuantity,
				promoCode);
		// clicking on search icon in discount lost page
		dlip.clickonSearchIcon();
		// entering created disocount in search bar on discountList Page
		dlip.enterDataIntoDiscountSearchField(discountName);
		// Validating created discount
		dlip.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
		// clicking on back icon
		dlip.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
		// String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath,
		// "SalesInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForPromocode(discountRule, promoCode);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		BigDecimal bdInvoiceAmt = BigDecimal.valueOf(invoiceAmnt);

		// Step 1 → Discount amount
		BigDecimal discountValue;
		boolean isPercentageDiscount = true;
		if (isPercentageDiscount) {
			discountValue = bdInvoiceAmt.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
		} else {
			discountValue = BigDecimal.valueOf(discount).setScale(2, RoundingMode.DOWN); // fixed amount
		}

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = bdInvoiceAmt.subtract(discountValue).setScale(2, RoundingMode.DOWN);

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN);

		// Step 4 → Final amount
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN);

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 12/01/2026
	@Test(priority = 121)
	public void verifyInvoicePopularProductTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		for (int k = 0; k <= 5; k++) {
			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);
			int j;
			for (j = 0; j < 3; j++) {
				ibp.addProductIntoCart(productname, BaseTest.platformType);

			}
			int invoiceAmnt = unitprice * j;
			String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			// Add product into checkout screen
			ibp.clickOnProductCheckoutIcon();

			// click on checkout icon in modify screen
			ibp.clickOnProductCheckoutIconInModifyScreen();

			ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			// ibp.clickOnBusinessCustomerSection();
			ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

			// Complete the payment
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// ibp.clickOnPaymentEnterIconWithTap();
			ibp.tapCustomKeyboardKey("enter");

			// fetch invoice number and click on next invoice icon
			// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
			invcp.clickNextInvoiceBTN();
			invcp.selectStars(3);
			invcp.enterDataIntoFeedbackField("Good customer Interaction");
			invcp.clickFeedbackSubmitBTN();

			// click on invoice Back icon
			ibp.clickOnInvoiceBackIcon();
		}

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);

		// Verify product became popular or not
		Assert.assertTrue(ibp.popularProductValidation());

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 12/01/2026
	@Test(priority = 122)
	public void verifyCustomerSearchBarValidationInBillingTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on invoice completed back icon
		try {
			ibp.clickOninvoiceCompletedBckBtn();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		ibp.clickonModifierProductSaveBtn();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 13/01/2026
	@Test(priority = 123)
	public void createInvoiceWithBuyProductAndInstructionAndStockValidationTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		String orderInstruction = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 6);
		// Give Order Instruction
		ibp.enterDataIntoOrderInstructionTextField(orderInstruction);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 13/01/2026
	@Test(priority = 124)
	public void editDueInvoiceWithExistingB2CCustomerAndWithBuyProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		int invoiceAmnt1 = invoiceAmnt + (unitprice * i);
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 13/01/2026
	@Test(priority = 125)
	public void verifySortingFunctionalityByPrice() {
		// click on sign in button
		sp.clickOnSignInBtn();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Sort the item price in invoice billing page
		ibp.validateAmountSortingLowToHigh();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 13/01/2026
	@Test(priority = 126)
	public void verifySortingFunctionalityByName() {
		// click on sign in button
		sp.clickOnSignInBtn();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Sort the item price in invoice billing page
		ibp.validateSortingProductRecordA_zORZ_A();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 13/01/2026
	@Test(priority = 127)
	public void cverifyProductSearchBarInBillingTest() {

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		ibp.addProductIntoCart(productname, BaseTest.platformType);
		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// clear cart added product
		ibp.clickonModifierProductSaveBtn();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/01/2026
	@Test(priority = 128)
	public void createInvoiceWithMakeProductAndInstructionAndStockValidationTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String salesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);

		// productCreationWithMandatoryDetailsWithPurchasePrice
		pcp.createSalesPriceProductByDeselectingPurchaseRadioButton(productname, productcode, unitprice,
				salesPriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		String orderInstruction = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 6);
		// Give Order Instruction
		ibp.enterDataIntoOrderInstructionTextField(orderInstruction);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/01/2026
	@Test(priority = 129)
	public void createInvoiceByChangingCustomerInPaymentScreenAndStockValidationTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String businessCustomerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		String orderInstruction = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 6);
		// Give Order Instruction
		ibp.enterDataIntoOrderInstructionTextField(orderInstruction);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// click on customer edit icon
		ibp.clickCustomerEditIconInCompletePaymentScreen();

		// click on business icon
		ibp.enterDataIntocustomerSearchBarField(businessCustomerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(businessCustomerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/01/2026
	@Test(priority = 130)
	public void editDueInvoiceWithExistingB2CCustomerAndWithMakeProductAndCompletePaymentAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String salesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);

		// productCreationWithMandatoryDetailsWithPurchasePrice
		pcp.createSalesPriceProductByDeselectingPurchaseRadioButton(productname, productcode, unitprice,
				salesPriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// create one more product
		// click on menu button
		dbp.clickOnMenu();
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		dbp.clickOnProductFeature(BaseTest.platformType);

		// String randomChracter = wutil.randomString(2);
		String productcode1 = wutil.generateRandomProductCode();
		String productname1 = wutil.getRandomDishName();
		pcp.newproductCreationWithMandatoryDetails(productname1, productcode1, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview1 = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview1, productcode1);

		// product category validation in preview
		String productcategoryInPreview1 = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview1, categoryname);

		// product price validation in preview

		String productPriceInPreview1 = pcp.fetchproductPriceInPreview();
		String UP1 = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview1, UP1);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		// Edit invoice and add new product
		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();

		// Add new product
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode1);
		int i;
		for (i = 0; i < 1; i++) {
			ibp.addProductIntoCart(productname1, BaseTest.platformType);

		}

		int invoiceAmnt1 = invoiceAmnt + (unitprice * i);
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/01/2026
	@Test(priority = 131)
	public void createInvoiceWithFractionalProductAndInstructionAndStockValidationTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String unit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 5);
		pcp.newFractionalproductCreationWithMandatoryDetails(productname, productcode, categoryname, unit, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		String orderInstruction = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 6);
		// Give Order Instruction
		ibp.enterDataIntoOrderInstructionTextField(orderInstruction);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 15/01/2026
	@Test(priority = 132)
	public void verifySortingFunctionalityByDateInInvoiceListTest() {
		// click on sign in button
		sp.clickOnSignInBtn();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// sort the record with date

		invlp.validateSortingInvoiceByDateLatestToOldest();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 16/01/2026
	@Test(priority = 133)
	public void verifySortingFunctionalityByAmountInInvoiceListTest() {
		// click on sign in button
		sp.clickOnSignInBtn();

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// sort the record with date

		invlp.validateAmountSortingLowToHigh();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 16/01/2026
	@Test(priority = 134)
	public void createInvoiceWithExistingB2BCustomerAndBySelectingAgentNameInCompletePaymentScreenAndStockValidationTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// String productcode =
		// PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder+File.separator+"product.json",
		// "productCode");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// Create Agent
		dbp.clickOnMenu();

		// select agent
		dbp.clickAgentsFeature();
		// create agent
		String agentName = agentsListPage.createNewAgentForInvoice();

		// click on save
		agentsListPage.clickOnSaveButton();

		// click on back icon
		agentsListPage.clickOnBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Select Agent name
		ibp.clickaddMoreInformationSectionInCompletePaymentScreen();
		ibp.clickAgentDropdownInCompletePaymentScreen();
		ibp.enterPriceCatalogntoSearchiconField(agentName);
		ibp.selectDropdownOption(agentName, BaseTest.platformType);
		ibp.clickaddMoreInformationSectionInCompletePaymentScreen();

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 16/01/2026
	@Parameters({ "platformType" })
	@Test(priority = 135)
	public void validateBatchProductInvoiceAndStockValidationTest(String platformType) throws Exception {
		if (platformType.equalsIgnoreCase("android")) {
			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			String batch = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 11);

			pcp.batchProductCreationWithSalesPrice(productname, productcode, categoryname, batch, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// warning popup validaion and click on Ok in wanrning popup
			ibp.warningPopupValidation(BaseTest.platformType);
			ibp.clickOnWarningPopupOkBtn();

			// click on back iocn in invoice billing page
			ibp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);
			// add product into cart
			invBp.addProductIntoCart(productname, BaseTest.platformType);
			// click on plus icon to increase quantity
			int i;
			for (i = 0; i <= 1; i++) {
				invBp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			// invBp.clickOnMinusIconToIncreaseProductInModifyScreen();
			String actualAddedStock = String.valueOf(i);
			// Apply header validation and click on Apply
			invBp.applyHeaderValidation(BaseTest.platformType);
			invBp.clickOnApplyicon();
			// click on Add batch icon
			invBp.clickOnAddbatchicon();
			// BatchNo Header validation And Enterbatch No
			invBp.batchNoHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoBatchNoField("b1");
			// Lotsize Header validation and Enter lot size into text field
			invBp.lotSizeHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoLotSizeField(actualAddedStock);
			// click on save icon with validation
			// invBp.SaveBtnHeaderValidation();
			invBp.clickOnSaveIconToAddStockToBatch();
			// invBp.clickOnReturnButtonOnKeypad();
			// click on proceed
			invBp.clickOnProceedIcon();

			// stock in hand validation
			String expectedStock = invBp.fetchSOHNumber();

			try {
				AssertJUnit.assertEquals(actualAddedStock, expectedStock);
				BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
						.info(CLASS_NAME + "-" + "Added stock and stock in hand matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Added stock and stock in hand mismatch", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// close the popup
			invBp.clickPopupcancelBtn();

			// manualSync
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataProductSearchiconField(productcode);
			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}

			int invoiceAmnt = unitprice * j;
			String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
			String invoiceQunatity = String.valueOf(j);

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// Enter data into selected quantity field
			ibp.enterDataIntoSelectedQuantityField(invoiceQunatity);
			invBp.clickOnReturnButtonOnKeypad();

			// save header validation and click on save icon
			// ibp.SaveBtnHeaderValidation();
			ibp.clickOnSaveIconToAddStockToBatch();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				AssertJUnit.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			// Add product into checkout screen
			ibp.clickOnProductCheckoutIcon();
			// click on checkout icon in modify screen
			ibp.clickOnProductCheckoutIconInModifyScreen();
			ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			ibp.clickOnBusinessCustomerSection();
			ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

			// Complete the payment
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// ibp.clickOnPaymentEnterIconWithTap();
			// ibp.tapCustomKeyboardKey("enter");

			ibp.clickOnNumberPadEnter();

			// fetch invoice number and click on next invoice icon
			String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
			invcp.clickNextInvoiceBTN();
			invcp.selectStars(3);
			invcp.enterDataIntoFeedbackField("Good customer Interaction");
			invcp.clickOnDoneButton();
			invcp.clickFeedbackSubmitBTN();

			// click on invoice Back icon
			ibp.clickOnInvoiceBackIcon();

			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on menu icon
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);

			// get product stock
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = i - j;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				AssertJUnit.assertEquals(currentStock, stock);
				BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
						.info(CLASS_NAME + "-" + "sales stock deduct into product");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();
			wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		}

		else {
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			// click on product feature
			dbp.clickOnProductFeature(BaseTest.platformType);

			// Create batch product with mandatory details
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			// String PriceCatalog = "Standard Purchase Price";
			// String text="Batch Numbers","Serial Numbers";
			pcp.batchProductCreationWithSalesPrice(productname, productcode, "Default", "Batch Numbers", unitprice);

			// click on backicon in product preview screen
			// pcp.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// warning popup validaion and click on Ok in wanrning popup
			ibp.warningPopupValidation(BaseTest.platformType);
			ibp.clickOnWarningPopupOkBtn();

			// click on back iocn in invoice billing page
			ibp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);
			// add product into cart
			invBp.addProductIntoCart(productname, BaseTest.platformType);
			// click on plus icon to increase quantity
			int i;
			for (i = 0; i <= 1; i++) {
				invBp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			invBp.clickOnMinusIconToIncreaseProductInModifyScreen();
			String actualAddedStock = String.valueOf(i);
			// Apply header validation and click on Apply
			invBp.applyHeaderValidation(BaseTest.platformType);
			invBp.clickOnApplyicon();
			// click on Add batch icon
			invBp.clickOnAddbatchicon();
			// BatchNo Header validation And Enterbatch No
			invBp.batchNoHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoBatchNoField("b1");
			// Lotsize Header validation and Enter lot size into text field
			invBp.lotSizeHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoLotSizeField(actualAddedStock);
			// click on save icon with validation
			// invBp.SaveBtnHeaderValidation();
			invBp.clickOnSaveIconToAddStockToBatch();
			invBp.clickOnReturnButtonOnKeypad();
			// click on proceed
			invBp.clickOnProductCheckoutIcon();

			// stock in hand validation
			String expectedStock = invBp.fetchSOHNumber();

			try {
				AssertJUnit.assertEquals(actualAddedStock, expectedStock);
				BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
						.info(CLASS_NAME + "-" + "Added stock and stock in hand matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Added stock and stock in hand mismatch", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// close the popup
			invBp.clickPopupcancelBtn();

			// manualSync
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataProductSearchiconField(productcode);
			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}

			int invoiceAmnt = unitprice * j;
			String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
			String invoiceQunatity = String.valueOf(j);

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// Enter data into selected quantity field
			ibp.enterDataIntoSelectedQuantityField(invoiceQunatity);
			invBp.clickOnReturnButtonOnKeypad();

			// save header validation and click on save icon
			// ibp.SaveBtnHeaderValidation();
			ibp.clickOnSaveIconToAddStockToBatch();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				AssertJUnit.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			// Add product into checkout screen
			ibp.clickOnProductCheckoutIcon();
			// click on checkout icon in modify screen
			ibp.clickOnProductCheckoutIconInModifyScreen();
			// search customer
			// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
			// 4);
			String Customername = wutil.genearteRandomFirstname();
			String Customermobile = wutil.generateRandomMobileNumber();
			ibp.clickonRuntimeCustomerAddBtn();
			ibp.addNewRandomCustomer(Customername, Customermobile, BaseTest.platformType);
			// String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "data", 1, 4);
			// ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			// ibp.clickOnSearchedCustomer(customerMobileNo);

			// Complete the payment
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// ibp.clickOnPaymentEnterIconWithTap();
			// ibp.tapCustomKeyboardKey("enter");

			ibp.clickOnNumberPadEnter();

			// fetch invoice number and click on next invoice icon
			String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
			invcp.clickNextInvoiceBTN();
			invcp.selectStars(3);
			invcp.enterDataIntoFeedbackField("Good customer Interaction");
			invcp.clickOnDoneButton();
			invcp.clickFeedbackSubmitBTN();

			// click on invoice Back icon
			ibp.clickOnInvoiceBackIcon();

			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on menu icon
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);

			// get product stock
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = i - j;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				AssertJUnit.assertEquals(currentStock, stock);
				BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
						.info(CLASS_NAME + "-" + "sales stock deduct into product");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();
			wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		}

	}

	// Created By Debasish on 16/01/2026
	@Test(priority = 136)
	public void validateSerialProductInvoiceAndStockValidation() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String serial = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 11);
		pcp.batchProductCreationWithSalesPrice(productname, productcode, categoryname, serial, unitprice);
		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);

		ibp.addProductIntoCart(productname, BaseTest.platformType);

		// warning popup validaion and click on Ok in wanrning popup
		ibp.warningPopupValidation(BaseTest.platformType);
		ibp.clickOnWarningPopupOkBtn();

		// click on back iocn in invoice billing page
		ibp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// add product into cart
		invBp.addProductIntoCart(productname, BaseTest.platformType);

		// click on plus icon to increase quantity
		int i;
		for (i = 0; i < 1; i++) {
			invBp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		String actualAddedStock = String.valueOf(i);

		// Apply header validation and click on Apply
		invBp.applyHeaderValidation(BaseTest.platformType);
		invBp.clickOnApplyicon();

		// click on Add batch icon
		invBp.clickOnAddbatchicon();

		// Serial No header validation and Enter data into serial No field
		invBp.serialNoHeaderHeaderValidation(BaseTest.platformType);
		invBp.enterDataIntoSerialNoField(actualAddedStock);

		// click on save icon with validation
		invBp.SaveBtnHeaderValidation();
		invBp.clickOnSaveIconToAddStockToBatch();

		// click on proceed
		invBp.clickOnProceedIcon();

		// stock in hand validation
		String expectedStock = invBp.fetchSOHNumber();

		try {
			Assert.assertEquals(actualAddedStock, expectedStock);
			BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
					.info(CLASS_NAME + "-" + "Added stock and stock in hand matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Added stock and stock in hand mismatch", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		// close the popup
		invBp.clickPopupcancelBtn();

		/*
		 * try { Thread.sleep(8000); } catch (InterruptedException e) { // TODO
		 * Auto-generated catch block e.printStackTrace(); }
		 */

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
		// wutil.threadSleep(putil.getPropertyFileData("manualSync",
		// IpathConstant.propertyFIlepath));

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		ibp.addProductIntoCart(productname, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j < 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		String invoiceQunatity = String.valueOf(j);

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// select serial radio btn
		ibp.clickOnSerialRadioBtn();

		// save header validation and click on save icon
		ibp.SaveBtnHeaderValidation();
		ibp.clickOnSaveIconToAddStockToBatch();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// search customer
		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickOnDoneButton();
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		int stck = i - j;
		String currentStock = String.valueOf(stck);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 16/01/2026
	@Test(priority = 137)
	public void verifyNonAllowNegativeStockInvoiceAndCompleteTest() throws Exception {

		// String customerMobileNo =
		// excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platformType);

		// Create product with mandatory details
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(3);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		pcp.createNonNegativeStockProductWithMandatoryDetails(productname, productcode, unitprice);

		// click on backicon in product preview screen
		// productcreationPage.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		plp.clickOnProductBackIcon();

		// click on invoices
		dbp.clickOnInvoice();

		// click on search icon
		ibp.clickOnProductSearchIcon();

		// enter created product name
		ibp.enterDataProductSearchiconField(productname);

		// click on the product
		ibp.addProductIntoCart(productname, BaseTest.platformType);

		// click on ok button of the warning
		ibp.acceptWarningForStock();

		// click on back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		int i;
		for (i = 0; i <= 5; i++) {
			invBp.addProductIntoCart(productname, BaseTest.platformType);
		}
		String selectedStock = String.valueOf(i);
		// invBp.clickOnReturnButtonOnKeypad();

		// click on proceed button
		invBp.clickOnProceedIcon();

		// validate the stock on hand
		String expectedValue = invBp.fetchSOHNumber();

		// stock validation

		AssertJUnit.assertEquals(selectedStock, expectedValue);
		BaseTest.getLogger(VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest.class)
				.info(CLASS_NAME + "-" + "Stock matched");

		// click on back icon
		invBp.clickOnBackIcon();

		// click on cancel button
		invBp.clickOnCancelButton();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on invoice
		dbp.clickOnInvoice();
		// clicking on search icon
		ibp.clickOnProductSearchIcon();
		// sending the products
		ibp.enterDataProductSearchiconField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			// add to cart
			ibp.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i - j;
		String finalSt = String.valueOf(finalStock);
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		// ibp.tapCustomKeyboardKey("enter");

		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickOnDoneButton();
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		int stck = i - j;
		String currentStock = String.valueOf(stck);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 16/02/2026
	@Test(priority = 138)
	public void verifyNonAllowNegativeStockEditInvoiceAndCompleteTest() throws Exception {

		// String customerMobileNo =
		// excelFileUtility.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platformType);

		// Create product with mandatory details
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(3);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		pcp.createNonNegativeStockProductWithMandatoryDetails(productname, productcode, unitprice);

		// click on backicon in product preview screen
		// productcreationPage.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		plp.clickOnProductBackIcon();

		// click on invoices
		dbp.clickOnInvoice();

		// click on search icon
		ibp.clickOnProductSearchIcon();

		// enter created product name
		ibp.enterDataProductSearchiconField(productname);

		// click on the product
		ibp.addProductIntoCart(productname, BaseTest.platformType);

		// click on ok button of the warning
		ibp.acceptWarningForStock();

		// click on back icon
		ibp.clickOnInvoiceBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		int i;
		for (i = 0; i <= 5; i++) {
			invBp.addProductIntoCart(productname, BaseTest.platformType);
		}
		String selectedStock = String.valueOf(i);
		// invBp.clickOnReturnButtonOnKeypad();

		// click on proceed button
		invBp.clickOnProceedIcon();

		// validate the stock on hand
		String expectedValue = invBp.fetchSOHNumber();

		// stock validation

		AssertJUnit.assertEquals(selectedStock, expectedValue);
		BaseTest.getLogger(VerifyNonAllowNegativeStockDueInvoiceEditAndCompleteTest.class)
				.info(CLASS_NAME + "-" + "Stock matched");

		// click on back icon
		invBp.clickOnBackIcon();

		// click on cancel button
		invBp.clickOnCancelButton();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on invoice
		dbp.clickOnInvoice();
		// clicking on search icon
		ibp.clickOnProductSearchIcon();
		// sending the products
		ibp.enterDataProductSearchiconField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			// add to cart
			ibp.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i - j;
		String finalSt = String.valueOf(finalStock);
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		int stck = i - j;
		String currentStock = String.valueOf(stck);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 16/02/2026
	@Test(priority = 139)
	public void validateSerialProductEditInvoiceAndStockValidation() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String serial = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 11);
		pcp.batchProductCreationWithSalesPrice(productname, productcode, categoryname, serial, unitprice);
		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();
		// plp.clickSearchIcon();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);

		ibp.addProductIntoCart(productname, BaseTest.platformType);

		// warning popup validaion and click on Ok in wanrning popup
		ibp.warningPopupValidation(BaseTest.platformType);
		ibp.clickOnWarningPopupOkBtn();

		// click on back iocn in invoice billing page
		ibp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// add product into cart
		invBp.addProductIntoCart(productname, BaseTest.platformType);

		// click on plus icon to increase quantity
		int i;
		for (i = 0; i < 1; i++) {
			invBp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		String actualAddedStock = String.valueOf(i);

		// Apply header validation and click on Apply
		invBp.applyHeaderValidation(BaseTest.platformType);
		invBp.clickOnApplyicon();

		// click on Add batch icon
		invBp.clickOnAddbatchicon();

		// Serial No header validation and Enter data into serial No field
		invBp.serialNoHeaderHeaderValidation(BaseTest.platformType);
		invBp.enterDataIntoSerialNoField(actualAddedStock);

		// click on save icon with validation
		invBp.SaveBtnHeaderValidation();
		invBp.clickOnSaveIconToAddStockToBatch();

		// click on proceed
		invBp.clickOnProceedIcon();

		// stock in hand validation
		String expectedStock = invBp.fetchSOHNumber();

		try {
			Assert.assertEquals(actualAddedStock, expectedStock);
			BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
					.info(CLASS_NAME + "-" + "Added stock and stock in hand matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Added stock and stock in hand mismatch", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		// close the popup
		invBp.clickPopupcancelBtn();

		/*
		 * try { Thread.sleep(8000); } catch (InterruptedException e) { // TODO
		 * Auto-generated catch block e.printStackTrace(); }
		 */

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
		// wutil.threadSleep(putil.getPropertyFileData("manualSync",
		// IpathConstant.propertyFIlepath));

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		ibp.addProductIntoCart(productname, BaseTest.platformType);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j < 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		String invoiceQunatity = String.valueOf(j);

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// select serial radio btn
		ibp.clickOnSerialRadioBtn();

		// save header validation and click on save icon
		ibp.SaveBtnHeaderValidation();
		ibp.clickOnSaveIconToAddStockToBatch();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// search customer
		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		int stck = i - j;
		String currentStock = String.valueOf(stck);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 16/02/2026
	@Parameters({ "platformType" })
	@Test(priority = 140)
	public void validateBatchProductEditInvoiceAndStockValidationTest(String platformType) throws Exception {
		if (platformType.equalsIgnoreCase("android")) {
			String customerMobileNo = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2BCustomerMobileNo");
			String randomChracter = wutil.randomString(2);
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();

			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			// String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
			String batch = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 11);

			pcp.batchProductCreationWithSalesPrice(productname, productcode, categoryname, batch, unitprice);

			// product code validation in preview
			String productcodeInPreview = pcp.getProductCodeInPreview();
			Assert.assertEquals(productcodeInPreview, productcode);

			// product category validation in preview
			String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
			Assert.assertEquals(productcategoryInPreview, categoryname);

			// product price validation in preview

			String productPriceInPreview = pcp.fetchproductPriceInPreview();
			String UP = String.valueOf(unitprice);
			Assert.assertEquals(productPriceInPreview, UP);

			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();

			// click on back icon to reach dashboard
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// warning popup validaion and click on Ok in wanrning popup
			ibp.warningPopupValidation(BaseTest.platformType);
			ibp.clickOnWarningPopupOkBtn();

			// click on back iocn in invoice billing page
			ibp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);
			// add product into cart
			invBp.addProductIntoCart(productname, BaseTest.platformType);
			// click on plus icon to increase quantity
			int i;
			for (i = 0; i <= 1; i++) {
				invBp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			// invBp.clickOnMinusIconToIncreaseProductInModifyScreen();
			String actualAddedStock = String.valueOf(i);
			// Apply header validation and click on Apply
			invBp.applyHeaderValidation(BaseTest.platformType);
			invBp.clickOnApplyicon();
			// click on Add batch icon
			invBp.clickOnAddbatchicon();
			// BatchNo Header validation And Enterbatch No
			invBp.batchNoHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoBatchNoField("b1");
			// Lotsize Header validation and Enter lot size into text field
			invBp.lotSizeHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoLotSizeField(actualAddedStock);
			// click on save icon with validation
			// invBp.SaveBtnHeaderValidation();
			invBp.clickOnSaveIconToAddStockToBatch();
			// invBp.clickOnReturnButtonOnKeypad();
			// click on proceed
			invBp.clickOnProceedIcon();

			// stock in hand validation
			String expectedStock = invBp.fetchSOHNumber();

			try {
				AssertJUnit.assertEquals(actualAddedStock, expectedStock);
				BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
						.info(CLASS_NAME + "-" + "Added stock and stock in hand matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Added stock and stock in hand mismatch", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// close the popup
			invBp.clickPopupcancelBtn();

			// manualSync
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataProductSearchiconField(productcode);
			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}

			int invoiceAmnt = unitprice * j;
			String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
			String invoiceQunatity = String.valueOf(j);

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// Enter data into selected quantity field
			ibp.enterDataIntoSelectedQuantityField(invoiceQunatity);
			invBp.clickOnReturnButtonOnKeypad();

			// save header validation and click on save icon
			// ibp.SaveBtnHeaderValidation();
			ibp.clickOnSaveIconToAddStockToBatch();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				AssertJUnit.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			// Add product into checkout screen
			ibp.clickOnProductCheckoutIcon();
			// click on checkout icon in modify screen
			ibp.clickOnProductCheckoutIconInModifyScreen();
			ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			ibp.clickOnBusinessCustomerSection();
			ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

			// create due invoice
			ibp.selectPaymentMode("On Account", BaseTest.platformType);
			// click on ok button
			try {
				ibp.clickOnOkButton();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			// fetch invoice number and click on next invoice icon
			String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
			invcp.clickNextInvoiceBTN();

			// click on back icon
			try {
				ibp.clickOnInvoiceBackIconForHoldInvoice();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			// click on menu icon
			dbp.clickOnMenu();

			// click on invoice feature
			dbp.clickOnInvoiceFeature();

			// click on invoice search
			invlp.clickOnSearchIcon();
			// enyter inv no
			invlp.enterDataIntoSearchbarField(invNo);
			// verify invoice is due
			// invoiceListPage.fetchAndValidateStatus("Due");
			// click on inv
			invlp.clickOnSearchedInvoice(invNo);
			// click on edit
			invlp.clickOnEditIcon();
			// checkout
			ibp.clickOnProductCheckoutIcon();
			// checkout modify
			ibp.clickOnProductCheckoutIconInModifyScreen();
			// select payment mode
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			ibp.tapCustomKeyboardKey("enter");
			invcp.clickNextInvoiceBTN();

			invcp.selectStars(3);
			invcp.enterDataIntoFeedbackField("Good customer Interaction");
			invcp.clickFeedbackSubmitBTN();

			// click on invoice Back icon
			invlp.clickOnInvoiceBackIcon();

			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on menu icon
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);

			// get product stock
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = i - j;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				AssertJUnit.assertEquals(currentStock, stock);
				BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
						.info(CLASS_NAME + "-" + "sales stock deduct into product");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();
			wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		}

		else {
			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			// click on product feature
			dbp.clickOnProductFeature(BaseTest.platformType);

			// Create batch product with mandatory details
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
			String productcode = unitprice + randomChracter.toString();
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
			// String PriceCatalog = "Standard Purchase Price";
			// String text="Batch Numbers","Serial Numbers";
			pcp.batchProductCreationWithSalesPrice(productname, productcode, "Default", "Batch Numbers", unitprice);

			// click on backicon in product preview screen
			// pcp.clickOnBackIconInProductPreview();

			// click on back icon from product list screen
			plp.clickOnProductBackIcon();

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataIntoSearchbarField(productcode);

			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// warning popup validaion and click on Ok in wanrning popup
			ibp.warningPopupValidation(BaseTest.platformType);
			ibp.clickOnWarningPopupOkBtn();

			// click on back iocn in invoice billing page
			ibp.clickOnInvoiceBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);
			// add product into cart
			invBp.addProductIntoCart(productname, BaseTest.platformType);
			// click on plus icon to increase quantity
			int i;
			for (i = 0; i <= 1; i++) {
				invBp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}
			invBp.clickOnMinusIconToIncreaseProductInModifyScreen();
			String actualAddedStock = String.valueOf(i);
			// Apply header validation and click on Apply
			invBp.applyHeaderValidation(BaseTest.platformType);
			invBp.clickOnApplyicon();
			// click on Add batch icon
			invBp.clickOnAddbatchicon();
			// BatchNo Header validation And Enterbatch No
			invBp.batchNoHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoBatchNoField("b1");
			// Lotsize Header validation and Enter lot size into text field
			invBp.lotSizeHeaderHeaderValidation(BaseTest.platformType);
			invBp.enterDataIntoLotSizeField(actualAddedStock);
			// click on save icon with validation
			// invBp.SaveBtnHeaderValidation();
			invBp.clickOnSaveIconToAddStockToBatch();
			invBp.clickOnReturnButtonOnKeypad();
			// click on proceed
			invBp.clickOnProductCheckoutIcon();

			// stock in hand validation
			String expectedStock = invBp.fetchSOHNumber();

			try {
				AssertJUnit.assertEquals(actualAddedStock, expectedStock);
				BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
						.info(CLASS_NAME + "-" + "Added stock and stock in hand matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Added stock and stock in hand mismatch", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// close the popup
			invBp.clickPopupcancelBtn();

			// manualSync
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on Invoice iocn in dashboard screen
			dbp.clickOnInvoice();

			// Add product into cart
			ibp.clickOnProductSearchIcon();
			ibp.enterDataProductSearchiconField(productcode);
			ibp.addProductIntoCart(productname, BaseTest.platformType);

			// click on show advance option
			ibp.clickOnShowAdvanceOption();

			// increase quantity And click on Apply
			int j;
			for (j = 0; j < 1; j++) {
				ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
			}

			int invoiceAmnt = unitprice * j;
			String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
			String invoiceQunatity = String.valueOf(j);

			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// Enter data into selected quantity field
			ibp.enterDataIntoSelectedQuantityField(invoiceQunatity);
			invBp.clickOnReturnButtonOnKeypad();

			// save header validation and click on save icon
			// ibp.SaveBtnHeaderValidation();
			ibp.clickOnSaveIconToAddStockToBatch();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				AssertJUnit.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			// Add product into checkout screen
			ibp.clickOnProductCheckoutIcon();
			// click on checkout icon in modify screen
			ibp.clickOnProductCheckoutIconInModifyScreen();
			// search customer
			// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
			// 4);
			String Customername = wutil.genearteRandomFirstname();
			String Customermobile = wutil.generateRandomMobileNumber();
			ibp.clickonRuntimeCustomerAddBtn();
			ibp.addNewRandomCustomer(Customername, Customermobile, BaseTest.platformType);
			// String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "data", 1, 4);
			// ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
			// ibp.clickOnSearchedCustomer(customerMobileNo);

			// Complete the payment
			ibp.selectPaymentMode("Cash", BaseTest.platformType);
			// ibp.clickOnPaymentEnterIconWithTap();
			// ibp.tapCustomKeyboardKey("enter");

			ibp.clickOnNumberPadEnter();

			// fetch invoice number and click on next invoice icon
			String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
			invcp.clickNextInvoiceBTN();
			invcp.selectStars(3);
			invcp.enterDataIntoFeedbackField("Good customer Interaction");
			invcp.clickOnDoneButton();
			invcp.clickFeedbackSubmitBTN();

			// click on invoice Back icon
			ibp.clickOnInvoiceBackIcon();

			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

			// click on menu icon
			dbp.clickOnMenu();

			// click on inventory Adjustment
			dbp.ClickOnInventoryFeature();

			// select Adjustment type from the dropdown
			invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

			// search product
			invBp.clickOnProductSearchIcon();
			invBp.enterDataProductSearchiconField(productcode);

			// get product stock
			String stock = invBp.fetchProductStock(BaseTest.platformType);

			int stck = i - j;
			String currentStock = String.valueOf(stck);

			// stock validation
			try {
				AssertJUnit.assertEquals(currentStock, stock);
				BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
						.info(CLASS_NAME + "-" + "sales stock deduct into product");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
				throw e;
			}

			// click on back icon
			invBp.clickOnBackIcon();

			// click on menu
			dbp.clickOnMenu();

			// signoutJB
			dbp.signoutJbApp();
			wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		}

	}

	// Created By Debasish on 17/02/2026
	@Test(priority = 141)
	public void ediInvoiceWithFractionalProductAndInstructionAndStockValidationTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		String unit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 5);
		pcp.newFractionalproductCreationWithMandatoryDetails(productname, productcode, categoryname, unit, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		// long press product
		ibp.longPressProduct(productname, 2000, BaseTest.platformType);

		String orderInstruction = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 6);
		// Give Order Instruction
		ibp.enterDataIntoOrderInstructionTextField(orderInstruction);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/02/2026
	@Test(priority = 142)
	public void createInvoiceWithModifierProductAndInstructionAndStockValidationTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		// Create batch product with mandatory details
		int unitprice = wutil.random();

		String modifierproductcode = unitprice + randomChracter.toString();
		String modifierproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		String modifierCategoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 3);

		// create an modifier product
		pcp.createModifierProduct(modifierproductname, modifierproductcode, modifierCategoryname, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// create a product mapping with modifier product
		String mrandomChracter = wutil.randomString(4);
		String modifiermappedproductcode = unitprice + mrandomChracter.toString();
		String modifiermappedproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);
		pcp.createProductByMappingModifierProduct(modifiermappedproductname, modifiermappedproductcode, categoryname,
				modifierproductname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, modifiermappedproductcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// search validation
		plp.searchProduct(modifiermappedproductname);
		plp.productValidationAfterDelete(modifiermappedproductname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(modifiermappedproductcode);
		ibp.addProductIntoCart(modifiermappedproductname, BaseTest.platformType);

		wutil.scrollByText(modifierproductname, DriverManager.getMobileDriver(), BaseTest.platformType);
		ibp.clickonModifierProductRadioBtn(modifiermappedproductname, BaseTest.platformType);
		ibp.clickonModifierProductSaveBtn();

		// long press product
		ibp.longPressProduct(modifiermappedproductname, 2000, BaseTest.platformType);

		String orderInstruction = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 6);
		// Give Order Instruction
		ibp.enterDataIntoOrderInstructionTextField(orderInstruction);

		// click on show advance option
		ibp.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		int invoiceAmnt = (unitprice * j++) + unitprice;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		// String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j++);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/02/2026
	@Test(priority = 143)
	public void editInvoiceWithModifierProductAndInstructionAndStockValidationTest() {
		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		// Create batch product with mandatory details
		int unitprice = wutil.random();

		String modifierproductcode = unitprice + randomChracter.toString();
		String modifierproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		String modifierCategoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 3);

		// create an modifier product
		pcp.createModifierProduct(modifierproductname, modifierproductcode, modifierCategoryname, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// create a product mapping with modifier product
		String mrandomChracter = wutil.randomString(4);
		String modifiermappedproductcode = unitprice + mrandomChracter.toString();
		String modifiermappedproductname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)
				+ randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);
		pcp.createProductByMappingModifierProduct(modifiermappedproductname, modifiermappedproductcode, categoryname,
				modifierproductname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, modifiermappedproductcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// search validation
		plp.searchProduct(modifiermappedproductname);
		plp.productValidationAfterDelete(modifiermappedproductname, BaseTest.platformType, true);

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(modifiermappedproductcode);
		int j;
		for (j = 0; j < 1; j++) {
			ibp.addProductIntoCart(modifiermappedproductname, BaseTest.platformType);

			wutil.scrollByText(modifierproductname, DriverManager.getMobileDriver(), BaseTest.platformType);
			ibp.clickonModifierProductRadioBtn(modifiermappedproductname, BaseTest.platformType);
			ibp.clickonModifierProductSaveBtn();

		}

		int invoiceAmnt = (unitprice * j) + unitprice;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/02/2026
	@Test(priority = 144)
	public void createInvoiceWithParentAndChildCategorySelectionTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		String ParentCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1)
				+ randomChracter;
		String childCatrgotyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1) + wutil.random();

		String CatrgotyType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 2);
		String CatrgotyDiscount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 4);

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();
		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwithDiscount(ParentCatrgotyName, CatrgotyType, CatrgotyDiscount, BaseTest.platformType);
		// click category save icon
		pccp.clickProductCategorySaveIcon();

		pclp.clickOnCategoryAddIcon();

		pccp.CategoryCreationwitAllDetails(childCatrgotyName, CatrgotyType, ParentCatrgotyName, CatrgotyDiscount,
				"Category Created Successfully", BaseTest.platformType); // click category save icon
		pccp.clickProductCategorySaveIcon();

		// click on search icon and do validation
		pclp.clickOnCategorySearchIcon();
		pclp.enterDataIntoCategorySearchField(childCatrgotyName);
		pclp.selectCategory(childCatrgotyName, BaseTest.platformType);

		// pccp.clickProductCategoryBackIcon();
		// click on back icon
		pclp.clickOnCategoryBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, childCatrgotyName, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, childCatrgotyName);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// scroll the category section till parent category
		ibp.scrollToCategory(ParentCatrgotyName);

		// click on the parent category
		ibp.addProductIntoCart(ParentCatrgotyName, BaseTest.platformType);

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 17/02/2026
	@Test(priority = 145)
	public void createInvoiceBySelectingCustomerFromPaymentScreenTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");
		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		productCode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productCode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productCode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productCode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productCode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// click on skip step
		ibp.clickOnSkipStepIcon();

		// select customer in complete payment screen
		ibp.clickCustomerEditIconInCompletePaymentScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
		String stock = invBp.fetchProductStock(BaseTest.platformType);

		// int stck = i-j;
		String currentStock = String.valueOf(j);

		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 18/12/2026
	@Test(priority = 146)
	public void verifyKOTAfterCreatingInvoiceTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();
		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		ibp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// Write KOT validation logic

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 18/12/2026
	@Test(priority = 147)
	public void verifyKOTAfterClearingDueInvoiceTest() {

		String customerMobileNo = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2CCustomerMobileNo");

		String randomChracter = wutil.randomString(2);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		// String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// product code validation in preview
		String productcodeInPreview = pcp.getProductCodeInPreview();
		Assert.assertEquals(productcodeInPreview, productcode);

		// product category validation in preview
		String productcategoryInPreview = pcp.getProductCategoryNameInPreview();
		Assert.assertEquals(productcategoryInPreview, categoryname);

		// product price validation in preview

		String productPriceInPreview = pcp.fetchproductPriceInPreview();
		String UP = String.valueOf(unitprice);
		Assert.assertEquals(productPriceInPreview, UP);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataIntoSearchbarField(productcode);
		int j;
		for (j = 0; j < 3; j++) {
			ibp.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt = unitprice * j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
		// ibp.clickOnBusinessCustomerSection();
		ibp.clickOnSearchedCustomer(customerMobileNo, BaseTest.platformType);

		// create due invoice
		ibp.selectPaymentMode("On Account", BaseTest.platformType);
		// click on ok button
		try {
			ibp.clickOnOkButton();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// fetch invoice number and click on next invoice icon
		String invNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, invNo, 5);
		invcp.clickNextInvoiceBTN();

		// click on back icon
		try {
			ibp.clickOnInvoiceBackIconForHoldInvoice();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// click on menu icon
		dbp.clickOnMenu();

		// click on invoice feature
		dbp.clickOnInvoiceFeature();

		// click on invoice search
		invlp.clickOnSearchIcon();
		// enyter inv no
		invlp.enterDataIntoSearchbarField(invNo);
		// verify invoice is due
		// invoiceListPage.fetchAndValidateStatus("Due");
		// click on inv
		invlp.clickOnSearchedInvoice(invNo);
		// click on edit
		invlp.clickOnEditIcon();
		// checkout
		ibp.clickOnProductCheckoutIcon();
		// checkout modify
		ibp.clickOnProductCheckoutIconInModifyScreen();
		// select payment mode
		ibp.selectPaymentMode("Cash", BaseTest.platformType);
		ibp.tapCustomKeyboardKey("enter");
		invcp.clickNextInvoiceBTN();

		invcp.selectStars(3);
		invcp.enterDataIntoFeedbackField("Good customer Interaction");
		invcp.clickFeedbackSubmitBTN();

		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu icon
		dbp.clickOnMenu();

		// Write KOT validation logic

		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();

	}

	// Created By Debasish on 18/12/2026
	@Test(priority = 148)
	public void verifyFilterFromInvoiceListScreenTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();
		
		// click on invoice feature
		dbp.clickOnInvoiceFeature();
		
		String paidInvoiceStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 2, 7);
		String cancelledInvoiceStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 7);
		String dueInvoiceStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 3, 7);
		String holdInvoiceStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 7);

		
		//Validate Filter for paid invoice
		invlp.validateInvoiceFilter(paidInvoiceStatus);
		
		//Validate Filter for paid invoice
		invlp.validateInvoiceFilter(cancelledInvoiceStatus);
		
		//Validate Filter for paid invoice
		invlp.validateInvoiceFilter(dueInvoiceStatus);
		
		//Validate Filter for paid invoice
		invlp.validateInvoiceFilter(holdInvoiceStatus);
					
		
		// click on invoice Back icon
		invlp.clickOnInvoiceBackIcon();

		
		// click on menu
		dbp.clickOnMenu();

		// signoutJB
		dbp.signoutJbApp();
	}
	
	
	
	
	

	@AfterMethod(alwaysRun = true)
	public void after() {
		// srutil.stopRecording("BalanceDueAmount");
		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();

		// androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_SalesInvoiceTest.class).info("App state after force-stop: " + state);

	}
}
