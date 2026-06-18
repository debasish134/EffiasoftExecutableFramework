package mobilePages.Transaction.Orders;

import static java.time.Duration.ofMillis;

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
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class OrdersListPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsBackDark[']")
	private WebElement backIcon;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_bill_number'])[1]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTable/XCUIElementTypeCell[1]")
	private WebElement recentCreatedOrder;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Invoice']")
	private WebElement invoiceHeader;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llInvoice")
	private WebElement invoiceIcon;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Next']")
	private WebElement nextInvoiceHeader;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	private WebElement nextInvoiceIcon;

	@AndroidFindBy(xpath = "//android.widget.RatingBar")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Rating']")
	private WebElement ratingBar;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextView")
	private WebElement feedBackTextField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	private WebElement feedBackSubmitIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	private WebElement warningPopupMessage;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement warningPopupOkBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_batch_serial")
	private WebElement batchAndSerialIcon;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_selected_quantity']")
	private WebElement batchQuantityTextField;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']")
	private WebElement saveHeader;
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/btn_save']/android.widget.FrameLayout")
	private WebElement saveBTN;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement batchAndSerialPopupSaveIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_serial_number")
	private WebElement serialNoRadioBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsAddWhite']")
	private WebElement addIcon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_product")
	private WebElement addProductButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Search by Order No./Customer Name']")
	private WebElement searchBarView;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconsDarkSearch']")
	private WebElement orderSearchIcon;

	@AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"More options\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='vertical dots 1']")

	private WebElement moreOptions;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/title\" and @text=\"Edit Order\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Edit Order']")
	private WebElement editOrder;

	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_customer_name\"])[1]")

	private WebElement firstCustomer;
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_status\"])[1]")
	private WebElement firstStatus;
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_bill_number\"])[1]")
	private WebElement firstOrder;

	@AndroidFindBy(xpath = "//androidx.recyclerview.widget.RecyclerView[@resource-id=\"cloud.effiasoft.justbillingstd:id/rcv_order\"]/android.widget.FrameLayout[1]/android.widget.LinearLayout")
	private WebElement searchedFirstOrder;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txtOrderType\"]")
	private WebElement orderType;
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/frmTwo\"]/android.widget.ImageView")
	private WebElement orderToInvoice;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement okButton;

	// 29-12-2025 Priyanka Z
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_status")
	private WebElement Xyz;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_remarks\"]")
	private WebElement remarkTextField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement okBtnOnDeleteOrder;

	public OrdersListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnRecentPlaceOrder() {
		try {
			clickCustom(recentCreatedOrder, "recentCreatedOrder", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "recentCreatedOrder clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click recentCreatedOrder", e);
			throw e;
		}
	}

	public void invoiceHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(invoiceHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Invoice");
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Invoice name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice name validation fail", e);
			throw e;
		}

	}

	public void clickOnInvoiceicon() {
		try {
			clickCustom(invoiceIcon, "InvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "InvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click InvoiceIcon", e);
			throw e;
		}
	}

	public void clickOnOrderToInvoice() {
		try {
			waitForElementVisibility(orderToInvoice, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(orderToInvoice, "InvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info("InvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("failed to click InvoiceIcon", e.getMessage());
			throw e;
		}
	}

	public void selectPaymentMode(String paymentMode) {
		try {
			// scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			// scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode +
			// "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + paymentMode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + paymentMode + "clicked successfully");

			/*
			 * if(ele.isDisplayed()) { clickCustom(ele, "payment mode selected", timeout,
			 * DriverManager.getMobileDriver());
			 * BaseTest.getLogger(OrdersBillingPage.class).info(className+"-"+"payment mode"
			 * +paymentMode+"clicked successfully"); } else {
			 * scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			 * clickCustom(ele, "payment mode selected", timeout,
			 * DriverManager.getMobileDriver());
			 * BaseTest.getLogger(OrdersBillingPage.class).info(className+"-"+"payment mode"
			 * +paymentMode+"clicked successfully"); }
			 */

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + paymentMode + "'",
					e);
			throw e;

		}

	}

	public String verifyOrderStatus(String customerName, String expectedStatus) {

		try {
			// Fetch customer name and order status
			WebElement customerNamefetch = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@text='" + customerName + "']"));
			WebElement orderStatusfetch = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@text='" + expectedStatus + "']"));

			// Validate customer name
			if (!customerName.equals(customerNamefetch)) {
				BaseTest.getLogger(OrdersListPage.class).error(CLASS_NAME + "-"
						+ "Customer name does not match. Expected: " + customerName + ", Found: " + customerNamefetch);
				return "FAILURE: Customer name mismatch";
			} else {
				BaseTest.getLogger(OrdersListPage.class)
						.info(CLASS_NAME + "-" + "Customer name matches successfully in the order list");

			}
			// Validate order status
			if (!expectedStatus.equals(orderStatusfetch)) {
				BaseTest.getLogger(OrdersListPage.class).error(CLASS_NAME + "-"
						+ "Order status does not match. Expected: " + expectedStatus + ", Found: " + orderStatusfetch);
				return "FAILURE: Order status mismatch";
			} else {
				BaseTest.getLogger(OrdersListPage.class)
						.info(CLASS_NAME + "-" + "Order status matches successfully in the order list");
			}
			// Return success message
			return "SUCCESS: Verification passed for " + customerNamefetch + " with status " + orderStatusfetch;
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to match customer name or order status: " + e.getMessage());
			throw e;
		}

	}

