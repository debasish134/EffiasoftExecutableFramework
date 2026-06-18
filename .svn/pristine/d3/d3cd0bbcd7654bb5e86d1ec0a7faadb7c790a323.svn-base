package webTests.Transaction.Invoice;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.HomePagee;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;
import webPages.Home.Master.ProductManagement.Products.ProductListPage;
import webPages.Home.Transaction.SalesManagement.Salesinvoice.InvoiceCreationPage;
import webPages.Home.Transaction.SalesManagement.Salesinvoice.InvoiceListPage;
import webPages.Login.LoginPage;
import webPages.SalesManagement.ConsumerCustomer.CustomerPage;
import webTests.LoyaltyTypes.LoyaltyTypeConfigurationTest;

public class CreateSalesInvoiceWithNewProductAndCustomerTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	LoginPage loginpage;
	HomePagee homePage;
	PropertyFileUtility propertyFileUtility;
	WebDriverUtility webDriverUtility;
	ExcelFileUtility eutil;
	CustomerPage customerPage;
	ProductListPage productListPage;
	ProductCreationPage productCreationPage;
	InvoiceListPage invoiceListPage;
	InvoiceCreationPage InvoiceCreationPage;
	int time;
	@BeforeMethod
	public void logInToApp() {
		propertyFileUtility = new PropertyFileUtility();
		webDriverUtility = new WebDriverUtility();
		loginpage = new LoginPage();
		homePage = new HomePagee();
		eutil=new ExcelFileUtility();
		customerPage=new CustomerPage();
		productListPage=new ProductListPage();
		productCreationPage=new ProductCreationPage();
		invoiceListPage=new InvoiceListPage();
		InvoiceCreationPage=new InvoiceCreationPage();
		
		
		String timeInString = propertyFileUtility.getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
		time=Integer.parseInt(timeInString);
		String LoginpageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(propertyFileUtility.getPropertyFileData("loginpageUrl", IpathConstant.propertyFIlepath),
				LoginpageUrl);
		
		//get username from config file
		String USERNAME = propertyFileUtility.getPropertyFileData("username", IpathConstant.propertyFIlepath);
		//get password from config file
		String PASSWORD = propertyFileUtility.getPropertyFileData("BOpassword", IpathConstant.propertyFIlepath);
		
		//login to App
		loginpage.login(USERNAME, PASSWORD);
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class)
				.info(className + "Back office logIn happen successfully ");
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);
		

	}

	@Test
	public void verifySalesInvoiceCreationWithNewProductAndCustomer() throws IOException {
		
		String CustomerNm = webDriverUtility.genearteRandomLastname();
		String phoneNO = WebDriverUtility.generateRandomMobileNumber();
		String name = webDriverUtility.genearteRandomFirstname();
		String middlename =eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 2);
		String workphoneNo = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 4);
		String AltPhoneNumber = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 12);
		String AlternateemailId = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 6);
		String AdharNo = eutil.getNumericCellData(IpathConstant.excelFIlepath, "consumer", 1, 7, 12);
		String panN0 = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 14);
		String Area = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 8);
		String pincode = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 9);
		String street = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 10);
		String door = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 11);
		String address = eutil.getExcelData(IpathConstant.excelFIlepath,"consumer", 1, 13);
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);
		String HomepageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(propertyFileUtility.getPropertyFileData("HomepageUrl",IpathConstant.propertyFIlepath), HomepageUrl);
		homePage.TransactionsalesMangement("Customers - Consumer");
		Reporter.log("Consumer-customer-clicked",true);
		try {
			customerPage.newCustomerDetails(CustomerNm,phoneNO,name,middlename,workphoneNo,AltPhoneNumber,AlternateemailId,
					AdharNo,panN0,Area,pincode,street,door,address);
			BaseTest.getLogger(CreateSalesInvoiceWithNewProductAndCustomerTest.class).info(className+"-"+"customer created with all details");
		} catch (IOException e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to create customer");
			throw e;
			
		}
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);
		
		//click on menu icon
		homePage.clickOnMenu();
		//homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);

		//click on master option
		//webDriverUtility.frameByIndex(2);
		homePage.selectMenuOption("Transaction");
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		homePage.selectMenuOption("Masters");
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Master option clicked successfully ");
		homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);

		//expand menu featur
		homePage.expandOptionsFromMenu("Product Management");
		homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);

		//click on product from product management
		homePage.TransactionsalesMangement("Products");
		homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);
		
		//click on product creation add icon
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		productListPage.clickProductAddIcon();
		
		//select option
		productListPage.selectProductCreationOption("Add Product");
		
		//homePage.waitForLoaderToDisappear(DriverManager.getWebDriver(), time);

		//click on category dropdown
		productCreationPage.clickProductCategoryDropdown();
		
		//select category from the dropdown
		productCreationPage.selectProductCategoryOption("Default");
		
		//enter data into product code field
		String productCode = WebDriverUtility.generateRandomProductCode();
		productCreationPage.enterDataIntoProductCodeField(productCode);
		
		//enter product name
		String productName = webDriverUtility.getRandomDishName();
		productCreationPage.enterDataIntoProductNameField(productName);
		
		//click on unit dropdown and select unit 
		productCreationPage.clickProductUnitDropdown("Each");
		//productCreationPage.selectProductCategoryOption("Each");
		productCreationPage.selectProductUnitOption("Each");
		
		
		//enter product price
		int productPrice = webDriverUtility.random();
		productCreationPage.enterDataIntoProductPriceField(productPrice);
		
		//click on save icon
		productCreationPage.clickOnSaveicon();
		
		//click on menu
		homePage.clickOnMenu();

		//click on sales invoice feature
		homePage.selectMenuOption("Masters");
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		homePage.selectMenuOption("Transaction");
		homePage.TransactionsalesMangement("Sales Invoices");
		
		//click on invoice add icon
		invoiceListPage.clickInvoiceAddIcon();
		InvoiceCreationPage.clickCustomerSelectionDropdown();
		InvoiceCreationPage.selectCustomerFromDropdownOption(phoneNO);
		
		

		
		
	}

	@AfterMethod(alwaysRun = true)
	public void logOut() {
		homePage.logout_JB_BO();
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class)
				.info(className + "Back office logout happen successfully ");

	}

}
