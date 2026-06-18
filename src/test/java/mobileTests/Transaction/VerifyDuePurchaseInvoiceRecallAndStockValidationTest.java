package mobileTests.Transaction;

import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Suppliers.SupplierListPage;
import mobilePages.Master.Suppliers.SuppliersCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Inventory.InventoryAdjustmentBillingScreen;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import mobilePages.Transaction.Purchases.PurchaseCompletedPage;
import mobilePages.Transaction.Purchases.PurchaseInvoicePage;
import mobilePages.Transaction.Purchases.PurchaseListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifyDuePurchaseInvoiceRecallAndStockValidationTest extends BaseTest {
	
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	SupplierListPage slp;
	SuppliersCreationPage scp;
	PurchaseInvoicePage pip;
	PurchaseBillingPage pb;
	ProductCreationPage pcp;
	ProductListPage pls;
	PurchaseCompletedPage purcp;
	InventoryAdjustmentBillingScreen invBp;
	PurchaseListPage plp;
	
	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil=new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil=new WebDriverUtility();
		eutil=new ExcelFileUtility();
		sp=new SignInPage();
		dbp=new DashboardPage();
		slp=new SupplierListPage();
		scp=new SuppliersCreationPage();
		pip=new PurchaseInvoicePage();
		 pb=new PurchaseBillingPage();
		 pcp=new ProductCreationPage();
		 pls =new ProductListPage();
		 purcp =new PurchaseCompletedPage();
		 invBp=new InventoryAdjustmentBillingScreen();
		plp=new PurchaseListPage();
	}
	
	
	@Test
	public void validatePurchaseInvoiceRecallTest() throws Exception {
		
		
		//click to signin button
		sp.clickOnSignInBtn();
		
		//click on menu button
		dbp.clickOnMenu();
		
		//click on product feature
		dbp.clickOnProductFeature(BaseTest.platform);

		
		//Create product with mandatory details
		int unitprice = wutil.random();
		 String randomChracter = wutil.randomString(2);
		String productcode=unitprice+randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)+randomChracter;
		String PriceCatalog="Standard Purchase Price";
		pcp.productCreationWithMandatoryDetailsWithPurchasePrice(productname, productcode, unitprice,PriceCatalog);
		
				
		//click on back icon from product list screen
		pls.clickOnProductBackIcon();
		// click on menu button
				dbp.clickOnMenu();

				// Scroll to supplier feature and click on supplier feature
				dbp.clickOnSupplierFeature();

				// click on add icon in supplier list screen
				slp.clickOnSupplierAddIcon();

		
	String SupplierName =wutil.genearteRandomFirstname();
	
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
			SupplierGSTIN, BaseTest.platform);

	// click on back icon
	slp.clickOnSupplierBackIcon();	
	
		////Click on purchase
		dbp.clickOnPurchase();
		
		//Select Supplier and click on proceed icon
				pip.selectSupplier(SupplierName);
				
				//click on search icon
				 pb.clickOnProductSearchIcon();
				 
				 //Add product into cart
				 pb.enterDataProductSearchiconField(productcode);
				 int i;
				 for(i=0;i<=1;i++) {
					 pb.addProductIntoCart(productname, BaseTest.platform);
				 }
				 int productFinalprice=unitprice*i;
				 String productPrice = String.valueOf(productFinalprice);
				String purchaseQuantity = String.valueOf(i);
				
				System.out.println("purchase quantity is " +i);
				
				//fetch product price and do validation
				String purchaseinvoicePrice = pb.fetchPurchaseInvoicePrice(BaseTest.platform);
				
				try {
					AssertJUnit.assertEquals(productPrice, purchaseinvoicePrice);
					BaseTest.getLogger(VerifyPurchaseInvoiceEditAndStockvalidationTest.class).info(className+"-"+"Product price and purchase invoice price matching");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className+"-"+"product price and purchase invoice price mismatch",e);
					throw e;
				}
				
				 
				//click on checkout
				pb.clickOnProductCheckoutIcon();
				
				//click on checkout button in modify screen
				pb.clickOnProductCheckoutIconInModifyScreen();

				//Complete the payment 
				pb.selectPaymentMode("On Account",  BaseTest.platform) ;
                 pb.clickOnOkButton();				
				//fetch purchase invoice No
				String purchaseInvoiceNo = purcp.fetchPurchaseInvoiceNumber( BaseTest.platform);
				
				//click on nextPurchase Btn		
				purcp.clickNextPurchaseBTN();
				
				
				
				//Select Supplier and click on proceed icon
				pip.selectSupplier(SupplierName);

				
				//click on sorting and action icon
				pb.clickOnSortingAndActionIcon();
				
				//click on recall btn
				pb.clickOnRecallIcon();
				
				//click on recall search icon
				pb.clickOnRecallSearchIcon();
				
				//enter data into recall search bar
				pb.enterDataIntoRecallSearchbarField(purchaseInvoiceNo);
				pb.clickOnSearchedRecallPurchase();
				
				//Select purchase invoice
			//	pb.addProductIntoCart(purchaseInvoiceNo);
				
				//click on checkout
				pb.clickOnProductCheckoutIcon();
				
				//click on checkout button in modify screen
				pb.clickOnProductCheckoutIconInModifyScreen();
				
				//Complete the payment 
				pb.selectPaymentMode("Cash",  BaseTest.platform);
				slp.clickOnNumpadEnter();

				//fetch purchase invoice No
				purcp.fetchPurchaseInvoiceNumber( BaseTest.platform);
				
				purcp.clickNextPurchaseBTN();
				
				purcp.selectStars(2);
				purcp.enterDataIntoFeedbackField("Good Supplier interaction");
				purcp.clickOnDoneButton();
				purcp.clickFeedbackSubmitBTN();
				
				//pip.clickOnErrorPopupOkBTN();
				
				
				pip.clickOnCancelBTN();
				
				wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
				
				//click on menu
				dbp.clickOnMenu();
				
				//click on inventory Adjustment
				dbp.ClickOnInventoryFeature();
				
				//select Adjustment type from the dropdown
				invBp.selectAdjustmentTypeFromPopup("Others - StockIn");
				
				//search product 
				invBp.clickOnProductSearchIcon();
				invBp.enterDataProductSearchiconField(productcode);
				
				//get product stock 
				String stock = invBp.fetchProductStock( BaseTest.platform);
				
				//stock validation
				try {
					AssertJUnit.assertEquals(purchaseQuantity, stock);
					BaseTest.getLogger(VerifyPurchaseInvoiceCreationTest.class).info(className+"-"+"purchase stock added into product");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className+"-"+"Stock mismathced",e);
					throw e;
					
					
					
				}
				
				//click on back icon
				invBp.clickOnBackIcon();
				
				//
				
				//click on menu
				dbp.clickOnMenu();
						
				//signoutJB
				dbp.signoutJbApp();
				wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));


				
				
		
		
	}
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}

}
