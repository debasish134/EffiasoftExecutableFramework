package mobileTests.Transaction.DineIn;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Discount.DiscountCreationPage;
import mobilePages.Master.Discount.DiscountListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Tables.TableCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Settinigs.AppSettings.AppSettingsPage;
import mobilePages.Transaction.DineIn.DineInBillingPage;
import mobilePages.Transaction.DineIn.TableAvailabilityPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_DineInTest extends BaseTest {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	TableCreationPage tcp;
	DineInBillingPage db;
	TableAvailabilityPage tap;
	ProductCreationPage pcp;
	ProductListPage plp;
	OrdersBillingPage obp;
	OrdersListPage olp;
	InvoiceBillingPage ibp;
	InvoiceListPage invlp;
	InvoiceCompletedPage invcp;
	InventoryAdjustmentBillingScreen invBp;
	DiscountCreationPage dcp;
	DiscountListPage dlp;
	AppSettingsPage aps;







	

	@Parameters("platformType")
	@BeforeMethod
	public void before(String platformType) {

		if (platformType.equalsIgnoreCase("android")) {

			
			putil = new PropertyFileUtility();
			wutil = new WebDriverUtility();
			eutil = new ExcelFileUtility();
			sp = new SignInPage();
			dbp = new DashboardPage();
			tcp = new TableCreationPage();
			db=new DineInBillingPage();
			tap=new TableAvailabilityPage();
			pcp = new ProductCreationPage();
			plp=new ProductListPage();
			obp = new OrdersBillingPage();
			olp = new OrdersListPage();
			ibp = new InvoiceBillingPage();
			invlp = new InvoiceListPage();
			invcp = new InvoiceCompletedPage();
			invBp = new InventoryAdjustmentBillingScreen();
			dcp = new DiscountCreationPage();
			dlp = new DiscountListPage();
			aps=new AppSettingsPage();

		} else {

		}

	}
	
	
//17-02-2026 Priyanka Z
	@Test(priority = 0)
	public void dineIn_OrderCreation_ConvertToInvoice_ValidateStock_ForB2C_Customer() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnRuntimeCustomerAddBtn();
		String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
				customerName);
		obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	
	
	
	
	
	
	
	//17-02-2026 Priyanka Z
	@Test(priority = 1)
	public void dineIn_OrderCreation_ConvertToInvoice_ValidateStock_ForB2B_Business() {
		
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		db.clickOnRuntimeCustomerAddBtn();		
		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
				companyName);		
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(companyName);
		olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();

		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();
		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	

	//17-02-2026 Priyanka Z
	@Test(priority = 2)
	public void dineIn_OrderCreation_ConvertToInvoice_ValidateStock_ForWithoutCustomer() {
		
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnCustomerSkipBtn();
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSFirstOrder();
		String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
	//	wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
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
	
	
	
	//17-02-2026 Priyanka Z
	@Test(priority = 3)
	public void dineIn_OrderCreation_ForB2C_Customer() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		
		//Storing ProductName and Product Code in Json Use to 
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductCode",
				productcode);
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductName",
				productname);
		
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnRuntimeCustomerAddBtn();
		String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
				customerName);
		obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();		
		dbp.signoutJbApp();

	}
	
	
	//17-02-2026 Priyanka Z
	@Test(priority = 4)
	public void dineIn_OrderCreation_BySelectingTable_InAnyCategory(){
		
		String productname = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

		String productCode = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		String randomChracter = wutil.randomString(2);
		dbp.clickOnMenu();
		dbp.clickOnDineInFeature();
		tap.clickOnFamilySection();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productCode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnRuntimeCustomerAddBtn();
		String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
				MobileNo);
		obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();		
		dbp.signoutJbApp();

	}
	
	
	
	//18-02-2026 Priyanka Z
	@Test(priority = 5)
	public void dineIn_OrderCreation_ForB2B_Business() {
		String productname = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

		String productCode = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-TableNo",
				tableNo);
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button	
		String randomChracter = wutil.randomString(2);
		dbp.clickOnMenu();
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productCode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		db.clickOnRuntimeCustomerAddBtn();		
		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(companyName);
		olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();		
		dbp.signoutJbApp();

	}

	
	//18-02-2026 Priyanka Z
	@Test(priority = 6)
	public void dineIn_OrderCreation_ForExistingB2C_Customer()  {
		
		
		String customerName = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2C-CustomerForDineIn");
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		
		//Storing ProductName and Product Code in Json Use to 
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductCode",
				productcode);
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductName",
				productname);
		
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		ibp.enterDataIntocustomerSearchBarField(customerName);
		ibp.clickOnSearchedCustomer(customerName, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnOrderBackIcon();        
		dbp.clickOnMenu();		
		dbp.signoutJbApp();

	}

	
	//18-02-2026 Priyanka Z
	@Test(priority = 7)
	public void dineIn_OrderCreation_ForExistingB2B_Business() throws Exception {
		
		String companyName = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2B-BusinessForDineIN");
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		
		//Storing ProductName and Product Code in Json Use to 
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductCode",
				productcode);
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductName",
				productname);
		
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		ibp.enterDataIntocustomerSearchBarField(companyName);
		ibp.clickOnSearchedCustomer(companyName, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(companyName);
		olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
		olp.clickOnOrderBackIcon();;
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();		
		dbp.signoutJbApp();

	}
	
	//18-02-2026 Priyanka Z
	@Test(priority = 8)
	public void  dineIn_OrderCreation_ForPayment_With_SelectingTable_And_ExistingB2C_Customer()  {
		String customerName = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2C-CustomerForDineIn");

		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}	
		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		ibp.enterDataIntocustomerSearchBarField(customerName);
		ibp.clickOnSearchedCustomer(customerName, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		try {
			ibp.clickOnNextButton();
		} catch (Exception e) {
			e.printStackTrace();
		}
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	
	
	//18-02-2026 Priyanka Z
	@Test(priority = 9)
	public void dineIn_OrderCreation_ForPayment_With_SelectingTable_And_Existing_B2B_Business() {
		
		
		String companyName = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2B-BusinessForDineIN");
		
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		ibp.enterDataIntocustomerSearchBarField(companyName);
		ibp.clickOnSearchedCustomer(companyName, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(companyName);
		olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		try {
			ibp.clickOnNextButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Clicked on Next Button", e);
		}
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();

		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();
		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	//19-02-2026 Priyanka Z
	@Test(priority = 10)
	public void recall_DineIn_Order_ByAdding_NewProduct() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);
		
		
		//Storing ProductName and Product Code in Json Use to 
				PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductCode",
						productcode);
				PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "Reuse-ProductName",
						productname);
				
				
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
		//click on menu 
		dbp.clickOnMenu();
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnRuntimeCustomerAddBtn();
		String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);	
		tap.selectTableBasedOnTableNo(tableNo);
		tap.clickOnRecallButton();
		db.clickOnProductCheckoutIcon();
		db.clickOnPaymentIconInCheckoutScreen();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);	
			ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();

		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();
		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	
	
	
	
	//19-02-2026 Priyanka Z
	@Test(priority = 11)
	public void recall_DineIn_Order_ByAdding_ExistingProduct() {
		String productname = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

		String productCode = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");	
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu
				dbp.clickOnMenu();

				// click on inventory Adjustment
				dbp.ClickOnInventoryFeature();

				// select Adjustment type from the dropdown
				invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

				// search product
				invBp.clickOnProductSearchIcon();
				invBp.enterDataProductSearchiconField(productCode);

				// get product stock before purchase
				String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
				int sb = Integer.parseInt(stockBefore);

				// click on back icon
				invBp.clickOnBackIcon();
	
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button	
		String randomChracter = wutil.randomString(2);
		dbp.clickOnMenu();
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productCode);
		int i;
		for (i = 0; i <= 1; i++) {
			db.addProductIntoCart(productname);
		}	
		int finalStock = sb + i;

		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		db.clickOnRuntimeCustomerAddBtn();		
		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);	
		tap.selectTableBasedOnTableNo(tableNo);
		tap.clickOnRecallButton();
		db.clickOnProductCheckoutIcon();
		db.clickOnPaymentIconInCheckoutScreen();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);	
			ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();

		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();
		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();	
		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();
		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productCode);

		// get product stock
	
		// stock validation
		
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);

		String currentStock = String.valueOf(finalStock);
		try {
			Assert.assertEquals("-" + currentStock, stockAfter);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;

		}

		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	
	//19-02-2026 Priyanka Z
	@Test(priority = 12)
	public void dineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForB2C_Customer() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		// long press product
		db.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		db.clickOnShowAdvanceOption();
		

		int i;
		for (i = 0; i <= 1; i++) {
			db.clickOnPlusIconToIncreaseProductInModifyScreen();
		}	
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * i;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate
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
		String actualInvoiceAmnt = finalInvoiceAmount.toString();
		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnRuntimeCustomerAddBtn();
		String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		
		obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	
	
	
	//19-02-2026 Priyanka Z
	@Test(priority = 13)
	public void dineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForB2B_Business() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		// long press product
		db.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		db.clickOnShowAdvanceOption();
		

		int i;
		for (i = 0; i <= 1; i++) {
			db.clickOnPlusIconToIncreaseProductInModifyScreen();
		}	
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * i;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate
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
		String actualInvoiceAmnt = finalInvoiceAmount.toString();
		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		
		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		db.clickOnRuntimeCustomerAddBtn();		
		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
				companyName);		
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(companyName);
		olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	//19-02-2026 Priyanka Z
	@Test(priority = 14)
	public void dineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForB2C_Customer() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		// long press product
		db.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		db.clickOnShowAdvanceOption();
		

		int i;
		for (i = 0; i <= 1; i++) {
			db.clickOnPlusIconToIncreaseProductInModifyScreen();
		}	
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * i;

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
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnRuntimeCustomerAddBtn();
		String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
				customerName);
		obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	//19-02-2026 Priyanka Z
	@Test(priority = 15)
	public void dineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForB2B_Business() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		// long press product
		db.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		db.clickOnShowAdvanceOption();
		

		int i;
		for (i = 0; i <= 1; i++) {
			db.clickOnPlusIconToIncreaseProductInModifyScreen();
		}	
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * i;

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
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		db.clickOnRuntimeCustomerAddBtn();		
		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
				companyName);	
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(companyName);
		olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	//20-02-2026 Priyanka Z
	@Test(priority = 16)
	public void dineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForB2C_Customer() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		// long press product
		db.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		db.clickOnShowAdvanceOption();
		

		int i;
		for (i = 0; i <= 1; i++) {
			db.clickOnPlusIconToIncreaseProductInModifyScreen();
		}	
		
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * i;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate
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
																											// tota
		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		db.clickOnRuntimeCustomerAddBtn();
		String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
				customerName);
		obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(customerName);
		olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	
	//20-02-2026 Priyanka Z
	@Test(priority = 17)
	public void dineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForB2B_Business() {
		
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// click on table feature
		dbp.ClickTablefeature();
		// create general table
		String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
		String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
		String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
		String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
		String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
		tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
		// search and do validation
		tcp.clickTableSearchIcon();
		tcp.entertableNoIntoSearchField(tableNo);
		tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
		// click on back icon
		tcp.clickOnBackIcon();		
		// click on menu button
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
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
		dbp.clickOnDineInFeature();
		tap.selectTableBasedOnTableNo(tableNo);
		db.clickOnProductSearchIcon();
		db.enterDataProductSearchiconField(productcode);
		// long press product
		db.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		db.clickOnShowAdvanceOption();
		

		int i;
		for (i = 0; i <= 1; i++) {
			db.clickOnPlusIconToIncreaseProductInModifyScreen();
		}	
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
		ibp.mapItemLeveltax(taxName);
		ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
		String rate = discountRate.split(" ")[0].replace("%", "");
		int discount = Integer.parseInt(rate);

		String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

		String percentage = parts[2].replace("%", "");

		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * i;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate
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
																											// tota
		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();

		// fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		db.clickOnProductCheckoutIcon();
		db.clickOnChooseCustomerIconInModifyScreen();
		obp.clickOnBusinessCustomerSection();
		db.clickOnRuntimeCustomerAddBtn();		
		String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
		String MobileNo = wutil.generateRandomMobileNumber();
		obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
				companyName);	
		tap.clickOnTableAvailabilityBackIcon();
		dbp.clickOnMenu();
		dbp.ClickOrderFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(companyName);
		olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
		olp.clickOnSFirstOrder();
		// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
		// fetch order number
		olp.invoiceHeaderValidation();
		olp.clickOnInvoiceicon();
		String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
		ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
		String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
		ibp.tapCustomKeyboardKey(keyboardButton);
		String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
		// click on next button
		ibp.clickOnNextButton();
		// click on starts (rating)
		obp.selectStars(4);
		// Enter data into feedback field
		String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
		obp.enterDataIntoFeedbackField(feedBack);
		// click o submit feedback
		obp.clickFeedbackSubmitBTN();
		// click on back icon
		olp.clickOnOrderBackIcon();
		// click on menu
		dbp.clickOnMenu();
		dbp.clickOnInvoiceFeature();
		olp.clickOnSearchicon();
		olp.enterDataIntoSearchbarField(InvNo);
		String expectedInvNo = invlp.fetchFirstInvoiceNumber();

		try {
			Assert.assertEquals(InvNo, expectedInvNo);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}
		invlp.clickOnInvoiceBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
		String currentStock = String.valueOf(i);
		// stock validation
		try {
			Assert.assertEquals("-" + currentStock, stock);
			BaseTest.getLogger(POS_DineInTest.class)
					.info(CLASS_NAME + "-" + "sales stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}
		// click on back icon
		invBp.clickOnBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	

	//20-02-2026 Priyanka Z
		@Test(priority = 18)
		public void dineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_Without_Customer() {
			
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on table feature
			dbp.ClickTablefeature();
			// create general table
			String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
			String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
			String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
			String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
			String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
			tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
			// search and do validation
			tcp.clickTableSearchIcon();
			tcp.entertableNoIntoSearchField(tableNo);
			tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
			// click on back icon
			tcp.clickOnBackIcon();		
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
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
			dbp.clickOnDineInFeature();
			tap.selectTableBasedOnTableNo(tableNo);
			db.clickOnProductSearchIcon();
			db.enterDataProductSearchiconField(productcode);
			// long press product
			db.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			db.clickOnShowAdvanceOption();
			

			int i;
			for (i = 0; i <= 1; i++) {
				db.clickOnPlusIconToIncreaseProductInModifyScreen();
			}	
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * i;

			// Step 1 → Discount amount
			BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
					.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
					.setScale(2, RoundingMode.DOWN); // truncate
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
			String actualInvoiceAmnt = finalInvoiceAmount.toString();
			// apply header validation and click on Apply
			ibp.applyHeaderValidation(BaseTest.platformType);
			ibp.clickOnApplyicon();

			// fetch product price and do validation
			String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

			try {
				Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			
			db.clickOnProductCheckoutIcon();
			db.clickOnChooseCustomerIconInModifyScreen();
			db.clickOnCustomerSkipBtn();
			tap.clickOnTableAvailabilityBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			// fetch order number
			//String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
			ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
			String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
			ibp.tapCustomKeyboardKey(keyboardButton);
			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
			obp.enterDataIntoFeedbackField(feedBack);
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			invlp.clickOnInvoiceBackIcon();
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
			String currentStock = String.valueOf(i);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "sales stock deduct into product");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
				throw e;
			}
			// click on back icon
			invBp.clickOnBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}
		
		

		//20-02-2026 Priyanka Z
		@Test(priority = 19)
		public void dineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_Without_Customer() {
			
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on table feature
			dbp.ClickTablefeature();
			// create general table
			String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
			String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
			String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
			String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
			String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
			tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
			// search and do validation
			tcp.clickTableSearchIcon();
			tcp.entertableNoIntoSearchField(tableNo);
			tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
			// click on back icon
			tcp.clickOnBackIcon();		
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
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
			dbp.clickOnDineInFeature();
			tap.selectTableBasedOnTableNo(tableNo);
			db.clickOnProductSearchIcon();
			db.enterDataProductSearchiconField(productcode);
			// long press product
			db.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			db.clickOnShowAdvanceOption();
			

			int i;
			for (i = 0; i <= 1; i++) {
				db.clickOnPlusIconToIncreaseProductInModifyScreen();
			}	
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
			ibp.mapItemLeveltax(taxName);
			ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * i;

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
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}

			db.clickOnProductCheckoutIcon();
			db.clickOnChooseCustomerIconInModifyScreen();
			db.clickOnCustomerSkipBtn();
			tap.clickOnTableAvailabilityBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSFirstOrder();
			// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
			ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
			String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
			ibp.tapCustomKeyboardKey(keyboardButton);
			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
			obp.enterDataIntoFeedbackField(feedBack);
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			invlp.clickOnInvoiceBackIcon();
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
			String currentStock = String.valueOf(i);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "sales stock deduct into product");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
				throw e;
			}
			// click on back icon
			invBp.clickOnBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}
		
	

		//20-02-2026 Priyanka Z
		@Test(priority = 20)
		public void dineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForB2C_Customer() {
			
			// click to signin button
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			// click on table feature
			dbp.ClickTablefeature();
			// create general table
			String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
			String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
			String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
			String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
			String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
			tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
			// search and do validation
			tcp.clickTableSearchIcon();
			tcp.entertableNoIntoSearchField(tableNo);
			tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
			// click on back icon
			tcp.clickOnBackIcon();		
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			int unitprice = wutil.random();
			String randomChracter = wutil.randomString(2);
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
			// clicking on DiscountFeature
			dbp.clickDiscountFeature();
			// clicking on add icon in discountList Page
			dlp.clickonAddIcon();

			String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
			int salesQuantity = Integer.parseInt(qtyStr.trim());
			String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
			String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
			String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
			String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
			// creating discount with mandatory details
			dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
					promoCode);
			// clicking on search icon in discount lost page
			dlp.clickonSearchIcon();
			// entering created disocount in search bar on discountList Page
			dlp.enterDataIntoDiscountSearchField(discountName);
			// Validating created discount
			dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
			// clicking on back icon
			dlp.clickOnBackIcon();
			
			
			dbp.clickOnMenu();
			dbp.clickOnDineInFeature();
			tap.selectTableBasedOnTableNo(tableNo);
			db.clickOnProductSearchIcon();
			db.enterDataProductSearchiconField(productcode);
			// long press product
			db.longPressProduct(productname, 2000, BaseTest.platformType);

			// click on show advance option
			db.clickOnShowAdvanceOption();
			

			int i;
			for (i = 0; i <= 1; i++) {
				db.clickOnPlusIconToIncreaseProductInModifyScreen();
			}	
			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 4, 3);

			String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
			ibp.mapItemLeveltax(taxName);
			obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

			int discount = Integer.parseInt(discountRate);
			String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

			String percentage = parts[2].replace("%", "");

			int tax = Integer.parseInt(percentage);

			double invoiceAmnt = unitprice * i;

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
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			db.clickOnProductCheckoutIcon();
			db.clickOnChooseCustomerIconInModifyScreen();
			db.clickOnRuntimeCustomerAddBtn();
			String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
					customerName);
			obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
			tap.clickOnTableAvailabilityBackIcon();
			dbp.clickOnMenu();
			dbp.ClickOrderFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(customerName);
			olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
			olp.clickOnSFirstOrder();
			// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
			// fetch order number
			olp.invoiceHeaderValidation();
			olp.clickOnInvoiceicon();
			String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
			ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
			String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
			ibp.tapCustomKeyboardKey(keyboardButton);
			String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
			// click on next button
			ibp.clickOnNextButton();
			// click on starts (rating)
			obp.selectStars(4);
			// Enter data into feedback field
			String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
			obp.enterDataIntoFeedbackField(feedBack);
			// click o submit feedback
			obp.clickFeedbackSubmitBTN();
			// click on back icon
			olp.clickOnOrderBackIcon();
			// click on menu
			dbp.clickOnMenu();
			dbp.clickOnInvoiceFeature();
			olp.clickOnSearchicon();
			olp.enterDataIntoSearchbarField(InvNo);
			String expectedInvNo = invlp.fetchFirstInvoiceNumber();

			try {
				Assert.assertEquals(InvNo, expectedInvNo);
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
				throw e;
			}
			invlp.clickOnInvoiceBackIcon();
			wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
			String currentStock = String.valueOf(i);
			// stock validation
			try {
				Assert.assertEquals("-" + currentStock, stock);
				BaseTest.getLogger(POS_DineInTest.class)
						.info(CLASS_NAME + "-" + "sales stock deduct into product");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
				throw e;
			}
			// click on back icon
			invBp.clickOnBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}
		
		
		
		//20-02-2026 Priyanka Z
				@Test(priority = 21)
				public void dineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 4, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);		
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// fetch order number
					olp.invoiceHeaderValidation();
					olp.clickOnInvoiceicon();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
					String currentStock = String.valueOf(i);
					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;
					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
				//23-02-2026 Priyanka Z
				@Test(priority = 22)
				public void dineIn_OrderCreation_WithExistingTable_ForB2C_Customer() {
					String productname = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

					String productCode = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");		
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableNo = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2C-TableNo");
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button	
					String randomChracter = wutil.randomString(2);
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productCode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// fetch order number
					olp.invoiceHeaderValidation();
					olp.clickOnInvoiceicon();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					dbp.signoutJbApp();

				}


				
				
				
	

				//23-02-2026 Priyanka Z
				@Test(priority =23)
				public void dineIn_OrderCreation_WithExistingTable_ForB2B_Business() {
					String productname = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

					String productCode = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");		
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableNo = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2C-TableNo");
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button	
					String randomChracter = wutil.randomString(2);
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productCode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// fetch order number
					olp.invoiceHeaderValidation();
					olp.clickOnInvoiceicon();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					dbp.signoutJbApp();

				}


				//23-02-2026 Priyanka Z
				@Test(priority =24)
				public void dineIn_OrderCreation_ForPayment_WithExistingTable_ForB2C_Customer() {
					String productname = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

					String productCode = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");		
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu
							dbp.clickOnMenu();

							// click on inventory Adjustment
							dbp.ClickOnInventoryFeature();

							// select Adjustment type from the dropdown
							invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

							// search product
							invBp.clickOnProductSearchIcon();
							invBp.enterDataProductSearchiconField(productCode);

							// get product stock before purchase
							String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
							int sb = Integer.parseInt(stockBefore);

							// click on back icon
							invBp.clickOnBackIcon();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableNo = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2C-TableNo");
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button	
					String randomChracter = wutil.randomString(2);
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productCode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					int finalStock = sb + i;

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// fetch order number
					olp.invoiceHeaderValidation();
					olp.clickOnInvoiceicon();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();	
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productCode);

					// get product stock
					String stockAfter = invBp.fetchProductStock(BaseTest.platformType);

					String currentStock = String.valueOf(finalStock);
					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stockAfter);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}

					// click on back icon
					invBp.clickOnBackIcon();

					dbp.clickOnMenu();		
					dbp.signoutJbApp();

				}


				
				
				
	

				//23-02-2026 Priyanka Z
				@Test(priority =25)
				public void dineIn_OrderCreation_ForPayment_WithExistingTable_ForB2B_Business() {
					String productname = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

					String productCode = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");		
					// click to signin button
					sp.clickOnSignInBtn();
					
					// click on menu
					dbp.clickOnMenu();

					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();

					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productCode);

					// get product stock before purchase
					String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
					int sb = Integer.parseInt(stockBefore);

					// click on back icon
					invBp.clickOnBackIcon();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableNo = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "B2C-TableNo");
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button	
					String randomChracter = wutil.randomString(2);
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productCode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
					
					int finalStock = sb + i;

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// fetch order number
					olp.invoiceHeaderValidation();
					olp.clickOnInvoiceicon();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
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
					
					
					String currentStock = String.valueOf(finalStock);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}

					// click on back icon
					invBp.clickOnBackIcon();

					dbp.clickOnMenu();		
					dbp.signoutJbApp();

				}


	

				//23-02-2026 Priyanka Z
				@Test(priority =26)
				public void tableShift_FromNewTable_To_AnotherOccupiedTable() {
					String productname = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductName");

					String productCode = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "customer.json", "Reuse-ProductCode");		
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);				
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					
              // create general table2
					
					// create general table
					String tableType1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType1, tableNo1, sequenceNo1, maximumCapacity1, description1);				
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo1);
					tcp.tableValidationAfterCreateOrDelete(tableNo1, BaseTest.platformType, true);
					
					
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button	
					String randomChracter = wutil.randomString(2);
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productCode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);

					// click on back icon
				    olp.clickOnOrderBackIcon();
				    olp.clickOnOrderBackIcon();

					dbp.clickOnMenu();	
					dbp.clickOnDineInFeature();
					
					tap.shiftOneTableOrderIntoOther(tableNo, tableNo1, 2000);
					tap.clickOnProceedBtnOnTableShift();
					tap.clickOnTableAvailabilityBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo1);
					olp.clickOnOrderBackIcon();
					dbp.clickOnMenu();
					
					dbp.signoutJbApp();

				}



				//24-02-2026 Priyanka Z
				@Test(priority =27)
				public void tableShift_FromOccupiedTable_To_AnotherOccupiedTable() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// click on table feature
					dbp.ClickTablefeature();
					
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);				
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					
                     // create general table2
					String tableType1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType1, tableNo1, sequenceNo1, maximumCapacity1, description1);				
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo1);
					tcp.tableValidationAfterCreateOrDelete(tableNo1, BaseTest.platformType, true);
					
					
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button	
					//String randomChracter = wutil.randomString(2);
					//Order Creation for Table one
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// click on back icon
				    olp.clickOnOrderBackIcon();
				    olp.clickOnOrderBackIcon();
				    
				  //Order Creation for Table Two
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo1);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					int j;
					for (j = 0; j<= 1; j++) {
						db.addProductIntoCart(productname);
					}		
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo1= wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName1, MobileNo1, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName1);
					olp.verifyOrderStatus(companyName1, "Dine-In - "+tableNo1);
					olp.clickOnSFirstOrder();
					String OrdNo1 = obp.fetchOrderNumber(BaseTest.platformType);
					// click on back icon
				    olp.clickOnOrderBackIcon();
				    olp.clickOnOrderBackIcon();			    
					dbp.clickOnMenu();	
					dbp.clickOnDineInFeature();
					tap.shiftOneTableOrderIntoOther(tableNo, tableNo1, 2000);
					tap.clickOnProceedBtnOnTableShift();
					tap.clickOnTableAvailabilityBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					//Verifying table shifted or not
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo1);
					olp.clickOnOrderBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}


			
				//24-02-2026 Priyanka Z
				@Test(priority =28)
				public void verify_RightShiftButton_ToTraverseFrom_OneTableCatagory_ToAnotherTableCatagory() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);				
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();							
					// search and do validation				
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					int j;
					for (j = 0; j<= 1; j++) {
						tap.clickOnRightArrow();
					}						
					tap.selectTableBasedOnTableNo(tableNo);
                    db.clickOnBackIcon();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();
					
				
				}


				
				

				//24-02-2026 Priyanka Z
				@Test(priority =29)
				public void verify_LeftShiftButton_ToTraverseFrom_OneTableCatagory_ToAnotherTableCatagory() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);				
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();							
					// search and do validation				
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					int j;
					for (j = 0; j<= 1; j++) {
						tap.clickOnRightArrow();
					}	
					
					tap.clickOnLeftArrow();
					tap.selectTableBasedOnTableNo(tableNo);
                    db.clickOnBackIcon();
                    tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();
					
				
				}


				
				//24-02-2026 Priyanka Z
				@Test(priority = 30)
				public void dineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
					String rate = discountRate.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);

					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
																														// tota
					String actualInvoiceAmnt = finalInvoiceAmount.toString();

					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// fetch order number
					olp.invoiceHeaderValidation();
					olp.clickOnInvoiceicon();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
					String currentStock = String.valueOf(i);
					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;
					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				

				//24-02-2026 Priyanka Z
				@Test(priority = 31)
				public void dineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();				
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					// fetch order number
					olp.invoiceHeaderValidation();
					olp.clickOnInvoiceicon();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
					String currentStock = String.valueOf(i);
					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;
					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}	
	
	
	
				
				
				//24-02-2026 Priyanka Z
				@Test(priority = 32, enabled=false)
				public void orderCreationWith_InvoiceLevelPercentageDiscount_andTaxes_ForB2C_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

						String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
						ibp.mapInvoiceLeveltax(taxName);
						ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

						int discount = Integer.parseInt(discountRate);
						String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

						String percentage = parts[2].replace("%", "");

						int tax = Integer.parseInt(percentage);

						double invoiceAmnt = unitprice * i;

						// Step 1 → Discount amount
						BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
								.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
								.setScale(2, RoundingMode.DOWN); // truncate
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
						String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

						try {
							Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}

						ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnRuntimeCustomerAddBtn();
						String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
								customerName);
						obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(customerName);
						olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				
				
				

				//24-02-2026 Priyanka Z
				@Test(priority = 33,enabled=false)
				public void orderCreationWith_InvoiceLevelPercentageDiscount_andTaxes_ForB2B_Business() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

						String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
						ibp.mapInvoiceLeveltax(taxName);
						ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

						int discount = Integer.parseInt(discountRate);
						String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

						String percentage = parts[2].replace("%", "");

						int tax = Integer.parseInt(percentage);

						double invoiceAmnt = unitprice * i;

						// Step 1 → Discount amount
						BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
								.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
								.setScale(2, RoundingMode.DOWN); // truncate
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
						String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

						try {
							Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}

						ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						obp.clickOnBusinessCustomerSection();
						db.clickOnRuntimeCustomerAddBtn();		
						String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
						PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
								companyName);		
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(companyName);
						olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				
				
				//25-02-2026 Priyanka Z
				@Test(priority = 34,enabled=false)
				public void orderCreationWith_InvoiceLevelFixedAmountDiscount_andTaxes_ForB2C_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnRuntimeCustomerAddBtn();
						String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
								customerName);
						obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(customerName);
						olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				
				
				//25-02-2026 Priyanka Z
				@Test(priority = 35,enabled=false)
				public void orderCreationWith_InvoiceLevelFixedAmountDiscount_andTaxes_ForB2B_Business() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
						db.clickOnChooseCustomerIconInModifyScreen();
						obp.clickOnBusinessCustomerSection();
						db.clickOnRuntimeCustomerAddBtn();		
						String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
						PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
								companyName);		
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(companyName);
						olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				
	
				
				//25-02-2026 Priyanka Z
				@Test(priority = 36,enabled=false)
				public void orderCreationWith_InvoiceLevelRulesDiscount_andTaxes_ForB2C_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					
					String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
					String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelRulesDiscount(DiscountType, DiscountRule);
					String rate = DiscountRule.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnRuntimeCustomerAddBtn();
						String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
								customerName);
						obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(customerName);
						olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				//25-02-2026 Priyanka Z
				@Test(priority = 37,enabled=false)
				public void orderCreationWith_InvoiceLevelRulesDiscount_andTaxes_ForB2B_Business() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					
					String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
					String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelRulesDiscount(DiscountType, DiscountRule);
					String rate = DiscountRule.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						obp.clickOnBusinessCustomerSection();
						db.clickOnRuntimeCustomerAddBtn();		
						String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
						PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
								companyName);		
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(companyName);
						olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				
				
				//25-02-2026 Priyanka Z
				@Test(priority = 38)
				public void orderCreationWith_InvoiceLevePromocodeDiscount_andTaxes_ForB2C_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();
					String randomChracter = wutil.randomString(2);
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
					String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 3);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, FixedAmount, promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
					// String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath,
					// "SalesOrder", 5, 1);
		 
					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);
					int discount = Integer.parseInt(FixedAmount);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]
		 
					String percentage = parts[2].replace("%", "");
		 
					int tax = Integer.parseInt(percentage);
		 
					double invoiceAmnt = unitprice * i;
		 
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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		 
					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnRuntimeCustomerAddBtn();
						String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
								customerName);
						obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(customerName);
						olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				//25-02-2026 Priyanka Z
				@Test(priority = 39)
				public void orderCreationWith_InvoiceLevePromocodeDiscount_andTaxes_ForB2B_Business() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();
					String randomChracter = wutil.randomString(2);
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
					String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 3);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, FixedAmount, promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
					// String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath,
					// "SalesOrder", 5, 1);
		 
					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);
					int discount = Integer.parseInt(FixedAmount);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]
		 
					String percentage = parts[2].replace("%", "");
		 
					int tax = Integer.parseInt(percentage);
		 
					double invoiceAmnt = unitprice * i;
		 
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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		 
					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						obp.clickOnBusinessCustomerSection();
						db.clickOnRuntimeCustomerAddBtn();		
						String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
						String MobileNo = wutil.generateRandomMobileNumber();
						obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(companyName);
						olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				
				//25-02-2026 Priyanka Z
				@Test(priority = 40,enabled=false)
				public void orderCreationWith_InvoiceLevelPercentageDiscount_andTaxes_ForWithout_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 1);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 3).trim();

						String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
						ibp.mapInvoiceLeveltax(taxName);
						ibp.mapInvoiceLevelDiscount(discountRule, discountRate);

						int discount = Integer.parseInt(discountRate);
						String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

						String percentage = parts[2].replace("%", "");

						int tax = Integer.parseInt(percentage);

						double invoiceAmnt = unitprice * i;

						// Step 1 → Discount amount
						BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
								.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
								.setScale(2, RoundingMode.DOWN); // truncate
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
						String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

						try {
							Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}

						ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnCustomerSkipBtn();
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp(); 				
				}			
				
				//26-02-2026 Priyanka Z
				@Test(priority = 41,enabled=false)
				public void orderCreationWith_InvoiceLevelFixedAmountDiscount_andTaxes_ForWithout_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 0);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 12, 1).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnCustomerSkipBtn();
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				//26-02-2026 Priyanka Z
				@Test(priority = 42,enabled=false)
				public void orderCreationWith_InvoiceLevelRulesDiscount_andTaxes_ForWithout_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					
					String DiscountType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 1);
					String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 6, 0);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelRulesDiscount(DiscountType, DiscountRule);
					String rate = DiscountRule.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnCustomerSkipBtn();
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				//26-02-2026 Priyanka Z
				@Test(priority = 43)
				public void orderCreationWith_InvoiceLevePromocodeDiscount_andTaxes_ForWithout_Customer() {
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();
					String randomChracter = wutil.randomString(2);
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 1) + randomChracter;
					String FixedAmount = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 3);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, FixedAmount, promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
				

					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}	
					
					int invoiceAmnt1 = unitprice * i;
					String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

					// fetch product price and do validation
					String purchaseinvoicePrice1 = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 4, 1);
					// String DiscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath,
					// "SalesOrder", 5, 1);
		 
					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 2);
					ibp.mapInvoiceLeveltax(taxName);
					ibp.mapInvoiceLevelPromocodeDiscount(discountRule, promoCode);
					int discount = Integer.parseInt(FixedAmount);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]
		 
					String percentage = parts[2].replace("%", "");
		 
					int tax = Integer.parseInt(percentage);
		 
					double invoiceAmnt = unitprice * i;
		 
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
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		 
					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					ibp.tapCustomKeyboardKey("enter");
						db.clickOnChooseCustomerIconInModifyScreen();
						db.clickOnCustomerSkipBtn();
						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.ClickOrderFeature();
						olp.clickOnSFirstOrder();
						// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						// fetch order number
						olp.invoiceHeaderValidation();
						olp.clickOnInvoiceicon();
						String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
						ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
						String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
						ibp.tapCustomKeyboardKey(keyboardButton);
						String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
						// click on next button
						ibp.clickOnNextButton();
						// click on starts (rating)
						obp.selectStars(4);
						// Enter data into feedback field
						String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
						obp.enterDataIntoFeedbackField(feedBack);
						// click o submit feedback
						obp.clickFeedbackSubmitBTN();
						// click on back icon
						olp.clickOnOrderBackIcon();
						// click on menu
						dbp.clickOnMenu();
						dbp.clickOnInvoiceFeature();
						olp.clickOnSearchicon();
						olp.enterDataIntoSearchbarField(InvNo);
						String expectedInvNo = invlp.fetchFirstInvoiceNumber();

						try {
							Assert.assertEquals(InvNo, expectedInvNo);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
							throw e;
						}
						invlp.clickOnInvoiceBackIcon();
						//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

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
						String currentStock = String.valueOf(i);
						// stock validation
						try {
							Assert.assertEquals("-" + currentStock, stock);
							BaseTest.getLogger(POS_DineInTest.class)
									.info(CLASS_NAME + "-" + "sales stock deduct into product");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
							throw e;
						}
						// click on back icon
						invBp.clickOnBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();

				}
				
				
				
				//26-02-2026 Priyanka Z
				@Test(priority = 44)
				public void edit_DineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
					String actualInvoiceAmnt = finalInvoiceAmount.toString();
					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				//26-02-2026 Priyanka Z
				@Test(priority = 45)
				public void edit_DineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
					String actualInvoiceAmnt = finalInvoiceAmount.toString();
					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					//wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				//27-02-2026 Priyanka Z
				@Test(priority = 46)
				public void edit_DineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
				
				
				//27-02-2026 Priyanka Z
				@Test(priority = 47)
				public void edit_DineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				//27-02-2026 Priyanka Z
				@Test(priority = 48)
				public void edit_DineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
					String rate = discountRate.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);

					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
																														// tota
					String actualInvoiceAmnt = finalInvoiceAmount.toString();

					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
					
				//27-02-2026 Priyanka Z
				@Test(priority = 49)
				public void edit_DineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
					String rate = discountRate.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);

					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
																														// tota
					String actualInvoiceAmnt = finalInvoiceAmount.toString();

					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

	}
				
				//27-02-2026 Priyanka Z
				@Test(priority = 50)
				public void edit_DineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();					
				}
				
				
				//27-02-2026 Priyanka Z
				@Test(priority = 51)
				public void edit_DineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();					
				}
				

					

				//27-02-2026 Priyanka Z
				@Test(priority = 52)
				public void edit_DineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
					String actualInvoiceAmnt = finalInvoiceAmount.toString();
					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
				   db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
	
				//03-03-2026 Priyanka Z
				@Test(priority = 53)
				public void recall_DineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
					String actualInvoiceAmnt = finalInvoiceAmount.toString();
					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);					
					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				//03-03-2026 Priyanka Z
				@Test(priority = 54)
				public void recall_DineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
					String actualInvoiceAmnt = finalInvoiceAmount.toString();
					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
                    String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
     				ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				

				//03-03-2026 Priyanka Z
				@Test(priority = 55)
				public void recall_DineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
                 String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
     				ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);  

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
				
				
				//03-03-2026 Priyanka Z
				@Test(priority = 56)
				public void recall_DineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
     				ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
				//03-03-2026 Priyanka Z
				@Test(priority = 57)
				public void recall_DineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
					String rate = discountRate.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);

					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
																														// tota
					String actualInvoiceAmnt = finalInvoiceAmount.toString();

					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
     				ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);


					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
					
				//03-03-2026 Priyanka Z
				@Test(priority = 58)
				public void recall_DineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
					String rate = discountRate.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);

					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
																														// tota
					String actualInvoiceAmnt = finalInvoiceAmount.toString();

					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
     				ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);


					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

	}
				
				
				
				//03-03-2026 Priyanka Z
				@Test(priority = 59)
				public void recall_DineIn_OrderCreation_WithItemLevel_PercentageDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
					String actualInvoiceAmnt = finalInvoiceAmount.toString();
					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSFirstOrder();
                    String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
     				ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					db.clickOnCustomerSkipBtn();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
			//4-03-2026 Priyanka Z
				@Test(priority = 60)
				public void edit_DineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					db.clickOnCustomerSkipBtn();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
				//4-03-2026 Priyanka Z
				@Test(priority = 61)
				public void recall_DineIn_OrderCreation_WithItemLevel_FixedAmountDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 2, 5).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 4);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					
					olp.clickOnSFirstOrder();
					 String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						
						olp.clickOnOrderBackIcon();
						olp.clickOnOrderBackIcon();
						dbp.clickOnOrder();
						obp.clickOnSortingandActionOption();
						obp.clickOnRecallOrderBtn();
						obp.clickOnOrderSearchIcon();
						obp.enterDataIntoOrderSearchBarField(OrdNo);
						obp.clickOnSearchedOrder(OrdNo);
	     				ibp.clickOnProductSearchIcon();
						ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					db.clickOnCustomerSkipBtn();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

				}
				
				
				
				//04-03-2026 Priyanka Z
				@Test(priority = 62)
				public void edit_DineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
					String rate = discountRate.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);

					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
																														// tota
					String actualInvoiceAmnt = finalInvoiceAmount.toString();

					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					db.clickOnCustomerSkipBtn();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

	}
				
				
				
				//04-03-2026 Priyanka Z
				@Test(priority = 63)
				public void recall_DineIn_OrderCreation_WithItemLevel_RulesDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 6).trim();

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					ibp.selectItemLevelRuleDiscount(discountRule, discountRate);
					String rate = discountRate.split(" ")[0].replace("%", "");
					int discount = Integer.parseInt(rate);

					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

					// Step 1 → Discount amount
					BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
							.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100)))
							.setScale(2, RoundingMode.DOWN); // truncate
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
																														// tota
					String actualInvoiceAmnt = finalInvoiceAmount.toString();

					// apply header validation and click on Apply
					ibp.applyHeaderValidation(BaseTest.platformType);
					ibp.clickOnApplyicon();

					// fetch product price and do validation
					String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);

					try {
						Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}

					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					
					olp.clickOnSFirstOrder();
                    String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnOrderBackIcon();
					olp.clickOnOrderBackIcon();
					dbp.clickOnOrder();
					obp.clickOnSortingandActionOption();
					obp.clickOnRecallOrderBtn();
					obp.clickOnOrderSearchIcon();
					obp.enterDataIntoOrderSearchBarField(OrdNo);
					obp.clickOnSearchedOrder(OrdNo);
     				ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);


					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					db.clickOnCustomerSkipBtn();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();

	}
				
				
			
				//04-03-2026 Priyanka Z
				@Test(priority = 64)
				public void edit_DineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 4, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSFirstOrder();
					// String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					
					olp.clickOnMoreOptions();
		             olp.clickOnEditOrder();
					ibp.clickOnProductSearchIcon();
					ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					db.clickOnCustomerSkipBtn();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();					
				}
				

				//04-03-2026 Priyanka Z
				@Test(priority = 65)
				public void recall_DineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForWithout_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 4, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnCustomerSkipBtn();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSFirstOrder();
					 String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						
						olp.clickOnOrderBackIcon();
						olp.clickOnOrderBackIcon();
						dbp.clickOnOrder();
						obp.clickOnSortingandActionOption();
						obp.clickOnRecallOrderBtn();
						obp.clickOnOrderSearchIcon();
						obp.enterDataIntoOrderSearchBarField(OrdNo);
						obp.clickOnSearchedOrder(OrdNo);
	     				ibp.clickOnProductSearchIcon();
						ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					db.clickOnCustomerSkipBtn();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();					
				}
				
				
				//04-03-2026 Priyanka Z
				@Test(priority = 66)
				public void recall_DineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForB2C_Customer() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 4, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					db.clickOnRuntimeCustomerAddBtn();
					String customerName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-CustomerForDineIn",
							customerName);
					obp.createRuntimeCustomerwithMandatoryDetails(customerName, MobileNo, BaseTest.platformType);
					
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(customerName);
					olp.verifyOrderStatus(customerName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					 String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						
						olp.clickOnOrderBackIcon();
						olp.clickOnOrderBackIcon();
						dbp.clickOnOrder();
						obp.clickOnSortingandActionOption();
						obp.clickOnRecallOrderBtn();
						obp.clickOnOrderSearchIcon();
						obp.enterDataIntoOrderSearchBarField(OrdNo);
						obp.clickOnSearchedOrder(OrdNo);
	     				ibp.clickOnProductSearchIcon();
						ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();					
				}
				
				
				
				//04-03-2026 Priyanka Z
				@Test(priority = 67)
				public void recall_DineIn_OrderCreation_WithItemLevel_PromocodeDiscount_AndTaxes_ForB2B_Business() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();		
					// click on menu button
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					// clicking on DiscountFeature
					dbp.clickDiscountFeature();
					// clicking on add icon in discountList Page
					dlp.clickonAddIcon();

					String qtyStr = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 5, 0);
					int salesQuantity = Integer.parseInt(qtyStr.trim());
					String ruleType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 0);
					String discountName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 1) + randomChracter;
					String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 1, 2);
					String promoCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Discount", 2, 4) + randomChracter;
					// creating discount with mandatory details
					dcp.createItemLevel_DisocuntWithPromoCode_FixedAmount(ruleType, discountName, discountRate, salesQuantity,
							promoCode);
					// clicking on search icon in discount lost page
					dlp.clickonSearchIcon();
					// entering created disocount in search bar on discountList Page
					dlp.enterDataIntoDiscountSearchField(discountName);
					// Validating created discount
					dlp.validateCreatedDiscountWithNameInListPage(discountName, BaseTest.platformType);
					// clicking on back icon
					dlp.clickOnBackIcon();
					
					
					dbp.clickOnMenu();
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					// long press product
					db.longPressProduct(productname, 2000, BaseTest.platformType);

					// click on show advance option
					db.clickOnShowAdvanceOption();
					

					int i;
					for (i = 0; i <= 1; i++) {
						db.clickOnPlusIconToIncreaseProductInModifyScreen();
					}	
					String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 3, 3);

					String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 1, 0);
					ibp.mapItemLeveltax(taxName);
					obp.mapItemLevelPromocodeDiscount(discountRule, promoCode);

					int discount = Integer.parseInt(discountRate);
					String[] parts = taxName.split(" "); // ["CGST", "@", "6%"]

					String percentage = parts[2].replace("%", "");

					int tax = Integer.parseInt(percentage);

					double invoiceAmnt = unitprice * i;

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
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);		
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2B-BusinessForDineIN",
							companyName);	
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					 String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
						
						olp.clickOnOrderBackIcon();
						olp.clickOnOrderBackIcon();
						dbp.clickOnOrder();
						obp.clickOnSortingandActionOption();
						obp.clickOnRecallOrderBtn();
						obp.clickOnOrderSearchIcon();
						obp.enterDataIntoOrderSearchBarField(OrdNo);
						obp.clickOnSearchedOrder(OrdNo);
	     				ibp.clickOnProductSearchIcon();
						ibp.enterDataIntoSearchbarField(productcode);

					int j;
					for (j = 0; j < 1; j++) {
						obp.addProductIntoCart(productname, BaseTest.platformType);
					}

					obp.clickOnProductCheckoutIcon();
					db.clickOnPaymentIconInCheckoutScreen();
					String paymentMode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 1);
					ibp.selectPaymentMode(paymentMode, BaseTest.platformType);
					String keyboardButton = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 2);
					ibp.tapCustomKeyboardKey(keyboardButton);
					String InvNo = invcp.fetchInvoiceNumber(BaseTest.platformType);
					// click on next button
					ibp.clickOnNextButton();
					// click on starts (rating)
					obp.selectStars(4);
					// Enter data into feedback field
					String feedBack = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Dine-In", 1, 0);
					obp.enterDataIntoFeedbackField(feedBack);
					// click o submit feedback
					obp.clickFeedbackSubmitBTN();
					// click on back icon
					olp.clickOnOrderBackIcon();
					// click on menu
					dbp.clickOnMenu();
					dbp.clickOnInvoiceFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(InvNo);
					String expectedInvNo = invlp.fetchFirstInvoiceNumber();

					try {
						Assert.assertEquals(InvNo, expectedInvNo);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
						throw e;
					}
					invlp.clickOnInvoiceBackIcon();
					wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

					dbp.clickOnMenu();		
					// click on inventory Adjustment
					dbp.ClickOnInventoryFeature();
					// select Adjustment type from the dropdown
					invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
					// search product
					invBp.clickOnProductSearchIcon();
					invBp.enterDataProductSearchiconField(productcode);
					// get product stock
					
					// stock validation
					String stock = invBp.fetchProductStock(BaseTest.platformType);

					int stck = j + i;
					String currentStock = String.valueOf(stck);

					// stock validation
					try {
						Assert.assertEquals("-" + currentStock, stock);
						BaseTest.getLogger(POS_DineInTest.class)
								.info(CLASS_NAME + "-" + "sales stock deduct into product");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
						throw e;

					}
					// click on back icon
					invBp.clickOnBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();					
				}
				
				
		
				
				
				
				//05-03-2026 Priyanka Z
				@Test(priority = 68)
				public void searchBar_VerificationIn_DineInOrders_ListPage() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-TableNo",
							tableNo);
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();	
					
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnOrderBackIcon();
				
					dbp.clickOnMenu();		
					dbp.signoutJbApp();

				}
				
				
				
				
				

				//05-03-2026 Priyanka Z
				@Test(priority = 69)
				public void verify_ClearCart_InDineInBillingPage() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-TableNo",
							tableNo);
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();	
					
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
									
						// clicking on clear btn
						obp.clickonClearBtn();
						// clicking on clear cart btn
						obp.clickonClearCartBtn();
						// clicking on back buton
						tap.clickOnTableAvailabilityBackIcon();
						// clicking on menu
						dbp.clickOnMenu();
						// singing out form App
						dbp.signoutJbApp();

				}
				
				
				
				//05-03-2026 Priyanka Z
				@Test(priority = 70)
				public void verify_SortingFunctionality_ByName() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-TableNo",
							tableNo);
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();	
				
					dbp.clickOnMenu();
					
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);

						// verify sorting functionality
						obp.validateSortingCategoryRecordA_zORZ_A();

						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();
					}
				
				

				//05-03-2026 Priyanka Z
				@Test(priority = 71)
				public void verify_SortingFunctionality_ByPrice() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-TableNo",
							tableNo);
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();	
				
					dbp.clickOnMenu();
					
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);

						// verify sorting functionality
					obp.validateAmountSortingLowToHigh();

						tap.clickOnTableAvailabilityBackIcon();
						dbp.clickOnMenu();
						dbp.signoutJbApp();
					}
				
				
				//05-03-2026 Priyanka Z
				@Test(priority = 72)
				public void verify_ProductSearchBar_InDineInOrderPage() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-TableNo",
							tableNo);
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();	
					
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					db.validateProductAfterSearch(productname, BaseTest.platformType, true);
					obp.clickOnOrderBackIcon();
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.signoutJbApp();
				}
				

				
				

				//06-03-2026 Priyanka Z
				@Test(priority = 73)
				public void verify_DeletingOrder() {
					
					// click to signin button
					sp.clickOnSignInBtn();
					// click on menu button
					dbp.clickOnMenu();
					// click on table feature
					dbp.ClickTablefeature();
					// create general table
					String tableType = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 2, 1);
					String tableNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 2) + wutil.random();
					PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "customer.json", "B2C-TableNo",
							tableNo);
					String sequenceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 3);
					String maximumCapacity = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 4);
					String description = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 1, 5);
					tcp.createNewtableWithAllDetails(tableType, tableNo, sequenceNo, maximumCapacity, description);
					// search and do validation
					tcp.clickTableSearchIcon();
					tcp.entertableNoIntoSearchField(tableNo);
					tcp.tableValidationAfterCreateOrDelete(tableNo, BaseTest.platformType, true);
					// click on back icon
					tcp.clickOnBackIcon();	
					
					dbp.clickOnMenu();
					dbp.clickOnProductFeature(BaseTest.platformType);
					int unitprice = wutil.random();
					String randomChracter = wutil.randomString(2);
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
					dbp.clickOnDineInFeature();
					tap.selectTableBasedOnTableNo(tableNo);
					db.clickOnProductSearchIcon();
					db.enterDataProductSearchiconField(productcode);
					int i;
					for (i = 0; i <= 1; i++) {
						db.addProductIntoCart(productname);
					}		
					db.clickOnProductCheckoutIcon();
					db.clickOnChooseCustomerIconInModifyScreen();
					obp.clickOnBusinessCustomerSection();
					db.clickOnRuntimeCustomerAddBtn();		
					String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
					String MobileNo = wutil.generateRandomMobileNumber();
					obp.createRuntimeB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);			
					tap.clickOnTableAvailabilityBackIcon();
					dbp.clickOnMenu();
					dbp.ClickOrderFeature();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(companyName);
					olp.verifyOrderStatus(companyName, "Dine-In - "+tableNo);
					olp.clickOnSFirstOrder();
					// fetch order number
					String OrdNo = obp.fetchOrderNumber(BaseTest.platformType);
					olp.clickOnOrderBackIcon();
					olp.clickOnSearchicon();
					olp.clickOnSearchicon();
					olp.clearSearchBar();
					olp.enterDataIntoSearchbarField(OrdNo);
					String Remark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesOrder", 23, 0);
					olp.deleteOrder(OrdNo, Remark, BaseTest.platformType);
					olp.clickOnSearchicon();
					olp.clickOnSearchicon();
					olp.enterDataIntoSearchbarField(OrdNo);
					olp.orderValidationAfterDelete(OrdNo, BaseTest.platformType, false);
					olp.clickOnOrderBackIcon();				
					dbp.clickOnMenu();		
					dbp.signoutJbApp();

				}
				
				
				
				
				

				
				
				
				
	@AfterMethod(alwaysRun = true)
	public void after() {
	
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state = ((AndroidDriver) DriverManager.getMobileDriver())
				.queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_DineInTest.class).info("App state after force-stop: " + state);		
	}
	

}
