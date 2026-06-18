package mobilePages.Master.Departments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class DepartmentCreationPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Department']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value=\"Department\"]")
	private WebElement departmentNameHeader;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_department_name']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField")
	private WebElement departmentTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Department with same name already exists']")
	private WebElement departmentExistErrorMessage;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Discount Name']")
	private WebElement discountNameHeaderText;

	// created by Harika(16th feb 2026)
	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id=\"cloud.effiasoft.justbillingstd:id/spn_department_discountRule\"]")
	private WebElement discountNameDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement discountNameDropdownSearchBar;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\" and @text=\"10% Discount\"]")
	private WebElement selectDiscountDropdown_Value;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Description']")
	private WebElement descriptionHeaderText;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	private WebElement brandDescriptionTextField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_dept_save")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"SAVE\"]")
	private WebElement saveIocn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement mandatoryErrorMsg;

	@AndroidFindBy(accessibility = "Navigate up")
	private WebElement backIcon;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Department with same name already exists']")
	private WebElement departmentNameExistErrormessage;

	public DepartmentCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void departmentHeaderValidation(String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {
				String categorynametext = getAttributeValue(departmentNameHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "text");
				Assert.assertEquals(categorynametext, "Department");
				BaseTest.getLogger(DepartmentCreationPage.class)
						.info(CLASS_NAME + "-" + "Department name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Department name validation fail", e);
				throw e;
			}
		} else {
			try {
				String categorynametext = getAttributeValue(departmentNameHeader, DriverManager.getMobileDriver(),
						TIMEOUT, "value");
				Assert.assertEquals(categorynametext, "Department");
				BaseTest.getLogger(DepartmentCreationPage.class)
						.info(CLASS_NAME + "-" + "Department name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Department name validation fail", e);
				throw e;
			}

		}

	}

	public void enterDataIntoDepartmentnameField(String departmentname) {
		try {
			sendKeys(departmentTextField, "DepartmenttextField", departmentname, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(DepartmentCreationPage.class)
					.info(CLASS_NAME + "-" + "Department value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Department name ", e);
			throw e;
		}
	}

	public void departmentNameExistErrorMessageValidation() {

		try {
			String departmentnameexisterrortext = getAttributeValue(departmentExistErrorMessage,
					DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(departmentnameexisterrortext, "Department with same name already exists");
			BaseTest.getLogger(DepartmentCreationPage.class).info(CLASS_NAME + "-"
					+ "department with the same name already exists error message validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(
					CLASS_NAME + "-" + "department with the same name already exists error message validation fail", e);
			throw e;
		}

	}

	public void discountNameHeaderValidation() {

		try {
			String discountnametext = getAttributeValue(discountNameHeaderText, DriverManager.getMobileDriver(),
					TIMEOUT, "text");
			Assert.assertEquals(discountnametext, "Discount Name");
			BaseTest.getLogger(DepartmentCreationPage.class)
					.info(CLASS_NAME + "-" + "Discount Name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Discount Name validation fail", e);
			throw e;
		}

	}

	public void clickDiscountNameDropdown() {
		try {
			clickCustom(discountNameDropdown, "discountNameDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DepartmentCreationPage.class)
					.info(CLASS_NAME + "-" + "discount name dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click discount name dropdown ", e);
			throw e;
		}
	}

	// discountNameDropdownSearchBar
	public void enterDataIntodiscountNameDropdownSearchBarField(String departmentname, String Platform) {
		if (Platform.equalsIgnoreCase("android")) {

			try {
				sendKeys(discountNameDropdownSearchBar, "DepartmenttextField", departmentname, TIMEOUT,
						DriverManager.getMobileDriver());
				BaseTest.getLogger(DepartmentCreationPage.class)
						.info(CLASS_NAME + "-" + "Department value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Department name ", e);
				throw e;
			}
		}

		else {

			// IOS code
		}
	}

	public void selectDiscountDropdownoptionValue(String discountOption) {
		try {

			clickCustom(selectDiscountDropdown_Value, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "pricecatalog Selected from the dropdown successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select pricecatalog '"
					+ selectDiscountDropdown_Value + "' from the dropdown", e);
			throw e;
		}
	}

	public void descrriptionHeaderValidation() {

		try {
			String discountnametext = getAttributeValue(descriptionHeaderText, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(discountnametext, "Description");
			BaseTest.getLogger(DepartmentCreationPage.class)
					.info(CLASS_NAME + "-" + "Description validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Description validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoDescriptionField(String description) {
		try {
			sendKeys(brandDescriptionTextField, "description", description, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DepartmentCreationPage.class)
					.info(CLASS_NAME + "-" + "description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter description value", e);
			throw e;
		}
	}

	public void clickDepartmentSaveIcon() {
		try {
			clickCustom(saveIocn, "save icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product department save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to department click save icon", e);
			throw e;
		}
	}

	public void deparmationCreation_withAllDetails(String platform, String departmentName, String discountName,
			String description) {

		if (platform.equalsIgnoreCase("android")) {
			departmentHeaderValidation(BaseTest.platformType);
			enterDataIntoDepartmentnameField(departmentName);
			discountNameHeaderValidation();
			clickDiscountNameDropdown();
			enterDataIntodiscountNameDropdownSearchBarField(discountName, BaseTest.platformType);
			selectDiscountDropdownoptionValue(discountName);
			descrriptionHeaderValidation();
			enterDataIntoDescriptionField(description);
			clickDepartmentSaveIcon();
		}

		else {

			// IOS code
		}
	}

	public void deparmationCreation_withMandatoryDetails(String platform, String departmentName) {

		if (platform.equalsIgnoreCase("android")) {
			departmentHeaderValidation(BaseTest.platformType);
			enterDataIntoDepartmentnameField(departmentName);
			clickDepartmentSaveIcon();
		}

		else {

			// IOS code
		}
	}

	// created by Harika(16th feb 2026)
	public void editdepartmentWithOtherDetails(String platform, String discountName, String description) {

		if (platform.equalsIgnoreCase("android")) {
			departmentHeaderValidation(BaseTest.platformType);
			discountNameHeaderValidation();
			clickDiscountNameDropdown();
			enterDataIntodiscountNameDropdownSearchBarField(discountName, BaseTest.platformType);
			selectDiscountDropdownoptionValue(discountName);
			descrriptionHeaderValidation();
			enterDataIntoDescriptionField(description);
			clickDepartmentSaveIcon();
		}

		else {

			// IOS code
		}
	}

	public void validationMessageForMandatoryFields(String platform) {

		if (platform.equalsIgnoreCase("android")) {

			try {

				String strErrorMsg = DriverManager.getMobileDriver().findElement(By.xpath(
						"//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/errorTxtView\"]"))
						.getText();
				Assert.assertEquals(strErrorMsg.trim(), "Please enter a department Name");
				BaseTest.getLogger(ProductBrandCreationPage.class)
						.info(CLASS_NAME + "-" + "Please enter a department Name error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger()
						.error(CLASS_NAME + "-" + "Please enter a department Name error message validation fail", e);
				throw e;
			}
		}

		else {

		}

	}

	// created by Debasish(19th feb 2026)
	public void mandatoryFieldErrorMsgValidation() {

		try {
			String parentcategorytext = getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Please enter a department Name");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Please enter a department Name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please enter a department Name validation fail", e);
			throw e;
		}

	}

	// created by Debasish(19th feb 2026)
	public void clickOnDepartmentBackIcon() {
		try {
			clickCustom(backIcon, "brand back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "brand back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click brand back icon", e);
			throw e;
		}
	}

	// created by Debasish(19th feb 2026)
	public void departmentNameExistErrorMessageValidation(String platform) {

		if (platform.equalsIgnoreCase("android")) {

			try {
				String categorynameexisterrortext = getAttributeValue(departmentNameExistErrormessage,
						DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(categorynameexisterrortext, "Department with same name already exists");
				BaseTest.getLogger(ProductCategoryCreationPage.class)
						.info(CLASS_NAME + "-" + "Department with same name already exists error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Department with same name already exists error message validation fail",
						e);
				throw e;
			}
		}

		else {
			try {
				String categorynameexisterrortext = getAttributeValue(departmentNameExistErrormessage,
						DriverManager.getMobileDriver(), TIMEOUT, "label");
				Assert.assertEquals(categorynameexisterrortext, "Department with same name already exists");
				BaseTest.getLogger(ProductCategoryCreationPage.class)
						.info(CLASS_NAME + "-" + "category name exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "category name exist error message validation fail",
						e);
				throw e;
			}
		}

	}

}
