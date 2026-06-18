package mobilePages.Master.VariantMaster;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Units.UnitsCreationPage;
import mobilePages.Master.Units.UnitsListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class OptionValueCreationPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	private WebElement searchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
	private WebElement sortingAndActionsIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_tax_rule")
	private WebElement addIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement optionValueSaveIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	private WebElement optionValueCancelIocn;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_option_value']")
	private WebElement optionValueField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement errorMsg;
	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Option Name']")
	private WebElement optionNameHeader;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Option Value']")
	private WebElement optionValueHeader;

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesIconInPopUp;
	
	
	public OptionValueCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void createdOptionName(String unit, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {
				// scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
				// scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode +
				// "']", DriverManager.getMobileDriver());
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));

				By unitLocator = By.xpath("//android.widget.EditText[@text='" + unit + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(unitLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(unitLocator);
				// clickCustom(ele, "payment mode selected", timeout,
				// DriverManager.getMobileDriver());
				String unitnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(unitnametext, unit);

				BaseTest.getLogger(UnitsListPage.class)
						.info(CLASS_NAME + "-" + "unit name" + unit + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on unit name '" + unit + "'", e);
				throw e;
			}
		}

		else {

		}
	}

	public void optionNameHeaderValidation() {

		try {
			String unitcodetext = getAttributeValue(optionNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(unitcodetext, "Option Name");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Option Name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Option Name validation fail", e);
			throw e;
		}

	}

	public void optionvalueHeaderValidation() {

		try {
			String unitcodetext = getAttributeValue(optionValueHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(unitcodetext, "Option Value");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Option Value validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Option Value validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoOptionNameField(String optionvalue) {
		try {
			sendKeys(optionValueField, "optionValueField", optionvalue, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsCreationPage.class).info(CLASS_NAME + "-" + "optionvalue value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter optionvalue value", e);
			throw e;
		}
	}

	public void clickOnOptionvalueAddIcon() {
		try {
			clickCustom(addIcon, "New Optionvalue creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "New optionvalue creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click optionvalue creation add icon", e);
			throw e;
		}
	}

	public void clickOnOptionvalueSaveIcon() {
		try {
			clickCustom(optionValueSaveIocn, "New optionvalue creation save icon", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "New optionvalue creation save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click optionvalue creation save icon", e);
			throw e;
		}
	}

	public void clickOnOptionvalueCancelIcon() {
		try {
			clickCustom(optionValueCancelIocn, "New optionvalue creation cancel icon", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "New optionvalue creation cancel icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click optionvalue creation cancel icon", e);
			throw e;
		}
	}

	public void clickOnOptionValueBackIcon() {
		try {
			clickCustom(backIcon, "OptionName back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(CLASS_NAME + "-" + "OptionName back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click OptionName back icon", e);
			throw e;
		}
	}

	public void clickOnOptionValueSearchIcon() {
		try {
			clickCustom(searchIocn, "OptionName search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "OptionName search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click OptionName search icon", e);
			throw e;
		}
	}

	public void enterDataIntoOptionvalueSearchField(String unitName) {
		try {
			clearCustom(searchBar, "OptionName searchbar", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(searchBar, "OptionName searchbar", unitName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(CLASS_NAME + "-" + "OptionName value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to enter OptionName", e);
			throw e;
		}
	}

	public void optionValueErrorMsgValidation() {

		try {
			String unitcodetext = getAttributeValue(errorMsg, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(unitcodetext, "Please enter option value");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "unit code validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "optionNameErrorMsg validation fail", e);
			throw e;
		}

	}
	
	
	public void existingoptionValueErrorMsgValidation() {

		try {
			String unitcodetext = getAttributeValue(errorMsg, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(unitcodetext, "Option value already exists");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "unit code validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "optionNameErrorMsg validation fail", e);
			throw e;
		}

	}

	public void selectOptionValue(String unit, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {
				// scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
				// scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode +
				// "']", DriverManager.getMobileDriver());
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));

				By unitLocator = By.xpath("//android.widget.TextView[@text='" + unit + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(unitLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(unitLocator);
				// clickCustom(ele, "payment mode selected", timeout,
				// DriverManager.getMobileDriver());
				String unitnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(unitnametext, unit);

				BaseTest.getLogger(UnitsListPage.class)
						.info(CLASS_NAME + "-" + "unit name" + unit + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on unit name '" + unit + "'", e);
				throw e;
			}
		}

		else {

		}
	}
	
	
	
	public void optionValueValidationAfterDelete(String optionValue, String platform, boolean shouldExist) {
	    if (platform.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + optionValue + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
	                    Assert.assertEquals(actualText, optionValue, "Category name mismatch after creation!");
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - Category '" + optionValue + "' is displayed as expected.");
	                } else {
	                    Assert.fail("Category '" + optionValue + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - Category '" + optionValue + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Category '" + optionValue + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + optionValue, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}
	
	public void deleteOptionValue(String productName) {
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']"));
		//swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product swipe happen successfully");
		clickCustom(yesIconInPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product deleted successfully");
	}

	
	
	

	public void mandatoryFieldValidation(String optionName) {
		clickOnOptionvalueAddIcon();
		optionNameHeaderValidation();
		createdOptionName(optionName, BaseTest.platformType);
		optionvalueHeaderValidation();
		clickOnOptionvalueSaveIcon();
		optionValueErrorMsgValidation();
		clickOnOptionvalueCancelIcon();
		clickOnOptionValueBackIcon();

	}

	public void createoptionValue(String optionName, String optionvalue) {
		clickOnOptionvalueAddIcon();
		optionNameHeaderValidation();
		createdOptionName(optionName, BaseTest.platformType);
		optionvalueHeaderValidation();
		enterDataIntoOptionNameField(optionvalue);

		clickOnOptionvalueSaveIcon();

	}
	
	
	public void createExistingoptionValue(String optionName, String optionvalue) {
		try {
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		clickOnOptionvalueAddIcon();
		optionNameHeaderValidation();
		createdOptionName(optionName, BaseTest.platformType);
		optionvalueHeaderValidation();
		enterDataIntoOptionNameField(optionvalue);

		clickOnOptionvalueSaveIcon();
		existingoptionValueErrorMsgValidation();
		clickOnOptionvalueCancelIcon();

	}

}
