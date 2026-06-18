package mobileTests.Master.Units;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Master.Units.UnitsCreationPage;
import mobilePages.Master.Units.UnitsListPage;
import mobilePages.Registration.SignInPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_UnitsTest extends BaseTest {
	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	UnitsListPage ulp;
	UnitsCreationPage ucp;
	ProductCreationPage pcp;
	ProductListPage plp;
	

//	@BeforeClass
//	public void launchApp() {
//		
//	}
	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		eutil = new ExcelFileUtility();
		sp = new SignInPage();
		dbp = new DashboardPage();
		ulp = new UnitsListPage();
		ucp = new UnitsCreationPage();
		pcp=new ProductCreationPage();
		plp= new ProductListPage();

	}

	@Test
	
	public void createUnitWithAllDetails_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to unit feature and click on that
		dbp.ClickUnitFeature();

		// click on add icon from unit list screen
		ulp.clickOnUnitAddIcon();
		
		String randomChracter = wutil.randomString(2);
		String UnitCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 1) + randomChracter;
		String UnitName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2) + randomChracter;
		String BaseUnit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 3);
		ucp.UnitCreationwitAllDetails(UnitCode, UnitName, BaseUnit);
		
	        	
				// click on search icon and do validation
				ulp.clickOnUnitSearchIcon();
				ulp.enterDataIntoUnitSearchField(UnitName);
				ulp.selectUnit(UnitName,BaseTest.platformType);
				// click on back icon
				ulp.clickOnUnitBackIcon();
		
}
	@Test
	public void createUnitWithMandatoryDetails_SearchValidationTest() {
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to unit feature and click on that
		dbp.ClickUnitFeature();

		// click on add icon from unit list screen
		ulp.clickOnUnitAddIcon();
		
		String randomChracter = wutil.randomString(2);
		String UnitCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 1) + randomChracter;
		String UnitName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2) + randomChracter;
		ucp.UnitCreationwitMandatoryDetails(UnitCode, UnitName);
		
	        	
				// click on search icon and do validation
				ulp.clickOnUnitSearchIcon();
				ulp.enterDataIntoUnitSearchField(UnitName);
				ulp.selectUnit(UnitName,BaseTest.platformType);
				// click on back icon
				ulp.clickOnUnitBackIcon();
				dbp.clickOnMenu();
				dbp.signoutJbApp();
				
				
	}
	
	@Parameters("platformType")	
	@Test
	public void editcreatedUnit_withAlldetails_andValidateSearch(String platformType) throws Exception {
		
		if (platformType.equalsIgnoreCase("android"))
		{
			String randomcharacter = wutil.randomString(2);
     		sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();           
			//click on Product brand feature
			dbp.ClickUnitFeature();			
			//click on add button
			ulp.clickOnUnitAddIcon();		
			String UnitCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 1) + randomcharacter;
			//String BrandName =GenericMethods.generateBrandName();
			String UnitName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2) + wutil.random();
            String BaseUnit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 3);			
			//create Brand with all details
			ucp.UnitCreationwitAllDetails(UnitCode,UnitName,BaseUnit);
			//click on search icon in Brand Listing page
			ulp.clickOnUnitSearchIcon();
			// enter data into brand search bar
		   ulp.enterDataIntoUnitSearchField(UnitName);			
		   //validate created product brand
		   //ulp.selectUnit(UnitName,BaseTest.platformType);
		   ulp.clickOnselectedUnit(UnitName, BaseTest.platformType);
		   
		   //String BrandName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "productBrands", 7, 0);
		   
			String UnitName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2)+randomcharacter;
           					   
		   ucp.EditUnit_withAllData(UnitName1 , BaseTest.platformType);		
		   ulp.clearSearchBar();
			// enter data into brand search bar
		   ulp.enterDataIntoUnitSearchField(UnitName1);
		   //validate created product brand
		   ulp.selectUnit(UnitName1,BaseTest.platformType);
		   ulp.clickOnUnitBackIcon();
		   dbp.clickOnMenu();      
		   dbp.signoutJbApp();
		}
		
		else {
			
		}
	}	

	
	@Parameters("platformType")	
	@Test
	public void verifyUnitMadatoryFieldValidationTest() {

		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// click on table feature
		dbp.ClickUnitFeature();
		
		//click on add button
		ulp.clickOnUnitAddIcon();
		
		ucp.clickUnitSaveIcon();

		// mandatory field validation
		ucp.UnitCodeMandatoryFieldValidation(BaseTest.platformType);

		// click on back icon
		ucp.clickUnitBackIcon();
		ulp.clickOnUnitBackIcon();

	    dbp.clickOnMenu();
		dbp.signoutJbApp();

	}
	
	
	@Parameters("platformType")	
	@Test	
     public void delete_Unit_andValidateSearch(String platformType) throws Exception {
		
		if (platformType.equalsIgnoreCase("android"))
		{
			
     		sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();           
			//click on Product brand feature
			dbp.ClickUnitFeature();			
			//click on add button
			ulp.clickOnUnitAddIcon();
			String UnitCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 1)+ wutil.random();
			String UnitName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2)+ wutil.random();
            String BaseUnit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 3);			
			//create Brand with all details
            ucp.UnitCreationwitAllDetails(UnitCode,UnitName,BaseUnit);
			//click on search icon in Brand Listing page
			ulp.clickOnUnitSearchIcon();
			ulp.enterDataIntoUnitSearchField(UnitName);
		    ulp.deleteUnit(UnitName, BaseTest.platformType);			
            ulp.UnitValidationAfterDelete(UnitName, BaseTest.platformType, false);			   //validate created product brand
		    ulp.clickOnUnitBackIcon();
		    dbp.clickOnMenu();      
		    dbp.signoutJbApp();
		}
		
		else {
			
		}
	}
	
	
	
	
	@Parameters("platformType")	
	@Test	
	public void delete_Unit_WhichisMappedToProduct_ValidateErrorMessage(String platformType) throws Exception {

	if (platformType.equalsIgnoreCase("android"))
	{
		
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();           
		//click on Product brand feature
		dbp.ClickUnitFeature();			
		//click on add button
		ulp.clickOnUnitAddIcon();
		 String randomChracter = wutil.randomString(4);

		String UnitCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 1)+ randomChracter;
		String UnitName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2)+ randomChracter;
        String BaseUnit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 3);			
		//create Brand with all details
        ucp.UnitCreationwitAllDetails(UnitCode,UnitName,BaseUnit);
		//click on search icon in Brand Listing page
		ulp.clickOnUnitSearchIcon();
		ulp.enterDataIntoUnitSearchField(UnitName);
	   //validate created product brand
	   ulp.selectUnit(UnitName,BaseTest.platformType);
	   ulp.clickOnUnitBackIcon();
	   
		dbp.clickOnMenu();
		dbp.clickOnProductFeature(BaseTest.platformType);
		int unitprice = wutil.random();
		String productcode=unitprice+randomChracter.toString();
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1)+randomChracter;
		String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);
