package mobilePages.Transaction.Expenses;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ExpensesCreationPage extends WebDriverUtility{
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	//backicon
	@AndroidFindBy(accessibility = "Navigate up")private WebElement backIcon;
	
	//Ledger dropdown
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Ledger']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Ledger\"]")
	private WebElement ledgerHeader;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Ledger']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement ledgerDropdown;
	
	
	@AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"]")
	private WebElement searchedLedgerName;
	
	@AndroidFindBy(xpath= "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/search_box\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement searchBar;
	
	//Payment To 
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Payment To\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"Payment To\"]")	
	private WebElement paymentToHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_expense_payment_to']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[4]/XCUIElementTypeTextField")
	private WebElement paymentToTextField;

	
	//Amount
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Amount']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Amount']")	
		private WebElement amountHeader;
		
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_expense_amount']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[7]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeTextField")	
		private WebElement amountTextField;
		
		//Tax1 dropdown
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax 1']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Tax 1']")
		private WebElement tax1Header;
		
		@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Tax 1']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[10]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton")
		private WebElement tax1Dropdown;
		
		//created by Harika (29-12-2025)
		@AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"]")
		private WebElement searchedTax1Name;
		
		//Tax2 dropdown
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax 2']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Tax 2']")
		private WebElement tax2Header;
		
		@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Tax 2']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[11]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton")
		private WebElement tax2Dropdown;
		
		
		//Tax3 dropdown
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax 3']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Tax 3']")
        private WebElement tax3Header;
		
		@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_tax_id3']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[12]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton")
		private WebElement tax3Dropdown;
		
		//Created by Harika on 29th dec 2025
		
		@AndroidFindBy(xpath= "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"TDS\"]") private WebElement tds_Header;

		
		@AndroidFindBy(xpath= "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_expense_tds\"]") private WebElement tds_Field;
		
		
		//State Dropdown
		@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_state_of_supply']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeImage[@name='IconsDropDownDark'])[8]")
		private WebElement stateDropdown;
		
		//GSTIN
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='GSTIN']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='GSTIN']")
		private WebElement gstin_Header;
		
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_gst_no']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[16]/XCUIElementTypeTextField")
		private WebElement gstinTextField;

		
		//Details
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Details']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Details']")
		private WebElement detailsHeader;
		
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_expense_details']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Details']")
		private WebElement xetailsTextField;
		
		//Harika (24th Dec 2025)
		
		@AndroidFindBy(xpath= "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/text\" and @text=\"Proceed\"]")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='forward white']")
        private WebElement proceedBtn;
		
		//created by Harika(30-12-2025)
		
		@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/text\" and @text=\"OK\"]") private WebElement okBtn;


		//Image icon
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/img_expense")private WebElement imageIcon;
		@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='android:id/text1' and @text='Gallery']")private WebElement galaryIcon;
		@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='com.miui.gallery:id/pick_num_indicator'])[1]")private WebElement firstImage;
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Camera']")private WebElement cameraIcon;
		
		@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")private WebElement permissionForImageIcon;
		@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")private WebElement allowPermissionForImageIcon;

		//Expense Date icon
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imageButton")
		private WebElement expenseDateCalanderIcon;
		
		@AndroidFindBy(id = "android:id/button1")
		private WebElement calanderPoupOkIcon;
		
	public ExpensesCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	
	//Created By debasish on 21/01/2026
		private void handlePermissionsIfPresent() {
		    try {
		        if (isElementDisplayed(permissionForImageIcon)) {
		            clickCustom(permissionForImageIcon, "Allow While Using App", TIMEOUT, DriverManager.getMobileDriver());
		        }

		        if (isElementDisplayed(allowPermissionForImageIcon)) {
		            clickCustom(allowPermissionForImageIcon, "Allow All App", TIMEOUT, DriverManager.getMobileDriver());
		        }

		    } catch (Exception e) {
		        // Permission dialog not shown → safe to ignore
		    }
		}
	
	
