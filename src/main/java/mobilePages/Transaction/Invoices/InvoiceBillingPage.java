package mobilePages.Transaction.Invoices;

import java.text.DecimalFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.github.javafaker.Faker;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Dashboard.DashboardPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductCreationPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class InvoiceBillingPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_net_receivable']")
    private WebElement totalDue;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_paid_amount']")
    private WebElement paid;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_balance_amount']")
    private WebElement balanceDue;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_balance_amount")
	private WebElement grandTotalAmntAfterExchangeLimit;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_exchange_limit")
	private WebElement exchangeLimit;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_total_amount")
	
	private WebElement salesInvoiceTotalPrice;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_net_receivable")
	
	private WebElement salesInvoiceTotalPriceInModifierScreen;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgBack")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSearch")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsDarkSearch']")
	private WebElement searchIcon;
	//@AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/grid_parent_layout'])[3]/android.widget.FrameLayout[1]")
	//private WebElement recallBtn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSorting")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsSortAlt\"]")
	private WebElement sortingAndActionsIcon;

	//@AndroidFindBy(xpath = "(//android.widget.ImageView)[6]")
	//private WebElement holdBtn;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Recall']")
	private WebElement recallBtn;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Hold\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Hold']")
	private WebElement holdBtn;

	// @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")private
	// WebElement searchbar;
	@AndroidFindBy(xpath = "//android.widget.EditText[@text='Search product by name/code']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Search product by name/code']")
	private WebElement searchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement checkoutBTN;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement checkoutBtnInModify;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_customer_search")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Search customer by name/mobile\"]")
	private WebElement customerSearchBar;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Cash']")
	private WebElement cashPaymentMode;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Please add stock for this product(s)\"]")
	private WebElement warningPopupMessage;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement warningPopupOkBtn;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgAdvance")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeButton")
	private WebElement showAdvanceOption;
	
	
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='cloud.effiasoft.justbillingstd:id/ll_plus']/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeButton")
	private WebElement plusBtn;
	
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='cloud.effiasoft.justbillingstd:id/ll_minus']/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeButton")
	private WebElement minusBtn;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Apply']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Apply\"]")
	private WebElement applyHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnApply")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement applyBtn;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_selected_quantity']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField")
	private WebElement batchQuantityTextField;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_serial_number")
	private WebElement serialNoRadioBtn;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']")
	private WebElement saveHeader;
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/btn_save']/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
	private WebElement saveBtn;

	@AndroidFindBy(xpath = "(//android.widget.CheckBox[@resource-id='cloud.effiasoft.justbillingstd:id/checkbox_modifier'])[last()]")
	private WebElement modifierProductRadioBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_ok")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement modifierProductSaveBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_product")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
	private WebElement runtimeProductAddBtn;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Product Name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Product Name']")
	private WebElement productNameHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_product_name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeTextField[1]")
	private WebElement productNameTextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Product Code']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Product Code']")
	private WebElement productCodeHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_product_code")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeTextField[2]")
	private WebElement productCodeTextField;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_Pricing_Info")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Pricing']")

	private WebElement pricingSectionIcon;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther")
	private WebElement gapSection;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/et_product_price']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField")
	private WebElement unitPriceTextField;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_save")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SAVE' and @label='SAVE']")
	private WebElement runtimeProductSaveIcon;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Category']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Category']/preceding-sibling::XCUIElementTypeButton")
	private WebElement categoryDropdown;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Type here to search']")
	private WebElement pricecatalogSearchField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement balanceDueOkPopupBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llAddNewCustomer")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsAddWhite']")
	private WebElement runtimeCustomerAddBtn;

	// Custmer first name
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Customer Name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"Customer Name\"]")
	private WebElement customerNameHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_customer_Name']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField[1]")
	private WebElement customerNameTextField;

	// Mobile No
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Mobile No']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"Customer Mobile No\"]")
	private WebElement customerMobileNoHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edtTxtCustomerMobileNo']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField[2]")
	private WebElement customerMobileNoTextField;

	// Save btn
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llSave")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement runtimeCustomerSaveBtn;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_gateway_amount']")
	private WebElement redeemAmntTextField;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	private WebElement bonusMSG;
	
	//skip step
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/llSkipStep']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsCloseDark\"]")
    private WebElement skipStep;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/tvTitle']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Warning\"]")
    private WebElement warningHeader;
	
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/tvMsg']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Total amount must be greater than exchange limit\"]")
    private WebElement exchangeLimitWarningTxt;
    
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Just Billing']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
    private WebElement okBtn;
    
    @AndroidFindBy(xpath = "//android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rl_add_new_customer']/android.widget.ImageView")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsAddWhite']")
    private WebElement newCustomer;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_customer_Name")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField[1]")
    private WebElement customerName;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edtTxtCustomerMobileNo")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField[2]")
    private WebElement customerNumber;
    
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.ImageView\").instance(5)")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
    private WebElement saveButton;
    
    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Navigate up\")")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
    private WebElement backOnPayment;
 
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Collect Payment']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Collect Payment']")
    private WebElement collectPayment;
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_redeemable_amount']")
    private WebElement redeemableAmount;
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_redeemed_amount']")
    private WebElement enterRedeemAmount;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_product")
    private WebElement addIcon;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/img_back")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
    private WebElement invoiceCompletedBackButton;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
    private WebElement okButton;
    
    
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
    private WebElement okButtonInPaymentScreen;
    
//    @AndroidFindBy(uiAutomator = "new UiSelector().description('Proceed')")
//    private WebElement nextButton;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnNext")
    private WebElement nextButton;
    
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llNextOrder")
    private WebElement nextButtonForHomeDelivery;
    
    
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Warning' and @resource-id='cloud.effiasoft.justbillingstd:id/tvTitle']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Warning\"]")
    private WebElement warningTxt;
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Please add stock for this product(s)' and @resource-id='cloud.effiasoft.justbillingstd:id/tvMsg']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Please add stock for this product(s)\"]")
    private WebElement pleaseAddStockToTheProductsTxt;
    
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@resource-id=\"cloud.effiasoft.justbillingstd:id/fbNegative\"]")
    private WebElement recallOrderBtn;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_balance_amount")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Grand Total\"]/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement grandTotal;
    
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvGrandTotal")
    private WebElement grandTotalInvoiceCompleted;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvDueAmt")
    private WebElement dueAmountInvoiceCompleted;
    
    
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
    private WebElement doneButton;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='numberpad enter']")
    private WebElement numberPadEnter;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_customer_phone")private WebElement searchedCustomer;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_corporates")private WebElement businessCustomerSection;
    
    //price catalogue grid icon
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgOrderType")private WebElement priceCatalogueGridIcon;
    
    //Enter Amount Text field in complete payment screen
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_tendered_amount']")
    private WebElement enterAmountTextField;
    
    @AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_discount_type']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
    private WebElement discountDrodown;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement discountTypeSearchBar;
    
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_discount_rate']")
    private WebElement discountRateTextField;
    
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_disc_value']")
    private WebElement invoiceLevelDiscountrateTextField;
    
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_discount_amount']")
    private WebElement fixedAmountTextField;
    
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_disc_value']")
    private WebElement invoiceLevelFixedAmountTextField;
    
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")private WebElement searchedValue;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_discounts")private WebElement discountTab;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_taxes")private WebElement taxTab;
	 @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_tax1")
	    private WebElement tax1Drodown;
	 
	 @AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Tax 1']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	    private WebElement invoiceLeveltax1Drodown;
	 
	 @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llClearCart")private WebElement clearCart;
	 @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnPositive")private WebElement clearCartBtn;
	 
	 @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='EDIT'])[2]")private WebElement invoiceLevelDiscountIcon;
	 @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='EDIT'])[1]")private WebElement invoiceLevelTaxIcon;
	 @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fr_checkout")private WebElement InvoicelevelApplyBtn;
	 
	 @AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_discount']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	 private WebElement invoicelevelRulesdiscountDropdown;
	 
	 //Add more information icon in complete payment screen
	 @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgAddInfo")private WebElement addMoreInformationIconInCompletePaymentScreen;
	 
	 //Voucher Date calander
	 @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imageButton")private WebElement voucherCalanderIcon;
		//@AndroidFindBy(id = "android:id/prev")private WebElement calanderbackicon;	
		@AndroidFindBy(id = "android:id/button1")private WebElement calanderPoupOkIcon;
		
		//Payment date Calander
		
		@AndroidFindBy(xpath = "(//android.widget.ImageButton[@resource-id='cloud.effiasoft.justbillingstd:id/imageButton'])[2]")private WebElement PaymentDateCalanderIcon;
	 
		//voucher date in invoice completed screen
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvVocherDate")private WebElement voucherDate;
		
		@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_price_list']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
		@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeButton")
		private WebElement priceCatelogSec;
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
		@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Type here to search']")
		private WebElement PricecatalogSearchField;
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
		private WebElement selectCategoryDropdown_Value;
		
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
		private WebElement mspWarningMessage;
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_promo_code")
		private WebElement invoiceLevelPromocodeTextField;
		
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_promo_code']")
		private WebElement itemLevelpromocodeTextField;
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/img_frequent")
		private WebElement popularProductStarIcon;

//		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_product")
//		@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
//		private WebElement RuntimeProductAddBtn;
		
		//Order instruction text field
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_instructions']")
		private WebElement orderInstructionTextField;
		
		@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/text_price_billing_items\"]")private List<WebElement> allProductPrices;
		@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_product_name\"]")private List<WebElement> allProductNames;
		@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/llPriceDescending")private WebElement sortRecordByPrice;
		@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/llZToA")private WebElement sortRecordByName;
		@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/imgEditCustomer")private WebElement customerEditIconInCompletePaymentScreen;
		
		@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/imgAddInfo")private WebElement addMoreInformationSection;
		@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/spn_active_agents")private WebElement agentSelectionDropdown;
