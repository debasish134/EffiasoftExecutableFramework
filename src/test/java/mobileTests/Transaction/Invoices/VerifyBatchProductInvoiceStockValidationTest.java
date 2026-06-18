package mobileTests.Transaction.Invoices;

import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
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

public class VerifyBatchProductInvoiceStockValidationTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	ProductCreationPage pcp;
	ProductListPage pls;
	InventoryAdjustmentBillingScreen invBp;
	InvoiceBillingPage ibp;
	InvoiceCompletedPage invcp;
	InvoiceListPage invlp;
	ProductCategoriesListPage pclp;
	ProductCategoryCreationPage pccp;

	@BeforeMethod
	public void before() {
	AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

      putil = new PropertyFileUtility();
	  androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		pcp = new ProductCreationPage();
		pls = new ProductListPage();
		invBp = new InventoryAdjustmentBillingScreen();
		ibp = new InvoiceBillingPage();
		invcp = new InvoiceCompletedPage();
		invlp = new InvoiceListPage();
		pclp = new ProductCategoriesListPage();

		pccp = new ProductCategoryCreationPage();
	srutil.startRecording();
	}
	
	
	@Parameters({"platformType"})	
	@Test
	public void validateBatchProductInvoiceAndStockValidation(String platformType) throws Exception {
		if(platformType.equalsIgnoreCase("android")) {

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
		//String PriceCatalog = "Standard Purchase Price";
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithSalesPrice(productname, productcode,"Default", "Batch Numbers", unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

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
		invBp.addProductIntoCart(productname,BaseTest.platformType);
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
	    //invBp.SaveBtnHeaderValidation();
		invBp.clickOnSaveIconToAddStockToBatch();
		invBp.clickOnReturnButtonOnKeypad();
		// click on proceed
		invBp.clickOnProductCheckoutIcon();

		// stock in hand validation
		String expectedStock = invBp.fetchSOHNumber();

		try {
			AssertJUnit.assertEquals(actualAddedStock, expectedStock);
			BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
					.info(className + "-" + "Added stock and stock in hand matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Added stock and stock in hand mismatch",e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		// close the popup
		invBp.clickPopupcancelBtn();
		
		//manualSync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
	
		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();		

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		ibp.addProductIntoCart(productname, BaseTest.platformType);
		
		//click on show advance option
		ibp.clickOnShowAdvanceOption();
		
		//increase quantity And click on Apply
		int j;
		for(j=0;j<1;j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		
		int invoiceAmnt = unitprice*j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		String invoiceQunatity = String.valueOf(j);
		
		//apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();
		
		//Enter data into selected quantity field
		ibp.enterDataIntoSelectedQuantityField(invoiceQunatity);
		invBp.clickOnReturnButtonOnKeypad();

		
		//save header validation and click on save icon
		//ibp.SaveBtnHeaderValidation();
		ibp.clickOnSaveIconToAddStockToBatch();
		
		//fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
				
				try {
					AssertJUnit.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
					BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class).info(className+"-"+"Product price and Sales invoice price matching");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className+"-"+"product price and Sales invoice price mismatch",e);
					throw e;
				}
				// Add product into checkout screen
				ibp.clickOnProductCheckoutIcon();
				// click on checkout icon in modify screen
				ibp.clickOnProductCheckoutIconInModifyScreen();
				// search customer
				// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
				// 4);
				String Customername=wutil.genearteRandomFirstname();
				String Customermobile=wutil.generateRandomMobileNumber();
				ibp.clickonRuntimeCustomerAddBtn();
				ibp.addNewRandomCustomer(Customername, Customermobile, BaseTest.platformType);
				//String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
				//ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
				//ibp.clickOnSearchedCustomer(customerMobileNo);

				// Complete the payment
				ibp.selectPaymentMode("Cash", BaseTest.platformType);
				// ibp.clickOnPaymentEnterIconWithTap();
				//ibp.tapCustomKeyboardKey("enter");
				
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
				
				//click on inventory Adjustment
				dbp.ClickOnInventoryFeature();
				
				//select Adjustment type from the dropdown
				invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
				
				//search product 
				invBp.clickOnProductSearchIcon();
				invBp.enterDataProductSearchiconField(productcode);
				
				//get product stock 
				String stock = invBp.fetchProductStock(BaseTest.platformType);
				
				int stck = i-j;
				String currentStock = String.valueOf(stck);
				
				//stock validation
				try {
					AssertJUnit.assertEquals(currentStock, stock);
					BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class).info(className+"-"+"sales stock deduct into product");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className+"-"+"Stock mismathced",e);
					throw e;								
				}
				
				//click on back icon
				invBp.clickOnBackIcon();
				
				//click on menu
				dbp.clickOnMenu();
						
				//signoutJB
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
		//String PriceCatalog = "Standard Purchase Price";
		// String text="Batch Numbers","Serial Numbers";
		pcp.batchProductCreationWithSalesPrice(productname, productcode,"Default", "Batch Numbers", unitprice);

		// click on backicon in product preview screen
		//pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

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
		invBp.addProductIntoCart(productname,BaseTest.platformType);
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
	    //invBp.SaveBtnHeaderValidation();
		invBp.clickOnSaveIconToAddStockToBatch();
		invBp.clickOnReturnButtonOnKeypad();
		// click on proceed
		invBp.clickOnProductCheckoutIcon();

		// stock in hand validation
		String expectedStock = invBp.fetchSOHNumber();

		try {
			AssertJUnit.assertEquals(actualAddedStock, expectedStock);
			BaseTest.getLogger(VerifyBatchProductInvoiceStockValidationTest.class)
					.info(className + "-" + "Added stock and stock in hand matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Added stock and stock in hand mismatch",e);
			throw e;
		}

		// click on back icon
		invBp.clickOnBackIcon();

		// close the popup
		invBp.clickPopupcancelBtn();
		
		//manualSync
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
	
		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();		

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		ibp.addProductIntoCart(productname, BaseTest.platformType);
		
		//click on show advance option
		ibp.clickOnShowAdvanceOption();
		
		//increase quantity And click on Apply
		int j;
		for(j=0;j<1;j++) {
			ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
		}
		
		int invoiceAmnt = unitprice*j;
		String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
		String invoiceQunatity = String.valueOf(j);
		
		//apply header validation and click on Apply
		ibp.applyHeaderValidation(BaseTest.platformType);
		ibp.clickOnApplyicon();
		
		//Enter data into selected quantity field
		ibp.enterDataIntoSelectedQuantityField(invoiceQunatity);
		invBp.clickOnReturnButtonOnKeypad();

		
		//save header validation and click on save icon
		//ibp.SaveBtnHeaderValidation();
		ibp.clickOnSaveIconToAddStockToBatch();
		
		//fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
				
				try {
					AssertJUnit.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
					BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class).info(className+"-"+"Product price and Sales invoice price matching");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className+"-"+"product price and Sales invoice price mismatch",e);
					throw e;
				}
				// Add product into checkout screen
				ibp.clickOnProductCheckoutIcon();
				// click on checkout icon in modify screen
				ibp.clickOnProductCheckoutIconInModifyScreen();
				// search customer
				// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
				// 4);
				String Customername=wutil.genearteRandomFirstname();
				String Customermobile=wutil.generateRandomMobileNumber();
				ibp.clickonRuntimeCustomerAddBtn();
				ibp.addNewRandomCustomer(Customername, Customermobile, BaseTest.platformType);
				//String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
				//ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
				//ibp.clickOnSearchedCustomer(customerMobileNo);

				// Complete the payment
				ibp.selectPaymentMode("Cash", BaseTest.platformType);
				// ibp.clickOnPaymentEnterIconWithTap();
				//ibp.tapCustomKeyboardKey("enter");
				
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
				
				//click on inventory Adjustment
				dbp.ClickOnInventoryFeature();
				
				//select Adjustment type from the dropdown
				invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
				
				//search product 
				invBp.clickOnProductSearchIcon();
				invBp.enterDataProductSearchiconField(productcode);
				
				//get product stock 
				String stock = invBp.fetchProductStock(BaseTest.platformType);
				
				int stck = i-j;
				String currentStock = String.valueOf(stck);
				
				//stock validation
				try {
					AssertJUnit.assertEquals(currentStock, stock);
					BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class).info(className+"-"+"sales stock deduct into product");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className+"-"+"Stock mismathced",e);
					throw e;								
				}
				
				//click on back icon
				invBp.clickOnBackIcon();
				
				//click on menu
				dbp.clickOnMenu();
						
				//signoutJB
				dbp.signoutJbApp();
				wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

         	}
		
		
	}
	

	@AfterMethod(alwaysRun = true)
	public void after() {
		srutil.stopRecording("warning popup");
	AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
  androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
