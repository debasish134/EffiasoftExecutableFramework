package mobilePages.Master.VariantMaster;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Units.UnitsCreationPage;
import mobilePages.Master.Units.UnitsListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class OptionNameCreationPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	private WebElement searchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsAddDark\"]")
	private WebElement addIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
	private WebElement sortingAndActionsIocn;
	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement optionNameSaveIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	private WebElement optionNameCancelIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement errorMsg;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_remarks']")
	private WebElement optionNameField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/headerTxtView")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement optionNameHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/iv_edit")
	private WebElement editIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesIconInPopUp;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecordByName;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_name")private List<WebElement> allProductNames;

	public OptionNameCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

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

	public void enterDataIntoOptionNameField(String optionName) {
		try {
			clearCustom(optionNameField, "optionNameField", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(optionNameField, "optionNameField", optionName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsCreationPage.class).info(CLASS_NAME + "-" + "optionName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter optionName value", e);
			throw e;
		}
	}

	public void clickOnOptionNameAddIcon() {
		try {
			clickCustom(addIcon, "New OptionName creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "New OptionName creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click OptionName creation add icon", e);
			throw e;
		}
	}

	public void clickOnOptionNameEditIcon() {
		try {
			clickCustom(editIcon, "New OptionName editicon icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "New OptionName editicon icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click OptionName editicon icon", e);
			throw e;
		}
	}

	public void clickOnOptionNameSaveIcon() {
		try {
			clickCustom(optionNameSaveIocn, "New OptionName creation save icon", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "New OptionName creation save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click unit creation save icon", e);
			throw e;
		}
	}

	public void clickOnOptionNameCancelIcon() {
		try {
			clickCustom(optionNameCancelIocn, "New OptionName creation cancel icon", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "New OptionName creation cancel icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click unit creation cancel icon", e);
			throw e;
		}
	}

	public void clickOnOptionNameBackIcon() {
		try {
			clickCustom(backIcon, "OptionName back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(CLASS_NAME + "-" + "OptionName back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click OptionName back icon", e);
			throw e;
		}
	}

	public void clickOnOptionNameSearchIcon() {
		try {
			clickCustom(searchIocn, "OptionName search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class)
					.info(CLASS_NAME + "-" + "OptionName search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click OptionName search icon", e);
			throw e;
		}
	}

	public void enterDataIntoOptionNameSearchField(String unitName) {
		try {
			clearCustom(searchBar, "OptionName searchbar", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(searchBar, "OptionName searchbar", unitName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(CLASS_NAME + "-" + "OptionName value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to enter OptionName", e);
			throw e;
		}
	}

	public void selectOptionName(String unit, String platform) {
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

	public void selectSearchedOptionName(String unit, String platform) {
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
				clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());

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

	public void optionNameErrorMsgValidation() {

		try {
			String unitcodetext = getAttributeValue(errorMsg, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(unitcodetext, "Please enter option name");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "unit code validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "optionNameErrorMsg validation fail", e);
			throw e;
		}

	}

	public void optionNameExistErrorMsgValidation() {

		try {
			String unitcodetext = getAttributeValue(errorMsg, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(unitcodetext, "Option Name already exists");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "unit code validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "optionNameErrorMsg validation fail", e);
			throw e;
		}

	}

	public void deleteOptionName(String productName) {
		waitForElementVisibility(
				DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='" + productName + "']")),
				TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver()
				.findElement(By.xpath("//android.widget.TextView[@text='" + productName + "']"));
		// swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "product swipe happen successfully");
		clickCustom(yesIconInPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "product deleted successfully");
	}

	public void mandatoryFieldValidation() {
		clickOnOptionNameAddIcon();
		clickOnOptionNameSaveIcon();
		optionNameErrorMsgValidation();
		clickOnOptionNameCancelIcon();
		clickOnOptionNameBackIcon();

	}

	public void createoptionName(String optionName) {
		clickOnOptionNameAddIcon();
		optionNameHeaderValidation();
		enterDataIntoOptionNameField(optionName);

		clickOnOptionNameSaveIcon();

	}

	public void verifyExistingoptionNameErrorMsg(String optionName) {
		clickOnOptionNameAddIcon();
		optionNameHeaderValidation();
		enterDataIntoOptionNameField(optionName);
		clickOnOptionNameSaveIcon();
		optionNameExistErrorMsgValidation();
		clickOnOptionNameCancelIcon();

	}

	public void editOptionName(String optionName) {
		clickOnOptionNameEditIcon();
		enterDataIntoOptionNameField(optionName);
		clickOnOptionNameSaveIcon();
	}
	
	
	public void clickOnProductSortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIocn, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	public void clickOnProductSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecordByName, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	public void swipeUp() {
	    AppiumDriver driver = DriverManager.getMobileDriver();
	    org.openqa.selenium.Dimension size = driver.manage().window().getSize();

	    int startX = size.width / 2;
	    int startY = (int) (size.height * 0.75);
	    int endY = (int) (size.height * 0.35);

	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	    Sequence swipe = new Sequence(finger, 1);

	    swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
	    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	    swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
	    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(Arrays.asList(swipe));
	}
	
	private boolean swipeUpAndCheckEnd() {

	    List<String> before = new ArrayList<>();
	    for (WebElement el : allProductNames) {
	        before.add(el.getText().trim());
	    }

	    swipeUp(); // new non-deprecated swipe

	    List<String> after = new ArrayList<>();
	    for (WebElement el : allProductNames) {
	        after.add(el.getText().trim());
	    }

	    // If both lists same → no new elements → end reached
	    return before.equals(after);
	}

	public List<String> getAllVariantsNamesWithScroll() {

	    Set<String> uniqueNames = new LinkedHashSet<>();
	    int maxScroll = 20;

	    for (int i = 0; i < maxScroll; i++) {

	        // Add current screen's elements
	        for (WebElement el : allProductNames) {
	            String text = el.getText().trim();
	            if (!text.isEmpty()) {
	                uniqueNames.add(text);
	            }
	        }

	        // If end reached, stop
	        if (swipeUpAndCheckEnd()) {
	            break;
	        }
	    }

	    return new ArrayList<>(uniqueNames);
	}
	
	
	
	public void validateSortingProductRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
		List<String> names = getAllVariantsNamesWithScroll();
		
	    for (String el : names) {
	        //beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());	
	    	beforeSortList.add(el);
	    }
	    
	    clickOnProductSortingAndActionIcon();
	    clickOnProductSortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    for (WebElement el : allProductNames) {
	        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
	    }
	    
	 // Step 4: Verify Z→A  order
	    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
	    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
	    Collections.reverse(expectedAscendingList);
	    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

	    System.out.println("A→Z sorting verified successfully.");

	    
	}

}
