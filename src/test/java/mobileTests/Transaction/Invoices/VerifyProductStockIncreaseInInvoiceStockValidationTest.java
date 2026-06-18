package mobileTests.Transaction.Invoices;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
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

public class VerifyProductStockIncreaseInInvoiceStockValidationTest extends BaseTest{

	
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
	

	@Parameters("platformType")
	@BeforeMethod
	public void before(String platformType) {
		if(platformType.equals("android"))
		{
			
		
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
		}
		else
			if(platformType.equals("ios"))
			{
		{
			IOSDriver iosDriver = (IOSDriver) DriverManager.getMobileDriver();
			putil = new PropertyFileUtility();

			iosDriver.activateApp(putil.getPropertyFileData("iOSBundleId", IpathConstant.propertyFIlepath));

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
		}
			}
	}

	@Parameters("platformType")
	@Test

	public void validateProductStockIncreaseInInvoiceStockValidation(String platformType) throws Exception {
		if(platformType.equals("android"))
		{

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		// Create batch product with mandatory details
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String PriceCatalog = "Standard Purchase Price";
		// String text="Batch Numbers","Serial Numbers";
		
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);
		
		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();
		
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		
		//long press product
		ibp.longPressProduct(productname, 2000,BaseTest.platform);
		
		//click on show advance option
				ibp.clickOnShowAdvanceOption();
				
				//increase quantity And click on Apply
				int j;
				for(j=0;j<1;j++) {
					ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
				}
				
				int invoiceAmnt = unitprice*j;
				String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
				//String invoiceQunatity = String.valueOf(j);
				
				//apply header validation and click on Apply
				ibp.applyHeaderValidation(BaseTest.platform);
				ibp.clickOnApplyicon();
				
				
				//fetch product price and do validation
				String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);
						
						try {
							Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
							BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class).info(className+"-"+"Product price and Sales invoice price matching");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(className+"-"+"product price and Sales invoice price mismatch",e);
							throw e;
						}
						invBp.clickOnReturnButtonOnKeypad();
						// Add product into checkout screen
						ibp.clickOnProductCheckoutIcon();

						// click on checkout icon in modify screen
						ibp.clickOnProductCheckoutIconInModifyScreen();

						// search customer
						// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
						// 4);
						String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
						ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
						ibp.clickOnSearchedCustomer(customerMobileNo,BaseTest.platform);

						// Complete the payment
						ibp.selectPaymentMode("Cash",BaseTest.platform);
						// ibp.clickOnPaymentEnterIconWithTap();
						ibp.tapCustomKeyboardKey("enter");

						// fetch invoice number and click on next invoice icon
						String invNo = invcp.fetchInvoiceNumber(BaseTest.platform);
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
						String stock = invBp.fetchProductStock(BaseTest.platform);
						
						
						
						//stock validation
						try {
							Assert.assertEquals("-1", stock);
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
		if(platformType.equals("ios"))
		{


		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		// Create batch product with mandatory details
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String PriceCatalog = "Standard Purchase Price";
		// String text="Batch Numbers","Serial Numbers";
		
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, "Default", unitprice);
		
		// click on backicon in product preview screen
		//pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();
		
		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		
		//long press product
		ibp.longPressProduct(productname, 2000,BaseTest.platform);
		
		//click on show advance option
				ibp.clickOnShowAdvanceOption();
				
				//increase quantity And click on Apply
				int j;
				for(j=0;j<1;j++) {
					ibp.clickOnPlusIconToIncreaseProductInModifyScreen();
				}
				
				int invoiceAmnt = unitprice*j;
				String actualInvoiceAmnt = String.valueOf(invoiceAmnt);
				//String invoiceQunatity = String.valueOf(j);
				
				//apply header validation and click on Apply
				ibp.applyHeaderValidation(BaseTest.platform);
				ibp.clickOnApplyicon();
				
				
				//fetch product price and do validation
				String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platform);
						
						try {
							Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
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
						String customerMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "data", 1, 4);
						ibp.enterDataIntocustomerSearchBarField(customerMobileNo);
						ibp.clickOnSearchedCustomer(customerMobileNo,BaseTest.platform);

						// Complete the payment
						ibp.selectPaymentMode("Cash",BaseTest.platform);
						ibp.clickOnNumberPadEnter();
						// fetch invoice number and click on next invoice icon
						String invNo = invcp.fetchInvoiceNumber(BaseTest.platform);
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
						
						//click on inventory Adjustment
						dbp.ClickOnInventoryFeature();
						
						//select Adjustment type from the dropdown
						invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
						
						//search product 
						invBp.clickOnProductSearchIcon();
						invBp.enterDataProductSearchiconField(productcode);
						
						//get product stock 
						String stock = invBp.fetchProductStock(BaseTest.platform);
						
						
						
						//stock validation
						try {
							Assert.assertEquals("-1", stock);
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
		
		
	}
	
	@Parameters("platformType")
	@AfterMethod(alwaysRun = true)
	public void after(String platformType) {
		if(platformType.equalsIgnoreCase("android"))
		{
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		
	}
		else {
			if(platformType.equals("ios"))
			{
			IOSDriver iosDriver = (IOSDriver) DriverManager.getMobileDriver();

			iosDriver.terminateApp(putil.getPropertyFileData("iOSBundleId", IpathConstant.propertyFIlepath));

			}
		}}
	
}
