package mobilePages.Transaction.Expenses;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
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
import mobilePages.Master.Customers.CustomerListPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ExpensesListPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	private WebElement searchIocn;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/etSearchView\"]")
	private WebElement searchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
	private WebElement sortingAndActionsIcon;
	@AndroidFindBy(accessibility = "Navigate up")
	private WebElement backIcon;
	@AndroidFindBy(accessibility = "Filter")
	private WebElement filterIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_expense")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsAddWhite']")
	private WebElement addIcon;
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/btn_two\"]/android.widget.FrameLayout/android.widget.ImageView")
	private WebElement editButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement yesIconInPopup;

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
	private WebElement okBtnDeleteInvoice;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_remarks']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextView")
	private WebElement remarks;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spnLedger")private WebElement statusDropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")private WebElement statusSearchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")private WebElement invoiceStatus;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llOk")private WebElement applyButton;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_customer_name")private List<WebElement> allExpenseLedgerName;
	

	public ExpensesListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnExpenseAddIcon() {
		try {
			clickCustom(addIcon, "New Expense creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "New Expense creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Expense creation add icon", e);
			throw e;
		}
	}

	// Create by Harika(24-12-2025)

	public void clickOnSearchicon() {

		try {
			clickCustom(searchIocn, "Expense search icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "Expense search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Expense search icon", e);
			throw e;
		}

	}

	// Create by Harika(24-12-2025)
	public void enterdataintoSearchbar(String expenseNo) {

		try {
			sendKeys(searchBar, "Expense search icon", expenseNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "Expense search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Expense search icon", e);
			throw e;
		}

	}

	// Create by Harika(24-12-2025)
	public void validateexpensesinlist(String expenseNo) {

		try {

			// By paymentLocator
			// =DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"
			// + expenseNo + "']"));
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + expenseNo + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			String Brandnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			// String abc =abc1.replace("Voucher No# ", "").trim();

			// clickCustom(ele, "payment mode selected", timeout,
			// DriverManager.getMobileDriver());
			// String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(),
			// timeout, "name");
			Assert.assertEquals(Brandnametext, expenseNo);

			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + expenseNo + "validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to validate '" + expenseNo + "'", e);
			throw e;
		}

	}

	// Create by Harika(29-12-2025)
	public void validateTDSinlist(String tdsamount) {

		try {

			// By paymentLocator
			// =DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"
			// + expenseNo + "']"));
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + tdsamount + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			String Brandnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			// String abc =abc1.replace("Voucher No# ", "").trim();

			// clickCustom(ele, "payment mode selected", timeout,
			// DriverManager.getMobileDriver());
			// String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(),
			// timeout, "name");
			Assert.assertEquals(Brandnametext, tdsamount);

			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + tdsamount + "validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to validate '" + tdsamount + "'", e);
			throw e;
		}

	}

//Created by Harika(30-12-2025)

	public void validatetotalamountinlist(String totalamount) {

		try {

			// By paymentLocator
			// =DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"
			// + expenseNo + "']"));
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + totalamount + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			String Brandnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			// String abc =abc1.replace("Voucher No# ", "").trim();

			// clickCustom(ele, "payment mode selected", timeout,
			// DriverManager.getMobileDriver());
			// String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(),
			// timeout, "name");
			Assert.assertEquals(Brandnametext, totalamount);

			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + totalamount + "validation successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to validate '" + totalamount + "'", e);
			throw e;
		}

	}

	public void clickOnExpenserecordBackIcon() {
		try {
			clickCustom(backIcon, "Expense back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "Expense back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Expense back icon", e);
			throw e;
		}
	}

	public void clickOnExpenseBackIcon() {
		try {
			clickCustom(backIcon, "Expense back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "Expense back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Expense back icon", e);
			throw e;
		}
	}

	// created by Harika (29-12-2025)

	public void clickOnselectedrecord(String expenseNo) {
//		if(platform.equalsIgnoreCase("android"))
//		{
//		
		try {

			By paymentLocator = By.xpath(
					"//androidx.recyclerview.widget.RecyclerView[@resource-id=\"cloud.effiasoft.justbillingstd:id/rcv_expense_list\"]/android.widget.FrameLayout/android.widget.LinearLayout");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "record selected", TIMEOUT, DriverManager.getMobileDriver());

			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "record clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on record ", e);
			throw e;
		}
	}