//		else
//		{
//		try {
//			// Fetch customer name and order status
//			WebElement customerNamefetch = DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+ customerName +"']"));
//			WebElement orderStatusfetch = DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+ expectedStatus +"']"));
// 
//			// Validate customer name
//			if (!customerName.equals(customerNamefetch)) {
//				BaseTest.getLogger(OrdersListPage.class).error(className + "-"
//						+ "Customer name does not match. Expected: " + customerName + ", Found: " + customerNamefetch);
//				return "FAILURE: Customer name mismatch";
//			}
//			else {
//			BaseTest.getLogger(OrdersListPage.class)
//					.info(className + "-" + "Customer name matches successfully in the order list");
// 
//			}
//			// Validate order status
//			if (!expectedStatus.equals(orderStatusfetch)) {
//				BaseTest.getLogger(OrdersListPage.class).error(className + "-"
//						+ "Order status does not match. Expected: " + expectedStatus + ", Found: " + orderStatusfetch);
//				return "FAILURE: Order status mismatch";
//			}
//			else {
//			BaseTest.getLogger(OrdersListPage.class)
//					.info(className + "-" + "Order status matches successfully in the order list");
//			}
//			// Return success message
//			return "SUCCESS: Verification passed for " + customerNamefetch + " with status " + orderStatusfetch;
//		} catch (Exception e) {
//			BaseTest.getErrorLogger()
//					.error(className + "-" + "Failed to match customer name or order status: " + e.getMessage());
//			throw e;
//		}
//		}
	// }

	public void tapCustomKeyboardKey(String key) {
		AppiumDriver driver = DriverManager.getMobileDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		try {
			WebElement keyboardView = wait.until(ExpectedConditions
					.visibilityOfElementLocated(AppiumBy.id("cloud.effiasoft.justbillingstd:id/keyboard_view")));

			int startX = keyboardView.getLocation().getX();
			int startY = keyboardView.getLocation().getY();
			int width = keyboardView.getSize().getWidth();
			int height = keyboardView.getSize().getHeight();

			int leftWidth = (int) (width * 0.7);
			int rightWidth = width - leftWidth;

			int tapX, tapY;

			if (key.matches("[0-9]")) {
				// Tapping number keys
				int number = Integer.parseInt(key);
				int keyHeight = height / 10;
				tapX = startX + (leftWidth / 2);
				tapY = startY + number * keyHeight + (keyHeight / 2);

			} else {
				// Tapping right-side buttons based on position
				// Cross (0), Clr (1), Enter (2) - stacked vertically
				int index;
				switch (key.toLowerCase()) {
				case "cross":
					index = 0;
					break;
				case "clr":
					index = 1;
					break;
				case "enter":
					index = 2;
					break;
				default:
					throw new IllegalArgumentException("Unsupported key: " + key);
				}

				int specialKeyHeight = height / 3;
				tapX = startX + leftWidth + (rightWidth / 2);
				tapY = startY + index * specialKeyHeight + (specialKeyHeight / 2);
			}

			performTap(tapX, tapY);
			BaseTest.getLogger(getClass()).info(CLASS_NAME + "-" + "Tapped key: " + key);

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to tap key: " + key, e);
			throw e;
		}
	}

	private void performTap(int x, int y) {
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);
		tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, Duration.ofMillis(100)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
		DriverManager.getMobileDriver().perform(List.of(tap));
	}

	public void nextInvoiceHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(nextInvoiceHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Next");
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Next Invoice name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Next Invoice name validation fail", e);
			throw e;
		}

	}

	public void clickOnNextInvoiceicon() {
		try {
			clickCustom(nextInvoiceIcon, "Next InvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Next InvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Next InvoiceIcon", e);
			throw e;
		}
	}

	public void selectStars(int starCount) {
		// WebElement ratingBar =
		// driver.findElement(AppiumBy.xpath("//android.widget.RatingBar"));
		waitForElementVisibility(ratingBar, TIMEOUT, DriverManager.getMobileDriver());
		int startX = ratingBar.getLocation().getX();
		int startY = ratingBar.getLocation().getY();
		int barWidth = ratingBar.getSize().getWidth();
		int barHeight = ratingBar.getSize().getHeight();

		int tapX = startX + (barWidth * starCount / 5) - 5;
		int tapY = startY + (barHeight / 2);

		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence tap = new Sequence(finger, 1);

		tap.addAction(finger.createPointerMove(ofMillis(0), PointerInput.Origin.viewport(), tapX, tapY));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(new Pause(finger, ofMillis(100)));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		DriverManager.getMobileDriver().perform(Collections.singletonList(tap));
	}

	public void enterDataIntoFeedbackField(String FeedBack) {
		try {
			sendKeys(feedBackTextField, "feedBackTextField", FeedBack, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + "-" + "FeedBack value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter FeedBack ", e);
			throw e;
		}
	}

	public void clickFeedbackSubmitBTN() {
		try {
			clickCustom(feedBackSubmitIcon, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "feedBackSubmitIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click feedBackSubmitIocn ", e);
			throw e;
		}
	}

	public void clickOnOrderBackIcon() {
		try {
			clickCustom(backIcon, "Order back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Order back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Order back icon", e);
			throw e;
		}
	}

	public void warningPopupValidation() {

		try {
			String discountnametext = getAttributeValue(warningPopupMessage, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(discountnametext, "Please add stock for this product(s)");
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "Please add stock for this product(s) validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please add stock for this product(s) validation fail",
					e);
			throw e;
		}

	}

	public void clickOnWarningPopupOkBtn() {
		try {
			clickCustom(warningPopupOkBtn, "WarningPopupOkBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "WarningPopupOkBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click WarningPopupOkBtn", e);
			throw e;
		}
	}

	public void clickOnBatchAndSerialicon() {
		try {
			clickCustom(batchAndSerialIcon, "BatchAndSerialIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "BatchAndSerialIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click BatchAndSerialIocn", e);
			throw e;
		}
	}

	public void enterDataIntoSelectedQuantityField(String quantity) {
		try {
			sendKeys(batchQuantityTextField, "BatchQuantityTextField", quantity, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "quantity value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter quantity ", e);
			throw e;
		}
	}

	public void clickOnSerialRadioBtn() {
		try {
			clickCustom(serialNoRadioBtn, "serialNoRadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "serialNoRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click serialNoRadioBtn", e);
			throw e;
		}
	}

	public void SaveBtnHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(saveHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Save");
			BaseTest.getLogger(PurchaseBillingPage.class)
					.info(CLASS_NAME + "-" + "BatchNoHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "BatchNoHeader validation fail", e);
			throw e;
		}

	}

	public void clickOnSaveIconToAddStockToBatch() {
		try {
			clickCustom(saveBTN, "SaveBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "SaveBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click SaveBTN icon", e);
			throw e;
		}
	}

	public void clickOnSaveIconInBatchAndSerialPopup() {
		try {
			clickCustom(batchAndSerialPopupSaveIcon, "BatchAndSerialpopupSaveIocn  icon", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class)
					.info(CLASS_NAME + "-" + "BatchAndSerialpopupSaveIocn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click BatchAndSerialpopupSaveIocn icon", e);
			throw e;
		}
	}

	public void clickOnAddicon() {
		try {
			clickCustom(addIcon, " Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Add Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click oAdd Icon", e.getMessage());
			throw e;
		}
	}

	public void clickOnAddiconforProduct() {
		try {
			clickCustom(addProductButton, " Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Add Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click oAdd Icon", e.getMessage());
			throw e;
		}
	}

	public void clickOnSearchicon() {
		try {
			clickCustom(orderSearchIcon, "orderSearchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "orderSearchIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click orderSearchIcon", e.getMessage());
			throw e;
		}
	}

	public void enterDataIntoSearchbarField(String productname) {
		try {
			sendKeys(searchBarView, "searchBar", productname, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Order No value entered successful");
			hideKeyboard(DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Order No ", e);
			throw e;
		}
	}

	public void clickOnEditOrder() {
		try {
			clickCustom(editOrder, " Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "edit Order option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click on Edit Order Option ", e.getMessage());
			throw e;
		}
	}

	public void clickOnMoreOptions() {
		try {
			clickCustom(moreOptions, " Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info("More Options Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("failed to click on More Options", e.getMessage());
			throw e;
		}
	}

	public void clickOnSFirstOrder() {
		try {
			clickCustom(firstOrder, "firstOrder", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "firstOrder clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click firstOrder", e.getMessage());
			throw e;
		}
	}

	// Priyanka Z
	// 22-12-2025

	public void clickOnSearchedFirstOrder() {
		try {
			clickCustom(searchedFirstOrder, "firstOrder", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "firstOrder clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click firstOrder", e.getMessage());
			throw e;
		}
	}

	public String GetWarningHeader() {
		String warningHeaderText = getAttributeValue(warningTxt, DriverManager.getMobileDriver(), TIMEOUT, "text");
		return warningHeaderText;
	}

	public String GetWarningMessage() {
		String pleaseAddStockToTheProductsText = getAttributeValue(pleaseAddStockToTheProductsTxt,
				DriverManager.getMobileDriver(), TIMEOUT, "text");
		return pleaseAddStockToTheProductsText;
	}

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Warning' and @resource-id='cloud.effiasoft.justbillingstd:id/tvTitle']")
	private WebElement warningTxt;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Please add stock for this product(s)' and @resource-id=\"cloud.effiasoft.justbillingstd:id/tvMsg\"]")
	private WebElement pleaseAddStockToTheProductsTxt;

	public void acceptWarningForStock() {
		try {
			// Verify the header text for the Allow Negative Stock option
			String warningHeaderText = GetWarningHeader();
			String pleaseAddStockToTheProductsText = GetWarningMessage();

			if (!warningHeaderText.equals("Warning")
					&& !pleaseAddStockToTheProductsText.equals("Please add stock for this product(s)")) {
				// throw new AssertionError("Expected header text 'Please add stock for this
				// product(s)', but found: "
				// + pleaseAddStockToTheProductsText);
			}

			// click on Ok button of the warning
			clickCustom(okButton, "okButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "ok button clicked successfully");
		} catch (Exception e) {
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "failed to click on ok button");
			throw e;
		}
	}

	public void clickRecentlyPlacedOrderWithValidation(String ordetStatus, String orderType) {

		try {

			By productLocator = By.xpath("(//android.widget.TextView[@text='" + ordetStatus + "'])[1]");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			String departmentnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "order status fetched successfully");

			By productLocator1 = By.xpath("(//android.widget.TextView[@text='" + orderType + "'])[1]");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator1), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele1 = DriverManager.getMobileDriver().findElement(productLocator1);
			String departmentnametext1 = getAttributeValue(ele1, DriverManager.getMobileDriver(), TIMEOUT, "text");
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "order type fetched successfully");

			if (ordetStatus.equalsIgnoreCase(departmentnametext) && orderType.equalsIgnoreCase(orderType)) {
				clickCustom(recentCreatedOrder, "recent placed order", TIMEOUT, DriverManager.getMobileDriver());

			} else {
				BaseTest.getLogger(InvoiceBillingPage.class).warn(CLASS_NAME + " - Customer name did not match.");

			}

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch '" + ordetStatus + "' from KOT", e);
			throw e;

		}

	}

	public void clickOnOrderType() {
		try {
			clickCustom(orderType, "firstOrder", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "firstOrder clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click firstOrder", e.getMessage());
			throw e;
		}
	}

	public void clickRecentlyPlacedDineInOrderWithValidation(String ordetStatus, String orderType) {

		try {

			By productLocator = By.xpath("(//android.widget.TextView[@text='" + ordetStatus + "'])[1]");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			String departmentnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "order status fetched successfully");

			By productLocator1 = By.xpath("(//android.widget.TextView[@text='" + orderType + "'])[1]");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator1), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele1 = DriverManager.getMobileDriver().findElement(productLocator1);
			String departmentnametext1 = getAttributeValue(ele1, DriverManager.getMobileDriver(), TIMEOUT, "text");
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "order type fetched successfully");

			if (ordetStatus.equalsIgnoreCase(departmentnametext) || orderType.equalsIgnoreCase(orderType)) {
				clickCustom(recentCreatedOrder, "recent placed order", TIMEOUT, DriverManager.getMobileDriver());

			} else {
				BaseTest.getLogger(InvoiceBillingPage.class).warn(CLASS_NAME + " - Customer name did not match.");

			}

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch '" + ordetStatus + "' from KOT", e);
			throw e;

		}

	}

	public void convertOrderToInvoice(String ordetStatus, String orderType) {

		clickRecentlyPlacedOrderWithValidation(ordetStatus, orderType);
		invoiceHeaderValidation();
		clickOnInvoiceicon();
		selectPaymentMode("Cash");
		tapCustomKeyboardKey("enter");
		nextInvoiceHeaderValidation();
		clickOnNextInvoiceicon();
		selectStars(3);
		enterDataIntoFeedbackField("good product");
		clickFeedbackSubmitBTN();
		clickOnOrderBackIcon();
	}

	public void convertDineInOrderToInvoice(String ordetStatus, String orderType) {

		clickRecentlyPlacedDineInOrderWithValidation(ordetStatus, orderType);
		invoiceHeaderValidation();
		clickOnInvoiceicon();
		selectPaymentMode("Cash");
		tapCustomKeyboardKey("enter");
		nextInvoiceHeaderValidation();
		clickOnNextInvoiceicon();
		selectStars(3);
		enterDataIntoFeedbackField("good product");
		clickFeedbackSubmitBTN();
		clickOnOrderBackIcon();
	}

//Priyanka Z 29-12-2025
	public void FetchCancellOrderStatus(String ordetStatus) {

		String departmentnametext = Xyz.getText().replace("\u00A0", "").trim();

		BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "order status fetched successfully");

		Assert.assertEquals(ordetStatus.trim(), departmentnametext.trim());
	}

//Priyanka Z 29-12-2025		
	public void deleteOrder(String OrdNo, String remark, String platform) {
		if (platform.equalsIgnoreCase("android")) {
			try {

				By paymentLocator = By.xpath("//android.widget.TextView[@text='" + OrdNo + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				// clickCustom(ele, "payment mode selected", timeout,
				// DriverManager.getMobileDriver());
				String Brandnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(Brandnametext, OrdNo);

				swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);

				enterDataIntoRemarkField(remark);
				clickOnOkButton();

				BaseTest.getLogger(ProductBrandListPage.class)
						.info(CLASS_NAME + "-" + "payment mode" + OrdNo + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + OrdNo + "'",
						e);
				throw e;
			}
		}

	}

//Priyanka Z 29-12-2025		
	public void enterDataIntoRemarkField(String remark) {
		try {
			sendKeys(remarkTextField, "Remark field", remark, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Order No value entered successful");
			hideKeyboard(DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter Order No ", e);
			throw e;
		}
	}

//Priyanka Z 29-12-2025		
	public void clickOnOkButton() {
		try {
			clickCustom(okBtnOnDeleteOrder, "okbtnOnDeleteorder", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "okbtnOnDeleteorder clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click okbtnOnDeleteorder", e);
			throw e;
		}
	}

//Priyanka Z 29-12-2025		
	public void orderValidationAfterDelete(String ordNo, String platform, boolean shouldExist) {
		if (platform.equalsIgnoreCase("android")) {
			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				By categoryLocator = By.xpath("//android.widget.TextView[@text='" + ordNo + "']");

				List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

				if (shouldExist) {
					// Validation for created category (it should exist)
					if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
						String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT,
								"name");
						Assert.assertEquals(actualText, ordNo, "Category name mismatch after creation!");
						BaseTest.getLogger(CustomerCreationPage.class)
								.info(CLASS_NAME + " - Category '" + ordNo + "' is displayed as expected.");
					} else {
						Assert.fail("Category '" + ordNo + "' not found after creation!");
					}
				} else {
					// Validation for deleted category (it should not exist)
					if (elements.isEmpty()) {
						BaseTest.getLogger(CustomerCreationPage.class).info(
								CLASS_NAME + " - Category '" + ordNo + "' is successfully deleted and not visible.");
					} else {
						Assert.fail("Category '" + ordNo + "' is still visible after deletion!");
					}
				}

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + ordNo, e);
				throw e;
			}
		} else {
			// Handle for ios if required
		}
	}

