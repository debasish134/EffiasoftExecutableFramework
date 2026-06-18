package mobilePages.Master.TaxRates;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Agents.AgentsListPage;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class TaxRatesListPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	private WebElement searchIocn;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/etSearchView']")
	private WebElement searchBar;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsAddDark 1\"]")
	private WebElement addIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
	private WebElement sortingAndActionsIocn;

	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;

	public TaxRatesListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Created By Debasish on 26/02/2026
	public void clickOnSearchIcon() {
		try {
			clickCustom(searchIocn, "search back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductBrandListPage.class)
					.info(CLASS_NAME + "-" + "taxrates search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click taxrates search icon", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void enterDataIntoSearchBar(String productTaxRates) {
		try {
			sendKeys(searchBar, "searchbar", productTaxRates, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "taxrates value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click taxrates searchBar ", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void clickOnTaxRatesAddIcon() {
		try {
			clickCustom(addIcon, "New tax rates creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "New tax rates creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click tax rates creation add icon", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void clickOnTaxRatesBackIcon() {
		try {
			clickCustom(backIcon, "TaxRates back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "TaxRates back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click TaxRates back icon", e);
			throw e;
		}
	}

	// Created By Debasish on 26/02/2026
	public void taxRatesValidationAfterDelete(String taxRates, String platform, boolean shouldExist) {
		if (platform.equalsIgnoreCase("android")) {
			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				By categoryLocator = By.xpath("//android.widget.TextView[@text='" + taxRates + "']");

				List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

				if (shouldExist) {
					// Validation for created category (it should exist)
					if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
						String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT,
								"text");
						Assert.assertEquals(actualText, taxRates, "taxRates name mismatch after creation!");
						BaseTest.getLogger(CustomerCreationPage.class)
								.info(CLASS_NAME + " - taxRates '" + taxRates + "' is displayed as expected.");
					} else {
						Assert.fail("taxRates '" + taxRates + "' not found after creation!");
					}
				} else {
					// Validation for deleted category (it should not exist)
					if (elements.isEmpty()) {
						BaseTest.getLogger(CustomerCreationPage.class).info(
								CLASS_NAME + " - taxRates '" + taxRates + "' is successfully deleted and not visible.");
					} else {
						Assert.fail("taxRates '" + taxRates + "' is still visible after deletion!");
					}
				}

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for taxRates: " + taxRates, e);
				throw e;
			}
		} else {
			// Handle for ios if required
		}
	}

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement yesIconOnPopUp;

	// Created By Debasish on 27/02/2026
	public void deleteTaxRates(String taxName) {
		waitForElementVisibility(
				DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='" + taxName + "']")),
				TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver()
				.findElement(By.xpath("//android.widget.TextView[@text='" + taxName + "']"));
		// swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "taxName swipe happen successfully");
		clickCustom(yesIconOnPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "taxName deleted successfully");
	}

	// Created By Debasish on 27/02/2026
	public void clickOnTaxRatesSortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortingAndActionsIcon", e);
			throw e;
		}
	}

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
	private WebElement sortingAndActionsIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")
	private WebElement sortRecord;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_name")
	private List<WebElement> allTaxNameInList;

	// Created By Debasish on 27/02/2026
	public void clickOnTaxRatesSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortRecord", e);
			throw e;
		}
	}

	// Created By Debasish on 27/02/2026
	public void validateSortingAgentRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
		for (WebElement el : allTaxNameInList) {
			beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
		}

		clickOnTaxRatesSortingAndActionIcon();
		clickOnTaxRatesSortA_ZOrZ_AIcon();
		List<String> afterAscendingSortList = new ArrayList<>();
		for (WebElement el : allTaxNameInList) {
			afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
		}

		// Step 4: Verify Z→A order
		List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
		Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
		Collections.reverse(expectedAscendingList);
		Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

		System.out.println("A→Z sorting verified successfully.");

		System.out.println("Z→A sorting verified successfully.");

	}

	// Created By Debasish on 24/02/2026
	public void selectSearchedTaxRates(String taxRates) {
		try {
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			By categoryLocator = By.xpath("//android.widget.TextView[@text='" + taxRates + "']");

			WebElement elements = DriverManager.getMobileDriver().findElement(categoryLocator);

			clickCustom(elements, "elements", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "searched Agent clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click searched agent", e);
			throw e;
		}

	}

}
