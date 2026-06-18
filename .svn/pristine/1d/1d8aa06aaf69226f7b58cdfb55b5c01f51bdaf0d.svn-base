package mobilePages.Master.Customers;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.github.javafaker.Faker;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class CustomerCreationPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	DashboardPage dbp= new DashboardPage();

	// customer business toggle btn
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/swtch_b2c")
	private WebElement businessToggleBtn;

	// Custmer first name
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='First name']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='title-label' and @label='First Name']")
	private WebElement customerFirstNameHeader;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Company Name']")
	private WebElement companyNameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_organization_name\"]")
	private WebElement companyNameTextField;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_first_name']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeTextField[1]")
	private WebElement customerFirstNameTextField;

	// customer lastname
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Last name']")
	private WebElement customerLastNameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_last_name']")
	private WebElement customerLastNameTextField;

	// Date of Birth calander
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Date of Birth']")
	private WebElement customerDOBHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imageButton")
	private WebElement dOBCalanderIcon;
	// @AndroidFindBy(id = "android:id/prev")private WebElement calanderbackicon;
	@AndroidFindBy(id = "android:id/button1")
	private WebElement calanderPoupOkIcon;

	// Anniversary date Calander
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Anniversary']")
	private WebElement customerAnniversaryHeader;
	@AndroidFindBy(xpath = "(//android.widget.ImageButton[@resource-id='cloud.effiasoft.justbillingstd:id/imageButton'])[2]")
	private WebElement anniversaryCalanderIcon;

	// Contact Information
	// Mobile No
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Mobile No']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='title-label' and @label='Mobile No']")
	private WebElement customerMobileNoHeaderEle;

	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"])[1]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[4]/XCUIElementTypeTextField[1]")
	private WebElement customerMobileNoTextField;
	String mobileNumber = "Mobile No";

	// Alternate Mobile No
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Alternative Phone No']")
	private WebElement customerAlternateMobileNoHeader;
	@AndroidFindBy(xpath = "(//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"])[2]")
	private WebElement customerAlternateMobileNoTextField;

	// Customer Email Field
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Email\")")
	private WebElement customerEmailNoHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_email\"]")
	private WebElement customerEmailTextField;

	// Address Information

	// State
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='State']")
	private WebElement customerStateHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_customer_state")
	private WebElement customerStateDropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement stateSearchIcon;

	// City
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='City']")
	private WebElement customerCityHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_customer_city")
	private WebElement customerCityDropdown;

	// Pincode
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Pincode']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Pincode\"]")
	private WebElement customerPincodeHeader;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_pincode']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value=\"Pincode\"]")
	private WebElement customerPincodeTextField;

	// Area
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Area']")
	private WebElement customerAreaHeader;
	@AndroidFindBy(xpath = "//android.widget.AutoCompleteTextView[@resource-id='cloud.effiasoft.justbillingstd:id/auto_cmplt_customer_area']")
	private WebElement customerAreaTextField;

	// Street name
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Street Name']")
	private WebElement customerSTNameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_st']")
	private WebElement customerSTNameTextField;

	// Door No
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Door No']")
	private WebElement customerDoorNoHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_door']")
	private WebElement customerDoorNoTextField;

	// Address
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Address']")
	private WebElement customerAddressHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_address']")
	private WebElement customerAddressTextField;

	// Registration Information

	// PAN No
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='PAN']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"PAN\"]")
	private WebElement customerPANHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_pan']")
	@iOSXCUITFindBy(xpath = "(//XCUIElementTypeTextField[@value=\" \"])[2]")
	private WebElement customerPANTextField;

	// Aadhar No
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Aadhaar']")
	private WebElement customerAadhaarHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_aadhar']")
	private WebElement customerAadhaarTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Loyalty Scheme\"]")
	private WebElement loyalty_SchemeDropdownHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_loyalty_type")
	private WebElement loyalty_SchemeDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement searchBar;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	private WebElement select_LoyaltySchemeDropdownValue;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Referrer Mobile Number\"]")
	private WebElement referal_MobileNoHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]")
	private WebElement referal_MobileNoTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Credit days\"]")
	private WebElement creditDays_Header;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_credit_days\"]")
	private WebElement creditDays_TextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Credit Limit\"]")
	private WebElement creditLimits_Header;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_credit_limit\"]")
	private WebElement creditLimits_TextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Initial Outstanding\"]")
	private WebElement initialOutStanding_Header;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_initial_outstanding\"]")
	private WebElement initialOutStanding_TextField;

	// Document
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Document(s)']")
	private WebElement customerDocumentHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_document")
	private WebElement customerDocumentBTN;
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement allowDocumentUploadPermission;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgDelete")
	private WebElement delete_Doc_Icon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement yesBtnOfDelete;

	// popup Allow button
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
	private WebElement allowBTN;

	// Document Screen
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Title']")
	private WebElement customerTitleHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_document_title\"]")
	private WebElement customerTitleTextField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_open_document")
	private WebElement uploadDocumentBtn;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Add']")
	private WebElement customerDocumentAddHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_two")
	private WebElement uploadDocumentAddBtn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_open_document")
	private WebElement selectDocumentFile;

	// Save icon
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_customer_save_icon")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SAVE']")
	private WebElement customerSaveIcon;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement saveButton;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"Customer Name\"]")
	private WebElement customerNameHeader;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField[1]")
	private WebElement customerNameTextField;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"Customer Mobile No\"]")
	private WebElement customerMobileNoHeader;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField[2]")
	private WebElement customerMobileNoTextFieldEle;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement addNewCustomerSaveBtn;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Done\"]")
	private WebElement doneButton;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Return\"]")
	private WebElement returnButton;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"Area\"]")
	private WebElement area;

	@iOSXCUITFindBy(xpath = "(//XCUIElementTypeTextField[@value=\" \"])[2]")
	private WebElement areaText;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_customer_edit_icon")
	private WebElement editIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_Business_Info")
	private WebElement business_InforSection;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"VAT No\"]")
	private WebElement vatNumberHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_vat\"]")
	private WebElement vatNumberTextField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"GSTIN\"]")
	private WebElement gstin_NumberHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_gst\"]")
	private WebElement gstinNumberTextField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"TIN\"]")
	private WebElement tin_NumberHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_tin\"]")
	private WebElement tinNumberTextField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Registration No\"]")
	private WebElement registration_NumberHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_reg_no\"]")
	private WebElement registrationNumberTextField;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_organization_name\"]")
	private WebElement getCompanyName;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]")
	private WebElement getMobileNumber;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_email\"]")
	private WebElement getEmail;
	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id=\"cloud.effiasoft.justbillingstd:id/spn_customer_state\"]")
	private WebElement getState;
	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id=\"cloud.effiasoft.justbillingstd:id/spn_customer_city\"]")
	private WebElement getCity;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_pincode\"]")
	private WebElement getPincode;
	@AndroidFindBy(xpath = "//android.widget.AutoCompleteTextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/auto_cmplt_customer_area\"]")
	private WebElement getArea;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_st\"]")
	private WebElement getStreetName;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_door\"]")
	private WebElement getDoorNumber;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_vat\"]")
	private WebElement getVATNumber;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_gst\"]")
	private WebElement getGSTIN;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_pan\"]")
	private WebElement getPANNumber;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_tin\"]")
	private WebElement getTINNumber;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_reg_no\"]")
	private WebElement getRegistrationNumber;
	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id=\"cloud.effiasoft.justbillingstd:id/spn_loyalty_type\"]")
	private WebElement getLoyalty;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_credit_days\"]")
	private WebElement getCreditDays;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_credit_limit\"]")
	private WebElement getCreditLimit;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_initial_outstanding\"]")
	private WebElement getInitialOutstanding;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_title\"]")
	private WebElement getDocumentName;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_customer_active")
	private WebElement active;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_first_name\"]")
	private WebElement getCustomerFirstName;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]")
	private WebElement getCustomerMobilenumber;

