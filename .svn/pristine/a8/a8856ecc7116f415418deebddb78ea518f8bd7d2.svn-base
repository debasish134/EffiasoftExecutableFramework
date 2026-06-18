package mobilePages.Master.Suppliers;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class SupplierListPage extends WebDriverUtility{
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsDarkSearch']")
	private WebElement searchIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsAddDark']")
	private WebElement addIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIocn;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement supplierPreviewBackIcon;

	@AndroidFindBy(uiAutomator = "new UiSelector().description(\"Navigate up\")")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement backIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Search supplier by name']")
	private WebElement searchBar;
	
	@iOSXCUITFindBy(id="cloud.effiasoft.justbillingstd:id/etSearchView")
	@AndroidFindBy(id ="cloud.effiasoft.justbillingstd:id/etSearchView")
	private WebElement advancePaidSearchBar;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_pay_supplier_advance")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='POS Payment white']")
	private WebElement supplierMassPaymentIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement supplierMassPaymentPopupOkIcon;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Yes\"]")
	private WebElement dueSettelmentYesBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_advance")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsAddWhite']")
	private WebElement advancePaidAddicon;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_net_payable']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"₹ 0.00\"]")
	private WebElement netPaybleTextField;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField")
	private WebElement enterNetPaybleTextField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_advance_paid_save")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='SAVE']")
	private WebElement advancePaidSaveIcon;
	
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/img_back")private WebElement advPaymentBackIcon;
	
	@AndroidFindBy(xpath = "//android.widget.RadioButton[@text='Advance payment']")private
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"POS Radio Off\"])[2]")
	WebElement advancePaymentRadioBtn;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='numberpad enter']")
	private WebElement numpadEnter;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_header")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'ADP/B1')][1]")
	private WebElement advancePaidNo;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement advancePaidBackIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_settlement")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Due Settlement']")
	private WebElement dueSettleMentIcon;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/title']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Supplier Products\"]")	
	private WebElement supplierProducts;
	
	@AndroidFindBy(accessibility = "More Options")	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsMoreMenuDark\"]")
	private WebElement moreOption;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")private WebElement noIconInPopUp;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesIconInPopUp;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_supplier_name")private List<WebElement> AllSuppliersNameInList;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;
	
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive") private WebElement yesBtnOfDelete;
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/headerTxtView")private WebElement remarkHeader;
	@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_remarks\"]")private WebElement remarkTextField;
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement okIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_name")private WebElement searchedProduct;

	
	public SupplierListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnSupplierAddIcon() {
		try {
			clickCustom(addIcon, "New Supplier creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"New Supplier creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier creation add icon",e);
			throw e;
		}
	}
	
	public void clickOnAdvancePaidBackIcon() {
		try {
			clickCustom(advancePaidBackIcon, "AdvancePaid back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier back icon",e);
			throw e;
		}
	}
	
	public void clickOnSupplierSortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIocn, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"sorting And Actions Iocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sorting And Actions Icon",e);
			throw e;
		}
	}
	
	public void clickOnSupplierSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"sort Record clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sort Record",e);
			throw e;
		}
	}
	
	public void clickOnSupplierPreviewBackIcon() {
		try {
			clickCustom(backIcon, "Supplier back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier back icon",e);
			throw e;
		}
	}
	
	public void clickOnSupplierBackIcon() {
		try {
			clickCustom(backIcon, "Supplier back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier back icon",e);
			throw e;
		}
	}

	public void clickOnSupplierSearchIcon() {
		try {
			clickCustom(searchIocn, "Supplier search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier search icon",e);
			throw e;
		}
	}
	
	public void clickOnAdvancePaidSearchIcon() {
		try {
			clickCustom(searchIocn, "Supplier search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier search icon",e);
			throw e;
		}
	}
	
	public void enterDataIntoSupplierSearchBarField(String SupplierNAME) {
		try {
			clearCustom(searchBar, "SupplierName searchbar", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(searchBar, "supplierSearchBar", SupplierNAME, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier Name entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Supplier Name ",e);
			throw e;
		}
	}
	
	public void enterDataIntoAdvancePaidSearchBarField(String SupplierNAME) {
		try {	
			sendKeys(advancePaidSearchBar, "supplierSearchBar", SupplierNAME, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"SupplierMobileNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter SupplierMobileNo ",e);
			throw e;
		}
	}
	
	public void clickOnYesOption() {
		try {
			clickCustom(yesBtnOfDelete, "yes option", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"yes option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click yes option",e);
			throw e;
		}
	}
	
	public void remarkHeaderValidation()
	{
		{
			try {
				String remarkheadertext=getAttributeValue(remarkHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(remarkheadertext, "Remarks");
				BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"remark Header validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed validate remarkHeader validation",e);
				throw e;
			}
			}	
	}
	
	public void enterDataIntoRemarkField(String SupplierName) {
		try {
			sendKeys(remarkTextField, "remarkTextField", SupplierName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter description value ",e);
			throw e;
		}
	}
	
	public void clikOnOkayButton() {
		try {
			clickCustom(okIcon, "customer ok icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"customer ok icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click customer ok icon",e);
			throw e;
		}
	}
	
	public void deletesupplier(String SupplierNAME) {
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+SupplierNAME+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+SupplierNAME+"']"));
		swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		//swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platform);
		BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"supplier swipe happen successfully");
		clickCustom(yesIconInPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"supplier deleted successfully");
	}
	
	public void deleteproduct(String productName) {
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']"));
		swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		//swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platform);
		BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"product swipe happen successfully");
		clickCustom(yesIconInPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product deleted successfully");
	}
	
	/*
	 * public void clickOnSearchedProduct(String productName) {
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath
	 * ("//android.widget.TextView[@text='"+productName+"']")), timeout,
	 * DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(By.xpath(
	 * "//android.widget.TextView[@text='"+productName+"']"));
	 * clickCustom(searchedProduct, "searched product", timeout,
	 * DriverManager.getMobileDriver()); }
	 */
	
	public void clickOnSearchedProduct(String productName) {
		
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + productName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "supplier selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + "-" + "payment mode" + productName + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on supplier '" + productName + "'",
					e);
			throw e;
		}
		
	}
	
	
	public void searchSupplier(String supplierwantToSearch) {
		try {
			//clickCustom(searchIocn, "search icon", timeout, DriverManager.getMobileDriver());
			clearCustom(searchBar, "search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"search icon clicked successfully");
			sendKeys(searchBar, "search bar", supplierwantToSearch, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"search supplier displaying properly");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"search functionality is not working",e);
			throw e;
		}
	}
		
	/*
	 * public void clickOnSearchedSupplier(String SupplierNAME, String PlatformType)
	 * {
	 * 
	 * if(PlatformType.equalsIgnoreCase("android")) { try { By customerLocator =
	 * By.xpath("//android.widget.TextView[@text='"+ SupplierNAME +"']");
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(
	 * customerLocator), timeout, DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(customerLocator);
	 * clickCustom(ele, "searched product", timeout,
	 * DriverManager.getMobileDriver());
	 * BaseTest.getLogger(CustomerListPage.class).info(className+
	 * "-"+"searched Supplier"+SupplierNAME+"clicked successfully"); } catch
	 * (Exception e) { BaseTest.getErrorLogger().error(className+
	 * "-"+"Failed to click on searched Supplier '" + SupplierNAME + "'", e); throw
	 * e; } }
	 * 
	 * else { try { By customerLocator =
	 * By.xpath("//XCUIElementTypeStaticText[@name='"+ SupplierNAME +"']");
	 * waitForElementVisibility(DriverManager.getMobileDriver().findElement(
	 * customerLocator), timeout, DriverManager.getMobileDriver()); WebElement ele =
	 * DriverManager.getMobileDriver().findElement(customerLocator);
	 * clickCustom(ele, "searched spplier", timeout,
	 * DriverManager.getMobileDriver());
	 * BaseTest.getLogger(CustomerListPage.class).info(className+
	 * "-"+"searched Supplier"+SupplierNAME+"clicked successfully"); } catch
	 * (Exception e) { BaseTest.getErrorLogger().error(className+
	 * "-"+"Failed to click on searched Supplier '" + SupplierNAME + "'", e); throw
	 * e; } } }
	 */
	
	public void clickOnSearchedSupplier(String SupplierName, String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{		
	    try {
	    	//WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(10));	    	
	        // Ensure element is found and visible
	        WebElement searchIcon = searchIocn; // or use another locator method
	    	//WebElement searchIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(AppiumBy.id("cloud.effiasoft.justbillingstd:id/action_search")));           
            
	        if (searchIcon != null && searchIcon.isDisplayed()) {
	            searchIcon.click();
	            BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + " - supplier search icon clicked successfully");
	        } else {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - supplier search icon is not visible or is null");
	            // Handle the case where the element is not visible
	        }
	        // Scroll to the supplier after clicking
	       // scrollToElementByText(SupplierName, DriverManager.getMobileDriver());
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click supplier search icon", e);
	        throw e;
	    }
	}
	else {
	}
	}	

	public void clickOnSearchedAdvancePaidRecord(String AdvancePaid,String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='"+ AdvancePaid +"']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"searched Supplier"+AdvancePaid+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched Supplier '" + AdvancePaid + "'", e);
			throw e;
		}
		}
		else
		{
			try {
				By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ AdvancePaid +"']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
				clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(CustomerListPage.class).info(CLASS_NAME+"-"+"searched Supplier"+AdvancePaid+"clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched Supplier '" + AdvancePaid + "'", e);
				throw e;
			}
		}
	}	
	
	public void clickOnSupplierMassPaymemtIcon() {
		try {
			clickCustom(supplierMassPaymentIcon, "Supplier mass payment icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier mass payment icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier mass payment icon",e);
			throw e;
		}
	}
	
	public void clickOnSupplierMassPaymemtPopupOkIcon() {
		try {
			clickCustom(supplierMassPaymentPopupOkIcon, "Supplier mass payment popup Ok icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier mass payment popup Ok icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier mass payment popup Ok icon",e);
			throw e;
		}
	}
	
	public void clickOnDueSettelmentPopupYesBtn() {
		try {
			clickCustom(dueSettelmentYesBtn, "Supplier mass payment popup Ok icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier mass payment popup Ok icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier mass payment popup Ok icon",e);
			throw e;
		}
	}
	
	public void selectPaymentMode(String paymentMode, String PlatformType) {
		
		if (PlatformType.equalsIgnoreCase("android"))
		{
			try {
				scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
				scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
	        	threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By paymentLocator = By.xpath("//android.widget.TextView[@text='" + paymentMode + "']");
	            waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT, DriverManager.getMobileDriver());
	            WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
	            clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(PurchaseBillingPage.class).info("payment mode " + paymentMode + " clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error("Failed to click on payment mode '" + paymentMode + "'", e);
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

	public void tapCustomKeyboardKey(String key) {
	    AppiumDriver driver = DriverManager.getMobileDriver();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    try {
	        WebElement keyboardView = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            AppiumBy.id("cloud.effiasoft.justbillingstd:id/keyboard_view")
	        ));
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
	                case "cross": index = 0; break;
	                case "clr":   index = 1; break;
	                case "enter": index = 2; break;
	                default:
	                    throw new IllegalArgumentException("Unsupported key: " + key);
	            }

	            int specialKeyHeight = height / 3;
	            tapX = startX + leftWidth + (rightWidth / 2);
	            tapY = startY + index * specialKeyHeight + (specialKeyHeight / 2);
	        }

	        performTap(tapX, tapY);
	        BaseTest.getLogger(getClass()).info(CLASS_NAME+"-"+"Tapped key: " + key);

	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to tap key: " + key, e);
	        throw e;
	    }
	}
	
	public void clickOnNumpadEnter() {
		try {
			clickCustom(numpadEnter, "numpadEnter icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"numpadEnter icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click numpadEnter  icon",e);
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
	
	public void clickOnSupplierAdvancepaidAddIcon() {
		try {
			clickCustom(advancePaidAddicon, "Supplier advancePaidAddicon icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier advancePaidAddicon icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier advancePaidAddicon icon",e);
			throw e;
		}
	}
		
	public void enterDataNetPaybleTextField(String netPaybleAmnt) {
		try {
			clearCustom(netPaybleTextField, "suppliernetPaybleAmnt", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(enterNetPaybleTextField, "suppliernetPaybleAmnt", netPaybleAmnt, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"SuppliernetPaybleAmnt value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter SuppliernetPaybleAmnt ",e);
			throw e;
		}
	}
	
	public void clickOnSupplierAdvancepaidSaveIcon() {
		try {
			clickCustom(advancePaidSaveIcon, "Supplier advancePaidSaveicon icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"Supplier advancePaidSaveicon icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier advancePaidSaveicon icon",e);
			throw e;
		}
	}
	
	public void clickOnSupplierAdvancePaymentBackIcon() {
		try {
			clickCustom(advPaymentBackIcon, "advance payment back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"advance payment back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click advance payment back icon",e);
			throw e;
		}
	}
	
	
	
	public void clickOnAdvancePaymentRadioBtn() {
		try {
			clickCustom(advancePaymentRadioBtn, "advancePaymentRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"advancePaymentRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click advancePaymentRadioBtn icon",e);
			throw e;
		}
	}
	
	public String fetchAdvancePaidNo() {
	    try {
	        String price =advancePaidNo.getText();

	        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"PurchaseInvoice price fetched successfully: " + price);
	        return price;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice price fetching failed", e);
	        return null;
	    }
	}
	
	public void clickOnSupplierDueSettlementIcon() {
		try {
			clickCustom(dueSettleMentIcon, " Supplier DueSettleMentIcon icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"New Supplier DueSettleMentIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier DueSettleMentIcon icon",e);
			throw e;
		}
	}
	
	public void enterDataSupplierSearchiconField(String supplierName) throws Exception {
		try {
			sendKeys(searchBar, "search bar", supplierName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(
					CLASS_NAME + "-" + CLASS_NAME + "-" + "Supplier name '" + supplierName + "' entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(
					CLASS_NAME + "-" + CLASS_NAME + "-" + "failed to enter supplier name '" + supplierName + "'",
					e.getMessage());
			throw e;
		}
	}
 
	public void clickSupplier(String supplierName, String Platform) throws Exception {
		if(Platform.equalsIgnoreCase("android"))
		{
		
		try {
			scrollToElementByText(supplierName, DriverManager.getMobileDriver());
			By supplierLocator = By.xpath("//android.widget.TextView[[@text='"+ supplierName +"']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(supplierLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(supplierLocator);
			clickCustom(ele, "supplier", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + "-" + CLASS_NAME + "-" + CLASS_NAME + "-"
					+ "Supplier '" + supplierName + "' selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + CLASS_NAME + "-" + CLASS_NAME + "-"
					+ "failed to select supplier '" + supplierName + "'", e.getMessage());
			throw e;
		}
		}
		else {
			try {
				By supplierLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ supplierName +"']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(supplierLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(supplierLocator);
				clickCustom(ele, "supplier", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + "-" + CLASS_NAME + "-" + CLASS_NAME + "-"
						+ "Supplier '" + supplierName + "' selected successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + CLASS_NAME + "-" + CLASS_NAME + "-"
						+ "failed to select supplier '" + supplierName + "'", e.getMessage());
				throw e;
			}
			
			
		}
	}
	
	public void clickMoreOptions() throws Exception {
		try {
			clickCustom(moreOption, "Supplier more options", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class)
					.info(CLASS_NAME + "-" + CLASS_NAME + "-" + "Supplier more options button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(
					CLASS_NAME + "-" + CLASS_NAME + "-" + "failed to click Supplier more options button", e.getMessage());
			throw e;
		}
	}
	
	public void clickSupplierProducts() throws Exception {
		try {
			// Ensure More Options is clicked first
			clickMoreOptions();
			// Click Supplier Products
			clickCustom(supplierProducts, "Supplier Products", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class)
					.info(CLASS_NAME + "-" + CLASS_NAME + "-" + "Supplier Products clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + CLASS_NAME + "-" + "failed to click Supplier Products",
					e.getMessage());
			throw e;
		}
	}	
	
	public void supplierValidationAfterDelete(String supplier, String platform, boolean shouldExist) {
	    if (platform.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + supplier + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created supplier (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
	                    Assert.assertEquals(actualText, supplier, "Supplier name mismatch after creation!");
	                    BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + " - supplier '" + supplier + "' is displayed as expected.");
	                } else {
	                    Assert.fail("supplier '" + supplier + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted supplier (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + " - supplier '" + supplier + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("supplier '" + supplier + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for supplier: " + supplier, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}
	
	public void productValidationAfterDelete(String product, String platformType, boolean shouldExist) {
	    if (platformType.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By productLocator = By.xpath("//android.widget.TextView[@text='" + product + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(productLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
	                    Assert.assertEquals(actualText, product, "product name mismatch after creation!");
	                    BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + " - product '" + product + "' is displayed as expected.");
	                } else {
	                    Assert.fail("product '" + product + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + " - product '" + product + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Category '" + product + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + product, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}
	
	public void selectSupplierClick(String supplier, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + supplier + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "supplier selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + "-" + "payment mode" + supplier + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on supplier '" + supplier + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}
	
	public void validateSortingSupplierRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
	    for (WebElement el : AllSuppliersNameInList) 
	    {
	        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
	    }
	    clickOnSupplierSortingAndActionIcon();
	    clickOnSupplierSortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    for (WebElement el : AllSuppliersNameInList) 
	    {
	        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
	    }
	    
	 // Step 4: Verify Z→A  order
	    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
	    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
	    Collections.reverse(expectedAscendingList);
	    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

	    System.out.println("A→Z sorting verified successfully.");
//	    clickOnCategorySortingAndActionIcon();
//	    clickOnCategorySortA_ZOrZ_AIcon();
	    
//	    // Step 6: Capture sorted list from UI again
//	    List<String> afterDescendingSortList = new ArrayList<>();
//	    for (WebElement el : AllCategoryNameInList) {
//	        afterDescendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());
//	    }
//
//	    // Step 7: Verify A→Z order
//	    List<String> expectedDescendingList = new ArrayList<>(afterDescendingSortList);
//	   // Collections.reverse(expectedDescendingList);
//	    Collections.sort(expectedDescendingList, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));
//	    Assert.assertEquals(afterDescendingSortList, expectedDescendingList, "Sorting Z→A validation failed!");

	    System.out.println("Z→A sorting verified successfully.");
	    
	}
	
	public void deleteAdvancePaidRecord(String suppliername,String remark, String platformType )
	{
		if(platformType.equalsIgnoreCase("android"))
		{
			try {
				
				By paymentLocator =By.xpath("//android.widget.TextView[@text='" + suppliername + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
				String Suppliernametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(Suppliernametext, suppliername);
				
                swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
                clickOnYesOption();
                remarkHeaderValidation();
                enterDataIntoRemarkField(remark);
                clikOnOkayButton();                 
				BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME + "-" + "payment mode" + suppliername + "clicked successfully");

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + suppliername + "'",e);
					throw e;
				}
				}
	}	
}


	
	

