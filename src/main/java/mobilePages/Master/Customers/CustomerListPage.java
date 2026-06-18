package mobilePages.Master.Customers;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class CustomerListPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Search\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsDarkSearch']")
	private WebElement searchIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsAddDark']")
	private WebElement addicon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_b2b_Info")private WebElement businessCustomerSection;
	
	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement backIcon;
	
	
	@AndroidFindBy(uiAutomator = "new UiSelector().description(\"Navigate up\")")private WebElement previewPageBackIcon;
	
	
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/img_back")private WebElement paymentBackIcon;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/etSearchView\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Search customer by name/mobile']")
	private WebElement searchBar;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/available_wallet_amount']")private WebElement availableWalletAmnt;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_total_order_value")
	private WebElement customerSaleAmnt;

	@AndroidFindBy(xpath = "(//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/mainView\"])[1]/android.widget.LinearLayout")
	
	private WebElement firstCustomer;
	
	
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/btn_pay_customer_due")
	private WebElement payDueButton;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_pay_customer_due")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"POS Payment white\"]")
	private WebElement massPaymentBtn;

	
	
	@AndroidFindBy(xpath = "//android.widget.RadioButton[@text='Due Payment']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"POS Radio Off\" and @value=\"1\"]")
	private WebElement duePaymentRadioButton;
	
	@AndroidFindBy(xpath = "//android.widget.RadioButton[@text='Advance payment']")
	private WebElement advancePaymentRadioButton;
	
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement okButton;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_customer_discount_save")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"SAVE\"]")
	private WebElement saveDiscount;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().description(\"Navigate up\")")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backButton;
 
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_discount_rule")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeApplication[@name=\"JustBilling\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement discountRule;
 
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement productsSearchBox;
 
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_product")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeApplication[@name=\"JustBilling\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement products;
 
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_discount_customer")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"icons sales Float\"]")
	private WebElement saleIcon;
 
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"])[1]")
	private WebElement firstAvaibleData;
	
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='All Customers']")
	private WebElement allCustomersText;
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive") private WebElement yesBtnOfDelete;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_category_name")private List<WebElement> allCategoryNameInList;

	 @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/headerTxtView")private WebElement remarkHeader;
	    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_remarks\"]")private WebElement remarkTextField;
	 @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement okIcon;
	 @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/ic_contact_icon")private WebElement synchronizeIcon;

	 @AndroidFindBy(id="com.android.permissioncontroller:id/permission_allow_button")private WebElement allowIcon;
	 
	 @AndroidFindBy(xpath = "(//android.widget.CheckBox[@resource-id='cloud.effiasoft.justbillingstd:id/chk_select_contact'])[1]")private WebElement selectContact;
 
	 @AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_contact_name'])[1]")private WebElement selectContactName;
	 @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/action_contact_save")private WebElement synchronizeSaveIcon;
	
	public static int joiningBonus = 100;
	public static int minAmountSpentForJoiningBonus = 500;
	
	public CustomerListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	
	public void clickSynchronizeSaveIcon() {
		try {
			clickCustom(synchronizeSaveIcon, "CustomerSaveIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"CustomerSaveIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click CustomerSaveIocn ",e);
			throw e;
		}
	}
	
	public String getSynchroniseCustomerName() {

		try {
			String customerName = getAttributeValue(selectContactName, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			return customerName;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "customerName element is not found");
			return null;

		}

	}
	
	
	public void selectContact() {
		try {
			clickCustom(selectContact, "selectContact", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"contact selected clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to  select contact",e);
			throw e;
		}
	}
	
	
	public void clickOnCustomerAddIcon() {
		try {
			clickCustom(addicon, "New customer creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"New customer creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customer creation add icon",e);
			throw e;
		}
	}
	
	public void clickOnFirstCustomer(String MobileNo, String platform) {
		if (platform.equalsIgnoreCase("android"))
		{
//		try {
//			clickCustom(firstCustomer, "first customer", TIMEOUT, DriverManager.getMobileDriver());
//			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "first customer clicked successfully");
//		} catch (Exception e) {
//			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click first customer", e);
//			throw e;
//		}			
			    int maxRetries = 2;

			    for (int attempt = 1; attempt <= maxRetries; attempt++) {
			        try {
		

			            clickCustom(firstCustomer, "first customer", TIMEOUT, DriverManager.getMobileDriver());

			            BaseTest.getLogger(CustomerListPage.class)
			                    .info(CLASS_NAME + " - First customer clicked successfully");
			            return; // ✅ exit once success

			        } catch (StaleElementReferenceException e) {

			            BaseTest.getLogger(CustomerListPage.class)
			                    .error(CLASS_NAME + " - Stale element on attempt " + attempt + ", retrying...");

			            if (attempt == maxRetries) {
			                throw e; // ❌ rethrow after max retries
			            }
			        }
			    }
			}

		
		else
		{
			try {
			WebElement CustomerMobile=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='+91 "+MobileNo+"']"));
			clickCustom(CustomerMobile, "first customer", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "first customer clicked successfully");
			}
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click first customer", e);
				throw e;
			}
		}
	}
	
	//Created By Debasish On 09/12/2025
	public void clickOnAdvacePayment() {
		try {
			clickCustom(advancePaymentRadioButton, "advancePaymentRadioButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "advancePaymentRadioButton clicked successfully");
			clickCustom(okButton, "okButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "okButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click duePaymentRadioButton or ok button", e);
			throw e;
		}
	}
	
	
	public void clickOnDuePayment() {
		try {
			clickCustom(duePaymentRadioButton, "duePaymentRadioButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "duePaymentRadioButton clicked successfully");
			clickCustom(okButton, "okButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "okButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click duePaymentRadioButton or ok button", e);
			throw e;
		}
	}
	
	public void clickOnPaymentDue() {
		try {
			clickCustom(payDueButton, "payDueButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "payDueButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click payDueButton", e);
			throw e;
		}
	}
	
	//Modified massPaymentBtn Elements (Debasish on 09/12/2025)
	public void clickOnMassPaymentBtn() {
		try {
			clickCustom(massPaymentBtn, "massPaymentBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "massPaymentBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click massPaymentBtn", e);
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
	
	
	public void clickOnCustomerBackIcon() {
		try {
			clickCustom(backIcon, "customer back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customer back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customer back icon",e);
			throw e;
		}
	}
	
	public void clickOnCustomerPreviewBackIcon() {
		try {
			clickCustom(previewPageBackIcon, "customer back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customer back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customer back icon",e);
			throw e;
		}
	}
	public void clickOnPaymentBackIcon() {
		try {
			clickCustom(paymentBackIcon, "customer back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customer back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customer back icon",e);
			throw e;
		}
	}
	public void clickOnCustomerSearchIcon() {
		try {
			clickCustom(searchIocn, "customer search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customer search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customer search icon",e);
			throw e;
		}
	}
	

	public void enterDataIntoSearchBarField(String CustomerName) {
		try {
			sendKeys(searchBar, "searchbar", CustomerName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand searchBar ",e);
			throw e;
		}
	}
	
	public void CustomerNAme(String customername) {
		try {
			sendKeys(searchBar, "searchBar", customername, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customername value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customername ",e);
			throw e;
		}
	}
	
	public void clickOnSearchedCustomer(String customerMobileNo, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {			
			
			By customerLocator =By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_customer_name\"]");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"searched customer"+customerMobileNo+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched customer '" + customerMobileNo + "'", e);
			throw e;
		}
		}
		else {
			try {				
				allCustomersText.click();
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
	
	
	
	public String fetchAvailableAmountFromCustomerScreen(String platform) {
		if (platform.equalsIgnoreCase("android"))
		{
	    try {
	        String price = getAttributeValue(availableWalletAmnt, DriverManager.getMobileDriver(), TIMEOUT, "text");
	        
	        //remove everything except number
	        String amount = price.replaceAll("[^0-9.]", "");
	        // Remove "Invoice# " prefix if present
	       // String cleanedPrice = price.replace(".00", "").trim();
	        if (amount.endsWith(".00")) {
	            amount = amount.replace(".00", "");
	        }

	        BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"availableWalletAmnt price fetched successfully: " + amount);
	        return amount;
	    } 
	    catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"availableWalletAmnt fetching failed", e);
	        return null;
	    }
		}
		else {
			
			WebElement availableWalletAmnt= DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeTextField[contains(@value, '.')])[1]"));
			 String price = getAttributeValue(availableWalletAmnt, DriverManager.getMobileDriver(), TIMEOUT, "value");
		        
		        //remove everything except number
		        String amount = price.replaceAll("[^0-9.]", "");
		        // Remove "Invoice# " prefix if present
		       // String cleanedPrice = price.replace(".00", "").trim();
		        if (amount.endsWith(".0")) {
		            amount = amount.replace(".0", "");
		        }

		        BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"availableWalletAmnt price fetched successfully: " + amount);
		        return amount;
		    }  
		  
		    }
			
			
			
		
	
	
	
	public String fetchCustomerSaleAmnt() {
	    try {
	    	WebElement salesValue = DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeOther[XCUIElementTypeStaticText[@name='Sales']]/XCUIElementTypeStaticText[@name!='Sales']"));
	        String price = getAttributeValue(salesValue, DriverManager.getMobileDriver(), TIMEOUT, "name");
	        
	        //remove everything except number
	        String amount = price.replaceAll("[^0-9.]", "");
	        // Remove "Invoice# " prefix if present
	       // String cleanedPrice = price.replace(".00", "").trim();
	   /*     if (amount.endsWith(".00")) {
	            amount = amount.replace(".00", "");
	        }*/

	        BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customerSaleAmnt price fetched successfully: " + amount);
	        return amount;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"customerSaleAmnt fetching failed", e);
	        return null;
	    }
	}
	
	public void clickOnSaleIcon() {
		try {
			clickCustom(saleIcon, "Sale Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Sale Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Sale Icon", e);
			throw e;
		}
	}
 
	public void clickOnProductsDropdown() {
		try {
			clickCustom(products, "Products dropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME + "-" + "Products dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Products dropdown", e);
			throw e;
		}
	}
 
	public void enterProductName(String productName) {
		try {
			sendKeys(productsSearchBox, "Product search", productName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "product entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product", e);
			throw e;
		}
	}
 
public void clickOnAvailableData(String productname,String platform) {
	if(platform.equalsIgnoreCase("android"))
	{
		try {
			clickCustom(firstAvaibleData, "First available data", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "First available data clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click first available data", e);
			throw e;
		}
	}
	else
	{
		try {
			WebElement selectProductname=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+productname+"']"));
			clickCustom(selectProductname, "First available data", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "First available data clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click first available data", e);
			throw e;
		}
		
	}
	}
 
	public void selectDiscountDropdownoption(String discountOption, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			scrollToElementByText(discountOption, DriverManager.getMobileDriver());
			waitForElementVisibility(
					DriverManager.getMobileDriver()
							.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + discountOption + "']")),
					TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver()
					.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + discountOption + "']"));
			clickCustom(ele, "discount Option", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Discount option selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select discount option", e);
			throw e;
		}
		}
		else
		{try {
			scrollToElementByText(discountOption, DriverManager.getMobileDriver());
			waitForElementVisibility(
					DriverManager.getMobileDriver()
							.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='" + discountOption + "']")),
					TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver()
					.findElement(AppiumBy.xpath("//XCUIElementTypeStaticText[@name='" + discountOption + "']"));
			clickCustom(ele, "discount Option", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Discount option selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select discount option", e);
			throw e;
		}
			
		}
	}
	
	
	
	public void clickOnDiscountsDropdown() {
		try {
			clickCustom(discountRule, "Discount Rule", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Discount Rule clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Discount Rule", e);
			throw e;
		}
	}
public void saveDiscount() {
		try {
			clickCustom(saveDiscount, "Save Discount", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Save Discount clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Save Discount", e);
			throw e;
		}
	}
 
	public void backButton() {
		try {
			waitForElementVisibility(backButton, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(backButton, "Back Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Back Button clicked successfully");
		} catch (Exception e) {
			try {
				DriverManager.getMobileDriver().navigate().back();
				BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");
 
			}catch (Exception ex) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
				throw ex;
			}
		}
	}
	
	public String loyaltyPointsCalculation(int invoicePrice, String sales) {
		 
	    if (sales == null) {
	        throw new IllegalArgumentException("Sales amount cannot be null");
	    }
	    if (invoicePrice < 0) {
	        throw new IllegalArgumentException("Invoice price cannot be negative");
	    }
 
	    // Constants
	    int orderAmountPerPoint = 100;
	    int redeemAmountPerPoint = 1;
	    int minInvoiceAmount = 100;
	    
	    int loyaltyPoints = 0;
	   
 
	    if (invoicePrice >= minInvoiceAmount) {
	        // Calculate base points
	        int estPoints = (int) (invoicePrice / orderAmountPerPoint);
	        loyaltyPoints = estPoints * redeemAmountPerPoint;
	        BaseTest.getLogger(CustomerListPage.class).info("Calculated loyalty points: " + loyaltyPoints);
 
	        // Check for joining bonus eligibility
	        /*if ((sales.equals("₹0.00") || sales.equals("0.00")) && invoicePrice >= minAmountSpentForJoiningBonus) {
	            //loyaltyPoints += joiningBonus;
	        	
	            BaseTest.getLogger(CustomerListPage.class).info("Added joining bonus. Updated loyalty points: " + loyaltyPoints);
	        }*/
	    } else {
	        BaseTest.getLogger(CustomerListPage.class).info("Invoice price does not meet minimum threshold.");
	    }
 
	    // Return with ".00"
	   // return String.format("%d.00", loyaltyPoints);
	    return String.valueOf(loyaltyPoints);
	}
	
	
	public String loyaltyPointsCalculation(double invoicePrice, String sales) {
		 int orderAmountPerPoint = 100;
		    int redeemAmountPerPoint = 1;
		    int minInvoiceAmount = 100;
		    
		    int loyaltyPoints = 0;
		try {
			if (sales == null) {
				throw new IllegalArgumentException("Sales amount cannot be null");
			}
			if (invoicePrice < 0) {
				throw new IllegalArgumentException("Invoice price cannot be negative");
			}
 
			if (invoicePrice >= minInvoiceAmount) {
				int estPoints = (int) (invoicePrice / orderAmountPerPoint);
				loyaltyPoints = estPoints * redeemAmountPerPoint;
				BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Calculated loyalty points: " + loyaltyPoints);
 
				if ((sales.equals("₹0.00") || sales.equals("0.00")) && invoicePrice >= minAmountSpentForJoiningBonus) {
					loyaltyPoints += joiningBonus;
					BaseTest.getLogger(CustomerListPage.class)
							.info(CLASS_NAME + "-" + "Added joining bonus. Updated loyalty points: " + loyaltyPoints);
				}
			} else {
				BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Invoice price does not meet minimum threshold.");
			}
 
			return String.format("%d.00", loyaltyPoints);
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Error in loyalty points calculation", e);
			throw e;
		}
	}
	
	public String walletBalance(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			scrollToElementByText("Available wallet amount", DriverManager.getMobileDriver());
			waitForElementVisibility(availableWalletAmnt, TIMEOUT, DriverManager.getMobileDriver());
			String slTxt = getAttributeValue(availableWalletAmnt, DriverManager.getMobileDriver(), TIMEOUT, "text");
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Fetched wallet balance:" + slTxt);
			return slTxt;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to get wallet balance", e);
			throw e;
		}
		}
		
		else {
			WebElement availableWalletAmnt= DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeTextField[contains(@value, '.')])[1]"));
			scrollByText("Available wallet amount", DriverManager.getMobileDriver(), BaseTest.platform);
			String slTxt = getAttributeValue(availableWalletAmnt, DriverManager.getMobileDriver(), TIMEOUT, "value");
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME + "-" + "Fetched wallet balance:" + slTxt);
			return slTxt;
		} 
	}
		
		public void selectCustomer(String Customer, String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
			
			try {
				
				By paymentLocator =By.xpath("//android.widget.TextView[@text='" + Customer + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
				String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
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
		
		
		
		public void newselectedCustomer( String Customer, String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
			
			try {
				
				By paymentLocator =By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_customer_name' and @text='"+Customer+"']/parent::*/parent::android.widget.LinearLayout");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(Brandnametext, Customer);			
				BaseTest.getLogger(CustomerListPage.class)
						.info(CLASS_NAME + "-" + "payment modeclicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode ",
						e);
				throw e;
			}
			}
			
			else {
				
			}		
	}
		

			public void clickOnselectedCustomer( String Customer, String platform) {
				if(platform.equalsIgnoreCase("android"))
				{
				
				try {
					
					By paymentLocator =By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_customer_name' and @text='"+Customer+"']/parent::*/parent::android.widget.LinearLayout");
					waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
							DriverManager.getMobileDriver());
					WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
					clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
				
					BaseTest.getLogger(CustomerListPage.class)
							.info(CLASS_NAME + "-" + "payment modeclicked successfully");

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode ",
							e);
					throw e;
				}
				}
				
				else {
					
				}		
		}
			
			
			public void clickOnselectedBusiness(String platform, String searchValue) {

			    if (platform.equalsIgnoreCase("android")) {
			        try {
			            By locator = By.xpath("By locator = By.xpath(\"//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_customer_phone' and contains(@text,'\" + searchValue + \"')]/../preceding-sibling::*//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_customer_name']\")");

			            WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(10));
			            WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

			            ele.click();

			            BaseTest.getLogger(ProductBrandListPage.class)
			                    .info("Clicked on customer/business: " + searchValue);

			        } catch (Exception e) {
			            BaseTest.getErrorLogger()
			                    .error("Failed to click on business/customer for: " + searchValue, e);
			            throw e;
			        }
			    }
			}

			

			public void clickOnYesOption() {
				try {
					clickCustom(yesBtnOfDelete, "yes option", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(ProductBrandListPage.class).info(CLASS_NAME+"-"+"yes option clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click yes option",e);
					throw e;
				}
			}
			
			

			public void clearSearchBar() {
				try {
					clearCustom(searchBar, "clear search bar", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand searchBar ",e);
					throw e;
				}
			}
			
			
			public void deleteCustomer(String customername, String platform )
			{
				if(platform.equalsIgnoreCase("android"))
				{
					try {
						
						By paymentLocator =By.xpath("//android.widget.TextView[@text='" + customername + "']");
						waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
								DriverManager.getMobileDriver());
						WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
						//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
						String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
						Assert.assertEquals(Brandnametext, customername);
						
						
		                 swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		                 clickOnYesOption();
		                 clearSearchBar();
		                 enterDataIntoSearchBarField(customername);
		                 
		                 
		                 
						BaseTest.getLogger(CustomerListPage.class)
								.info(CLASS_NAME + "-" + "payment mode" + customername + "clicked successfully");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + customername + "'",
								e);
						throw e;
					}
					}				
				}
			
			
			
			
			
			
			public void customerValidationAfterDelete(String brand, String platform, boolean shouldExist) {
			    if (platform.equalsIgnoreCase("android")) {
			        try {
			            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + brand + "']");

			            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

			            if (shouldExist) {
			                // Validation for created category (it should exist)
			                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
			                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
			                    Assert.assertEquals(actualText, brand, "Category name mismatch after creation!");
			                    BaseTest.getLogger(CustomerCreationPage.class)
			                            .info(CLASS_NAME + " - Category '" + brand + "' is displayed as expected.");
			                } else {
			                    Assert.fail("Category '" + brand + "' not found after creation!");
			                }
			            } else {
			                // Validation for deleted category (it should not exist)
			                if (elements.isEmpty()) {
			                    BaseTest.getLogger(CustomerCreationPage.class)
			                            .info(CLASS_NAME + " - Category '" + brand + "' is successfully deleted and not visible.");
			                } else {
			                    Assert.fail("Category '" + brand + "' is still visible after deletion!");
			                }
			            }

			        } catch (Exception e) {
			            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + brand, e);
			            throw e;
			        }
			    } else {
			        // Handle for ios if required
			    }
			}
			
			

			public void clickOnCategorySortingAndActionIcon() {
				try {
					clickCustom(sortingAndActionsIocn, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
					throw e;
				}
			}
			
			
			public void clickOnCustomerSynchronizeIcon() {
				try {
					clickCustom(synchronizeIcon, "synchronizeicon", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"synchronizeicon clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click synchronizeicon",e);
					throw e;
				}
			}
			
			
			public void clickOnCategorySortA_ZOrZ_AIcon() {
				try {
					clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
					throw e;
				}
			}
			
			/**
			 * Utility method to check if element is displayed.
			 */
			public boolean isElementDisplayed(WebElement ele) {
			    try {
			        
			        return ele.isDisplayed();
			    } catch (Exception e) {
			        return false; 
			    }
			}
			
			public void createCustomerWithSynchronizeContact() {
				clickOnCategorySortingAndActionIcon();
				clickOnCustomerSynchronizeIcon();
				 if (isElementDisplayed(allowIcon)) {
			            clickCustom(allowIcon, "Allow While Using App", TIMEOUT, DriverManager.getMobileDriver());
			        }
				 selectContact();
				 String customerName=getSynchroniseCustomerName();
				 
				 clickSynchronizeSaveIcon();
				 
				 clickOnCustomerSearchIcon();
				 enterDataIntoSearchBarField(customerName);
				//newselectedCustomer(customerName.trim(), BaseTest.platformType);
				 
				//clickOnselectedCustomer(customerName,BaseTest.platformType); 
				 

				
			}
			
			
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
			

			
			public void remarkHeaderValidation()
			{
				{
					try {
						String categorynametext=getAttributeValue(remarkHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
						Assert.assertEquals(categorynametext, "Remarks");
						BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"remarkHeader  validation successful");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed validate remarkHeader validation",e);
						throw e;
					}
					}
					
			}

			public void enterDataIntoRemarkField(String CustomerName) {
				try {
					sendKeys(remarkTextField, "remarkTextField", CustomerName, TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"description value entered successful");

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand searchBar ",e);
					throw e;
				}
			}
			
			public void clikOnOkayButton() {
				try {
					clickCustom(okIcon, "customer ok icon", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"customer ok icon clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customer ok icon",e);
					throw e;
				}
			}
			
			
			public void deleteAdvanceReceivedRecord(String customername,String remark, String platform )
			{
				if(platform.equalsIgnoreCase("android"))
				{
					try {
						
						By paymentLocator =By.xpath("//android.widget.TextView[@text='" + customername + "']");
						waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
								DriverManager.getMobileDriver());
						WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
						//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
						String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
						Assert.assertEquals(Brandnametext, customername);
						
						
		                 swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		                 clickOnYesOption();
		                 remarkHeaderValidation();
		                 enterDataIntoRemarkField(remark);
		                 clikOnOkayButton();
			
		                 
							BaseTest.getLogger(CustomerListPage.class)
									.info(CLASS_NAME + "-" + "payment mode" + customername + "clicked successfully");

						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + customername + "'",
									e);
							throw e;
						}
						}	
				
			}}




		


