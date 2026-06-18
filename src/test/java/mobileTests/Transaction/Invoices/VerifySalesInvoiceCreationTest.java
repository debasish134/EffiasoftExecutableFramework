package mobileTests.Transaction.Invoices;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.Departments.DepartmentCreationPage;
import mobilePages.Master.Departments.DepartmentListPage;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VerifySalesInvoiceCreationTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();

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
	ProductListPage pls;
	CustomerListPage clp;
	CustomerCreationPage crp;
	InvoiceBillingPage ibp;
	InvoiceCompletedPage invcp;
	InvoiceListPage invlp;

	@BeforeMethod
	public void before() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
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

		pls = new ProductListPage();

		clp = new CustomerListPage();
		crp = new CustomerCreationPage();

		ibp = new InvoiceBillingPage();

		invcp = new InvoiceCompletedPage();

		invlp = new InvoiceListPage();
	}

	@Test()
	public void validateSalesInvoiceCreationTest() {
		//RetryAnalyser.setRetryCount(1);
		// click to signin button
		sp.clickOnSignInBtn();

		// click on menu button
		dbp.clickOnMenu();

		// scroll to category feature and click on that
		dbp.clickOnProductCategoriesFeature();

		// click on add icon from category list screen
		pclp.clickOnCategoryAddIcon();

		// validate category name header
		pccp.categoryNameHeaderValidation();

		String productcategoryname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Category", 1, 1)
				+ wutil.randomString(2);
		// eutil.writeDataToNextRow("scriptdata", IpathConstant.excelFIlepath,
		// productcategoryname, 1);
		// String recentcategoryName=eutil.readLastData("scriptdata",
		// IpathConstant.excelFIlepath, 1);

		// enter category name into category text field
		pccp.enterDataIntoCategorynameField(productcategoryname);

		// Validate discount name header validation
		pccp.discountNameHeaderValidation();

		// click on discount dropdown
		pccp.clickDiscountNameDropdown();

		// Select an option frmo the discount dropdown
		String categorydiscount = "25% Discount";

		// Extract only the number before the '%' symbol
		String catpercentageValue = categorydiscount.split("%")[0];

		// Convert to integer
		int catdiscount = Integer.parseInt(catpercentageValue);

		pccp.selectDiscountDropdownoption(categorydiscount);

		// validate description header text
		pccp.descrriptionHeaderValidation();

		// Enter data into description text field
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
		String catdescription = wutil.randomString(3);
		pccp.enterDataIntoDescriptionField(catdescription);

		// click on save icon
		pccp.clickProductCategorySaveIcon();

		// click on back icon from product category screen
		pclp.clickOnCategoryBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// scroll to brand feature and click on that
		dbp.clickOnProductBrandsFeature(BaseTest.platformType);

		// click onn brand Add icon
		pbrlp.clickOnBrandAddIcon();

		// validate brand name header
		pbrcp.brandNameHeaderValidation();

		String productBrandname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "brand", 1, 1)
				+ wutil.randomString(2);
		// eutil.writeDataToNextRow("scriptdata", IpathConstant.excelFIlepath,
		// productBrandname, 2);
		// String recentBrandName=eutil.readLastData("scriptdata",
		// IpathConstant.excelFIlepath, 2);

		// Enter data into brand name text field
		pbrcp.enterDataIntoBrandnameField(productBrandname);

		// Validate Manufacturer header
		pbrcp.manufacturerHeadertextValidation();

		// Enter data into manufacturer field
		String manufacturerName = wutil.randomString(3);
		pbrcp.enterDataIntoManufacturerField(manufacturerName);

		// Validate discount name header validation
		pbrcp.discountNameHeaderValidation();

		// click on discount dropdown
		pbrcp.clickDiscountNameDropdown();

		// Select discount option from dropdown
		String branddiscount = "10% Discount";

		// Extract only the number before the '%' symbol
		String brandpercentageValue = branddiscount.split("%")[0];

		// Convert to integer
		int brnddiscount = Integer.parseInt(brandpercentageValue);
		pbrcp.selectDiscountDropdownoption(branddiscount);

		// validate description header text
		pbrcp.descrriptionHeaderValidation();

		// Enter description into description text field
		String branddescription = wutil.randomString(3);
		pbrcp.enterDataIntoDescriptionField(branddescription);

		// click on save icon
		pbrcp.clickProductBrandSaveIcon();

		// click on back icon
		pbrlp.clickOnBrandBackIcon();

		// click on menu icon
		dbp.clickOnMenu();

		// scroll to department feature and click on that
		dbp.clickOnDepartmentFeature(BaseTest.platformType);

		// click on department creation add icon
		dlp.clickOnDepartmentAddIcon();

		// Validate department name header
		dcp.departmentHeaderValidation(BaseTest.platformType);

		// Enter department name into text field
		String productDepartmentname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "department", 1, 1)
				+ wutil.randomString(2);
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath,
		// productDepartmentname, 3);
		dcp.enterDataIntoDepartmentnameField(productDepartmentname);

		// discount header validation
		dcp.discountNameHeaderValidation();

		// click on discount dropdown
		dcp.clickDiscountNameDropdown();

		// select an option from discount dropdown
		String departmentdiscount = "30% Discount";
		dcp.selectDiscountDropdownoptionValue(departmentdiscount);

		// Extract only the number before the '%' symbol
		String deptpercentageValue = departmentdiscount.split("%")[0];

		// Convert to integer
		int deptdiscount = Integer.parseInt(deptpercentageValue);

		// description header validation
		dcp.descrriptionHeaderValidation();

		// enter department description
		String departmentdesc = wutil.randomString(3);
		dcp.enterDataIntoDescriptionField(departmentdesc);

		// click on department save icon
		dcp.clickDepartmentSaveIcon();

		// click on back icon from department list screen
		dlp.clickOnDepartmentBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// click on product feature
		dbp.clickOnProductFeature(BaseTest.platformType);

		// create an product with all details
		String desc = "good quality product";
		//int unitprice = wutil.random();
		int unitprice = 100;
		// Final invoice amount after discount int brndDiscount =
