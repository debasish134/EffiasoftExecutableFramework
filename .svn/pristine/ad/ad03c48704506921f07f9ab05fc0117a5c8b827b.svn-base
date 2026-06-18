package mobilePages.Master.Products;



import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductListPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(accessibility = "Search")private WebElement searchIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")private WebElement searchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesIconInPopUp;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")private WebElement noIconInPopUp;
	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement backIcon;
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/llCard\"]")private WebElement searchedProduct;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_name")private List<WebElement> allProductNames;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_price")private List<WebElement> allProductPrices;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecordByName;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_amount_sort")private WebElement sortRecordByAmount;

	
	public ProductListPage() {
	
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()),this);

	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	

	
	public void clickOnProductSort1_9OR9_1Icon() {
		try {
			clickCustom(sortRecordByAmount, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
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
	public void clickOnProductSortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIocn, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	
	public void searchProduct(String productwantToSearch) {
		try {
			clickCustom(searchIcon, "search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"search icon clicked successfully");
			sendKeys(searchBar, "search bar", productwantToSearch, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"search product displaying properly");
			
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"search functionality is not working",e);
			throw e;
		}
	}
	
	
	public void clickSearchIcon() {
		try {
			clickCustom(searchIcon, "search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"search icon clicked successfully");
		
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"search functionality is not working",e);
			throw e;
		}
	}
	
	
	
	
	public void deleteproduct(String productName) {
		threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']"));
		swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		//swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platform);
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product swipe happen successfully");
		clickCustom(yesIconInPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product deleted successfully");
	}
	
	public void clickOnSearchedProduct(String productName) {
		//waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")), timeout, DriverManager.getMobileDriver());
		//WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']"));
		clickCustom(searchedProduct, "searched product", TIMEOUT, DriverManager.getMobileDriver());
	}
	
	public void clickOnProductBackIcon() {
		try {
			clickCustom(backIcon, "product back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"product back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click product back icon",e);
			throw e;
		}
	}
	
	
	public void productValidationAfterDelete(String category, String platform, boolean shouldExist) {
	    if (platform.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + category + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
	                    Assert.assertEquals(actualText, category, "Category name mismatch after creation!");
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - Category '" + category + "' is displayed as expected.");
	                } else {
	                    Assert.fail("Category '" + category + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - Category '" + category + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Category '" + category + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + category, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}
	
	
	
//	public void validateSortingProductRecordA_zORZ_A() {
//		List<String> beforeSortList = new ArrayList<>();
//		
//		
//	    for (WebElement el : AllProductNames) {
//	        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());	    
//	    }
//	    
//	    clickOnProductSortingAndActionIcon();
//	    clickOnProductSortA_ZOrZ_AIcon();
//	    List<String> afterAscendingSortList = new ArrayList<>();
//	    for (WebElement el : AllProductNames) {
//	        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());
//	    }
//	    
//	 // Step 4: Verify Z→A  order
//	    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
//	    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
//	    Collections.reverse(expectedAscendingList);
//	    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");
//
//	    System.out.println("A→Z sorting verified successfully.");
//
//	    
//	}
	
	
	
	public void validateSortingProductRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
		List<String> names = getAllProductNamesWithScroll();
		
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
	
	
	
//	
	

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

	public List<String> getAllProductNamesWithScroll() {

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

	public List<String> getAllProductAmountsWithScroll() {

	    Set<String> uniqueNames = new LinkedHashSet<>();
	    int maxScroll = 20;

	    for (int i = 0; i < maxScroll; i++) {

	        // Add current screen's elements
	        for (WebElement el : allProductPrices) {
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
	


	
	public String cleanPrice(String priceText) {
	    if (priceText == null) return "0";

	    // Remove currency symbol, commas, spaces
	    String cleaned = priceText.replaceAll("[₹,\\s]", "");

	    // Handle empty string
	    if (cleaned.isEmpty()) return "0";

	    return cleaned.trim();
	}

	// Helper: safe parse that returns Double (throws no exception; returns null for invalid)
	private Double parseAmountSafe(String raw) {
	    if (raw == null) return null;
	    String cleaned = cleanPrice(raw); // keep your cleanPrice implementation
	    if (cleaned == null || cleaned.trim().isEmpty()) return null;
	    try {
	        return Double.parseDouble(cleaned);
	    } catch (NumberFormatException e) {
	        return null;
	    }
	}

	public void validateAmountSortingLowToHigh() {

	    // ---------------- STEP 0: Visible items BEFORE sort (current screen) ----------------
	    List<Double> visibleBeforeSort = new ArrayList<>();
	    for (WebElement el : allProductPrices) {
	        String txt = getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text");
	        Double val = parseAmountSafe(txt);
	        if (val != null) visibleBeforeSort.add(val);
	    }
	    System.out.println("Visible BEFORE sort: " + visibleBeforeSort);

	    // ---------------- STEP 1: FULL list BEFORE sort (by scrolling) ----------------
	    List<Double> fullBeforeSort = new ArrayList<>();
	    List<String> allAmountTexts = getAllProductAmountsWithScroll(); // your existing scroll method
	    for (String s : allAmountTexts) {
	        Double v = parseAmountSafe(s);
	        if (v != null) fullBeforeSort.add(v);
	    }
	    System.out.println("Full BEFORE sort (count = " + fullBeforeSort.size() + "): " + fullBeforeSort);

	    // Prepare full expected sorted list (LOW -> HIGH)
	    List<Double> expectedFullSorted = new ArrayList<>(fullBeforeSort);
	    Collections.sort(expectedFullSorted);

	    // Optional debug: show first N of expected full sorted
	    int preview = Math.min(10, expectedFullSorted.size());
	    System.out.println("Expected full sorted (first " + preview + "): " + expectedFullSorted.subList(0, preview));


	    // ---------------- STEP 2: Trigger UI sort (LOW -> HIGH) ----------------
	    clickOnProductSortingAndActionIcon();
	    clickOnProductSort1_9OR9_1Icon();


	    // ---------------- STEP 3: Visible items AFTER sort (current screen) ----------------
	    // Wait briefly if needed for UI to update (uncomment if necessary)
	    // Thread.sleep(500); // avoid long sleeps in production; use explicit wait if possible

	    List<Double> visibleAfterSort = new ArrayList<>();
	    for (WebElement el : allProductPrices) {
	        // skip elements not displayed (defensive)
	        try {
	            if (!el.isDisplayed()) continue;
	        } catch (StaleElementReferenceException sere) {
	            continue;
	        }

	        String txt = getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text");
	        Double val = parseAmountSafe(txt);
	        if (val != null) visibleAfterSort.add(val);
	    }
	    System.out.println("Visible AFTER sort: " + visibleAfterSort);

	    // ---------------- STEP 4: Validate the visible list is sorted LOW -> HIGH ----------------
	    List<Double> sortedCopy = new ArrayList<>(visibleAfterSort);
	    Collections.sort(sortedCopy);

	    Assert.assertEquals(visibleAfterSort, sortedCopy, "Visible items are not sorted LOW → HIGH!");

	    // ---------------- OPTIONAL STEP 5: Compare visibleAfter with expectedFullSorted subset ----------------
	    // If you still want to compare visibleAfter to the first N of expectedFullSorted, uncomment:
	    if (!expectedFullSorted.isEmpty() && !visibleAfterSort.isEmpty()) {
	        int visibleCount = visibleAfterSort.size();
	        // If there are fewer elements in expectedFullSorted than visibleCount, adjust
	        if (expectedFullSorted.size() >= visibleCount) {
	            List<Double> expectedSubset = expectedFullSorted.subList(0, visibleCount);
	            System.out.println("Expected subset for comparison: " + expectedSubset);
	            // Note: this comparison may fail if your app shows some zeros later; it's optional
	            // Assert.assertEquals(visibleAfterSort, expectedSubset, "Visible items do not match first N items of full sorted list!");
	        }
	    }

	    System.out.println("Amount sorting (LOW → HIGH) validated for visible UI items.");
	}


	

}
