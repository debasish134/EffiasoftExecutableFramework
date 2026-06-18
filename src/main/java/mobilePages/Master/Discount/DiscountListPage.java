package mobilePages.Master.Discount;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

//Priyanka Z 2-1-2026
public class DiscountListPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	public DiscountListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Priyanka Z 2-1-2026
	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Add\"]")
	private WebElement addIcon;
	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Search\"]")
	private WebElement searchIcon;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/etSearchView\"]")
	private WebElement searchBar;
	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Sort\"]")
	private WebElement sortingIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")
	private WebElement sortRecord;
	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
	private WebElement backIcon;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_status\"]")
	private WebElement discountStatus;

	// Priyanka Z 2-1-2026
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement yesBtnOfDelete;
	
	

	//Priyanka Z 6-1-2026
	@AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_header\"]")
	private List <WebElement> allDiscountNameList;


	
	// Priyanka Z 2-1-2026
	public void clickonAddIcon() {
		try {
			clickCustom(addIcon, "Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountListPage.class).info(CLASS_NAME + "-" + "add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon ", e);
			throw e;
		}
	}

	// Priyanka Z 2-1-2026
	public void clickonSearchIcon() {
		try {
			clickCustom(searchIcon, "search Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountListPage.class).info(CLASS_NAME + "-" + "serach icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add search ", e);
			throw e;
		}
	}

	// Priyanka Z 2-1-2026
	public void enterDataIntoDiscountSearchField(String discountName) {
		try {
			sendKeys(searchBar, " searchbar", discountName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountListPage.class).info(CLASS_NAME + "-" + "Discount value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to entered Discount Name", e);
			throw e;
		}
	}

	// Priyanka Z 2-1-2026
	public void clickOnSortingIcon() {
		try {
			clickCustom(sortingIcon, "sorting Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountListPage.class).info(CLASS_NAME + "-" + "sorting icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sorting search ", e);
			throw e;
		}
	}

	// Priyanka Z 2-1-2026
	public void clickOnBackIcon() {
		try {
			clickCustom(backIcon, "back Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DiscountListPage.class).info(CLASS_NAME + "-" + "sorting icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click back icon ", e);
			throw e;
		}
	}

	// Priyanka Z 2-1-2026
	public void validateCreatedDiscountWithNameInListPage(String discountName, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {

				By discountLocator = By.xpath("//android.widget.TextView[@text='" + discountName + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(discountLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(discountLocator);
				String discountNameText = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(discountNameText, discountName);

				BaseTest.getLogger(DiscountListPage.class)
						.info(CLASS_NAME + "-" + "payment mode" + discountName + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger()
						.error(CLASS_NAME + "-" + "Failed to click on payment mode '" + discountName + "'", e);
				throw e;
			}
		}

		else {

		}
	}

	// Priyanka Z ---->5-1-2026
	public void validateStatus(String status) {

		try {
			String maxInvoiceAmtText = discountStatus.getText();
			Assert.assertEquals(maxInvoiceAmtText, status);
			BaseTest.getLogger(DiscountCreationPage.class)
					.info(CLASS_NAME + "-" + "Sales Quantity Amount Header validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Sales Quantity Header validation fail", e);
			throw e;
		}

	}

	// Priyanka Z --------->5-1-2026

	public void clickOnYesOption() {
		try {
			clickCustom(yesBtnOfDelete, "yes option", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductBrandListPage.class).info(CLASS_NAME + "-" + "yes option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click yes option", e);
			throw e;
		}
	}

	// Priyanka Z --------->5-1-2026
	public void clearSearchBar() {
		try {
			clearCustom(searchBar, "clear search bar", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click brand searchBar ", e);
			throw e;
		}
	}

	// Priyanka Z --------->5-1-2026

	public void deleteDiscount(String discountName, String platform) {
		if (platform.equalsIgnoreCase("android")) {
			try {

				By paymentLocator = By.xpath("//android.widget.TextView[@text='" + discountName + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				// clickCustom(ele, "payment mode selected", timeout,
				// DriverManager.getMobileDriver());
				String discountNametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(discountNametext, discountName);

				swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
				clickOnYesOption();
				clearSearchBar();
				enterDataIntoDiscountSearchField(discountName);

				BaseTest.getLogger(DiscountCreationPage.class)
						.info(CLASS_NAME + "-" + "payment mode" + discountName + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger()
						.error(CLASS_NAME + "-" + "Failed to click on payment mode '" + discountName + "'", e);
				throw e;
			}
		}

	}

	// Priyanka Z --------->5-1-2026
	public void discountValidationAfterDelete(String discount, String platform, boolean shouldExist) {
		if (platform.equalsIgnoreCase("android")) {
			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				By categoryLocator = By.xpath("//android.widget.TextView[@text='" + discount + "']");

				List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

				if (shouldExist) {
					// Validation for created discount (it should exist)
					if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
						String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT,
								"text");
						Assert.assertEquals(actualText, discount, "discount name mismatch after creation!");
						BaseTest.getLogger(DiscountCreationPage.class)
								.info(CLASS_NAME + " - Category '" + discount + "' is displayed as expected.");
					} else {
						Assert.fail("discount '" + discount + "' not found after creation!");
					}
				} else {
					// Validation for discount (it should not exist)
					if (elements.isEmpty()) {
						BaseTest.getLogger(DiscountCreationPage.class).info(
								CLASS_NAME + " - Category '" + discount + "' is successfully deleted and not visible.");
					} else {
						Assert.fail("Category '" + discount + "' is still visible after deletion!");
					}
				}

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + discount, e);
				throw e;
			}
		} else {
			// Handle for ios if required
		}
	}

	
	

	// Priyanka Z --------->6-1-2026	
	public void clickOnDiscountSortingAndActionIcon() {
		try {
			clickCustom(sortingIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	
	// Priyanka Z --------->6-1-2026
	public void clickOnDiscountSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	
	// Priyanka Z --------->6-1-2026
	public void validateSortingCategoryRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
	    for (WebElement el : allDiscountNameList) {
	        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
	    }
	    
	    clickOnDiscountSortingAndActionIcon();
	    clickOnDiscountSortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    for (WebElement el : allDiscountNameList) {
	        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
	    }
	    
	 // Step 4: Verify Z→A  order
	    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
	    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
	    Collections.reverse(expectedAscendingList);
	    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

	    System.out.println("A→Z sorting verified successfully.");


	    System.out.println("Z→A sorting verified successfully.");
	    
	}
	




	
	
	
	
	
}
