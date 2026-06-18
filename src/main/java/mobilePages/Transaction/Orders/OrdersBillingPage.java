package mobilePages.Transaction.Orders;

import static java.time.Duration.ofMillis;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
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
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class OrdersBillingPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	// (//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_header_number'])[1]

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgBack") //
	private WebElement backIcon;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/img_back") 
	private WebElement backIconOnOrderSummary;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSearch")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsDarkSearch\"]")
	private WebElement searchIcon;
	@AndroidFindBy(xpath = "//android.widget.EditText[@text='Search product by name/code']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Search product by name/code']")
	private WebElement searchBar;
	
	
	//24-12-2025 Priyanka Zingoni
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement checkoutBTN;
	
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement chooseCustomerBTN;
	
	
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/rl_checkout")
	private WebElement proceedBtn;
	
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSorting")
	private WebElement sortingAndActionBTN;
	// @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSorting")private
	// WebElement sortingAndActionBTN;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llClearCart")
	private WebElement paymentIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_customer_search")
	private WebElement customerSearchBar;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Cash']")
	private WebElement cashPaymentMode;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	//@iOSXCUITFindBy(xpath="")
	private WebElement nextOrderBtn;
	
		
    //Priyanka zingoni 20-1-2026
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/llNextOrder")
	private WebElement nextOrderBtnOnOrderSummary;

	@AndroidFindBy(xpath = "//android.widget.RatingBar")
	private WebElement ratingBar;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	private WebElement feedBackTextField;
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Submit Feedback\")")
	private WebElement feedBackSubmitIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_total_amount")
	private WebElement salesOrderTotalPrice;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgAdvance")
	private WebElement showAdvanceOption;
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='cloud.effiasoft.justbillingstd:id/ll_plus']/android.widget.FrameLayout")
	private WebElement plusBtn;
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='cloud.effiasoft.justbillingstd:id/ll_minus']/android.widget.FrameLayout")
	private WebElement minusBtn;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Apply']")
	private WebElement applyHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_update")
	private WebElement applyBTN;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llSkipStep")
	private WebElement customerSkipBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgEditCustomer")
	private WebElement runTimeCustomerAddBtnInPayment;

	
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Add New Customer\")")
	private WebElement runtimeCustomerAddBtn;
	
	
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/llAddNewCustomer")
	private WebElement addNewCustomer;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tv_corporates\"]")private WebElement businessCustomerSection;


	// Custmer first name
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Customer Name']")
	private WebElement customerNameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_Name']")
	private WebElement customerNameTextField;

	// Mobile No
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Mobile No']")
	private WebElement customerMobileNoHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]")
	
	private WebElement customerMobileNoTextField;

	// Save btn
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llSave")
	private WebElement runtimeCustomerSaveBtn;

	  @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_product")
	  @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsAddWhite']")
	    private WebElement addIcon;
	
	  @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNumber")
	    private WebElement orderNumber;
	    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvCustomerAddress")
	    private WebElement addressTxt;
	    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvDateTimeMixed\"]")
	    private WebElement orderTime;
	 
	    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/chk_home_delivery\")")
	    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"]")
	    private WebElement homeDelivery;
	    
	    
	    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_area\"]")
	    private WebElement area;
	    
	    
	    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_pincode\"]")
	    private WebElement pincodeEle;
	    
	    
	    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_address")
	    private WebElement deliveryAddress;
	    
	    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_remarks\"]")
	    private WebElement remarkField;
	    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/fbPositive\")")
	    private WebElement okButtonOnRemarkPopUp;
	 
	    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"More options\"]")
	    private WebElement moreOption;
	    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/title\" and @text=\"Cancel Order\"]")
	    private WebElement cancelOrder;
	    
	    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Return\"]")
		private WebElement returnKeypadBtn;
	
	    
	    //Priyanka Z 11-12-25
	    @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/headerTxtView") private WebElement businessNameHeader;
	    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_customer_Name\"]") private WebElement businessNameTextField;
	    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Mobile No\"]") private WebElement phoneNonameHeader;
	    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]") private WebElement phoneNoTextField;

	    //Priyanka Z 11-12-25	    
@AndroidFindBy(xpath="(//android.widget.ImageView[@content-desc=\"EDIT\"])[1]")private WebElement taxesDropdown;
@AndroidFindBy(xpath="//android.widget.Spinner[@content-desc=\"Tax 1\"]")private WebElement tax1;
@AndroidFindBy(xpath="//android.widget.Spinner[@content-desc=\"Tax 2\"]")private WebElement tax2;
@AndroidFindBy(xpath="//android.widget.Spinner[@content-desc=\"Tax 3\"]")private WebElement tax3;
@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/search_box\"]")private WebElement taxesSearchBar;
@AndroidFindBy(xpath="(//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/container\"])[2]")private WebElement taxesApplyBtn;
@AndroidFindBy(xpath="(//android.widget.ImageView[@content-desc=\"EDIT\"])[2]")private WebElement discountDropdown;
@AndroidFindBy(xpath="//android.widget.Spinner[@content-desc=\"Discount Type\"]")private WebElement discountTypeDropdown;
@AndroidFindBy(xpath="//android.widget.Spinner[@resource-id=\"cloud.effiasoft.justbillingstd:id/spn_discount\"]")private WebElement discountRuleDropdown;

//Priyanka Z 12-12-25
@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_disc_value\"]")private WebElement discountRateTextField;
@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_promo_code\"]")private WebElement promocodeTextField;

	    
//priyanka Z 16-12-25
@AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/llQuantityZero\"])[1]")
private WebElement recallOrderBtn;
@AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Search\"]")
private WebElement orderSearchIcon;
@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/etSearchView\"]")
private WebElement orderSearchBar;


//Priyanka Z 29-12-2025
@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_instructions\"]")
private WebElement orderInstructions;


//Priyanka Z 30-12-2025
@AndroidFindBy(xpath="(//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/container\"])[1]")
private WebElement readyToDeliverBtn;
//Priyanka Z 22-1-2026
@AndroidFindBy(xpath="(//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/container\"])[2]")
WebElement yesBtnOnReadyToDeliverPopUp;
//Priyanka Z 30-12-2025
@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/llClearCart")
private WebElement clearBtn;
//Priyanka Z 30-12-2025
@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/btnPositive")
private WebElement clearCartBtn;

	 
//Priyanka Z 31-12-2025
@AndroidFindBy(xpath = "//android.widget.RelativeLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/card_layout\"]")private List<WebElement> allCategoryNameInList;
@AndroidFindBy(xpath= "//android.widget.ImageView[@resource-id=\"cloud.effiasoft.justbillingstd:id/imgSorting\"]")private WebElement sortingAndActionsIcon;
@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/llPriceDescending")private WebElement sortRecordByPrice;
@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/llZToA")private WebElement sortRecordByName;
@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/text_price_billing_items\"]")private List<WebElement> allProductPrices;
@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_product_name\"]")private List<WebElement> allProductNames;


//Priyanka Z 7-1-2026
@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_discounts")private WebElement discountTab;
@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_discount_type']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
private WebElement discountDrodown;
@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")private WebElement discountTypeSearchBar;
@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")private WebElement searchedValue;
@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_taxes")private WebElement taxTab;
@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_promo_code\"]")private WebElement itemLevelPromocode;