public void ledgerHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(ledgerHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "Ledger");
			BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"LedgerHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"LedgerHeader validation fail",e);
			throw e;
		}
		
	}

public void clickLedgerropdown() {
	try {
		clickCustom(ledgerDropdown, "tax1Dropdown", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info("tax1 Dropdown  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error("failed to click  tax1 dropdown ",e);
		throw e;
	}
}
	
	
	
	
	public void enterDataIntoLedgerSearchBaar(String productName) {
	    try {
	        
	        sendKeys(searchBar, "searchbar", productName, TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"productName value entered successfully");
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to enter productName: " + e);
	        throw e;
	    }
	}
	
	
//	public void SelectSearchedLedger(String LedgerName) {
//		try {
//			By customerLocator = By.xpath("//android.widget.TextView[@name='"+ LedgerName +"']");
//			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), timeout, DriverManager.getMobileDriver());
//			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
//			clickCustom(ele, "searched product", timeout, DriverManager.getMobileDriver());
//			BaseTest.getLogger(ExpensesCreationPage.class).info(className+"-"+"searched Supplier"+LedgerName+"clicked successfully");
//		} catch (Exception e) {
//			BaseTest.getErrorLogger().error(className+"-"+"Failed to click on searched Supplier '" + LedgerName + "'", e);
//			throw e;
//		}
//	}
//	
//	
	public void SelectSearchedLedger(String LedgerName) {
		try {
			clickCustom(searchedLedgerName, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"searched Supplier"+LedgerName+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched Supplier '" + LedgerName + "'", e);
			throw e;
		}
	}
	
public void paymentToHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(paymentToHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Payment To");
			BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"PaymentToHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"PaymentToHeader validation fail",e);
			throw e;
		}
		
	}


 public void enterDataIntoPaymentToField(String PaymentTo) {
	try {
		sendKeys(paymentToTextField, "PaymentTo", PaymentTo, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"PaymentTo value entered successful");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter PaymentTo value",e);
		throw e;
	}
}
 
 
 public void amountHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(amountHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "Amount");
			BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"AmountHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"AmountHeader validation fail",e);
			throw e;
		}
		
	}


public void enterDataIntoAmountField(String Amount) {
	try {
		sendKeys(amountTextField, "Amount", Amount, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"Amount value entered successful");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Amount value",e);
		throw e;
	}
}
	
	
public void tax1HeaderValidation() {
	
	try {
		String categorynametext=getAttributeValue(tax1Header, DriverManager.getMobileDriver(), TIMEOUT, "name");
		Assert.assertEquals(categorynametext, "Tax 1");
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"Tax1Header  validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Tax1Header validation fail",e);
		throw e;
	}
	
}


