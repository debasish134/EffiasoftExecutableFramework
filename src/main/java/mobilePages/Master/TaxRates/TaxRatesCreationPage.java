package mobilePages.Master.TaxRates;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.github.javafaker.Faker;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class TaxRatesCreationPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='New Tax']")
	private WebElement taxratesPageHeader;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/headerTxtView")
	private WebElement taxNameFieldHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_tax_name']")
	private WebElement taxNameTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax Type']")
	private WebElement taxTypeDropdownHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_tax_type")
	private WebElement taxTypeDropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement taxTypeDropdownSearchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	private WebElement taxTypeDropdownOptions;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Input Ledger']")
	private WebElement inputLedgerHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_tax_gl")
	private WebElement inputLedgerDropdown;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text='Tax Rate']")
	private WebElement taxratesHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_tax_rate']")
	private WebElement taxratesTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Returnable']")
	private WebElement returnableHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_tax_returnable")
	private WebElement returnableRadioButton;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_tax_return_rate']")
	private WebElement returnRateTextField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_active")
	private WebElement activeRadioButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_tax_save")
	private WebElement saveButton;

	public TaxRatesCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Created By Debasish on 26/02/2026
	public void taxRatesCreationPageHeaderValidation() {
		try {
			String pageNameHeader = getAttributeValue(taxratesPageHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(pageNameHeader, "New Tax");
			BaseTest.getLogger(TaxRatesCreationPage.class)
					.info(CLASS_NAME + "-" + "Tax Rates Creation page header validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Tax Rates Creation page header validation fail");

		}
	}

	// Created By Debasish on 26/02/2026
	public void taxNameHeaderValidation() {
		try {
			String pageNameHeader = getAttributeValue(taxNameFieldHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(pageNameHeader, "Tax Name");
			BaseTest.getLogger(TaxRatesCreationPage.class)
					.info(CLASS_NAME + "-" + "Tax Name header validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Tax Name header validation fail");

		}
	}

	// Created By Debasish on 26/02/2026
	public void enterDataIntoTaxNameTextField(String productTaxName) {
		try {
			sendKeys(taxNameTextField, "taxNameTextField", productTaxName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "taxNameTextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter taxName  ", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void taxtypeDropdownHeaderValidation() {
		try {
			String pageNameHeader = getAttributeValue(taxTypeDropdownHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(pageNameHeader, "Tax Type");
			BaseTest.getLogger(TaxRatesCreationPage.class)
					.info(CLASS_NAME + "-" + "Tax Type header validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Tax Type header validation fail");

		}
	}

	// Created By Debasish on 26/02/2026
	public void clickOnTaxTypeDropdown() {
		try {
			clickCustom(taxTypeDropdown, "taxTypeDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "taxTypeDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click taxTypeDropdown", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void enterDataIntoTaxTypeDropdownTextField(String productTaxName) {
		try {
			sendKeys(taxTypeDropdownSearchBar, "taxTypeDropdownSearchBar", productTaxName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "taxTypeDropdownSearchBar value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter taxTypeDropdownSearchBar  ", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void clickOnTaxTypeDropdownOption() {
		try {
			clickCustom(taxTypeDropdownOptions, "taxTypeDropdownOptions", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "taxTypeDropdownOptions clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click taxTypeDropdownOptions", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void inputLedgerDropdownHeaderValidation() {
		try {
			String pageNameHeader = getAttributeValue(inputLedgerHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(pageNameHeader, "Input Ledger");
			BaseTest.getLogger(TaxRatesCreationPage.class)
					.info(CLASS_NAME + "-" + "Input Ledger header validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Input Ledger header validation fail");

		}
	}

	// Created By Debasish on 26/02/2026
	public void clickOnInputLedgerDropdown() {
		try {
			clickCustom(inputLedgerDropdown, "inputLedgerDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "inputLedgerDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click inputLedgerDropdown", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void taxratesHeaderValidation() {
		try {
			String pageNameHeader = getAttributeValue(taxratesHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(pageNameHeader, "Tax Rate");
			BaseTest.getLogger(TaxRatesCreationPage.class)
					.info(CLASS_NAME + "-" + "Tax Rate header validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Tax Rate header validation fail");

		}
	}

	// Created By Debasish on 26/02/2026
	public void enterDataIntotaxRatesTextField(String productTaxName) {
		try {
			clearCustom(taxratesTextField, "taxratesTextField", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(taxratesTextField, "taxratesTextField", productTaxName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "taxratesTextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter taxratesTextField  ", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void clickOnReturnableRadioButton() {
		try {
			clickCustom(returnableRadioButton, "returnableRadioButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "returnableRadioButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click returnableRadioButton", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void enterDataIntoReturnRateTextField(String productTaxName) {
		try {
			sendKeys(returnRateTextField, "returnRateTextField", productTaxName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "returnRateTextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter returnRateTextField data  ", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void clickOnSaveButton() {
		try {
			clickCustom(saveButton, "saveButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "saveButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click saveButton", e);
			throw e;
		}
	}

	// Created By Debasish on 27/02/2026
	public void clickOnActiveRadioButton() {
		try {
			clickCustom(activeRadioButton, "activeRadioButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "activeRadioButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click activeRadioButton", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void createTaxRatesWithMandatoryInformation(String taxName, String inputLedger, String taxRates) {
		// page header validation
		taxRatesCreationPageHeaderValidation();

		// tax name field header validation
		taxNameHeaderValidation();

		// Enter tax name into tax name field
		enterDataIntoTaxNameTextField(taxName);

		// input ledger dropdown header validation
		inputLedgerDropdownHeaderValidation();

		// click on input ledger dropdown
		clickOnInputLedgerDropdown();

		// Enter data into search bar
		enterDataIntoTaxTypeDropdownTextField(inputLedger);

		// Select input ledger dropdown option
		clickOnTaxTypeDropdownOption();

		// tax rates header validation
		taxratesHeaderValidation();

		// Enter tax rates value into text field
		enterDataIntotaxRatesTextField(taxRates);

		// click on save button
		clickOnSaveButton();

	}

	// Created By Debasish on 26/02/2026
	public void createTaxRatesWithAllInformation(String taxName, String taxType, String inputLedger, String taxRates) {
		// page header validation
		taxRatesCreationPageHeaderValidation();

		// tax name field header validation
		taxNameHeaderValidation();

		// Enter tax name into tax name field
		enterDataIntoTaxNameTextField(taxName);

		// Tax type dropdownn header validation
		taxtypeDropdownHeaderValidation();

		// click on tax type dropdown
		clickOnTaxTypeDropdown();

		// Enter data into search bar
		enterDataIntoTaxTypeDropdownTextField(taxType);

		// Select tax type dopdown option
		clickOnTaxTypeDropdownOption();

		// input ledger dropdown header validation
		inputLedgerDropdownHeaderValidation();

		// click on input ledger dropdown
		clickOnInputLedgerDropdown();

		// Enter data into search bar
		enterDataIntoTaxTypeDropdownTextField(inputLedger);

		// Select input ledger dropdown option
		clickOnTaxTypeDropdownOption();

		// tax rates header validation
		taxratesHeaderValidation();

		// Enter tax rates value into text field
		enterDataIntotaxRatesTextField(taxRates);

		// click on returnable radio button
		// clickOnReturnableRadioButton();

		// click on save button
		clickOnSaveButton();

	}

	// Created By Debasish on 26/02/2026
	public void createTaxRatesWithAllInformationAndReturnable(String taxName, String taxType, String inputLedger,
			String taxRates, String retuanbleRate) {
		// page header validation
		taxRatesCreationPageHeaderValidation();

		// tax name field header validation
		taxNameHeaderValidation();

		// Enter tax name into tax name field
		enterDataIntoTaxNameTextField(taxName);

		// Tax type dropdownn header validation
		taxtypeDropdownHeaderValidation();

		// click on tax type dropdown
		clickOnTaxTypeDropdown();

		// Enter data into search bar
		enterDataIntoTaxTypeDropdownTextField(taxType);

		// Select tax type dopdown option
		clickOnTaxTypeDropdownOption();

		// input ledger dropdown header validation
		inputLedgerDropdownHeaderValidation();

		// click on input ledger dropdown
		clickOnInputLedgerDropdown();

		// Enter data into search bar
		enterDataIntoTaxTypeDropdownTextField(inputLedger);

		// Select input ledger dropdown option
		clickOnTaxTypeDropdownOption();

		// tax rates header validation
		taxratesHeaderValidation();

		// Enter tax rates value into text field
		enterDataIntotaxRatesTextField(taxRates);

		// click on returnable radio button
		clickOnReturnableRadioButton();

		// Enter returnable rate
		enterDataIntoReturnRateTextField(retuanbleRate);

		// click on save button
		clickOnSaveButton();

	}

	// Created By Debasish on 26/02/2026
	public void createInActiveTaxRatesWithMandatoryInformation(String taxName, String inputLedger, String taxRates) {
		// page header validation
		taxRatesCreationPageHeaderValidation();

		// tax name field header validation
		taxNameHeaderValidation();

		// Enter tax name into tax name field
		enterDataIntoTaxNameTextField(taxName);

		// input ledger dropdown header validation
		inputLedgerDropdownHeaderValidation();

		// click on input ledger dropdown
		clickOnInputLedgerDropdown();

		// Enter data into search bar
		enterDataIntoTaxTypeDropdownTextField(inputLedger);

		// Select input ledger dropdown option
		clickOnTaxTypeDropdownOption();

		// tax rates header validation
		taxratesHeaderValidation();

		// Enter tax rates value into text field
		enterDataIntotaxRatesTextField(taxRates);

		// click on active radio button
		clickOnActiveRadioButton();

		// click on save button
		clickOnSaveButton();

	}

	// created by debasish on 26/02/2026
	public String generateRandomTaxName() {
		Faker faker = new Faker();
		String taxPrefix = faker.options().option("GST", "VAT", "ServiceTax", "IGST", "CGST", "SGST");
		String randomNumber = faker.number().digits(4);
		return taxPrefix + "_" + randomNumber;
	}

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement mandatoryErrorMsg;

	// created by Debasish(04th march 2026)
	public void mandatoryFieldErrorMsgValidationForTaxName() {

		try {
			String parentcategorytext = getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Please enter a tax name");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Please enter a tax name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please enter a tax name validation fail", e);
			throw e;
		}

	}

	// created by Debasish(04th march 2026)
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	private WebElement inputLedgerErrorMsg;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement yesIconOnPopUp;

	public void inputLedgerMandatoryFieldValidation() {
		try {

			String parentcategorytext = getAttributeValue(inputLedgerErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Please select a Input Ledger");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Please select a Input Ledger validation successful");
			clickCustom(yesIconOnPopUp, "Ok iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "Ok Button Clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Ok button", e);
			throw e;
		}
	}

	// Created By Debasish on 04/03/2026
	public void taxRatesMandatoryFieldValidation(String taxName, String inputLedger) {

		// click on save button
		clickOnSaveButton();
		// page header validation
		taxRatesCreationPageHeaderValidation();
		mandatoryFieldErrorMsgValidationForTaxName();
		// tax name field header validation
		taxNameHeaderValidation();

		// Enter tax name into tax name field
		enterDataIntoTaxNameTextField(taxName);

		// click on save button
		clickOnSaveButton();

		inputLedgerMandatoryFieldValidation();

		// input ledger dropdown header validation
		inputLedgerDropdownHeaderValidation();

		// click on input ledger dropdown
		clickOnInputLedgerDropdown();

		// Enter data into search bar
		enterDataIntoTaxTypeDropdownTextField(inputLedger);
		
		// Select input ledger dropdown option
		clickOnTaxTypeDropdownOption();

		// click on save button
		clickOnSaveButton();
		
		

	}
	
	
	
	// created by Debasish(04th march 2026)
		public void existingTaxNameErrorMsgValidation() {

			try {
				String parentcategorytext = getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(parentcategorytext, "Tax with the same name already exists");
				BaseTest.getLogger(ProductCategoryCreationPage.class)
						.info(CLASS_NAME + "-" + "Tax with the same name already exists validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Tax with the same name already exists validation fail", e);
				throw e;
			}

		}
		
		
		
		public void editTaxRates(String taxName) {
			clearCustom(taxNameTextField, "tax Name", TIMEOUT, DriverManager.getMobileDriver());
			// Enter tax name into tax name field
			enterDataIntoTaxNameTextField(taxName);
			// click on save button
			clickOnSaveButton();
			
		}
}
