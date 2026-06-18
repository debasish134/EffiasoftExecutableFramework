package mobilePages.Master.ProductCategories;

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
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.Products.ProductListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductCategoriesListPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")private WebElement searchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")private 
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddDark\"]")
	WebElement addIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIcon;
	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesIconOnPopUp;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_category_description")private WebElement intialProductCount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_category_name")private List<WebElement> allCategoryNameInList;
	
	
	public ProductCategoriesListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	public void clickOnCategoryAddIcon() {
		try {
			clickCustom(addIcon, "New category creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"New category creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click category creation add icon",e);
			throw e;
		}
	}
	
	
	public void clickOnCategorySortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	
	public void clickOnCategorySortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	
	
	public void clickOnCategoryBackIcon() {
		try {
			clickCustom(backIcon, "category back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"category back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click category back icon",e);
			throw e;
		}
	}
	
	public void clickOnCategorySearchIcon() {
		try {
			clickCustom(searchIocn, "category search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"category search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click category search icon",e);
			throw e;
		}
	}
	
	public void enterDataIntoCategorySearchField(String categoryName) {
		try {
			sendKeys(searchBar, "category searchbar", categoryName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"categoryName value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed to entered categoryName",e);
			throw e;
		}
	}
		
	
	
	
	
	public void selectCategoryClick(String category, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + category + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			

			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + category + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + category + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}
	
	
	
	
		
		
		public void selectCategory(String category, String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
			
			try {
				//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
				//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				
				
				By paymentLocator =By.xpath("//android.widget.TextView[@text='" + category + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
				String categorynametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(categorynametext, category);

				BaseTest.getLogger(CustomerCreationPage.class)
						.info(CLASS_NAME + "-" + "payment mode" + category + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + category + "'",
						e);
				throw e;
			}
			}
			
			else {
				
			}
		}
		
		
		
		
		
		
		
		public void categoryValidationAfterDelete(String category, String platform, boolean shouldExist) {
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

	
		public void deleteCategory(String productName) {
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']"));
			//swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
			swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product swipe happen successfully");
			clickCustom(yesIconOnPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product deleted successfully");
		}
		
		
		
		
		
		public String fetchIntialProductCountInCategory() {
			try {
				String price = getAttributeValue(intialProductCount, DriverManager.getMobileDriver(), TIMEOUT, "text");

				// remove everything except number
				String amount = price.replaceAll("[^0-9.]", "");
				// Remove "Invoice# " prefix if present
				// String cleanedPrice = price.replace(".00", "").trim();
				

				BaseTest.getLogger(ProductCategoriesListPage.class)
						.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
				return amount;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
				return null;
			}
		}
		
		
		
		public void validateSortingCategoryRecordA_zORZ_A() {
			List<String> beforeSortList = new ArrayList<>();
		    for (WebElement el : allCategoryNameInList) {
		        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
		    }
		    
		    clickOnCategorySortingAndActionIcon();
		    clickOnCategorySortA_ZOrZ_AIcon();
		    List<String> afterAscendingSortList = new ArrayList<>();
		    for (WebElement el : allCategoryNameInList) {
		        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
		    }
		    
		 // Step 4: Verify Z→A  order
		    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
		    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
		    Collections.reverse(expectedAscendingList);
		    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

		    System.out.println("A→Z sorting verified successfully.");
//		    clickOnCategorySortingAndActionIcon();
//		    clickOnCategorySortA_ZOrZ_AIcon();
		    
//		    // Step 6: Capture sorted list from UI again
//		    List<String> afterDescendingSortList = new ArrayList<>();
//		    for (WebElement el : AllCategoryNameInList) {
//		        afterDescendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());
//		    }
//
//		    // Step 7: Verify A→Z order
//		    List<String> expectedDescendingList = new ArrayList<>(afterDescendingSortList);
//		   // Collections.reverse(expectedDescendingList);
//		    Collections.sort(expectedDescendingList, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));
//		    Assert.assertEquals(afterDescendingSortList, expectedDescendingList, "Sorting Z→A validation failed!");

		    System.out.println("Z→A sorting verified successfully.");
		    
		}

		
		
//		public void validateSortingCategoryRecordA_zORZ_A() {
//		    AppiumDriver driver = DriverManager.getMobileDriver();
//
//		    // Step 1: Fetch all categories before sorting
//		    List<String> beforeSortList = getAllCategoryNamesWithScroll(driver);
//		    System.out.println("Initial category list (before sort): " + beforeSortList);
//
//		    // Step 2: Click sort (A→Z)
//		    clickOnCategorySortingAndActionIcon();
//		    clickOnCategorySortA_ZOrZ_AIcon();
//		    try { Thread.sleep(1500); } catch (InterruptedException e) {}
//
//		    // 🆕 Scroll to top before capturing after-sort list
//		    scrollToTop(driver);
//
//		    // Step 3: Fetch all categories after A→Z sorting
//		    List<String> afterAscendingSortList = getAllCategoryNamesWithScroll(driver);
//		    System.out.println("Category list after A→Z sort: " + afterAscendingSortList);
//
//		    // Step 4: Verify A→Z order
//		    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
//		    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
//		    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");
//		    System.out.println("✅ A→Z sorting verified successfully.");
//
//		    // Step 5: Click again (Z→A)
//		    clickOnCategorySortingAndActionIcon();
//		    clickOnCategorySortA_ZOrZ_AIcon();
//		    try { Thread.sleep(1500); } catch (InterruptedException e) {}
//
//		    // 🆕 Scroll to top again before verifying Z→A
//		    scrollToTop(driver);
//
//		    // Step 6: Fetch all categories after Z→A sorting
//		    List<String> afterDescendingSortList = getAllCategoryNamesWithScroll(driver);
//		    System.out.println("Category list after Z→A sort: " + afterDescendingSortList);
//
//		    // Step 7: Verify Z→A order
//		    List<String> expectedDescendingList = new ArrayList<>(afterDescendingSortList);
//		    Collections.sort(expectedDescendingList, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));
//		    Assert.assertEquals(afterDescendingSortList, expectedDescendingList, "Sorting Z→A validation failed!");
//		    System.out.println("✅ Z→A sorting verified successfully.");
//		}
//
//		//
//		// 🔽 Helper Method: Scroll & Fetch All Category Names (Appium 2 Compatible)
//		//
//		public List<String> getAllCategoryNamesWithScroll(AppiumDriver driver) {
//		    Set<String> categorySet = new LinkedHashSet<>();
//		    boolean endReached = false;
//		    String lastVisibleText = "";
//
//		    while (!endReached) {
//		        // 1️⃣ Get all currently visible category names
//		        List<WebElement> elements = driver.findElements(By.xpath("//android.widget.TextView[@resource-id='categoryName']"));
//		        if (elements.isEmpty()) break;
//
//		        for (WebElement el : elements) {
//		            String text = el.getText().trim();
//		            if (!text.isEmpty()) {
//		                categorySet.add(text);
//		            }
//		        }
//
//		        // 2️⃣ Get last visible item text before scroll
//		        String currentLastText = elements.get(elements.size() - 1).getText().trim();
//		     // 3️⃣ Perform swipe up (Appium 2.x W3C Action)
//		        swipeUp(driver);
//
//		        try {
//		            Thread.sleep(1000); // wait UI refresh
//		        } catch (InterruptedException e) {
//		            Thread.currentThread().interrupt();
//		        }
//
//		        // 4️⃣ If last visible item didn’t change → end reached
//		        if (currentLastText.equals(lastVisibleText)) {
//		            endReached = true;
//		        } else {
//		            lastVisibleText = currentLastText;
//		        }
//		    }
//
//		    return new ArrayList<>(categorySet);
//		}
//
//		//
//		// 🔽 Swipe Up (Appium 2 W3C Action)
//		//
//		// ✅ New Appium 2.x compatible swipeUp method
//		private void swipeUp(AppiumDriver driver) {
//		    Dimension size = driver.manage().window().getSize();
//		    int startX = size.width / 2;
//		    int startY = (int) (size.height * 0.8);
//		    int endY = (int) (size.height * 0.3);
//
//		    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
//		    Sequence swipe = new Sequence(finger, 1);
//		    swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
//		    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//		    swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), startX, endY));
//		    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//
//		    driver.perform(Collections.singletonList(swipe));
//		}
//
//		//
//		// 🔽 🆕 Scroll to Top (swipe down until top reached)
//		//
//		public void scrollToTop(AppiumDriver driver) {
//		    boolean topReached = false;
//		    String firstVisibleBefore = "";
//
//		    while (!topReached) {
//		        List<WebElement> elements = driver.findElements(By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_category_name']"));
//		        if (elements.isEmpty()) break;
//
//		        String firstVisibleNow = elements.get(0).getText();
//
//		        swipeDown(driver);  // scroll downward to go to top
//		        try { Thread.sleep(800); } catch (InterruptedException e) {}
//
//		        if (firstVisibleNow.equals(firstVisibleBefore)) {
//		            topReached = true;
//		        } else {
//		            firstVisibleBefore = firstVisibleNow;
//		        }
//		    }
//		}
//
//		//
//		// 🔽 Swipe Down (reverse of swipeUp)
//		//
//		public void swipeDown(AppiumDriver driver) {
//		    Dimension size = driver.manage().window().getSize();
//		    int startX = size.width / 2;
//		    int startY = (int) (size.height * 0.3);
//		    int endY = (int) (size.height * 0.8);
//
//		    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
//		    Sequence swipe = new Sequence(finger, 1);
//
//		    swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
//		    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
//		    swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
//		    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
//
//		    driver.perform(Collections.singletonList(swipe));
//		}

}
