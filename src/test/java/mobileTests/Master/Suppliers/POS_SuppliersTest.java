package mobileTests.Master.Suppliers;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Suppliers.SupplierListPage;
import mobilePages.Master.Suppliers.SupplierProductsPage;
import mobilePages.Master.Suppliers.SuppliersCreationPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_SuppliersTest extends BaseTest{
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	SupplierListPage slp;
	SuppliersCreationPage scp;
	SupplierProductsPage spp;
	ProductCreationPage pcp;
	ProductListPage plp;
	
	@BeforeMethod
	public void before() {
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.startAppUsingAdb(
				putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		slp = new SupplierListPage();
		scp = new SuppliersCreationPage();
		spp = new SupplierProductsPage();
		pcp = new ProductCreationPage();
		plp = new ProductListPage();
	}
	
	@Test
	public void createSuppliertWithAllDetails_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier with all details
				String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
				//String SupplierName =wutil.genearteRandomFirstname();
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
						SupplierGSTIN,BaseTest.platformType);
				
				// click on search icon and do validation
				slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				//slp.clickOnSearchedSupplier(SupplierName,  BaseTest.platformType);
				// click on back icon
				slp.clickOnSupplierBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();
				}
	
	@Test
	public void createSuppliertWithMandatoryDetails_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier mandatory details
				String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
				//String SupplierName =wutil.genearteRandomFirstname();
				String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
				
				scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
				
				// click on search icon and do validation
				slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.clickOnSearchedSupplier(SupplierName,  BaseTest.platformType);
				// click on back icon
				slp.clickOnSupplierBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();
				}
	
	@Test
	public void verifySupplierMandatoryFieldValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();
		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();
		// click on add icon from Supplier list screen 
		slp.clickOnSupplierAddIcon();
		scp.clickSaveIcon();
		scp.suppliernameMandatoryFieldErrorMsgValidation();
		scp.clickSupplierBackIcon();
		slp.clickOnSupplierAddIcon();
		String SupplierName =wutil.genearteRandomFirstname();
		scp.enterDataIntoSupplierNameField(SupplierName);
		//String randomChracter = wutil.randomString(2);
		//String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1);
		scp.clickSaveIcon();
		scp.phonenoMandatoryFieldErrorMsgValidation();
		scp.clickSupplierBackIcon();
		slp.clickOnSupplierBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
	}
	
	@Test
	public void createInActiveSupplierWithMandatoryDetails_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		
		//String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		
		scp.createInActivetSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
		
		// click on search icon and do validation
		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		//slp.clickOnSearchedSupplier(SupplierName,  BaseTest.platformType);
		// click on back icon
		slp.clickOnSupplierBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		}
		
				
	@Test
	public void deleteSupplier_SearchValidationTest() {
		        // click to signin button
				sp.clickOnSignInBtn();
				// click on menu button
				dbp.clickOnMenu();
				// scroll to Supplier feature and click on that
				dbp.clickOnSupplierFeature();
				// click on add icon from Supplier list screen 
				slp.clickOnSupplierAddIcon();
				
				// Create supplier mandatory details
				String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
				//String SupplierName =wutil.genearteRandomFirstname();
				String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
				
				scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
				
				// click on search icon and do validation
				slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.deletesupplier(SupplierName);
				//slp.clickOnSupplierSearchIcon();
				//slp.searchSupplier(SupplierName);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.supplierValidationAfterDelete(SupplierName, BaseTest.platformType, false);
			
				// click on back icon
				slp.clickOnSupplierBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();
	}
	
	@Test
	public void deleteInactiveSupplier_SearchValidationTest() {
		        // click to signin button
				sp.clickOnSignInBtn();
				// click on menu button
				dbp.clickOnMenu();
				// scroll to Supplier feature and click on that
				dbp.clickOnSupplierFeature();
				// click on add icon from Supplier list screen 
				slp.clickOnSupplierAddIcon();
				
				// Create supplier mandatory details
				String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
				//String SupplierName =wutil.genearteRandomFirstname();
				String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
				
				scp.createInActivetSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
				
				// click on search icon and do validation
				slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.deletesupplier(SupplierName);
				//slp.clickOnSupplierSearchIcon();
				//slp.searchSupplier(SupplierName);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.supplierValidationAfterDelete(SupplierName, BaseTest.platformType, false);
			
				// click on back icon
				slp.clickOnSupplierBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();					
	}
	
	@Test
	public void editSuppliertWithAllDetails_SearchValidationTest() {
		
		String editSupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		String editSupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier with all details
				String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
				//String SupplierName =wutil.genearteRandomFirstname();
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
						SupplierGSTIN,BaseTest.platformType);
				
				// click on search icon and do validation
				slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.selectSupplierClick(SupplierName, BaseTest.platformType);
				scp.clickEditSupplierIcon();
				scp.editSupplier(editSupplierName, editSupplierphoneNo, BaseTest.platformType);
				scp.clickSaveIcon();
				// click on search icon and do validation
				//slp.clickOnSupplierSearchIcon();			
				slp.searchSupplier(editSupplierName);
				// click on back icon
				slp.clickOnSupplierBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();
				}
	
	@Test
	public void createSupplier_withExistingMobileNumber_andValidateErrorMessage(){
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		//String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		String SupplierName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
		
		// click on search icon and do validation
		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		
		slp.clickOnSupplierAddIcon();
		scp.createSupplierWithMandatoryData(SupplierName1, SupplierphoneNo,BaseTest.platformType);
		scp.MobileNoExistErrorMessageValidation(BaseTest.platformType);
		
		// click on back icon
		scp.clickSupplierBackIcon();
		slp.clickOnSupplierBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();	
	}
	
	@Test
	public void verifySupplierSortingFunctionality() {
		// click to signin button
				sp.clickOnSignInBtn();

				// click on menu button
				dbp.clickOnMenu();

				// scroll to Supplier feature and click on that
				dbp.clickOnSupplierFeature();
				
				slp.validateSortingSupplierRecordA_zORZ_A();
				slp.clickOnSupplierBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();	

	}
	
	@Test
	public void createAdvacePaidRecordand_SearchValidationTest(){
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		//String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
		
		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		slp.selectSupplierClick(SupplierName, BaseTest.platformType);
		scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
		scp.advancePaidPaymentForSupplier();
		//Fetching Advance Paid No
		String advancePaidNo = scp.fetchAdvancePaidNo();
	    scp.clickOnAdvPaidSearchIcon();
	    scp.enterDataIntoAdvPaySearchBarField(advancePaidNo);
	    scp.clickOnAdvPaidPreviewBackIcon();
	    slp.clickOnSupplierPreviewBackIcon();
	    slp.clickOnSupplierBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();		    	
	}
	
	@Test
	public void Map_a_ProductToSupplierand_SearchValidationTest() throws Exception 
	{
		        // click to signin button
				sp.clickOnSignInBtn();
				
				// click on menu button
				dbp.clickOnMenu();
				
				dbp.clickOnProductFeature(BaseTest.platformType);
				int unitprice = wutil.random();
				String randomChracter = wutil.randomString(2);
				String productcode = unitprice + randomChracter.toString();
				String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
				String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
				pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

				// click on backicon in product preview screen
				pcp.clickOnBackIconInProductPreview();

				// click on back icon to reach dashboard
				plp.clickOnProductBackIcon();
	
				// click on menu button
				dbp.clickOnMenu();

				// scroll to Supplier feature and click on that
				dbp.clickOnSupplierFeature();

				// click on add icon from Supplier list screen
				slp.clickOnSupplierAddIcon();
				
				// Create supplier mandatory details
				String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
				//String SupplierName =wutil.genearteRandomFirstname();
				String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
				
				scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
				
				slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.selectSupplierClick(SupplierName, BaseTest.platformType);
				scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
				
				// click on supplier products option
				slp.clickSupplierProducts();
				// click on add button in supplier products
				spp.clickOnAddProducts();
				// click on products dropdown
				spp.clickOnproductDropdown();
				// enter product data
				spp.enterProductName(productname);
				// select the searched product
				spp.clickOnSearchedproduct(productname, BaseTest.platformType);
				// click on save button
				spp.clickOnSaveButton();
				spp.clickOnSearchIcon();
				spp.searchProductName(productname);
				spp.selectProductName(productname, BaseTest.platformType);
				// click on back button
				spp.clickOnBackButton();
				// click on supplier details back button
				slp.clickOnSupplierPreviewBackIcon();
			    slp.clickOnSupplierBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();
	}
	
	@Test
	public void deleteAdvacePaidRecordand_SearchValidationTest(){
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		//String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
		
		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		slp.selectSupplierClick(SupplierName, BaseTest.platformType);
		scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
		scp.advancePaidPaymentForSupplier();
		//Fetching Advance Paid No
		String advancePaidNo = scp.fetchAdvancePaidNo();
		scp.clickOnAdvPaidSearchIcon();
	    scp.enterDataIntoAdvPaySearchBarField(advancePaidNo);
	    slp.deleteAdvancePaidRecord(advancePaidNo, "Delete this Record", BaseTest.platformType);
	    slp.supplierValidationAfterDelete(advancePaidNo, BaseTest.platformType, false);
        scp.clickOnAdvPaidPreviewBackIcon();
	    slp.clickOnSupplierPreviewBackIcon();
	    slp.clickOnSupplierBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();		    	
	}
	
	@Test
	public void createAdvacePaidRecord_forSupplierWithoutPayment_EditandDoPayment_andValidateSearch()
	{
		        // click to signin button
				sp.clickOnSignInBtn();

				// click on menu button
				dbp.clickOnMenu();

				// scroll to Supplier feature and click on that
				dbp.clickOnSupplierFeature();

				// click on add icon from Supplier list screen
				slp.clickOnSupplierAddIcon();
				
				// Create supplier mandatory details
				String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
				//String SupplierName =wutil.genearteRandomFirstname();
				String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
				
				scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
				
				slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
				slp.enterDataIntoSupplierSearchBarField(SupplierName);
				slp.selectSupplierClick(SupplierName, BaseTest.platformType);
				scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
				scp.clickOnAdvancePayButton();
			    scp.clickOnAdvanceAddIcon();
			    scp.netPayableHeaderValidation();
				int price = 1000;
				String netpaybleAmount = String.valueOf(price);
				scp.enterDataNetPayableTextField(netpaybleAmount);
				scp.clickOnAdvancePaySaveIcon();
				slp.clickOnSupplierAdvancePaymentBackIcon();
				String advancePaidNo = scp.fetchAdvancePaidNo();
				System.out.println("Advance Paid number is " +advancePaidNo);
				slp.clickOnAdvancePaidSearchIcon();
				slp.enterDataIntoAdvancePaidSearchBarField(advancePaidNo);
				scp.clickOnSearchedAdvancePaidRecord(advancePaidNo);
				scp.clickOnAdvanceDueButton();					
				scp.selectPaymentMode("Cash");
				scp.tapCustomKeyboardKey("enter");
				String advancePaidNo1 = scp.fetchAdvancePaidNo();
				System.out.println("Advance Payable number is " +advancePaidNo1);
				
				 scp.clickOnAdvPaidPreviewBackIcon();
				 slp.clickOnSupplierPreviewBackIcon();
				 slp.clickOnSupplierBackIcon();
				 dbp.clickOnMenu();
				 dbp.signoutJbApp();	
	}
	
	@Test
	public void Map_a_ProductToSupplierAnd_DeleteMappedProductAnd_SearchValidationTest() throws Exception 
	{
		// click to signin button
		sp.clickOnSignInBtn();
		
		// click on menu button
		dbp.clickOnMenu();
		
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		//String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
		
		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		slp.selectSupplierClick(SupplierName, BaseTest.platformType);
		scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
		
		// click on supplier products option
		slp.clickSupplierProducts();
		// click on add button in supplier products
		spp.clickOnAddProducts();
		// click on products dropdown
		spp.clickOnproductDropdown();
		// enter product data
		spp.enterProductName(productname);
		// select the searched product
		spp.clickOnSearchedproduct(productname, BaseTest.platformType);
		// click on save button
		spp.clickOnSaveButton();
		spp.clickOnSearchIcon();
		spp.searchProductName(productname);		
		slp.deleteproduct(productname);
		slp.productValidationAfterDelete(productname, BaseTest.platformType, false);
		
		// click on back button
		spp.clickOnBackButton();
		// click on supplier details back button
		slp.clickOnSupplierPreviewBackIcon();
	    slp.clickOnSupplierBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		
	}
	
	@Test
	public void Map_a_ProductToSupplierAnd_EditMappedProductAnd_SearchValidationTest() throws Exception 
	{
		// click to signin button
		sp.clickOnSignInBtn();
		
		// click on menu button
		dbp.clickOnMenu();
		
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		String categoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 3);
		pcp.newproductCreationWithMandatoryDetails(productname, productcode, categoryname, unitprice);

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon to reach dashboard
		plp.clickOnProductBackIcon();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to Supplier feature and click on that
		dbp.clickOnSupplierFeature();

		// click on add icon from Supplier list screen
		slp.clickOnSupplierAddIcon();
		
		// Create supplier mandatory details
		String SupplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ wutil.randomString(3);
		//String SupplierName =wutil.genearteRandomFirstname();
		String SupplierphoneNo = WebDriverUtility.generateRandomMobileNumber();
		
		scp.createSupplierWithMandatoryData(SupplierName, SupplierphoneNo,BaseTest.platformType);
		
		slp.clickOnSearchedSupplier(SupplierName, BaseTest.platformType);
		slp.enterDataIntoSupplierSearchBarField(SupplierName);
		slp.selectSupplierClick(SupplierName, BaseTest.platformType);
		scp.previewSupplierWithMandatoryDetails(SupplierName, SupplierphoneNo);
		
		// click on supplier products option
		slp.clickSupplierProducts();
		// click on add button in supplier products
		spp.clickOnAddProducts();
		// click on products dropdown
		spp.clickOnproductDropdown();
		// enter product data
		spp.enterProductName(productname);
		// select the searched product
		spp.clickOnSearchedproduct(productname, BaseTest.platformType);
		// click on save button
		spp.clickOnSaveButton();
		spp.clickOnSearchIcon();
		spp.searchProductName(productname);	
		slp.clickOnSearchedProduct(productname);
		spp.clickOnproductDefaultButton();
		spp.clickOnSaveButton();

		spp.selectProductName(productname, BaseTest.platformType);
		// click on back button
		spp.clickOnBackButton();
		// click on supplier details back button
		slp.clickOnSupplierPreviewBackIcon();
	    slp.clickOnSupplierBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();
		
	}


	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		
//		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
//		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state =
			    ((AndroidDriver) DriverManager.getMobileDriver())
			        .queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_SuppliersTest.class).info("App state after force-stop: " + state);
	}
	

}
