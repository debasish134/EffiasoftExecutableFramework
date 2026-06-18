package mobilePages.Master.Tables;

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
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Products.ProductCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
public class TableCreationPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	
//	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
//	private WebElement pricecatalogSearchicon;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	private WebElement tableCreationAddIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	private WebElement tableSearchIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	private WebElement tableSearchBar;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesIconInPopup;

	
	// Table type dropdown
	@AndroidFindBy(xpath = "//android.widget.Spinner[@resource-id='cloud.effiasoft.justbillingstd:id/spn_table_type']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	private WebElement tableTypeDropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement tableTypeSearchField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Table No']")
	private WebElement tableNoHeader;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_table_type")
	private WebElement tableTypeHeader;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Sequence No']")
	private WebElement sequenceNoHeader;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Maximum Capacity']")
	private WebElement maximumCapacityHeader;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Description']")
	private WebElement descriptionHeader;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_table_no']")
	private WebElement tableNoTextField;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_sequence_number']")
	private WebElement sequenceNoTextField;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_max_capacity']")
	private WebElement maximumCapacityTextField;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	private WebElement descriptionTextField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_table_save")
	private WebElement saveIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement errorMsg;

	@AndroidFindBy(accessibility = "Navigate up")
	private WebElement backIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_amount_sort")private WebElement sortRecordByAmount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_table_no")private List<WebElement> allTableNo;

	public TableCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	
	
