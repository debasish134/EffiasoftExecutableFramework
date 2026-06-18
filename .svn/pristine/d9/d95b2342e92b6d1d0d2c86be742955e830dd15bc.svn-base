package mobilePages.Master.Discount;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class DiscountCreationPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	// Priyanka Z ---->2-1-2026
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Rule Type']")
	private WebElement ruleTypeHeader;
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc=\"Rule Type\"]")
	private WebElement ruleTypeDropdown;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/search_box\"]")
	private WebElement ruleTypeSearchBox;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Discount Name']")
	private WebElement disocuntNameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_discount_name\"]")
	private WebElement disocuntNameTxtField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Discount Rate']")
	private WebElement disocuntRateHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_discount_rate\"]")
	private WebElement disocuntRateTxtField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Fixed Amount']")
	private WebElement fixedAmountHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_fixed_amount\"]")
	private WebElement fixedAmountTxtField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Promo Code']")
	private WebElement promoCodeHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_promo_code\"]")
	private WebElement promoCodeTxtField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Minimum Invoice Amount']")
	private WebElement minInvoiceAmtHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_minimum_amt\"]")
	private WebElement minInvoiceAmtTextField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Maximum Invoice Amount']")
	private WebElement maxInvoiceAmtHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_maximum_amt\"]")
	private WebElement maxInvoiceAmtTextField;
	@AndroidFindBy(xpath = "//android.widget.CheckBox[@resource-id=\"cloud.effiasoft.justbillingstd:id/chk_discount_active\"]")
	private WebElement activeCheckBox;
	@AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"cloud.effiasoft.justbillingstd:id/action_discount_save\"]")
	private WebElement saveButton;
	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
	private WebElement backIcon;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Sales Quantity']")
	private WebElement salesQuantityHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_sales_quantity\"]")
	private WebElement salesQuantityTxtField;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement InvoiceLevelDiscountNameErrorMessage;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	private WebElement InvoiceLevelDiscountRateErrorMessage;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement popupOkBtn;
	
	//6-1-2025
		@AndroidFindBy(xpath="//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/text']") 
		private WebElement okButtonOnErrorPopUp;

	

	public DiscountCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	//Created By Debasish on 19/01/2026
	public void invoiceLevelErrorMessageValidation(String discountName ) {
		
		try {
			clickOnSaveButton();
			String discountNameErrorMsg = getAttributeValue(InvoiceLevelDiscountNameErrorMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(discountNameErrorMsg, "Please enter a discount name");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Discount Name Error message validation successful");
			enterDataIntoDiscountNameField(discountName);
			clickOnSaveButton();
			String discountRateErrorMsg = getAttributeValue(InvoiceLevelDiscountRateErrorMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(discountRateErrorMsg, "Please enter either a fixed amount or a discount rate");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Discount Rate Error message validation successful");
			
			clickCustom(popupOkBtn, "popupOkBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "popup Ok Button clicked successfully");
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to validate mandatory Field  for discount", e.getMessage());
			throw e;
		}
		
	}
	
	
	
	
	//Created By Debasish on 19/01/2026
		public void itemLevelErrorMessageValidation(String ruleType,String discountName ) {
			
			try {
				ruleTypeHeaderValidation();
				// clicking on Rule Type dropdown
				clickOndiscountRuleTypeDropdown();
				// entering data into search bar
				enterDataIntoRuleTypeSearchBox(ruleType);
				// selecting searched rule type
				clickOnSearchedRuleType(ruleType);
				clickOnSaveButton();
				String discountNameErrorMsg = getAttributeValue(InvoiceLevelDiscountNameErrorMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(discountNameErrorMsg, "Please enter a discount name");
				BaseTest.getLogger(DiscountCreationPage.class)
						.info(CLASS_NAME + "-" + "Discount Name Error message validation successful");
				enterDataIntoDiscountNameField(discountName);
				clickOnSaveButton();
				String discountRateErrorMsg = getAttributeValue(InvoiceLevelDiscountRateErrorMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(discountRateErrorMsg, "Please enter either a fixed amount or a discount rate");
				BaseTest.getLogger(DiscountCreationPage.class)
						.info(CLASS_NAME + "-" + "Discount Rate Error message validation successful");
				
				clickCustom(popupOkBtn, "popupOkBtn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(DiscountCreationPage.class)
						.info(CLASS_NAME + "-" + "popup Ok Button clicked successfully");
				
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to validate mandatory Field  for discount", e.getMessage());
				throw e;
			}
			
		}
	

	// Priyanka Z ---->2-1-2026
	public void ruleTypeHeaderValidation() {

		try {
			String ruleTypeText = getAttributeValue(ruleTypeHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(ruleTypeText, "Rule Type");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Rule Type Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Rule Type Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void clickOndiscountRuleTypeDropdown() {
		try {
			clickCustom(ruleTypeDropdown, "ruleTypeDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Rule Type dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Rule type dropdown ", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void enterDataIntoRuleTypeSearchBox(String ruleTypeName) {
		try {
			sendKeys(ruleTypeSearchBox, "Rule Type Name", ruleTypeName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "rule Type name value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter rule Tye=pe name value", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void clickOnSearchedRuleType(String ruleTypeName) {
		try {
			scrollToElementByText(ruleTypeName, DriverManager.getMobileDriver());
			waitForElementVisibility(
					DriverManager.getMobileDriver()
							.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + ruleTypeName + "']")),
					TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver()
					.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + ruleTypeName + "']"));
			clickCustom(ele, "rule Type Option", TIMEOUT, DriverManager.getMobileDriver());

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter rule Tye=pe name value", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void discountNameHeaderValidation() {

		try {
			String ruleTypeText = getAttributeValue(disocuntNameHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(ruleTypeText, "Discount Name");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Discount Name Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Discount Name Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void enterDataIntoDiscountNameField(String discountName) {
		try {
			sendKeys(disocuntNameTxtField, "Discount Name", discountName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Discount Name value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Discount Name", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void discountRateHeaderValidation() {

		try {
			String ruleRateText = getAttributeValue(disocuntRateHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(ruleRateText, "Discount Rate");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Discount Rate Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Discount Rate Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void enterDataIntoDiscountRateField(String discountRate) {
		try {
			sendKeys(disocuntRateTxtField, "Discount Rate", discountRate, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Discount Name value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Discount Name", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void fixedAmountHeaderValidation() {

		try {
			String fixedAmountText = getAttributeValue(fixedAmountHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(fixedAmountText, "Fixed Amount");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Fixed Amount Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Fixed Amount Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void enterDataIntoDiscountFixedAmountfield(String fixedAmount) {
		try {
			sendKeys(fixedAmountTxtField, "Fixed Amount", fixedAmount, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Fixed Amount value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Fixed Amount", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void promoCodeHeaderValidation() {

		try {
			String promoCodeText = getAttributeValue(promoCodeHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(promoCodeText, "Promo Code");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Promo Code Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Promo Code Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026	
	public void enterDataIntoPromoCodefield(String promoCode) {
		try {
			sendKeys(promoCodeTxtField, "Promo Code", promoCode, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Promo Code value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Promo Code", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void minimumInvoiceAmountHeaderValidation() {

		try {
			String minInvoiceAmtText = getAttributeValue(minInvoiceAmtHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(minInvoiceAmtText, "Minimum Invoice Amount");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Minimun Invoice Amount Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Minimun Invoice Amount Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void enterDataIntoMinimumInvoiceAmountfield(int minInvoiceAmt) {
		try {

			String up = String.valueOf(minInvoiceAmt);

			sendKeys(minInvoiceAmtTextField, "Minimum Invoice Amount", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Minimun Invoice Amount value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Minimun Invoice Amount", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void maximumInvoiceAmountHeaderValidation() {

		try {
			String maxInvoiceAmtText = getAttributeValue(maxInvoiceAmtHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(maxInvoiceAmtText, "Maximum Invoice Amount");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Maximum Invoice Amount Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Maximum Invoice Amount Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void enterDataIntoMaximumInvoiceAmountfield(int maxInvoiceAmt) {
		try {
			String up = String.valueOf(maxInvoiceAmt);

			sendKeys(maxInvoiceAmtTextField, "maximum Invoice Amount", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "maximum Invoice Amount value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter maximum Invoice Amount", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void salesQuantityHeaderValidation() {

		try {
			String maxInvoiceAmtText = getAttributeValue(salesQuantityHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(maxInvoiceAmtText, "Sales Quantity");
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Sales Quantity Amount Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Sales Quantity Header validation fail", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void enterDataIntoSalesQuantityfield(int salesQuntity) {
		try {
			String up = String.valueOf(salesQuntity);

			sendKeys(salesQuantityTxtField, "Sales Quantity", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Sales Quantity value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Sales Quantity", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void clickOnActiveCheckBox() {
		try {
			clickCustom(activeCheckBox, "Active Check Box", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Active Check Box clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Active Check Box", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void clickOnSaveButton() {
		try {
			clickCustom(saveButton, "Save Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class).info(CLASS_NAME + "-" + "Save Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click on Save Button", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void clickOnBackIcon() {
		try {
			clickCustom(backIcon, "back Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountListPage.class).info(CLASS_NAME + "-" + "sorting icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click back icon ", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void createInvoiceLevel_DisocuntWithMandatoryDetails_DiscountRate(String ruleType, String discountName,
			String discountRate) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			discountRateHeaderValidation();
			enterDataIntoDiscountRateField(discountRate);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createInvoiceLevel_DisocuntWithMandatoryDetails_FixedAmount(String ruleType, String discountName,
			String fixedAmount) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			fixedAmountHeaderValidation();
			enterDataIntoDiscountFixedAmountfield(fixedAmount);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_FixedAmount ", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createInvoiceLevel_DisocuntWithAllDetails_DiscountRate(String ruleType, String discountName,
			String discountRate, String promoCode, int minInvoiceAmt, int maXInvoiceAmt) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			discountRateHeaderValidation();
			enterDataIntoDiscountRateField(discountRate);
			promoCodeHeaderValidation();
			enterDataIntoPromoCodefield(promoCode);
			minimumInvoiceAmountHeaderValidation();
			enterDataIntoMinimumInvoiceAmountfield(minInvoiceAmt);
			maximumInvoiceAmountHeaderValidation();
			enterDataIntoMaximumInvoiceAmountfield(maXInvoiceAmt);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createInvoiceLevel_DisocuntWithAllDetails_FixedAmount(String ruleType, String discountName,
			String fixedAmount, String promoCode, int minInvoiceAmt, int maXInvoiceAmt) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			fixedAmountHeaderValidation();
			enterDataIntoDiscountFixedAmountfield(fixedAmount);
			promoCodeHeaderValidation();
			enterDataIntoPromoCodefield(promoCode);
			minimumInvoiceAmountHeaderValidation();
			enterDataIntoMinimumInvoiceAmountfield(minInvoiceAmt);
			maximumInvoiceAmountHeaderValidation();
			enterDataIntoMaximumInvoiceAmountfield(maXInvoiceAmt);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createInvoiceLevel_DisocuntWithPromoCode_DiscountRate(String ruleType, String discountName,
			String discountRate, String promocode) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			discountRateHeaderValidation();
			enterDataIntoDiscountRateField(discountRate);
			promoCodeHeaderValidation();
			enterDataIntoPromoCodefield(promocode);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createInvoiceLevel_DisocuntWithPromoCode_FixedAmount(String ruleType, String discountName,
			String fixedAmount, String promocode) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			fixedAmountHeaderValidation();
			enterDataIntoDiscountFixedAmountfield(fixedAmount);
			promoCodeHeaderValidation();
			enterDataIntoPromoCodefield(promocode);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createItemLevel_DisocuntWithMandatoryDetails_DiscountRate(String ruleType, String discountName,
			String discountRate, int salesQuantity) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			discountRateHeaderValidation();
			enterDataIntoDiscountRateField(discountRate);
			salesQuantityHeaderValidation();
			enterDataIntoSalesQuantityfield(salesQuantity);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createItemLevel_DisocuntWithMandatoryDetails_FixedAmount(String ruleType, String discountName,
			String fixedAmount, int salesQuantity) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			fixedAmountHeaderValidation();
			enterDataIntoDiscountFixedAmountfield(fixedAmount);
			salesQuantityHeaderValidation();
			enterDataIntoSalesQuantityfield(salesQuantity);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_FixedAmount ", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void createItemLevel_DisocuntWithPromoCode_DiscountRate(String ruleType, String discountName,
			String discountRate, int salesQuantity, String promocode) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			discountRateHeaderValidation();
			enterDataIntoDiscountRateField(discountRate);
			salesQuantityHeaderValidation();
			enterDataIntoSalesQuantityfield(salesQuantity);
			promoCodeHeaderValidation();
			enterDataIntoPromoCodefield(promocode);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}
	}

//Priyanka Z ---->2-1-2026
	public void createItemLevel_DisocuntWithPromoCode_FixedAmount(String ruleType, String discountName,
			String fixedAmount, int salesQuantity, String promocode) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			fixedAmountHeaderValidation();
			enterDataIntoDiscountFixedAmountfield(fixedAmount);
			salesQuantityHeaderValidation();
			enterDataIntoSalesQuantityfield(salesQuantity);
			promoCodeHeaderValidation();
			enterDataIntoPromoCodefield(promocode);
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_DiscountRate", e);
			throw e;
		}

	}

//Priyanka Z ---->2-1-2026
	public void createInactive_DisocuntWithMandatoryDetails_FixedAmount(String ruleType, String discountName,
			String fixedAmount) {

		try {
			// HeaderValidationFor Rule type field
			ruleTypeHeaderValidation();
			// clicking on Rule Type dropdown
			clickOndiscountRuleTypeDropdown();
			// entering data into search bar
			enterDataIntoRuleTypeSearchBox(ruleType);
			// selecting searched rule type
			clickOnSearchedRuleType(ruleType);
			discountNameHeaderValidation();
			enterDataIntoDiscountNameField(discountName);
			fixedAmountHeaderValidation();
			enterDataIntoDiscountFixedAmountfield(fixedAmount);
			clickOnActiveCheckBox();
			clickOnSaveButton();
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to Create Disocunt With Mandatory Details_FixedAmount ", e);
			throw e;
		}

	}

	

	//Priyanka Z ---->6-1-2026

	public void discountNameExistErrorMessageValidation(String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		
		try {
			
			String strErrorMsg = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']")).getText();
				Assert.assertEquals(strErrorMsg.trim(), "Discount with the same name already exists");
			BaseTest.getLogger(ProductBrandCreationPage.class).info(CLASS_NAME+"-"+"discount name exist error message validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"discount name exist error message validation fail",e);
			throw e;
		}
		}
		
		else {
			
		}
	}

	
	//Priyanka Z ---->6-1-2026
	public void clickOnOkayButton() {
		try {
			clickCustom(okButtonOnErrorPopUp, "Okay Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountCreationPage.class).info(CLASS_NAME + "-" + "Ok Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click on Ok Button", e);
			throw e;
		}
	}
	


	//Priyanka Z ---->6-1-2026
public void MandatoryFieldValidation_ForInvoiceLevelDiscount(String discountName, String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		
		try {
			
			clickOnSaveButton();

			String strErrorMsg = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']")).getText();
				Assert.assertEquals(strErrorMsg.trim(), "Please enter a discount name");
			BaseTest.getLogger(DiscountCreationPage.class).info(CLASS_NAME+"-"+"category name exist error message validation successful");
			enterDataIntoDiscountNameField(discountName);
			clickOnSaveButton();
			String ErrorMsg = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvMsg\"]")).getText();
				Assert.assertEquals(ErrorMsg.trim(), "Please enter either a fixed amount or a discount rate");
				clickOnOkayButton();
				
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category name exist error message validation fail",e);
			throw e;
		}
		}
		
		else {
			
		}
		
	}




	

	


//Priyanka Z ---->6-1-2026
public void MandatoryFieldValidation_ForItemLevelDiscount(String ruleType,String discountName, String discountRate,String platform) {
	
	if(platform.equalsIgnoreCase("android")) {
	
	try {
		
		// HeaderValidationFor Rule type field
					ruleTypeHeaderValidation();
					// clicking on Rule Type dropdown
					clickOndiscountRuleTypeDropdown();
					// entering data into search bar
					enterDataIntoRuleTypeSearchBox(ruleType);
					// selecting searched rule type
					clickOnSearchedRuleType(ruleType);		clickOnSaveButton();
		String discountNameErrorMsg = DriverManager.getMobileDriver()
				.findElement(By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']")).getText();
			Assert.assertEquals(discountNameErrorMsg.trim(), "Please enter a discount name");
		BaseTest.getLogger(DiscountCreationPage.class).info(CLASS_NAME+"-"+"category name exist error message validation successful");
		enterDataIntoDiscountNameField(discountName);
		clickOnSaveButton();
		String discountRateErrorMsg = DriverManager.getMobileDriver()
				.findElement(By.xpath("//android.widget.TextView[contains(@text,'Please enter either a fixed amount')]")).getText();

			Assert.assertEquals(discountRateErrorMsg.trim(), "Please enter either a fixed amount or a discount rate");
			clickOnOkayButton();
			enterDataIntoDiscountRateField(discountRate);
			clickOnSaveButton();
			String salesQuantityErrorMsg = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/errorTxtView\"]")).getText();
				Assert.assertEquals(salesQuantityErrorMsg.trim(), "Please enter a sales Quantity");

			
		
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category name exist error message validation fail",e);
		throw e;
	}
	}
	
	else {
		
	}
	
}


}