//		 Integer.parseInt(branddiscount); //categorydiscount int catDiscount =
//		 Integer.parseInt(categorydiscount); //departmentdiscount int deptDiscount =
//		  Integer.parseInt(departmentdiscount);

		

		String randomChracter = wutil.randomString(2);
		String productcode = unitprice + randomChracter.toString();
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, productcode,
		// 6);
		String productname = eutil.fetchExcelData(IpathConstant.excelFIlepath, "product", 1, 1) + randomChracter;
		// eutil.writeDataToNextRow("data", IpathConstant.excelFIlepath, productname,
		// 0);
		
		
		//Uncomment this 
		//pcp.productCreationWithAllDetails(productname, productcode, unitprice, productcategoryname, productBrandname,
			//	productDepartmentname, desc, "BUY", "Standard Purchase Price");
		
		
		
		pcp.clickOnSaveIcon();

		// click on backicon in product preview screen
		pcp.clickOnBackIconInProductPreview();

		// click on back icon from product list screen
		pls.clickOnProductBackIcon();
		
		int appliedDiscount;
		if (brnddiscount > 0) {
			appliedDiscount = brnddiscount;
		} else if (catdiscount > 0) {
			appliedDiscount = catdiscount;
		} else {
			appliedDiscount = deptdiscount;
		} // int appliedDiscount =
		//Integer.parseInt(branddiscount);
		//double expectedFinalPrice = unitprice - ((unitprice * appliedDiscount) / 100.0);
		int expectedFinalPrice=unitprice-appliedDiscount;
		String actualInvoiceAmnt = String.valueOf(expectedFinalPrice);

		// click on menu icon
		dbp.clickOnMenu();

		// click on customer feature
		dbp.clickOnCustomerFeature();

		// click on customer add icon
		clp.clickOnCustomerAddIcon();
		
		String firstName = wutil.genearteRandomFirstname();
		String lastName =wutil.genearteRandomLastname();
		String CustomermobileNo =wutil.generateRandomMobileNumber();
		String CustomerAlternativemobileNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 12);
		String Email = wutil.generateRandomEmail();
		String Customerpincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 9);
		String CustomerArea = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 8);
		String CustomerStreet = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 10);
		String CustomerDoorNo = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 11);
		String CustomerAddress = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 13);
		String CustomerPAN = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 14);
		String CustomerAAdhar = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 7);
		//String Customerpincode = eutil.fetchExcelData(IpathConstant.excelFIlepath, "consumer", 1, 9);
		String expectedDate = "30 May 2024";
		String expectedDate1 = "30 May 2026";
		String state="Telangana";
		String city="Hyderabad";
		
		//create customer with mandatory details
		crp.createCustomerWithAllDetails(firstName, lastName, expectedDate, expectedDate1, CustomermobileNo,CustomerAlternativemobileNo,Email,state,city,Customerpincode,
				CustomerArea,CustomerStreet,CustomerDoorNo,CustomerAddress,CustomerPAN,CustomerAAdhar);
		

		
		crp.clickSaveIcon();
		clp.clickOnCustomerBackIcon();

		// click on Invoice iocn in dashboard screen
		dbp.clickOnInvoice();

		// Add product into cart
		ibp.clickOnProductSearchIcon();
		ibp.enterDataProductSearchiconField(productcode);
		//wutil.scrollToElementByText(productname, DriverManager.getMobileDriver());
		ibp.addProductIntoCart(productname,BaseTest.platformType);
		
		
		//fetch product price and do validation
		String purchaseinvoicePrice = ibp.fetchPurchaseInvoicePrice(BaseTest.platformType);
		
		try {
			Assert.assertEquals(actualInvoiceAmnt, purchaseinvoicePrice);
			BaseTest.getLogger(VerifySalesInvoiceCreationTest.class).info(className+"-"+"Product price and purchase invoice price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"product price and purchase invoice price mismatch",e);
			throw e;
		}

		// Add product into checkout screen
		ibp.clickOnProductCheckoutIcon();

		// click on checkout icon in modify screen
		ibp.clickOnProductCheckoutIconInModifyScreen();

		// search customer
		// String cusName=eutil.readLastData("scriptdata", IpathConstant.excelFIlepath,
		// 4);
		ibp.enterDataIntocustomerSearchBarField(CustomermobileNo);
		ibp.clickOnSearchedCustomer(CustomermobileNo,BaseTest.platformType);

		// Complete the payment
		ibp.selectPaymentMode("Cash",BaseTest.platformType);
		// ibp.clickOnPaymentEnterIconWithTap();
		ibp.tapCustomKeyboardKey("enter");
		
		//joining bonus validation
		//ibp.joiningBonus(actualInvoiceAmnt);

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

		// click on search icon and search created invoice
		invlp.clickOnSearchIcon();
		invlp.enterDataIntoSearchbarField(invNo);

		// Click on back icon
		invlp.clickOnInvoiceBackIcon();

		// click on menu
		dbp.clickOnMenu();

		// Signout JB
		dbp.signoutJbApp();
		wutil.threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));

	}

	@AfterMethod(alwaysRun = true)
	public void after() {
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
	}
}
