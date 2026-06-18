package webPages.Master.ProductCategories;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductCategoryCreationPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_CategoryTypeCode_callbackFields_txt_TextField_I']")
	WebElement lookupCategoryType;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Category_I']")
	WebElement txtCategory;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ParentCategoryID_callbackFields_txt_TextField_I']")
	WebElement lookupParentCategory;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement lookupDiscount;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_SeqNo_I']")
	WebElement txtSequenceNo;
	@FindBy(xpath = "//textarea[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement memoDescription;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_Browse0']")
	WebElement btnImageBrowse;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_TextBox0_Input']")
	WebElement imageUploadBox;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Active_S_D']")
	WebElement ChkActive;

	// footerElement
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btnSave;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement btnPopupClose;
	@FindBy(xpath = "//a[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']")
	WebElement btnGridDelete;
	@FindBy(xpath = "//a[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0']")
	WebElement btnGridEdit;

	// Edit mode element
	// @FindBy(xpath = "//div[@id =
	// 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[3]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_CategoryTypeCode_0_callbackFields_0_txt_TextField_0_I")
	WebElement lookupCategoryTypeEdit;

	// @FindBy(xpath = "//div[@id =
	// 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[3]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Category_0_I")
	WebElement txtCategoryEdit;

	// @FindBy(xpath = "//div[@id =
	// 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[5]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ParentCategoryID_0_callbackFields_0_txt_TextField_0_I")
	WebElement lookupParentCategoryTypeEdit;

	// @FindBy(xpath = "//div[@id =
	// 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[7]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_DiscountRuleID_0_callbackFields_0_txt_TextField_0_I")
	WebElement lookupDiscountEdit;

	// @FindBy(xpath = "//div[@id =
	// 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[10]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_SeqNo_0_I")
	WebElement txtSequenceNoEdit;

	// @FindBy(xpath = "//div[@id =
	// 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[14]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/textarea[1]")
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I")
	WebElement memoDescriptionEdit;

	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem")
	private WebElement categoryMandatoryErrorMessage;

	public ProductCategoryCreationPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Created By Debasish on 10/03/2026
	public void waitForLoaderToDisappear(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions
				.invisibilityOfElementLocated(By.id("body_parentCallbackPanel_ParentGrid_ParentLoadingPnl_LD")));
	}

	// Created By Debasish on 10/03/2026
	public void clickOnSaveButton() {

		try {
			waitForLoaderToDisappear(DriverManager.getWebDriver());
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", btnSave);
			clickCustom(btnSave, "Save button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "successfully clicked save button");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click save button", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void clickOnFileUploadBrowseButton() {

		try {
			waitForLoaderToDisappear(DriverManager.getWebDriver());
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", btnImageBrowse);
			clickCustom(btnImageBrowse, "browse button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "successfully clicked browse button");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click browse button", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void mandatroyErrorMessageValidation() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", categoryMandatoryErrorMessage);

			String actual = getElementText(categoryMandatoryErrorMessage, DriverManager.getWebDriver(), TIMEOUT);

			Assert.assertTrue(actual.contains("Field  'Category Type' must be selected."));
			Assert.assertTrue(actual.contains("Field  'Category' must be entered."));

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "successfully verified category mandatory error message");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify category mandatory error message", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void selectCategoryType(String categoryType) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(lookupCategoryType, categoryType);
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category type selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select category type", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void enterCategoryName(String categoryName) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			sendKeys(txtCategory, categoryName, categoryName, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter category name", e);
			throw e;
		}

	}

	// Created By Debasish on 11/03/2026
	public void enterCategoryNameInEdit(String categoryName) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clearCustom(txtCategoryEdit, categoryName, TIMEOUT, DriverManager.getWebDriver());
			sendKeys(txtCategoryEdit, categoryName, categoryName, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter category name", e);
			throw e;
		}

	}

	// Created By Debasish on 11/03/2026
	public void enterCategorySequenceNo(String sequenceNo) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			// clearCustom(txtCategoryEdit, sequenceNo, TIMEOUT,
			// DriverManager.getWebDriver());
			sendKeys(txtSequenceNo, sequenceNo, sequenceNo, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category Sequence No entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter category Sequence No", e);
			throw e;
		}

	}

	// Created By Debasish on 11/03/2026
	public void enterCategoryDescription(String description) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			// clearCustom(txtCategoryEdit, sequenceNo, TIMEOUT,
			// DriverManager.getWebDriver());
			sendKeys(memoDescription, description, description, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category Sequence No entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter category Sequence No", e);
			throw e;
		}

	}

	// Created By Debasish on 11/03/2026
	public void selectCategoryTypeInEdit(String categoryType) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(lookupCategoryTypeEdit, categoryType);
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category type selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select category type", e);
			throw e;
		}

	}

	// Created By Debasish on 11/03/2026
	public void selectDiscountInEdit(String discount) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(lookupDiscountEdit, discount);
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category discount selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select category discount", e);
			throw e;
		}

	}

	// Created By Debasish on 11/03/2026
	public void selectParentCategory(String parentCategory) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(lookupParentCategory, parentCategory);
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "parent Category  selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select parent category", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void selectDiscount(String discount) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(lookupDiscount, discount);
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category discount selected successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select category discount", e);
			throw e;
		}

	}

	// Created By Debasish on 11/03/2026
	public void validateDuplicateCategoryErrorMessage() {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", categoryMandatoryErrorMessage);

			String actual = getElementText(categoryMandatoryErrorMessage, DriverManager.getWebDriver(), TIMEOUT);

			Assert.assertTrue(actual.contains("Category must be unique"));
			// Assert.assertTrue(actual.contains("Field 'Category' must be entered."));

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "successfully verified Duplicate category  error message");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Duplicate category error message", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void createCategoryWithMandatoryDetailsAndImage(String categoryType, String categoryName, String filePath) {
		// Select Category type
		selectCategoryType(categoryType);

		// Enter Category name
		enterCategoryName(categoryName);

		// Upload category image
		clickOnFileUploadBrowseButton();
		GenericMethods.fileUpload(filePath);

		// click on save icon
		clickOnSaveButton();
		GenericMethods.fnwait(6);
	}

	// Created By Debasish on 10/03/2026
	public void createCategoryWithMandatoryDetailsAndDiscount(String categoryType, String categoryName,
			String discount) {
		// Select Category type
		selectCategoryType(categoryType);

		// Enter Category name
		enterCategoryName(categoryName);

		// Select Discount
		selectDiscount(discount);

		// click on save icon
		clickOnSaveButton();
		GenericMethods.fnwait(6);
	}

	// Created By Debasish on 11/03/2026
	public void createChildCategoryWithMandatoryDetailsAndDiscount(String categoryType, String categoryName,
			String discount, String parentCategory) {
		// Select Category type
		selectCategoryType(categoryType);

		// Enter Category name
		enterCategoryName(categoryName);

		// Select Parent Category
		selectParentCategory(parentCategory);

		// Select Discount
		selectDiscount(discount);

		// click on save icon
		clickOnSaveButton();
		GenericMethods.fnwait(6);
	}

	// Created By Debasish on 11/03/2026
	public void editCategoryWithMandatoryDetailsAndDiscount(String categoryType, String categoryName, String discount) {
		// Select Category type
		selectCategoryTypeInEdit(categoryType);

		// Enter Category name
		enterCategoryNameInEdit(categoryName);

		// Select Discount
		selectDiscountInEdit(discount);

		// click on save icon
		clickOnSaveButton();
		GenericMethods.fnwait(6);
	}

	// Created By Debasish on 11/03/2026
	public void createCategoryWithAllDetails(String categoryType, String categoryName, String discount,
			String parentCategory, String filePath, String sequenceNo, String description) {
		// Select Category type
		selectCategoryType(categoryType);

		// Enter Category name
		enterCategoryName(categoryName);

		// Select Parent Category
		selectParentCategory(parentCategory);

		// Select Discount
		selectDiscount(discount);
		
		//Enter sequence No
		enterCategorySequenceNo(sequenceNo);
		

		// Upload category image
		clickOnFileUploadBrowseButton();
		GenericMethods.fileUpload(filePath);
		
		//Enter Description
		enterCategoryDescription(description);

		// click on save icon
		clickOnSaveButton();
		GenericMethods.fnwait(6);
	}

}