//		String department=null;
		
		pcp.productCreationForUnit(productname, productcode, unitprice, category ,UnitName );
		pcp.clickOnSaveIcon();
		plp.clickOnProductBackIcon();
		plp.clickOnProductBackIcon();
		wutil.threadSleep(putil.getPropertyFileData("manualSync", IpathConstant.propertyFIlepath));
		
		dbp.clickOnMenu();
		dbp.ClickUnitFeature();	
		ulp.clickOnUnitSearchIcon();
		ulp.enterDataIntoUnitSearchField(UnitName);
		ulp.deleteUnit(UnitName, BaseTest.platformType);
		
	    ulp.UnitValidationAfterDelete(UnitName, BaseTest.platformType, true);			   //validate created product brand
		   //validate created product brand
	    ulp.clickOnUnitBackIcon();
	  dbp.clickOnMenu();      
	  dbp.signoutJbApp();
	}

	else {
		
	}
	}
	
	@Parameters("platformType")	
	@Test	
	public void delete_SystemDefinedUnit_ValidateErrorMessage(String platformType) throws Exception {

	if (platformType.equalsIgnoreCase("android"))
	{
		
		sp.clickOnSignInBtn();
		// click on menu button
		dbp.clickOnMenu();           
		//click on Unit feature
		dbp.ClickUnitFeature();			
		//click on add button
		String UnitCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 3, 1);
		String UnitName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 3, 2);
        	
    	ulp.clickOnUnitSearchIcon();
		ulp.enterDataIntoUnitSearchField(UnitName);
	   //validate created product brand
		ulp.deleteUnit(UnitName, BaseTest.platformType);
		ulp.SystemDefinedUnitValidationAfterDelete(UnitName, BaseTest.platformType, true);
		ulp.clickOnUnitBackIcon();
		  dbp.clickOnMenu();      
		  dbp.signoutJbApp();
		}

		else {
			
		}
		}
		
	
	@Parameters("platformType")	
	@Test	
public void createUnitwithExisting_UnitName_ValidateErrorMessage(String platformType) throws Exception {
		
		if (platformType.equalsIgnoreCase("android"))
		{
			
     		sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();           
			//click on Product brand feature
			dbp.ClickUnitFeature();			
			//click on add button
			ulp.clickOnUnitAddIcon();
			 String randomChracter = wutil.randomString(4);
			String UnitCode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 1)+ randomChracter;
			String UnitName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2)+ wutil.random();
	        String BaseUnit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 3);			
			//create Brand with all details
	        ucp.UnitCreationwitAllDetails(UnitCode,UnitName,BaseUnit);
			//click on search icon in Brand Listing page
	        ulp.clickOnUnitSearchIcon();
			// enter data into brand search bar
	        ulp.enterDataIntoUnitSearchField(UnitName);
		   //validate created product brand
	        ulp.selectUnit(UnitName,BaseTest.platformType);
	        ulp.clickOnUnitAddIcon();
			
	        String UnitCode1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 1)+ wutil.random();
			String UnitName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 2)+ wutil.random();
	        String BaseUnit1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Unit", 1, 3);	
	        ucp.UnitCreationwitAllDetails(UnitCode1,UnitName,BaseUnit);
			ucp.UnitNameExistErrorMessageValidation(BaseTest.platformType);
		   //validate created product brand
		   ulp.clickOnUnitBackIcon();
		   ulp.clickOnUnitBackIcon();
		   dbp.clickOnMenu();      
		   dbp.signoutJbApp();
		}
		
		else {
			
		}
	}
	
	
	@Parameters("platformType")	
	@Test
	public void verifyUnitSortingFunctionalityTest(String platformType) {
		if (platformType.equalsIgnoreCase("android"))
		{
		
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to unit feature and click on that
		dbp.ClickUnitFeature();			

		// verify sorting functionality
		ulp.validateSortingUnitRecordA_ZORZ_A();

		ulp.clickOnUnitBackIcon();
	dbp.clickOnMenu();      
	dbp.signoutJbApp();
		}
		else
		{
			
		}

	}

	
	
	
	
	@AfterMethod(alwaysRun = true)
	public void after() {
		
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}
}
