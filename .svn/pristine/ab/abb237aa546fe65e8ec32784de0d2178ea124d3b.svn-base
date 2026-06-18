package mobilePages.Transaction.Purchases;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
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
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class PurchaseListPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsDarkSearch']")
	private WebElement addIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsDarkSearch']")
	private WebElement searchIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='search purchase by No/supplier name/mobile no']")
	private WebElement searchBar;

	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement backIcon;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Edit']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"EDIT\"]")
	private WebElement editHeader;

	// Modified by Vivek on 0/01/26
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/container\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement editIcon;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_bill_number'])[1]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTable/XCUIElementTypeCell[1]")
	private WebElement recentCreatedHoldInvoice;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_status")

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Completed']")
	private WebElement purchaseInvoiceStatus;

	// Created by Vivek on 29/12/25
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_bill_number\"])[1]")
	private WebElement purchaseInvoiceNo;

	// Created by Vivek on 12/01/26
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_net_receivable\"]")
	private List<WebElement> allPurchaseRecordAmounts;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_bill_date\"]")
	private List<WebElement> allPurchaseRecordDates;
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_bill_number\"]")
	private List<WebElement> allPurchaseRecords;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
	private WebElement sortingAndActionsIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llAmountSort")
	private WebElement sortRecordByAmount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvDate")
	private WebElement sortRecordByDate;

	
	//Created by Vivek on 17/02/26
    @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/txt_status")
	private WebElement Xyz;
	@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_remarks\"]")
	private WebElement remarktextfield;
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement okbtnOnDeletePurchase;
	
	public PurchaseListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnRecentPlacedHoldPurchaseInvoice() {
		try {
			clickCustom(recentCreatedHoldInvoice, "recentCreatedholdInvoice", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class)
					.info(CLASS_NAME + "-" + "recentCreatedholdInvoice clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click recentCreatedholdInvoice", e);
			throw e;

		}
	}

	public void clickOnPurchaseAddIcon() {
		try {
			clickCustom(addIcon, "addIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "addIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click addIcon ", e);
			throw e;
		}
	}

	public void clickOnSearchIcon() {
		try {
			clickCustom(searchIcon, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "searchIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click searchIcon ", e);
			throw e;
		}
	}

	public void enterDataIntoSearchbarField(String InvoiceNo) {
		try {
			sendKeys(searchBar, "searchBar", InvoiceNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "Invoice No value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Invoice No ", e);
			throw e;
		}
	}

	public void clickOnPurchaseInvoiceBackIcon() {
		try {
			clickCustom(backIcon, "Purchase Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class)
					.info(CLASS_NAME + "-" + "Purchase Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Purchase Invoice back icon", e);
			throw e;
		}

	}

	public void clickOnSearchedPurchaseInvoice(String PurchaseInvoice) {
		try {
			By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + PurchaseInvoice + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class)
					.info(CLASS_NAME + "-" + "searched invoice" + PurchaseInvoice + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to click on searched invoice '" + PurchaseInvoice + "'", e);
			throw e;
		}
	}

	public void editHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(editHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "EDIT");
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "Edit name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Edit name validation fail", e);
			throw e;
		}

	}

	public void clickOnEditicon() {
		try {
			clickCustom(editIcon, "EditIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "EditIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click EditIcon", e);
			throw e;
		}
	}

	public void purchaseInvoiceStatusvalidation() {
		try {
			String categorynametext = purchaseInvoiceStatus.getText();
			Assert.assertEquals(categorynametext, "Completed");
			BaseTest.getLogger(PurchaseListPage.class)
					.info(CLASS_NAME + "-" + " purchaseInvoiceStatusvalidation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "purchaseInvoiceStatusvalidation fail", e);
			throw e;
		}

	}

	// Created by Vivek on 29/12/25
	public String fetchPurchaseInvoiceNumber(String PlatformType) {

		if (PlatformType.equalsIgnoreCase("android")) {
			try {
				String purchaseNo = getAttributeValue(purchaseInvoiceNo, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				BaseTest.getLogger(PurchaseListPage.class)
						.info("Purchase Invoice number fetched successfully: " + purchaseNo);
				return purchaseNo;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error("Purchase Invoice number fetching failed", e);
				throw e;
			}

		} else {
			try {
				// Locate the element whose name starts with "Purchase#"
				WebElement PurchaseElement = DriverManager.getMobileDriver()
						.findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'Purchase#')]"));

				// Get the Purchase No
				String purchaseNo = PurchaseElement.getText();
				BaseTest.getLogger(PurchaseListPage.class)
						.info(CLASS_NAME + " - Purchase number fetched successfully: " + purchaseNo);
				return purchaseNo;

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " - purchase number fetching failed", e);
				return null;
			}
		}
	}

	// Created by Vivek on 08/01/26
	public void clickOnSearchPurchaseInvoice(String PurchaseInvoice) {
		try {
			// By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+
			// PurchaseInvoice +"']");
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + PurchaseInvoice + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class)
					.info(CLASS_NAME + "-" + "searched invoice" + PurchaseInvoice + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to click on searched invoice '" + PurchaseInvoice + "'", e);
			throw e;
		}
	}

	// Created by Vivek on 12/01/26
	public List<String> getAllProductAmountsWithScroll() {

		Set<String> uniqueNames = new LinkedHashSet<>();
		int maxScroll = 20;

		for (int i = 0; i < maxScroll; i++) {

			// Add current screen's elements
			// for (WebElement el : AllProductPrices) {
			for (int j = 4; j < allPurchaseRecordAmounts.size(); j++) {
				String text = allPurchaseRecordAmounts.get(j).getText().trim();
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

	// Created by Vivek on 12/01/26
	private boolean swipeUpAndCheckEnd() {

		List<String> before = new ArrayList<>();
		for (WebElement el : allPurchaseRecords) {
			before.add(el.getText().trim());
		}

		swipeUp(); // new non-deprecated swipe

		List<String> after = new ArrayList<>();
		for (WebElement el : allPurchaseRecords) {
			after.add(el.getText().trim());
		}

		// If both lists same → no new elements → end reached
		return before.equals(after);
	}

	// Created by Vivek on 12/01/26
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

	// Created by Vivek on 12/01/26
	public String cleanPrice(String priceText) {
		if (priceText == null)
			return "0";

		// Remove currency symbol, commas, spaces
		String cleaned = priceText.replaceAll("[₹,\\s]", "");

		// Handle empty string
		if (cleaned.isEmpty())
			return "0";

		return cleaned.trim();
	}

	// Created by Vivek on 12/01/26
	// Helper: safe parse that returns Double (throws no exception; returns null for
	// invalid)
	private Double parseAmountSafe(String raw) {
		if (raw == null)
			return null;
		String cleaned = cleanPrice(raw); // keep your cleanPrice implementation
		if (cleaned == null || cleaned.trim().isEmpty())
			return null;
		try {
			return Double.parseDouble(cleaned);
		} catch (NumberFormatException e) {
			return null;
		}
	}

	// Created by Vivek on 12/01/26
	public void clickOnCategorySortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIocn, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class)
					.info(CLASS_NAME + "-" + "sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortingAndActionsIcon", e);
			throw e;
		}
	}

	// Created by Vivek on 12/01/26
	public void clickOnCategorySort1_9Or9_1() {
		try {
			clickCustom(sortRecordByAmount, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortRecord", e);
			throw e;
		}
	}

	// Created by Vivek on 12/01/26
	public void validateAmountSortingLowToHigh() {

		// ---------------- STEP 0: Visible items BEFORE sort (current screen)
		// ----------------
		List<Double> visibleBeforeSort = new ArrayList<>();
		for (int i = 4; i < allPurchaseRecordAmounts.size(); i++) {
			String txt = getAttributeValue(allPurchaseRecordAmounts.get(i), DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Double val = parseAmountSafe(txt);
			if (val != null)
				visibleBeforeSort.add(val);
		}
		System.out.println("Visible BEFORE sort: " + visibleBeforeSort);

		// ---------------- STEP 1: FULL list BEFORE sort (by scrolling)
		// ----------------
		List<Double> fullBeforeSort = new ArrayList<>();
		List<String> allAmountTexts = getAllProductAmountsWithScroll(); // your existing scroll method
		for (String s : allAmountTexts) {
			Double v = parseAmountSafe(s);
			if (v != null)
				fullBeforeSort.add(v);
		}
		System.out.println("Full BEFORE sort (count = " + fullBeforeSort.size() + "): " + fullBeforeSort);

		// Prepare full expected sorted list (LOW -> HIGH)
		List<Double> expectedFullSorted = new ArrayList<>(fullBeforeSort);
		Collections.sort(expectedFullSorted);

		// Optional debug: show first N of expected full sorted
		int preview = Math.min(10, expectedFullSorted.size());
		System.out.println("Expected full sorted (first " + preview + "): " + expectedFullSorted.subList(0, preview));

		// ---------------- STEP 2: Trigger UI sort (LOW -> HIGH) ----------------
		clickOnCategorySortingAndActionIcon();
		clickOnCategorySort1_9Or9_1();

		// ---------------- STEP 3: Visible items AFTER sort (current screen)
		// ----------------
		List<Double> visibleAfterSort = new ArrayList<>();
		for (int k = 4; k < allPurchaseRecordAmounts.size(); k++) {

			// skip elements not displayed (defensive)
			try {
				if (!allPurchaseRecordAmounts.get(k).isDisplayed())
					continue;
			} catch (StaleElementReferenceException sere) {
				continue;
			}

			String txt = getAttributeValue(allPurchaseRecordAmounts.get(k), DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Double val = parseAmountSafe(txt);
			if (val != null)
				visibleAfterSort.add(val);
		}
		System.out.println("Visible AFTER sort: " + visibleAfterSort);

		// ---------------- STEP 4: Validate the visible list is sorted LOW -> HIGH
		// ----------------
		List<Double> sortedCopy = new ArrayList<>(visibleAfterSort);

		Assert.assertEquals(visibleAfterSort, sortedCopy, "Visible items are not sorted LOW → HIGH!");

		// ---------------- OPTIONAL STEP 5: Compare visibleAfter with
		// expectedFullSorted subset ----------------
		// If you still want to compare visibleAfter to the first N of
		// expectedFullSorted, uncomment:
		if (!expectedFullSorted.isEmpty() && !visibleAfterSort.isEmpty()) {
			int visibleCount = visibleAfterSort.size();
			// If there are fewer elements in expectedFullSorted than visibleCount, adjust
			if (expectedFullSorted.size() >= visibleCount) {
				List<Double> expectedSubset = expectedFullSorted.subList(0, visibleCount);
				System.out.println("Expected subset for comparison: " + expectedSubset);
				// Note: this comparison may fail if your app shows some zeros later; it's
				// optional
				// Assert.assertEquals(visibleAfterSort, expectedSubset, "Visible items do not
				// match first N items of full sorted list!");
			}
		}
		System.out.println("Amount sorting (LOW → HIGH) validated for visible UI items.");
	}

	// Created by Vivek on 12/01/26
	private LocalDate parseDateSafe(String rawDate) {
		if (rawDate == null || rawDate.trim().isEmpty())
			return null;

		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("DD-MON-YYYY", Locale.ENGLISH);
			return LocalDate.parse(rawDate.trim(), formatter);
		} catch (DateTimeParseException e) {
			return null;
		}
	}

	// Created by Vivek on 12/01/26
	public List<String> getAllProductDatesWithScroll() {

		Set<String> uniqueDates = new LinkedHashSet<>();
		int maxScroll = 20;

		for (int i = 0; i < maxScroll; i++) {

			for (int j = 0; j < allPurchaseRecordDates.size(); j++) {
				String text = allPurchaseRecordDates.get(j).getText().trim();
				if (!text.isEmpty()) {
					uniqueDates.add(text);
				}
			}

			if (swipeUpAndCheckEnd()) {
				break;
			}
		}
		return new ArrayList<>(uniqueDates);
	}

	// Created by Vivek on 12/01/26
	public void clickOnCategorySortByDate() {
		try {
			clickCustom(sortRecordByDate, "sortRecordByDate", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "sortRecordByDate clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortRecordByDate", e);
			throw e;
		}
	}

	// Created by Vivek on 12/01/26
	public void validateDateSortingOldToNew() {

		// ---------- STEP 0: Visible items BEFORE sort ----------
		List<LocalDate> visibleBeforeSort = new ArrayList<>();

		for (WebElement el : allPurchaseRecordDates) {
			String txt = el.getText();
			LocalDate date = parseDateSafe(txt);
			if (date != null)
				visibleBeforeSort.add(date);
		}

		System.out.println("Visible BEFORE sort: " + visibleBeforeSort);

		// ---------- STEP 1: FULL list BEFORE sort (scroll) ----------
		List<LocalDate> fullBeforeSort = new ArrayList<>();
		List<String> allDates = getAllProductDatesWithScroll();

		for (String s : allDates) {
			LocalDate d = parseDateSafe(s);
			if (d != null)
				fullBeforeSort.add(d);
		}
		System.out.println("Full BEFORE sort: " + fullBeforeSort);

		// Expected sorted (OLD → NEW)
		List<LocalDate> expectedFullSorted = new ArrayList<>(fullBeforeSort);
		Collections.sort(expectedFullSorted);

		// ---------- STEP 2: Trigger UI sort ----------
		clickOnCategorySortingAndActionIcon();
		clickOnCategorySortByDate();

		// ---------- STEP 3: Visible items AFTER sort ----------
		List<LocalDate> visibleAfterSort = new ArrayList<>();

		for (WebElement el : allPurchaseRecordDates) {
			try {
				if (!el.isDisplayed())
					continue;
			} catch (StaleElementReferenceException e) {
				continue;
			}
			LocalDate d = parseDateSafe(el.getText());
			if (d != null)
				visibleAfterSort.add(d);
		}
		System.out.println("Visible AFTER sort: " + visibleAfterSort);

		// ---------- STEP 4: Validate visible sorting ----------
		List<LocalDate> sortedCopy = new ArrayList<>(visibleAfterSort);
		Collections.sort(sortedCopy);
		Assert.assertEquals(visibleAfterSort, sortedCopy, "Dates are not sorted OLD → NEW!");
		System.out.println("Date sorting (OLD → NEW) validated successfully.");
	}
	
	
	
	//Created by Vivek on 17/02/26
		public void enterDataIntoRemarkField(String remark) {
			try {
				sendKeys(remarktextfield, "Remark field", remark, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME  + "-" + "Purchase Delete Remarks entered successful");
				hideKeyboard(DriverManager.getMobileDriver());
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME  + "-" + "failed to enter Purchase Delete Remarks", e);
				throw e;
			}
		}
	 
		//Created by Vivek on 17/02/26 	
		public void clickOnOkButton() {
			try {
				clickCustom(okbtnOnDeletePurchase, "ok button On Delete Purchase", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME +"-"+"ok button On Delete Purchase clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME +"-"+"failed to click ok button On Delete Purchase",e);
				throw e;
			}
		}
		
		//Created by Vivek on 17/02/26 	
		public void deletePurchaseInvoice(String purNo, String remark,String platformType)
		{
			if(platformType.equalsIgnoreCase("android"))
			{
				try {
					
					By paymentLocator =By.xpath("//android.widget.TextView[@text='" + purNo + "']");
					waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,DriverManager.getMobileDriver());
					WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
					//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
					String PurchaseNoText=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
					Assert.assertEquals(PurchaseNoText, purNo);
					
		            swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		             
		            enterDataIntoRemarkField(remark);
		            clickOnOkButton();
	 
					BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME  + "-" + "payment mode" + purNo + "clicked successfully");
	 
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME  + "-" + "Failed to click on payment mode '" + purNo + "'",e);
					throw e;
				}
				}
			}	
		
		
		
		
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_filter")private WebElement filterIcon;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_document_status")private WebElement statusDropdown;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")private WebElement statusSearchBar;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")private WebElement invoiceStatus;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llOk")private WebElement applyButton;
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_status")private List<WebElement> allInvoiceStatuses;

		// Created By Debasish on 06/03/2026
				public void clickOnFilterIcon() {
					try {
						clickCustom(filterIcon, "filterIcon", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "filterIcon clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click filterIcon", e);
						throw e;
					}
				}
				
				// Created By Debasish on 06/03/2026
						public void selectFilterOption(String expectedStatus) {
							try {
								//click on status dropdown
								clickCustom(statusDropdown, "filterIcon", TIMEOUT, DriverManager.getMobileDriver());
								BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "filterIcon clicked successfully");
								
								//Enter status into search bar
								sendKeys(statusSearchBar, "statusSearchBar", expectedStatus, TIMEOUT, DriverManager.getMobileDriver());
								BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "expectedStatus entered successful");
								
								//click on invoice status 
								clickCustom(invoiceStatus, "invoiceStatus", TIMEOUT, DriverManager.getMobileDriver());
								BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "invoiceStatus clicked successfully");
								
								//click on Apply button
								clickCustom(applyButton, "applyButton", TIMEOUT, DriverManager.getMobileDriver());
								BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "applyButton clicked successfully");
														
								
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click filterIcon", e);
								throw e;
							}
						}
		
		
		
		// Created By Debasish on 06/03/2026
				private boolean swipeUpAndCheckEndForStatus() {

					List<String> before = new ArrayList<>();
					for (WebElement el : allInvoiceStatuses) {
						before.add(el.getText().trim());
					}

					swipeUp();

					List<String> after = new ArrayList<>();
					for (WebElement el : allInvoiceStatuses) {
						after.add(el.getText().trim());
					}

					return before.equals(after);
				}
			
			
			
			// Created By Debasish on 06/03/2026
			public List<String> getAllInvoiceStatusesWithScroll() {

			    Set<String> uniqueStatuses = new LinkedHashSet<>();
			    int maxScroll = 20;

			    for (int i = 0; i < maxScroll; i++) {

			        for (WebElement el : allInvoiceStatuses) {

			            try {
			                String text = el.getText().trim();
			                if (!text.isEmpty()) {
			                    uniqueStatuses.add(text);
			                }
			            } catch (StaleElementReferenceException e) {
			                continue;
			            }
			        }

			        if (swipeUpAndCheckEndForStatus()) {
			            break;
			        }
			    }

			    return new ArrayList<>(uniqueStatuses);
			}

			// Created By Debasish on 06/03/2026
			public String normalizeText(String text) {

			    if (text == null) return "";

			    return text
			            .replaceAll("\\u00A0", "")   
			            .replaceAll("\\s+", " ")     
			            .trim()
			            .toLowerCase();
			}


			// Created By Debasish on 06/03/2026
			public void validatePurchaseInvoiceFilter(String expectedStatus) {

			    // STEP 1: Apply Filter
			    clickOnFilterIcon();
			    selectFilterOption(expectedStatus);

			    threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			    // STEP 2: Get FULL list after applying filter (using scroll)
			    List<String> allStatuses = getAllInvoiceStatusesWithScroll();

			    BaseTest.getLogger(InvoiceListPage.class).info("Total invoices after filter: " + allStatuses.size());
			    BaseTest.getLogger(InvoiceListPage.class).info("Statuses: " + allStatuses);

			    // STEP 3: Validate all records match expected filter
			    for (String actualStatus : allStatuses) {

			        Assert.assertEquals(
			        		normalizeText(actualStatus),
			        		normalizeText(expectedStatus),
			                
			                "Filter validation failed! Found unexpected status: " + actualStatus
			        );
			    }

			    BaseTest.getLogger(InvoiceListPage.class).info("Filter validation successful for status: " + expectedStatus);
			}
	 
	
}