public void clicktax1Dropdown() {
	try {
		clickCustom(tax1Dropdown, "tax1Dropdown", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info("tax1 Dropdown  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error("failed to click  tax1 dropdown ",e);
		throw e;
	}
}



//public void SelectSearchedTax1(String TaxName) {
//	
//	//if (platform.equalsIgnoreCase("Android")) {
//		
//		try {
//			By TaxNameLocator = By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"]"+ TaxName +"']");
//			waitForElementVisibility(DriverManager.getMobileDriver().findElement(TaxNameLocator), timeout, DriverManager.getMobileDriver());
//			WebElement ele = DriverManager.getMobileDriver().findElement(TaxNameLocator);
//			clickCustom(ele, "searched Tax", timeout, DriverManager.getMobileDriver());
//			BaseTest.getLogger(ExpensesCreationPage.class).info(className+"-"+"searched Taxname"+TaxName+"clicked successfully");
//		} catch (Exception e) {
//			BaseTest.getErrorLogger().error(className+"-"+"Failed to click on searched Taxname '" + TaxName + "'", e);
//			throw e;
//	}
//	
//	}
//	
//	else
//	{
//	try {
//		By TaxNameLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ TaxName +"']");
//		waitForElementVisibility(DriverManager.getMobileDriver().findElement(TaxNameLocator), timeout, DriverManager.getMobileDriver());
//		WebElement ele = DriverManager.getMobileDriver().findElement(TaxNameLocator);
//		clickCustom(ele, "searched product", timeout, DriverManager.getMobileDriver());
//		BaseTest.getLogger(ExpensesCreationPage.class).info(className+"-"+"searched Supplier"+TaxName+"clicked successfully");
//	} catch (Exception e) {
//		BaseTest.getErrorLogger().error(className+"-"+"Failed to click on searched Supplier '" + TaxName + "'", e);
//		throw e;
//	}
//}
	
//}

// created by harika (29-12-2025)

public void SelectSearchedTax1(String TaxName) {
	try {
		clickCustom(searchedTax1Name, "searched product", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"searched Supplier"+TaxName+"clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched Supplier '" + TaxName + "'", e);
		throw e;
	}
}
	

public void tax2HeaderValidation() {
	
	try {
		String categorynametext=getAttributeValue(tax2Header, DriverManager.getMobileDriver(), TIMEOUT, "name");
		Assert.assertEquals(categorynametext, "Tax 2");
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"Tax2Header  validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Tax2Header validation fail",e);
		throw e;
	}
	
}


public void clicktax2Dropdown() {
	try {
		clickCustom(tax2Dropdown, "tax2Dropdown", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"tax2 Dropdown  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  tax2 dropdown ",e);
		throw e;
	}
}


public void selecttax2Dropdownoption(String tax2Option) {
	scrollToElementByText(tax2Option, DriverManager.getMobileDriver());
	waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+tax2Option+"']")), TIMEOUT, DriverManager.getMobileDriver());
	WebElement ele = DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+tax2Option+"']"));
	clickCustom(ele, "tax2 Option", TIMEOUT, DriverManager.getMobileDriver());
}


public void tax3HeaderValidation() {
	
	try {
		String categorynametext=getAttributeValue(tax3Header, DriverManager.getMobileDriver(), TIMEOUT, "text");
		Assert.assertEquals(categorynametext, "Tax 3");
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"Tax3Header  validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Tax3Header validation fail",e);
		throw e;
	}
	
}


public void clicktax3Dropdown() {
	try {
		clickCustom(tax3Dropdown, "tax3Dropdown", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"tax3 Dropdown  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  tax3 dropdown ",e);
		throw e;
	}
}


public void selecttax3Dropdownoption(String tax3Option) {
	scrollToElementByText(tax3Option, DriverManager.getMobileDriver());
	waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+tax3Option+"']")), TIMEOUT, DriverManager.getMobileDriver());
	WebElement ele = DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+tax3Option+"']"));
	clickCustom(ele, "tax3 Option", TIMEOUT, DriverManager.getMobileDriver());
}

//Created by Harika on 29th Dec 2025

public void TDSHeaderValidation() {
	
	try {
		String categorynametext=getAttributeValue(tds_Header, DriverManager.getMobileDriver(), TIMEOUT, "text");
		Assert.assertEquals(categorynametext, "TDS");
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"TDSHeader  validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"TDSHeader validation fail",e);
		throw e;
	}
	
}

public void enterDataIntoTDSField(String TDS) {
	try {
		sendKeys(tds_Field, "TDS", TDS, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"TDS value entered successful");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter TDS value",e);
		throw e;
	}
}

public void clickStateDropdown() {
	try {
		clickCustom(stateDropdown, "StateDropdown", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"State Dropdown  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  State dropdown ",e);
		throw e;
	}
}

