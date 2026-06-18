package mobilePages.Transaction.Purchases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class PurchaseInvoicePage extends WebDriverUtility {
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Invoice Date\"]")
	private WebElement invoiceDateHeaderText;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Receiving Date\"]")
	private WebElement receivingDateHeaderText;
	
	@AndroidFindBy(xpath = "(//android.widget.ImageButton[@resource-id=\"cloud.effiasoft.justbillingstd:id/imageButton\"])[1]")
	private WebElement invoiceDateIcon;
	
	@AndroidFindBy(xpath = "(//android.widget.ImageButton[@resource-id=\"cloud.effiasoft.justbillingstd:id/imageButton\"])[2]")
	private WebElement receivingDateIcon;
	

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Supplier']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Supplier']")
	private WebElement supplierHeaderText;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_supplier']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement supplierDropdown;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Reference Invoice Number']")private WebElement ReferenceInvoiceNoHeadertext;
	@AndroidFindBy(xpath  = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_ref_no']")
	private WebElement referenceInvoiceNoTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Proceed']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='PROCEED']")
	private WebElement proceedHeader;	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_process")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement proceedIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_cancel")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[4]")
	private WebElement cancelBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement supplierDropdownSearchIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement errorPopupOkIcon;
	
	@AndroidFindBy(id = "android:id/button1")
	private WebElement calendarOkIcon;
	
	@AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"cloud.effiasoft.justbillingstd:id/toolbar_local_purchase\"]/android.widget.ImageButton")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"iconsCloseDark\"])[4]")
	private WebElement backBtn;
	
	public PurchaseInvoicePage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	//Created by Vivek on 10/12/25	
    public void InvoiceDateHeaderValidation() {
		
		try {
			String invoicedateheadertext=getAttributeValue(invoiceDateHeaderText, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(invoicedateheadertext, "Invoice Date");
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Invoice Date Header text validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice Date Header text validation fail",e);
			throw e;
		}
		
	}

      //Created by Vivek on 10/12/25
      public void ReceivingDateHeaderValidation() {
	
	try {
		String receivingdateheadertext=getAttributeValue(receivingDateHeaderText, DriverManager.getMobileDriver(), TIMEOUT, "text");
		Assert.assertEquals(receivingdateheadertext, "Receiving Date");
		BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Receiving Date Header validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Receiving Date Header validation fail",e);
		throw e;
	}
	
}
    //Created by Vivek on 10/12/25
	public void clickOnInvoiceDateIcon() {
		try {
			clickCustom(invoiceDateIcon, "DateIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Date Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Date Icon ",e);
			throw e;
		}
	}
	
	//Created by Vivek on 10/12/25
	public void clickOnReceivingDateIcon() {
		try {
			clickCustom(receivingDateIcon, "DateIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Date Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Date Icon ",e);
			throw e;
		}
	}
	
	//Created by Vivek on 10/12/25
	public void clickOnCalendarOkIocn() {
		try {
			clickCustom(calendarOkIcon, "OkIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Calendar Ok Iocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Calendar Ok Iocn",e);
			throw e;
		}
	}

	
	
public void supplierHeaderValidation(String PlatformType) {
		
	if(PlatformType.equalsIgnoreCase("android"))
	{
		try {
			String discountnametext=getAttributeValue(supplierHeaderText, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(discountnametext, "Supplier");
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Supplier validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier validation fail",e);
			throw e;
		}
}
		
	else {
		try {
			String discountnametext=getAttributeValue(supplierHeaderText, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(discountnametext, "Supplier");
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Supplier validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier validation fail",e);
			throw e;
		}
}
		
	}




	
	public void clickSupplierDropdown() {
		try {
			clickCustom(supplierDropdown, "SupplierDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Supplier name dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier dropdown ",e);
			throw e;
		}
	}
	
	/*public void selectSupplierDropdownoption(String supplierOption) {
		scrollToElementByText(supplierOption, DriverManager.getMobileDriver());
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+supplierOption+"']")), timeout, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+supplierOption+"']"));
		clickCustom(ele, "supplier Option", timeout, DriverManager.getMobileDriver());
	}*/
	
	
	public void enterSuppliernameIntoSearchiconField(String supplierName) {
		try {
			sendKeys(supplierDropdownSearchIcon, "searchbar", supplierName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"supplierName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter supplierName ",e);
			throw e;
		}
	}

	
	
	
	public void selectDropdownOption(String supplierName, String PlatformType) {
		   if(PlatformType.equalsIgnoreCase("android"))
		   {
			   try {
				//scrollToElementByText(stateName, DriverManager.getMobileDriver());
					By productLocator = By.xpath("//android.widget.TextView[@text='"+supplierName+"']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+supplierName+"']")), TIMEOUT, DriverManager.getMobileDriver());
					waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT, DriverManager.getMobileDriver());
					WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
					clickCustom(ele, "State", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"State Selected from the dropdown successfully");
				} catch (Exception e) {
			        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to select state '" + supplierName + "' from the dropdown", e);
			        throw e;

				}		   
		   }
			
		   else {
		try {
			By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ supplierName +"']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "State", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"State Selected from the dropdown successfully");
		} catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to select state '" + supplierName + "' from the dropdown", e);
	        throw e;
		}
		}
	}
	
	
	
	
	
	public void referenceInvoiceNoHeaderValidation() {
		
		try {
			String discountnametext=getAttributeValue(ReferenceInvoiceNoHeadertext, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(discountnametext, "Reference Invoice Number");
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Reference Invoice Number validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Reference Invoice Number validation fail",e);
			throw e;
		}
		
	}
   
   public void enterDataIntoReferenceInvoiceNoField(String ReferenceInvoiceNo) {
		try {
			sendKeys(referenceInvoiceNoTextField, "ReferenceInvoiceNo", ReferenceInvoiceNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"ReferenceInvoiceNotextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter ReferenceInvoiceNotextField value",e);
			throw e;
		}
	}
   
   
   public void proceedHeaderValidation(String PlatformType) {
		
	   if(PlatformType.equalsIgnoreCase("android"))
	   {
		   try {
				String discountnametext=getAttributeValue(proceedHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(discountnametext, "Proceed");
				BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Proceed validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Proceed validation fail",e);
				throw e;
			}
		   
	   }
	   	   
	   else {
		try {
			String discountnametext=getAttributeValue(proceedHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(discountnametext, "PROCEED");
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Proceed validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Proceed validation fail",e);
			throw e;
		}
	   }
		
	}
	
	public void clickOnProceedBTN() {
		try {
			clickCustom(proceedIcon, "ProceedIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"ProceedIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click ProceedIcon dropdown ",e);
			throw e;
		}
	}
	
	public void clickOnCancelBTN() {
		try {
			clickCustom(cancelBtn, "CancelBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"CancelBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click CancelBtn dropdown ",e);
			throw e;
		}
	}
	
	public void clickOnErrorPopupOkBTN() {
		try {
			clickCustom(errorPopupOkIcon, "ProceedIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"ErrorPopupOkIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click ErrorPopupOkIocn dropdown ",e);
			throw e;
		}
	}
	
	//Modified Method by Vivek on 10/12/25
	public void selectSupplierClickOnProceed(String SupplierName,String referenceInvoiceNo) {
		//clickOnErrorPopupOkBTN();
		supplierHeaderValidation(BaseTest.platformType);
		clickSupplierDropdown();
		enterSuppliernameIntoSearchiconField(SupplierName);
		selectDropdownOption(SupplierName, BaseTest.platformType);
		//selectSupplierDropdownoption(Supplier);
		referenceInvoiceNoHeaderValidation();
		enterDataIntoReferenceInvoiceNoField(referenceInvoiceNo);
		proceedHeaderValidation(BaseTest.platformType);
		clickOnProceedBTN();
		
	}
	
	public void selectSupplier(String Supplier) {
		//clickOnErrorPopupOkBTN();
		supplierHeaderValidation(BaseTest.platformType);
		clickSupplierDropdown();
		enterSuppliernameIntoSearchiconField(Supplier);
		selectDropdownOption(Supplier, BaseTest.platformType);
		proceedHeaderValidation(BaseTest.platformType);
		clickOnProceedBTN();
	}
	
	    //Created By Vivek on 10/12/2025
		public void selectDateByClickingBackIocn(String expectedDate) {
		    By backIconLocator = By.id("android:id/prev");
		    By dateLocator = By.xpath("//android.view.View[@content-desc='" + expectedDate + "']");
		    
		    while (true) {
		        try {
		            // Wait for the date element visibility - you can tweak your wait method as needed
		            waitForElementVisibility(DriverManager.getMobileDriver().findElement(dateLocator), TIMEOUT, DriverManager.getMobileDriver());
	 
		            WebElement dateElement = DriverManager.getMobileDriver().findElement(dateLocator);
		            clickCustom(dateElement, "dateElement", TIMEOUT, DriverManager.getMobileDriver());
	 
		            BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Date selected:" + expectedDate);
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
		
		//Created By Vivek on 17/12/2025
		public void clickOnBackBTN() {
			try {
				clickCustom(backBtn, "Back Button", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(PurchaseInvoicePage.class).info(CLASS_NAME+"-"+"Back Button clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Back Button ",e);
				throw e;
			}
		}


}