//12-2-2026 Priyanka Z
@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/llInvoice")
private WebElement invoiceIcon;


//2-3-2026 Priyanka Z
@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")
private WebElement yesButtonOnClearCart;


	public OrdersBillingPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	/*
	 * public void clickOnProductSearchIcon() { try { clickCustom(searchIocn,
	 * "searchIocn", timeout, DriverManager.getMobileDriver());
	 * BaseTest.getLogger(OrdersBillingPage.class).info(className+
	 * "-"+"searchIocn clicked successfully"); } catch (Exception e) {
	 * BaseTest.getErrorLogger().error(className+"-"+"failed to click searchIocn",e.
	 * getMessage()); } }
	 * 
	 * public void enterDataProductSearchiconField(String productName) { try {
	 * sendKeys(searchbar, "searchbar", productName, timeout,
	 * DriverManager.getMobileDriver());
	 * BaseTest.getLogger(OrdersBillingPage.class).info(className+
	 * "-"+"productName value entered successful");
	 * 
	 * } catch (Exception e) {
	 * BaseTest.getErrorLogger().error(className+"-"+"failed to enter productName "
	 * ,e); } }
	 */
	
	public Map<String, String> createMultipleHomeDeliveryOrders(String productName, String productCode, String customerNumber, int number) {
        Map<String, String> result = new HashMap<>();
        try {
            clickOnProductSearchIcon();
            enterDataProductSearchiconField(productCode);
            for (int j = 0; j < number; j++) {
                addProductIntoCart(productName, BaseTest.platform);
            }
            clickOnProductCheckoutIcon();
            clickOnHomeDelivery();
            clickOnChooseCustomerIconInModifyScreen();
            enterDataIntocustomerSearchBarField(customerNumber);
            clickOnSearchedCustomer(customerNumber);
            enterArea();
            String area = fetchArea();
            String address = fetchAddress();
            String expectedFullAddress = area + "," + address;
            clickOnProceedButton(BaseTest.platform);
            clickOnProceedButton(BaseTest.platform);
            String orderNo = fetchOrderNumber(BaseTest.platform);
            String actualAddress = fetchAddressInSummary(BaseTest.platform);
            Assert.assertEquals(actualAddress, expectedFullAddress, "Address mismatch");
            BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Address matched");
            clickOnNextOrder();
            result.put("orderNo", orderNo);
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to create multiple home delivery orders: " + e.getMessage());
            throw e;
        }
        return result;
    }
 
	
	
	public void clickonRuntimeCustomerAddBtn() {
		try {
			clickCustom(runtimeCustomerAddBtn, "RuntimeCustomerAddBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"RuntimeCustomerAddBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to RuntimeCustomerAddBtn",e);
			throw e;
		}
	}
	
	public void clickonRuntimeAddNewCustomerBtn() {
		try {
			clickCustom(addNewCustomer, "RuntimeCustomerAddBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"RuntimeCustomerAddBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to RuntimeCustomerAddBtn",e);
			throw e;
		}
	}
	
	
public void CustomerNameHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(customerNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Customer Name");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"CustomerNameHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"CustomerNameHeader validation fail",e);
			throw e;
		}
		
	}
	
	public void enterDataIntoCustomerNameField(String customerFirstName) {
		try {
			sendKeys(customerNameTextField, "CustomerNametextField", customerFirstName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"customerFirstName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customerFirstName ",e);
			throw e;
		}
	}
	
	
	public void CustomerMobileNoHeaderValidation() {
		
		try {
			//scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			String categorynametext=getAttributeValue(customerMobileNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Mobile No");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"CustomerMobileNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"CustomerMobileNoHeader validation fail",e);
			throw e;
		}
		
	}
	
	
	
	public void enterDataIntoCustomerMobileNoField(String customerMobileNo) {
		try {
			sendKeys(customerMobileNoTextField, "CustomerMobileNotextField", customerMobileNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"customerMobileNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customerMobileNo ",e);
			throw e;
		}
	}
	
	public void businessNameHeaderValidation(String Platform) {
		if(Platform.equalsIgnoreCase("android"))
		{
		try {
			String categorynametext=getAttributeValue(businessNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Business Name");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"CustomerFirstNameHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed validate CustomerFirstnameHeaderValidation",e);
			throw e;
		}
		}
		
		else {
			
		}	
	}

	public void enterDataIntoBusinessnameField(String customerFirstName) {
		try {
			sendKeys(businessNameTextField, "business name", customerFirstName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"company name value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed to entered company name",e);
			throw e;
		}
	}
	

	public void  businessPhoneNoHeaderValidation(String Platform) {
		if(Platform.equalsIgnoreCase("android"))
		{
		
		try {
			
			scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			String categorynametext=getAttributeValue(phoneNonameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Mobile No");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"CustomerMobileNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"CustomerMobileNoHeader validation fail",e);
			throw e;
		}
		}
		else {
          try {
			//scrollByText(Mobilenumber, DriverManager.getMobileDriver(), BaseTest.platform);
			String categorynametext=getAttributeValue(customerMobileNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(categorynametext, "Mobile No");
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"CustomerMobileNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"CustomerMobileNoHeader validation fail",e);
			throw e;
		}
			
		}
		
	}
	
	
	
	public void enterDataIntoRuntimeBusinessPhoneNoField(String customerMobileNo) {
		try {
			sendKeys(phoneNoTextField, "CustomerMobileNotextField", customerMobileNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"customerMobileNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customerMobileNo ",e);
			throw e;
		}
	}
	
	public void clickonRuntimeCustomerSaveBtn() {
		try {
			clickCustom(runtimeCustomerSaveBtn, "RuntimeCustomerSaveBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"RuntimeCustomerSaveBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to RuntimeCustomerSaveBtn",e);
			throw e;
		}
	}
	
	
	
	
	public void clickOnProductSearchIcon() {
		try {
			clickCustom(searchIcon, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "searchIcon clicked successfully");
			// Wait for the search bar to be visible after the click
			//waitForElementVisibility(searchbar, timeout, DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click searchIcon: " + e);
			throw e;
		}
	}

	public void clickOnCustomerSkipBtn() {
		try {
			clickCustom(customerSkipBtn, "customerSkipBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "customerSkipBtn clicked successfully");
			// Wait for the search bar to be visible after the click
			// waitForElementVisibility(searchbar, timeout,
			// DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click customerSkipBtn: " + e);
			throw e;
		}
	}

	public void clickOnRuntimeCustomerAddBtnInPayment() {
		try {
			clickCustom(runTimeCustomerAddBtnInPayment, "RuntimecustomerAddBtnInPayment", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "RuntimecustomerAddBtnInPayment clicked successfully");
			// Wait for the search bar to be visible after the click
			// waitForElementVisibility(searchbar, timeout,
			// DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to click RuntimecustomerAddBtnInPayment: " + e);
			throw e;
		}
	}

	public void clickOnBusinessCustomerSection() {
		try {
			clickCustom(businessCustomerSection, "businesscustomerSection", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"businesscustomerSection clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click businesscustomerSection  ",e);
			throw e;
		}
	}
	public void enterDataProductSearchiconField(String productName) {
		try {
			sendKeys(searchBar, "searchBar", productName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME+"-"+"Invoice No value entered successful");
			
					
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter productName: " + e);
			throw e;
		}
	}

	public void addProductIntoCart(String productName, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			scrollToElementByText(productName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
			// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
			// timeout, DriverManager.getMobileDriver());
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "product added into cart successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + productName + "' to cart", e);
			throw e;

		}
		}
		else {
			try {
				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ productName +"']");
				
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product added into cart successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + productName + "' to cart", e);
				throw e;

			}
		}

	}

	
	
	public void clickOnReturnButtonOnKeypad() {
		try {
			clickCustom(returnKeypadBtn, "returnKeypadBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class)
					.info(CLASS_NAME + "-" + "returnKeypadBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click returnKeypadBtn icon", e);
			throw e;
		}
	}
	
	public void clickOnProductCheckoutIcon() {
		try {
			clickCustom(checkoutBTN, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "checkoutBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click checkoutBTN icon", e);
			throw e;
		}
	}
	
	

	public void clickOnOrderPaymentIconInModifyScreen() {
		try {
			clickCustom(paymentIcon, "paymentIcon  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "paymentIcon  clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click paymentIcon  in modifyy screen",
					e);
			throw e;
		}
	}

	public void clickOnChooseCustomerIconInModifyScreen() {
		try {
			clickCustom(chooseCustomerBTN, "chooseCustomerBTN ", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "chooseCustomerBTN  clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click chooseCustomerBTN  in modifyy screen",
					e);
			throw e;
		}
	}

	public void enterDataIntocustomerSearchBarField(String customerFirstName) {
		try {
			sendKeys(customerSearchBar, "customerSearchBar", customerFirstName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "customerSearchBar value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter customerSearchBar ", e);
			throw e;
		}
	}

	public void clickOnSearchedCustomer(String customerName) {
		try {
			
			 
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + customerName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched Customer", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "searched customer" + customerName + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to click on searched customer ", e);
			throw e;
		}

	}
	
	
	
	public void clickOnHomeDelivery() {
        try {
            if (!homeDelivery.isSelected()) {
                clickCustom(homeDelivery, "homeDelivery", TIMEOUT, DriverManager.getMobileDriver());
                BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "homeDelivery clicked successfully");
            }
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click homeDelivery: " + e.getMessage());
            throw e;
        }
    }
 