//	public void clickOnPricecatalogIcon() {
//		try {
//			clickCustom(pricecatalogSearchicon, "sortRecord", timeout, DriverManager.getMobileDriver());
//			BaseTest.getLogger(ProductCategoriesListPage.class).info(className+"-"+"sortRecord clicked successfully");
//		} catch (Exception e) {
//			BaseTest.getErrorLogger().error(className+"-"+"failed to click sortRecord",e);
//			throw e;
//		}
//	}
	
	
	
	public void clickOnProductSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecordByAmount, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	public void clickTableAddIcon() {
		try {
			clickCustom(tableCreationAddIcon, "Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class).info(CLASS_NAME + "-" + "Table add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click add icon", e);
			throw e;
		}
	}

	public void clickTableSearchIcon() {
		try {
			clickCustom(tableSearchIcon, "TableSearchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class).info(CLASS_NAME + "-" + "TableSearchIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click TableSearchIcon", e);
			throw e;
		}
	}

	public void entertableNoIntoSearchField(String tableNo) {
		try {
			clearCustom(tableSearchBar, "TableSearchbar", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(tableSearchBar, "TableSearchbar", tableNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "TableSearchbar value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Table No ", e);
			throw e;
		}
	}

	public void clickTableTypeDropdown() {
		try {
			clickCustom(tableTypeDropdown, "TableTypeDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "TableTypeDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click TableTypeDropdown", e);
			throw e;
		}
	}

	public void enterPriceCatalogntoSearchiconField(String pricecatalogName) {
		try {
			sendKeys(tableTypeSearchField, "TableTypesearchField", pricecatalogName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "TableTypesearchField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Table type Name ", e);
			throw e;
		}
	}

	public void selectDropdownOption(String PriceCatalogName) {

		try {
			// scrollToElementByText(stateName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + PriceCatalogName + "']");
			// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
			// timeout, DriverManager.getMobileDriver());
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "pricecatalog", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "pricecatalog Selected from the dropdown successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(
					CLASS_NAME + "-" + "Failed to select pricecatalog '" + PriceCatalogName + "' from the dropdown", e);
			throw e;

		}
	}
	
	
	public void tablemandatoryFieldValidation() {

		try {
			String categorynametext = getAttributeValue(errorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Please enter a table number");
			BaseTest.getLogger(TableCreationPage.class).info(CLASS_NAME + "-" + "Table mandatoryField validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Table mandatoryField validation fail", e);
			throw e;
		}

	}
	
	

	public void tabletypeHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(tableTypeHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Table Type");
			BaseTest.getLogger(TableCreationPage.class).info(CLASS_NAME + "-" + "Table Type validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Table Type validation fail", e);
			throw e;
		}

	}

	public void tableNoHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(tableNoHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Table No");
			BaseTest.getLogger(TableCreationPage.class).info(CLASS_NAME + "-" + "Table No validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Table No validation fail", e);
			throw e;
		}

	}

	public void sequenceNoHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(sequenceNoHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Sequence No");
			BaseTest.getLogger(TableCreationPage.class).info(CLASS_NAME + "-" + "Sequence No validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Sequence No validation fail", e);
			throw e;
		}

	}

	public void maximumCapacityHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(maximumCapacityHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Maximum Capacity");
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "Maximum Capacity validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Maximum Capacity validation fail", e);
			throw e;
		}

	}

	public void descriptionHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(descriptionHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Description");
			BaseTest.getLogger(TableCreationPage.class).info(CLASS_NAME + "-" + "Description validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Description validation fail", e);
			throw e;
		}

	}

	public void enterDataIntoTableNoField(String TableNo) {
		try {
			clearCustom(tableNoTextField, "TableNo", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(tableNoTextField, "TableNo", TableNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "tableNotextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter tableNotextField value", e);
			throw e;
		}
	}

	public void enterDataIntoSequenceNoField(String SequenceNo) {
		try {
			sendKeys(sequenceNoTextField, "SequenceNo", SequenceNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "sequenceNotextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter sequenceNotextField value", e);
			throw e;
		}
	}

	public void enterDataIntoMaximumCapacityField(String maximumcapacity) {
		try {
			sendKeys(maximumCapacityTextField, "maximumcapacity", maximumcapacity, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "maximumcapacitytextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter maximumcapacitytextField value", e);
			throw e;
		}
	}

	public void enterDataIntoDescriptionField(String description) {
		try {
			sendKeys(descriptionTextField, "description", description, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(TableCreationPage.class)
					.info(CLASS_NAME + "-" + "descriptiontextField value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter descriptiontextField value", e);
			throw e;
		}
	}

	public void clickTableSaveIcon() {
		try {
			clickCustom(saveIcon, "save icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "product category save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to category click save icon", e);
			throw e;
		}
	}

	public void clickOnBackIcon() {
		try {
			clickCustom(backIcon, "back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon nott clicked", e);
			throw e;
		}
	}

	public void selectTheSearchedTable(String tableNo, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				By categoryLocator = By.xpath("//android.widget.TextView[@text='" + tableNo + "']");

				List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

				if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
					clickCustom(elements.get(0), "searchedTable", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(CustomerCreationPage.class)
							.info(CLASS_NAME + " - table '" + tableNo + "' is displayed as expected.");
				} else {
					Assert.fail("Table '" + tableNo + "' not found after creation!");
				}
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " -  failed: " + tableNo, e);
				throw e;
			}

		} else {

		}
	}

	public void tableValidationAfterCreateOrDelete(String tableNo, String platform, boolean shouldExist) {
		if (platform.equalsIgnoreCase("android")) {
			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				By categoryLocator = By.xpath("//android.widget.TextView[@text='" + tableNo + "']");

				List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

				if (shouldExist) {
					// Validation for created category (it should exist)
					if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
						String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT,
								"name");
						Assert.assertEquals(actualText, tableNo, "Category name mismatch after creation!");
						BaseTest.getLogger(CustomerCreationPage.class)
								.info(CLASS_NAME + " - Category '" + tableNo + "' is displayed as expected.");
					} else {
						Assert.fail("Category '" + tableNo + "' not found after creation!");
					}
				} else {
					// Validation for deleted category (it should not exist)
					if (elements.isEmpty()) {
						BaseTest.getLogger(CustomerCreationPage.class).info(
								CLASS_NAME + " - Category '" + tableNo + "' is successfully deleted and not visible.");
					} else {
						Assert.fail("Category '" + tableNo + "' is still visible after deletion!");
					}
				}

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + tableNo, e);
				throw e;
			}
		} else {
			// Handle for ios if required
		}
	}
	
	
	
	
	public static void newSwipeElementRightToLeft(AppiumDriver driver, WebElement element) {
		 if (element == null) {
		        throw new IllegalArgumentException("Element to swipe cannot be null.");
		    }

		    int elementStartX = element.getLocation().getX();
		    int elementWidth  = element.getSize().getWidth();
		    int elementCenterY = element.getLocation().getY() + (element.getSize().getHeight() / 2);

		    // Start inside the element (almost right edge)
		    int startX = elementStartX + (int) (elementWidth * 0.95);

		    // End far outside screen (negative X)
		    int endX = -500;   // swipe 300px OFF the left of the screen

		    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		    Sequence swipe = new Sequence(finger, 1);

		    swipe.addAction(finger.createPointerMove(Duration.ZERO,
		            PointerInput.Origin.viewport(), startX, elementCenterY));
		    swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

		    // long and powerful swipe
		    swipe.addAction(finger.createPointerMove(Duration.ofMillis(900),
		            PointerInput.Origin.viewport(), endX, elementCenterY));

		    swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		    driver.perform(Arrays.asList(swipe));
	}

	
	
	public void deletetable(String TableNo) {
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+TableNo+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+TableNo+"']"));
		newSwipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		//swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product swipe happen successfully");
		clickCustom(yesIconInPopup, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product deleted successfully");
	}
	
	
	
	
	
	public String cleanPrice(String priceText) {
	    if (priceText == null) return "0";

	    // Remove currency symbol, commas, spaces
	    String cleaned = priceText.replaceAll("[₹,\\s]", "");

	    // Handle empty string
	    if (cleaned.isEmpty()) return "0";

	    return cleaned.trim();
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
	    for (WebElement el : allTableNo) {
	        before.add(el.getText().trim());
	    }

	    swipeUp(); // new non-deprecated swipe

	    List<String> after = new ArrayList<>();
	    for (WebElement el : allTableNo) {
	        after.add(el.getText().trim());
	    }

	    // If both lists same → no new elements → end reached
	    return before.equals(after);
	}
	
	public List<String> getAllProductAmountsWithScroll() {

	    Set<String> uniqueNames = new LinkedHashSet<>();
	    int maxScroll = 20;

	    for (int i = 0; i < maxScroll; i++) {

	        // Add current screen's elements
	        for (WebElement el : allTableNo) {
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
		List<String> names = getAllProductAmountsWithScroll();
		
	    for (String el : names) {
	        //beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());	
	    	beforeSortList.add(el);
	    }
	    
	    clickOnProductSortingAndActionIcon();
	    clickOnProductSortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    for (WebElement el : allTableNo) {
	        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
	    }
	    
	 // Step 4: Verify Z→A  order
	    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
	    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
	   // Collections.reverse(expectedAscendingList);
	    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

	    System.out.println("A→Z sorting verified successfully.");

	    
	}
	
	public void clickOnProductSortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	
	
	
	

	/**
	 * Creates a new table by selecting the specified table type and entering the
	 * table number.
	 * <p>
	 * This method performs the following actions:
	 * <ul>
	 * <li>Clicks on the "Add Table" icon</li>
	 * <li>Opens the table type dropdown</li>
	 * <li>Searches and selects the provided table type from the dropdown</li>
	 * <li>Validates the "Table No" header</li>
	 * <li>Enters the specified table number</li>
	 * <li>Clicks the "Save" icon to save the new table</li>
	 * 
	 * </ul>
	 *
	 * @param tableType the type of the table to be selected (e.g., "Dine In", "Take
	 *                  Away")
	 * @param tableNo   the table number to be assigned (e.g., "T01", "T12")
	 */

	public void createNewTable(String tableType, String tableNo) {
		// click on table add icon
		clickTableAddIcon();

		// click on table type dropdown
		clickTableTypeDropdown();

		// enter data into dropdown search field
		enterPriceCatalogntoSearchiconField(tableType);

		// select dropdownOption
		selectDropdownOption(tableType);

		// Table No header validation
		tableNoHeaderValidation();

		// enter table No into text field
		enterDataIntoTableNoField(tableNo);

		// click on save icon
		clickTableSaveIcon();

	}

	public void createNewtableWithAllDetails(String tableType, String tableNo, String SequenceNo,
			String maximumCapacity, String Description) {

		// click on table add icon
		clickTableAddIcon();

		// table type header validation
		tabletypeHeaderValidation();

		// click on table type dropdown
		clickTableTypeDropdown();

		// enter data into dropdown search field
		enterPriceCatalogntoSearchiconField(tableType);

		// select dropdownOption
		selectDropdownOption(tableType);

		// Table No header validation
		tableNoHeaderValidation();

		// enter table No into text field
		enterDataIntoTableNoField(tableNo);

		// sequence no header validation
		sequenceNoHeaderValidation();

		// enter sequence No
		enterDataIntoSequenceNoField(SequenceNo);

		// maximum capacity header validation
		maximumCapacityHeaderValidation();

		// enter maximum capacity
		enterDataIntoMaximumCapacityField(maximumCapacity);

		// description header validation
		descriptionHeaderValidation();

		// Enter description
		enterDataIntoDescriptionField(Description);

		// click on save icon
		clickTableSaveIcon();

	}

	public void createAndEdittable(String tableType, String tableNo, String SequenceNo, String maximumCapacity,
			String Description,String edittableNo) {
		// click on table add icon
		clickTableAddIcon();

		// table type header validation
		tabletypeHeaderValidation();

		// click on table type dropdown
		clickTableTypeDropdown();

		// enter data into dropdown search field
		enterPriceCatalogntoSearchiconField(tableType);

		// select dropdownOption
		selectDropdownOption(tableType);

		// Table No header validation
		tableNoHeaderValidation();

		// enter table No into text field
		enterDataIntoTableNoField(tableNo);

		// sequence no header validation
		sequenceNoHeaderValidation();

		// enter sequence No
		enterDataIntoSequenceNoField(SequenceNo);

		// maximum capacity header validation
		maximumCapacityHeaderValidation();

		// enter maximum capacity
		enterDataIntoMaximumCapacityField(maximumCapacity);

		// description header validation
		descriptionHeaderValidation();

		// Enter description
		enterDataIntoDescriptionField(Description);

		// click on save icon
		clickTableSaveIcon();
		
		//click on search icon
		clickTableSearchIcon();
		
		//search and clicked table
		entertableNoIntoSearchField(tableNo);
		selectTheSearchedTable(tableNo,BaseTest.platformType);
		
		// enter table No into text field
		enterDataIntoTableNoField(edittableNo);
		
		// click on save icon
		clickTableSaveIcon();
	}
	
	
	public void mandatoryFieldValidation() {
		// click on table add icon
		clickTableAddIcon();
		
		// click on save icon
		clickTableSaveIcon();
		
		tablemandatoryFieldValidation();
		
		clickOnBackIcon();
		
		
	}
	
	
	public void createAndDeleteTable(String tableType, String tableNo, String SequenceNo, String maximumCapacity,
			String Description) {
		// click on table add icon
		clickTableAddIcon();

		// table type header validation
		tabletypeHeaderValidation();

		// click on table type dropdown
		clickTableTypeDropdown();

		// enter data into dropdown search field
		enterPriceCatalogntoSearchiconField(tableType);

		// select dropdownOption
		selectDropdownOption(tableType);

		// Table No header validation
		tableNoHeaderValidation();

		// enter table No into text field
		enterDataIntoTableNoField(tableNo);

		// sequence no header validation
		sequenceNoHeaderValidation();

		// enter sequence No
		enterDataIntoSequenceNoField(SequenceNo);

		// maximum capacity header validation
		maximumCapacityHeaderValidation();

		// enter maximum capacity
		enterDataIntoMaximumCapacityField(maximumCapacity);

		// description header validation
		descriptionHeaderValidation();

		// Enter description
		enterDataIntoDescriptionField(Description);

		// click on save icon
		clickTableSaveIcon();
		
		//click on search icon
		clickTableSearchIcon();
		
		//search and clicked table
		entertableNoIntoSearchField(tableNo);
		
		//delete table
		deletetable(tableNo);
		
	}
	
	

}