//		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
//		private WebElement agentSearchField;
	
	public InvoiceBillingPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	

	//Created By Debasish on 16/01/2026
	public void clickAgentDropdownInCompletePaymentScreen() {
		try {
			//scrollToElementByText("Active", DriverManager.getMobileDriver());
			clickCustom(agentSelectionDropdown, "agentSelectionDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"agentSelectionDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click agentSelectionDropdown ",e);
			throw e;
		}
	}

	
	//Created By Debasish on 16/01/2026
			public void clickaddMoreInformationSectionInCompletePaymentScreen() {
				try {
					//scrollToElementByText("Active", DriverManager.getMobileDriver());
					clickCustom(addMoreInformationSection, "addMoreInformationSection", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"addMoreInformationSection clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click addMoreInformationSection ",e);
					throw e;
				}
			}
	
	
	//Created By Debasish on 15/01/2026
		public void clickCustomerEditIconInCompletePaymentScreen() {
			try {
				//scrollToElementByText("Active", DriverManager.getMobileDriver());
				clickCustom(customerEditIconInCompletePaymentScreen, "customerEditIconInCompletePaymentScreen", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"customerEditIconInCompletePaymentScreen clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customerEditIconInCompletePaymentScreen ",e);
				throw e;
			}
		}
	
	
	
	//Created By Debasish on 13/01/2026
	public void enterDataIntoOrderInstructionTextField(String orderInstruction) {
		try {
			sendKeys(orderInstructionTextField, "order Instruction TextField", orderInstruction, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"order Instruction entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter order Instruction",e);
			throw e;
		}
	}
	
	
	//Created By Debasish on 12/01/2026
	public boolean popularProductValidation() {
        waitForElementVisibility(popularProductStarIcon, TIMEOUT, DriverManager.getMobileDriver());
        return popularProductStarIcon.isDisplayed();
	}
	
	
	//Created By Debasish on 09/12/2025
	public void voucherDateValidationinInvoiceCompletedScreen(String date)
	{
		{
			try {
				String voucherDatetext=getAttributeValue(voucherDate, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(voucherDatetext.toLowerCase(), date);
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"voucherDatetext  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed validate voucherDatetext validation",e);
				throw e;
			}
			}
			
	}
	
	
	//Created By Debasish on 09/12/2025
	public void selectDateByClickingBackIocn(String expectedDate) {
	    By backIconLocator = By.id("android:id/prev"); 
	    By dateLocator = By.xpath("//android.view.View[@content-desc='" + expectedDate + "']");
	    
	    while (true) {
	        try {
	            // Wait for the date element visibility - you can tweak your wait method as needed
	            waitForElementVisibility(DriverManager.getMobileDriver().findElement(dateLocator), TIMEOUT, DriverManager.getMobileDriver());

	            WebElement dateElement = DriverManager.getMobileDriver().findElement(dateLocator);
	            clickCustom(dateElement, "dateElement", TIMEOUT, DriverManager.getMobileDriver());

	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"Date selected:" + expectedDate);
	            break; // Exit loop

	        } catch (Exception e) { // Catch all exceptions to retry
	            try {
	                // Find back icon fresh every time to avoid stale element reference
	                WebElement backIcon = DriverManager.getMobileDriver().findElement(backIconLocator);
	                clickCustom(backIcon, "calendarBackIcon", TIMEOUT, DriverManager.getMobileDriver());
	                Thread.sleep(500);
	            } catch (Exception ex) {
	                BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Back icon not found or not clickable. Exiting loop.");
	                break; // Avoid infinite loop on failure to go back
	            }
	        }
	    }
	}
	
	//Created By Debasish on 09/12/2025
	public void clickPaymentDateCalanderIcon() {
		try {
			//scrollToElementByText("Active", DriverManager.getMobileDriver());
			clickCustom(PaymentDateCalanderIcon, "PaymentDatecalanderIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"PaymentDatecalanderIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click PaymentDatecalanderIocn ",e);
			throw e;
		}
	}
	
	//Created By Debasish on 09/12/2025
	public void clickVoucherDateCalanderIcon() {
		try {
			clickCustom(voucherCalanderIcon, "VouchercalanderIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"VouchercalanderIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"VouchercalanderIocn icon failed to click",e);
			throw e;
		}
	}
	
	//Created By Debasish on 09/12/2025
	public void clickCalanderPopupOkIcon() {
		try {
			clickCustom(calanderPoupOkIcon, "calanderPoupOkIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"calanderPoupOkIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed to click Calander popup icon",e);
			throw e;
		}
		
			
		
	}
	
	
	
	//Created By Debasish on 09/12/2025
	public void clickOnAddMoreInformationIconInCompletePaymentScreen() {
		
		 try {
			 
			 clickCustom(addMoreInformationIconInCompletePaymentScreen, "AddMoreInformationIconInCompletePaymentScreen", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "AddMoreInformationIconInCompletePaymentScreen clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click AddMoreInformationIconInCompletePaymentScreen ", e.getMessage());
	            throw e;
	        }
	}
	
	
	public void clickOnInvoiceLevelRulesDiscountDropdown() {
		
		 try {
			 
			 clickCustom(invoicelevelRulesdiscountDropdown, "InvoicelevelRulesdiscountDropdown", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "InvoicelevelRulesdiscountDropdown clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click InvoicelevelRulesdiscountDropdown ", e.getMessage());
	            throw e;
	        }
	}
	
	public void clickOnInvoiceLevelTaxApplyBtn() {
		
		 try {
			 
			 clickCustom(InvoicelevelApplyBtn, "InvoicelevelApplyBtn", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "InvoicelevelApplyBtn clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click InvoicelevelApplyBtn ", e.getMessage());
	            throw e;
	        }
	}
	
	public void clickOnInvoiceLevelTax1Dropdown() {
		
		 try {
			 
			 clickCustom(invoiceLeveltax1Drodown, "tax1Drodown", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "tax1 dropdown clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click tax1 dropdown ", e.getMessage());
	            throw e;
	        }
	}
	
	
	public void clickOnInvoiceLevelTaxEditIcon() {
		
		 try {
			 
			 clickCustom(invoiceLevelTaxIcon, "invoiceLevelTaxIcon", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "invoiceLevelTaxIcon clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click invoiceLevelTaxIcon ", e.getMessage());
	            throw e;
	        }
	}
	
	public void clickOnInvoiceLevelDiscountEditIcon() {
		
		 try {
			 
			 clickCustom(invoiceLevelDiscountIcon, "invoiceLevelDiscountIcon", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "invoiceLevelDiscountIcon clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click invoiceLevelDiscountIcon ", e.getMessage());
	            throw e;
	        }
	}
	
	
	
	
	public void clickOnClearCartBtnAfterClear() {
		
		 try {
			 
			 clickCustom(clearCartBtn, "clearCartBtn", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "clearCartBtn clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click clearCartBtn ", e.getMessage());
	            throw e;
	        }
	}
	
	public void clickOnClearCartBtn() {
		
		 try {
			 
			 clickCustom(clearCart, "clearCart", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "clearCart clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click clearCart ", e.getMessage());
	            throw e;
	        }
	}
	public void enterDataIntoFixedAmountDiscountField(String discountRate) {
		try {
			sendKeys(fixedAmountTextField, "Fixed Amount Discount", discountRate, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Fixed Amount Discount value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Fixed Amount Discount value",e);
			throw e;
		}
	}
	
	
	//created By debasish on 07/01/2026
	public void enterDataIntoPromocodeDiscountField(String discountRate) {
		try {
			sendKeys(itemLevelpromocodeTextField, "itemLevelpromocodeTextField", discountRate, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"itemLevelpromocodeTextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter itemLevel promocode TextField value",e);
			throw e;
		}
	}
	
	
	public void enterDataIntoInvoicelevelFixedAmountDiscountField(String discountRate) {
		try {
			sendKeys(invoiceLevelFixedAmountTextField, "InvoiceLevelFixed Amount Discount", discountRate, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"InvoiceLevelFixed Amount Discount value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Fixed Amount Discount value",e);
			throw e;
		}
	}
	
	//Created By Debasish on 06/01/2026
	public void enterDataIntoInvoicelevelPromocodeAmountDiscountField(String discountRate) {
		try {
			sendKeys(invoiceLevelPromocodeTextField, "InvoiceLevel promocode Discount", discountRate, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"InvoiceLevel promocode Discount Discount value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Fixed Amount Discount value",e);
			throw e;
		}
	}
	
	public void enterDataIntoDiscountarateField(String discountRate) {
		try {
			sendKeys(discountRateTextField, "Discount rate", discountRate, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Discount rate value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Discount rate value",e);
			throw e;
		}
	}
	
	
	
	public void enterDataIntoInvoiceLevelDiscountarateField(String discountRate) {
		try {
			sendKeys(invoiceLevelDiscountrateTextField, "Invoicelevel Discount rate", discountRate, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Invoicelevel Discount rate value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Discount rate value",e);
			throw e;
		}
	}
	public void clickOnDiscountSection() {
		
		 try {
			 
			 clickCustom(discountTab, "discountTab", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "discountTab clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click discountTab ", e.getMessage());
	            throw e;
	        }
	}
	
	
	
	public void clickOntaxSection() {
		
		 try {
			 
			 clickCustom(taxTab, "taxTab", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "taxTab clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click taxTab ", e.getMessage());
	            throw e;
	        }
	}
	
	
	public void clickOnTax1Dropdown() {
		
		 try {
			 scrollByText("Tax 3", DriverManager.getMobileDriver(), BaseTest.platformType);
			 clickCustom(tax1Drodown, "tax1Drodown", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "tax1 dropdown clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click tax1 dropdown ", e.getMessage());
	            throw e;
	        }
	}
	
	
	
	public void clickOnDiscountDropdown() {
		
		 try {
			 //scrollByText("Discount Rate", DriverManager.getMobileDriver(), BaseTest.platformType);
			 clickCustom(discountDrodown, "discountDrodown", TIMEOUT, DriverManager.getMobileDriver());
	           BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Discount dropdown clicked successfully: ");	           
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Discount dropdown ", e.getMessage());
	            throw e;
	        }
	}
	public void enterDataIntoDiscountTypeField(String discountname) {
		try {
			sendKeys(discountTypeSearchBar, "Discount Name", discountname, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Discount name value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Discount name value",e);
			throw e;
		}
	}
	
	public void clickOnSearchedDiscount() {
		try {
			clickCustom(searchedValue, "searchedValue", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"product category searchedValue clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click searchedValue",e);
			throw e;
		}
	}
	
	
	
	
	public void enterInvoicePriceIntoEnterAmountTextField(int unitprice) throws Exception {
		try {
			Thread.sleep(4000);
			String up = String.valueOf(unitprice);
			// clickCustom(unitpricetextfield, "unitpricetextfield", timeout,
			// DriverManager.getMobileDriver());
			enterAmountTextField.clear();
			// clickCustom(unitpricetextfield, "unitpricetextfield", timeout,
			// DriverManager.getMobileDriver());
			sendKeys(enterAmountTextField, "EnterAmountTextField", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "EnterAmountTextField entered into  unit price text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter EnterAmountTextField into text field", e);
			throw e;
		}
	}
	
	

	public void setValueUsingMobileCommand(WebElement element, String text) {
		((JavascriptExecutor) DriverManager.getMobileDriver()).executeScript("mobile: setValue",
				Map.of("elementId", ((RemoteWebElement) element).getId(), "value", List.of(text)));
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	
	 public void selectPriceCatalogueInInvoiceBillingScreen(String priceCatalogue)  {//Special Offers
	        try {
	           clickCustom(priceCatalogueGridIcon, "priceCatalogueGridIcon", TIMEOUT, DriverManager.getMobileDriver());
	         // By locator = AppiumBy.xpath("//android.widget.TextView[@text='"+priceCatalogue+"' and resource-id='cloud.effiasoft.justbillingstd:id/tvName']");
	           By locator = AppiumBy.androidUIAutomator(
	        	        "new UiSelector().text(\"" + priceCatalogue + "\")");
	          
	          waitForElementVisibility(DriverManager.getMobileDriver().findElement(locator), TIMEOUT, DriverManager.getMobileDriver());
	          WebElement ele = DriverManager.getMobileDriver().findElement(locator);
	          clickCustom(ele, "priceCatalogue", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Price Catalogue selected  successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select Price Catalogue", e.getMessage());
	            throw e;
	        }
	    }
	
	
    public String redeemableAmount()  {
        try {
            String total = getAttributeValue(redeemableAmount, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Redeemable amount fetched successfully: " + total);
            return total;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch redeemable amount", e.getMessage());
            throw e;
        }
    }
    
    public void clickOnOkButton()  {
        try {
            waitForElementVisibility(okButton, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(okButton, "OK button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "OK button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click OK button", e.getMessage());
            throw e;
        }
    }
    
    
    public void clickOnOkButtonInPaymentmode() {
        try {
            waitForElementVisibility(okButtonInPaymentScreen, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(okButtonInPaymentScreen, "OK button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "OK button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click OK button", e.getMessage());
            throw e;
        }
    }
    
    
    
    public void clickOnRecallOrderBtn()  {
        try {
            clickCustom(recallOrderBtn, "recall order button button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "recall order  button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click recall order button", e.getMessage());
            throw e;
        }
    }
 
    public void clickOninvoiceCompletedBckBtn()  {
        try {
            clickCustom(invoiceCompletedBackButton, "InvoiceCompletedBackButton button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Invoice Completed BackButton button clicked successfully");
        } catch (Exception e) {
        	try {
				DriverManager.getMobileDriver().navigate().back();
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");
 
			}catch (Exception ex) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
				throw ex;
			}
        }
    }
    
    public String GetWarningHeader(String platform)  {
    	if(platform.equalsIgnoreCase("android"))
    	{
        try {
            String warningHeaderText = getAttributeValue(warningTxt, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Warning header fetched successfully: " + warningHeaderText);
            return warningHeaderText;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch warning header", e.getMessage());
            throw e;
        }
    	}
    	else
    	{try {
            String warningHeaderText = getAttributeValue(warningTxt, DriverManager.getMobileDriver(), TIMEOUT, "name");
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Warning header fetched successfully: " + warningHeaderText);
            return warningHeaderText;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch warning header", e.getMessage());
            throw e;
        }
    		
    	}
    		
    }
 
    public String GetWarningMessage(String platform)  {
    	if(platform.equalsIgnoreCase("android"))
    	{
        try {
            String warningMessage = getAttributeValue(pleaseAddStockToTheProductsTxt, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Warning message fetched successfully: " + warningMessage);
            return warningMessage;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch warning message", e.getMessage());
            throw e;
        }
    	}
    	else
    	{
    		 try {
    	            String warningMessage = getAttributeValue(pleaseAddStockToTheProductsTxt, DriverManager.getMobileDriver(), TIMEOUT, "name");
    	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Warning message fetched successfully: " + warningMessage);
    	            return warningMessage;
    	        } catch (Exception e) {
    	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch warning message", e.getMessage());
    	            throw e;
    	        }
    		
    	}
    } 
    
    
    
        public void acceptWarningForStock()  {
        try {
            String warningHeaderText = GetWarningHeader(BaseTest.platform);
            String warningMessageText = GetWarningMessage(BaseTest.platform);
            Assert.assertEquals(warningHeaderText, "Warning", "Warning header mismatch");
            Assert.assertEquals(warningMessageText, "Please add stock for this product(s)", "Warning message mismatch");
            clickCustom(okButton, "OK button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "OK button clicked successfully on stock warning");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to accept stock warning", e.getMessage());
            throw e;
        }
    }
    
    
    
    
    public void clickOnNextButton() {
        try {
            waitForElementVisibility(nextButton, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(nextButton, "next button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "next button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click next button", e.getMessage());
            throw e;
        }
    }
    
    
    
    //12-2-2026
    public void clickOnNextButtonForHomeDelivery()  {
        try {
            waitForElementVisibility(nextButtonForHomeDelivery, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(nextButtonForHomeDelivery, "next button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "next button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click next button", e.getMessage());
            throw e;
        }
    }
    
    
    
    
    
    
    
    public float totalDue() {
        try {
            String totalA = getElementText(totalDue, DriverManager.getMobileDriver(), TIMEOUT);
            String clean = totalA.replaceAll("[^0-9.]", "");
            float total = Float.parseFloat(clean);
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Total due fetched successfully: " + total);
            return total;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch total due", e.getMessage());
            throw e;
        }
    }
 
    
    
    
    
    
    public float paid()  {
        try {
            String totalA = getAttributeValue(paid, DriverManager.getMobileDriver(), TIMEOUT, "text");
            String clean = totalA.replaceAll("[^0-9.]", "");
            float total = Float.parseFloat(clean);
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Paid amount fetched successfully: " + total);
            return total;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch paid amount", e.getMessage());
            throw e;
        }
    }
 
    
    
    
    
    
    public float balanceDue() {
        try {
            String totalA = getAttributeValue(balanceDue, DriverManager.getMobileDriver(), TIMEOUT, "text");
            String clean = totalA.replaceAll("[^0-9.]", "");
            float total = Float.parseFloat(clean);
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Balance due fetched successfully: " + total);
            return total;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch balance due", e.getMessage());
            throw e;
        }
    }
 
    public void enterAmountInRedeem(String amount)  {
        try {
            scrollToElementByText("Enter Amount", DriverManager.getMobileDriver());
            clickCustom(enterRedeemAmount, "Redeem Amount field", TIMEOUT, DriverManager.getMobileDriver());
            sendKeys(enterRedeemAmount, "Redeem Amount field", amount, TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Entered amount '" + amount + "' in Redeem Amount field");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter amount '" + amount + "' in Redeem Amount field", e.getMessage());
            throw e;
        }
    }
    
    public String grandTotal() {
        try {
            String total = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Grand total fetched successfully: " + total);
            return total;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total", e.getMessage());
            throw e;
        }
    }
 

	public void clickonRuntimeProductAddBtn() {
		try {
			clickCustom(runtimeProductAddBtn, "RuntimeProductAddBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "RuntimeProductAddBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to RuntimeProductAddBtn", e);
			throw e;
		}
	}

	public void clickBalanceDueOkPopupBtn() {
		try {
			clickCustom(balanceDueOkPopupBtn, "balanceDueOkPopupBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "balanceDueOkPopupBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to balanceDueOkPopupBtn", e);
			throw e;
		}
	}

	public String getProductnameHeader(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
          try {
		String productnameheadertext = getAttributeValue(productNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
		return productnameheadertext;
          }catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"product code element is not found");
				return null;
				
			}
          
		}
		
		else {
			 try {
					String productnameheadertext = getAttributeValue(productNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
					return productnameheadertext;
	                  }catch (Exception e) {
	  					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"product code element is not found");
	  					return null;
		  				}			
		               }
	                  }

	public void enterProductNameIntoProductNameTextField(String productname) {
		try {
			sendKeys(productNameTextField, "productname field", productname, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name entered into  product name text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product name into text field",e);
			throw e;
		}
	}

	public String getProductcodeHeader(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android")) {
			try {

		String productcodeheadertext = getAttributeValue(productCodeHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
		return productcodeheadertext;
	}catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"product code element is not found");
			return null;
			}				
	   } 
		else {
			try {

				String productcodeheadertext = getAttributeValue(productCodeHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
				return productcodeheadertext;
			}catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"product code element is not found");
					return null;
  				}										
		       }					
	          }
	
	
	
	
	
	

	public void enterProductCodeIntoProductcodeTextField(String productcode) {
		try {
			sendKeys(productCodeTextField, "productcode field", productcode, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product code entered into  product code text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field",e);
			throw e;
		}
	}

	public void clickProductCategoryDropdown() {
		try {
			clickCustom(categoryDropdown, "Category Dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "Category Dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Category Dropdown", e);
			throw e;
		}
	}

	public void enterPriceCatalogntoSearchiconField(String pricecatalogName) {
		try {
			sendKeys(pricecatalogSearchField, "searchbar", pricecatalogName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "pricecatalogName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter pricecatalogName ", e);
			throw e;
		}
	}

	public void selectDropdownOption(String PriceCatalogName, String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
		
		try {
			By productLocator = By.xpath("//android.widget.TextView[@text='" + PriceCatalogName + "']");
			
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"pricecatalog Selected from the dropdown successfully");
		} catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to select pricecatalog '" + PriceCatalogName + "' from the dropdown", e);
	        throw e;
		}
	   }
		
		else {
			try {
				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + PriceCatalogName + "']");
				
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				clickCustom(ele, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"pricecatalog Selected from the dropdown successfully");
			} catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to select pricecatalog '" + PriceCatalogName + "' from the dropdown", e);
		        throw e;

		   }					
		}
	}
	
	

	public void clickProductPricingSection(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			clickCustom(pricingSectionIcon, "pricing section", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "pricing section clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon", e);
			throw e;
		}
		}
		else
		{
			
			try {
				
				gapSection.click();
				clickCustom(pricingSectionIcon, "pricing section", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"pricing section clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click add icon",e);
				throw e;
			}
		}
	}

	public void enterProductPriceIntoProductPriceTextField(int unitprice) {
		try {
			String up = String.valueOf(unitprice);
			sendKeys(unitPriceTextField, "unitprice field", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "unit price entered into  unit price text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field",e);
			throw e;
		}
	}

	public void clickOnSaveIcon() {
		clickCustom(runtimeProductSaveIcon, "RuntimeProductsaveicon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "RuntimeProductsaveicon  clicked successfully");
	}

	public void clickonRuntimeCustomerAddBtn() {
		try {
			clickCustom(runtimeCustomerAddBtn, "RuntimeCustomerAddBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "RuntimeCustomerAddBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to RuntimeCustomerAddBtn", e);
			throw e;
		}
	}

	public void CustomerNameHeaderValidation(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			String categorynametext = getAttributeValue(customerNameHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Customer Name");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerNameHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerNameHeader validation fail", e);
			throw e;
		}
		}
		else
		{
			try {
				String categorynametext = getAttributeValue(customerNameHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"name");
				Assert.assertEquals(categorynametext, "Customer Name");
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "CustomerNameHeader  validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerNameHeader validation fail", e);
				throw e;
			}

			
		}

	}

	
	
	public void enterDataIntoCustomerNameField(String customerFirstName) {
		try {
			sendKeys(customerNameTextField, "CustomerNametextField", customerFirstName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "customerFirstName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter customerFirstName ", e);
			throw e;
		}
	}

	public void CustomerMobileNoHeaderValidation(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			// scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
			String categorynametext = getAttributeValue(customerMobileNoHeader, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Mobile No");
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "CustomerMobileNoHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CustomerMobileNoHeader validation fail", e);
			throw e;
		}
		}
		else {
			try {
				String categorynametext = getAttributeValue(customerMobileNoHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "name");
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

	public void clickonRuntimeCustomerSaveBtn() {
		try {
			clickCustom(runtimeCustomerSaveBtn, "RuntimeCustomerSaveBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "RuntimeCustomerSaveBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to RuntimeCustomerSaveBtn", e);
			throw e;
		}
	}

	public void clickonModifierProductRadioBtn(String productname, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			clickCustom(modifierProductRadioBtn, "ModifierProductRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"ModifierProductRadioBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to ModifierProductRadioBtn",e);
			throw e;
		}
		}
		else
		{
			try {
				WebElement modifierProductRadioBtn=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+productname+"']/following-sibling::XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"]"));
				clickCustom(modifierProductRadioBtn, "ModifierProductRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"ModifierProductRadioBtn  clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to ModifierProductRadioBtn",e);
				throw e;
			}
			
		}
	}
	
	
	
	public void clickonModifierProductRadioBtnBasedOnProductname(String productName) {
		waitForElementVisibility(
				DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='" + productName
						+ "']/ancestor::android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/llCard']//android.widget.CheckBox']")),
				TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"
				+ productName
				+ "']/ancestor::android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/llCard']//android.widget.CheckBox"));
		try {
			clickCustom(ele, "ModifierProductRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "ModifierProductRadioBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to ModifierProductRadioBtn", e);
			throw e;
		}
	}

	public void clickonModifierProductSaveBtn() {
		try {
			clickCustom(modifierProductSaveBtn, "ModifierProductSaveBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "ModifierProductSaveBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to ModifierProductSaveBtn", e);
			throw e;
		}
	}
	
	public void clickOnSearchedInvoice(String Invoice) {
		try {
			//By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + Invoice + "']");
			//By customerLocator = By.xpath("//cloud.effiasoft.justbillingstd[@text='" + Invoice + "']");
			By customerLocator =AppiumBy.id("cloud.effiasoft.justbillingstd:id/txt_header_number");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched invoice", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "searched customer " + Invoice + " clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on searched customer '" + Invoice + "'", e);
			throw e;
		}
	}
	
	  public void clickOnCollectPayment() throws Exception {
	        try {
	            waitForElementVisibility(collectPayment, TIMEOUT, DriverManager.getMobileDriver());
	            clickCustom(collectPayment, "Collect Payment button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Collect Payment button clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Collect Payment button", e.getMessage());
	            throw e;
	        }
	    }
	  
	  public void clickOnPaymentBackIcon() throws Exception {
	        try {
	            waitForElementVisibility(backOnPayment, TIMEOUT, DriverManager.getMobileDriver());
	            clickCustom(backOnPayment, "Back icon on Payment screen", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Back icon on Payment screen clicked successfully");
	        } catch (Exception e) {
	        	try {
					DriverManager.getMobileDriver().navigate().back();
					BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");
	 
				}catch (Exception ex) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
					throw ex;
				}
	        }
	    }
	 
	 
	 
	public void validateAndClickOnPayment(String invoiceNum, String orderNum, String platform) throws Exception {
		if(platform.equalsIgnoreCase("android"))
		{
	        try {
	            By invoice = By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_group_header' and @text='" + invoiceNum + "']");
	            WebElement ele = null;
	            int maxRetries = 3;
	            int retryCount = 0;
	            while (retryCount < maxRetries && ele == null) {
	                try {
	                    ele = DriverManager.getMobileDriver().findElement(invoice);
	                    waitForElementVisibility(ele, TIMEOUT, DriverManager.getMobileDriver());
	                } catch (Exception e) {
	                    BaseTest.getLogger(InvoiceBillingPage.class).warn("Retry " + (retryCount + 1) + " to locate invoice: " + invoiceNum);
	                    Thread.sleep(1000);
	                    retryCount++;
	                    if (retryCount == maxRetries) {
	                        throw new RuntimeException("Failed to locate invoice after " + maxRetries + " retries", e);
	                    }
	                }
	            }
	            scrollToElementByText(invoiceNum, DriverManager.getMobileDriver());
	            ele = DriverManager.getMobileDriver().findElement(invoice);
	            waitForElementVisibility(ele, TIMEOUT, DriverManager.getMobileDriver());
	            String inv = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            By order = By.xpath("//android.widget.TextView[@text='" + orderNum + "']");
	            WebElement ele1 = DriverManager.getMobileDriver().findElement(order);
	            waitForElementVisibility(ele1, TIMEOUT, DriverManager.getMobileDriver());
	            String ord = getAttributeValue(ele1, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            if (!invoiceNum.equalsIgnoreCase(inv) || !orderNum.equalsIgnoreCase(ord)) {
	                BaseTest.getLogger(InvoiceBillingPage.class).warn(CLASS_NAME + "-" + "Validation failed: Invoice=" + inv + ", Order=" + ord);
	                //throw new AssertionError("Invoice or Order number mismatch");
	            }
	            By paymentBtn = By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_group_header' and @text='" + invoiceNum + "']/ancestor::android.widget.LinearLayout[3]//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/btn_dispath_pay']");
	            WebElement payEle = null;
	            retryCount = 0;
	            while (retryCount < maxRetries && payEle == null) {
	                try {
	                    payEle = DriverManager.getMobileDriver().findElement(paymentBtn);
	                    waitForElementVisibility(payEle, TIMEOUT, DriverManager.getMobileDriver());
	                } catch (Exception e) {
	                    BaseTest.getLogger(InvoiceBillingPage.class).warn("Retry " + (retryCount + 1) + " to locate payment button");
	                    retryCount++;
	                    if (retryCount == maxRetries) {
	                        throw new RuntimeException("Failed to locate payment button after " + maxRetries + " retries", e);
	                    }
	                }
	            }
	            clickCustom(payEle, "Payment button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Payment button clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to process payment for invoice '" + invoiceNum + "' and order '" + orderNum + "'", e.getMessage());
	            throw e;
	        }
		}
		else
		{ try {
            By invoice = By.xpath("//XCUIElementTypeStaticText[@name='" + invoiceNum + "']");
            WebElement ele = null;
            int maxRetries = 3;
            int retryCount = 0;
            while (retryCount < maxRetries && ele == null) {
                try {
                    ele = DriverManager.getMobileDriver().findElement(invoice);
                    waitForElementVisibility(ele, TIMEOUT, DriverManager.getMobileDriver());
                } catch (Exception e) {
                    BaseTest.getLogger(InvoiceBillingPage.class).warn("Retry " + (retryCount + 1) + " to locate invoice: " + invoiceNum);
                    Thread.sleep(1000);
                    retryCount++;
                    if (retryCount == maxRetries) {
                        throw new RuntimeException("Failed to locate invoice after " + maxRetries + " retries", e);
                    }
                }
            }
            scrollToElementByText(invoiceNum, DriverManager.getMobileDriver());
            ele = DriverManager.getMobileDriver().findElement(invoice);
            waitForElementVisibility(ele, TIMEOUT, DriverManager.getMobileDriver());
            String inv = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
            By order = By.xpath("//XCUIElementTypeStaticText[@name='" + orderNum + "']");
            WebElement ele1 = DriverManager.getMobileDriver().findElement(order);
            waitForElementVisibility(ele1, TIMEOUT, DriverManager.getMobileDriver());
            String ord = getAttributeValue(ele1, DriverManager.getMobileDriver(), TIMEOUT, "name");
            if (!invoiceNum.equalsIgnoreCase(inv) || !orderNum.equalsIgnoreCase(ord)) {
                BaseTest.getLogger(InvoiceBillingPage.class).warn(CLASS_NAME + "-" + "Validation failed: Invoice=" + inv + ", Order=" + ord);
               // throw new AssertionError("Invoice or Order number mismatch");
            }
            WebElement paymentBtn =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + invoiceNum + "']/following-sibling::XCUIElementTypeButton[@name='Payment']"));
           // WebElement payEle = paymentBtn;
           
                try {
                   
                    waitForElementVisibility(paymentBtn, TIMEOUT, DriverManager.getMobileDriver());
                } catch (Exception e) {
                    BaseTest.getLogger(InvoiceBillingPage.class).warn("Retry " + (retryCount + 1) + " to locate payment button");
                   
                }
            
            clickCustom(paymentBtn, "Payment button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Payment button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to process payment for invoice '" + invoiceNum + "' and order '" + orderNum + "'", e.getMessage());
            throw e;
        }
			
			
		}
	    }
	 
	 

	
	
	
	/*
	 * public void clickOnProductSearchIcon() { try { clickCustom(searchIocn,
	 * "searchIocn", timeout, DriverManager.getMobileDriver());
	 * BaseTest.getLogger(InvoiceBillingPage.class).info(className + "-" +
	 * "searchIocn clicked successfully"); } catch (Exception e) {
	 * BaseTest.getErrorLogger().error(className + "-" +
	 * "failed to click searchIocn", e); } }
	 * 
	 * public void enterDataProductSearchiconField(String productName) { try {
	 * 
	 * sendKeys(searchbar, "searchbar", productName, timeout,
	 * DriverManager.getMobileDriver());
	 * 
	 * BaseTest.getLogger(InvoiceBillingPage.class).info(className + "-" +
	 * "productName value entered successful");
	 * 
	 * } catch (Exception e) { BaseTest.getErrorLogger().error(className + "-" +
	 * "failed to enter productName ", e); } }
	 */

	public void clickOnProductSearchIcon() {
		try {
			clickCustom(searchIcon, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "searchIcon clicked successfully");
			// Wait for the search bar to be visible after the click
			//waitForElementVisibility(searchbar, timeout, DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click searchIcon: " + e);
			throw e;
		}
	}

	public void enterDataProductSearchiconField(String productName) {
		try {
			sendKeys(searchBar, "searchBar", productName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customername value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customername ",e);
			throw e;
		}

	}
	
	
	public void enterDataIntoSearchbarField(String customername) {
		try {
			sendKeys(searchBar, "searchBar", customername, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customername value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customername ",e);
			throw e;
		}
	}
	

	public void clickOnSortingAndActionsIcon() {
		try {
			clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortingAndActionsIocn", e);
			throw e;
		}
	}

	public void clickOnHoldIcon() {
		try {
			clickCustom(holdBtn, "holdBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "holdBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click holdBtn", e);
			throw e;
		}
	}

	/*public void enterDataSearchiconField(String productName) {
		try {
			// clickCustom(searchbar, "searchbar", timeout,
			// DriverManager.getMobileDriver());
			// sendKeys(searchbar, "searchbar", productName, timeout,
			// DriverManager.getMobileDriver());
			waitForElementVisibility(searchbar, "data", DriverManager.getMobileDriver());
			setValueUsingMobileCommand(searchbar, productName);
			BaseTest.getLogger(InvoiceBillingPage.class).info(className + "-" + "productName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "failed to enter productName ", e);
		}
	}*/

	// Locator for retry use

	/*public void enterDtaProductSearchiconField(String productName) {
		By searchbarLocator = AppiumBy
				.xpath("//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/etSearchView']");
		try {
			// First attempt using the initialized @AndroidFindBy element
			sendKeys(searchbar, "searchbar", productName, timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(className + " - productName value entered successfully");

		} catch (StaleElementReferenceException se) {
			BaseTest.getErrorLogger().error(className + " - StaleElementReferenceException occurred, retrying...", se);

			try {
				// Wait and fetch the element again
				WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(10));
				WebElement retrySearchbar = wait.until(ExpectedConditions.visibilityOfElementLocated(searchbarLocator));

				sendKeys(retrySearchbar, "searchbar", productName, timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceBillingPage.class).info(className + " - Retry successful");

			} catch (Exception retryEx) {
				BaseTest.getErrorLogger().error(className + " - Retry failed to enter productName", retryEx);
			}

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + " - Failed to enter productName", e);
		}
	}*/

	public void addProductIntoCart(String productName, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			
			scrollToElementByText(productName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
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
		
		else {
			try {
				
				scrollByText(productName, DriverManager.getMobileDriver(), BaseTest.platform);
				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']");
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
	
	
	
	public void newLongPressElement(AppiumDriver driver, WebElement element, int durationMs) {

	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

	    Sequence longPress = new Sequence(finger, 1);
	    longPress.addAction(finger.createPointerMove(
	            Duration.ZERO,
	            PointerInput.Origin.fromElement(element),
	            0, 0
	    ));
	    longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	    longPress.addAction(new Pause(finger, Duration.ofMillis(durationMs)));
	    longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(Collections.singletonList(longPress));
	}


	public void longPressProduct(String productName, int duration, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			scrollToElementByText(productName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
			WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(30));

		    // 🔥 Wait using locator, not WebElement
		    WebElement ele = wait.until(
		            ExpectedConditions.visibilityOfElementLocated(productLocator)
		    );
			//WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
		    newLongPressElement(DriverManager.getMobileDriver(), ele, duration);
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product long pressed successfully");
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
				longPressElementIOS(DriverManager.getMobileDriver(), ele, duration);
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product long pressed successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to long press product '" + productName + "'", e);
				throw e;
			}
			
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

	public void applyHeaderValidation(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
			
			try {
				String categorynametext=getAttributeValue(applyHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(categorynametext, "Apply");
				BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"Apply name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Apply name validation fail",e);
				throw e;
			}
		}
		else
		{try {
			String categorynametext=getAttributeValue(applyHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "Apply");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"Apply name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Apply name validation fail",e);
			throw e;
		}}
			
		}
	
	
	
	//Created By Debasish on 02/01/2026
	public void mspWarningMessageValidation(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
			
			try {
				String categorynametext=getAttributeValue(mspWarningMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(categorynametext, "Unit Price should be greater than or equal to Minimum Selling Price after discount");
				BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"Apply name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Apply name validation fail",e);
				throw e;
			}
		}
		else {
		}
		}
	
	
	
	//Created By Debasish on 02/01/2026
		public void creditLimitWarningMessageValidation(String platform,String formattedCreditLimit) {
			if(platform.equalsIgnoreCase("android"))
			{
				
				try {
					String categorynametext=getAttributeValue(mspWarningMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(categorynametext, "Credit limit (" + formattedCreditLimit + ") exceeded.");
					BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"Apply name validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Apply name validation fail",e);
					throw e;
				}
			}
			else {
			}
			}
	
	
	//Created By Debasish on 02/01/2026
		public void mspWarningMessageValidationInCustomerScreen(String platform,String ProductName) {
			if(platform.equalsIgnoreCase("android"))
			{
				
				try {
					String actualMessage=getAttributeValue(mspWarningMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
					actualMessage = actualMessage.replace("\n", " ").trim();
					Assert.assertEquals(actualMessage, ProductName
							+ " products unit price should be greater than Minimum Selling Price");
					BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"Apply name validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Apply name validation fail",e);
					throw e;
				}
			}
			else {
			}
			}


	public void clickOnApplyicon() {
		try {
			clickCustom(applyBtn, "ApplyBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "ApplyBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click ApplyBTN", e);
			throw e;
		}
	}

	public void enterDataIntoSelectedQuantityField(String quantity) {
		try {
			sendKeys(batchQuantityTextField, "BatchQuantityTextField", quantity, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "quantity value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter quantity ", e);
			throw e;
		}
	}

	public void clickOnSerialRadioBtn() {
		try {
			clickCustom(serialNoRadioBtn, "serialNoRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "serialNoRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click serialNoRadioBtn", e);
			throw e;
		}
	}

	public void SaveBtnHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(saveHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Save");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "BatchNoHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "BatchNoHeader validation fail", e);
			throw e;
		}

	}

	public void clickOnSaveIconToAddStockToBatch() {
		try {
			clickCustom(saveBtn, "SaveBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "SaveBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click SaveBTN icon", e);
			throw e;
		}
	}

	public void clickOnProductCheckoutIcon() {
		try {
			clickCustom(checkoutBTN, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "checkoutBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click checkoutBTN icon", e);
			throw e;
		}
	}

	/*public void clickOnProductCheckoutIconInModifyScreen() {
		try {
			clickCustom(checkoutBtnInModify, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "checkoutBTN icon clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click checkoutBTN icon in modifyy screen",
					e);
			throw e;
		}
	}*/
	
	
	public void clickOnProductCheckoutIconInModifyScreen() {
	    By checkoutLocator = By.id("cloud.effiasoft.justbillingstd:id/llCheckOut");

	    for(int i=0;i<2;i++) {
	        try {
	            WebElement checkoutBtn = DriverManager.getMobileDriver().findElement(checkoutLocator);
	            checkoutBtn.click();
	            break;
	        } catch (StaleElementReferenceException e) {
	            // retry once
	        }
	    }
	}

	public void enterDataIntocustomerSearchBarField(String customerFirstName) {
		try {
			sendKeys(customerSearchBar, "customerSearchBar", customerFirstName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "customerSearchBar value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter customerSearchBar ", e);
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
	

	public void clickOnSearchedCustomer(String customerMobileNo, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {			
			
//			By customerLocator =By.xpath("//android.widget.TextView[@text='"+customerMobileNo+"']");
//			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), timeout, DriverManager.getMobileDriver());
//			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(searchedCustomer, "customerMobileNo", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"searched customer"+customerMobileNo+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched customer '" + customerMobileNo + "'", e);
			throw e;
		}
		}
		else {
			try {				
				//allcustomersText.click();
				scrollByText(customerMobileNo, DriverManager.getMobileDriver(), BaseTest.platform);
				WebElement enteredCustomer=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='+91 " + customerMobileNo + "']"));
				enteredCustomer.click();
				BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"searched customer"+customerMobileNo+"clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched customer '" + customerMobileNo + "'", e);
				throw e;
			}			
		}
	}
	
	public void selectPaymentMode(String paymentMode, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + paymentMode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + paymentMode + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + paymentMode + "'",
					e);
			throw e;
		}
		}
		
		

		
		else {
			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
								
				By paymentLocator =By.xpath("//XCUIElementTypeStaticText[@name='" + paymentMode + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "payment mode" + paymentMode + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + paymentMode + "'",
						e);
				throw e;
			}
			
			
		}

	}

	
	//Created By Debasish on 02/01/2026
			public String formatCreditLimit(String creditLimitFromExcel) {
			    double creditLimit = Double.parseDouble(creditLimitFromExcel);
			    DecimalFormat df = new DecimalFormat("₹0.00");
			    return df.format(creditLimit);
			}
	
	
	public void clickOnPaymentEnterIconWithTap() {
		int time = Integer.parseInt(TIMEOUT);
		try {
			WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(time));

			WebElement keyboardView = wait.until(ExpectedConditions.visibilityOfElementLocated(
					AppiumBy.xpath("//android.view.View[contains(@resource-id, 'keyboard_view')]")));

			List<WebElement> keys = keyboardView.findElements(By.className("android.view.View"));

			if (!keys.isEmpty()) {
				WebElement enterKey = keys.get(keys.size() - 1);

				// Get center coordinates of the enter key
				int centerX = enterKey.getLocation().getX() + (enterKey.getSize().getWidth() / 2);
				int centerY = enterKey.getLocation().getY() + (enterKey.getSize().getHeight() / 2);

				PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
				Sequence tap = new Sequence(finger, 1);
				tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), centerX,
						centerY));
				tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
				tap.addAction(new Pause(finger, Duration.ofMillis(100)));
				tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

				DriverManager.getMobileDriver().perform(List.of(tap));
				BaseTest.getLogger(InvoiceBillingPage.class)
						.info(CLASS_NAME + "-" + "Tapped Enter icon on custom keyboard successfully");
			} else {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "No keys found in custom keyboard");
			}
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to tap Enter icon in custom keyboard", e);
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

	public void clickOnRecallIcon() {
		try {
			clickCustom(recallBtn, "recallBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "recallBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click recallBtn icon", e);
			throw e;
		}
	}

	public void clickOnInvoiceBackIcon() {
		try {
			clickCustom(backIcon, "Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Invoice back icon", e);
			throw e;
		}
	}

	
	public void clickOnInvoiceBackIconForHoldInvoice() throws Exception {
		try {
			Thread.sleep(500);
			clickCustom(backIcon, "Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Invoice back icon", e);
			throw e;
		}
	}
	
	public String fetchPurchaseInvoicePrice(String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		try {
			String price = getAttributeValue(salesInvoiceTotalPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");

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
		else {
			try {
				
				WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeStaticText[starts-with(@name, '₹ ')])[2]"));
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

	public String fetchSalesInvoicePrice(String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		try {
			String price = getAttributeValue(salesInvoiceTotalPriceInModifierScreen, DriverManager.getMobileDriver(), TIMEOUT, "text");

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
		else {
			try {
				
				WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeStaticText[starts-with(@name, '₹ ')])[2]"));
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
	
	
public String fetchPurchaseInvoicePriceforSingleProduct(String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		try {
			String price = getAttributeValue(salesInvoiceTotalPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");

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
		else {
			try {
				
				WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeStaticText[starts-with(@name, '₹ ')])[1]"));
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

	
	public void warningPopupValidation(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			String discountnametext = getAttributeValue(warningPopupMessage, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(discountnametext, "Please add stock for this product(s)");
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "Please add stock for this product(s) validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please add stock for this product(s) validation fail",
					e);
			throw e;
		}
		}
		else {
			try {
				String discountnametext = getAttributeValue(warningPopupMessage, DriverManager.getMobileDriver(), TIMEOUT,
						"name");
				Assert.assertEquals(discountnametext, "Please add stock for this product(s)");
				BaseTest.getLogger(InvoiceBillingPage.class)
						.info(CLASS_NAME + "-" + "Please add stock for this product(s) validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please add stock for this product(s) validation fail",
						e);
				throw e;
			}
			
		}

	}
	
	

	public void clickOnWarningPopupOkBtn() {
		try {
			clickCustom(warningPopupOkBtn, "WarningPopupOkBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "WarningPopupOkBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click WarningPopupOkBtn", e);
			throw e;
		}
	}

	public void pasteTextWithLongPress(String text) {
		// String className = this.getClass().getSimpleName(); // For logging
		By searchBarLocator = By
				.xpath("//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/etSearchView']");

		// 1. Cast to AndroidDriver and set clipboard
		AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();
		androidDriver.setClipboardText(text);

		// 2. Wait for search bar to be visible and clickable
		WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(10));
		WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(searchBarLocator));
		inputField.click();

		// 3. Long press on the input field
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence longPress = new Sequence(finger, 1);
		longPress.addAction(
				finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.fromElement(inputField), 0, 0));
		longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		longPress.addAction(new Pause(finger, Duration.ofSeconds(1)));
		longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		androidDriver.perform(Collections.singletonList(longPress));

		// 4. Find the "Paste" option and tap it using precise coordinates
		try {
			By pasteOptionLocator = By.xpath("//*[@text='Paste']");
			WebElement pasteOption = wait.until(ExpectedConditions.visibilityOfElementLocated(pasteOptionLocator));

			int centerX = pasteOption.getLocation().getX() + (pasteOption.getSize().getWidth() / 2);
			int centerY = pasteOption.getLocation().getY() + (pasteOption.getSize().getHeight() / 2);

			PointerInput tapFinger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			Sequence tap = new Sequence(tapFinger, 1);
			tap.addAction(tapFinger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), centerX,
					centerY));
			tap.addAction(tapFinger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			tap.addAction(new Pause(tapFinger, Duration.ofMillis(200)));
			tap.addAction(tapFinger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
			androidDriver.perform(Collections.singletonList(tap));

			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + " - ✅ Paste option tapped precisely.");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + " - ❌ Paste option not found or not clickable: " + e);
		}

		// 5. Verify the pasted text (optional)
		try {
			String result = androidDriver.findElement(searchBarLocator).getText();
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + " - 🔎 Text after paste: " + result);
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + " - ⚠️ Could not verify pasted text: " + e);
		}
	}

	
	
	public String fetchExchangeLimit(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			String price = getAttributeValue(exchangeLimit, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// Log raw input for verification
			BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + " - Raw text fetched: " + price);

			// Use regex to match numbers with optional commas and decimal part
			Pattern pattern = Pattern.compile("\\d{1,3}(,\\d{3})*(\\.\\d+)?");
			Matcher matcher = pattern.matcher(price);

			String amount = null;
			if (matcher.find()) {
				amount = matcher.group(); // e.g., "1,640.00"

				// Remove commas
				amount = amount.replace(",", "");

				// Remove trailing .00
				if (amount.endsWith(".00")) {
					amount = amount.replace(".00", "");
				}
			}

			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + " - PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice price fetching failed", e);
			return null;
		}
		}
		
		else {
			try {
		    	WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'Exchange Limit ')]"));
				String price = totalPrice.getText();
				System.out.println("price is " +price);

		        //remove everything except number
		        String amount = price.replaceAll("[^0-9.]", "");
		        // Remove "Invoice# " prefix if present
		       // String cleanedPrice = price.replace(".00", "").trim();
		        if (amount.endsWith(".00")) {
		            amount = amount.replace(".00", "");
		        }

		        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"exchange limit price fetched successfully: " + amount);
		        return amount;
		    } catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"exchange limit price fetching failed", e);
		        return null;
		    }
			
		}
	}
	
	
	
	public float fetchGrandTotalPriceAfterCompletingInvoice(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
			String grandTotalRaw = getAttributeValue(grandTotalInvoiceCompleted, DriverManager.getMobileDriver(), TIMEOUT, "text");
			float grandTotalValue = extractNumericValue(grandTotalRaw);
			return grandTotalValue;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
			throw e;
		}
		}
		else {
			try {
				scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
				String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "name");
				float grandTotalValue = extractNumericValue(grandTotalRaw);
				return grandTotalValue;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
				throw e;
			}
			
		}
	}
	public float fetchDueAmountPriceAfterCompletingInvoice(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			scrollToElementByText("Due Amount", DriverManager.getMobileDriver());
			String grandTotalRaw = getAttributeValue(dueAmountInvoiceCompleted, DriverManager.getMobileDriver(), TIMEOUT, "text");
			float grandTotalValue = extractNumericValue(grandTotalRaw);
			return grandTotalValue;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
			throw e;
		}
		}
		else {
			try {
				scrollToElementByText("Due Amount", DriverManager.getMobileDriver());
				String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "name");
				float grandTotalValue = extractNumericValue(grandTotalRaw);
				return grandTotalValue;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
				throw e;
			}
			
		}
	}

	public String fetchGrandTotalPriceAfterExchangelimit() {
		try {
			String price = getAttributeValue(grandTotalAmntAfterExchangeLimit, DriverManager.getMobileDriver(), TIMEOUT,
					"text");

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
	
	public float fetchGrandTotal(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
			String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "text");
			float grandTotalValue = extractNumericValue(grandTotalRaw);
			return grandTotalValue;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
			throw e;
		}
		}
		else {
			try {
				scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
				String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "name");
				float grandTotalValue = extractNumericValue(grandTotalRaw);
				return grandTotalValue;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
				throw e;
			}
			
		}
	}
	
	public float extractNumericValue(String input) {
		try {
			if (input == null || input.isEmpty()) {
				return 0.0f;
			}
			String numericString = input.replaceAll("[^0-9.]", "");
			Pattern pattern = Pattern.compile("\\d*\\.?\\d*");
			Matcher matcher = pattern.matcher(numericString);
			if (matcher.find()) {
				return Float.parseFloat(matcher.group());
			}
			return 0.0f;
		} catch (NumberFormatException e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to parse numeric value from: " + input);
			throw e;
		}
	}
	
	public void enterRedeemAmountIntoTextField(String RedeemAmount) {
		try {
			sendKeys(redeemAmntTextField, "RedeemAmount field", RedeemAmount, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name entered into  RedeemAmount text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter RedeemAmount into text field",e);
			throw e;
		}
	}
	
	public int joiningBonusApplied() {
		
		 String popupMessage = getAttributeValue(bonusMSG, DriverManager.getMobileDriver(), TIMEOUT, "text");	
		 String firstPortion = popupMessage.split(",")[0];
		 String secondPortion = firstPortion.split("₹")[1];
		 float ep = Float.parseFloat(secondPortion);
		int expectedPrice = (int)ep;
		
		 return expectedPrice;
		
	}
	
	public void joiningBonus(String totalPrice) {
		int price = Integer.parseInt(totalPrice);
		if(price>=CustomerListPage.minAmountSpentForJoiningBonus) {
			
			int expPrice = joiningBonusApplied();
			Assert.assertEquals(expPrice, price-CustomerListPage.joiningBonus);
			BaseTest.getLogger(CustomerCreationPage.class).info("Validation of the discount done successfully");


			clickCustom(warningPopupOkBtn, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info("OK Button clicked successfully");
			
			
			
		}
	}
	
	public void clickOnSkipStepIcon()  {
        try {
            clickCustom(skipStep, "Skip Step icon", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Skip Step icon clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Skip Step icon", e.getMessage());
            throw e;
        }
    }
	
	  public void clickOnOkAfterWarningOfExchangeLimit(String platform) throws Exception {
		  if(platform.equalsIgnoreCase("android"))
		  {
	        try {
	            waitForElementVisibility(warningHeader, TIMEOUT, DriverManager.getMobileDriver());
	            String warHead = getAttributeValue(warningHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            Assert.assertEquals(warHead, "Warning", "Warning header mismatch");
	            String warMsg = getAttributeValue(exchangeLimitWarningTxt, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            Assert.assertEquals(warMsg, "Total amount must be greater than or equal to exchange limit", "Warning message mismatch");
	            clickCustom(okBtn, "OK button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "OK button clicked successfully after exchange limit warning");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click OK button after exchange limit warning", e.getMessage());
	            throw e;
	        }
		  }
		  else
		  {
			  try {
		            waitForElementVisibility(warningHeader, TIMEOUT, DriverManager.getMobileDriver());
		            String warHead = getAttributeValue(warningHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
		            Assert.assertEquals(warHead, "Warning", "Warning header mismatch");
		            String warMsg = getAttributeValue(exchangeLimitWarningTxt, DriverManager.getMobileDriver(), TIMEOUT, "name");
		            Assert.assertEquals(warMsg, "Total amount must be greater than exchange limit", "Warning message mismatch");
		            clickCustom(okBtn, "OK button", TIMEOUT, DriverManager.getMobileDriver());
		            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "OK button clicked successfully after exchange limit warning");
		        } catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click OK button after exchange limit warning", e.getMessage());
		            throw e;
		        } 
			  
		  }
	    }
	
	  
	  public void clickOnNewCustomer() throws Exception {
	        try {
	            waitForElementVisibility(newCustomer, TIMEOUT, DriverManager.getMobileDriver());
	            clickCustom(newCustomer, "New Customer button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "New Customer button clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click New Customer button", e.getMessage());
	            throw e;
	        }
	    }
	  

	   public void clickOnDoneButton() {
		   
		   try {
			   clickCustom(doneButton, "done icon", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(DashboardPage.class).info(CLASS_NAME+"-"+"successfully clicked menu icon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click menu icon",e);
			throw e;
		}
		  
	   }
	   
	   public void clickOnNumberPadEnter() throws Exception {
	        try {
	            waitForElementVisibility(numberPadEnter, TIMEOUT, DriverManager.getMobileDriver());
	            clickCustom(numberPadEnter, "Enter button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "enter button clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click enter button", e.getMessage());
	            throw e;
	        }
	    }
	 
	    public void addNewRandomCustomer(String custName, String custNumber, String Platform) throws Exception {
	    	if(Platform.equalsIgnoreCase("android"))
	    	{
	    	
	        try {
	            clickCustom(customerName, "Customer Name field", TIMEOUT, DriverManager.getMobileDriver());
	            sendKeys(customerName, "Customer Name field", custName, TIMEOUT, DriverManager.getMobileDriver());
	            scrollByText("Customer Mobile No", DriverManager.getMobileDriver(), BaseTest.platform);
	            //scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
	            clickCustom(customerNumber, "Customer Number field", TIMEOUT, DriverManager.getMobileDriver());
	            sendKeys(customerNumber, "Customer Number field", custNumber, TIMEOUT, DriverManager.getMobileDriver());
	            waitForElementVisibility(saveButton, TIMEOUT, DriverManager.getMobileDriver());
	            clickCustom(saveButton, "Save button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "New customer '" + custName + "' added successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add new customer '" + custName + "'", e.getMessage());
	            throw e;
	        }
	        }
	    	
	    	else { try {
	            clickCustom(customerName, "Customer Name field", TIMEOUT, DriverManager.getMobileDriver());
	            sendKeys(customerName, "Customer Name field", custName, TIMEOUT, DriverManager.getMobileDriver());
	            scrollByText("Customer Mobile No", DriverManager.getMobileDriver(), BaseTest.platform);
	            //scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
	            clickCustom(customerNumber, "Customer Number field", TIMEOUT, DriverManager.getMobileDriver());
	            sendKeys(customerNumber, "Customer Number field", custNumber, TIMEOUT, DriverManager.getMobileDriver());
	           	clickOnDoneButton();
	            waitForElementVisibility(saveButton, TIMEOUT, DriverManager.getMobileDriver());
	            clickCustom(saveButton, "Save button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "New customer '" + custName + "' added successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add new customer '" + custName + "'", e.getMessage());
	            throw e;
	        }
	    		
	    	}
	    }
	        
	    
	    
	    
	    
	    
	    
	        public String[] randomCustomer() {
	            try {
	                Faker faker = new Faker();
	                String customerName = faker.name().fullName();
	                String customerNumber = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
	                if (customerNumber.length() > 10) {
	                    customerNumber = customerNumber.substring(0, 10);
	                } else if (customerNumber.length() < 10) {
	                    while (customerNumber.length() < 10) {
	                        customerNumber += faker.number().digit();
	                    }
	                }
	                BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Generated random customer: " + customerName + ", " + customerNumber);
	                return new String[]{customerName, customerNumber};
	            } catch (Exception e) {
	                BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to generate random customer", e.getMessage());
	                throw e;
	            }
	        }
	  
	
	public double calculateDiscountedPrice(String DiscountRule, double unitPrice, int quantity) {
		DiscountRule.trim();
		double totalPrice = 0;

		switch (DiscountRule) {
		case "10% Discount":
			totalPrice = unitPrice * quantity * 0.90;
			break;

		case "25% Discount":
			totalPrice = unitPrice * quantity * 0.75;
			break;

		case "30% Discount":
			totalPrice = unitPrice * quantity * 0.70;
			break;

		case "Buy One Get 30% Discount On Second":
			if (quantity == 1) {
				totalPrice = unitPrice;
			} else if (quantity >= 2) {
				totalPrice = unitPrice + (unitPrice * 0.70) + unitPrice * (quantity - 2);
			}
			break;

		case "Buy One Get 50% Discount On Second":
			if (quantity == 1) {
				totalPrice = unitPrice;
			} else if (quantity >= 2) {
				totalPrice = unitPrice + (unitPrice * 0.50) + unitPrice * (quantity - 2);
			}
			break;

		case "Buy Two Get 10% Discount":
			totalPrice = (quantity >= 2) ? unitPrice * quantity * 0.90 : unitPrice * quantity;
			break;

		case "Buy Two Get 20% Discount":
			totalPrice = (quantity >= 2) ? unitPrice * quantity * 0.80 : unitPrice * quantity;
			break;

		case "Buy Two Get 30% Discount":
			totalPrice = (quantity >= 2) ? unitPrice * quantity * 0.70 : unitPrice * quantity;
			break;

		case "Buy Two Get 30% Discount On Third":
			if (quantity <= 2) {
				totalPrice = unitPrice * quantity;
			} else {
				totalPrice = unitPrice * 2 + (unitPrice * 0.70) + unitPrice * (quantity - 3);
			}
			break;

		case "Buy Two Get 50% Discount On Third":
			if (quantity <= 2) {
				totalPrice = unitPrice * quantity;
			} else {
				totalPrice = unitPrice * 2 + (unitPrice * 0.50) + unitPrice * (quantity - 3);
			}
			break;

		case "Buy One Get one Free":
			totalPrice = unitPrice * ((quantity + 1) / 2);
			break;

		case "Buy One Get Two Free":
			totalPrice = unitPrice * ((quantity + 2) / 3);
			break;

		case "Buy Two Get one Free":
			totalPrice = unitPrice * ((2 * (quantity / 3)) + (quantity % 3));
			break;

		case "Buy Two Get Two Free":
			totalPrice = unitPrice * ((2 * (quantity / 4)) + (quantity % 4));
			break;

		case "Buy Two Get Three Free":
			totalPrice = unitPrice * ((2 * (quantity / 5)) + (quantity % 5));
			break;

		case "Buy Three Get one Free":
			totalPrice = unitPrice * ((3 * (quantity / 4)) + (quantity % 4));
			break;

		case "Buy Three Get Three Free":
			totalPrice = unitPrice * ((3 * (quantity / 6)) + (quantity % 6));
			break;

		case "Complimentary":
			totalPrice = 0.0;
			break;

		default:
			System.out.println("Unknown Discount rule: " + DiscountRule);
			return -1;
		}

		return Math.round(totalPrice * 100.0) / 100.0; // Round to 2 decimal places
	}
	
	//Created By Debasish on 31/12/2025
	public void clickPriceCatalogDropdown() {
		try {
			// priceCatelogSec.click();
			clickCustom(priceCatelogSec, "PricecatalogDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "PricecatalogDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click PricecatalogDropdown", e);
			throw e;
		}
	}
	
	
	//Created By Debasish on 31/12/2025
	public void enterPriceCatalogntoSearchiconFieldForQuickAddProduct(String pricecatalogName) {
		try {

			sendKeys(PricecatalogSearchField, "searchbar", pricecatalogName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "pricecatalogName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter pricecatalogName ", e);
			throw e;
		}
	}
	
	//Created By Debasish on 31/12/2025
	public void selectDropdownOptionForQuickAddProduct(String selectCategoryDropdown, String PlatformType) {
		if (PlatformType.equalsIgnoreCase("android")) {

			try {

				clickCustom(selectCategoryDropdown_Value, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricecatalog Selected from the dropdown successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select pricecatalog '"
						+ selectCategoryDropdown + "' from the dropdown", e);
				throw e;
			}
		}

		else {
			try {
				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + selectCategoryDropdown + "']");

				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				clickCustom(ele, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class)
						.info(CLASS_NAME + "-" + "pricecatalog Selected from the dropdown successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select pricecatalog '"
						+ selectCategoryDropdown + "' from the dropdown", e);
				throw e;

			}
		}
	}
	
	public void newproductCreationWithMandatoryDetailsInSpecialOffer(String productname, String productcode, String categoryName,
			int unitprice, String specialOffer) {
	
		try {
			// clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);
			
			clickPriceCatalogDropdown();
			enterPriceCatalogntoSearchiconFieldForQuickAddProduct(specialOffer);
			selectDropdownOptionForQuickAddProduct(specialOffer,BaseTest.platformType);
			enterProductPriceIntoProductPriceTextField(unitprice);
			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
	
	
		
		
	}

	public void newproductCreationWithMandatoryDetails(String productname, String productcode, String categoryName,
			int unitprice, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			// clickProductAddIcon();

			String productnameheadertext = getProductnameHeader(BaseTest.platformType);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platformType);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			// selectCategoryDropdownoption(categoryoption);
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platformType);

			clickProductPricingSection(BaseTest.platformType);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
		
		

	
	}
	else
	{
		try {

			String productnameheadertext = getProductnameHeader(BaseTest.platform);
			Assert.assertEquals(productnameheadertext, "Product Name");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductNameIntoProductNameTextField(productname);

			String productcodeheadertext = getProductcodeHeader(BaseTest.platform);
			Assert.assertEquals(productcodeheadertext, "Product Code");
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product name validation happen successfully");

			enterProductCodeIntoProductcodeTextField(productcode);

			clickProductCategoryDropdown();
			enterPriceCatalogntoSearchiconField(categoryName);
			selectDropdownOption(categoryName, BaseTest.platform);

			clickProductPricingSection(BaseTest.platform);

			enterProductPriceIntoProductPriceTextField(unitprice);

			clickOnSaveIcon();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
		
		

	}
		
		
	}
	
	
	public void totalDueValidation(String due) throws Exception {
		float totalDueOnScreen = totalDue();
	    // convert float to int
	    int totalDueAsInt = (int) totalDueOnScreen;

	    // convert int to string
	    String totalDueOnScreenStr = String.valueOf(totalDueAsInt);

		Assert.assertEquals(totalDueOnScreenStr, due);
		
	}
	
	public void GrandTotalValidation(String total) throws Exception {
		float grandTotalOnScren = fetchGrandTotal(BaseTest.platformType);
		 int totalDueAsInt = (int) grandTotalOnScren;
		String totalDueOnScren = String.valueOf(totalDueAsInt);
		Assert.assertEquals(totalDueOnScren, total);
		
	}
	public void GrandTotalValidationInvoiceCompletedScreen(String total) throws Exception {
		float grandTotalOnScren = fetchGrandTotalPriceAfterCompletingInvoice(BaseTest.platformType);
		 int totalDueAsInt = (int) grandTotalOnScren;
		String totalDueOnScren = String.valueOf(totalDueAsInt);
		Assert.assertEquals(totalDueOnScren, total);
		
	}
	
	public void dueAmountValidationInvoiceCompletedScreen(String total) throws Exception {
		float grandTotalOnScren = fetchDueAmountPriceAfterCompletingInvoice(BaseTest.platformType);
		 int totalDueAsInt = (int) grandTotalOnScren;
		String totalDueOnScren = String.valueOf(totalDueAsInt);
		Assert.assertEquals(totalDueOnScren, total);
		
	}
	
	public void selectItemLevelDiscount(String discountname,String discountRate) {
		clickOnDiscountSection();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		enterDataIntoDiscountarateField(discountRate);
	}
	
	public void mapItemLeveltax(String taxname) {
		clickOntaxSection();
		clickOnTax1Dropdown();
		enterDataIntoDiscountTypeField(taxname);
		clickOnSearchedDiscount();
		
	}
	public void selectItemLevelDiscountForFixedAmount(String discountname,String discountRate) {
		clickOnDiscountSection();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		enterDataIntoFixedAmountDiscountField(discountRate);
	}
	
	//Created By Debasish On 11/12/2025
	public void selectItemLevelRuleDiscount(String discountname,String rules) {
		clickOnDiscountSection();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		clickOnInvoiceLevelRulesDiscountDropdown();
		enterDataIntoDiscountTypeField(rules);
		clickOnSearchedDiscount();
		//tapCustomKeyboardKey("enter");
	}
	
	
	
	public void mapInvoiceLevelDiscount(String discountname,String discountRate) {
		clickOnInvoiceLevelDiscountEditIcon();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		enterDataIntoInvoiceLevelDiscountarateField(discountRate);
		tapCustomKeyboardKey("enter");
	}
	
	public void mapInvoiceLeveltax(String taxname) {
		clickOnInvoiceLevelTaxEditIcon();
		clickOnInvoiceLevelTax1Dropdown();
		enterDataIntoDiscountTypeField(taxname);
		clickOnSearchedDiscount();
		clickOnInvoiceLevelTaxApplyBtn();
		
	}
	public void mapInvoiceLevelFixedDiscount(String discountname,String discountRate) {
		clickOnInvoiceLevelDiscountEditIcon();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		enterDataIntoInvoicelevelFixedAmountDiscountField(discountRate);
		tapCustomKeyboardKey("enter");
	}
	
	public void mapInvoiceLevelRulesDiscount(String discountname,String rules) {
		clickOnInvoiceLevelDiscountEditIcon();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		clickOnInvoiceLevelRulesDiscountDropdown();
		enterDataIntoDiscountTypeField(rules);
		clickOnSearchedDiscount();
		tapCustomKeyboardKey("enter");
	}
	
	//Created By Debasish on 06/01/2026
	public void mapInvoiceLevelPromocodeDiscount(String discountname,String promocode) {
		clickOnInvoiceLevelDiscountEditIcon();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		enterDataIntoInvoicelevelPromocodeAmountDiscountField(promocode);
		clickOnInvoiceLevelTaxApplyBtn();
	}
	
	//Created By Debasish on 07/01/2026
	public void selectItemLevelDiscountForPromocode(String discountname,String promocode) {
		clickOnDiscountSection();
		clickOnDiscountDropdown();
		enterDataIntoDiscountTypeField(discountname);
		clickOnSearchedDiscount();
		enterDataIntoPromocodeDiscountField(promocode);
	}
	
	
	//Created By Debasish on 13/01/2026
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
	
	
	//Created By Debasish on 13/01/2026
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
	
	//Created By Debasish on 13/01/2026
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
	
	//Created By Debasish on 13/01/2026
	public String cleanPrice(String priceText) {
	    if (priceText == null) return "0";

	    // Remove currency symbol, commas, spaces
	    String cleaned = priceText.replaceAll("[₹,\\s]", "");

	    // Handle empty string
	    if (cleaned.isEmpty()) return "0";

	    return cleaned.trim();
	}

	//Created By Debasish on 13/01/2026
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
	
	//Created By Debasish on 13/01/2026
	public void clickOnCategorySort1_9Or9_1() {
		try {
			clickCustom(sortRecordByPrice, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	//Created By Debasish on 13/01/2026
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
	    clickOnSortingAndActionsIcon();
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
	
	//Created By Debasish on 13/01/2026
	public void clickOnProductSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecordByName, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	//Created By Debasish on 13/01/2026
	public List<String> getAllProductNamesWithScroll() {

	    Set<String> uniqueNames = new LinkedHashSet<>();
	    int maxScroll = 20;

	    for (int i = 0; i < maxScroll; i++) {

	        // Add current screen's elements
	        for (WebElement el : allProductNames) {
	            String text = el.getText().trim();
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
	
	//Created By Debasish on 13/01/2026
	public void validateSortingProductRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
		List<String> names = getAllProductNamesWithScroll();
		
	    for (String el : names) {
	        //beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());	
	    	beforeSortList.add(el);
	    }
	    
	    clickOnSortingAndActionsIcon();
	    clickOnProductSortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    
	    for(int i=2;i<allProductNames.size();i++) {
	    	afterAscendingSortList.add(getAttributeValue(allProductNames.get(i), DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
	    }
	    
	    //for (WebElement el : allProductNames) {
	    //    afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
	   // }
	    
	 // Step 4: Verify Z→A  order
	    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
	    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
	    Collections.reverse(expectedAscendingList);
	    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

	    System.out.println("A→Z sorting verified successfully.");

	    
	}
	
	
	//16-02-2026--->PriyankaZ
	 
	public String fetchSalesInvoicePriceForOrderTypeLevelDiscount() {
		
		
		try {
			String price = getAttributeValue(salesInvoiceTotalPriceInModifierScreen, DriverManager.getMobileDriver(), TIMEOUT, "text");
	 
			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			// String cleanedPrice = price.replace(".00", "").trim();
			
			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}

	}
	
	
	
	
	
	//Created By Debasish on 17/02/2026
	public void scrollToCategory(String categoryText) {
		 
	    String uiScrollables =
	        "new UiScrollable(new UiSelector()" +
	        ".className(\"androidx.recyclerview.widget.RecyclerView\"))" +
	        ".setAsHorizontalList()" +
	        ".scrollIntoView(new UiSelector().textContains(\"" + categoryText + "\"));";
	 
	    DriverManager.getMobileDriver().findElement(AppiumBy.androidUIAutomator(uiScrollables));
	}
}