//Advance Received Payment
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_pay_customer_due")
	private WebElement advancePayButton;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_receive_due")
	private WebElement advanceDueButton;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_advance")
	private WebElement advancePayAddIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	private WebElement discountAddIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/headerTxtView")
	private WebElement netReceivableHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_net_receivable\"]")
	private WebElement netReceivableTextField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_advance_received_save")
	private WebElement netReceivaleSaveIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_header")
	private WebElement advancePaidNo;
	@AndroidFindBy(id = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/edt_gateway_amount\")")
	private WebElement enterAmount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_discount_customer")
	private WebElement customer_Discount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_product")
	private WebElement product_Dropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement product_SearchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_discount_rule")
	private WebElement discountRule_Dropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_schema_discount_rule")
	private WebElement schemeDiscountRule_Dropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_customer_discount_save")
	private WebElement customerDiscountSaveButton;

	// Customer Name in New Customer Discount Screen
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer']")
	private WebElement customerNameInDiscount;

	// Advance Received search icon
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	private WebElement advanceReceivedSearchIcon;

	// Advance Received search bar
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	private WebElement advanceReceivedSearchBar;
	// Advance Received Record
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_header")
	private WebElement advanceReceivedRecord;

	// Advance Received due settlement icon
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_due_settlement")
	private WebElement dueSettlementButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_sub_item")
	private WebElement balanceDueAmnt;

	public CustomerCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// created By Debasish on 10/12/2025
	public String fetchbalanceDuePrice(String platform) {

		if (platform.equalsIgnoreCase("android")) {
			try {
				String price = getAttributeValue(balanceDueAmnt, DriverManager.getMobileDriver(), TIMEOUT, "text");

				// remove everything except number
				String amount = price.replaceAll("[^0-9.]", "");
				// Remove "Invoice# " prefix if present
				// String cleanedPrice = price.replace(".00", "").trim();
				if (amount.endsWith(".00")) {
					amount = amount.replace(".00", "");
				}

				BaseTest.getLogger(InvoiceCompletedPage.class)
						.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
				return amount;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
				return null;
			}
		} else {
			try {

				WebElement totalPrice = DriverManager.getMobileDriver()
						.findElement(By.xpath("(//XCUIElementTypeStaticText[starts-with(@name, '₹ ')])[2]"));
				String price = totalPrice.getText();

				// remove everything except number
				String amount = price.replaceAll("[^0-9.]", "");
				// Remove "Invoice# " prefix if present
				// String cleanedPrice = price.replace(".00", "").trim();
				if (amount.endsWith(".00")) {
					amount = amount.replace(".00", "");
				}

				BaseTest.getLogger(InvoiceCompletedPage.class)
						.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
				return amount;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
				return null;
			}
		}
	}

	// Created by debasish on 09/12/2025
	public void clickOnAdvanceReceivedDueSettlementicon() {
		try {
			clickCustom(dueSettlementButton, "dueSettlementButton ", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "dueSettlementButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "dueSettlementButton failed to click", e);
			throw e;
		}
	}

	// Created by debasish on 09/12/2025
	public void clickOnAdvanceReceivedSearchicon() {
		try {
			clickCustom(advanceReceivedSearchIcon, "advanceReceivedSearchIcon Button", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Advance Pay search Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "advanceReceivedSearchIcon failed to click", e);
			throw e;
		}
	}

	// Created by debasish on 09/12/2025
	public void clickOnAdvanceReceivedRecord() {
		try {
			clickCustom(advanceReceivedRecord, "advanceReceivedRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "advanceReceivedRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "advanceReceivedRecord failed to click", e);
			throw e;
		}
	}

	// Created by debasish on 09/12/2025
	public void enterAdvanceRecivedRecordNumberIntoSearchbar(String AdvanceReceivedRecord) {
		try {

			sendKeys(advanceReceivedSearchBar, "advanceReceivedSearchBar", AdvanceReceivedRecord, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Entered AdvanceReceivedRecord Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to  Entered AdvanceReceivedRecord", e);
			throw e;
		}
	}

	public void clickOnCustomerDiscountButton() {
		try {
			clickCustom(customer_Discount, "customer Discount Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Advance Pay Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "customer Discount failed to click", e);
			throw e;
		}
	}

	public void clickOnActive() {
		try {
			clickCustom(active, "active button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Active clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Active icon failed to click", e);
			throw e;
		}
	}

	public void clickOnAdvancePayButton() {
		try {
			clickCustom(advancePayButton, "Advance Pay Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Advance Pay Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Advance Pay Button  failed to click", e);
			throw e;
		}
	}

	public void clickOnAdvanceDueButton() {
		try {
			clickCustom(advanceDueButton, "Advance Pay Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Advance Pay Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Advance Pay Button  failed to click", e);
			throw e;
		}
	}

	public void clickOnAdvanceAddIcon() {
		try {
			clickCustom(advancePayAddIcon, "Advance Pay Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Advance Pay Add Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Advance Pay Add Icon failed to click", e);
			throw e;
		}
	}

	public void clickOnDiscountAddIcon() {
		try {
			clickCustom(discountAddIcon, "Advance Pay Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Advance Pay Add Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Advance Pay Add Icon failed to click", e);
			throw e;
		}
	}

	public void netReceivaleHeaderValidation() {
		{
			try {
				String categorynametext = getAttributeValue(netReceivableHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(categorynametext, "Net Receivable");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "netReceivaleHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed validate netReceivaleHeader validation", e);
				throw e;
			}
		}

	}

	public void enterDataNetReceivableTextField(String netReceivalbe) {
		try {

			clearCustom(netReceivableTextField, "suppliernetPaybleAmnt", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(netReceivableTextField, "Net Receivale TextField", netReceivalbe, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Entered Net Receivale Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to  Entered Net Receivale", e);
			throw e;
		}
	}

	public void clickOnAdvanceRecevaleSaveIcon() {
		try {
			clickCustom(netReceivaleSaveIcon, "Advance Save Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Advance Pay Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Advance Pay  Save Button  failed to click", e);
			throw e;
		}
	}

	public void enterAmount(String Amount) {
		try {

			sendKeys(enterAmount, "Net Receivale TextField", Amount, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Entered Net Receivale Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to  Entered Net Receivale", e);
			throw e;
		}
	}

	public void clickDOBCalanderIcon() {
		try {
			clickCustom(dOBCalanderIcon, "DOBcalanderIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "DOBcalanderIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerDOBHeader icon failed to click", e);
			throw e;
		}

	}

	public void addNewRandomCustomer(String custName, String custNumber) throws Exception {
		try {
			clickCustom(customerFirstNameTextField, "Customer Name field", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(customerFirstNameTextField, "Customer Name field", custName, TIMEOUT,
					DriverManager.getMobileDriver());
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			clickCustom(customerMobileNoTextField, "Customer Number field", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(customerMobileNoTextField, "Customer Number field", custNumber, TIMEOUT,
					DriverManager.getMobileDriver());
			clickCustom(customerSaveIcon, "Save button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "New customer '" + custName + "' added successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add new customer '" + custName + "'",
					e.getMessage());
			throw e;
		}
	}

	public void addNewRandomCustomerInCustomerPage(String custName, String custNumber) throws Exception {
		try {
			clickCustom(customerFirstNameTextField, "Customer Name field", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(customerFirstNameTextField, "Customer Name field", custName, TIMEOUT,
					DriverManager.getMobileDriver());
			clickOnReturnButton();
			clickOnReturnButton();
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			clickCustom(customerMobileNoTextField, "Customer Number field", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(customerMobileNoTextField, "Customer Number field", custNumber, TIMEOUT,
					DriverManager.getMobileDriver());
			clickCustom(customerSaveIcon, "Save button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "New customer '" + custName + "' added successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add new customer '" + custName + "'",
					e.getMessage());
			throw e;
		}
	}

	public void selectDateByClickingBackIocn(String expectedDate) {
		By backIconLocator = By.id("android:id/prev"); // replace with your locator
		By dateLocator = By.xpath("//android.view.View[@content-desc='" + expectedDate + "']");

		while (true) {
			try {
				// Wait for the date element visibility - you can tweak your wait method as
				// needed
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(dateLocator), TIMEOUT,
						DriverManager.getMobileDriver());

				WebElement dateElement = DriverManager.getMobileDriver().findElement(dateLocator);
				clickCustom(dateElement, "dateElement", TIMEOUT, DriverManager.getMobileDriver());

				BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Date selected:" + expectedDate);
				break; // Exit loop

			} catch (Exception e) { // Catch all exceptions to retry
				try {
					// Find back icon fresh every time to avoid stale element reference
					WebElement backIcon = DriverManager.getMobileDriver().findElement(backIconLocator);
					clickCustom(backIcon, "calendarBackIcon", TIMEOUT, DriverManager.getMobileDriver());
					Thread.sleep(500);
				} catch (Exception ex) {
					BaseTest.getErrorLogger()
							.error(CLASS_NAME + "-" + "Back icon not found or not clickable. Exiting loop.");
					break; // Avoid infinite loop on failure to go back
				}
			}
		}
	}

	public void clickCalanderPopupOkIcon() {
		try {
			clickCustom(calanderPoupOkIcon, "calanderPoupOkIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "calanderPoupOkIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to click Calander popup icon", e);
			throw e;
		}

	}

	public void clickBusinessCustomerToggleButton() {
		try {
			clickCustom(businessToggleBtn, "businessToggleBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "businessToggleBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to click Business customer toggle button icon",
					e);
			throw e;
		}

	}

	public void CustomerFirstnameHeaderValidation(String Platform) {
		if (Platform.equalsIgnoreCase("android")) {
			try {
				String categorynametext = getAttributeValue(customerFirstNameHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(categorynametext, "First name");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerFirstNameHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed validate CustomerFirstnameHeaderValidation",
						e);
				throw e;
			}
		}

		else {
			try {
				String categorynametext = getAttributeValue(customerFirstNameHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "label");
				Assert.assertEquals(categorynametext, "First Name");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerFirstNameHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed validate CustomerFirstnameHeaderValidation",
						e);
				throw e;
			}
		}
	}

	public void companyNameHeaderValidation(String Platform) {
		if (Platform.equalsIgnoreCase("android")) {
			try {
				String categorynametext = getAttributeValue(companyNameHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(categorynametext, "Company Name");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerFirstNameHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed validate CustomerFirstnameHeaderValidation",
						e);
				throw e;
			}
		}

		else {

		}
	}

	public void enterDataIntoCompanynameField(String customerFirstName) {
		try {
			sendKeys(companyNameTextField, "Company name", customerFirstName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "company name value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered company name", e);
			throw e;
		}
	}

	public void vatNumNberameHeaderValidation() {
		{
			try {
				String categorynametext = getAttributeValue(vatNumberHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(categorynametext, "VAT No");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "vatNumberHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed validate vatNumberHeader", e);
				throw e;
			}
		}
	}

	public void enterDataIntoCustomerFirstnameField(String customerFirstName) {
		try {
			sendKeys(customerFirstNameTextField, "customer name", customerFirstName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerFirstName value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered customerFirstName", e);
			throw e;
		}

	}

	public void gstinHeaderValidation() {
		try {
			String categorynametext = getAttributeValue(gstin_NumberHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "GSTIN");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "GSTIN Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to validate GSTIN Header", e);
			throw e;
		}
	}

	public void enterDataIntoGSTINfield(String GSTIN_NO) {
		try {
			sendKeys(gstinNumberTextField, " GSTIN number", GSTIN_NO, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " GSTIN number value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered GSTIN number", e);
			throw e;
		}
	}

	public void tinHeaderValidation() {
		try {
			String categorynametext = getAttributeValue(tin_NumberHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "TIN");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "TIN Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to validate TIN Header", e);
			throw e;
		}
	}

	public void enterDataIntoTINfield(String TIN_NO) {
		try {
			sendKeys(tinNumberTextField, " TIN number", TIN_NO, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " TIN number value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered TIN number", e);
			throw e;
		}
	}

	public void registrationHeaderValidation() {
		try {
			String categorynametext = getAttributeValue(registration_NumberHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Registration No");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "TIN Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to validate TIN Header", e);
			throw e;
		}
	}

	public void enterDataIntoRegistrationNumberfield(String Registration_NO) {
		try {
			sendKeys(registrationNumberTextField, " Registration number", Registration_NO, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " Registration number value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered Registration number", e);
			throw e;
		}
	}

	public void CustomerLastnameHeaderValidation() {
		try {
			String categorynametext = getAttributeValue(customerLastNameHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Last name");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerLastNameHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to validate customerlastName", e);
			throw e;
		}
	}

	public void enterDataIntoVATNo(String VAT_NO) {
		try {
			sendKeys(vatNumberTextField, " Vat number", VAT_NO, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " Vat number value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered Vat number", e);
			throw e;
		}
	}

	public void enterDataIntoCustomerLastnameField(String customerLastName) {
		try {
			sendKeys(customerLastNameTextField, "CustomerLastNametextField", customerLastName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerLastName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered customerlastName", e);
			throw e;
		}

	}

	public void CustomerDOBHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(customerDOBHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Date of Birth");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerDOBHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerDOBHeader validation fail", e);
			throw e;
		}

	}

	public void CustomerAnniversaryHeaderValidation() {

		try {
			// scrollToElementByText("Active", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerAnniversaryHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Anniversary");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerAnniversaryHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerAnniversaryHeader validation fail", e);
			throw e;
		}

	}

	public void clickAnniversaryCalanderIcon() {
		try {
			// scrollToElementByText("Active", DriverManager.getMobileDriver());
			clickCustom(anniversaryCalanderIcon, "AnniversarycalanderIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "AnniversarycalanderIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AnniversarycalanderIocn ", e);
			throw e;
		}
	}

	public void selectDateByClickingForwardIocn(String expectedDate) {
		By forwardIconLocator = By.id("android:id/next"); // replace with your locator
		By dateLocator = By.xpath("//android.view.View[@content-desc='" + expectedDate + "']");

		while (true) {
			try {
				// Wait for the date element visibility - you can tweak your wait method as
				// needed
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(dateLocator), TIMEOUT,
						DriverManager.getMobileDriver());

				WebElement dateElement = DriverManager.getMobileDriver().findElement(dateLocator);
				clickCustom(dateElement, "dateElement", TIMEOUT, DriverManager.getMobileDriver());

				BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Date selected:" + expectedDate);
				break; // Exit loop

			} catch (Exception e) { // Catch all exceptions to retry
				try {
					// Find forward icon fresh every time to avoid stale element reference
					WebElement forwardIcon = DriverManager.getMobileDriver().findElement(forwardIconLocator);
					clickCustom(forwardIcon, "calendarFOrwardIcon", TIMEOUT, DriverManager.getMobileDriver());
					Thread.sleep(500);
				} catch (Exception ex) {
					BaseTest.getErrorLogger()
							.error(CLASS_NAME + "-" + "forward icon not found or not clickable. Exiting loop.");
					break; // Avoid infinite loop on failure to go back
				}
			}
		}
	}

	public void selectDate(String targetDate) throws Exception {
		// Expected format: dd-MM-yyyy
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		LocalDate expected = LocalDate.parse(targetDate, formatter);

		// Locators
		By monthYearLocator = By.id("android:id/date_picker_header_date");
		By nextBtn = By.id("android:id/next");
		By prevBtn = By.id("android:id/prev");

		// Parse expected month/year
		String expectedMonth = expected.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
		int expectedYear = expected.getYear();

		// Navigate to the correct month & year
		while (true) {
			WebElement monthYearElement = DriverManager.getMobileDriver().findElement(monthYearLocator);
			String displayed = monthYearElement.getText(); // e.g. "November 2025"

			// Split visible month & year
			String[] parts = displayed.split(" ");
			String currentMonth = parts[0].trim();
			int currentYear = Integer.parseInt(parts[1].trim());

			if (currentMonth.equalsIgnoreCase(expectedMonth) && currentYear == expectedYear) {
				break; // correct month/year reached
			} else if (currentYear < expectedYear || (currentYear == expectedYear
					&& Month.valueOf(currentMonth.toUpperCase()).getValue() < expected.getMonthValue())) {
				DriverManager.getMobileDriver().findElement(nextBtn).click(); // go forward
			} else {
				DriverManager.getMobileDriver().findElement(prevBtn).click(); // go backward
			}

			Thread.sleep(500);
		}

		// Click the exact day now
		String contentDesc = expected.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.ENGLISH) + ", "
				+ expected.getMonth().getDisplayName(TextStyle.SHORT, Locale.ENGLISH) + " " + expected.getDayOfMonth();
		// Example: "Thu, Nov 13"
		By dateLocator = By.xpath("//android.view.View[@content-desc='" + contentDesc + "']");
		DriverManager.getMobileDriver().findElement(dateLocator).click();

		BaseTest.getLogger(CustomerCreationPage.class).info("Date selected successfully: " + targetDate);
	}

	public void CustomerMobileNoHeaderValidation(String Platform) {
		if (Platform.equalsIgnoreCase("android")) {

			try {

				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				String categorynametext = getAttributeValue(customerMobileNoHeaderEle, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(categorynametext, "Mobile No");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerMobileNoHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerMobileNoHeader validation fail", e);
				throw e;
			}
		} else {
			try {
				scrollByText(mobileNumber, DriverManager.getMobileDriver(), BaseTest.platform);
				String categorynametext = getAttributeValue(customerMobileNoHeaderEle, DriverManager.getMobileDriver(),
						TIMEOUT, "label");
				Assert.assertEquals(categorynametext, "Mobile No");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerMobileNoHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerMobileNoHeader validation fail", e);
				throw e;
			}

		}

	}

	public void enterDataIntoCustomerMobileNoField(String customerMobileNo) {
		try {
			sendKeys(customerMobileNoTextField, "CustomerMobileNotextField", customerMobileNo, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerMobileNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter customerMobileNo ", e);
			throw e;
		}
	}

	public void CustomerAlternateMobileNoHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(customerAlternateMobileNoHeader,
					DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Alternative Phone No");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerAlternateMobileNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerAlternateMobileNoHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoCustomerAlternateMobileNoField(String customerAlternateMobileNo) {
		try {
			sendKeys(customerAlternateMobileNoTextField, "CustomerAlternateMobileNotextField",
					customerAlternateMobileNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerAlternateMobileNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter customerAlternateMobileNo ", e);
			throw e;
		}
	}

	public void CustomerEmailHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(customerEmailNoHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Email");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerEmailNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerEmailNoHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoEmailField(String customerEmail) {
		try {
			sendKeys(customerEmailTextField, "CustomerAlternateMobileNotextField", customerEmail, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerEmail value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter customerEmail ", e);
			throw e;
		}
	}

	public void CustomerStateHeaderValidation() {

		try {
			// scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerStateHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "State");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerStateHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerStateHeader validation fail", e);
			throw e;
		}

	}

	public void clickStateDropdown() {
		try {
			// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			clickCustom(customerStateDropdown, "customerStateDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerStateDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click customerStateDropdown ", e);
			throw e;
		}
	}

	public void enterStateOrCityNameIntoSearchiconField(String stateName) {
		try {
			sendKeys(stateSearchIcon, "searchbar", stateName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "stateName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter stateName ", e);
			throw e;
		}
	}

	public void selectDropdownOption(String stateName) {

		try {
			// scrollToElementByText(stateName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + stateName + "']");
			// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
			// timeout, DriverManager.getMobileDriver());
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "State", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "State Selected from the dropdown successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to select state '" + stateName + "' from the dropdown", e);
			throw e;

		}
	}

	/*
	 * public void selectStateDropdownoption(String StateOption) {
	 * scrollToElementByText(StateOption, DriverManager.getMobileDriver());
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy
	 * .xpath("//android.widget.TextView[@text='"+StateOption+"']")), timeout,
	 * DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(AppiumBy.xpath(
	 * "//android.widget.TextView[@text='"+StateOption+"']")); clickCustom(ele,
	 * "state Option", timeout, DriverManager.getMobileDriver());
	 * 
	 * 
	 * }
	 */

	public void CustomerCityHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(customerCityHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "City");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerCityHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerCityHeader validation fail", e);
			throw e;
		}

	}

	public void clickCityDropdown() {
		try {
			clickCustom(customerCityDropdown, "customercityDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customercityDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click customercityDropdown ", e);
			throw e;
		}
	}

	/*
	 * public void selectCityDropdownoption(String cityOption) {
	 * scrollToElementByText(cityOption, DriverManager.getMobileDriver());
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy
	 * .xpath("//android.widget.TextView[@text='"+cityOption+"']")), timeout,
	 * DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(AppiumBy.xpath(
	 * "//android.widget.TextView[@text='"+cityOption+"']")); clickCustom(ele,
	 * "state Option", timeout, DriverManager.getMobileDriver());
	 * 
	 * 
	 * }
	 */
	public void CustomerPincodeHeaderValidation(String Platform) {
		if (Platform.equalsIgnoreCase("android")) {

			try {
				// scrollToElementByText("Pincode", DriverManager.getMobileDriver());
				String categorynametext = getAttributeValue(customerPincodeHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(categorynametext, "Pincode");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerPincodeHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerPincodeHeader validation fail", e);
				throw e;
			}
		} else {
			try {
				String categorynametext = getAttributeValue(customerPincodeHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "name");
				Assert.assertEquals(categorynametext, "Pincode");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerPincodeHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerPincodeHeader validation fail", e);
				throw e;
			}
		}

	}

	public void enterDataIntoPincodeField(String pincode) {
		try {
			sendKeys(customerPincodeTextField, "CustomerAlternateMobileNotextField", pincode, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "pincode value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter pincode ", e);
			throw e;
		}
	}

	public void CustomerAreaHeaderValidation() {

		try {
			// scrollToElementByText("Street Name", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerAreaHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Area");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerAreaHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerAreaHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoAreaField(String Area) {
		try {
			sendKeys(customerAreaTextField, "customerAreatextField", Area, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Area value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Area ", e);
			throw e;
		}
	}

	public void CustomerStreetHeaderValidation() {

		try {
			// scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerSTNameHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Street Name");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerStreetHeaderValidation  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerStreetHeaderValidation validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoStreetField(String street) {
		try {
			sendKeys(customerSTNameTextField, "customerSTNametextField", street, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "street value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter street ", e);
			throw e;
		}
	}

	public void CustomerDoorNoHeaderValidation() {

		try {
			// scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerDoorNoHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Door No");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerDoorNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerDoorNoHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoDoorNoField(String doorNo) {
		try {
			sendKeys(customerDoorNoTextField, "customerDoorNotextField", doorNo, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "doorNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter doorNo ", e);
			throw e;
		}
	}

	public void CustomerAddressHeaderValidation() {

		try {
			// scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerAddressHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Address");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerAddressHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerAddressHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoAddressField(String Address) {
		try {
			sendKeys(customerAddressTextField, "customerAddresstextField", Address, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Address value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Address ", e);
			throw e;
		}
	}

	public void CustomerPANHeaderValidation(String Platform) {
		if (Platform.equalsIgnoreCase("android")) {

			try {
				// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
				String categorynametext = getAttributeValue(customerPANHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(categorynametext, "PAN");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerPANHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerPANHeader validation fail", e);
				throw e;
			}
		} else {
			try {
				String categorynametext = getAttributeValue(customerPANHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"label");
				Assert.assertEquals(categorynametext, "PAN");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerPANHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerPANHeader validation fail", e);
				throw e;
			}

		}
	}

	public void enterDataIntoPANField(String pan) {
		try {
			sendKeys(customerPANTextField, "customerAddresstextField", pan, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "pan value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter pan ", e);
			throw e;
		}
	}

	public void CustomerAadharHeaderValidation() {

		try {
			// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerAadhaarHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Aadhaar");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerAadhaarHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerAadhaarHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoAadharField(String Aadhar) {
		try {
			sendKeys(customerAadhaarTextField, "customerAadhaartextField", Aadhar, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Aadhar value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Aadhar ", e);
			throw e;
		}
	}

	public void clickLoyaltySchemeDropdown() {
		try {
			clickCustom(loyalty_SchemeDropdown, "Loyalty_SchemeDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Loyalty_SchemeDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Loyalty_SchemeDropdown ", e);
			throw e;
		}
	}

	public void LoyaltySchemeHeaderValidation() {

		try {
			String loyaltySchemenametext = getAttributeValue(loyalty_SchemeDropdownHeader,
					DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(loyaltySchemenametext, "Loyalty Scheme");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Loyalty_SchemeDropdownHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Loyalty_SchemeDropdownHeader validation fail", e);
			throw e;
		}
	}

	public void enterDataIntoSearchBar(String loyalty_Scheme) {
		try {
			sendKeys(searchBar, "Searchbar", loyalty_Scheme, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "loyalty_Scheme value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter loyalty_Scheme ", e);
			throw e;
		}
	}

	public void selectSchemeDropdownOption() {
		try {
			clickCustom(select_LoyaltySchemeDropdownValue, "Loyalty_SchemeDropdown value", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Loyalty_SchemeDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Loyalty_SchemeDropdown ", e);
			throw e;
		}
	}

	public void ReferrerMobileNoHeaderValidation() {

		try {
			String ReferrerMobileNonametext = getAttributeValue(referal_MobileNoHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(ReferrerMobileNonametext, "Referrer Mobile Number");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Referel_MobileNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Referel_MobileNoHeader validation fail", e);
			throw e;
		}
	}

	public void enterDataIntoReferrerMobileNo(String ReferrerMobileNumber) {
		try {
			sendKeys(referal_MobileNoTextField, "ReferrerMobileNumber", ReferrerMobileNumber, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "ReferrerMobileNumber value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter ReferrerMobileNumber ", e);
			throw e;
		}
	}

	public void creditDaysHeaderValidation() {

		try {
			String creditDaystext = getAttributeValue(creditDays_Header, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(creditDaystext, "Credit days");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "credit Days Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "credit Days Header validation fail", e);
			throw e;
		}
	}

	public void enterDataIntoCreditDaysTextField(String credit_Days) {
		try {
			sendKeys(creditDays_TextField, "credit days", credit_Days, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "loyalty_Scheme value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter loyalty_Scheme ", e);
			throw e;
		}
	}

	public void creditLimitHeaderValidation() {

		try {
			String creditLimittext = getAttributeValue(creditLimits_Header, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(creditLimittext, "Credit Limit");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "credit Limit Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "credit Limit Header validation fail", e);
			throw e;
		}
	}

	public void enterDataIntoCreditLimitTextField(String credit_Days) {
		try {
			sendKeys(creditLimits_TextField, "Credit Limit", credit_Days, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "Credit Limit value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Credit Limit ", e);
			throw e;
		}
	}

	public void initialOutstandingHeaderValidation() {

		try {
			String initialOutstandingtext = getAttributeValue(initialOutStanding_Header,
					DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(initialOutstandingtext, "Initial Outstanding");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "initial Outstanding Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "initial Outstanding Header validation fail", e);
			throw e;
		}
	}

	public void enterDataIntoInitialOutstandingTextField(String initial_Outstanding) {
		try {
			sendKeys(initialOutStanding_TextField, "initial_Outstanding", initial_Outstanding, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "initial_Outstanding value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter initial_Outstanding ", e);
			throw e;
		}
	}

	public void CustomerdocumentHeaderValidation() {

		try {
			scrollToElementByText("Document(s)", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerDocumentHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Document(s)");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerDocumentHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerDocumentHeader validation fail", e);
			throw e;
		}

	}

	public void clickDOcumentAddBTN() {
		try {
			clickCustom(customerDocumentBTN, "CustomerDocumentBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerDocumentBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click CustomerDocumentBTN ", e);
			throw e;
		}
	}

	public void clickallowDocumentUploadPermissionpopup() {
		try {
			clickCustom(allowDocumentUploadPermission, "allowDocumentUploadPermission", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "allowDocumentUploadPermission clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click allowDocumentUploadPermission ", e);
			throw e;
		}
	}

	public void clickOnDeleteDocIcon() {
		try {
			clickCustom(delete_Doc_Icon, "delete_Doc_icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "delete_Doc_icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click delete_Doc_icon ", e);
			throw e;
		}
	}

	public void clickOnYesOption() {
		try {
			clickCustom(yesBtnOfDelete, "yes option", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductBrandListPage.class).info(CLASS_NAME + "-" + "yes option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click yes option", e);
			throw e;
		}
	}

	public void clickallowpopupBTN() {
		try {
			clickCustom(allowBTN, "allowBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "allowBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click allowBTN ", e);
			throw e;
		}
	}

	public void CustomerDocumentTitleHeaderValidation() {

		try {
			// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerTitleHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Title");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerTitleHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerTitleHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoDocumentTitleField(String title) {
		try {
			sendKeys(customerTitleTextField, "customerTitletextField", title, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "title value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter title ", e);
			throw e;
		}
	}

	public void clickOnSelectDocumentFile() {
		try {
			clickCustom(selectDocumentFile, "selectDocumentFile", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "selectDocumentFile clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click selectDocumentFile ", e);
			throw e;
		}
	}

	public void clickOnBusinessInfo() {
		try {
			clickCustom(business_InforSection, "business_InforSection", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "business_InforSection clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click business_InforSection ", e);
			throw e;
		}
	}

	public String

	[] randomCustomer() {
		try {
			Faker faker = new Faker();
			String customerName = faker.name().firstName();
			String customerNumber = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
			if (customerNumber.length() > 10) {
				customerNumber = customerNumber.substring(0, 10);
			} else if (customerNumber.length() < 10) {
				while (customerNumber.length() < 10) {
					customerNumber += faker.number().digit();
				}
			}
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "Generated random customer: " + customerName + ", " + customerNumber);
			return new String[] { customerName, customerNumber };
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to generate random customer", e.getMessage());
			throw e;
		}
	}

	public void uploadFile(String localPath) throws IOException, InterruptedException {
		String fileName = localPath.substring(localPath.lastIndexOf("/") + 1);
		String devicePath = "/sdcard/Download/" + fileName;

		// Push file to device
		Process push = Runtime.getRuntime().exec("adb push \"" + localPath + "\" \"" + devicePath + "\"");
		push.waitFor(); // Wait until file is pushed
		// System.out.println("📁 File pushed to device: " + devicePath);
		BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "? File pushed to device:" + devicePath);

		// Click the upload button (change this ID according to your app)
		// driver.findElement(By.id("upload_button")).click();
		clickCustom(uploadDocumentBtn, "uploadDocumentBtn", TIMEOUT, DriverManager.getMobileDriver());
		Thread.sleep(2000); // Wait for file picker to open

		// Navigate and select the file (basic simulation, may need tweaking)
		Runtime.getRuntime().exec("adb shell input keyevent 22"); // Navigate
		Thread.sleep(500);
		Runtime.getRuntime().exec("adb shell input keyevent 66"); // Press ENTER
	}

	public void CustomerDocumentTitleAddHeaderValidation() {

		try {
			// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerDocumentAddHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Add");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerDocumenAddHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerDocumenAddHeader validation fail", e);
			throw e;
		}

	}

	public void clickAddBTN() {
		try {
			clickCustom(uploadDocumentAddBtn, "uploadDocumentAddBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "uploadDocumentAddBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click uploadDocumentAddBtn ", e);
			throw e;
		}
	}

	public void clickSaveIcon() {
		try {
			clickCustom(customerSaveIcon, "CustomerSaveIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerSaveIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click CustomerSaveIocn ", e);
			throw e;
		}
	}

	public boolean isElementDisplayed(WebElement element) {
		try {
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	public void clickEditCustomerIcon() {
		try {
			clickCustom(editIcon, "EditIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "EditIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to click EditIcon", e);
			throw e;
		}

	}

	/**
	 * 
	 * @param firstname
	 * @param lastName
	 * @param ExpecteddateDOB
	 * @param AnniversaryDate
	 * @param mobileNo
	 */

	public void createCustomerWithAllDetails(String firstname, String lastName, String ExpecteddateDOB,
			String AnniversaryDate, String mobileNo, String AlternateMobileNo, String Email, String state, String city,
			String pincode, String Area, String street, String doorNo, String Address, String Pan, String Aadhar) {

		CustomerFirstnameHeaderValidation(BaseTest.platform);
		enterDataIntoCustomerFirstnameField(firstname);

		CustomerLastnameHeaderValidation();
		enterDataIntoCustomerLastnameField(lastName);

		clickDOBCalanderIcon();
		selectDateByClickingBackIocn(ExpecteddateDOB);
		clickCalanderPopupOkIcon();

		if (isElementDisplayed(anniversaryCalanderIcon)) {
			clickAnniversaryCalanderIcon();
			selectDateByClickingForwardIocn(AnniversaryDate);
			clickCalanderPopupOkIcon();
		} else {
			scrollToElementByText("Anniversary", DriverManager.getMobileDriver());
			clickAnniversaryCalanderIcon();
			selectDateByClickingForwardIocn(AnniversaryDate);
			clickCalanderPopupOkIcon();
		}

		if (isElementDisplayed(customerMobileNoHeaderEle)) {
			CustomerMobileNoHeaderValidation(BaseTest.platform);
			enterDataIntoCustomerMobileNoField(mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			CustomerMobileNoHeaderValidation(BaseTest.platform);
			enterDataIntoCustomerMobileNoField(mobileNo);
		}

		if (isElementDisplayed(customerAlternateMobileNoHeader)) {
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);
		}

		else {
			scrollToElementByText("Alternative Phone No", DriverManager.getMobileDriver());
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);

		}

		if (isElementDisplayed(customerEmailNoHeader)) {
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);

		}

		else {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);
		}

		if (isElementDisplayed(customerStateDropdown)) {
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);

		} else {
			scrollToElementByText("State", DriverManager.getMobileDriver());
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);
		}

		if (isElementDisplayed(customerCityDropdown)) {
			CustomerCityHeaderValidation();
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
		}

		else {
			scrollToElementByText("City", DriverManager.getMobileDriver());
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
		}

		if (isElementDisplayed(customerPincodeHeader)) {
			CustomerPincodeHeaderValidation(BaseTest.platform);
			enterDataIntoPincodeField(pincode);
		} else {
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			CustomerPincodeHeaderValidation(BaseTest.platform);
			enterDataIntoPincodeField(pincode);
		}

		if (isElementDisplayed(customerAreaHeader)) {
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
		} else {
			scrollToElementByText("Area", DriverManager.getMobileDriver());
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
		}

		if (isElementDisplayed(customerSTNameHeader)) {
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
		} else {
			scrollToElementByText("Street Name", DriverManager.getMobileDriver());
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
		}

		if (isElementDisplayed(customerDoorNoHeader)) {
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
		} else {
			scrollToElementByText("Door No", DriverManager.getMobileDriver());
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
		}

		if (isElementDisplayed(customerAddressHeader)) {
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
		} else {
			scrollToElementByText("Address", DriverManager.getMobileDriver());
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
		}

		if (isElementDisplayed(customerPANHeader)) {
			CustomerPANHeaderValidation(BaseTest.platform);
			enterDataIntoPANField(Pan);
		} else {
			scrollToElementByText("PAN", DriverManager.getMobileDriver());
			CustomerPANHeaderValidation(BaseTest.platform);
			enterDataIntoPANField(Pan);
		}

		if (isElementDisplayed(customerAadhaarHeader)) {
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
		} else {
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
		}
		if (isElementDisplayed(loyalty_SchemeDropdownHeader)) {
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
		}

	}

	public void customerNameHeaderValidation() {
		try {
			// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String customernametext = getAttributeValue(customerNameHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"label");
			Assert.assertEquals(customernametext, "Customer Name");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " customerNameHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "customerNameHeader validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoCustomerNameTextField(String customername) {
		try {
			sendKeys(customerNameTextField, "customerNametextField", customername, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "title value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter title ", e);
			throw e;
		}
	}

	public void customerMobileNoHeaderValidation() {
		try {
			// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String customerMobilenotext = getAttributeValue(customerMobileNoHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "label");
			Assert.assertEquals(customerMobilenotext, "Customer Mobile No");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " customer mobile header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "customer mobile header  validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoCustomerMobileNOTextField(String customerMobileNo) {
		try {
			sendKeys(customerMobileNoTextFieldEle, "customerMobilenotextField", customerMobileNo, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "title value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter title ", e);
			throw e;
		}
	}

	public void clickOnAddNewCustomerSaveIcon() {
		try {
			clickCustom(addNewCustomerSaveBtn, "CustomerSaveIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerSaveIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click CustomerSaveIocn ", e);
			throw e;
		}
	}

	public void customerAreaHeaderValidation() {
		try {
			// scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String customerMobilenotext = getAttributeValue(area, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(customerMobilenotext, "Area");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " customer mobile header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "customer mobile header  validation fail", e);
			throw e;
		}

	}

	public String enterDataIntoAreaTextField(String area) {
		try {
			sendKeys(areaText, "customer aarea textField", area, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "area value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter area ", e);
			throw e;
		}
		return area;
	}

	public void clickOnReturnButton() {
		try {
			clickCustom(returnButton, "returnButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "returnButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click returnButton ", e);
			throw e;
		}
	}

	public void addNewCustomer(String CustomerName, String mobileNo) {
		customerNameHeaderValidation();
		enterDataIntoCustomerNameTextField(CustomerName);
		customerMobileNoHeaderValidation();
		enterDataIntoCustomerMobileNOTextField(mobileNo);
		doneButton.click();
		clickOnAddNewCustomerSaveIcon();

	}

	public void createCustomerWithAllDetails_POS(String firstname, String lastName, String ExpecteddateDOB,
			String AnniversaryDate, String mobileNo, String AlternateMobileNo, String Email, String state, String city,
			String pincode, String Area, String street, String doorNo, String Address, String Pan, String Aadhar,
			String Loyalty_Scheme, String CreditDays, String creditLimit, String initialOutstanding,
			String documentTitle, String Filepath) throws Exception {

		CustomerFirstnameHeaderValidation(BaseTest.platformType);
		enterDataIntoCustomerFirstnameField(firstname);

		CustomerLastnameHeaderValidation();
		enterDataIntoCustomerLastnameField(lastName);

		clickDOBCalanderIcon();
		selectDateByClickingBackIocn(ExpecteddateDOB);
		clickCalanderPopupOkIcon();

//	if(isElementDisplayed(AnniversarycalanderIocn)) {
//		clickAnniversaryCalanderIcon();
//		selectDateByClickingForwardIocn(AnniversaryDate);
//		clickCalanderPopupOkIcon();
//	}
//	else {
//		scrollToElementByText("Anniversary", DriverManager.getMobileDriver());
//		clickAnniversaryCalanderIcon();
//		selectDateByClickingForwardIocn(AnniversaryDate);
//		clickCalanderPopupOkIcon();
//	}
//	
		if (isElementDisplayed(customerMobileNoHeaderEle)) {
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(mobileNo);
		}

		if (isElementDisplayed(customerAlternateMobileNoHeader)) {
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);
		}

		else {
			scrollToElementByText("Alternative Phone No", DriverManager.getMobileDriver());
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);

		}

		if (isElementDisplayed(customerEmailNoHeader)) {
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);

		}

		else {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);
		}

		if (isElementDisplayed(customerStateDropdown)) {
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);
			scrollToElementByText("City", DriverManager.getMobileDriver());


		} else {
			scrollToElementByText("State", DriverManager.getMobileDriver());
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);
			scrollToElementByText("City", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerCityDropdown)) {
			CustomerCityHeaderValidation();
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());

		}

		else {
			scrollToElementByText("City", DriverManager.getMobileDriver());
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerPincodeHeader)) {
			CustomerPincodeHeaderValidation(BaseTest.platformType);
			enterDataIntoPincodeField(pincode);
			scrollToElementByText("Area", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			CustomerPincodeHeaderValidation(BaseTest.platformType);
			enterDataIntoPincodeField(pincode);
			scrollToElementByText("Area", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAreaHeader)) {
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
			scrollToElementByText("Street Name", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Area", DriverManager.getMobileDriver());
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
			scrollToElementByText("Street Name", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerSTNameHeader)) {
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Street Name", DriverManager.getMobileDriver());
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerDoorNoHeader)) {
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Door No", DriverManager.getMobileDriver());
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());


		}

		if (isElementDisplayed(customerAddressHeader)) {
			scrollToElementByText("Address", DriverManager.getMobileDriver());
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Address", DriverManager.getMobileDriver());
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerPANHeader)) {
			CustomerPANHeaderValidation(BaseTest.platformType);
			enterDataIntoPANField(Pan);
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("PAN", DriverManager.getMobileDriver());
			CustomerPANHeaderValidation(BaseTest.platformType);
			enterDataIntoPANField(Pan);
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAadhaarHeader)) {
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
			scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
			scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

		}
		if (isElementDisplayed(loyalty_SchemeDropdownHeader)) {
			clickLoyaltySchemeDropdown();
			enterDataIntoSearchBar(Loyalty_Scheme);
			selectSchemeDropdownOption();

		} else {
			scrollToElementByText("Loyalty Scheme", DriverManager.getMobileDriver());
			clickLoyaltySchemeDropdown();
			enterDataIntoSearchBar(Loyalty_Scheme);
			selectSchemeDropdownOption();
		}

//	if(isElementDisplayed(Referel_MobileNoHeader)) {
//		ReferrerMobileNoHeaderValidation();
//		enterDataIntoReferrerMobileNo(ReferrerMobileNo);
//		
//		}
//		else 
//		{
//			scrollToElementByText("Referrer Mobile Number", DriverManager.getMobileDriver());
//			ReferrerMobileNoHeaderValidation();
//			enterDataIntoReferrerMobileNo(ReferrerMobileNo);
//		}

		if (isElementDisplayed(creditDays_Header)) {
			creditDaysHeaderValidation();
			enterDataIntoCreditDaysTextField(CreditDays);
			scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());


		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());
			creditDaysHeaderValidation();
			enterDataIntoCreditDaysTextField(CreditDays);
			scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(creditLimits_Header)) {
			creditLimitHeaderValidation();
			enterDataIntoCreditLimitTextField(CreditDays);
			scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());


		} else {
			scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());
			creditDaysHeaderValidation();
			enterDataIntoCreditLimitTextField(creditLimit);
			scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(initialOutStanding_Header)) {
			initialOutstandingHeaderValidation();
			enterDataIntoInitialOutstandingTextField(initialOutstanding);
		} else {
			scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());
			initialOutstandingHeaderValidation();
			enterDataIntoInitialOutstandingTextField(initialOutstanding);
		}

		if (isElementDisplayed(customerDocumentAddHeader)) {
			CustomerdocumentHeaderValidation();
			clickDOcumentAddBTN();
			// clickallowDocumentUploadPermissionpopup();
			// clickallowpopupBTN();
			CustomerDocumentTitleHeaderValidation();
			enterDataIntoDocumentTitleField(documentTitle);
			// clickOnSelectDocumentFile();
			uploadFile(Filepath);
			clickAddBTN();
			
		} else {
			scrollToElementByText("Document(S)", DriverManager.getMobileDriver());
			CustomerdocumentHeaderValidation();
			clickDOcumentAddBTN();
			// clickallowDocumentUploadPermissionpopup();
			// clickallowpopupBTN();
			CustomerDocumentTitleHeaderValidation();
			enterDataIntoDocumentTitleField(documentTitle);
			// clickOnSelectDocumentFile();
			uploadFile(Filepath);
			clickAddBTN();
		}

	}

	public void createCustomerWithMandatoryDetails(String firstname, String MobileNo) {

		CustomerFirstnameHeaderValidation(BaseTest.platformType);
		enterDataIntoCustomerFirstnameField(firstname);

		if (isElementDisplayed(customerMobileNoHeaderEle)) {
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(MobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(MobileNo);
		}

	}
	
	
	//Created By Debasish on 02/01/2026
	public void createCustomerWithCreditLimit(String firstname, String MobileNo,String creditLimit) {
		CustomerFirstnameHeaderValidation(BaseTest.platformType);
		enterDataIntoCustomerFirstnameField(firstname);

		if (isElementDisplayed(customerMobileNoHeaderEle)) {
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(MobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(MobileNo);
		}
		//scroll to customer credit limit 
		scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());
		creditLimitHeaderValidation();
		enterDataIntoCreditLimitTextField(creditLimit);
		
	}
	

	public void EditCustomerData(String firstname, String lastName, String ExpecteddateDOB, String AnniversaryDate,
			String mobileNo, String AlternateMobileNo, String Email, String state, String city, String pincode,
			String Area, String street, String doorNo, String Address, String Pan, String Aadhar, String Loyalty_Scheme,
			String CreditDays, String creditLimit, String initialOutstanding) throws Exception {

		CustomerFirstnameHeaderValidation(BaseTest.platformType);
		clearCustom(customerFirstNameTextField, "CustomerName", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoCustomerFirstnameField(firstname);

		CustomerLastnameHeaderValidation();
		clearCustom(customerLastNameTextField, "Customer Last Name", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoCustomerLastnameField(lastName);

		clickDOBCalanderIcon();
		selectDateByClickingBackIocn(ExpecteddateDOB);
		clickCalanderPopupOkIcon();


//		if(isElementDisplayed(AnniversarycalanderIocn)) {
//			clickAnniversaryCalanderIcon();
//			selectDateByClickingForwardIocn(AnniversaryDate);
//			clickCalanderPopupOkIcon();
//		}
//		else {
//			scrollToElementByText("Anniversary", DriverManager.getMobileDriver());
//			clickAnniversaryCalanderIcon();
//			selectDateByClickingForwardIocn(AnniversaryDate);
//			clickCalanderPopupOkIcon();
//		}
	//	
			if (isElementDisplayed(customerMobileNoHeaderEle)) {
				CustomerMobileNoHeaderValidation(BaseTest.platformType);
				enterDataIntoCustomerMobileNoField(mobileNo);
			} else {
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				CustomerMobileNoHeaderValidation(BaseTest.platformType);
				enterDataIntoCustomerMobileNoField(mobileNo);
			}

			if (isElementDisplayed(customerAlternateMobileNoHeader)) {
				CustomerAlternateMobileNoHeaderValidation();
				enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);
			}

			else {
				scrollToElementByText("Alternative Phone No", DriverManager.getMobileDriver());
				CustomerAlternateMobileNoHeaderValidation();
				enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);

			}

			if (isElementDisplayed(customerEmailNoHeader)) {
				CustomerEmailHeaderValidation();
				enterDataIntoEmailField(Email);

			}

			else {
				scrollToElementByText("Email", DriverManager.getMobileDriver());
				CustomerEmailHeaderValidation();
				enterDataIntoEmailField(Email);
			}

			if (isElementDisplayed(customerStateDropdown)) {
				clickStateDropdown();
				enterStateOrCityNameIntoSearchiconField(state);
				selectDropdownOption(state);
				scrollToElementByText("City", DriverManager.getMobileDriver());


			} else {
				scrollToElementByText("State", DriverManager.getMobileDriver());
				clickStateDropdown();
				enterStateOrCityNameIntoSearchiconField(state);
				selectDropdownOption(state);
				scrollToElementByText("City", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(customerCityDropdown)) {
				CustomerCityHeaderValidation();
				clickCityDropdown();
				enterStateOrCityNameIntoSearchiconField(city);
				selectDropdownOption(city);
				scrollToElementByText("Pincode", DriverManager.getMobileDriver());

			}

			else {
				scrollToElementByText("City", DriverManager.getMobileDriver());
				clickCityDropdown();
				enterStateOrCityNameIntoSearchiconField(city);
				selectDropdownOption(city);
				scrollToElementByText("Pincode", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(customerPincodeHeader)) {
				CustomerPincodeHeaderValidation(BaseTest.platformType);
				enterDataIntoPincodeField(pincode);
				scrollToElementByText("Area", DriverManager.getMobileDriver());

			} else {
				scrollToElementByText("Pincode", DriverManager.getMobileDriver());
				CustomerPincodeHeaderValidation(BaseTest.platformType);
				enterDataIntoPincodeField(pincode);
				scrollToElementByText("Area", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(customerAreaHeader)) {
				CustomerAreaHeaderValidation();
				enterDataIntoAreaField(Area);
				scrollToElementByText("Street Name", DriverManager.getMobileDriver());

			} else {
				scrollToElementByText("Area", DriverManager.getMobileDriver());
				CustomerAreaHeaderValidation();
				enterDataIntoAreaField(Area);
				scrollToElementByText("Street Name", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(customerSTNameHeader)) {
				CustomerStreetHeaderValidation();
				enterDataIntoStreetField(street);
				scrollToElementByText("Door No", DriverManager.getMobileDriver());

			} else {
				scrollToElementByText("Street Name", DriverManager.getMobileDriver());
				CustomerStreetHeaderValidation();
				enterDataIntoStreetField(street);
				scrollToElementByText("Door No", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(customerDoorNoHeader)) {
				CustomerDoorNoHeaderValidation();
				enterDataIntoDoorNoField(doorNo);
				scrollToElementByText("PAN", DriverManager.getMobileDriver());

			} else {
				scrollToElementByText("Door No", DriverManager.getMobileDriver());
				CustomerDoorNoHeaderValidation();
				enterDataIntoDoorNoField(doorNo);
				scrollToElementByText("PAN", DriverManager.getMobileDriver());


			}

			if (isElementDisplayed(customerAddressHeader)) {
				scrollToElementByText("Address", DriverManager.getMobileDriver());
				CustomerAddressHeaderValidation();
				enterDataIntoAddressField(Address);
				scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

			} else {
				scrollToElementByText("Address", DriverManager.getMobileDriver());
				CustomerAddressHeaderValidation();
				enterDataIntoAddressField(Address);
				scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(customerPANHeader)) {
				CustomerPANHeaderValidation(BaseTest.platformType);
				enterDataIntoPANField(Pan);
				scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

			} else {
				scrollToElementByText("PAN", DriverManager.getMobileDriver());
				CustomerPANHeaderValidation(BaseTest.platformType);
				enterDataIntoPANField(Pan);
				scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(customerAadhaarHeader)) {
				CustomerAadharHeaderValidation();
				enterDataIntoAadharField(Aadhar);
				scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

			} else {
				scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
				CustomerAadharHeaderValidation();
				enterDataIntoAadharField(Aadhar);
				scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

			}
			if (isElementDisplayed(loyalty_SchemeDropdownHeader)) {
				clickLoyaltySchemeDropdown();
				enterDataIntoSearchBar(Loyalty_Scheme);
				selectSchemeDropdownOption();

			} else {
				scrollToElementByText("Loyalty Scheme", DriverManager.getMobileDriver());
				clickLoyaltySchemeDropdown();
				enterDataIntoSearchBar(Loyalty_Scheme);
				selectSchemeDropdownOption();
			}

//		if(isElementDisplayed(Referel_MobileNoHeader)) {
//			ReferrerMobileNoHeaderValidation();
//			enterDataIntoReferrerMobileNo(ReferrerMobileNo);
//			
//			}
//			else 
//			{
//				scrollToElementByText("Referrer Mobile Number", DriverManager.getMobileDriver());
//				ReferrerMobileNoHeaderValidation();
//				enterDataIntoReferrerMobileNo(ReferrerMobileNo);
//			}

			if (isElementDisplayed(creditDays_Header)) {
				creditDaysHeaderValidation();
				enterDataIntoCreditDaysTextField(CreditDays);
				scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());


			} else {
				scrollToElementByText("Credit days", DriverManager.getMobileDriver());
				creditDaysHeaderValidation();
				enterDataIntoCreditDaysTextField(CreditDays);
				scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(creditLimits_Header)) {
				creditLimitHeaderValidation();
				enterDataIntoCreditLimitTextField(CreditDays);
				scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());


			} else {
				scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());
				creditDaysHeaderValidation();
				enterDataIntoCreditLimitTextField(creditLimit);
				scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());

			}

			if (isElementDisplayed(initialOutStanding_Header)) {
				initialOutstandingHeaderValidation();
				enterDataIntoInitialOutstandingTextField(initialOutstanding);
			} else {
				scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());
				initialOutstandingHeaderValidation();
				enterDataIntoInitialOutstandingTextField(initialOutstanding);
			}

			

	}

	public void EditCustomerData_POS(String firstname, String lastName, String MobileNo) {

		CustomerFirstnameHeaderValidation(BaseTest.platformType);
		clearCustom(customerFirstNameTextField, "CustomerName", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoCustomerFirstnameField(firstname);

		CustomerLastnameHeaderValidation();
		clearCustom(customerLastNameTextField, "Customer Last Name", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoCustomerLastnameField(lastName);

		if (isElementDisplayed(customerMobileNoHeaderEle)) {
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			clearCustom(customerMobileNoTextField, "customerMobile", TIMEOUT, DriverManager.getMobileDriver());
			enterDataIntoCustomerMobileNoField(MobileNo);
		} else {
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			clearCustom(customerMobileNoTextField, "customerMobile", TIMEOUT, DriverManager.getMobileDriver());
			enterDataIntoCustomerMobileNoField(MobileNo);
		}
	}

	public void MobileNoExistErrorMessageValidation(String platform) {

		if (platform.equalsIgnoreCase("android")) {

			try {

				String strErrorMsg = DriverManager.getMobileDriver().findElement(By.xpath(
						"//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']"))
						.getText();
				Assert.assertEquals(strErrorMsg.trim(), "This mobile no. already exists for another customer");
				BaseTest.getLogger(ProductBrandCreationPage.class)
						.info(CLASS_NAME + "-" + "Mobile Number  exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Mobile Number exist error message validation fail",
						e);
				throw e;
			}
		}

		else {

		}

	}

	public void MobileNoExistErrorMessageValidationForBusiness(String platform) {

		if (platform.equalsIgnoreCase("android")) {

			try {

				String strErrorMsg = DriverManager.getMobileDriver().findElement(By.xpath(
						"//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']"))
						.getText();
				Assert.assertEquals(strErrorMsg.trim(), "This phone no. already exists for another customer");
				BaseTest.getLogger(ProductBrandCreationPage.class)
						.info(CLASS_NAME + "-" + "Mobile Number  exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Mobile Number exist error message validation fail",
						e);
				throw e;
			}
		}

		else {

		}

	}

	public void createBusinessWithAllDetails_POS(String companyName, String mobileNo, String AlternateMobileNo,
			String Email, String state, String city, String pincode, String Area, String street, String doorNo,
			String Address, String Pan, String Aadhar, String Loyalty_Scheme, String CreditDays, String creditLimit,
			String initialOutstanding, String documentTitle, String Filepath, String VAT_No, String GSTIN_NO,
			String TIN_NO, String RegistrationNumber) throws Exception {

		companyNameHeaderValidation(BaseTest.platformType);
		enterDataIntoCompanynameField(companyName);

		if (isElementDisplayed(customerMobileNoHeaderEle)) {
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(mobileNo);
		}

		if (isElementDisplayed(customerAlternateMobileNoHeader)) {
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);
			dbp.scrollUntilVisible(DriverManager.getMobileDriver(), customerEmailTextField, 10);

		}

		else {
			scrollToElementByText("Alternative Phone No", DriverManager.getMobileDriver());
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);
			dbp.scrollUntilVisible(DriverManager.getMobileDriver(), customerEmailTextField, 10);


		}

		if (isElementDisplayed(customerEmailTextField)) {
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);
			scrollToElementByText("Country", DriverManager.getMobileDriver());


		}

		else {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);
		}

		if (isElementDisplayed(customerStateDropdown)) {
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);
			scrollToElementByText("City", DriverManager.getMobileDriver());


		} else {
			scrollToElementByText("State", DriverManager.getMobileDriver());
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);
			scrollToElementByText("City", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerCityDropdown)) {
			CustomerCityHeaderValidation();
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());


			
		}

		else {
			scrollToElementByText("City", DriverManager.getMobileDriver());
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerPincodeHeader)) {
			CustomerPincodeHeaderValidation(BaseTest.platformType);
			enterDataIntoPincodeField(pincode);
			scrollToElementByText("Area", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			CustomerPincodeHeaderValidation(BaseTest.platformType);
			enterDataIntoPincodeField(pincode);
			scrollToElementByText("Area", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAreaHeader)) {
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
			scrollToElementByText("StreetName", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Area", DriverManager.getMobileDriver());
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
			scrollToElementByText("StreetName", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerSTNameHeader)) {
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Street Name", DriverManager.getMobileDriver());
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerDoorNoHeader)) {
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
			scrollToElementByText("Address", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Door No", DriverManager.getMobileDriver());
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAddressHeader)) {
			scrollToElementByText("Address", DriverManager.getMobileDriver());
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Address", DriverManager.getMobileDriver());
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerPANHeader)) {
			CustomerPANHeaderValidation(BaseTest.platformType);
			enterDataIntoPANField(Pan);
		} else {
			scrollToElementByText("PAN", DriverManager.getMobileDriver());
			CustomerPANHeaderValidation(BaseTest.platformType);
			enterDataIntoPANField(Pan);
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAadhaarHeader)) {
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
			scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
			scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

		}
		if (isElementDisplayed(loyalty_SchemeDropdownHeader)) {
			clickLoyaltySchemeDropdown();
			enterDataIntoSearchBar(Loyalty_Scheme);
			selectSchemeDropdownOption();

		} else {
			scrollToElementByText("Loyalty Scheme", DriverManager.getMobileDriver());
			clickLoyaltySchemeDropdown();
			enterDataIntoSearchBar(Loyalty_Scheme);
			selectSchemeDropdownOption();
		}
		if (isElementDisplayed(creditDays_Header)) {
			creditDaysHeaderValidation();
			enterDataIntoCreditDaysTextField(CreditDays);
			scrollToElementByText("Documents(s)", DriverManager.getMobileDriver());


		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());
			creditDaysHeaderValidation();
			enterDataIntoCreditDaysTextField(CreditDays);
			scrollToElementByText("Documents(s)", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(creditLimits_Header)) {
			creditLimitHeaderValidation();
			enterDataIntoCreditLimitTextField(CreditDays);

		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());
			creditDaysHeaderValidation();
			enterDataIntoCreditLimitTextField(creditLimit);
		}

		if (isElementDisplayed(initialOutStanding_Header)) {
			initialOutstandingHeaderValidation();
			enterDataIntoInitialOutstandingTextField(initialOutstanding);
		} else {
			scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());
			initialOutstandingHeaderValidation();
			enterDataIntoInitialOutstandingTextField(initialOutstanding);
		}

		if (isElementDisplayed(customerDocumentAddHeader)) {
			CustomerdocumentHeaderValidation();
			clickDOcumentAddBTN();
			if (isElementDisplayed(allowDocumentUploadPermission)) {
				clickallowDocumentUploadPermissionpopup();
				clickallowpopupBTN();
			} else {
				CustomerDocumentTitleHeaderValidation();
				enterDataIntoDocumentTitleField(documentTitle);
				// clickOnSelectDocumentFile();
				uploadFile(Filepath);
				clickAddBTN();
		}
		}
		
		else {
			scrollToElementByText("Document(S)", DriverManager.getMobileDriver());
			CustomerdocumentHeaderValidation();
			clickDOcumentAddBTN();
			// clickallowDocumentUploadPermissionpopup();
			// clickallowpopupBTN();
			CustomerDocumentTitleHeaderValidation();
			enterDataIntoDocumentTitleField(documentTitle);
			// clickOnSelectDocumentFile();
			uploadFile(Filepath);
			clickAddBTN();
		}
		if (isElementDisplayed(business_InforSection)) {
			clickOnBusinessInfo();
		} else {
			scrollToElementByText("Business Information", DriverManager.getMobileDriver());
			clickOnBusinessInfo();

		}

		if (isElementDisplayed(vatNumberHeader)) {
			vatNumNberameHeaderValidation();
			enterDataIntoVATNo(VAT_No);
		}

		else {
			scrollToElementByText("VAT No", DriverManager.getMobileDriver());
			vatNumNberameHeaderValidation();
			enterDataIntoVATNo(VAT_No);
		}

		if (isElementDisplayed(gstin_NumberHeader)) {
			gstinHeaderValidation();
			enterDataIntoGSTINfield(GSTIN_NO);
		}

		else {
			scrollToElementByText("GSTIN", DriverManager.getMobileDriver());
			gstinHeaderValidation();
			enterDataIntoGSTINfield(GSTIN_NO);
		}

		if (isElementDisplayed(tin_NumberHeader)) {
			tinHeaderValidation();
			enterDataIntoTINfield(TIN_NO);
		}

		else {
			scrollToElementByText("TIN", DriverManager.getMobileDriver());
			tinHeaderValidation();
			enterDataIntoTINfield(TIN_NO);
		}

		if (isElementDisplayed(registration_NumberHeader)) {
			registrationHeaderValidation();
			enterDataIntoRegistrationNumberfield(RegistrationNumber);
		}

		else {
			scrollToElementByText("Registration No", DriverManager.getMobileDriver());
			registrationHeaderValidation();
			enterDataIntoRegistrationNumberfield(RegistrationNumber);
		}
	}

	public void createB2B_BusinesswithMandatoryDetails(String companyName, String MobileNumber, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			companyNameHeaderValidation(BaseTest.platformType);
			enterDataIntoCompanynameField(companyName);

			if (isElementDisplayed(customerMobileNoHeaderEle)) {
				CustomerMobileNoHeaderValidation(BaseTest.platformType);
				enterDataIntoCustomerMobileNoField(MobileNumber);
			} else {
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				CustomerMobileNoHeaderValidation(BaseTest.platformType);
				enterDataIntoCustomerMobileNoField(MobileNumber);
			}
		}

		else {

		}
	}

	public void EditB2B_BusinesswithMandatoryDetails(String companyName, String MobileNumber, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			companyNameHeaderValidation(BaseTest.platformType);
			clearCustom(companyNameTextField, "companytext", TIMEOUT, DriverManager.getMobileDriver());
			enterDataIntoCompanynameField(companyName);

			if (isElementDisplayed(customerMobileNoHeaderEle)) {
				CustomerMobileNoHeaderValidation(BaseTest.platformType);
				clearCustom(customerMobileNoTextField, "mobile number", TIMEOUT, DriverManager.getMobileDriver());

				enterDataIntoCustomerMobileNoField(MobileNumber);
			} else {
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				CustomerMobileNoHeaderValidation(BaseTest.platformType);
				clearCustom(customerMobileNoTextField, "mobile number", TIMEOUT, DriverManager.getMobileDriver());
				enterDataIntoCustomerMobileNoField(MobileNumber);

				
			}
		}

		else {

		}
	}

	public void previewBusinessWithAllDetails_POS(String companyName, String mobileNo, String Email, String state,
			String city, String pincode, String Area, String street, String doorNo, String VAT, String GSTIN,
			String Pan, String TIN, String Registration, String Loyalty_Scheme, String CreditDays, String creditLimit,
			String initialOutstanding, String documentTitle) {
		if (isElementDisplayed(getCompanyName)) {
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		} else {
			scrollToElementByText("Company Name", DriverManager.getMobileDriver());
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		}
		if (isElementDisplayed(getMobileNumber)) {
			String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(mobile, mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			{
				String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(mobile, mobileNo);
			}

			if (isElementDisplayed(getEmail)) {
				String email = getAttributeValue(getEmail, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(email, Email);
			} else {
				scrollToElementByText("Email", DriverManager.getMobileDriver());
				{
					String email = getAttributeValue(getEmail, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(email, Email);
				}
			}

			if (isElementDisplayed(getState)) {
				String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(satetname, state);
			} else {
				scrollToElementByText("State", DriverManager.getMobileDriver());
				{
					String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(satetname, state);
				}
			}

			if (isElementDisplayed(getCity)) {
				String cityname = getAttributeValue(getCity, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(cityname, city);
			} else {
				scrollToElementByText("City", DriverManager.getMobileDriver());
				{
					String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(satetname, state);
				}
			}

			if (isElementDisplayed(getPincode)) {
				String pincodename = getAttributeValue(getPincode, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(pincodename, pincode);
			} else {
				scrollToElementByText("Pincode", DriverManager.getMobileDriver());
				{
					String pincodename = getAttributeValue(getPincode, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(pincodename, pincode);
				}
			}

			if (isElementDisplayed(getArea)) {
				String areaname = getAttributeValue(getArea, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(areaname, Area);
			} else {
				scrollToElementByText("Area", DriverManager.getMobileDriver());
				{
					String areaname = getAttributeValue(getArea, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(areaname, Area);
				}
			}

			if (isElementDisplayed(getStreetName)) {
				String streetname = getAttributeValue(getStreetName, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(streetname, street);
			} else {
				scrollToElementByText("Street Name", DriverManager.getMobileDriver());
				{
					String streetname = getAttributeValue(getStreetName, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(streetname, street);
				}
			}

			if (isElementDisplayed(getDoorNumber)) {
				String doorname = getAttributeValue(getDoorNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(doorname, doorNo);
			} else {
				scrollToElementByText("Door No", DriverManager.getMobileDriver());
				{
					String doorname = getAttributeValue(getDoorNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(doorname, doorNo);
				}
			}

			if (isElementDisplayed(getVATNumber)) {
				String vatNoname = getAttributeValue(getVATNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(vatNoname, VAT);
			} else {
				scrollToElementByText("VAT No", DriverManager.getMobileDriver());
				{
					String vatNoname = getAttributeValue(getVATNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(vatNoname, VAT);
				}
			}

			if (isElementDisplayed(getGSTIN)) {
				String GSTINname = getAttributeValue(getGSTIN, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(GSTINname, GSTIN);
			} else {
				scrollToElementByText("GSTIN", DriverManager.getMobileDriver());

				{
					String GSTINname = getAttributeValue(getGSTIN, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(GSTINname, GSTIN);
				}
			}

			if (isElementDisplayed(getPANNumber)) {
				String pannumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(pannumber, Pan);
			} else {
				scrollToElementByText("PAN", DriverManager.getMobileDriver());

				{
					String pannumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(pannumber, Pan);
				}
			}

		}

		if (isElementDisplayed(getTINNumber)) {
			String tinnumber = getAttributeValue(getTINNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(tinnumber, TIN);
		} else {
			scrollToElementByText("TIN", DriverManager.getMobileDriver());

			{
				String tinnumber = getAttributeValue(getTINNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(tinnumber, TIN);
			}
		}

		if (isElementDisplayed(getRegistrationNumber)) {
			String registrationnumber = getAttributeValue(getRegistrationNumber, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(registrationnumber, Registration);
		} else {
			scrollToElementByText("Registration No", DriverManager.getMobileDriver());

			{
				String registrationnumber = getAttributeValue(getRegistrationNumber, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(registrationnumber, Registration);
			}
		}

		if (isElementDisplayed(getCreditDays)) {
			String credit = getAttributeValue(getCreditDays, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(credit, CreditDays);
		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());

			{
				String credit = getAttributeValue(getCreditDays, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(credit, CreditDays);

			}
		}

		if (isElementDisplayed(getCreditLimit)) {
			String creditlimit = getAttributeValue(getCreditLimit, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(creditlimit, creditLimit);
		} else {
			scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());

			{
				String creditlimit = getAttributeValue(getCreditLimit, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(creditlimit, creditLimit);

			}
		}

		if (isElementDisplayed(getInitialOutstanding)) {
			String initialOut = getAttributeValue(getInitialOutstanding, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(initialOut, initialOutstanding);
		} else {
			scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());

			{
				String initialOut = getAttributeValue(getInitialOutstanding, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(initialOut, initialOutstanding);

			}
		}

		if (isElementDisplayed(getDocumentName)) {
			String doc = getAttributeValue(getDocumentName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(doc, documentTitle);
		} else {
			scrollToElementByText("Document(s)", DriverManager.getMobileDriver());

			{
				String doc = getAttributeValue(getDocumentName, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(doc, documentTitle);
			}
		}

	}

	public void previewBusinessWithMandatoryDetails_POS(String companyName, String mobileNo) {
		if (isElementDisplayed(getCompanyName)) {
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		} else {
			scrollToElementByText("Company Name", DriverManager.getMobileDriver());
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		}
		if (isElementDisplayed(getMobileNumber)) {
			String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(mobile, mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			{
				String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(mobile, mobileNo);
			}

		}
	}

	public void previewCustomerWithMandatoryDetails_POS(String companyName, String mobileNo) {
		if (isElementDisplayed(getCustomerFirstName)) {
			String cmpName = getAttributeValue(getCustomerFirstName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		} else {
			scrollToElementByText("First Name", DriverManager.getMobileDriver());
			String cmpName = getAttributeValue(getCustomerFirstName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		}
		if (isElementDisplayed(getCustomerMobilenumber)) {
			String mobile = getAttributeValue(getCustomerMobilenumber, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(mobile, mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			{
				String mobile = getAttributeValue(getCustomerMobilenumber, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(mobile, mobileNo);
			}

		}
	}

	public void createInactiveBusinessWithAllDetails_POS(String companyName, String mobileNo, String AlternateMobileNo,
			String Email, String state, String city, String pincode, String Area, String street, String doorNo,
			String Address, String Pan, String Aadhar, String Loyalty_Scheme, String CreditDays, String creditLimit,
		    String documentTitle, String Filepath, String VAT_No, String GSTIN_NO,
			String TIN_NO, String RegistrationNumber) throws Exception {

		companyNameHeaderValidation(BaseTest.platformType);
		enterDataIntoCompanynameField(companyName);

		if (isElementDisplayed(active)) {
			clickOnActive();
		} else {
			scrollToElementByText("Active", DriverManager.getMobileDriver());
			clickOnActive();

		}

		if (isElementDisplayed(customerMobileNoHeaderEle)) {
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			CustomerMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoCustomerMobileNoField(mobileNo);
		}

		if (isElementDisplayed(customerAlternateMobileNoHeader)) {
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);
			dbp.scrollUntilVisible(DriverManager.getMobileDriver(), customerEmailTextField, 10);

		}

		else {
			scrollToElementByText("Alternative Phone No", DriverManager.getMobileDriver());
			CustomerAlternateMobileNoHeaderValidation();
			enterDataIntoCustomerAlternateMobileNoField(AlternateMobileNo);
			dbp.scrollUntilVisible(DriverManager.getMobileDriver(), customerEmailTextField, 10);


		}

		if (isElementDisplayed(customerEmailTextField)) {
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);
			scrollToElementByText("State", DriverManager.getMobileDriver());


		}

		else {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			CustomerEmailHeaderValidation();
			enterDataIntoEmailField(Email);
		}

		if (isElementDisplayed(customerStateDropdown)) {
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);
			scrollToElementByText("City", DriverManager.getMobileDriver());


		} else {
			scrollToElementByText("State", DriverManager.getMobileDriver());
			clickStateDropdown();
			enterStateOrCityNameIntoSearchiconField(state);
			selectDropdownOption(state);
			scrollToElementByText("City", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerCityDropdown)) {
			CustomerCityHeaderValidation();
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());


			
		}

		else {
			scrollToElementByText("City", DriverManager.getMobileDriver());
			clickCityDropdown();
			enterStateOrCityNameIntoSearchiconField(city);
			selectDropdownOption(city);
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerPincodeHeader)) {
			CustomerPincodeHeaderValidation(BaseTest.platformType);
			enterDataIntoPincodeField(pincode);
			scrollToElementByText("Area", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			CustomerPincodeHeaderValidation(BaseTest.platformType);
			enterDataIntoPincodeField(pincode);
			scrollToElementByText("Area", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAreaHeader)) {
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
			scrollToElementByText("StreetName", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Area", DriverManager.getMobileDriver());
			CustomerAreaHeaderValidation();
			enterDataIntoAreaField(Area);
			scrollToElementByText("StreetName", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerSTNameHeader)) {
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Street Name", DriverManager.getMobileDriver());
			CustomerStreetHeaderValidation();
			enterDataIntoStreetField(street);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerDoorNoHeader)) {
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
			scrollToElementByText("Address", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Door No", DriverManager.getMobileDriver());
			CustomerDoorNoHeaderValidation();
			enterDataIntoDoorNoField(doorNo);
			scrollToElementByText("Door No", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAddressHeader)) {
			scrollToElementByText("Address", DriverManager.getMobileDriver());
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Address", DriverManager.getMobileDriver());
			CustomerAddressHeaderValidation();
			enterDataIntoAddressField(Address);
			scrollToElementByText("PAN", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerPANHeader)) {
			CustomerPANHeaderValidation(BaseTest.platformType);
			enterDataIntoPANField(Pan);
		} else {
			scrollToElementByText("PAN", DriverManager.getMobileDriver());
			CustomerPANHeaderValidation(BaseTest.platformType);
			enterDataIntoPANField(Pan);
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(customerAadhaarHeader)) {
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
			scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

		} else {
			scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			CustomerAadharHeaderValidation();
			enterDataIntoAadharField(Aadhar);
			scrollToElementByText("Referrer Name", DriverManager.getMobileDriver());

		}
		if (isElementDisplayed(loyalty_SchemeDropdownHeader)) {
			clickLoyaltySchemeDropdown();
			enterDataIntoSearchBar(Loyalty_Scheme);
			selectSchemeDropdownOption();

		} else {
			scrollToElementByText("Loyalty Scheme", DriverManager.getMobileDriver());
			clickLoyaltySchemeDropdown();
			enterDataIntoSearchBar(Loyalty_Scheme);
			selectSchemeDropdownOption();
		}
		if (isElementDisplayed(creditDays_Header)) {
			creditDaysHeaderValidation();
			enterDataIntoCreditDaysTextField(CreditDays);
			scrollToElementByText("Documents(s)", DriverManager.getMobileDriver());


		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());
			creditDaysHeaderValidation();
			enterDataIntoCreditDaysTextField(CreditDays);
			scrollToElementByText("Documents(s)", DriverManager.getMobileDriver());

		}

		if (isElementDisplayed(creditLimits_Header)) {
			creditLimitHeaderValidation();
			enterDataIntoCreditLimitTextField(CreditDays);

		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());
			creditDaysHeaderValidation();
			enterDataIntoCreditLimitTextField(creditLimit);
		}

//		if (isElementDisplayed(initialOutStanding_Header)) {
//			initialOutstandingHeaderValidation();
//			enterDataIntoInitialOutstandingTextField(initialOutstanding);
//		} else {
//			scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());
//			initialOutstandingHeaderValidation();
//			enterDataIntoInitialOutstandingTextField(initialOutstanding);
//		}

		if (isElementDisplayed(customerDocumentAddHeader)) {
			CustomerdocumentHeaderValidation();
			clickDOcumentAddBTN();
			if (isElementDisplayed(allowDocumentUploadPermission)) {
				clickallowDocumentUploadPermissionpopup();
				clickallowpopupBTN();
			} else {
				CustomerDocumentTitleHeaderValidation();
				enterDataIntoDocumentTitleField(documentTitle);
				// clickOnSelectDocumentFile();
				uploadFile(Filepath);
				clickAddBTN();
			}
		} else {
			scrollToElementByText("Document(S)", DriverManager.getMobileDriver());
			CustomerdocumentHeaderValidation();
			clickDOcumentAddBTN();
			// clickallowDocumentUploadPermissionpopup();
			// clickallowpopupBTN();
			CustomerDocumentTitleHeaderValidation();
			enterDataIntoDocumentTitleField(documentTitle);
			// clickOnSelectDocumentFile();
			uploadFile(Filepath);
			clickAddBTN();
		}
		if (isElementDisplayed(business_InforSection)) {
			clickOnBusinessInfo();
		} else {
			scrollToElementByText("Business Information", DriverManager.getMobileDriver());
			clickOnBusinessInfo();

		}

		if (isElementDisplayed(vatNumberHeader)) {
			vatNumNberameHeaderValidation();
			enterDataIntoVATNo(VAT_No);
		}

		else {
			scrollToElementByText("VAT No", DriverManager.getMobileDriver());
			vatNumNberameHeaderValidation();
			enterDataIntoVATNo(VAT_No);
		}

		if (isElementDisplayed(gstin_NumberHeader)) {
			gstinHeaderValidation();
			enterDataIntoGSTINfield(GSTIN_NO);
		}

		else {
			scrollToElementByText("GSTIN", DriverManager.getMobileDriver());
			gstinHeaderValidation();
			enterDataIntoGSTINfield(GSTIN_NO);
		}

		if (isElementDisplayed(tin_NumberHeader)) {
			tinHeaderValidation();
			enterDataIntoTINfield(TIN_NO);
		}

		else {
			scrollToElementByText("TIN", DriverManager.getMobileDriver());
			tinHeaderValidation();
			enterDataIntoTINfield(TIN_NO);
		}

		if (isElementDisplayed(registration_NumberHeader)) {
			registrationHeaderValidation();
			enterDataIntoRegistrationNumberfield(RegistrationNumber);
		}

		else {
			scrollToElementByText("Registration No", DriverManager.getMobileDriver());
			registrationHeaderValidation();
			enterDataIntoRegistrationNumberfield(RegistrationNumber);
		}
	}

	public void previewCustomerWithAllDetails_POS(String companyName, String mobileNo, String Email, String state,
			String city, String pincode, String Area, String street, String doorNo, String VAT, String GSTIN,
			String Pan, String TIN, String Registration, String Loyalty_Scheme, String CreditDays, String creditLimit,
			String initialOutstanding, String documentTitle) {
		if (isElementDisplayed(getCompanyName)) {
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		} else {
			scrollToElementByText("Company Name", DriverManager.getMobileDriver());
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		}
		if (isElementDisplayed(getMobileNumber)) {
			String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(mobile, mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			{
				String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(mobile, mobileNo);
			}

			if (isElementDisplayed(getEmail)) {
				String email = getAttributeValue(getEmail, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(email, Email);
			} else {
				scrollToElementByText("Email", DriverManager.getMobileDriver());
				{
					String email = getAttributeValue(getEmail, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(email, Email);
				}
			}

			if (isElementDisplayed(getState)) {
				String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(satetname, state);
			} else {
				scrollToElementByText("State", DriverManager.getMobileDriver());
				{
					String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(satetname, state);
				}
			}

			if (isElementDisplayed(getCity)) {
				String cityname = getAttributeValue(getCity, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(cityname, city);
			} else {
				scrollToElementByText("City", DriverManager.getMobileDriver());
				{
					String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(satetname, state);
				}
			}

			if (isElementDisplayed(getPincode)) {
				String pincodename = getAttributeValue(getPincode, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(pincodename, pincode);
			} else {
				scrollToElementByText("Pincode", DriverManager.getMobileDriver());
				{
					String pincodename = getAttributeValue(getPincode, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(pincodename, pincode);
				}
			}

			if (isElementDisplayed(getArea)) {
				String areaname = getAttributeValue(getArea, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(areaname, Area);
			} else {
				scrollToElementByText("Area", DriverManager.getMobileDriver());
				{
					String areaname = getAttributeValue(getArea, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(areaname, Area);
				}
			}

			if (isElementDisplayed(getStreetName)) {
				String streetname = getAttributeValue(getStreetName, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(streetname, street);
			} else {
				scrollToElementByText("Street Name", DriverManager.getMobileDriver());
				{
					String streetname = getAttributeValue(getStreetName, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(streetname, street);
				}
			}

			if (isElementDisplayed(getDoorNumber)) {
				String doorname = getAttributeValue(getDoorNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(doorname, doorNo);
			} else {
				scrollToElementByText("Door No", DriverManager.getMobileDriver());
				{
					String doorname = getAttributeValue(getDoorNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(doorname, doorNo);
				}
			}

			if (isElementDisplayed(getVATNumber)) {
				String vatNoname = getAttributeValue(getVATNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(vatNoname, VAT);
			} else {
				scrollToElementByText("VAT No", DriverManager.getMobileDriver());
				{
					String vatNoname = getAttributeValue(getVATNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(vatNoname, VAT);
				}
			}

			if (isElementDisplayed(getGSTIN)) {
				String GSTINname = getAttributeValue(getGSTIN, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(GSTINname, GSTIN);
			} else {
				scrollToElementByText("GSTIN", DriverManager.getMobileDriver());

				{
					String GSTINname = getAttributeValue(getGSTIN, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(GSTINname, GSTIN);
				}
			}

			if (isElementDisplayed(getPANNumber)) {
				String pannumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(pannumber, Pan);
			} else {
				scrollToElementByText("PAN", DriverManager.getMobileDriver());

				{
					String pannumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(pannumber, Pan);
				}
			}

		}

		if (isElementDisplayed(getTINNumber)) {
			String tinnumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(tinnumber, TIN);
		} else {
			scrollToElementByText("TIN", DriverManager.getMobileDriver());

			{
				String tinnumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(tinnumber, TIN);
			}
		}

		if (isElementDisplayed(getRegistrationNumber)) {
			String registrationnumber = getAttributeValue(getRegistrationNumber, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(registrationnumber, Registration);
		} else {
			scrollToElementByText("Registration No", DriverManager.getMobileDriver());

			{
				String registrationnumber = getAttributeValue(getRegistrationNumber, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(registrationnumber, Registration);
			}
		}

		if (isElementDisplayed(getCreditDays)) {
			String credit = getAttributeValue(getCreditDays, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(credit, CreditDays);
		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());

			{
				String credit = getAttributeValue(getCreditDays, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(credit, CreditDays);

			}
		}

		if (isElementDisplayed(getCreditLimit)) {
			String creditlimit = getAttributeValue(getCreditLimit, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(creditlimit, creditLimit);
		} else {
			scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());

			{
				String creditlimit = getAttributeValue(getCreditLimit, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(creditlimit, creditLimit);

			}
		}

		if (isElementDisplayed(getInitialOutstanding)) {
			String initialOut = getAttributeValue(getInitialOutstanding, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(initialOut, initialOutstanding);
		} else {
			scrollToElementByText("Initial Outstanding", DriverManager.getMobileDriver());

			{
				String initialOut = getAttributeValue(getInitialOutstanding, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(initialOut, initialOutstanding);

			}
		}

		if (isElementDisplayed(getDocumentName)) {
			String doc = getAttributeValue(getDocumentName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(doc, documentTitle);
		} else {
			scrollToElementByText("Document(s)", DriverManager.getMobileDriver());

			{
				String doc = getAttributeValue(getDocumentName, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(doc, documentTitle);
			}
		}

	}

	public void selectPaymentMode(String paymentMode) {

		try {
			scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']",
					DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + paymentMode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info("payment mode " + paymentMode + " clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Failed to click on payment mode '" + paymentMode + "'", e);
			throw e;
		}
	}

	public void tapCustomKeyboardKey(String key) {
		AppiumDriver driver = DriverManager.getMobileDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			WebElement keyboardView = wait.until(ExpectedConditions
					.visibilityOfElementLocated(AppiumBy.id("cloud.effiasoft.justbillingstd:id/keyboard_view")));

			int startX = keyboardView.getLocation().getX();
			int startY = keyboardView.getLocation().getY();
			int width = keyboardView.getSize().getWidth();
			int height = keyboardView.getSize().getHeight();

			int leftWidth = (int) (width * 0.7);
			int rightWidth = width - leftWidth;

			int tapX, tapY;

			if (key.matches("[0-9]")) {
				// Tapping number keys
				int number = Integer.parseInt(key);
				int keyHeight = height / 10;
				tapX = startX + (leftWidth / 2);
				tapY = startY + number * keyHeight + (keyHeight / 2);

			} else {
				// Tapping right-side buttons based on position
				// Cross (0), Clr (1), Enter (2) - stacked vertically
				int index;
				switch (key.toLowerCase()) {
				case "cross":
					index = 0;
					break;
				case "clr":
					index = 1;
					break;
				case "enter":
					index = 2;
					break;
				default:
					throw new IllegalArgumentException("Unsupported key: " + key);
				}

				int specialKeyHeight = height / 3;
				tapX = startX + leftWidth + (rightWidth / 2);
				tapY = startY + index * specialKeyHeight + (specialKeyHeight / 2);
			}

			performTap(tapX, tapY);
			BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Tapped key: " + key);

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to tap key: " + key, e);
		}
	}

	private void performTap(int x, int y) {
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);
		tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(100)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		DriverManager.getMobileDriver().perform(List.of(tap));
	}

	public String fetchAdvanceReceivedNo() {
		try {
			String price = advancePaidNo.getText();

			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + price);
			return price;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
	}

	public void clickOnSearchedAdvancePaidRecord(String AdvancePaid) {

		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + AdvancePaid + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class)
					.info(CLASS_NAME + "-" + "searched Supplier" + AdvancePaid + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to click on searched Supplier '" + AdvancePaid + "'", e);
			throw e;

		}
	}

	public void advanceReceivedPaymentForCustomer() {
		clickOnAdvancePayButton();
		clickOnAdvanceAddIcon();
		netReceivaleHeaderValidation();
		int price = 1000;
		String netpaybleAmount = String.valueOf(price);
		enterDataNetReceivableTextField(netpaybleAmount);
		clickOnAdvanceRecevaleSaveIcon();
		selectPaymentMode("Cash");
		tapCustomKeyboardKey("enter");
		String advancePaidNo = fetchAdvanceReceivedNo();
		System.out.println("Advance Receivale number is " + advancePaidNo);

	}

//Created By Debasish on 10/12/2025
	public String newadvanceReceivedPaymentForCustomer(int price) {
		clickOnAdvancePayButton();
		clickOnAdvanceAddIcon();
		netReceivaleHeaderValidation();

		String netpaybleAmount = String.valueOf(price);
		enterDataNetReceivableTextField(netpaybleAmount);
		clickOnAdvanceRecevaleSaveIcon();
		selectPaymentMode("Cash");
		tapCustomKeyboardKey("enter");
		String advancePaidNo = fetchAdvanceReceivedNo();
		System.out.println("Advance Receivale number is " + advancePaidNo);
		return advancePaidNo;

	}

	public void mandatoryFieldValidationForCustomer(String platform, String CustomerName) {

		if (platform.equalsIgnoreCase("android")) {

			try {

				String strErrorMsg = DriverManager.getMobileDriver().findElement(By.xpath(
						"//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']"))
						.getText();
				Assert.assertEquals(strErrorMsg.trim(), "Please enter a first name");
				CustomerFirstnameHeaderValidation(BaseTest.platformType);
				enterDataIntoCustomerFirstnameField(CustomerName);
				clickSaveIcon();
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				String strErrorMsg2 = DriverManager.getMobileDriver().findElement(By.xpath(
						"//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']"))
						.getText();
				Assert.assertEquals(strErrorMsg2.trim(), "Please enter a mobile number");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "category name exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "category name exist error message validation fail",
						e);
				throw e;
			}
		}

		else {

		}

	}

	public void mandatoryFieldValidationForBusiness(String platform, String companyname) {

		if (platform.equalsIgnoreCase("android")) {

			try {

				String strErrorMsg = DriverManager.getMobileDriver().findElement(By.xpath(
						"//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']"))
						.getText();
				Assert.assertEquals(strErrorMsg.trim(), "Please enter a company name");
				companyNameHeaderValidation(BaseTest.platformType);
				enterDataIntoCompanynameField(companyname);
				clickSaveIcon();
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				String strErrorMsg2 = DriverManager.getMobileDriver().findElement(By.xpath(
						"//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']"))
						.getText();
				Assert.assertEquals(strErrorMsg2.trim(), "Please enter a mobile number");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "category name exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "category name exist error message validation fail",
						e);
				throw e;
			}
		}

		else {

		}

	}

	public void delete_Documnet() {

		if (isElementDisplayed(customerDocumentHeader)) {
			clickOnDeleteDocIcon();
			clickOnYesOption();

		} else {
			scrollToElementByText("Document(s)", DriverManager.getMobileDriver());
			clickOnDeleteDocIcon();
			clickOnYesOption();

		}

	}

	public boolean isDocumentDeleted(String docTitle) {
		By docLocator = By.xpath("//android.widget.TextView[@text='" + docTitle + "']");

		// findElements() NEVER throws NoSuchElementException
		List<WebElement> elements = DriverManager.getMobileDriver().findElements(docLocator);

		// if list is empty → document is deleted
		return elements.isEmpty();
	}

	public void clickProdcut_Dropdown() {
		try {
			clickCustom(product_Dropdown, "product_Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "discount  dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discount  dropdown ", e);
			throw e;
		}
	}

	public void enterDataInto_ProductSearchBar(String productName) {

		try {
			sendKeys(product_SearchBar, " productName searchbar", productName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " productName searchbarvalue entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered  productName searchbar", e);
			throw e;
		}
	}

	public void clickOnSearchedProduct(String product) {
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + product + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "searched customer" + product + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on searched customer '" + product + "'",
					e);
			throw e;
		}
	}

	public void clickDiscountRule_Dropdown() {
		try {
			clickCustom(discountRule_Dropdown, "discountDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "discount  dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discount  dropdown ", e);
			throw e;
		}
	}

	public void enterDataInto_DiscountRuleSearchBar(String discountRule) {

		try {
			sendKeys(product_SearchBar, " productName searchbar", discountRule, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " productName searchbarvalue entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered  productName searchbar", e);
			throw e;
		}
	}

	public void clickOnSearchedDiscountRule(String product) {
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + product + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "searched customer" + product + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on searched customer '" + product + "'",
					e);
			throw e;
		}
	}

	public void clickSchemeDiscountRule_Dropdown() {
		try {
			clickCustom(schemeDiscountRule_Dropdown, "discountDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "discount  dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discount  dropdown ", e);
			throw e;
		}
	}

	public void enterDataInto_SchemeDiscountRuleSearchBar(String discountRule) {

		try {
			sendKeys(product_SearchBar, " productName searchbar", discountRule, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + " productName searchbarvalue entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered  productName searchbar", e);
			throw e;
		}
	}

	public void clickOnSearchedSchemeDiscountRule(String product) {
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + product + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "searched customer" + product + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on searched customer '" + product + "'",
					e);
			throw e;
		}
	}

	public void clickCustomerDiscountSaveIcon() {
		try {
			clickCustom(customerDiscountSaveButton, "customerDiscountSaveButton", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerDiscountSaveButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click customerDiscountSaveButton ", e);
			throw e;
		}
	}

	public void verifyCreatedCustomerDiscount(String Customer, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {

				By paymentLocator = By.xpath("//android.widget.TextView[@text='" + Customer + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				// clickCustom(ele, "payment mode selected", timeout,
				// DriverManager.getMobileDriver());
				String Brandnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(Brandnametext, Customer);

				BaseTest.getLogger(CustomerListPage.class)
						.info(CLASS_NAME + "-" + "payment mode" + Customer + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + Customer + "'",
						e);
				throw e;
			}
		}

		else {

		}
	}

	public void newCustomer_Discount(String customerName, String product, String DiscountRule,
			String schemeDiscount_Rule) {

//	String cust_Name = DriverManager.getMobileDriver()
//			.findElement(By.xpath("//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer\"]")).getText();

		String cust_Name = getAttributeValue(customerNameInDiscount, DriverManager.getMobileDriver(), TIMEOUT, "text");
		Assert.assertEquals(cust_Name, customerName);
		clickProdcut_Dropdown();
		enterDataInto_ProductSearchBar(product);
		clickOnSearchedProduct(product);
		clickDiscountRule_Dropdown();
		enterDataInto_DiscountRuleSearchBar(DiscountRule);
		clickOnSearchedDiscountRule(DiscountRule);
		clickSchemeDiscountRule_Dropdown();
		enterDataInto_SchemeDiscountRuleSearchBar(schemeDiscount_Rule);
		clickOnSearchedSchemeDiscountRule(schemeDiscount_Rule);

		clickCustomerDiscountSaveIcon();

	}

	
	
	public void previewInactiveBusinessWithAllDetails_POS(String companyName, String mobileNo, String Email, String state,
			String city, String pincode, String Area, String street, String doorNo, String VAT, String GSTIN,
			String Pan, String TIN, String Registration, String Loyalty_Scheme, String CreditDays, String creditLimit,
			 String documentTitle) {
		if (isElementDisplayed(getCompanyName)) {
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		} else {
			scrollToElementByText("Company Name", DriverManager.getMobileDriver());
			String cmpName = getAttributeValue(getCompanyName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(cmpName, companyName);
		}
		if (isElementDisplayed(getMobileNumber)) {
			String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(mobile, mobileNo);
		} else {
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			{
				String mobile = getAttributeValue(getMobileNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(mobile, mobileNo);
			}

			if (isElementDisplayed(getEmail)) {
				String email = getAttributeValue(getEmail, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(email, Email);
			} else {
				scrollToElementByText("Email", DriverManager.getMobileDriver());
				{
					String email = getAttributeValue(getEmail, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(email, Email);
				}
			}

			if (isElementDisplayed(getState)) {
				String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(satetname, state);
			} else {
				scrollToElementByText("State", DriverManager.getMobileDriver());
				{
					String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(satetname, state);
				}
			}

			if (isElementDisplayed(getCity)) {
				String cityname = getAttributeValue(getCity, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(cityname, city);
			} else {
				scrollToElementByText("City", DriverManager.getMobileDriver());
				{
					String satetname = getAttributeValue(getState, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(satetname, state);
				}
			}

			if (isElementDisplayed(getPincode)) {
				String pincodename = getAttributeValue(getPincode, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(pincodename, pincode);
			} else {
				scrollToElementByText("Pincode", DriverManager.getMobileDriver());
				{
					String pincodename = getAttributeValue(getPincode, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(pincodename, pincode);
				}
			}

			if (isElementDisplayed(getArea)) {
				String areaname = getAttributeValue(getArea, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(areaname, Area);
			} else {
				scrollToElementByText("Area", DriverManager.getMobileDriver());
				{
					String areaname = getAttributeValue(getArea, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(areaname, Area);
				}
			}

			if (isElementDisplayed(getStreetName)) {
				String streetname = getAttributeValue(getStreetName, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(streetname, street);
			} else {
				scrollToElementByText("Street Name", DriverManager.getMobileDriver());
				{
					String streetname = getAttributeValue(getStreetName, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(streetname, street);
				}
			}

			if (isElementDisplayed(getDoorNumber)) {
				String doorname = getAttributeValue(getDoorNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(doorname, doorNo);
			} else {
				scrollToElementByText("Door No", DriverManager.getMobileDriver());
				{
					String doorname = getAttributeValue(getDoorNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(doorname, doorNo);
				}
			}

			if (isElementDisplayed(getVATNumber)) {
				String vatNoname = getAttributeValue(getVATNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(vatNoname, VAT);
			} else {
				scrollToElementByText("VAT No", DriverManager.getMobileDriver());
				{
					String vatNoname = getAttributeValue(getVATNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(vatNoname, VAT);
				}
			}

			if (isElementDisplayed(getGSTIN)) {
				String GSTINname = getAttributeValue(getGSTIN, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(GSTINname, GSTIN);
			} else {
				scrollToElementByText("GSTIN", DriverManager.getMobileDriver());

				{
					String GSTINname = getAttributeValue(getGSTIN, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(GSTINname, GSTIN);
				}
			}

			if (isElementDisplayed(getPANNumber)) {
				String pannumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(pannumber, Pan);
			} else {
				scrollToElementByText("PAN", DriverManager.getMobileDriver());

				{
					String pannumber = getAttributeValue(getPANNumber, DriverManager.getMobileDriver(), TIMEOUT,
							"text");
					Assert.assertEquals(pannumber, Pan);
				}
			}

		}

		if (isElementDisplayed(getTINNumber)) {
			String tinnumber = getAttributeValue(getTINNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(tinnumber, TIN);
		} else {
			scrollToElementByText("TIN", DriverManager.getMobileDriver());

			{
				String tinnumber = getAttributeValue(getTINNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(tinnumber, TIN);
			}
		}

		if (isElementDisplayed(getRegistrationNumber)) {
			String registrationnumber = getAttributeValue(getRegistrationNumber, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(registrationnumber, Registration);
		} else {
			scrollToElementByText("Registration No", DriverManager.getMobileDriver());

			{
				String registrationnumber = getAttributeValue(getRegistrationNumber, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(registrationnumber, Registration);
			}
		}

		if (isElementDisplayed(getCreditDays)) {
			String credit = getAttributeValue(getCreditDays, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(credit, CreditDays);
		} else {
			scrollToElementByText("Credit days", DriverManager.getMobileDriver());

			{
				String credit = getAttributeValue(getCreditDays, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(credit, CreditDays);

			}
		}

		if (isElementDisplayed(getCreditLimit)) {
			String creditlimit = getAttributeValue(getCreditLimit, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(creditlimit, creditLimit);
		} else {
			scrollToElementByText("Credit Limit", DriverManager.getMobileDriver());

			{
				String creditlimit = getAttributeValue(getCreditLimit, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(creditlimit, creditLimit);

			}
		}

		

		if (isElementDisplayed(getDocumentName)) {
			String doc = getAttributeValue(getDocumentName, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(doc, documentTitle);
		} else {
			scrollToElementByText("Document(s)", DriverManager.getMobileDriver());

			{
				String doc = getAttributeValue(getDocumentName, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(doc, documentTitle);
			}
		}

	}

}