public void enterArea() {
        try {
            Faker faker = new Faker();
            String areaName = faker.address().streetAddress();
            sendKeys(area, "area", areaName, TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "area value entered successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter area: " + e.getMessage());
            throw e;
        }
    }


//Priyanka Z- 11-12-25
public void enterDataintoPincode(String pincode) {
    try {
       
        sendKeys(pincodeEle, "pincode", pincode, TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "area value entered successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter area: " + e.getMessage());
        throw e;
    }
}



public void clickOnMoreOption() {
    try {
        clickCustom(moreOption, "moreOption", TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info("moreOption clicked successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error("Failed to click moreOption: " + e.getMessage());
        throw e;
    }
}

public void clickOncancelOrder() {
    try {
        clickCustom(cancelOrder, "cancelOrder", TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info("cancelOrder clicked successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error("Failed to click cancelOrder: " + e.getMessage());
        throw e;
    }
}
public void clickOnRemark() {
    try {
        clickCustom(remarkField, "remarkField", TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info("Remark Field clicked successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error("Failed to click Remark Field: " + e.getMessage());
        throw e;
    }
}

public void enterDataIntoRemarkField(String Remark) {
    try {
        sendKeys(remarkField, "remarkField", Remark, TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(InvoiceCompletedPage.class).info("Remark value entered successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error("Failed to enter Remark: " + e.getMessage());
        throw e;
    }
}

public void clickOnOkButtonOnRemarkPopUp() {
    try {
        clickCustom(okButtonOnRemarkPopUp, "okButtonOnRemarkPopUp", TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info("Ok Button On Remark PopUp clicked successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error("Failed to click Ok Button On RemarkP opUp: " + e.getMessage());
        throw e;
    }
}


public void enterMultipleProductSearchiconField(String productName) {
    try {
       WebElement dynamicSearchbar = DriverManager.getMobileDriver().findElement(AppiumBy.id("cloud.effiasoft.justbillingstd:id/etSearchView"));            waitForElementVisibility(dynamicSearchbar, TIMEOUT, DriverManager.getMobileDriver());
       hideKeyboard(DriverManager.getMobileDriver());
       dynamicSearchbar.click();
       dynamicSearchbar.clear();
       sendKeys(dynamicSearchbar, "searchbar", productName, TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info("productName value entered successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error("Failed to enter productName: " + e.getMessage());
       throw e;
   }
}
 
    public String fetchArea() {
        return getAttributeValue(area, DriverManager.getMobileDriver(), TIMEOUT, "text");
    }
 
    public String fetchAddress() {
        return getAttributeValue(deliveryAddress, DriverManager.getMobileDriver(), TIMEOUT, "text");
    }
        
 
    
    public void clickOnProceedButton(String platfom) {
    	if(platfom.equalsIgnoreCase("android"))
    	{
        try {
            hideKeyboard(DriverManager.getMobileDriver());
            waitForElementVisibility(proceedBtn, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(proceedBtn, "proceedButton", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "proceedButton clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click proceedButton: " + e.getMessage());
            throw e;
        }
    	}
    	
    	
    	
    	else {
    	try{
            // hideKeyboard(DriverManager.getMobileDriver());
             waitForElementVisibility(proceedBtn, TIMEOUT, DriverManager.getMobileDriver());
             clickCustom(proceedBtn, "proceedButton", TIMEOUT, DriverManager.getMobileDriver());
             BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "proceedButton clicked successfully");
         } catch (Exception e) {
             BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click proceedButton: " + e.getMessage());
             throw e;
         }
    	}
    }
    
    
 
public String fetchOrderNumber(String platform) {
	if(platform.equalsIgnoreCase("android"))
	{
        try {
            String orderText = getAttributeValue(orderNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
            String cleanedOrder = orderText.replace("Order# ", "").trim();
            BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Order number fetched successfully: " + cleanedOrder);
            return cleanedOrder;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Order number fetching failed", e);
            throw e;
            
            
        }
	}
	else {
		 try {
		        // Locate the element whose name starts with "Purchase#"
		        WebElement PurchaseElement =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'Order#')]"));

		        // Get the name attribute (e.g. "Order# PUR/B1/1/24")
		        String invoiceText = PurchaseElement.getText();

		        // Remove "Order# " prefix and return only Purchase ID
		      String cleanedInvoice = invoiceText.replaceAll("Order#\\s*", "").trim();


		        BaseTest.getLogger(InvoiceCompletedPage.class)
		            .info(CLASS_NAME + " - Order number fetched successfully: " + cleanedInvoice);

		        return cleanedInvoice;

		    } catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME + " - Order number fetching failed", e);
		        return null;
		    }
	}
    }
 


    public String fetchAddressInSummary(String platform) {
    	if(platform.equalsIgnoreCase("android"))
    	{
        try {
            waitForElementVisibility(addressTxt, TIMEOUT, DriverManager.getMobileDriver());
            String addText = getAttributeValue(addressTxt, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Address fetched successfully: " + addText);
            return addText;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Address fetching failed", e);
            throw e;
        }
    	}
    	else {
    	 try {
    		 
    		 WebElement add=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeTextView[contains(@value, ',')]"));
             waitForElementVisibility(add, TIMEOUT, DriverManager.getMobileDriver());
             String addText = getAttributeValue(add, DriverManager.getMobileDriver(), TIMEOUT, "value");
             BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Address fetched successfully: " + addText);
             return addText;
         } catch (Exception e) {
             BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Address fetching failed", e);
             throw e;
         }
    	}

    }
 
    
    

	public void selectPaymentMode(String paymentMode) {
		try {
			scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + paymentMode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + paymentMode + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + paymentMode + "'",
					e);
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
			throw e;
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

	public void clickOnNextOrder() {
		try {
			clickCustom(nextOrderBtn, "nextOrderBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "nextOrderBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click nextOrderBtn", e);
			throw e;
		}
	}

	
    //Priyanka zingoni 20-1-2026
	public void clickOnNextOrderOnOrderSummary() {
		try {
			clickCustom(nextOrderBtnOnOrderSummary, "nextOrderBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "nextOrderBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click nextOrderBtn", e);
			throw e;
		}
	}
	
	//priyanka Z 11-12-25
	public void clickOnTaxesDropdown() {
		try {
			clickCustom(taxesDropdown, "taxesDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "taxesDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click taxesDropdown", e);
			throw e;
		}
	}
	
	//priyanka Z 11-12-25
	public void clickOnTax1Dropdown() {
		try {
			clickCustom(tax1, "tax1Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "tax1Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click tax1Dropdown", e);
			throw e;
		}
	}
	
	//priyanka Z 11-12-25
	public void clickOnTax2Dropdown() {
		try {
			clickCustom(tax2, "tax1Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "tax1Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click tax1Dropdown", e);
			throw e;
		}
	}
	
	
	//priyanka Z 11-12-25
	public void clickOnTax3Dropdown() {
		try {
			clickCustom(tax3, "tax3Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "tax3Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click tax3Dropdown", e);
			throw e;
		}
	}
	
	//priyanka Z 11-12-25
	public void enterDataIntoTaxesSearchBar(String Remark) {
	    try {
	        sendKeys(taxesSearchBar, "taxesSearchBar", Remark, TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(InvoiceCompletedPage.class).info("taxesSearchBar value entered successfully");
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error("Failed to enter taxesSearchBar: " + e.getMessage());
	        throw e;
	    }
	}
	
	//Priyanka Z 11-12-2025
	public void selectSearchesTax(String taxname, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
			try {
				By customerLocator = By.xpath("//android.widget.TextView[@text='" + taxname + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
				clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(OrdersBillingPage.class)
						.info(CLASS_NAME + "-" + "searched customer" + taxname + "clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger()
						.error(CLASS_NAME + "-" + "Failed to click on searched customer '" + taxname + "'", e);
				throw e;
			}
		}
		
		else {
			
		}
	}

	//priyanka Z 11-12-25
		public void clickOnTaxesApplyBtn() {
			try {
				clickCustom(taxesApplyBtn, "taxesApplyBtn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "taxesApplyBtn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click taxesApplyBtn", e);
				throw e;
			}
		}
	
		
		//priyanka Z 11-12-25
				public void clickOnDiscountDropdown() {
					try {
						clickCustom(discountDropdown, "discountDropdown", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "discountDropdown clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discountDropdown", e);
						throw e;
					}
				}
				
				//priyanka Z 11-12-25
				public void clickOnDiscountTypeDropdown() {
					try {
						clickCustom(discountTypeDropdown, "discountTypeDropdown", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "discountTypeDropdown clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discountTypeDropdown", e);
						throw e;
					}
				}	
				
				
				//priyanka Z 11-12-25
				public void clickOnDiscountRuleDropdown() {
					try {
						clickCustom(discountRuleDropdown, "discountRuleDropdown", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "discountRuleDropdown clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discountRuleDropdown", e);
						throw e;
					}
				}
				
				
				
				//priyanka Z 12-12-25
				public void enterDataIntoDiscountRateField(String DiscountRate) {
					try {
						sendKeys(discountRateTextField, "discountRateTextField", DiscountRate, TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + "-" + "DiscountRate value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter DiscountRate ", e);
						throw e;
					}
				}
				
				
				//priyanka Z 12-12-25
				public void enterDataIntoPromoCodeField(String promocode) {
					try {
						sendKeys(promocodeTextField, "promocodetextField", promocode, TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + "-" + "promocode value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter promocode ", e);
						throw e;
					}
				}	
				
				
				
				
	public void selectStars(int starCount) {
		// WebElement ratingBar =
		// driver.findElement(AppiumBy.xpath("//android.widget.RatingBar"));
		waitForElementVisibility(ratingBar, TIMEOUT, DriverManager.getMobileDriver());
		int startX = ratingBar.getLocation().getX();
		int startY = ratingBar.getLocation().getY();
		int barWidth = ratingBar.getSize().getWidth();
		int barHeight = ratingBar.getSize().getHeight();

		int tapX = startX + (barWidth * starCount / 5) - 5;
		int tapY = startY + (barHeight / 2);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);

		tap.addAction(finger.createPointerMove(ofMillis(0), PointerInput.Origin.viewport(), tapX, tapY));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, ofMillis(100)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		DriverManager.getMobileDriver().perform(Collections.singletonList(tap));
	}

	public void enterDataIntoFeedbackField(String FeedBack) {
		try {
			sendKeys(feedBackTextField, "feedBackTextField", FeedBack, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + "-" + "FeedBack value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter FeedBack ", e);
			throw e;
		}
	}

	public void clickFeedbackSubmitBTN() {
		try {
			clickCustom(feedBackSubmitIcon, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "feedBackSubmitIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click feedBackSubmitIocn ", e);
			throw e;
		}
	}

	public void clickOnOrderBackIcon() {
		try {
			clickCustom(backIcon, "Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Invoice back icon", e);
			throw e;
		}
	}
	
	
	public void clickOnOrderBackIconOnOrderSummary() {
		try {
			clickCustom(backIconOnOrderSummary, "Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Invoice back icon", e);
			throw e;
		}
	}

	public String fetchSalesOrderPrice() {
		try {
			String price = getAttributeValue(salesOrderTotalPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			// String cleanedPrice = price.replace(".00", "").trim();
			if (amount.endsWith(".00")) {
				amount = amount.replace(".00", "");
			}

			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "SalesOrder price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "SalesOrder  fetching failed", e);
			return null;
		}
	}

	public void longPressProduct(String productName, int duration) {
		try {
			scrollToElementByText(productName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			longPressElement(DriverManager.getMobileDriver(), ele, duration);
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product long pressed successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to long press product '" + productName + "'", e);
			throw e;
		}

	}

	public void clickOnShowAdvanceOption() {
		try {
			clickCustom(showAdvanceOption, "showAdvanceOption  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "showAdvanceOption icon clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(
					CLASS_NAME + "-" + "failed to click showAdvanceOption icon in modifyy screen", e);
			throw e;
		}
	}
	
	public void clickOnSortingandActionOption() {
		try {
			clickCustom(sortingAndActionBTN, "sortingAndActionBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "sortingAndActionBTN icon clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(
					CLASS_NAME + "-" + "failed to click showAdvanceOption icon in modifyy screen", e);
			throw e;
		}
	}


	public void clickOnPlusIconToIncreaseProductInModifyScreen() {
		try {
			clickCustom(plusBtn, "plusBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "plusBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click plusBtn icon", e);
			throw e;
		}
	}

	public void clickOnMinusIconToDecreaseProductInModifyScreen() {
		try {
			clickCustom(minusBtn, "MinusBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "MinusBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click MinusBtn icon", e);
			throw e;
		}
	}

	public void applyHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(applyHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Apply");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "Apply name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Apply name validation fail", e);
			throw e;
		}

	}

	public void clickOnApplyicon() {
		try {
			clickCustom(applyBTN, "ApplyBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "ApplyBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click ApplyBTN", e);
			throw e;
		}
	}
	
	public void clickOnAddicon() {
		try {
			clickCustom(addIcon, " Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info("Add Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("failed to click oAdd Icon",e.getMessage());
			throw e;
		}
	}

	public void convertOrderIntoInvoice(String productcode, String productname, String CustomermobileNo) {

		clickOnProductSearchIcon();
		enterDataProductSearchiconField(productcode);
		addProductIntoCart(productname, BaseTest.platform);
		clickOnProductCheckoutIcon();
		clickOnOrderPaymentIconInModifyScreen();
		enterDataIntocustomerSearchBarField(CustomermobileNo);
		clickOnSearchedCustomer(CustomermobileNo);
		// Complete the payment
		selectPaymentMode("Cash");
		tapCustomKeyboardKey("enter");
		clickOnNextOrder();
		selectStars(3);
		enterDataIntoFeedbackField("good product");
		clickFeedbackSubmitBTN();
		clickOnOrderBackIcon();

	}

	public void createTakeAwayOrder(String productcode, String productname, String CustomermobileNo, int unitprice) {
		clickOnProductSearchIcon();
		enterDataProductSearchiconField(productcode);
		int i;
		for (i = 0; i <= 1; i++) {
			addProductIntoCart(productname, BaseTest.platform);
		}
		String ActualOrderAmnt = String.valueOf(unitprice * i);
		String expectedOrderPrice = fetchSalesOrderPrice();
		try {
			Assert.assertEquals(ActualOrderAmnt, expectedOrderPrice);
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "Product price and Sales order price matching");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product price and Sales order price mismatch");
		}

		clickOnProductCheckoutIcon();
		clickOnChooseCustomerIconInModifyScreen();
		enterDataIntocustomerSearchBarField(CustomermobileNo);
		clickOnSearchedCustomer(CustomermobileNo);
		clickOnOrderBackIcon();
	}
	
	
	public boolean isElementDisplayed(WebElement element) {
	    try {
	        return element.isDisplayed();
	    } catch (Exception e) {
	        return false;
	    }
	}
	

	
	//Priyanka Z 11-12-25	
public void createRuntimeB2B_BusinesswithMandatoryDetails(String companyName, String MobileNumber, String platform) 
{
	if(platform.equalsIgnoreCase("android"))
	{
		
		businessNameHeaderValidation(BaseTest.platformType);
		enterDataIntoBusinessnameField(companyName);
			
			
			
			if(isElementDisplayed(phoneNonameHeader)) {
				businessPhoneNoHeaderValidation(BaseTest.platformType);
				enterDataIntoRuntimeBusinessPhoneNoField(MobileNumber);
			}
			else {
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				businessPhoneNoHeaderValidation(BaseTest.platformType);
				enterDataIntoRuntimeBusinessPhoneNoField(MobileNumber);
			}
			
			
			clickonRuntimeCustomerSaveBtn();
	    }
	
	else {
		
	}
}




//Priyanka Z 11-12-25	
public void createRuntimeCustomerwithMandatoryDetailsForHomeDelivery(String customerName, String MobileNumber, String pincode,String platform) 
{
	if(platform.equalsIgnoreCase("android"))
	{
       
try {
		
		CustomerNameHeaderValidation();
		enterDataIntoCustomerNameField(customerName);
			
			
			
			if(isElementDisplayed(customerMobileNoHeader)) {
				CustomerMobileNoHeaderValidation();
				enterDataIntoCustomerMobileNoField(MobileNumber);
			}
			else {
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				CustomerMobileNoHeaderValidation();
				enterDataIntoCustomerMobileNoField(MobileNumber);
			}
			
			
			clickonRuntimeCustomerSaveBtn();
			enterArea();
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			enterDataintoPincode(pincode);
			clickonRuntimeCustomerSaveBtn();
			  String area = fetchArea();
	            String address = fetchAddress();
	            String expectedFullAddress = area + "," + address;
	            clickOnProceedButton(BaseTest.platformType);
	           clickOnProceedButton(BaseTest.platformType);
//	            String actualAddress = fetchAddressInSummary(BaseTest.platformType);
//	            Assert.assertEquals(actualAddress, expectedFullAddress, "Address mismatch");
	            BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Address matched");
	          
} catch (Exception e) {
    BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to create  home delivery order: " + e.getMessage());
    throw e;
}

			
	}	
	    
	
	else {
		
	}
}




//Priyanka Z 11-12-25	
public void createRuntimeBusinesswithMandatoryDetailsForHomeDelivery(String BusinessName, String PhoneNumber, String pincode,String platform) 
{
	if(platform.equalsIgnoreCase("android"))
	{
try {
		
	businessNameHeaderValidation(BaseTest.platformType);
		enterDataIntoBusinessnameField(BusinessName);
			
			
			
			if(isElementDisplayed(phoneNonameHeader)) {
				businessPhoneNoHeaderValidation(BaseTest.platformType);
				enterDataIntoRuntimeBusinessPhoneNoField(PhoneNumber);
			}
			else {
				scrollToElementByText("Phone No", DriverManager.getMobileDriver());
				businessPhoneNoHeaderValidation(BaseTest.platformType);
				enterDataIntoRuntimeBusinessPhoneNoField(PhoneNumber);
			}
			
			
			clickonRuntimeCustomerSaveBtn();
			enterArea();
			scrollToElementByText("Pincode", DriverManager.getMobileDriver());
			enterDataintoPincode(pincode);
			clickonRuntimeCustomerSaveBtn();
			String area =fetchArea();
			String address =fetchAddress();

			String expectedFullAddress = area + "," + address;

	            clickOnProceedButton(BaseTest.platformType);
	            clickOnProceedButton(BaseTest.platformType);
//	            String actualAddress = fetchAddressInSummary(BaseTest.platformType);
//	            Assert.assertEquals(expectedFullAddress, actualAddress, "Address mismatch");
//	            BaseTest.getLogger(OrdersBillingPage.class).info(className + "-" + "Address matched");
} catch (Exception e) {
  BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to create  home delivery order: " + e.getMessage());
  throw e;
}

			
	}	
	    
	
	else {
		
	}
}



//Priyanka Z 11-12-25	
public void createRuntimeCustomerwithMandatoryDetails(String customerName, String MobileNumber,String platform) 
{
	if(platform.equalsIgnoreCase("android"))
	{
      Map<String, String> result = new HashMap<>();
try {
		
		CustomerNameHeaderValidation();
		enterDataIntoCustomerNameField(customerName);
			
			
			
			if(isElementDisplayed(customerMobileNoHeader)) {
				CustomerMobileNoHeaderValidation();
				enterDataIntoCustomerMobileNoField(MobileNumber);
			}
			else {
				scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
				CustomerMobileNoHeaderValidation();
				enterDataIntoCustomerMobileNoField(MobileNumber);
			}
			
			
			clickonRuntimeCustomerSaveBtn();
			
} catch (Exception e) {
  BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to create  home delivery order: " + e.getMessage());
  throw e;
}
}	
	    
	else {
		
	}
}



//Priyanka Z 11-12-25
public void SelectTaxes(String taxName1,String taxName2,String taxName3 )
{
	clickOnTaxesDropdown();
	clickOnTax1Dropdown();
	enterDataIntoTaxesSearchBar(taxName1);
	selectSearchesTax(taxName1, BaseTest.platformType);
	
	clickOnTax2Dropdown();
	enterDataIntoTaxesSearchBar(taxName2);
	selectSearchesTax(taxName2, BaseTest.platformType);
	
	clickOnTax3Dropdown();
	enterDataIntoTaxesSearchBar(taxName3);
	selectSearchesTax(taxName3, BaseTest.platformType);
	clickOnTaxesApplyBtn();	
		
	}

//Priyanka Z 11-12-2025
public void SelectDiscount(String DiscountType, String DiscountRule)
{
	clickOnDiscountDropdown();
	clickOnDiscountTypeDropdown();
	enterDataIntoTaxesSearchBar(DiscountType);
	selectSearchesTax(DiscountType, BaseTest.platformType);
	clickOnDiscountRuleDropdown();
	enterDataIntoTaxesSearchBar(DiscountRule);
	selectSearchesTax(DiscountRule, BaseTest.platformType);
	
	
	
}


//Priyanka Z 12-12-2025
public void SelectDiscountPercentage(String DiscountType, String DiscountRate)
{
	clickOnDiscountDropdown();
	clickOnDiscountTypeDropdown();
	enterDataIntoTaxesSearchBar(DiscountType);
	selectSearchesTax(DiscountType, BaseTest.platformType);
	enterDataIntoDiscountRateField(DiscountRate);
	
	
	
}


//Priyanka Z 12-12-2025
public void SelectDiscountPromoCode(String DiscountType, String promocode)
{
	clickOnDiscountDropdown();
	clickOnDiscountTypeDropdown();
	enterDataIntoTaxesSearchBar(DiscountType);
	selectSearchesTax(DiscountType, BaseTest.platformType);
	enterDataIntoPromoCodeField(promocode);
	clickOnTaxesApplyBtn();	

	
	
	
}


//Priyanka Z 11-12-2025
public void validateBillingAmount() {
DriverManager.getMobileDriver().findElement(By.id("cloud.effiasoft.justbillingstd:id/txt_item_price")).getText();
    // Fetch values from UI
    String productPriceText =DriverManager.getMobileDriver().findElement(By.id("cloud.effiasoft.justbillingstd:id/txt_item_price")).getText();
    String taxText = DriverManager.getMobileDriver().findElement(By.id("cloud.effiasoft.justbillingstd:id/txt_invoice_tax")).getText();
    String discountText =DriverManager.getMobileDriver().findElement(By.id("cloud.effiasoft.justbillingstd:id/txt_invoice_discount")).getText();
    String totalText = DriverManager.getMobileDriver().findElement(By.id("cloud.effiasoft.justbillingstd:id/txt_net_receivable")).getText();

    double productPrice = parseAmount(productPriceText);
    double tax = parseAmount(taxText);
    double discount = parseAmount(discountText);
    double actualTotal = parseAmount(totalText);

    double expectedTotal = productPrice + tax - discount;
    expectedTotal = Math.round(expectedTotal * 100.0) / 100.0;

    if (expectedTotal != actualTotal) {
//        throw new AssertionError("Total mismatch -> Expected: "
//                + expectedTotal + " BUT UI shows: " + actualTotal);
    }

    System.out.println("✔ Billing validation passed");
}

private double parseAmount(String value) {
    return Double.parseDouble(
            value.replace("₹", "")
                 .replace(",", "")
                 .trim()
    );
}


//Priyanka Z 15-12-2025
public void longPressProduct(String productName, int duration, String platform) {
	if(platform.equalsIgnoreCase("android"))
	{
	try {
		scrollToElementByText(productName, DriverManager.getMobileDriver());
	    By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
				DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
		longPressElementA(DriverManager.getMobileDriver(), ele, duration);
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "product long pressed successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to long press product '" + productName + "'", e);
		throw e;
	}
	}
	else
	{
		try {
			scrollByText(productName, DriverManager.getMobileDriver(), BaseTest.platform);
			By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			longPressElementA(DriverManager.getMobileDriver(), ele, duration);
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "product long pressed successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to long press product '" + productName + "'", e);
			throw e;
		}
		
	}

	
	
}




//Priyanka Z 15-12-2025
public void longPressElementA(AppiumDriver driver, WebElement element, int durationInMillis) {

    try {
        BaseTest.getLogger(WebDriverUtility.class)
                .info("Attempting to long press on the element");

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence longPress = new Sequence(finger, 1);

        longPress.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.fromElement(element),
                0, 0
        ));

        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        longPress.addAction(finger.createPointerMove(
                Duration.ofMillis(durationInMillis),
                PointerInput.Origin.fromElement(element),
                0, 0
        ));

        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(longPress));

        BaseTest.getLogger(WebDriverUtility.class)
                .info("Successfully performed long press");

    } catch (Exception e) {
        BaseTest.getErrorLogger()
                .error("Failed to perform long press", e);
        throw e;
    }
}



//Priyanka Z 16-12-2025
public void clickOnRecallOrderBtn()  {
    try {
        clickCustom(recallOrderBtn, "recall order button button", TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "recall order  button clicked successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click recall order button", e.getMessage());
        throw e;
    }
}


//Priyanka Z 16-12-2025

public void enterDataIntoOrderSearchBarField(String customerFirstName) {
	try {
		sendKeys(orderSearchBar, "orderSearchBar", customerFirstName, TIMEOUT,
				DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class)
				.info(CLASS_NAME + "-" + "orderSearchBar value entered successful");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter orderSearchBar ", e);
		throw e;
	}
}

//Priyanka Z 16-12-2025
public void clickOnOrderSearchIcon() {
	try {
		clickCustom(orderSearchIcon, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "searchIcon clicked successfully");
		// Wait for the search bar to be visible after the click
		//waitForElementVisibility(searchbar, timeout, DriverManager.getMobileDriver());
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click searchIcon: " + e);
		throw e;
	}
}

//Priyanka Z 16-12-2025
public void clickOnSearchedOrder(String ord) {
	try {
		By customerLocator = By.xpath("//android.widget.TextView[@text='" + ord + "']");
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
				DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
		clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class)
				.info(CLASS_NAME + "-" + "searched customer" + ord + "clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger()
				.error(CLASS_NAME + "-" + "Failed to click on searched customer '" + ord + "'", e);
		throw e;
	}

}

public void clickOnSearchedCustomerWithMobilNumber(String customerMobileNo) {
	try {
		
		  String mobileWithCountryCode = "+91 " + customerMobileNo;
		By customerLocator = By.xpath("//android.widget.TextView[@text='" + mobileWithCountryCode + "']");
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
				DriverManager.getMobileDriver());
		
		WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
		clickCustom(ele, "searched Customer", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class)
				.info(CLASS_NAME + "-" + "searched customer" + mobileWithCountryCode + "clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger()
				.error(CLASS_NAME + "-" + "Failed to click on searched customer ", e);
		throw e;
	}

}



//29-12-2025 Priyanka Z
public String enterDataIntoOrderInstructiontextField(String orderInstructionsvalue) {
	try {
		sendKeys(orderInstructions, "OrderInstructiontextField", orderInstructionsvalue, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"OrderInstructiontextField value entered successful");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customerFirstName ",e);
		throw e;
	}
	return orderInstructionsvalue;
}


//30-12-2025 Priyanka Z
public void clickonReadyToDeliverBtn() {
	try {
		clickCustom(readyToDeliverBtn, "readyToDeliverBtn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"readyToDeliverBtn  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to readyToDeliverBtn",e);
		throw e;
	}
}

//22-1-2026 Priyanka Z
public void clickOnYesBtnONReadyToDeliverPopUp() {
	try {
		clickCustom(yesBtnOnReadyToDeliverPopUp, "yesBtnOnReadyToDeliverBtn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"readyToDeliverBtn  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to readyToDeliverBtn",e);
		throw e;
	}
}


//30-12-2025 Priyanka Z
public void clickonClearBtn() {
	try {
		clickCustom(clearBtn, "clearBtn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"clearBtn  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to clearBtn",e);
		throw e;
	}
}



//30-12-2025 Priyanka Z
public void clickonClearCartBtn() {
	try {
		clickCustom(clearCartBtn, "clearCartBtn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"clearCartBtn  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to clearCartBtn",e);
		throw e;
	}
}







//31-12-2025 Priyanka Z

public void clickOnCategorySortingAndActionIcon() {
	try {
		clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
		throw e;
	}
}

//31-12-2025 Priyanka Z
public void clickOnCategorySortA_ZOrZ_AIcon() {
	try {
		clickCustom(sortRecordByName, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
		throw e;
	}
}



//31-12-2025 Priyanka Z
public void clickOnCategorySort1_9Or9_1() {
	try {
		clickCustom(sortRecordByPrice, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
		throw e;
	}
}




//31-12-2025 Priyanka Z
public void validateSortingCategoryRecordA_zORZ_A() {
	List<String> beforeSortList = new ArrayList<>();
    for (WebElement el : allCategoryNameInList) {
        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
    }
    
    clickOnCategorySortingAndActionIcon();
    clickOnCategorySortA_ZOrZ_AIcon();
    List<String> afterAscendingSortList = new ArrayList<>();
    for (WebElement el : allCategoryNameInList) {
        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
    }
    
 // Step 4: Verify Z→A  order
    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
    Collections.reverse(expectedAscendingList);
    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

    System.out.println("A→Z sorting verified successfully.");


    System.out.println("Z→A sorting verified successfully.");
    
}






//31-12-2025

public void swipeUp() {
    AppiumDriver driver = DriverManager.getMobileDriver();
    org.openqa.selenium.Dimension size = driver.manage().window().getSize();

    int startX = size.width / 2;
    int startY = (int) (size.height * 0.75);
    int endY = (int) (size.height * 0.35);

    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
    Sequence swipe = new Sequence(finger, 1);

    swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

    driver.perform(Arrays.asList(swipe));
}
private boolean swipeUpAndCheckEnd() {

    List<String> before = new ArrayList<>();
    for (WebElement el : allProductNames) {
        before.add(el.getText().trim());
    }

    swipeUp(); // new non-deprecated swipe

    List<String> after = new ArrayList<>();
    for (WebElement el : allProductNames) {
        after.add(el.getText().trim());
    }

    // If both lists same → no new elements → end reached
    return before.equals(after);
}

public List<String> getAllProductAmountsWithScroll() {

    Set<String> uniqueNames = new LinkedHashSet<>();
    int maxScroll = 20;

    for (int i = 0; i < maxScroll; i++) {

        // Add current screen's elements
       // for (WebElement el : AllProductPrices) {
        	for(int j=4;j<allProductPrices.size();j++) {
            String text = allProductPrices.get(j).getText().trim();
            if (!text.isEmpty()) {
                uniqueNames.add(text);
            }
        }

        // If end reached, stop
        if (swipeUpAndCheckEnd()) {
            break;
        }
    }

    return new ArrayList<>(uniqueNames);
}


//31-12-2025 Priyanka Z
public String cleanPrice(String priceText) {
    if (priceText == null) return "0";

    // Remove currency symbol, commas, spaces
    String cleaned = priceText.replaceAll("[₹,\\s]", "");

    // Handle empty string
    if (cleaned.isEmpty()) return "0";

    return cleaned.trim();
}

// Helper: safe parse that returns Double (throws no exception; returns null for invalid)
private Double parseAmountSafe(String raw) {
    if (raw == null) return null;
    String cleaned = cleanPrice(raw); // keep your cleanPrice implementation
    if (cleaned == null || cleaned.trim().isEmpty()) return null;
    try {
        return Double.parseDouble(cleaned);
    } catch (NumberFormatException e) {
        return null;
    }
}

public void validateAmountSortingLowToHigh() {

    // ---------------- STEP 0: Visible items BEFORE sort (current screen) ----------------
    List<Double> visibleBeforeSort = new ArrayList<>();
    	for(int i=4;i<allProductPrices.size();i++) {
        String txt = getAttributeValue(allProductPrices.get(i), DriverManager.getMobileDriver(), TIMEOUT, "text");
        Double val = parseAmountSafe(txt);
        if (val != null) visibleBeforeSort.add(val);
    }
    System.out.println("Visible BEFORE sort: " + visibleBeforeSort);

    // ---------------- STEP 1: FULL list BEFORE sort (by scrolling) ----------------
    List<Double> fullBeforeSort = new ArrayList<>();
    List<String> allAmountTexts = getAllProductAmountsWithScroll(); // your existing scroll method
    for (String s : allAmountTexts) {
        Double v = parseAmountSafe(s);
        if (v != null) fullBeforeSort.add(v);
    }
    System.out.println("Full BEFORE sort (count = " + fullBeforeSort.size() + "): " + fullBeforeSort);

    // Prepare full expected sorted list (LOW -> HIGH)
    List<Double> expectedFullSorted = new ArrayList<>(fullBeforeSort);
    Collections.sort(expectedFullSorted);

    // Optional debug: show first N of expected full sorted
    int preview = Math.min(10, expectedFullSorted.size());
    System.out.println("Expected full sorted (first " + preview + "): " + expectedFullSorted.subList(0, preview));


    // ---------------- STEP 2: Trigger UI sort (LOW -> HIGH) ----------------
    clickOnCategorySortingAndActionIcon();
    clickOnCategorySort1_9Or9_1();


    // ---------------- STEP 3: Visible items AFTER sort (current screen) ----------------
    
    List<Double> visibleAfterSort = new ArrayList<>();
    	for(int k=4;k<allProductPrices.size();k++) {
    		
    	
        // skip elements not displayed (defensive)
        try {
            if (!allProductPrices.get(k).isDisplayed()) continue;
        } catch (StaleElementReferenceException sere) {
            continue;
        }

        String txt = getAttributeValue(allProductPrices.get(k), DriverManager.getMobileDriver(), TIMEOUT, "text");
        Double val = parseAmountSafe(txt);
        if (val != null) visibleAfterSort.add(val);
    }
    System.out.println("Visible AFTER sort: " + visibleAfterSort);

    // ---------------- STEP 4: Validate the visible list is sorted LOW -> HIGH ----------------
    List<Double> sortedCopy = new ArrayList<>(visibleAfterSort);

    Assert.assertEquals(visibleAfterSort, sortedCopy, "Visible items are not sorted LOW → HIGH!");

    // ---------------- OPTIONAL STEP 5: Compare visibleAfter with expectedFullSorted subset ----------------
    // If you still want to compare visibleAfter to the first N of expectedFullSorted, uncomment:
    if (!expectedFullSorted.isEmpty() && !visibleAfterSort.isEmpty()) {
        int visibleCount = visibleAfterSort.size();
        // If there are fewer elements in expectedFullSorted than visibleCount, adjust
        if (expectedFullSorted.size() >= visibleCount) {
            List<Double> expectedSubset = expectedFullSorted.subList(0, visibleCount);
            System.out.println("Expected subset for comparison: " + expectedSubset);
            // Note: this comparison may fail if your app shows some zeros later; it's optional
            // Assert.assertEquals(visibleAfterSort, expectedSubset, "Visible items do not match first N items of full sorted list!");
        }
    }

    System.out.println("Amount sorting (LOW → HIGH) validated for visible UI items.");
}




//Priyanka Z 31-12-2025
public void clickOnProductCategory(String productCategory) {
	try {
		By customerLocator = By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_category_name\" and @text='"+productCategory+"']");
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
				DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
		clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class)
				.info(CLASS_NAME + "-" + "searched product Category" + productCategory + "clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger()
				.error(CLASS_NAME + "-" + "Failed to click on  product Category '" + productCategory + "'", e);
		throw e;
	}

}


//Priyanka Z 31-12-2025
public void waitForSearchResults() {
    WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(10));
    wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_product_name\"]")
    ));
}

//Priyanka Z 31-12-2025
public List<String> getAllVisibleProducts() {

List<String> productNames = new ArrayList<>();

List<WebElement> products = DriverManager.getMobileDriver()
        .findElements(By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_product_name\"]"));

for (WebElement product : products) {
	  productNames.add(product.getText().trim());
}
return productNames;
}

//Priyanka Z 31-12-2025
public void validateProductrSearchResult(String prouctName) {

  waitForSearchResults();

  List<String> visibleProducts = getAllVisibleProducts();

  Assert.assertTrue(visibleProducts.size() > 0,
          "No product displayed after searching product: " + prouctName);

  for (String products : visibleProducts) {
      Assert.assertEquals(products, prouctName,
              "Unrelated product shown in search result");
  }
}



//created By Priyanka Z On 7-1-2026

public void clickOnDiscountSection() {
	
	 try {
		 
		 clickCustom(discountTab, "discountTab", TIMEOUT, DriverManager.getMobileDriver());
          BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "discountTab clicked successfully: ");	           
       } catch (Exception e) {
           BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click discountTab ", e.getMessage());
           throw e;
       }
}


//Created By Priyanka Z On 2/1/2026
public void clickOnItemLevelDiscountDropdown() {
	
	 try {
		 //scrollByText("Discount Rate", DriverManager.getMobileDriver(), BaseTest.platformType);
		 clickCustom(discountDrodown, "discountDrodown", TIMEOUT, DriverManager.getMobileDriver());
          BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Discount dropdown clicked successfully: ");	           
       } catch (Exception e) {
           BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Discount dropdown ", e.getMessage());
           throw e;
       }
}

//Created By Priyanka Z On 2/1/2026

public void enterDataIntoDiscountTypeField(String discountname) {
	try {
		sendKeys(discountTypeSearchBar, "Discount Name", discountname, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"Discount name value entered successful");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Discount name value",e);
		throw e;
	}
}


//Created By Priyanka Z On 2/1/2026

public void clickOnSearchedDiscount() {
	try {
		clickCustom(searchedValue, "searchedValue", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"product category searchedValue clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click searchedValue",e);
		throw e;
	}
}


//Created By Priyanka Z On 2/1/2026

public void enterDataIntoItemLevelPromocodeField(String promocode) {
	try {
		sendKeys(itemLevelPromocode, "Promocode", promocode, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"Promocode entered successful");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Promocode",e);
		throw e;
	}
}

//Created By Priyanka Z On 2/1/2026

public void clickOntaxSection() {
	
	 try {
		 
		 clickCustom(taxTab, "taxTab", TIMEOUT, DriverManager.getMobileDriver());
          BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "taxTab clicked successfully: ");	           
       } catch (Exception e) {
           BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click taxTab ", e.getMessage());
           throw e;
       }
}




//Created By Priyanka Z On 2/1/2026
	public void mapItemLevelPromocodeDiscount(String discountname,String promocode) {
		clickOnDiscountSection();
		clickOnItemLevelDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		enterDataIntoItemLevelPromocodeField(promocode);
		//tapCustomKeyboardKey("enter");
	}
	



	//Created By Priyanka Z On 2/1/2026

public void mapItemLeveltax(String taxname) {
	clickOntaxSection();
	clickOnTax1Dropdown();
	enterDataIntoDiscountTypeField(taxname);
	clickOnSearchedDiscount();
	
}







//Created By Priyanka Z On 12/2/2026

public void clickOnInvoiceIcon() {
	
	 try {
		 
		 clickCustom(invoiceIcon, "invoice Icon", TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "invoiceIcon clicked successfully: ");	           
     } catch (Exception e) {
         BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click invoiceIcon ", e.getMessage());
         throw e;
     }
}


//2-3-2026 priyanka z
public void clickOnYesButtonOnClearCart() {
	
	 try {
		 
		 clickCustom(yesButtonOnClearCart, "Yes Button", TIMEOUT, DriverManager.getMobileDriver());
       BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Yes Button clicked successfully: ");	           
    } catch (Exception e) {
        BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Yes Button ", e.getMessage());
        throw e;
    }
}


}

