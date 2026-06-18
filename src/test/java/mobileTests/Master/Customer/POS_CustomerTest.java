package mobileTests.Master.Customer;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.Departments.DepartmentCreationPage;
import mobilePages.Master.Departments.DepartmentListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductPreviewPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobileTests.Master.PriceCatalog.POS_PriceCatalogTest;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class POS_CustomerTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	SignInPage sp;
	DashboardPage dbp;
	WebDriverUtility wutil;
	ExcelFileUtility eutil;
	PropertyFileUtility putil;
	CustomerCreationPage ccp;
	CustomerListPage clp;
	ProductCreationPage pcp;
	ProductListPage plp;
	ProductPreviewPage ppp;

	@Parameters("platformType")
	@BeforeMethod
	public void before(String platformType) {

		if (platformType.equalsIgnoreCase("android")) {

			//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
			putil = new PropertyFileUtility();
			// androidDriver.activateApp(putil.getPropertyFileData("androidApppackage",
			// IpathConstant.propertyFIlepath));
			DashboardPage.startAppUsingAdb(
					putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath),
					putil.getPropertyFileData("androidAppActivity", IpathConstant.propertyFIlepath));
			wutil = new WebDriverUtility();
			eutil = new ExcelFileUtility();
			sp = new SignInPage();
			dbp = new DashboardPage();
			ccp = new CustomerCreationPage();
			clp = new CustomerListPage();
			pcp = new ProductCreationPage();
			plp = new ProductListPage();
			ppp = new ProductPreviewPage();
			// srutil.startRecording();
		} else {

		}

	}

	@Parameters("platformType")
	@Test
	public void createB2C_Customer_withAllDetails_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 0) + randomChracter;
			String LastrNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 1);
			String DateOfBirth = "05 October 2025";
			String Anniversary = "05 November 2025";
			String MobileNo = wutil.generateRandomMobileNumber();
			String ALternativeMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 5);
			String Email = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 6);
			String State = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 7);
			String city = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 8);
			String Pincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 9);
			String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 10);
			String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 11);
			String DoorName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 12);
			String Address = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 13);
			String Pan = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 14);
			String adhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 15);
			String loyaltyScheme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 16);
			// String referrerMobileNumber =
			// eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 19);
			String creditDays = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 17);
			String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 18);
			String initialOutshgghtanding = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 19);
			String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 20);
			String filePath = "QuickImportExcelTemplate";

			ccp.createCustomerWithAllDetails_POS(CustomerNAme, LastrNAme, DateOfBirth, Anniversary, MobileNo,
					ALternativeMobileNo, Email, State, city, Pincode, Area, StreetName, DoorName, Address, Pan, adhar,
					loyaltyScheme, creditDays, creditLimit, initialOutshgghtanding, DocTitle, filePath);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme + " " + LastrNAme);
			clp.selectCustomer(CustomerNAme + " " + LastrNAme, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createB2C_Customer_withMandatory_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);
			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, MobileNo);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void editB2CCustomer_AndValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 0) + randomChracter;
			String LastrNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 1);
			String DateOfBirth = "05 October 2025";
			String Anniversary = "05 November 2025";
			String MobileNo = wutil.generateRandomMobileNumber();
			String ALternativeMobileNo = wutil.generateRandomMobileNumber();
			String Email = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 6);
			String State = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 7);
			String city = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 8);
			String Pincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 9);
			String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 10);
			String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 11);
			String DoorName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 12);
			String Address = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 13);
			String Pan = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 14);
			String adhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 15);
			String loyaltyScheme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 16);
			String creditDays = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 17);
			String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 18);
			String initialOutshgghtanding = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 19);
			String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 20);
			String filePath = "QuickImportExcelTemplate";

			ccp.createCustomerWithAllDetails_POS(CustomerNAme, LastrNAme, DateOfBirth, Anniversary, MobileNo,
					ALternativeMobileNo, Email, State, city, Pincode, Area, StreetName, DoorName, Address, Pan, adhar,
					loyaltyScheme, creditDays, creditLimit, initialOutshgghtanding, DocTitle, filePath);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme + " " + LastrNAme);
			// clp.selectCustomer(MobileNo, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme + " " + LastrNAme, BaseTest.platformType);
			ccp.clickEditCustomerIcon();
			String CustomerNAme1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 10, 0)
					+ randomChracter;
			String LastrNAme1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 10, 1);
			String MobileNo1 = wutil.generateRandomMobileNumber();
			ccp.EditCustomerData_POS(CustomerNAme1, LastrNAme1, MobileNo1);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme1 + " " + LastrNAme1);
			clp.selectCustomer(CustomerNAme1 + " " + LastrNAme1, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void editB2B_Business_AndValidateSearch(String platformType) throws Exception {
 
		if (platformType.equalsIgnoreCase("android")) {
 
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			ccp.createB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(companyName, BaseTest.platformType);
			String randomChracter1 = wutil.randomString(2);
			String companyName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0)
					+ randomChracter1;
			String MobileNo1 = wutil.generateRandomMobileNumber();
			ccp.clickEditCustomerIcon();
			ccp.EditB2B_BusinesswithMandatoryDetails(companyName1, MobileNo1, BaseTest.platformType);
			ccp.clickSaveIcon();
 
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName1);
			clp.selectCustomer(companyName1, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}
 
		else {
 
		}
	}
 
 

	@Parameters("platformType")
	@Test
	public void createB2CCustomer_withExistingMobileNumber_andValidateErrorMessage(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 15, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			// String MobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath,
			// "Customer", 15, 5);
			String CustomerNAme1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 16, 0)
					+ randomChracter;
			// String Documents="doc";
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, MobileNo);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnCustomerAddIcon();
			ccp.createCustomerWithMandatoryDetails(CustomerNAme1, MobileNo);
			ccp.clickSaveIcon();
			ccp.MobileNoExistErrorMessageValidation(BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType") //
	@Test
	public void createB2B_Business_withAllDetails_fromB2CcustomerScreenbyEnabling_BusinessToggle_andValidateSearch(
			String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			ccp.clickBusinessCustomerToggleButton();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String ALternativeMobileNo = wutil.generateRandomMobileNumber();
			String Email = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 6);
			String State = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 7);
			String city = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 8);
			String Pincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 9);
			String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 10);
			String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 11);
			String DoorName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 12);
			String Address = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 13);
			String Pan = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 14);
			String adhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 15);
			String loyaltyScheme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 16);
			String creditDays = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 17);
			String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 18);
			String initialOutshgghtanding = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 19);
			String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 20);
			String filePath = "QuickImportExcelTemplate";
			String VAT_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 21);
			String GSTIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 22);
			String TIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 23);
			String Registration_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 24);

			ccp.createBusinessWithAllDetails_POS(companyName, MobileNo, ALternativeMobileNo, Email, State, city,
					Pincode, Area, StreetName, DoorName, Address, Pan, adhar, loyaltyScheme, creditDays, creditLimit,
					initialOutshgghtanding, DocTitle, filePath, VAT_No, GSTIN_No, TIN_No, Registration_No);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createB2B_Business_withAllDetails_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String ALternativeMobileNo = wutil.generateRandomMobileNumber();
			String Email = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 6);
			String State = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 7);
			String city = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 8);
			String Pincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 9);
			String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 10);
			String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 11);
			String DoorName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 12);
			String Address = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 13);
			String Pan = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 14);
			String adhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 15);
			String loyaltyScheme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 16);
			String creditDays = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 17);
			String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 18);
			String initialOutshgghtanding = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 19);
			String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 20);
			String filePath = "QuickImportExcelTemplate";
			String VAT_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 21);
			String GSTIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 22);
			String TIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 23);
			String Registration_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 24);
			ccp.createBusinessWithAllDetails_POS(companyName, MobileNo, ALternativeMobileNo, Email, State, city,
					Pincode, Area, StreetName, DoorName, Address, Pan, adhar, loyaltyScheme, creditDays, creditLimit,
					initialOutshgghtanding, DocTitle, filePath, VAT_No, GSTIN_No, TIN_No, Registration_No);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(companyName, BaseTest.platformType);
			ccp.previewBusinessWithAllDetails_POS(companyName, MobileNo, Email, State, city, Pincode, Area, StreetName,
					DoorName, VAT_No, GSTIN_No, Pan, TIN_No, Registration_No, loyaltyScheme, creditDays,
					creditLimit + ".00", initialOutshgghtanding + ".00", DocTitle);

			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createB2B_Business_withMandatoryDetails_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			ccp.createB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(companyName, BaseTest.platformType);
			ccp.previewBusinessWithMandatoryDetails_POS(companyName, MobileNo);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createB2B_Business_withExistingMobileNumber_andValidateErrorMessage(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			ccp.createB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnCustomerAddIcon();
			String companyName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			ccp.createB2B_BusinesswithMandatoryDetails(companyName1, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			ccp.MobileNoExistErrorMessageValidationForBusiness(BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void create_Inactive_B2B_Business_withAllDetails_andValidateSearch(String platformType) throws Exception {
 
		if (platformType.equalsIgnoreCase("android")) {
 
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String ALternativeMobileNo = wutil.generateRandomMobileNumber();
			String Email = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 6);
			String State = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 7);
			String city = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 8);
			String Pincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 9);
			String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 10);
			String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 11);
			String DoorName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 12);
			String Address = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 13);
			String Pan = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 14);
			String adhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 15);
			String loyaltyScheme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 16);
			String creditDays = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 17);
			String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 18);
			//String initialOutshgghtanding = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 19);
			String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 20);
			String filePath = "QuickImportExcelTemplate";
			String VAT_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 21);
			String GSTIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 22);
			String TIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 23);
			String Registration_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 24);
			ccp.createInactiveBusinessWithAllDetails_POS(companyName, MobileNo, ALternativeMobileNo, Email, State, city,
					Pincode, Area, StreetName, DoorName, Address, Pan, adhar, loyaltyScheme, creditDays, creditLimit,
		   DocTitle, filePath, VAT_No, GSTIN_No, TIN_No, Registration_No);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(companyName, platformType);
			ccp.previewInactiveBusinessWithAllDetails_POS(companyName, MobileNo, Email, State, city, Pincode, Area, StreetName,
					DoorName, VAT_No, GSTIN_No, Pan, TIN_No, Registration_No, loyaltyScheme, creditDays,
					creditLimit + ".00", DocTitle);
			clp.clickOnCustomerPreviewBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}
 
		else {
 
		}
	}
 
	@Parameters("platformType")
	@Test
	public void createAdvaceReceivedRecord_forB2B_Business_withAllDetails_andValidateSearch(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			ccp.createB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(companyName, BaseTest.platformType);
			ccp.previewBusinessWithMandatoryDetails_POS(companyName, MobileNo);
			ccp.advanceReceivedPaymentForCustomer();

			clp.clickOnCustomerBackIcon();

			clp.clickOnCustomerPreviewBackIcon();

			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();

			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createAdvaceReceivedRecord_forB2C_Customer_withAllDetails_andValidateSearch(String platformType)
			throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			// String Documents="doc";

			ccp.createCustomerWithMandatoryDetails(CustomerNAme, MobileNo);
			ccp.clickSaveIcon();
			//clp.clickOnCustomerPreviewBackIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
			ccp.previewCustomerWithMandatoryDetails_POS(CustomerNAme, MobileNo);
			ccp.advanceReceivedPaymentForCustomer();

			clp.clickOnCustomerBackIcon();

			clp.clickOnCustomerPreviewBackIcon();

			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();

			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void createAdvaceReceivedRecord_forB2C_CustomerWithoutPayment_EditandDoPayment_andValidateSearch(
			String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			// String Documents="doc";

			ccp.createCustomerWithMandatoryDetails(CustomerNAme, MobileNo);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
			ccp.previewCustomerWithMandatoryDetails_POS(CustomerNAme, MobileNo);
			ccp.clickOnAdvancePayButton();
			ccp.clickOnAdvanceAddIcon();
			ccp.netReceivaleHeaderValidation();
			int price = 1000;
			String netpaybleAmount = String.valueOf(price);
			ccp.enterDataNetReceivableTextField(netpaybleAmount);
			ccp.clickOnAdvanceRecevaleSaveIcon();
			clp.clickOnPaymentBackIcon();
			String advancePaidNo = ccp.fetchAdvanceReceivedNo();
			System.out.println("Advance Receivale number is " + advancePaidNo);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
			ccp.clickOnAdvancePayButton();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(advancePaidNo);
			ccp.clickOnSearchedAdvancePaidRecord(advancePaidNo);
			ccp.clickOnAdvanceDueButton();
			ccp.selectPaymentMode("Cash");
			ccp.tapCustomKeyboardKey("enter");
			String advancePaidNo1 = ccp.fetchAdvanceReceivedNo();
			System.out.println("Advance Receivale number is " + advancePaidNo1);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();

			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();

			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void validateErrorMessage_ForMandatoryFields_ForCustomer(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {
			String CustomerNAme = wutil.genearteRandomFirstname();
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			ccp.clickSaveIcon();
			ccp.mandatoryFieldValidationForCustomer(BaseTest.platformType, CustomerNAme);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void validateErrorMessage_ForMandatoryFields_ForBusiness(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {
			String CustomerNAme = wutil.genearteRandomFirstname();
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			ccp.clickSaveIcon();
			ccp.mandatoryFieldValidationForBusiness(BaseTest.platformType, CustomerNAme);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void deleteB2B_Business_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 22, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			ccp.createB2B_BusinesswithMandatoryDetails(companyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.deleteCustomer(companyName, BaseTest.platformType);
			clp.customerValidationAfterDelete(companyName, BaseTest.platformType, false);
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void deleteB2C_Customer_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);
			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			ccp.createCustomerWithMandatoryDetails(CustomerNAme, MobileNo);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.deleteCustomer(CustomerNAme, BaseTest.platformType);
			clp.customerValidationAfterDelete(CustomerNAme, BaseTest.platformType, false);
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void delete_Inactive_B2B_Business_andValidateSearch(String platformType) throws Exception {
 
		if (platformType.equalsIgnoreCase("android")) {
 
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(2);
			String companyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
			String ALternativeMobileNo = wutil.generateRandomMobileNumber();
			String Email = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 6);
			String State = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 7);
			String city = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 8);
			String Pincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 9);
			String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 10);
			String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 11);
			String DoorName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 12);
			String Address = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 13);
			String Pan = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 14);
			String adhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 15);
			String loyaltyScheme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 16);
			String creditDays = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 17);
			String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 18);
			
			String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 20);
			String filePath = "QuickImportExcelTemplate";
			String VAT_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 21);
			String GSTIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 22);
			String TIN_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 23);
			String Registration_No = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 21, 24);
			ccp.createInactiveBusinessWithAllDetails_POS(companyName, MobileNo, ALternativeMobileNo, Email, State, city,
					Pincode, Area, StreetName, DoorName, Address, Pan, adhar, loyaltyScheme, creditDays, creditLimit,
				 DocTitle, filePath, VAT_No, GSTIN_No, TIN_No, Registration_No);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(companyName, platformType);
			ccp.previewInactiveBusinessWithAllDetails_POS(companyName, MobileNo, Email, State, city, Pincode, Area, StreetName,
					DoorName, VAT_No, GSTIN_No, Pan, TIN_No, Registration_No, loyaltyScheme, creditDays,
					creditLimit + ".00", DocTitle);
			clp.clickOnCustomerPreviewBackIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(companyName);
			clp.selectCustomer(companyName, BaseTest.platformType);
			clp.deleteCustomer(companyName, BaseTest.platformType);
			clp.customerValidationAfterDelete(companyName, BaseTest.platformType, false);
			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}
 
		else {
 
		}
	}
 
	@Parameters("platformType")
	@Test
	public void editB2C_Customer_AndDeleteAddedDocument_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {
			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 0) + randomChracter;
			String LastrNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 1);
			String DateOfBirth = "05 October 2025";
			String Anniversary = "05 November 2025";
			String MobileNo = wutil.generateRandomMobileNumber();
			String ALternativeMobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 5);
			String Email = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 6);
			String State = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 7);
			String city = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 8);
			String Pincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 9);
			String Area = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 10);
			String StreetName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 11);
			String DoorName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 12);
			String Address = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 13);
			String Pan = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 14);
			String adhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 15);
			String loyaltyScheme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 16);
			// String referrerMobileNumber =
			// eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 19);
			String creditDays = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 17);
			String creditLimit = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 18);
			String initialOutshgghtanding = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 1, 19);
			String DocTitle = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 9, 20);
			String filePath = "QuickImportExcelTemplate";

			ccp.createCustomerWithAllDetails_POS(CustomerNAme, LastrNAme, DateOfBirth, Anniversary, MobileNo,
					ALternativeMobileNo, Email, State, city, Pincode, Area, StreetName, DoorName, Address, Pan, adhar,
					loyaltyScheme, creditDays, creditLimit, initialOutshgghtanding, DocTitle, filePath);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme + " " + LastrNAme);
			clp.selectCustomer(CustomerNAme + " " + LastrNAme, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme + " " + LastrNAme, BaseTest.platformType);
			ccp.clickEditCustomerIcon();
			ccp.delete_Documnet();
			Assert.assertTrue(ccp.isDocumentDeleted(DocTitle), "Document was NOT deleted successfully!");
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme + " " + LastrNAme);
			clp.selectCustomer(CustomerNAme + " " + LastrNAme, BaseTest.platformType);

			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void deleteAdvaceReceivedRecord_forB2C_Customer__andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			// String Documents="doc";

			ccp.createCustomerWithMandatoryDetails(CustomerNAme, MobileNo);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
			ccp.previewCustomerWithMandatoryDetails_POS(CustomerNAme, MobileNo);
			ccp.clickOnAdvancePayButton();
			ccp.clickOnAdvanceAddIcon();
			ccp.netReceivaleHeaderValidation();
			int price = 1000;
			String netpaybleAmount = String.valueOf(price);
			ccp.enterDataNetReceivableTextField(netpaybleAmount);
			ccp.clickOnAdvanceRecevaleSaveIcon();
			clp.clickOnPaymentBackIcon();
			String advancePaidNo = ccp.fetchAdvanceReceivedNo();
			System.out.println("Advance Receivale number is " + advancePaidNo);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnselectedCustomer(CustomerNAme, BaseTest.platformType);
			ccp.clickOnAdvancePayButton();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(advancePaidNo);
			clp.deleteAdvanceReceivedRecord(advancePaidNo, "Delete this Record", BaseTest.platformType);
			clp.customerValidationAfterDelete(advancePaidNo, BaseTest.platformType, false);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			clp.selectCustomer(CustomerNAme, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();

			dbp.clickOnMenu();
			dbp.signoutJbApp();
		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void verifyCateforySortingFunctionalityTest(String platformType) {
		if (platformType.equalsIgnoreCase("android")) {

			// click to signin button
			sp.clickOnSignInBtn();

			// click on menu button
			dbp.clickOnMenu();

			// scroll to category feature and click on that
			dbp.clickOnCustomerFeature();

			// verify sorting functionality
			clp.validateSortingCategoryRecordA_zORZ_A();

			clp.clickOnCustomerBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
		} else {

		}
	}

	@Parameters("platformType")
	@Test
	public void Map_a_ProductToB2C_Customer_With_Discount_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			String randomChracter1 = wutil.randomString(2);
			int unitprice = wutil.random();

			String productcode = unitprice + randomChracter1.toString();
			String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);

			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, category, unitprice); // pcp.clickOnSaveIcon();
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();
			// click on back icon from product list screen
			plp.clickOnProductBackIcon();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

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

			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void Map_a_ProductToB2B_Business_With_Discount_andValidateSearch(String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			String randomChracter1 = wutil.randomString(2);
			int unitprice = wutil.random();

			String productcode = unitprice + randomChracter1.toString();
			String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);

			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, category, unitprice); // pcp.clickOnSaveIcon();
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();
			// click on back icon from product list screen
			plp.clickOnProductBackIcon();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CompanyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			// String Documents="doc";

			ccp.createB2B_BusinesswithMandatoryDetails(CompanyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CompanyName);
			clp.selectCustomer(CompanyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(CompanyName, BaseTest.platformType);
			ccp.previewBusinessWithMandatoryDetails_POS(CompanyName, MobileNo);
			ccp.clickOnCustomerDiscountButton();
			ccp.clickOnDiscountAddIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 0);
			String schemediscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 1);
			ccp.newCustomer_Discount(CompanyName, productname, discountRule, schemediscountRule);
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(discountRule);
			ccp.verifyCreatedCustomerDiscount(discountRule, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();

			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CompanyName);
			clp.selectCustomer(CompanyName, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();

			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void Map_a_ProductToB2C_Customer_With_Discount_AndDeleteMappedProduct_andValidateErrorMessage(
			String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			String randomChracter1 = wutil.randomString(2);
			int unitprice = wutil.random();

			String productcode = unitprice + randomChracter1.toString();
			String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);

			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, category, unitprice); // pcp.clickOnSaveIcon();
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();
			// click on back icon from product list screen
			plp.clickOnProductBackIcon();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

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

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			plp.searchProduct(productname);
			plp.deleteproduct(productname);
			plp.productValidationAfterDelete(productname, BaseTest.platformType, false);
			plp.clickOnProductBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void Map_a_ProductToB2B_Business_With_Discount_AndDeleteMappedProduct_andValidateErrorMessage(
			String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			String randomChracter1 = wutil.randomString(2);
			int unitprice = wutil.random();

			String productcode = unitprice + randomChracter1.toString();
			String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);

			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, category, unitprice); // pcp.clickOnSaveIcon();
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();
			// click on back icon from product list screen
			plp.clickOnProductBackIcon();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CompanyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			// String Documents="doc";

			ccp.createB2B_BusinesswithMandatoryDetails(CompanyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CompanyName);
			clp.selectCustomer(CompanyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(CompanyName, BaseTest.platformType);
			ccp.previewBusinessWithMandatoryDetails_POS(CompanyName, MobileNo);
			ccp.clickOnCustomerDiscountButton();
			ccp.clickOnDiscountAddIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 0);
			String schemediscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 1);
			ccp.newCustomer_Discount(CompanyName, productname, discountRule, schemediscountRule);
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(discountRule);
			ccp.verifyCreatedCustomerDiscount(discountRule, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();

			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CompanyName);
			clp.selectCustomer(CompanyName, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			plp.searchProduct(productname);
			plp.deleteproduct(productname);
			plp.productValidationAfterDelete(productname, BaseTest.platformType, false);
			plp.clickOnProductBackIcon();
			dbp.clickOnMenu();

			dbp.signoutJbApp();

		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void Map_a_ProductToB2B_Business_With_Discount_AndEditMappedProduct_andValidateErrorMessage(
			String platformType) throws Exception {

		if (platformType.equalsIgnoreCase("android")) {

			sp.clickOnSignInBtn();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			String randomChracter1 = wutil.randomString(2);
			int unitprice = wutil.random();

			String productcode = unitprice + randomChracter1.toString();
			String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);

			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, category, unitprice); // pcp.clickOnSaveIcon();
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();
			// click on back icon from product list screen
			plp.clickOnProductBackIcon();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnBusinessCustomerSection();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);

			String CompanyName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 20, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();

			// String Documents="doc";

			ccp.createB2B_BusinesswithMandatoryDetails(CompanyName, MobileNo, BaseTest.platformType);
			ccp.clickSaveIcon();
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CompanyName);
			clp.selectCustomer(CompanyName, BaseTest.platformType);
			clp.clickOnselectedCustomer(CompanyName, BaseTest.platformType);
			ccp.previewBusinessWithMandatoryDetails_POS(CompanyName, MobileNo);
			ccp.clickOnCustomerDiscountButton();
			ccp.clickOnDiscountAddIcon();

			String discountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 0);
			String schemediscountRule = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 27, 1);
			ccp.newCustomer_Discount(CompanyName, productname, discountRule, schemediscountRule);
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(discountRule);
			ccp.verifyCreatedCustomerDiscount(discountRule, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();

			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CompanyName);
			clp.selectCustomer(CompanyName, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();

			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			plp.searchProduct(productname);
			plp.clickOnSearchedProduct(productname);

			String randomChracter2 = wutil.randomString(2);
			int unitprice1 = wutil.random();

			String category1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);

			String productname1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter2;
			ppp.clickEditicon();
			pcp.editProductWithMandatoryDetails(productname1, category1, unitprice1);
			pcp.clickOnBackIconInProductPreview();
			plp.searchProduct(productname1);
			plp.clickOnProductBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();

		}

		else {

		}
	}

	@Parameters("platformType")
	@Test
	public void Map_a_ProductToB2C_Customer_With_Discount_AndEditMappedProduct_andValidateErrorMessage(
			String platformType) throws Exception {
 
		if (platformType.equalsIgnoreCase("android")) {
 
			sp.clickOnSignInBtn();
 
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			String randomChracter1 = wutil.randomString(2);
			int unitprice = wutil.random();
 
			String productcode = unitprice + randomChracter1.toString();
			String category = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);
 
			String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter1;
			pcp.newproductCreationWithMandatoryDetails(productname, productcode, category, unitprice); // pcp.clickOnSaveIcon();
			// click on backicon in product preview screen
			pcp.clickOnBackIconInProductPreview();
			// click on back icon from product list screen
			plp.clickOnProductBackIcon();
			// click on menu button
			dbp.clickOnMenu();
			dbp.clickOnCustomerFeature();
			clp.clickOnCustomerAddIcon();
			String randomChracter = wutil.randomString(3);
 
			String CustomerNAme = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Customer", 2, 0) + randomChracter;
			String MobileNo = wutil.generateRandomMobileNumber();
 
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
			ccp.newCustomer_Discount(CustomerNAme, productname, discountRule, schemediscountRule);
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(discountRule);
			ccp.verifyCreatedCustomerDiscount(discountRule, BaseTest.platformType);
			clp.clickOnCustomerBackIcon();
			clp.clickOnCustomerPreviewBackIcon();
 
			clp.clickOnCustomerSearchIcon();
			clp.enterDataIntoSearchBarField(CustomerNAme);
			plp.clickOnProductBackIcon();
 
			dbp.clickOnMenu();
			dbp.clickOnProductFeature(BaseTest.platformType);
			plp.searchProduct(productname);
			plp.clickOnSearchedProduct(productname);
 
			String randomChracter2 = wutil.randomString(2);
			int unitprice1 = wutil.random();
 
			String category1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 2, 3);
 
			String productname1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter2;
			ppp.clickEditicon();
			pcp.editProductWithMandatoryDetails(productname1, category1, unitprice1);
			pcp.clickOnBackIconInProductPreview();
			plp.searchProduct(productname1);
			plp.clickOnProductBackIcon();
			dbp.clickOnMenu();
			dbp.signoutJbApp();
 
		}
 
		else {
 
		}
	}
 

	@Test
	public void verifyCreatingCustomerWithSynchronzeContact_SearchValidation() {
		sp.clickOnSignInBtn();

		dbp.clickOnMenu();
		dbp.clickOnCustomerFeature();
		clp.createCustomerWithSynchronizeContact();
		clp.clickOnCustomerBackIcon();
		// clp.clickOnCustomerBackIcon();
		dbp.clickOnMenu();
		dbp.signoutJbApp();

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
//		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
//
//		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		
		DashboardPage.forceStopApp(putil.getPropertyFileData("udid", IpathConstant.propertyFIlepath),
				putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		ApplicationState state =
			    ((AndroidDriver) DriverManager.getMobileDriver())
			        .queryAppState(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(POS_CustomerTest.class).info("App state after force-stop: " + state);
	}

}