public void enterDataIntoStateSearchBaar(String productName) {
    try {
        
        sendKeys(searchBar, "searchbar", productName, TIMEOUT, DriverManager.getMobileDriver());
        BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"productName value entered successfully");
    } catch (Exception e) {
        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to enter productName: " + e);
        throw e;
    }
}
public void selectStateDropdownoption(String StateOption) {
	scrollToElementByText(StateOption, DriverManager.getMobileDriver());
	waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+StateOption+"']")), TIMEOUT, DriverManager.getMobileDriver());
	WebElement ele = DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+StateOption+"']"));
	clickCustom(ele, "state", TIMEOUT, DriverManager.getMobileDriver());
}
	
	
//public void selectStateDropdownoption(String StateOption) {
//	try {
//		clickCustom(stateDropdown, "state select", timeout, DriverManager.getMobileDriver());
//		BaseTest.getLogger(ExpensesCreationPage.class).info(className+"-"+"select state "+StateOption+"clicked successfully");
//	} catch (Exception e) {
//		BaseTest.getErrorLogger().error(className+"-"+"Failed to click on searched Supplier '" + StateOption + "'", e);
//		throw e;
//	}
//}

public void gstinHeaderValidation() {
	
	try {
		String categorynametext=getAttributeValue(gstin_Header, DriverManager.getMobileDriver(), TIMEOUT, "text");
		Assert.assertEquals(categorynametext, "GSTIN");
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"GSTINHeader  validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"GSTINHeader validation fail",e);
		throw e;
	}
	
}


public void enterDataIntoGSTINField(String GSTIN) {
try {
	sendKeys(gstinTextField, "GSTINtextField", GSTIN, TIMEOUT, DriverManager.getMobileDriver());
	BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"GSTINtextField value entered successful");

} catch (Exception e) {
	BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTINtextField value",e);
	throw e;
}
}



	
public void detailsHeaderValidation() {
	
	try {
		String categorynametext=getAttributeValue(detailsHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
		Assert.assertEquals(categorynametext, "Details");
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"DetailsHeader  validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"DetailsHeader validation fail",e);
		throw e;
	}
	
}


public void enterDataIntoDetailsField(String details) {
try {
	sendKeys(xetailsTextField, "DetailstextField", details, TIMEOUT, DriverManager.getMobileDriver());
	BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"DetailstextField value entered successful");

} catch (Exception e) {
	BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter DetailstextField value",e);
	throw e;
}
}
	