//		else {
//			
//		}	

	// created by Harika(30-12-2025)
	public void clickOnEditicon() {

		try {
			clickCustom(editButton, "Expense more options icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "Expense edit icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Expense edit icon", e);
			throw e;
		}

	}

	// Created By Debasish in 20/02/2026
	public void deleteExpense(String expenseNum, String remark, String platform) {
		if (platform.equalsIgnoreCase("android")) {
			try {

				waitForElementVisibility(
						DriverManager.getMobileDriver()
								.findElement(By.xpath("//android.widget.TextView[@text='" + expenseNum + "']")),
						TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='" + expenseNum + "']"));

				// swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(),
				// ele, BaseTest.platformType);
				InvoiceListPage.swipeElementRightToLeftW3C(ele);
				BaseTest.getLogger(ExpensesListPage.class)
						.info(CLASS_NAME + "-" + "Invoice swipe happened successfully");

				clickCustom(yesIconInPopup, "yes icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "Invoice deleted successfully");

				sendKeys(remarks, "remark", remark, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "Invoice remark added successfully");

				clickCustom(yesIconInPopup, "ok icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "OK icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to delete invoice: " + expenseNum, e);
				throw e;
			}
		}

		else {
			try {
				waitForElementVisibility(
						DriverManager.getMobileDriver()
								.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + expenseNum + "']")),
						TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver()
						.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + expenseNum + "']"));
				swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platform);
				BaseTest.getLogger(InvoiceListPage.class)
						.info(CLASS_NAME + "-" + "Invoice swipe happened successfully");
				// clickOnDeleteInvoiceIcon();
				clickCustom(yesIconInPopup, "yes icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice deleted successfully");

				sendKeys(remarks, "remark", remark, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "Invoice remark added successfully");

				clickCustom(okBtnDeleteInvoice, "ok icon in popup", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "OK icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to delete invoice: " + expenseNum, e);
				throw e;
			}

		}
	}

	// Created By Debasish on 20/02/2026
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

	// Created By Debasish on 20/02/2026
	private boolean swipeUpAndCheckEndForStatus() {

		List<String> before = new ArrayList<>();
		for (WebElement el : allExpenseLedgerName) {
			before.add(el.getText().trim());
		}

		swipeUp();

		List<String> after = new ArrayList<>();
		for (WebElement el : allExpenseLedgerName) {
			after.add(el.getText().trim());
		}

		return before.equals(after);
	}

	// Created By Debasish on 20/02/2026
	public List<String> getAllInvoiceStatusesWithScroll() {

		Set<String> uniqueStatuses = new LinkedHashSet<>();
		int maxScroll = 20;

		for (int i = 0; i < maxScroll; i++) {

			for (WebElement el : allExpenseLedgerName) {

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

	// Created By Debasish on 20/02/2026
	public String normalizeText(String text) {

		if (text == null)
			return "";

		return text.replaceAll("\\u00A0", "").replaceAll("\\s+", " ").trim().toLowerCase();
	}

	// Created By Debasish on 20/02/2026
	public void clickOnFilterIcon() {
		try {
			clickCustom(filterIcon, "filterIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "filterIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click filterIcon", e);
			throw e;
		}
	}

	// Created By Debasish on 20/02/2026
	public void selectFilterOption(String expectedStatus) {
		try {
			// click on status dropdown
			clickCustom(statusDropdown, "filterIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "filterIcon clicked successfully");

			// Enter status into search bar
			sendKeys(statusSearchBar, "statusSearchBar", expectedStatus, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "expectedStatus entered successful");

			// click on invoice status
			clickCustom(invoiceStatus, "invoiceStatus", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "invoiceStatus clicked successfully");

			// click on Apply button
			clickCustom(applyButton, "applyButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "applyButton clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click filterIcon", e);
			throw e;
		}
	}

	// Created By Debasish on 20/02/2026
	public void validateExpenseFilter(String expectedStatus) {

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

			Assert.assertEquals(normalizeText(actualStatus), normalizeText(expectedStatus),

					"Filter validation failed! Found unexpected status: " + actualStatus);
		}

		BaseTest.getLogger(InvoiceListPage.class).info("Filter validation successful for status: " + expectedStatus);
	}

}