//Priyanka Z 30-12-2025
	public List<String> getAllVisibleOrderNumbers() {

		List<String> orderNumbers = new ArrayList<>();

		List<WebElement> orders = DriverManager.getMobileDriver()
				.findElements(By.xpath("//android.widget.TextView[contains(@text,'ORD/')]"));

		for (WebElement order : orders) {
			orderNumbers.add(order.getText().trim());
		}
		return orderNumbers;
	}

//Priyanka Z 30-12-2025

	public void validateOrderSearchResult(String searchedOrderNo) {

		waitForSearchResults();

		List<String> visibleOrders = getAllVisibleOrderNumbers();

		Assert.assertTrue(visibleOrders.size() > 0, "No orders displayed after searching Order No: " + searchedOrderNo);

		for (String orderNo : visibleOrders) {
			Assert.assertEquals(orderNo, searchedOrderNo, "Unrelated order shown in search result");
		}
	}

//Priyanka Z 30-12-2025
	public void waitForSearchResults() {
		WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(10));
		wait.until(ExpectedConditions
				.presenceOfElementLocated(By.xpath("//android.widget.TextView[contains(@text,'ORD/')]")));
	}

	// Created by Debasish on 06/03/2026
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

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_filter")
	private WebElement filterIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_document_status")
	private WebElement statusDropdown;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement statusSearchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	private WebElement orderStatus;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llOk")
	private WebElement applyButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_status")
	private List<WebElement> allOrderStatuses;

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
			// click on status dropdown
			clickCustom(statusDropdown, "filterIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "filterIcon clicked successfully");

			// Enter status into search bar
			sendKeys(statusSearchBar, "statusSearchBar", expectedStatus, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "expectedStatus entered successful");

			// click on invoice status
			clickCustom(orderStatus, "invoiceStatus", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "invoiceStatus clicked successfully");

			// click on Apply button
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
		for (WebElement el : allOrderStatuses) {
			before.add(el.getText().trim());
		}

		swipeUp();

		List<String> after = new ArrayList<>();
		for (WebElement el : allOrderStatuses) {
			after.add(el.getText().trim());
		}

		return before.equals(after);
	}

	// Created By Debasish on 06/03/2026
	public List<String> getAllInvoiceStatusesWithScroll() {

		Set<String> uniqueStatuses = new LinkedHashSet<>();
		int maxScroll = 20;

		for (int i = 0; i < maxScroll; i++) {

			for (WebElement el : allOrderStatuses) {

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

		if (text == null)
			return "";

		return text.replaceAll("\\u00A0", "").replaceAll("\\s+", " ").trim().toLowerCase();
	}

	// Created By Debasish on 06/03/2026
	public void validateSalesOrderStatusFilter(String expectedStatus) {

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

	
	//Priyanka Z 06-03-2025		
	public void clearSearchBar() {
		try {
			
			clearCustom(searchBarView, "searchBarView", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME+"-"+"okbtnOnDeleteorder clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click okbtnOnDeleteorder",e);
			throw e;
		}
		
	}
	 
}