public void clickProceedBtn() {
	try {
		clickCustom(proceedBtn, "ProceedBtn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"ProceedBtn  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  ProceedBtn ",e);
		throw e;
	}
}

//created by Harika (30-12-2025)
public void clickXicon() {
	try {
		clickCustom(proceedBtn, "ProceedBtn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"ProceedBtn  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  ProceedBtn ",e);
		throw e;
	}
}

public void clickOKBtn(String Okbtn) {
	try {
		clickCustom(okBtn, "OKBtn", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"OKBtn  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  OKBtn ",e);
		throw e;
	}
}

public void clickBackIcon() {
	try {
		clickCustom(backIcon, "backicon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"backicon  clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  backicon ",e);
		throw e;
	}
}
		
//Created By Debasish on 21/01/2026
/**
 * Utility method to check if element is displayed.
 */
public boolean isElementDisplayed(WebElement ele) {
	try {

		return ele.isDisplayed();
	} catch (Exception e) {
		return false; // Element not found or not visible
	}
}





	public void uploadImageFromGallery() {
	   // AppiumDriver driver = DriverManager.getMobileDriver(); // your driver setup

	    try {
	        // 1. Click the camera icon
	        //WebElement cameraIcon = driver.findElement(By.id("your.package.id:id/camera_icon"));
	       // cameraIcon.click();
	    	handlePermissionsIfPresent();
	    	
			clickCustom(imageIcon, "ImageIcon Option", TIMEOUT, DriverManager.getMobileDriver());
			
			


	        // 2. Wait and click "Gallery" option
//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	        WebElement galleryOption = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='Gallery']")));
//	        galleryOption.click();
			
			clickCustom(galaryIcon, "GalaryIcon Option", TIMEOUT, DriverManager.getMobileDriver());


	        // 3. Select an image (first image in gallery)
//	        WebElement firstImage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.ImageView)[1]")));
//	        firstImage.click();
			clickCustom(firstImage, "FirstImage", TIMEOUT, DriverManager.getMobileDriver());


	        // 4. Confirm/OK/Done button (may differ by device)
	       // WebElement doneButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.android.gallery3d:id/action_done")));
	       // doneButton.click();

	      //  System.out.println("Image uploaded successfully from Gallery");
			BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME+"-"+"Image uploaded successfully from Gallery");

	    } catch (Exception e) {
	        e.printStackTrace();
	       // System.out.println("Failed to upload image from Gallery");
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to upload image from Gallery",e);
	        throw e;
	    }
	}
	
	
	/*public void uploadImageFromCamera() {
	    AppiumDriver driver = DriverManager.getMobileDriver(); // your driver setup

	    try {
	        // 1. Click the camera icon
	        driver.findElement(By.id("your.package.id:id/camera_icon")).click();

	        // 2. Choose Camera option
	        driver.findElement(By.xpath("//android.widget.TextView[@text='Camera']")).click();

	        // 3. Take picture (tap shutter)
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement shutter = wait.until(ExpectedConditions.elementToBeClickable(By.id("com.android.camera:id/shutter_button")));
	        shutter.click();

	        // 4. Tap OK / Done / Check button
	        WebElement doneButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("com.android.camera:id/done_button")));
	        doneButton.click();

	        System.out.println("Image uploaded from Camera");

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("Failed to upload image from Camera");
	    }
	}*/
	
	public void selectPaymentMode(String paymentMode) {
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + paymentMode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME+"-"+"payment mode"+paymentMode+"clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on payment mode '" + paymentMode + "'", e);
			throw e;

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
	
public void createExpensesWithAllDetails(String ledgerdropdownoption,String paymentTo,String amount,String tax1,String tax2, 
		String tax3,String TDS,String state,String gstin,String details,String paymentmode,String key) {
	
	             ledgerHeaderValidation();
	            clickLedgerropdown();
				enterDataIntoLedgerSearchBaar(ledgerdropdownoption);
				SelectSearchedLedger(ledgerdropdownoption);
		
		paymentToHeaderValidation();
		
		enterDataIntoPaymentToField(paymentTo);
		
		
		amountHeaderValidation();
		enterDataIntoAmountField(amount);
		
		scrollToElementByText("Attachment", DriverManager.getMobileDriver());

		
		//tax1HeaderValidation();
		clicktax1Dropdown();
		enterDataIntoLedgerSearchBaar(tax1);
		SelectSearchedTax1(tax1);
		
		tax2HeaderValidation();
		clicktax2Dropdown();
		enterDataIntoLedgerSearchBaar(tax2);
		SelectSearchedTax1(tax2);
				
		tax3HeaderValidation();
		clicktax3Dropdown();
		enterDataIntoLedgerSearchBaar(tax3);
		SelectSearchedTax1(tax3);
		
		TDSHeaderValidation();
		enterDataIntoTDSField(TDS);
				
		clickStateDropdown();
		enterDataIntoLedgerSearchBaar(state);
		selectStateDropdownoption(state);
		
		gstinHeaderValidation();
		enterDataIntoGSTINField(gstin);
		
		scrollToElementByText("Attachment", DriverManager.getMobileDriver());
		
		detailsHeaderValidation();
		enterDataIntoDetailsField(details);
		
		uploadImageFromGallery();
		
		clickProceedBtn();
		
		selectPaymentMode(paymentmode);
		
		tapCustomKeyboardKey(key);

		
	}

//Harika D
//24th Dec 2025

public void createExpensesWithMandatoryDetails(String ledgerdropdownoption,String paymentTo,String amount,String details,String paymentmode,String key) {
	
	             ledgerHeaderValidation();
	            clickLedgerropdown();
				enterDataIntoLedgerSearchBaar(ledgerdropdownoption);
				SelectSearchedLedger(ledgerdropdownoption);
		
		paymentToHeaderValidation();
		
		enterDataIntoPaymentToField(paymentTo);
		
		amountHeaderValidation();
		enterDataIntoAmountField(amount);
		
		
		scrollToElementByText("Attachment", DriverManager.getMobileDriver());

		
		detailsHeaderValidation();
		enterDataIntoDetailsField(details);
		
		
		clickProceedBtn();
		
		selectPaymentMode(paymentmode);
		
		tapCustomKeyboardKey(key);

		
	}

//created by Harika (30-12-2025)

public void createdueExpensesWithMandatoryDetails(String ledgerdropdownoption,String paymentTo,String amount,String details,String paymentmode,String key) {
	
	             ledgerHeaderValidation();
	            clickLedgerropdown();
				enterDataIntoLedgerSearchBaar(ledgerdropdownoption);
				SelectSearchedLedger(ledgerdropdownoption);
		
		paymentToHeaderValidation();
		
		enterDataIntoPaymentToField(paymentTo);
		
		amountHeaderValidation();
		
		enterDataIntoAmountField(amount);
		
		
		scrollToElementByText("Attachment", DriverManager.getMobileDriver());

		
		detailsHeaderValidation();
	
		enterDataIntoDetailsField(details);
		
		
		clickProceedBtn();
		
		selectPaymentMode(paymentmode);
		
		clickOKBtn(key);

          
}



//created by Harika (30-12-2025)

public void createdueExpensesWithAllDetails(String ledgerdropdownoption,String paymentTo,String amount,String tax1,String tax2, 
		String tax3,String TDS,String state,String gstin,String details,String paymentmode,String key) {
	
	             ledgerHeaderValidation();
	            clickLedgerropdown();
				enterDataIntoLedgerSearchBaar(ledgerdropdownoption);
				SelectSearchedLedger(ledgerdropdownoption);
		
		paymentToHeaderValidation();
		
		enterDataIntoPaymentToField(paymentTo);
		
		
		amountHeaderValidation();
		enterDataIntoAmountField(amount);
		
		scrollToElementByText("Attachment", DriverManager.getMobileDriver());

		
		//tax1HeaderValidation();
		clicktax1Dropdown();
		enterDataIntoLedgerSearchBaar(tax1);
		SelectSearchedTax1(tax1);
		
		tax2HeaderValidation();
		clicktax2Dropdown();
		enterDataIntoLedgerSearchBaar(tax2);
		SelectSearchedTax1(tax2);
				
		tax3HeaderValidation();
		clicktax3Dropdown();
		enterDataIntoLedgerSearchBaar(tax3);
		SelectSearchedTax1(tax3);
		
		TDSHeaderValidation();
		enterDataIntoTDSField(TDS);
				
		clickStateDropdown();
		enterDataIntoLedgerSearchBaar(state);
		selectStateDropdownoption(state);
		
		gstinHeaderValidation();
		enterDataIntoGSTINField(gstin);
		
		scrollToElementByText("Attachment", DriverManager.getMobileDriver());
		
		detailsHeaderValidation();
		enterDataIntoDetailsField(details);
		
		uploadImageFromGallery();
		
		clickProceedBtn();
		
		selectPaymentMode(paymentmode);
		
		clickOKBtn(key);

		
	}

public void editdueExpensesWithMandatoryDetails(String ledgerdropdownoption,String paymentTo,String amount,String details,String paymentmode,String key) {
	
	             ledgerHeaderValidation();
	            clickLedgerropdown();
				enterDataIntoLedgerSearchBaar(ledgerdropdownoption);
				SelectSearchedLedger(ledgerdropdownoption);
		
		paymentToHeaderValidation();
		expenseEditFunctionalityforMandatorydetails(paymentTo, amount,details);
		
		clickProceedBtn();
		
		selectPaymentMode(paymentmode);
		
		clickOKBtn(key);
}

//Created by Harika(31-12-2025)
public void editdueExpensesWithAllDetails(String ledgerdropdownoption,String paymentTo,String amount,String tax1,String tax2, 
		String tax3,String TDS,String gstin,String details,String paymentmode,String key) {
	
	             ledgerHeaderValidation();
	            clickLedgerropdown();
				enterDataIntoLedgerSearchBaar(ledgerdropdownoption);
				SelectSearchedLedger(ledgerdropdownoption);
		
		paymentToHeaderValidation();
		
		expenseEditFunctionalityforAlldetails(paymentTo, amount,TDS,gstin,details);
		
		//scrollToElementByText("Attachment", DriverManager.getMobileDriver());
		
		scrollToElementByText("Tax 1", DriverManager.getMobileDriver());
		
		tax1HeaderValidation();
		clicktax1Dropdown();
		enterDataIntoLedgerSearchBaar(tax1);
		SelectSearchedTax1(tax1);
		
		tax2HeaderValidation();
		clicktax2Dropdown();
		enterDataIntoLedgerSearchBaar(tax2);
		SelectSearchedTax1(tax2);
				
		tax3HeaderValidation();
		clicktax3Dropdown();
		enterDataIntoLedgerSearchBaar(tax3);
		SelectSearchedTax1(tax3);
		
		clickProceedBtn();
		
		selectPaymentMode(paymentmode);
		
		clickOKBtn(key);

		
	}

//created by Harika (30-12-2025)

public void expenseEditFunctionalityforMandatorydetails(String expense, String amount, String details) {

	try {

		clearCustom(paymentToTextField, "payment to", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoPaymentToField(expense);

		try {
			clearCustom(amountTextField, "payment to", TIMEOUT, DriverManager.getMobileDriver());
			enterDataIntoAmountField(amount);

		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product code field is not clickable" + "pass");
		}

		scrollToElementByText("Attachment", DriverManager.getMobileDriver());

		try {
			clearCustom(xetailsTextField, "payment to", TIMEOUT, DriverManager.getMobileDriver());
			enterDataIntoDetailsField(details);
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product type dropdown not clickable" + "pass");
		}

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
		throw e;
	}
}
	
	//created by Harika (31-12-2025)

	public void expenseEditFunctionalityforAlldetails(String expense, String amount, String TDS,String gstin,String details) {

		try {

			clearCustom(paymentToTextField, "payment to", TIMEOUT, DriverManager.getMobileDriver());
			enterDataIntoPaymentToField(expense);

			try {
				clearCustom(amountTextField, "amount", TIMEOUT, DriverManager.getMobileDriver());
				enterDataIntoAmountField(amount);

			} catch (Exception e) {
				BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product code field is not clickable" + "pass");
			}
			

			scrollToElementByText("Attachment", DriverManager.getMobileDriver());
			
			try {
				clearCustom(tds_Field, "TDS", TIMEOUT, DriverManager.getMobileDriver());
				enterDataIntoTDSField(TDS);

			} catch (Exception e) {
				BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product code field is not clickable" + "pass");
			}
			
			try {
				clearCustom(gstinTextField, "gstin", TIMEOUT, DriverManager.getMobileDriver());
				enterDataIntoGSTINField(gstin);

			} catch (Exception e) {
				BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product code field is not clickable" + "pass");
			}
			
			//scrollToElementByText("Attachment", DriverManager.getMobileDriver());

			try {
				clearCustom(xetailsTextField, "details", TIMEOUT, DriverManager.getMobileDriver());
				enterDataIntoDetailsField(details);
			} catch (Exception e) {
				BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Product type dropdown not clickable" + "pass");
			}

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "product not created", e);
			throw e;
		}
}
	
	
	//Created By Debasish on 20/02/2026
	public void clickExpenseDateCalanderIcon() {
		try {
			clickCustom(expenseDateCalanderIcon, "expenseDateCalanderIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesCreationPage.class)
					.info(CLASS_NAME + "-" + "expenseDateCalanderIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "expenseDateCalanderIcon icon failed to click", e);
			throw e;
		}

	}
	
	//Created By Debasish on 20/02/2026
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

				BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME + "-" + "Date selected:" + expectedDate);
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
	
	//Created By Debasish on 20/02/2026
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
	
}
