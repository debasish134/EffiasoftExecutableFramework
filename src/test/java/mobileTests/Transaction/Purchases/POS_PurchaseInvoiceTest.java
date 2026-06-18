package mobileTests.Transaction.Purchases;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductPreviewPage;
import mobilePages.Master.Suppliers.SupplierListPage;
import mobilePages.Master.Suppliers.SupplierProductsPage;
import mobilePages.Master.Suppliers.SuppliersCreationPage;
import mobilePages.Master.VariantMaster.OptionNameCreationPage;
import mobilePages.Master.VariantMaster.OptionValueCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import mobilePages.Transaction.Purchases.PurchaseInvoicePage;
import mobilePages.Transaction.Purchases.PurchaseListPage;
import mobileTests.Transaction.VerifyPurchaseInvoiceCreationTest;
import mobileTests.Transaction.VerifyPurchaseInvoiceEditAndStockvalidationTest;
import reusableComponents.BaseTest;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_PurchaseInvoiceTest extends BaseTest {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	SupplierListPage slp;
	SuppliersCreationPage scp;
	SupplierProductsPage spp;
	PurchaseListPage plp;
	PurchaseInvoicePage pip;
	PurchaseBillingPage pb;
	ProductCreationPage pcp;
	ProductListPage pls;
	PurchaseCompletedPage purcp;
	InventoryAdjustmentBillingScreen invBp;
	OptionNameCreationPage oncp;
	OptionValueCreationPage ovcp;
	ProductPreviewPage ppr;

	@BeforeMethod
	public void before() {
		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		// androidDriver.activateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));
		DashboardPage.startAppUsingAdb(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		pcp = new ProductCreationPage();
		pls = new ProductListPage();
		slp = new SupplierListPage();
		scp = new SuppliersCreationPage();
		spp = new SupplierProductsPage();
		plp = new PurchaseListPage();
		pip = new PurchaseInvoicePage();
		pb = new PurchaseBillingPage();
		purcp = new PurchaseCompletedPage();
		invBp = new InventoryAdjustmentBillingScreen();
		oncp = new OptionNameCreationPage();
		ovcp = new OptionValueCreationPage();
		ppr = new ProductPreviewPage();

	}

	// Created by Vivek on 9/12/25
	@Test(priority = 0)
	public void createPurchaseInvoiceWithNewSupplierAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productCode", productcode);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "productName", productname);
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "product.json", "unitPrice", UnitPrice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		PropertyFileUtility.writeDataToJson(IpathConstant.excelFIleFolder, "supplier.json", "supplierName",
				SupplierName);
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 10/12/25
	@Test(priority = 1)
	public void createPurchaseInvoiceWithNewGSTSupplierAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier with all details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		String SupplierEmail = wutil.generateRandomEmail();
		String SupplierArea = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 4);
		String SupplierPincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 5);
		String SupplierDoorNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 6);
		String SupplierSTNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 7);
		String SupplierAddress = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 8);
		String SupplierGSTIN = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 9);
		String SupplierVAT = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 10);

		scp.createSupplierWithAllData(SupplierName, SupplierphoneNo, SupplierEmail, "Telangana", "Hyderabad",
				SupplierPincode, SupplierArea, SupplierSTNAme, SupplierDoorNo, SupplierAddress, "2", "100", SupplierVAT,
				SupplierGSTIN, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 6);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = sb + i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 10/12/25
	@Test(priority = 2)
	public void createPurchaseInvoiceWithPastInvoiceAndReceivingDateAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		pip.InvoiceDateHeaderValidation();
		pip.clickOnInvoiceDateIcon();
		String voucherDate = "05 October 2025";
		pip.selectDateByClickingBackIocn(voucherDate);
		pip.clickOnCalendarOkIocn();

		pip.ReceivingDateHeaderValidation();
		pip.clickOnReceivingDateIcon();
		pip.selectDateByClickingBackIocn(voucherDate);
		pip.clickOnCalendarOkIocn();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 6);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = sb + i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);

		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 10/12/25
	@Test(priority = 3)
	public void createPurchaseInvoiceWithItemLevelPercentageDiscountAndExistingTaxAndCompletePaymentAndStockValidation() {

		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		// long press product
		pb.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		pb.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;

		for (j = 0; j <= 1; j++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int finalStock = sb + j;
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 2);
		pb.mapItemLeveltax(taxName);
		pb.selectItemLevelDiscountForPercentage(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["VAT", "@", "10%"]

		String percentage = parts[2].replace("%", "");
		int tax = Integer.parseInt(percentage);

		double invoiceAmnt = unitprice * j;

		// Step 1 → Discount amount
		BigDecimal discountValue = BigDecimal.valueOf(invoiceAmnt)
				.multiply(BigDecimal.valueOf(discount).divide(BigDecimal.valueOf(100))).setScale(2, RoundingMode.DOWN); // truncate

		// Step 2 → Amount after discount
		BigDecimal amountAfterDiscount = BigDecimal.valueOf(invoiceAmnt).subtract(discountValue).setScale(2,
				RoundingMode.DOWN); // truncate

		// Step 3 → Tax amount
		BigDecimal taxValue = amountAfterDiscount.multiply(BigDecimal.valueOf(tax).divide(BigDecimal.valueOf(100)))
				.setScale(2, RoundingMode.DOWN); // truncate

		// Step 4 → Final total
		BigDecimal finalInvoiceAmount = amountAfterDiscount.add(taxValue).setScale(2, RoundingMode.DOWN); // truncate

		String actualInvoiceAmnt = finalInvoiceAmount.toString();

		// apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();
		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);

		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 10/12/25
	@Test(priority = 4)
	public void createPurchaseInvoiceWithItemLevelFixedAmountDiscountAndExistingTaxAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		// long press product
		pb.longPressProduct(productname, 2000, BaseTest.platformType);

		// click on show advance option
		pb.clickOnShowAdvanceOption();

		// increase quantity And click on Apply
		int j;
		for (j = 0; j <= 1; j++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int finalStock = sb + j;
		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 2);
		pb.mapItemLeveltax(taxName);
		pb.selectItemLevelDiscountForFixedAmount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["VAT", "@", "10%"]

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
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);

		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 15/12/25
	@Test(priority = 5)
	public void createPurchaseInvoiceWithInvoiceLevelPercentageDiscountAndExistingTaxAndCompletePaymentAndStockValidation() {

		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		int finalStock = sb + j;

		// Add product into checkout screen
		pb.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 2);
		pb.mapInvoiceLeveltax(taxName);
		pb.mapInvoiceLevelDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["VAT", "@", "10%"]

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
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePriceinModify(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout button in modify screen
		pb.clickOnProceedButton();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);

		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 16/12/25
	@Test(priority = 6)
	public void createPurchaseInvoiceWithInvoiceLevelFixedDiscountAndExistingTaxAndCompletePaymentAndStockValidation() {

		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		int finalStock = sb + j;

		// Add product into checkout screen
		pb.clickOnProductCheckoutIcon();

		String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 2, 1);
		String discountRate = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 3).trim();

		String taxName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1, 2);
		pb.mapInvoiceLeveltax(taxName);
		pb.mapInvoiceLevelFixedDiscount(discountRule, discountRate);

		int discount = Integer.parseInt(discountRate);
		String[] parts = taxName.split(" "); // ["VAT", "@", "10%"]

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
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePriceinModify(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout button in modify screen
		pb.clickOnProceedButton();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);

		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 17/12/25
	@Test(priority = 7)
	public void createPurchaseInvoiceWithQuickProdCreationAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on product add icon
		pb.clickOnProductAddButton();

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.purchaseProductCreationWithMandatoryDetails(productname, productcode, unitprice, purchasePriceCatalog);

		pcp.clickOnQuickAddProdSaveIcon();

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}
		int k = j + 1;
		String purchaseQuantity = String.valueOf(k);
		int invoiceAmnt1 = unitprice * k;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 17/12/25
	@Test(priority = 8)
	public void createPurchaseInvoiceWithQuickProdCreationWithSamePriceCatalogAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on product add icon
		pb.clickOnProductAddButton();

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.purchaseProductCreationWithMandatoryDetails(productname, productcode, unitprice, purchasePriceCatalog);
		pcp.clickOnQuickAddProdSaveIcon();

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}
		int k = j + 1;
		String purchaseQuantity = String.valueOf(k);
		int invoiceAmnt1 = unitprice * k;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 17/12/25
	@Test(priority = 9)
	public void createPurchaseInvoiceWithProdCreationWithZeroAmountAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = 0;
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Sales Price";
		String SalesPriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				SalesPriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}

		String purchaseQuantity = String.valueOf(j);
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 17/12/25
	@Test(priority = 10)
	public void createDueInvoiceWithNewSupplierAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = sb + i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// Purchase Invoice Back Button
		pip.clickOnBackBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 17/12/25
	@Test(priority = 11)
	public void createDueInvoiceWithNewGSTSupplierAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier with all details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		String SupplierEmail = wutil.generateRandomEmail();
		String SupplierArea = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 4);
		String SupplierPincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 5);
		String SupplierDoorNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 6);
		String SupplierSTNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 7);
		String SupplierAddress = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 8);
		String SupplierGSTIN = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 9);
		String SupplierVAT = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 10);

		scp.createSupplierWithAllData(SupplierName, SupplierphoneNo, SupplierEmail, "Telangana", "Hyderabad",
				SupplierPincode, SupplierArea, SupplierSTNAme, SupplierDoorNo, SupplierAddress, "2", "100", SupplierVAT,
				SupplierGSTIN, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = sb + i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// Purchase Invoice Back Button
		pip.clickOnBackBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 22/12/25
	@Test(priority = 12)
	public void createDueInvoiceWithExistingSupplierAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = sb + i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// Purchase Invoice Back Button
		pip.clickOnBackBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 22/12/25
	@Test(priority = 13)
	public void createDueInvoicewWithQuickProdCreationAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on product add icon
		pb.clickOnProductAddButton();

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.purchaseProductCreationWithMandatoryDetails(productname, productcode, unitprice, purchasePriceCatalog);

		pcp.clickOnQuickAddProdSaveIcon();

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}
		int k = j + 1;
		String purchaseQuantity = String.valueOf(k);
		int invoiceAmnt1 = unitprice * k;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// Purchase Invoice Back Button
		pip.clickOnBackBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 22/12/25 & Modified on 31/12/25
	@Test(priority = 14)
	public void createHoldInvoiceWithNewSupplierForBuyProd() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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
			Assert.assertEquals(stock, "0");
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 23/12/25
	@Test(priority = 15)
	public void createDueInvoiceWithSupplierAndDueSettlementWithAdvPayment() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		slp.selectSupplierClick(SupplierName, BaseTest.platformType);
		scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
		scp.advancePaidPaymentForSupplier();
		scp.clickOnAdvPaidPreviewBackIcon();
		slp.clickOnSupplierPreviewBackIcon();
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}
		String purchaseQuantity = String.valueOf(j);
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// Purchase Invoice Back Button
		pip.clickOnBackBTN();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		dbp.clickOnMenu();
		dbp.signoutJbApp();

		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);

		slp.enterDataIntoSupplierSearchBarField(SupplierName);

		slp.selectSupplierClick(SupplierName, BaseTest.platformType);

		scp.clickOnAdvancePayButton();

		scp.clickOnAdvancePaymentRadioButton();

		scp.clickOnOkButton();

		// Fetching Advance Paid No
		String advancePaidNo = scp.fetchAdvancePaidNo();
		scp.clickOnAdvPaidSearchIcon();
		scp.enterDataIntoAdvPaySearchBarField(advancePaidNo);
		scp.clickOnSearchedAdvancePaidRecord(advancePaidNo);

		scp.clickOnDueSettlementButton();
		scp.clickOnYesButton();
		scp.clickOnAlertOkButton();
		slp.clickOnSupplierBackIcon();
		slp.clickOnSupplierBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	// Created by Vivek on 23/12/25
	@Test(priority = 16)
	public void createDueInvoiceWithSupplierAndDueSettlementBySupplierDuePayment() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		slp.selectSupplierClick(SupplierName, BaseTest.platformType);
		scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
		scp.advancePaidPaymentForSupplier();
		scp.clickOnAdvPaidPreviewBackIcon();
		slp.clickOnSupplierPreviewBackIcon();
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		int j;
		for (j = 0; j < 3; j++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);

		}
		String purchaseQuantity = String.valueOf(j);
		int invoiceAmnt1 = unitprice * j;
		String actualInvoiceAmnt1 = String.valueOf(invoiceAmnt1);

		// fetch product price and do validation
		String purchaseinvoicePrice1 = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(actualInvoiceAmnt1, purchaseinvoicePrice1);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and Sales invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// Purchase Invoice Back Button
		pip.clickOnBackBTN();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);

		slp.enterDataIntoSupplierSearchBarField(SupplierName);

		slp.selectSupplierClick(SupplierName, BaseTest.platformType);

		scp.clickOnAdvancePayButton();

		scp.clickOnDuePaymentRadioButton();

		scp.clickOnOkButton();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		slp.clickOnSupplierBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	// Created by Vivek on 23/12/25
	@Test(priority = 17)
	public void createHoldInvoiceWithNewGSTSupplier() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier with all details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		String SupplierEmail = wutil.generateRandomEmail();
		String SupplierArea = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 4);
		String SupplierPincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 5);
		String SupplierDoorNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 6);
		String SupplierSTNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 7);
		String SupplierAddress = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 8);
		String SupplierGSTIN = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 9);
		String SupplierVAT = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 10);

		scp.createSupplierWithAllData(SupplierName, SupplierphoneNo, SupplierEmail, "Telangana", "Hyderabad",
				SupplierPincode, SupplierArea, SupplierSTNAme, SupplierDoorNo, SupplierAddress, "2", "100", SupplierVAT,
				SupplierGSTIN, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 24/12/25
	@Test(priority = 18)
	public void recallDueInvoiceAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = sb + i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 29/12/25
	@Test(priority = 19)
	public void recallHoldInvoiceAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu
		dbp.clickOnMenu();

		// click on inventory Adjustment
		dbp.ClickOnInventoryFeature();

		// select Adjustment type from the dropdown
		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");

		// search product
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		// get product stock before purchase
		String stockBefore = invBp.fetchProductStock(BaseTest.platformType);
		int sb = Integer.parseInt(stockBefore);

		// click on back icon
		invBp.clickOnBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;

		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = sb + i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// fetch purchase invoice No from Purchase List Page
		String purNo = plp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
		String stockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String currentStock = String.valueOf(finalStock);

		// stock validation
		try {
			Assert.assertEquals(currentStock, stockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 29/12/25
	@Test(priority = 20)
	public void createPurchaseInvoiceWithBuyProductsAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 29/12/25
	@Test(priority = 21)
	public void createPurchaseInvoiceWithBatchProductsAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Batch Numbers", unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);

		int i;
		for (i = 0; i <= 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add batch icon
		pb.clickOnAddbatchicon();

		// BatchNo Header validation And Enterbatch No
		pb.batchNoHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoBatchNoField("b1");

		// Lotsize Header validation and Enter lot size into text field
		pb.lotSizeHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoLotSizeField(purchaseQuantity);

		// click on save icon with validation
		pb.clickOnSaveIconToAddStockToBatch(BaseTest.platformType);

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 30/12/25
	@Test(priority = 22)
	public void createPurchaseInvoiceWithSerialProductsAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Serial Numbers",
				unitprice, purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);

		int i;
		for (i = 0; i < 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add Serial icon
		pb.clickOnAddSeraialIcon();

		// Serial No header validation and Enter data into serial No field
		pb.serialNoHeaderHeaderValidation();
		pb.enterDataIntoSerialNoField(purchaseQuantity);

		// click on save icon with validation
		// pb.SaveBtnHeaderValidation();
		pb.clickOnSaveForAddStockToBatchSerial();

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 30/12/25
	@Test(priority = 23)
	public void createPurchaseInvoiceWithRawMaterialProductsAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createRawMaterialProductWithPurchasePrice(productname, productcode, unitprice, "Raw Materials",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 30/12/25
	@Test(priority = 24)
	public void createPurchaseInvoiceWithFractionalProductsAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createFractionalProductWithPurchasePrice(productname, productcode, unitprice, "Kilograms",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 30/12/25
	@Test(priority = 25, enabled = false)
	public void createPurchaseInvoiceWithVariantProductsAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String optionvalue = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 2)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		oncp.createoptionName(optionName);
		oncp.clickOnOptionNameSearchIcon();
		oncp.enterDataIntoOptionNameSearchField(optionName);
		oncp.selectSearchedOptionName(optionName, BaseTest.platformType);

		ovcp.createoptionValue(optionName, optionvalue);

		ovcp.clickOnOptionValueSearchIcon();
		ovcp.enterDataIntoOptionvalueSearchField(optionvalue);
		ovcp.selectOptionValue(optionvalue, BaseTest.platformType);

		ovcp.clickOnOptionValueBackIcon();
		oncp.clickOnOptionNameBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// create a metric produc and map option value
		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter1 = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter1.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createVariantProductWithPurchasePrice(productname, productcode, unitprice, "Metric Products",
				purchasePriceCatalog);

		pcp.clickOnBackIconInProductPreview();
		pls.searchProduct(productname);
		pls.clickOnSearchedProduct(productname);
		ppr.clickEditicon();

		pcp.addVariantsToMetricProductAndMapPurchasesPrice(optionName, optionvalue, purchasePriceCatalog, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		pls.searchProduct(productname);

		pls.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i < 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		pb.clickOnVariantOkButton();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 01/01/26
	@Test(priority = 26)
	public void createHoldInvoiceForBatchProductsAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Batch Numbers", unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);

		int i;
		for (i = 0; i <= 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add batch icon
		pb.clickOnAddbatchicon();

		// BatchNo Header validation And Enterbatch No
		pb.batchNoHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoBatchNoField("b1");

		// Lotsize Header validation and Enter lot size into text field
		pb.lotSizeHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoLotSizeField(purchaseQuantity);

		// click on save icon with validation
		pb.clickOnSaveIconToAddStockToBatch(BaseTest.platformType);

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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
			Assert.assertEquals(stock, "0");
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	// Created by Vivek on 01/01/26
	@Test(priority = 27)
	public void createHoldInvoiceForSerialProductsAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Serial Numbers",
				unitprice, purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);

		int i;
		for (i = 0; i < 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add Serial icon
		pb.clickOnAddSeraialIcon();

		// Serial No header validation and Enter data into serial No field
		pb.serialNoHeaderHeaderValidation();
		pb.enterDataIntoSerialNoField(purchaseQuantity);

		// click on save icon with validation
		// pb.SaveBtnHeaderValidation();
		pb.clickOnSaveForAddStockToBatchSerial();

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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
			Assert.assertEquals(stock, "0");
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 01/01/26
	@Test(priority = 28)
	public void createHoldInvoiceForRawMaterialProductsAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createRawMaterialProductWithPurchasePrice(productname, productcode, unitprice, "Raw Materials",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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
			Assert.assertEquals(stock, "0");
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 06/01/26
	@Test(priority = 29)
	public void createHoldInvoiceForFractionalProductsAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createFractionalProductWithPurchasePrice(productname, productcode, unitprice, "Kilograms",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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
			Assert.assertEquals(stock, "0");
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 06/01/26
	@Test(priority = 30, enabled = false)
	public void createHoldInvoiceForVariantProductsAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String optionvalue = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 2)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		oncp.createoptionName(optionName);
		oncp.clickOnOptionNameSearchIcon();
		oncp.enterDataIntoOptionNameSearchField(optionName);
		oncp.selectSearchedOptionName(optionName, BaseTest.platformType);

		ovcp.createoptionValue(optionName, optionvalue);

		ovcp.clickOnOptionValueSearchIcon();
		ovcp.enterDataIntoOptionvalueSearchField(optionvalue);
		ovcp.selectOptionValue(optionvalue, BaseTest.platformType);

		ovcp.clickOnOptionValueBackIcon();
		oncp.clickOnOptionNameBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// create a metric produc and map option value
		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter1 = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter1.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createVariantProductWithPurchasePrice(productname, productcode, unitprice, "Metric Products",
				purchasePriceCatalog);

		pcp.clickOnBackIconInProductPreview();
		pls.searchProduct(productname);
		pls.clickOnSearchedProduct(productname);
		ppr.clickEditicon();

		pcp.addVariantsToMetricProductAndMapPurchasesPrice(optionName, optionvalue, purchasePriceCatalog, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		pls.searchProduct(productname);

		pls.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i < 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		pb.clickOnVariantOkButton();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		// click on Hold
		pb.clickOnHoldIcon();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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
			Assert.assertEquals(stock, "0");
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 06/01/26
	@Test(priority = 31)
	public void recallDueInvoiceForBuyProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Fetch purchase invoice price again
		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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

		// Get the updated product stock after recall and product addition
		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String updatedCurrentStock = String.valueOf(updatedStock);

		// Validate that the stock after adding the recalled product is as expected
		try {
			Assert.assertEquals(updatedCurrentStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 07/01/26
	@Test(priority = 32)
	public void recallDueInvoiceFoBatchProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Batch Numbers", unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add batch icon
		pb.clickOnAddbatchicon();

		// BatchNo Header validation And Enterbatch No
		pb.batchNoHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoBatchNoField("b1");

		// Lotsize Header validation and Enter lot size into text field
		pb.lotSizeHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoLotSizeField(purchaseQuantity);

		// click on save icon with validation
		pb.clickOnSaveIconToAddStockToBatch(BaseTest.platformType);

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		pb.addProductIntoCart(productname, BaseTest.platformType);

		// Updating the Qunatity
		pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Apply header validation
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// Click Add batch icon again
		pb.clickOnAddbatchicon();

		// Batch header validation & enter batch no
		pb.batchNoHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoBatchNoField("b2"); // New batch for recalled qty

		// Lot size validation & entry
		pb.lotSizeHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoSecondBatchLotSizeField("1");

		// Save batch
		pb.clickOnSaveIconToAddStockToBatch(BaseTest.platformType);

		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated batch product price matches invoice price");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Updated batch product price mismatch", e);
			throw e;
		}

		pb.clickOnProductCheckoutIcon();
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");
		purcp.clickFeedbackSubmitBTN();

		pip.clickOnCancelBTN();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// Inventory validation
		dbp.clickOnMenu();
		dbp.ClickOnInventoryFeature();

		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String expectedStock = String.valueOf(updatedStock);

		try {
			Assert.assertEquals(expectedStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Batch stock updated correctly after recall");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Batch stock mismatch after recall", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 07/01/26
	@Test(priority = 33)
	public void recallDueInvoiceFoSerialProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Serial Numbers",
				unitprice, purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);
		int i;
		for (i = 0; i < 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add Serial icon
		pb.clickOnAddSeraialIcon();

		// Serial No header validation and Enter data into serial No field
		pb.serialNoHeaderHeaderValidation();
		pb.enterDataIntoSerialNoField(purchaseQuantity);

		// click on save icon with validation
		// pb.SaveBtnHeaderValidation();
		pb.clickOnSaveForAddStockToBatchSerial();

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		pb.addProductIntoCart(productname, BaseTest.platformType);

		// Updating the Qunatity
		pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Apply header validation
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// Click Add serail icon again
		pb.clickOnAddSeraialIcon();

		// Serial No header validation and Enter data into serial No field
		pb.serialNoHeaderHeaderValidation();
		pb.enterDataIntoSerialNoField(purchaseQuantity + 1);

		// click on save icon with validation
		pb.clickOnSaveForAddStockToBatchSerial();

		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated batch product price matches invoice price");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Updated batch product price mismatch", e);
			throw e;
		}

		pb.clickOnProductCheckoutIcon();
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");
		purcp.clickFeedbackSubmitBTN();

		pip.clickOnCancelBTN();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// Inventory validation
		dbp.clickOnMenu();
		dbp.ClickOnInventoryFeature();

		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String expectedStock = String.valueOf(updatedStock);

		try {
			Assert.assertEquals(expectedStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Batch stock updated correctly after recall");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Batch stock mismatch after recall", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 07/01/26
	@Test(priority = 34)
	public void recallDueInvoiceForRawMaterialProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createRawMaterialProductWithPurchasePrice(productname, productcode, unitprice, "Raw Materials",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Fetch purchase invoice price again
		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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

		// Get the updated product stock after recall and product addition
		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String updatedCurrentStock = String.valueOf(updatedStock);

		// Validate that the stock after adding the recalled product is as expected
		try {
			Assert.assertEquals(updatedCurrentStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 08/01/26
	@Test(priority = 35)
	public void recallDueInvoiceForFractionalProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createFractionalProductWithPurchasePrice(productname, productcode, unitprice, "Kilograms",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Fetch purchase invoice price again
		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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

		// Get the updated product stock after recall and product addition
		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String updatedCurrentStock = String.valueOf(updatedStock);

		// Validate that the stock after adding the recalled product is as expected
		try {
			Assert.assertEquals(updatedCurrentStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 08/01/26
	@Test(priority = 36, enabled = false)
	public void recallDueInvoiceForVariantProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String optionvalue = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 2)
				+ wutil.randomString(2);
		// mandatory field validatio in option name
		oncp.createoptionName(optionName);
		oncp.clickOnOptionNameSearchIcon();
		oncp.enterDataIntoOptionNameSearchField(optionName);
		oncp.selectSearchedOptionName(optionName, BaseTest.platformType);

		ovcp.createoptionValue(optionName, optionvalue);

		ovcp.clickOnOptionValueSearchIcon();
		ovcp.enterDataIntoOptionvalueSearchField(optionvalue);
		ovcp.selectOptionValue(optionvalue, BaseTest.platformType);

		ovcp.clickOnOptionValueBackIcon();
		oncp.clickOnOptionNameBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// create a metric produc and map option value
		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter1 = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter1.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createVariantProductWithPurchasePrice(productname, productcode, unitprice, "Metric Products",
				purchasePriceCatalog);

		pcp.clickOnBackIconInProductPreview();
		pls.searchProduct(productname);
		pls.clickOnSearchedProduct(productname);
		ppr.clickEditicon();

		pcp.addVariantsToMetricProductAndMapPurchasesPrice(optionName, optionvalue, purchasePriceCatalog, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		pls.searchProduct(productname);

		pls.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i < 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int initialQty = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on Sorting And Action Icon
		pb.clickOnSortingAndActionIcon();

		pb.clickOnRecallIcon();
		pb.clickOnRecallSearchIcon();
		pb.enterDataIntoRecallSearchbarField(purNo);
		pb.clickOnSearchedRecallPurchase();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		int updatedQty = initialQty + 1;

		// Price validation after recall
		int updatedTotalPrice = unitprice * updatedQty;
		String expectedUpdatedPrice = String.valueOf(updatedTotalPrice);
		String actualUpdatedInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(expectedUpdatedPrice, actualUpdatedInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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

		// Fetch stock after recall update
		String actualStockAfterRecall = invBp.fetchProductStock(BaseTest.platformType);
		String expectedStockAfterRecall = String.valueOf(updatedQty);

		// Validate that the stock after adding qunatity
		try {
			Assert.assertEquals(actualStockAfterRecall, expectedStockAfterRecall);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 08/01/26
	@Test(priority = 37)
	public void editDueInvoiceForBuyProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.clickOnSearchIcon();
		plp.enterDataIntoSearchbarField(purNo);
		plp.clickOnSearchPurchaseInvoice(purNo);
		plp.clickOnEditicon();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Fetch purchase invoice price again
		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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

		// Get the updated product stock after recall and product addition
		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String updatedCurrentStock = String.valueOf(updatedStock);

		// Validate that the stock after adding the recalled product is as expected
		try {
			Assert.assertEquals(updatedCurrentStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 08/01/26
	@Test(priority = 38)
	public void editDueInvoiceForBatchProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Batch Numbers", unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add batch icon
		pb.clickOnAddbatchicon();

		// BatchNo Header validation And Enterbatch No
		pb.batchNoHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoBatchNoField("b1");

		// Lotsize Header validation and Enter lot size into text field
		pb.lotSizeHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoLotSizeField(purchaseQuantity);

		// click on save icon with validation
		pb.clickOnSaveIconToAddStockToBatch(BaseTest.platformType);

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.clickOnSearchIcon();
		plp.enterDataIntoSearchbarField(purNo);
		plp.clickOnSearchPurchaseInvoice(purNo);
		plp.clickOnEditicon();

		pb.addProductIntoCart(productname, BaseTest.platformType);

		// Updating the Qunatity
		pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Apply header validation
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// Click Add batch icon again
		pb.clickOnAddbatchicon();

		// Batch header validation & enter batch no
		pb.batchNoHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoBatchNoField("b2"); // New batch for recalled qty

		// Lot size validation & entry
		pb.lotSizeHeaderHeaderValidation(BaseTest.platformType);
		pb.enterDataIntoSecondBatchLotSizeField("1");

		// Save batch
		pb.clickOnSaveIconToAddStockToBatch(BaseTest.platformType);

		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated batch product price matches invoice price");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Updated batch product price mismatch", e);
			throw e;
		}

		pb.clickOnProductCheckoutIcon();
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");
		purcp.clickFeedbackSubmitBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// Inventory validation
		dbp.clickOnMenu();
		dbp.ClickOnInventoryFeature();

		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String expectedStock = String.valueOf(updatedStock);

		try {
			Assert.assertEquals(expectedStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Batch stock updated correctly after recall");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Batch stock mismatch after recall", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 08/01/26
	@Test(priority = 39)
	public void editDueInvoiceForSerialProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithMandatoryDataWithPurchasePrice(productname, productcode, "Serial Numbers",
				unitprice, purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		pb.addProductIntoCart(productname, BaseTest.platformType);
		int i;
		for (i = 0; i < 1; i++) {
			pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// Apply header validation and click on Apply
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// click on Add Serial icon
		pb.clickOnAddSeraialIcon();

		// Serial No header validation and Enter data into serial No field
		pb.serialNoHeaderHeaderValidation();
		pb.enterDataIntoSerialNoField(purchaseQuantity);

		// click on save icon with validation
		// pb.SaveBtnHeaderValidation();
		pb.clickOnSaveForAddStockToBatchSerial();

		// wutil.hideKeyboard(DriverManager.getMobileDriver());
		// DriverManager.getMobileDriver().navigate().back();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.clickOnSearchIcon();
		plp.enterDataIntoSearchbarField(purNo);
		plp.clickOnSearchPurchaseInvoice(purNo);
		plp.clickOnEditicon();

		pb.addProductIntoCart(productname, BaseTest.platformType);

		// Updating the Qunatity
		pb.clickOnPlusIconToIncreaseProductInModifyScreen();
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Apply header validation
		pb.applyHeaderValidation(BaseTest.platformType);
		pb.clickOnApplyicon();

		// Click Add serial icon again
		pb.clickOnAddSeraialIcon();

		// Serial No header validation and Enter data into serial No field
		pb.serialNoHeaderHeaderValidation();
		pb.enterDataIntoSerialNoField(purchaseQuantity + 1);

		// click on save icon with validation
		pb.clickOnSaveForAddStockToBatchSerial();

		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated batch product price matches invoice price");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Updated batch product price mismatch", e);
			throw e;
		}

		pb.clickOnProductCheckoutIcon();
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");
		purcp.clickFeedbackSubmitBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));

		// Inventory validation
		dbp.clickOnMenu();
		dbp.ClickOnInventoryFeature();

		invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
		invBp.clickOnProductSearchIcon();
		invBp.enterDataProductSearchiconField(productcode);

		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String expectedStock = String.valueOf(updatedStock);

		try {
			Assert.assertEquals(expectedStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Batch stock updated correctly after recall");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Batch stock mismatch after recall", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 09/01/26
	@Test(priority = 40)
	public void editDueInvoiceForRawMaterialProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createRawMaterialProductWithPurchasePrice(productname, productcode, unitprice, "Raw Materials",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.clickOnSearchIcon();
		plp.enterDataIntoSearchbarField(purNo);
		plp.clickOnSearchPurchaseInvoice(purNo);
		plp.clickOnEditicon();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Fetch purchase invoice price again
		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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

		// Get the updated product stock after recall and product addition
		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String updatedCurrentStock = String.valueOf(updatedStock);

		// Validate that the stock after adding the recalled product is as expected
		try {
			Assert.assertEquals(updatedCurrentStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 09/01/26
	@Test(priority = 41)
	public void editDueInvoiceForFractionalProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createFractionalProductWithPurchasePrice(productname, productcode, unitprice, "Kilograms",
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.clickOnSearchIcon();
		plp.enterDataIntoSearchbarField(purNo);
		plp.clickOnSearchPurchaseInvoice(purNo);
		plp.clickOnEditicon();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		i++;

		// Final stock after adding the product again
		int updatedStock = i;
		// Updated price calculation based on the new quantity
		int updatedProductFinalPrice = unitprice * i;
		String updatedProductPrice = String.valueOf(updatedProductFinalPrice);
		String updatedPurchaseQuantity = String.valueOf(i);

		// Fetch purchase invoice price again
		String updatedPurchaseInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(updatedProductPrice, updatedPurchaseInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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

		// Get the updated product stock after recall and product addition
		String updatedStockAfter = invBp.fetchProductStock(BaseTest.platformType);
		String updatedCurrentStock = String.valueOf(updatedStock);

		// Validate that the stock after adding the recalled product is as expected
		try {
			Assert.assertEquals(updatedCurrentStock, updatedStockAfter);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 09/01/26
	@Test(priority = 42, enabled = false)
	public void editDueInvoiceForVariantProductsAndStockValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickvariantMasterfeature();

		String optionName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 1)
				+ wutil.randomString(2);
		String optionvalue = eutil.fetchExcelData(IpathConstant.excelFIlepath, "variantMaster", 1, 2)
				+ wutil.randomString(2);
		// mandatory field validation in option name
		oncp.createoptionName(optionName);
		oncp.clickOnOptionNameSearchIcon();
		oncp.enterDataIntoOptionNameSearchField(optionName);
		oncp.selectSearchedOptionName(optionName, BaseTest.platformType);

		ovcp.createoptionValue(optionName, optionvalue);

		ovcp.clickOnOptionValueSearchIcon();
		ovcp.enterDataIntoOptionvalueSearchField(optionvalue);
		ovcp.selectOptionValue(optionvalue, BaseTest.platformType);

		ovcp.clickOnOptionValueBackIcon();
		oncp.clickOnOptionNameBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// create a metric produc and map option value
		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter1 = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter1.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.createVariantProductWithPurchasePrice(productname, productcode, unitprice, "Metric Products",
				purchasePriceCatalog);

		pcp.clickOnBackIconInProductPreview();
		pls.searchProduct(productname);
		pls.clickOnSearchedProduct(productname);
		ppr.clickEditicon();

		pcp.addVariantsToMetricProductAndMapPurchasesPrice(optionName, optionvalue, purchasePriceCatalog, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// plp.clickSearchIcon();
		pls.searchProduct(productname);

		pls.productValidationAfterDelete(productname, BaseTest.platformType, true);
		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		// String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i < 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int initialQty = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		pb.clickOnVariantOkButton();

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// create due invoice
		pb.selectPaymentMode("On Account", BaseTest.platformType);

		pb.clickOnViewInvoiceButton();

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.clickOnSearchIcon();
		plp.enterDataIntoSearchbarField(purNo);
		plp.clickOnSearchPurchaseInvoice(purNo);
		plp.clickOnEditicon();

		// Updating the Qunatity
		pb.addProductIntoCart(productname, BaseTest.platformType);
		int updatedQty = initialQty + 1;

		pb.clickOnVariantOkButton();

		// Price validation after recall
		int updatedTotalPrice = unitprice * updatedQty;
		String expectedUpdatedPrice = String.valueOf(updatedTotalPrice);
		String actualUpdatedInvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		// Validate product price with the updated invoice price
		try {
			Assert.assertEquals(expectedUpdatedPrice, actualUpdatedInvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Updated product price and purchase invoice price match");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Updated product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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

		// Fetch stock after recall update
		String actualStockAfterRecall = invBp.fetchProductStock(BaseTest.platformType);
		String expectedStockAfterRecall = String.valueOf(updatedQty);

		// Validate that the stock after adding qunatity
		try {
			Assert.assertEquals(actualStockAfterRecall, expectedStockAfterRecall);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "Stock successfully updated after recall purchase");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismatch after recall purchase", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 09/01/26
	@Test(priority = 43)
	public void clearCartFunctionalityTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int finalStock = i;
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		pb.clickOnClearCartBtn();
		pb.clickOnClearCartBtnAfterClear();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 12/01/26
	@Test(priority = 44)
	public void sortingFunctionality_ByAmount() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.validateAmountSortingLowToHigh();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 12/01/26
	@Test(priority = 45)
	public void sortingFunctionality_ByDate() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.validateDateSortingOldToNew();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 12/01/26
	@Test(priority = 46)
	public void verify_ProductSearchBarFunctionality() {
		// click to signin button
		sp.clickOnSignInBtn();

		String productcode = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productCode");
		String productname = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "productName");
		String up = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "product.json", "unitPrice");
		int unitprice = Integer.parseInt(up);
		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productcode);

		pb.validateProductrSearchResult(productname);

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 12/01/26
	@Test(priority = 47)
	public void sortingFunctionality_ByPrice_InBillingScreen() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		pb.validatePriceSortingLowToHigh();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 12/01/26
	@Test(priority = 48)
	public void sortingFunctionality_ByName_InBillingScreen() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String InvoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, InvoiceNo);

		pb.validateSortingProductRecordA_zORZ_A();

		// Click on back button in Products Screen
		pb.clickOnBackIcon();

		// Click on back button in supplier Selection Screen
		pip.clickOnBackBTN();

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 17/02/26
	@Test(priority = 49)
	public void deletePurchaseInvoiceAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		String supplierName = PropertyFileUtility
				.readDataFromJson(IpathConstant.excelFIleFolder + File.separator + "supplier.json", "supplierName");

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(supplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productname);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		plp.clickOnSearchIcon();
		plp.enterDataIntoSearchbarField(purNo);

		// Delete Remarks
		String deleteRemark = eutil.fetchExcelData(IpathConstant.excelFIlepath, "SalesInvoice", 1, 5);

		// delete Purchase
		plp.deletePurchaseInvoice(purNo, deleteRemark, BaseTest.platformType);

		// Click on back button in Purchases List Screen
		plp.clickOnPurchaseInvoiceBackIcon();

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

		String currentStock = String.valueOf(i - i);

		// stock validation
		try {
			Assert.assertEquals(currentStock, purchaseQuantity);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock deduct into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Vivek on 17/02/26
	@Test(priority = 50)
	public void createPurchaseInvoiceWithSupplierProdMappingAndCompletePaymentAndStockValidation() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		dbp.clickOnProductFeature(BaseTest.platformType);

		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String UnitPrice = String.valueOf(unitprice);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		// String PriceCatalog = "Standard Purchase Price";
		String purchasePriceCatalog = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 3, 9);
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,
				purchasePriceCatalog);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		pls.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();

		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)
				+ wutil.randomString(3);
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo, BaseTest.platformType);

		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		slp.selectSupplierClick(SupplierName, BaseTest.platformType);
		scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);

		try {
			slp.clickSupplierProducts();
			BaseTest.getLogger(SupplierListPage.class)
					.info(CLASS_NAME + "-" + "Suppliers Products Button Clicked Sucessfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to Click Supplier Products Button", e);
			throw new RuntimeException("Failed to click Supplier Products Button", e);
		}

		// click on add button in supplier products
		try {
			spp.clickOnAddProducts();
			BaseTest.getLogger(SupplierProductsPage.class)
					.info(CLASS_NAME + "-" + "Supplier Add Products Button Clicked Sucessfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to Click Supplier Add Products Button", e);
			throw new RuntimeException("Failed to click Supplier Add Products Button", e);
		}

		// click on products dropdown
		try {
			spp.clickOnproductDropdown();
			BaseTest.getLogger(SupplierProductsPage.class)
					.info(CLASS_NAME + "-" + "Products dropdown Clicked Sucessfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to Click Products dropdown", e);
			throw new RuntimeException("Failed to click Products dropdown", e);
		}

		// enter product data
		try {
			spp.enterProductName(productname);
			BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Product Name Entered Sucessfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to Enter Product Name", e);
			throw new RuntimeException("Failed to Enter Product Name", e);
		}

		// select the searched product
		spp.clickOnSearchedproduct(productname, BaseTest.platformType);
		// click on save button
		try {
			spp.clickOnSaveButton();
			BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Save Button Clicked Sucessfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to Click Save Button", e);
			throw new RuntimeException("Failed to Click Save Button", e);
		}

		try {
			spp.clickOnBackButton();
			BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Back Button Clicked Sucessfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to Click Back Button", e);
			throw new RuntimeException("Failed to Click Back Button", e);
		}

		// click on supplier details back button
		slp.clickOnSupplierPreviewBackIcon();

		// click on back icon
		slp.clickOnSupplierBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		// click on add icon from Purchase list screen
		plp.clickOnPurchaseAddIcon();

		// select supplier and click on proceed icon
		String invoiceNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 5);
		pip.selectSupplierClickOnProceed(SupplierName, invoiceNo);

		// click on search icon
		pb.clickOnProductSearchIcon();

		// Add product into cart
		pb.enterDataProductSearchiconField(productname);
		int i;
		for (i = 0; i <= 1; i++) {
			pb.addProductIntoCart(productname, BaseTest.platformType);
		}
		int productFinalprice = unitprice * i;
		String productPrice = String.valueOf(productFinalprice);
		String purchaseQuantity = String.valueOf(i);

		// fetch product price and do validation
		String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platformType);

		try {
			Assert.assertEquals(productPrice, purchaseinvoicePrice);
			BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class)
					.info(CLASS_NAME + "-" + "Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and purchase invoice price mismatch", e);
			throw e;
		}

		// click on checkout
		pb.clickOnProductCheckoutIcon();

		// click on checkout button in modify screen
		pb.clickOnProductCheckoutIconInModifyScreen();

		// Complete the payment
		pb.selectPaymentMode("Cash", BaseTest.platformType);
		pb.tapCustomKeyboardKey("enter");

		// fetch purchase invoice No
		String purNo = purcp.fetchPurchaseInvoiceNumber(BaseTest.platformType);

		purcp.clickNextPurchaseBTN();

		purcp.selectStars(2);
		purcp.enterDataIntoFeedbackField("Good Supplier interaction");

		purcp.clickFeedbackSubmitBTN();

		// pip.clickOnErrorPopupOkBTN();
		pip.clickOnCancelBTN();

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
			Assert.assertEquals(purchaseQuantity, stock);
			BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class)
					.info(CLASS_NAME + "-" + "purchase stock added into product");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Stock mismathced", e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}

	// Created by Debasish on 06/03/2026
	@Test(priority = 50)
	public void verifyPurchaseFilterFunctionalityTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Purchase feature and click on that
		dbp.ClickPurchasefeature();

		String completedPurchaseInvoiceStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 1,
				6);
		String newPurchaseInvoiceStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 2, 6);
		String holdPurchaseInvoiceStatus = eutil.fetchExcelData(IpathConstant.excelFIlepath, "PurchaseInvoice", 3, 6);

		// validate CompletedPurchaseInvoiceStatus
		plp.validatePurchaseInvoiceFilter(completedPurchaseInvoiceStatus);

		// validate newPurchaseInvoiceStatus
		plp.validatePurchaseInvoiceFilter(newPurchaseInvoiceStatus);

		// validate holdPurchaseInvoiceStatus
		plp.validatePurchaseInvoiceFilter(holdPurchaseInvoiceStatus);
		
		//click on back icon
		plp.clickOnPurchaseInvoiceBackIcon();
		
		//click on menu
		dbp.clickOnMenu();
		
		//signout from JB
		dbp.signoutJbApp();

	}

	@AfterMethod(alwaysRun = true)
	public void after() {

		// AndroidDriver androidDriver = (AndroidDriver)
		// DriverManager.getMobileDriver();
		// androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage",
		// IpathConstant.propertyFIlepath));
		/*
		 * DashboardPage.forceStopApp(putil.getPropertyFileData("udid",
		 * IpathConstant.propertyFIlepath),
		 * putil.getPropertyFileData("androidApppackage",
		 * IpathConstant.propertyFIlepath)); ApplicationState state = ((AndroidDriver)
		 * DriverManager.getMobileDriver())
		 * .queryAppState(putil.getPropertyFileData("androidApppackage",
		 * IpathConstant.propertyFIlepath));
		 * BaseTest.getLogger(POS_PurchaseInvoiceTest.class).
		 * info("App state after force-stop: " + state);
		 */

	}

}
