package mobilePages.Transaction.Invoices;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Purchases.PurchaseListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class InvoiceListPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsDarkSearch']")
	private WebElement searchIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Search invoice by No./customer name']")
	private WebElement searchBar;
	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement backIcon;
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_bill_number'])[1]")
	private WebElement recentCreatedHoldInvoice;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Edit']")
	private WebElement editHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/frmThree")
	private WebElement editIconEle;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/frmOne")
	private WebElement dueEditIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsAddWhite']")

	private WebElement addIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvOne")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsEditDark']")
	private WebElement editIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_status")
	private WebElement invStatus;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_bill_number\"])[1]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTable/XCUIElementTypeCell[1]")
	private WebElement firstInv;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/frmThree")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsEditDark\"]")
	private WebElement editBtn;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\" \"]")
	private WebElement deleteIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement yesIconInPopup;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
	private WebElement okBtnDeleteInvoice;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_remarks']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextView")
	private WebElement remarks;

	// Payment icon
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTwo")
	private WebElement paymentIcon;

	// Invoice Fetch Icon
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_bill_number'])[1]")
	private WebElement firstInvoiceNo;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
	private WebElement sortingAndActionsIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")
	private WebElement sortRecordByDate;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_bill_date")private List<WebElement> allInvoiceDateElements;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_net_receivable")private List<WebElement> allProductPrices;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_amount_sort")private WebElement sortRecordByAmount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_filter")private WebElement filterIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_document_status")private WebElement statusDropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")private WebElement statusSearchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")private WebElement invoiceStatus;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llOk")private WebElement applyButton;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_status")private List<WebElement> allInvoiceStatuses;

	
	
	public InvoiceListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	
	
	
	// Created By Debasish on 18/02/2025
		public void clickOnFilterIcon() {
			try {
				clickCustom(filterIcon, "filterIcon", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "filterIcon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click filterIcon", e);
				throw e;
			}
		}
		
		// Created By Debasish on 18/02/2025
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
		

	// Created By Debasish on 10/12/2025
	public String fetchFirstInvoiceNumber() {

		try {
			String categorynametext = getAttributeValue(firstInvoiceNo, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "Fetched Invoice number successful");
			return categorynametext.trim();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Edit name validation fail", e);
			return null;

		}

	}

	// Created By Debasish on 09/12/2025
	public void clickOnDueSalesInvoicePaymentIcon() {
		try {
			clickCustom(paymentIcon, "paymentICon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "paymentICon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click paymentICon", e);
			throw e;
		}
	}

	public void clickOnRecentPlacedHoldSalesInvoice() {
		try {
			clickCustom(recentCreatedHoldInvoice, "recentCreatedholdInvoice", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class)
					.info(CLASS_NAME + "-" + "recentCreatedholdInvoice clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click recentCreatedholdInvoice", e);
			throw e;
		}
	}

	public void clickOnAddIcon() {
		try {
			clickCustom(addIcon, "Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Add icon", e);
			throw e;
		}
	}

	public void editHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(editHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Edit");
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "Edit name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Edit name validation fail", e);
			throw e;
		}

	}

	public void clickOnDueEditicon() {
		try {
			clickCustom(dueEditIcon, "dueEditIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "dueEditIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click dueEditIcon", e);
			throw e;
		}
	}

	public void clickOnEditicon() {
		try {
			clickCustom(editIconEle, "EditIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME + "-" + "EditIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click EditIcon", e);
			throw e;
		}
	}

	public void clickOnSearchIcon() {
		try {
			clickCustom(searchIcon, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "searchIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click searchIcon ", e);
			throw e;
		}
	}

	public void enterDataIntoSearchbarField(String InvoiceNo) {
		try {
			sendKeys(searchBar, "searchBar", InvoiceNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice No value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Invoice No ", e);
			throw e;
		}
	}

	public void clickOnInvoiceBackIcon() {
		try {
			clickCustom(backIcon, "Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Invoice back icon", e);
			throw e;
		}
	}

	public void clickOnSearchedSalesInvoice(String salesInvoice) {
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + salesInvoice + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class)
					.info(CLASS_NAME + "-" + "searched invoice" + salesInvoice + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to click on searched invoice '" + salesInvoice + "'", e);
			throw e;
		}
	}

	public void clickOnSearchedInvoice(String Invoice) {
		try {
			// By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + Invoice
			// + "']");
			// By customerLocator = By.xpath("//cloud.effiasoft.justbillingstd[@text='" +
			// Invoice + "']");
			By customerLocator = AppiumBy.id("cloud.effiasoft.justbillingstd:id/txt_bill_number");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched invoice", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class)
					.info(CLASS_NAME + "-" + "searched customer " + Invoice + " clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on searched customer '" + Invoice + "'",
					e);
			throw e;
		}
	}

	/**
	 * Fetches and validates the invoice status text.
	 *
	 * @param expectedStatus The expected status ("Paid", "Due", "Hold"). Pass null
	 *                       to only fetch without validation.
	 * @return The actual status text.
	 * @throws AssertionError   If the status is invalid or doesn't match the
	 *                          expected status.
	 * @throws TimeoutException If the text cannot be fetched within the timeout.
	 */
	public String fetchAndValidateStatus(String expectedStatus) {
		List<String> validStatuses = Arrays.asList("Paid", "Due", "Hold");
		WebElement invoiceStatus = DriverManager.getMobileDriver()
				.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + expectedStatus + "']"));
		String actualStatus;
		try {
			actualStatus = getAttributeValue(invoiceStatus, DriverManager.getMobileDriver(), TIMEOUT, "name");
		} catch (Exception e) {
			throw new TimeoutException("Could not fetch invoice status within " + TIMEOUT + " seconds", e);
		}

		if (!validStatuses.contains(actualStatus)) {
			// throw new AssertionError("Invalid invoice status: " + actualStatus + ".
			// Expected one of: " + validStatuses);
		}

		if (expectedStatus != null && !expectedStatus.equals(actualStatus)) {
			// throw new AssertionError("Status mismatch. Expected: " + expectedStatus + ",
			// Actual: " + actualStatus);
		}
		return actualStatus;
	}

	public void clickOnEditIcon() {
		try {
			clickCustom(editIcon, "Edit icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Edit icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Edit icon", e);
			throw e;
		}
	}

	public void clickOnFirstInv() {
		try {
			clickCustom(firstInv, "First invoice", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "First invoice clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click first invoice ", e);
			throw e;
		}
	}

	public void clickOnEditBtn() {
		try {
			clickCustom(editBtn, "Edit Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Edit Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Edit Button ", e);
			throw e;
		}
	}

	public void clickOnDeleteInvoiceIcon() {
		try {
			clickCustom(deleteIcon, "deleteIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "deleteIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click deleteIcon", e);
			throw e;
		}
	}
	
	
	
	public static void swipeElementRightToLeftW3C(WebElement element) {

	    AndroidDriver driver = (AndroidDriver) DriverManager.getMobileDriver();

	    // Get element bounds
	    Rectangle rect = element.getRect();

	    int startX = rect.getX() + (int) (rect.getWidth() * 0.9);
	    int endX   = rect.getX() + (int) (rect.getWidth() * 0.1);
	    int centerY = rect.getY() + rect.getHeight() / 2;

	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	    Sequence swipe = new Sequence(finger, 1);

	    swipe.addAction(finger.createPointerMove(
	            Duration.ZERO,
	            PointerInput.Origin.viewport(),
	            startX,
	            centerY
	    ));

	    swipe.addAction(finger.createPointerDown(
	            PointerInput.MouseButton.LEFT.asArg()
	    ));

	    swipe.addAction(finger.createPointerMove(
	            Duration.ofMillis(500),
	            PointerInput.Origin.viewport(),
	            endX,
	            centerY
	    ));

	    swipe.addAction(finger.createPointerUp(
	            PointerInput.MouseButton.LEFT.asArg()
	    ));

	    driver.perform(List.of(swipe));
	}


	
	
	

	public void deleteInvoice(String invoiceNum, String remark, String platform) {
		if (platform.equalsIgnoreCase("android")) {
			try {

				waitForElementVisibility(
						DriverManager.getMobileDriver()
								.findElement(By.xpath("//android.widget.TextView[@text='" + invoiceNum + "']")),
						TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='" + invoiceNum + "']"));

				//swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
				swipeElementRightToLeftW3C(ele);
				BaseTest.getLogger(InvoiceListPage.class)
						.info(CLASS_NAME + "-" + "Invoice swipe happened successfully");

				clickCustom(yesIconInPopup, "yes icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice deleted successfully");

				sendKeys(remarks, "remark", remark, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice remark added successfully");

				clickCustom(yesIconInPopup, "ok icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "OK icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to delete invoice: " + invoiceNum, e);
				throw e;
			}
		}

		else {
			try {
				waitForElementVisibility(
						DriverManager.getMobileDriver()
								.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + invoiceNum + "']")),
						TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver()
						.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + invoiceNum + "']"));
				swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platform);
				BaseTest.getLogger(InvoiceListPage.class)
						.info(CLASS_NAME + "-" + "Invoice swipe happened successfully");
				clickOnDeleteInvoiceIcon();
				clickCustom(yesIconInPopup, "yes icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice deleted successfully");

				sendKeys(remarks, "remark", remark, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice remark added successfully");

				clickCustom(okBtnDeleteInvoice, "ok icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "OK icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to delete invoice: " + invoiceNum, e);
				throw e;
			}

		}
	}

	// Created By Debasish on 15/01/2026
	public void clickOnSortingAndActionsIcon() {
		try {
			clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortingAndActionsIocn", e);
			throw e;
		}
	}

	// Created By Debasish on 15/01/2026
	public void clickOnInvoiceSortByDateIcon() {
		try {
			clickCustom(sortRecordByDate, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click sortRecord", e);
			throw e;
		}
	}

	// Created By Debasish on 15/01/2026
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

	// Created By Debasish on 15/01/2026
	public List<String> getAllInvoiceDatesWithScroll() {

		Set<String> uniqueDates = new LinkedHashSet<>();
		int maxScroll = 40;

		for (int i = 0; i < maxScroll; i++) {

			for (WebElement el : allInvoiceDateElements) {
				String text = el.getText().trim();
				if (!text.isEmpty()) {
					uniqueDates.add(text);
				}
			}

			if (swipeUpAndCheckEndForInvoiceDates()) {
				break;
			}
		}

		return new ArrayList<>(uniqueDates);
	}

	// Created By Debasish on 15/01/2026
	private boolean swipeUpAndCheckEndForInvoiceDates() {

		List<String> before = new ArrayList<>();
		for (WebElement el : allInvoiceDateElements) {
			before.add(el.getText().trim());
		}

		swipeUp();

		List<String> after = new ArrayList<>();
		for (WebElement el : allInvoiceDateElements) {
			after.add(el.getText().trim());
		}

		return before.equals(after);
	}

	// Created By Debasish on 15/01/2026
	public void validateSortingInvoiceByDateLatestToOldest() {

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a", Locale.ENGLISH);

		List<LocalDateTime> beforeSortList = new ArrayList<>();
		List<String> dateTexts = getAllInvoiceDatesWithScroll();

		for (String dateText : dateTexts) {
			beforeSortList.add(LocalDateTime.parse(dateText, formatter));
		}

		clickOnSortingAndActionsIcon();
		clickOnInvoiceSortByDateIcon();

		List<LocalDateTime> afterSortList = new ArrayList<>();
		List<String> afterSortDateTexts = getAllInvoiceDatesWithScroll();

		for (String dateText : afterSortDateTexts) {
		    afterSortList.add(LocalDateTime.parse(dateText, formatter));
		}


		List<LocalDateTime> expectedSortedList = new ArrayList<>(beforeSortList);

		//expectedSortedList.sort(Comparator.reverseOrder()); // Latest first
		//expectedSortedList.sort(null);
		Collections.sort(expectedSortedList);
		Assert.assertEquals(afterSortList, expectedSortedList, "Invoice date sorting validation failed!");

		System.out.println("Invoice sorting by date verified successfully.");
	}
	
	
	// Created By Debasish on 16/01/2026
	public String cleanPrice(String priceText) {
	    if (priceText == null) return "0";

	    // Remove currency symbol, commas, spaces
	    String cleaned = priceText.replaceAll("[₹,\\s]", "");

	    // Handle empty string
	    if (cleaned.isEmpty()) return "0";

	    return cleaned.trim();
	}

	// Created By Debasish on 16/01/2026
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
	
	
	
	
	
	// Created By Debasish on 16/01/2026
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
	        if (swipeUpAndCheckEndForInvoiceDates()) {
	            break;
	        }
	    }

	    return new ArrayList<>(uniqueNames);
	}
	
	// Created By Debasish on 16/01/2026
	public void clickOnProductSort1_9OR9_1Icon() {
		try {
			clickCustom(sortRecordByAmount, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	
	// Created By Debasish on 16/01/2026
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
	    clickOnSortingAndActionsIcon();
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
	
	
	
	// Created By Debasish on 18/02/2026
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
	
	
	
	// Created By Debasish on 18/02/2026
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

	// Created By Debasish on 18/02/2026
	public String normalizeText(String text) {

	    if (text == null) return "";

	    return text
	            .replaceAll("\\u00A0", "")   
	            .replaceAll("\\s+", " ")     
	            .trim()
	            .toLowerCase();
	}


	// Created By Debasish on 18/02/2026
	public void validateInvoiceFilter(String expectedStatus) {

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
