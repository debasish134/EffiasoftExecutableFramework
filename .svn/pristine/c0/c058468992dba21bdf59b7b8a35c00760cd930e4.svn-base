package webPages.Master.Department;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class BODepartmentCreationPage extends WebDriverUtility {

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Department_I']")
	private WebElement departmentTxt;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	private WebElement discountRules;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ParentDepartmentID_callbackFields_txt_TextField_I']")
	private WebElement parentDepartment;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_HODUserID_callbackFields_txt_TextField_I']")
	private WebElement departmentHead;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	private WebElement descriptionTxt;
	@FindBy(xpath = "//span[normalize-space()='SAVE']")
	private WebElement saveButton;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DXCBtn31_CD']")
	private WebElement closeButton;
	@FindBy(xpath = "//tr[@Id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']")
	private WebElement departmentMandatoryErrorMessage;
	@FindBy(xpath = "//td[normalize-space()='Department must be unique.']")
	private WebElement departmentWithSameNameErrorMessage;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Department_0_I']")
	private WebElement clearTxt;

	public BODepartmentCreationPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Created By Mohan on 24/03/2026
	public void enterDepartmentName(String depName) {

		try {
			waitForElementVisibility(departmentTxt, TIMEOUT, DriverManager.getWebDriver());

			sendKeys(departmentTxt, "Enter Department Name", depName, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "Department Name Entered Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Enter DepartmentName");
			throw e;
		}
	}

// Created By Mohan on 24/03/2026
	public void selectDiscount(String discountRule) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(discountRules, discountRule);
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "DiscountRule is Selected Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Select DiscountRule");
			throw e;
		}

	}

	// Created By Mohan on 24/03/2026
	public void selectParentDepartment(String parentDepartments) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(parentDepartment, parentDepartments);
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "Parent Department is Selected Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Select Parent Department");
			throw e;
		}

	}

	// Created By Mohan on 24/03/2026
	public void selectDepartmentHead(String departmentsHead) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(departmentHead, departmentsHead);
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "Department Head is Selected Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Select DepartmentHead");
			throw e;
		}

	}

	// Created By Mohan on 24/03/2026
	public void enterDepartmentDescription(String departmentText) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().backOffice_SetDropdownBoxValue(descriptionTxt, departmentText);
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "departmenttext is Entered Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Enter  Department Text");
			throw e;
		}

	}
	// Created By Mohan on 24/03/2026

	public void clickSaveButton() {

		try {
			clickCustom(saveButton, "Click on Save Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "Save Button Clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Click on Save Button");
			throw e;

		}
	}

	// Created By Mohan on 24/03/2026
	public void clickCloseButton() {

		try {
			clickCustom(closeButton, "Click on close Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "close Button Clicked Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Click on close Button");
			throw e;

		}
	}

	public void mandatroyErrorMessageValidation() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", departmentMandatoryErrorMessage);

			String actual = getElementText(departmentMandatoryErrorMessage, DriverManager.getWebDriver(), TIMEOUT);

			Assert.assertTrue(actual.contains("Field  'Department' must be entered."));

			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "-" + "successfully verified department mandatory error message");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Department mandatory error message",
					e);
			throw e;
		}
	}

	// Created By Mohan on 26/03/2026
	public void departmentWithSameNameErrorMessageValidation() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", departmentWithSameNameErrorMessage);

			String actual = getElementText(departmentWithSameNameErrorMessage, DriverManager.getWebDriver(), TIMEOUT);

			Assert.assertTrue(actual.contains("Department must be unique."));

			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "-" + "successfully verified department with same name error message");

		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "failed to verify Department with same name error message", e);
			throw e;
		}
	}

	// Created By Mohan on 30/03/2026
	public void clearDataInDepartmentNameTextField() {
		try {
			waitForElementVisibility(clearTxt, TIMEOUT, DriverManager.getWebDriver());

			clearCustom(clearTxt, "This is to clear Data", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentCreationPage.class).info(CLASS_NAME + "" + "Cleared data successfully ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Unable to Clear Data");
			throw e;
		}

	}

	// Created By Mohan on 30/03/2026
	public void enterDataInDepartmentNameTextField(String enterData) {
		try {
			waitForElementVisibility(clearTxt, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BODepartmentCreationPage.class)
					.info(CLASS_NAME + "" + "Department Name Entered Successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to Enter DepartmentName");
			throw e;
		}
	}
}
