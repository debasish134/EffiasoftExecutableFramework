package mobilePages.Master.Suppliers;

import java.time.Duration;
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
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class SuppliersCreationPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	//Supplier name
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Supplier name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Supplier name']")
	private WebElement supplierNameHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeTextField")
	private WebElement supplierNameTextField;
	
	//Contact Information
		//Supplier Mobile No 
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Phone No']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Phone No']")
		private WebElement supplierMobileNoHeader;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeTextField[1]")
		private WebElement supplierMobileNoTextField;
	
		//Supplier Email Field
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Email']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Email']")
		private WebElement supplierEmailNoHeader;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_email']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeTextField[@value=\" \"])[1]")
		private WebElement supplierEmailTextField;
	
		//Address Information
		
		//State
		
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='State']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='State']")
		private WebElement supplierStateHeader;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_supplier_state")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[4]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
		private WebElement supplierStateDropdown;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Type here to search']")
		private WebElement stateSearchIocn;
		
		//City
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='City']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='City']")
		private WebElement supplierCityHeader;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_supplier_city")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[4]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeButton")
		private WebElement supplierCityDropdown;
				
		//Pincode
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Pincode']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Pincode']")
		private WebElement supplierPincodeHeader;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_pincode']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeTextField[@value=\" \"])[1]")
		private WebElement supplierPincodeTextField;
		
		//Area
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Area']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\" and @label='Area']")
		private WebElement supplierAreaHeader;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_area']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeTextField[@value=\" \"])[1]")
		private WebElement supplierAreaTextField;
		
		//Street name
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Street Name']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Street Name']")
		private WebElement supplierSTNameHeader;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_street']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeTextField[@value=\" \"])[1]")
		private WebElement supplierSTNameTextField;
		
		//Door No
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Door No']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Door No']")
		private WebElement supplierDoorNoHeader;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_door']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeTextField[@value=\" \"])[1]")
		private WebElement supplierDoorNoTextField;
		
		//Address
		@AndroidFindBy(xpath = "//android.widget.TextView[@text='Address']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Address']")
		private WebElement supplierAddressHeader;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_address']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeTextView")
		private WebElement supplierAddressTextField;
		
		//credit days
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_credit_days']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[5]/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeTextField")
		private WebElement supplierCreditDayTextField;
		
		//Intial Outstanding
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_initial_outstanding']")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[5]/XCUIElementTypeOther[2]/XCUIElementTypeOther")
		private WebElement supplierIntialOutstatndingTextField;

		//VAT NO field
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_vat']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeTextField[@value=\" \"])[1]")
		private WebElement supplierVATTextField;
		
		//GSTIN NUMBER
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_supplier_gst']")
		@iOSXCUITFindBy(xpath="(//XCUIElementTypeOther[@name=\"Horizontal scroll bar, 1 page\"])[3]")
		private WebElement supplierGSTINTextField;

		//Save icon
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_supplier_save")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='SAVE']")
		private WebElement supplierSaveIocn;
		
		@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Next:\"]")
		private WebElement nextBtnKeypad;
		
		@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Done\"]")
		private WebElement doneBtnKeypad;
		
		@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Return\"]")
		private WebElement returnBtnKeypad;
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")private WebElement supplierNameMandatoryErrorMsg;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")private WebElement phoneNoMandatoryErrorMsg;
		
		@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
		@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"BackIcon\"]")
		private WebElement backIcon;
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_supplier_active")
		private WebElement activeRadioButton;
		
	    @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/action_supplier_edit")private WebElement editIcon;
	    
	    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_supplier_name\"]")private WebElement getSupplierName;
	 	@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]")private WebElement getPhoneNo;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/btn_receive_due")private WebElement advanceDueButton;
	 	
	 	//Advance Paid Payment
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/btn_pay_supplier_advance") private WebElement advancePayButton;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/btn_add_advance") private WebElement advancePayAddIcon;
	 	@AndroidFindBy (id="cloud.effiasoft.justbillingstd:id/headerTxtView")private WebElement netPayableHeader;
	 	@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_net_payable\"]")private WebElement netPayableTextField;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/action_advance_paid_save")private WebElement netPayableSaveIcon;
	 	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_header") private WebElement advancePaidNo;
	 	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")private WebElement advPaySearchIocn;
	 	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")private WebElement advPaySearchBar;
	 	@AndroidFindBy(accessibility = "Navigate up")private WebElement advPaidBackIcon;
	 	@AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"More Options\"]")private WebElement moreOptions;
	 	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/title")private WebElement supplierProducts;
	 	
	 	//Created by Vivek on 23/12/25
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/rgb_due_payment")private WebElement duePaymentButton;
	 	@AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"Advance payment\"]")private WebElement advPaymentButton;
	 	//Ok button in Advance Payment Selection 
	 	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/text\" and @text=\"OK\"]")private WebElement okButton;
	 	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_settlement")private WebElement dueSettlementButton;
	 	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/text\" and @text=\"Yes\"]")private WebElement yesButton;
	 	//Ok button in Alert pop-up
	 	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement alertOkButton;
	 	
	 	//Not Used	 	
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/btn_add_product")private WebElement supplierProductAddIcon;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/txt_products")private WebElement productDropdownHeader;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/spn_products")private WebElement product_Dropdown;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/search_box")private WebElement product_SearchBar;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/chk_default")private WebElement productDefaultButton;
	 	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/action_mapping_save")private WebElement productSaveIcon;
	 	
	
	 	
	 	
	 	
	      
		   
	  
		public SuppliersCreationPage() {
			PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
		}
		
		String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
			
		public void SupplierNameHeaderHeaderValidation(String PlatformType) {
			if(PlatformType.equalsIgnoreCase("android"))
			{
				try {
				String suppliernametext=getAttributeValue(supplierNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(suppliernametext, "Supplier name");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Name Header validation successful");
			} 
				catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Name Header validation fail",e);
				throw e;
			}
			}			
			else
			{
			try {
				String suppliernametext=getAttributeValue(supplierNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
				Assert.assertEquals(suppliernametext, "Supplier name");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Name Header validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Name Header validation fail",e);
				throw e;
			}
			}
		}
		
		public void enterDataIntoSupplierNameField(String SupplierName) {
			try {
				sendKeys(supplierNameTextField, "SupplierName", SupplierName, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Name value entered successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Supplier Name",e);
				throw e;
			}
		}
		
		public void clickSupplierActiveRadioButton() {
			try {
				clickCustom(activeRadioButton, "ActiveRadioButton", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME + "-" + "Active Radio Button clicked successfully");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Active Radio Button", e);
				throw e;
			}
		}		
		
		public void supplierMobileNoHeaderValidation(String PlatformType) {
			if(PlatformType.equalsIgnoreCase("android"))
			{
				try {
					//scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
					String suppliermobileno=getAttributeValue(supplierMobileNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(suppliermobileno, "Phone No");
					BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Mobile No Header validation successful");
				} 
				catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Mobile No Header validation fail",e);
					throw e;
				}						
			}
			else {
			try {
				String suppliermobileno=getAttributeValue(supplierMobileNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
				Assert.assertEquals(suppliermobileno, "Phone No");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Mobile No Header validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Mobile No Header validation fail",e);
				throw e;
			}
			}
		}

		public void enterDataIntoSupplierMobileNoField(String supplierMobileNo) {
			try {
				sendKeys(supplierMobileNoTextField, "supplierMobileNo", supplierMobileNo, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Mobile No value entered successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Supplier Mobile No ",e);
				throw e;
			}
		}
	
		public void supplierEmailHeaderValidation(String PlatformType) {
			if(PlatformType.equalsIgnoreCase("android"))
			{
				try {
					String supplieremail=getAttributeValue(supplierEmailNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(supplieremail, "Email");
					BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Email Header validation successful");
				} 
				catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Email Header validation fail",e);
					throw e;
				}				
			}
			else {
			try {
				String supplieremail=getAttributeValue(supplierEmailNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
				Assert.assertEquals(supplieremail, "Email");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Email Header validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Email Header validation fail",e);
				throw e;
			}
			}
		}

		public void enterDataIntoEmailField(String supplierEmail) {
			try {
				sendKeys(supplierEmailTextField, "supplierEmail", supplierEmail, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"supplier Email value entered successful");
				//clickCustom(nextBtnKeypad, "next button", timeout, DriverManager.getMobileDriver());
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter supplier Email ",e);
				throw e;
			}
		}	
		
		public void supplierStateHeaderValidation(String PlatformType ) {
			if(PlatformType.equalsIgnoreCase("android"))
			{
				try {					
					scrollToElementByText("Pincode", DriverManager.getMobileDriver());
					String state=getAttributeValue(supplierStateHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
					Assert.assertEquals(state, "State");
					BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier State Header  validation successful");
				} 
				catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier State Header validation fail",e);
					throw e;
				}
			}
			else {
			try {				
				scrollByText("Pincode", DriverManager.getMobileDriver(), BaseTest.platformType);
				String state=getAttributeValue(supplierStateHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(state, "State");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier State Header  validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier State Header validation fail",e);
				throw e;
			}
			}			
		}		
		
		
		
	public void clickStateDropdown() {
		try {
			clickCustom(supplierStateDropdown, "SupplierStateDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier State Dropdown clicked successfully");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier State Dropdown ",e);
			throw e;
		}
	}		
		
		/*public void selectDropdownoption(String Option) {
			scrollToElementByText(Option, DriverManager.getMobileDriver());
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+Option+"']")), timeout, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+Option+"']"));
			clickCustom(ele, "state Option", timeout, DriverManager.getMobileDriver());		
		}*/	
	
	public void enterStateOrCityNameIntoSearchiconField(String stateName) {
		try {
			sendKeys(stateSearchIocn, "searchbar", stateName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"stateName value entered successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter stateName ",e);
			throw e;
		}
	}

	public void selectDropdownOption(String stateName, String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
				scrollToElementByText(stateName, DriverManager.getMobileDriver());
				By stateLocator = By.xpath("//android.widget.TextView[@text='"+stateName+"']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+stateName+"']")), TIMEOUT, DriverManager.getMobileDriver());
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(stateLocator), TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(stateLocator);
				clickCustom(ele, "State", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"State Selected from the dropdown successfully");
			} 
			catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to select state '" + stateName + "' from the dropdown", e);
		        throw e;
			}			
		}		
		else {
		try {
			By stateLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ stateName +"']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(stateLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(stateLocator);
			clickCustom(ele, "State", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"State Selected from the dropdown successfully");
		} 
		catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to select state '" + stateName + "' from the dropdown", e);
	        throw e;
		}
		}
	}		
	
	public void supplierCityHeaderValidation(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
				//scrollToElementByText("Pincode", DriverManager.getMobileDriver());
				String city=getAttributeValue(supplierCityHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(city, "City");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier City Header validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier City Header validation fail",e);
				throw e;
			}			
		}
		else {
			try {
				String city=getAttributeValue(supplierCityHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(city, "City");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier City Header validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier City Header validation fail",e);
				throw e;
			}
		}
		}

	public void clickCityDropdown() {
		try {
			clickCustom(supplierCityDropdown, "SuppliercityDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier city Dropdown clicked successfully");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier city Dropdown ",e);
			throw e;
		}
	}

	public void supplierPincodeHeaderValidation(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
				//scrollToElementByText("Pincode", DriverManager.getMobileDriver());
				String pincode=getAttributeValue(supplierPincodeHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(pincode, "Pincode");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Pincode Header validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Pincode Header validation fail",e);
				throw e;
			}			
		}
		else {
		try {
			String pincode=getAttributeValue(supplierPincodeHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(pincode, "Pincode");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Pincode Header validation successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Pincode Header validation fail",e);
			throw e;
		}
		}
	} 
	
	public void enterDataIntoPincodeField(String pincode) {
		try {
			sendKeys(supplierPincodeTextField, "SupplierPincodetextField", pincode, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"pincode value entered successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter pincode ",e);
			throw e;
		}
	}	

	public void supplierAreaHeaderValidation(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
			String area=getAttributeValue(supplierAreaHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(area, "Area");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Area Header validation successful");
		}  
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Area Header validation fail",e);
			throw e;
		}			
		}
		else {		
		try {
			String area=getAttributeValue(supplierAreaHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(area, "Area");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Area Header validation successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Area Header validation fail",e);
			throw e;
		}		
	}
	}

	public void enterDataIntoAreaField(String Area) {
		try {
			sendKeys(supplierAreaTextField, "SupplierAreatextField", Area, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Area value entered successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Area ",e);
			throw e;
		}
	}

	public void supplierStreetHeaderValidation(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
				String streetname=getAttributeValue(supplierSTNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(streetname, "Street Name");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Street Name Header  validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Street Name Header validation fail",e);
				throw e;
			}			
		}		
		else {
		try {
			String streetname=getAttributeValue(supplierSTNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(streetname, "Street Name");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Street Name Header  validation successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Street Name Header validation fail",e);
			throw e;
		}
		}
	}
	
	public void enterDataIntoStreetField(String street) {
		try {
			sendKeys(supplierSTNameTextField, "SupplierSTNametextField", street, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"street value entered successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter street ",e);
			throw e;
		}
	}
		
	public void supplierDoorNoHeaderValidation(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
				String doorno=getAttributeValue(supplierDoorNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(doorno, "Door No");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Door No Header validation successful");		
		} 
			catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Door No Header validation fail",e);
			throw e;
		}		
		}
		else {
		try {
			String doorno=getAttributeValue(supplierDoorNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(doorno, "Door No");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Door No Header validation successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Door No Header validation fail",e);
			throw e;
		}
		}
	}

	public void enterDataIntoDoorNoField(String doorNo) {
		try {
			sendKeys(supplierDoorNoTextField, "SupplierDoorNotextField", doorNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"door No value entered successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter door No ",e);
			throw e;
		}
	}

	public void supplierAddressHeaderValidation(String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
				String address=getAttributeValue(supplierAddressHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(address, "Address");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Address Header validation successful");
			} 
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Address Header validation fail",e);
				throw e;
			}			
		}
		else {
		try {
			String address=getAttributeValue(supplierAddressHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(address, "Address");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Address Header validation successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Supplier Address Header validation fail",e);
			throw e;
		}
		}
	}
	
	public void enterDataIntoAddressField(String Address) {
		try {
			sendKeys(supplierAddressTextField, "SupplierAddresstextField", Address, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Address value entered successful");
			//clickCustom(doneBtnKeypad, "next button", timeout, DriverManager.getMobileDriver());
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Address ",e);
			throw e;
		}
	}

	public void clickSaveIcon() {
		try {
			clickCustom(supplierSaveIocn, "SupplierSaveIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Supplier Save Iocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Supplier Save Iocn",e);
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

		
	public void enterDataIntoCrediDaysField(String CreditDays) {
		try {
			scrollToElementByText("GSTIN", DriverManager.getMobileDriver());			
			//scrollByText("VAT No", DriverManager.getMobileDriver(), BaseTest.platformType);
			sendKeys(supplierCreditDayTextField, "SupplierCreditDaysextField", CreditDays, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Credit Days value entered successful");
		    //clickCustom(returnBtnKeypad, "next button", timeout, DriverManager.getMobileDriver());
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Credit Days ",e);
			throw e;
		}
	}		
	
	public void enterDataIntoIntialOutStandingsField(String IntialOutstanding) {
		try {
			sendKeys(supplierIntialOutstatndingTextField, "SupplierIntialOutstatndingtextField", IntialOutstanding, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Intial Outstanding value entered successful");
		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Intial Outstanding ",e);
			throw e;
		}
	}
	
	public void enterDataIntoVATField(String VAT) {
		try {
			sendKeys(supplierVATTextField, "SupplierIntialOutstatndingtextField", VAT, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"VAT value entered successful");

		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter VAT ",e);
			throw e;
		}
	}
	
	public void enterDataIntoGSTINField(String GSTIN) {
		try {
			sendKeys(supplierGSTINTextField, "SupplierGSTINtextField", GSTIN, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"GSTIN value entered successful");

		} 
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN ",e);
			throw e;
		}
	}
	
	public void clickOnAdvancePayButton() {
		try {
			clickCustom(advancePayButton, "Advance Pay Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Pay Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Advance Pay Button failed to click",e);
			throw e;
		}		
	}
	
	public void clickOnAdvanceAddIcon() {
		try {
			clickCustom(advancePayAddIcon, "Advance Pay Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Pay Add Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Advance Pay Add Icon failed to click",e);
			throw e;
		}		
	}
	
	public void netPayableHeaderValidation()
	{
			try {
				String netpayableheadertext=getAttributeValue(netPayableHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(netpayableheadertext, "Net Payable");
				BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Net Payable Header validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed validate Net Payable Header validation",e);
				throw e;
			}		
	}
	
	public void enterDataNetPayableTextField(String netPayable) {
		try {
			
			clearCustom(netPayableTextField, "suppliernetPaybleAmnt", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(netPayableTextField, "Net Receivale Text Field", netPayable, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Entered Net Payable Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+ "Failed to Enter Net Payable",e);
			throw e;
		}		
	}
	
	
	public void clickOnAdvancePaySaveIcon() {
		try {
			clickCustom(netPayableSaveIcon, "Advance Pay Save Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Pay Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Advance Pay Save Button failed to click",e);
			throw e;
		}		
	}
	
	public void selectPaymentMode(String paymentMode) {	
		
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
	
	public String fetchAdvancePaidNo() {
	    try {
	        String advPaidNo =advancePaidNo.getText();
	        BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Paid No fetched successfully: " + advPaidNo);
	        return advPaidNo;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Advance Paid No fetching failed", e);
	        return null;
	    }
	}
	
	public void clickOnAdvPaidSearchIcon() {
		try {
			clickCustom(advPaySearchIocn, "advance pay search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"advance pay search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click advance pay search icon",e);
			throw e;
		}
	}
	
	public void enterDataIntoAdvPaySearchBarField(String advancePaidNo) {
		try {
			sendKeys(advPaySearchBar, "advancePaidNo", advancePaidNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Paid No entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Advance Paid No",e);
			throw e;
		}
	}
	
	public void clickOnAdvPaidPreviewBackIcon() {
		try {
			clickCustom(advPaidBackIcon, "Supplier back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Paid back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Advance Paid back icon",e);
			throw e;
		}
	}
	
	
	 
	
	public void suppliernameMandatoryFieldErrorMsgValidation() {
		try {
			String suppliernametext=getAttributeValue(supplierNameMandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(suppliernametext, "Please enter a supplier name");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Please enter a supplier name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter a supplier name validation fail",e);
			throw e;
		}
		
	}
	
	public void phonenoMandatoryFieldErrorMsgValidation() {
		
		try {
			String phonenotext=getAttributeValue(phoneNoMandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(phonenotext, "Please enter a phone number");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Please enter a phone number validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter a phone number validation fail",e);
			throw e;
		}
		
	}
	
	public void MobileNoExistErrorMessageValidation(String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		
		try {
			
			String strErrorMsg = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']")).getText();
			Assert.assertEquals(strErrorMsg.trim(), "Supplier with this phone no. already exists");
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Mobile Number exist error message validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Mobile Number exist error message validation fail",e);
			throw e;
		}
		}
		
		else {
			
		}
		
	}
	
	public void clickSupplierBackIcon() {
		try {
			clickCustom(backIcon, "back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"supplier back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click supplier back icon",e);
			throw e;
		}
	}	
	
	public void clickSupplierMoreOptions() {
		try {
			clickCustom(moreOptions, "More Options", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"supplier more options icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click supplier more options back icon",e);
			throw e;
		}
	}	
	
	public void clickSupplierProducts() {
		try {
			clickCustom(supplierProducts, "Supplier Products", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"supplier Products clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click supplier Productss",e);
			throw e;
		}
	}
	
	public void createSupplierWithAllData(String suppliername,String mobileNo,String email,String state,String city,String pincode,String area,String Streetname,
			String doorNo,String Address,String creditDays,String intialOutStandings,String VAT,String GSTIN, String PlatformType) {
		
		if (PlatformType.equalsIgnoreCase("android"))
		{
			try {
				SupplierNameHeaderHeaderValidation(BaseTest.platformType);
				enterDataIntoSupplierNameField(suppliername);
				
				//phone no header validation and enter data into supplier phone no field
				supplierMobileNoHeaderValidation(BaseTest.platformType);
				enterDataIntoSupplierMobileNoField(mobileNo);
				
				//Email header validation and Enter supplier Email address into field
				supplierEmailHeaderValidation(BaseTest.platformType);
				enterDataIntoEmailField(email);
				
				//supplier state header validation and select an option from state dropdown
				supplierStateHeaderValidation(BaseTest.platformType);
				clickStateDropdown();
				
				//selectDropdownoption(state);
				enterStateOrCityNameIntoSearchiconField(state);
				selectDropdownOption(state, BaseTest.platformType);
				
				//Supplier city header validation and select an option from city dropdown
				supplierCityHeaderValidation(BaseTest.platformType);
				clickCityDropdown();
				
				//selectDropdownoption(city);
				enterStateOrCityNameIntoSearchiconField(city);
				selectDropdownOption(city,BaseTest.platformType);
				
				//Supplier pincode header validation and enter pincode value into pincode text field
				supplierPincodeHeaderValidation(BaseTest.platformType);
				enterDataIntoPincodeField(pincode);
				
				//Supplier Area header validation and enter Area value into area text field
				supplierAreaHeaderValidation(BaseTest.platformType);
				enterDataIntoAreaField(area);
				
				//Supplier StreetName header validation and enter StreetName value into StreetName text field
				supplierStreetHeaderValidation(BaseTest.platformType);
				enterDataIntoStreetField(Streetname);
				
				//Supplier doorNo header validation and enter doorNo value into doorNo text field
				supplierDoorNoHeaderValidation(BaseTest.platformType);
				enterDataIntoDoorNoField(doorNo);
				
				//Supplier Address header validation and enter Address value into Address text field
				supplierAddressHeaderValidation(BaseTest.platformType);
				enterDataIntoAddressField(Address);
				
				//Enter data into credit days field
				enterDataIntoCrediDaysField(creditDays);
				
				//Enter IntialOutstandings
				enterDataIntoIntialOutStandingsField(intialOutStandings);
				
				//Enter VAT NO
				enterDataIntoVATField(VAT);
				
				//ENTER GSTIN NO
			     enterDataIntoGSTINField(GSTIN);
				
				//Click on Save icon
				clickSaveIcon();	
		}	
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN ",e);
				throw e;
			}
		}
		else {
			try {
				SupplierNameHeaderHeaderValidation(BaseTest.platform);
				enterDataIntoSupplierNameField(suppliername);
				
				//phone no header validation and enter data into supplier phone no field
				supplierMobileNoHeaderValidation(BaseTest.platform);
				enterDataIntoSupplierMobileNoField(mobileNo);
				
				//Email header validation and Enter supplier Email address into field 
				supplierEmailHeaderValidation(BaseTest.platform);
				enterDataIntoEmailField(email);
				
				//supplier state header validation and select an option from state dropdown
				/*supplierStateHeaderValidation(BaseTest.platform);
				clickStateDropdown();
				//selectDropdownoption(state,BaseTest.platform);
				enterStateOrCityNameIntoSearchiconField(state);
				selectDropdownOption(state);
				
				//Supplier city header validation and select an option from city dropdown
				supplierCityHeaderValidation(BaseTest.platform);
				clickCityDropdown();
				
				//selectDropdownoption(city,BaseTest.platform);
				enterStateOrCityNameIntoSearchiconField(city);
				selectDropdownOption(city);
				

				//Supplier Area header validation and enter Area value into area text field
				supplierAreaHeaderValidation(BaseTest.platform);
				enterDataIntoAreaField(area);
				
				
				//Supplier pincode header validation and enter pincode value into pincode text field
				supplierPincodeHeaderValidation(BaseTest.platform);
				enterDataIntoPincodeField(pincode);
				
				//Supplier StreetName header validation and enter StreetName value into StreetName text field
				supplierStreetHeaderValidation(BaseTest.platform);
				enterDataIntoStreetField(Streetname);
				
				//Supplier doorNo header validation and enter doorNo value into doorNo text field
				supplierDoorNoHeaderValidation(BaseTest.platform);
				enterDataIntoDoorNoField(doorNo);
				
				//Supplier Address header validation and enter Address value into Address text field
				//supplierAddressHeaderValidation(BaseTest.platform);
				enterDataIntoAddressField(Address);
				
				//Enter data into credit days field
				enterDataIntoCrediDaysField(creditDays);
				
				//Enter IntialOutstandings
				enterDataIntoIntialOutStandingsField(intialOutStandings);
				
				//Enter VAT NO
				enterDataIntoVATField(VAT);
				
				//ENTER GSTIN NO
			    enterDataIntoGSTINField(GSTIN); */
				
				//Click on Save icon
				clickSaveIcon();
				}
			catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN ",e);
				throw e;
			}		
		}
	}

public void createSupplierWithMandatoryData(String suppliername,String mobileNo, String PlatformType) {
	
	if (PlatformType.equalsIgnoreCase("android"))
	{
		try {
			SupplierNameHeaderHeaderValidation(BaseTest.platformType);
	     	enterDataIntoSupplierNameField(suppliername);
	     	
	     	//phone no header validation and enter data into supplier phone no field
			supplierMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoSupplierMobileNoField(mobileNo);
			
			//Click on Save icon
			clickSaveIcon();		
	}			
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN ",e);
			throw e;
		}		
	}
	else {
		try {
			SupplierNameHeaderHeaderValidation(BaseTest.platform);
			enterDataIntoSupplierNameField(suppliername);
			
			//phone no header validation and enter data into supplier phone no field
			supplierMobileNoHeaderValidation(BaseTest.platform);
			enterDataIntoSupplierMobileNoField(mobileNo);
				
			//Click on Save icon
			clickSaveIcon();
}
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN ",e);
			throw e;
			}	
		}
}

public void createInActivetSupplierWithMandatoryData(String suppliername,String mobileNo, String PlatformType) {
	
	if (PlatformType.equalsIgnoreCase("android"))
	{
		try {
			SupplierNameHeaderHeaderValidation(BaseTest.platformType);
	     	enterDataIntoSupplierNameField(suppliername);
	     	
	     	clickSupplierActiveRadioButton();
	     	
	     	//phone no header validation and enter data into supplier name field
			supplierMobileNoHeaderValidation(BaseTest.platformType);
			enterDataIntoSupplierMobileNoField(mobileNo);
			
			//Click on Save icon
			clickSaveIcon();	
	}			
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN ",e);
			throw e;
		}		
	}
	else {
		try {
			SupplierNameHeaderHeaderValidation(BaseTest.platform);
			enterDataIntoSupplierNameField(suppliername);
			
			clickSupplierActiveRadioButton();
			
			//phone no header validation and enter data into supplier phone no field
			supplierMobileNoHeaderValidation(BaseTest.platform);
			enterDataIntoSupplierMobileNoField(mobileNo);
				
			//Click on Save icon
			clickSaveIcon();
}
		catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN ",e);
			throw e;
			}	
}	
}

public void editSupplier(String suppliername, String phoneno, String platformtype)
{
	if(platformtype.equalsIgnoreCase("android")) 
	{
		SupplierNameHeaderHeaderValidation(BaseTest.platformType);
		clearCustom(supplierNameTextField, "clear suppliername", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoSupplierNameField(suppliername);
		supplierMobileNoHeaderValidation(BaseTest.platformType);
		clearCustom(supplierMobileNoTextField, "clear suppliermobileno", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoSupplierMobileNoField(phoneno);
				
	}
	else {
	}
}

public void clickEditSupplierIcon() {
	try {
		clickCustom(editIcon, "EditIcon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Edit Icon clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed to click EditIcon",e);
		throw e;
	}

}

public void previewSupplierWithMandatoryDetails(String suppliername,String phoneno)
{
	if(isElementDisplayed(getSupplierName))
	{
	String supplierName=getAttributeValue(getSupplierName, DriverManager.getMobileDriver(), TIMEOUT, "text");
	Assert.assertEquals(supplierName, suppliername);
	}
	else {
	scrollToElementByText("Supplier Name", DriverManager.getMobileDriver());
	String supplierName=getAttributeValue(getSupplierName, DriverManager.getMobileDriver(), TIMEOUT, "text");
	Assert.assertEquals(supplierName, suppliername);
	}
	if(isElementDisplayed(getPhoneNo))
	{
	String phoneNo=getAttributeValue(getPhoneNo, DriverManager.getMobileDriver(), TIMEOUT, "text");
	Assert.assertEquals(phoneNo, phoneno);
	}
	else {
	scrollToElementByText("Mobile No", DriverManager.getMobileDriver());
	{
		String phoneNo=getAttributeValue(getPhoneNo, DriverManager.getMobileDriver(), TIMEOUT, "text");
		Assert.assertEquals(phoneNo, phoneno);
	}
	
	}	
	}

public void advancePaidPaymentForSupplier()
{
	clickOnAdvancePayButton();
    clickOnAdvanceAddIcon();
    netPayableHeaderValidation();
	int price = 1000;
	String netpaybleAmount = String.valueOf(price);
	enterDataNetPayableTextField(netpaybleAmount);
	clickOnAdvancePaySaveIcon();
	selectPaymentMode("Cash");
	tapCustomKeyboardKey("enter");
	String advancePaidNo = fetchAdvancePaidNo();
	System.out.println("Advance Payable number is " +advancePaidNo);
}

public void clickOnSearchedAdvancePaidRecord(String AdvancePaid) {
	
	try {
		By supplierLocator = By.xpath("//android.widget.TextView[@text='"+ AdvancePaid +"']");
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(supplierLocator), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(supplierLocator);
		clickCustom(ele, "searched record", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"searched Supplier"+AdvancePaid+"clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched Supplier '" + AdvancePaid + "'", e);
		throw e;
	
	}
	}

public void clickOnAdvanceDueButton() {
	try {
		clickCustom(advanceDueButton, "Advance Pay Button", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Pay Button clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Advance Pay Button  failed to click",e);
		throw e;
	}		
}

//Created by Vivek on 23/12/25
public void clickOnAdvancePaymentRadioButton() {
	try {
		clickCustom(advPaymentButton, "Advance Payment Button", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Advance Payment Button clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Advance Payment Button failed to click",e);
		throw e;
	}		
}

//Created by Vivek on 23/12/25
public void clickOnDuePaymentRadioButton() {
	try {
		clickCustom(duePaymentButton, "Due Payment Button", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Due Payment Button clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Due Payment Button failed to click",e);
		throw e;
	}		
}

//Created by Vivek on 23/12/25
public void clickOnOkButton() {
	try {
		clickCustom(okButton, "Ok Button", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Ok Button clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Ok Button failed to click",e);
		throw e;
	}		
}

//Created by Vivek on 23/12/25
public void clickOnDueSettlementButton() {
	try {
		clickCustom(dueSettlementButton, "Due Settlement Button", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Ok Button clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Due Settlement Button failed to click",e);
		throw e;
	}		
}


//Created by Vivek on 23/12/25
public void clickOnYesButton() {
	try {
		clickCustom(yesButton, "Yes Button", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Ok Button clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Yes Button failed to click",e);
		throw e;
	}		
}

//Created by Vivek on 23/12/25
public void clickOnAlertOkButton() {
	try {
		clickCustom(alertOkButton, "Alert Ok Button", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(SuppliersCreationPage.class).info(CLASS_NAME+"-"+"Alert Ok Button clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Alert Ok Button failed to click",e);
		throw e;
	}		
}

}

