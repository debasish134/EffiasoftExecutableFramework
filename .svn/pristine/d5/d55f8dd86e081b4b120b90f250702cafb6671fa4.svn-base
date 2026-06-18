package mobilePages.Transaction.Estimations;

import static java.time.Duration.ofMillis;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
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
import mobilePages.Master.Suppliers.SupplierListPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class EstimationListPage extends WebDriverUtility {
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsDarkSearch\"]")
	private WebElement searchIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIocn;
	@AndroidFindBy(accessibility = "Filter")private WebElement filterIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
	private WebElement addIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Search estimation by No./customer\"]")	
	private WebElement searchBar;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Invoice']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Invoice\"]")
	private WebElement invoiceHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/frmTwo")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsEditWhite\"]")
	private WebElement invoiceIcon;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Order\"]")
	private WebElement orderHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/frmOne")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsEditDark\"]")
	private WebElement orderIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlInvoice")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsEditDark\"]")
	private WebElement orderSummaryInvoiceIcon;
		
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Next']")
	private WebElement nextInvoiceHeader;

	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"NEXT ESTIMATION\"]")
	private WebElement nextEstimationHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	private WebElement NextInvoiceIcon;

	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement nextEstimationIcon;
	
	@AndroidFindBy(xpath = "//android.widget.RatingBar")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='Rating']")
	private WebElement ratingBar;
	
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextView")
	private WebElement feedBackTextField;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
	private WebElement keyPadDoneBtn;

	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='forward white']")
	private WebElement feedBackSubmitIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Please add stock for this product(s)\"]")
	private WebElement warningPopupMessage;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement warningPopupOkBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_batch_serial")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"POS BatchSerial\"]")
	private WebElement batchAndSerialIocn;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_selected_quantity']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField")
	private WebElement batchQuantityTextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"SAVE\"]")
	private WebElement saveHeader;
	
	
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/btn_save']/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
	private WebElement saveBTN;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
	private WebElement batchAndSerialPopupSaveIocn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_serial_number")
	//@iOSXCUITFindBy(xpath="")
	private WebElement serialNoRadioBtn;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"]")
	private WebElement radioBtnStockOutPage;

	
	
	
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='numberpad enter']")
	private WebElement numpadEnter;

	
	public EstimationListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	public void clickOnEstimationBackIcon() {
		try {
			clickCustom(backIocn, "Estimation back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"Estimation back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Estimation back icon",e);
			throw e;
		}
	}
	
	public void clickOnEstimationAddIcon() {
		try {
			clickCustom(addIcon, "New Estimation creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"New Estimation creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Estimation creation add icon",e);
			throw e;
		}
	}
	
	
	public void clickOnSearchIcon() {
		try {
			clickCustom(searchIocn, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"searchIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click searchIcon ",e);
			throw e;
		}
	}
	
	public void enterDataIntoSearchbarField(String EstimationNo) {
		try {
			sendKeys(searchBar, "searchBar", EstimationNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Estimation No value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Estimation No ",e);
			throw e;
		}
	}
	
	public void clickOnSearchedEstimation(String Estimation) {
		try {
			By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ Estimation +"']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"searched customer"+Estimation+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched customer '" + Estimation + "'", e);
			throw e;
		}
		
		
		
		
		
	}
	
	
	
public void orderHeaderValidation(String platform) {
	if(platform.equalsIgnoreCase("android"))
	{
		
		try {
			String categorynametext=getAttributeValue(orderHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Order");
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Order name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Order name validation fail",e);
			throw e;
		}
	}
	else
	{
		{
			
			try {
				String categorynametext=getAttributeValue(orderHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(categorynametext, "Order");
				BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Order name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Order name validation fail",e);
				throw e;
			}

	
		
	}
	}
}



	
	public void clickOnInvoiceicon() {
		try {
			clickCustom(invoiceIcon, "InvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"InvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click InvoiceIcon",e);
			throw e;
		}
	}
	
	//Order
	
public void invoiceHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(invoiceHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "Invoice");
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Invoice name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice name validation fail",e);
			throw e;
		}
		
	}
	
	public void clickOnOrdericon() {
		try {
			clickCustom(orderIcon, "OrderIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"OrderIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click OrderIcon",e);
			throw e;
		}
	}
	
	public void clickOnOrderSummaryInvoiceicon() {
		try {
			clickCustom(orderSummaryInvoiceIcon, "orderSummaryInvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"orderSummaryInvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click orderSummaryInvoiceIcon",e);
			throw e;
		}
	}
	

	public void selectPaymentMode(String paymentMode) {
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			
			
			By paymentLocator =By.xpath("//XCUIElementTypeStaticText[@name='" + paymentMode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + paymentMode + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + paymentMode + "'",
					e);
			throw e;

		}

	}
	
	public void clickOnNumpadEnter() {
		try {
			clickCustom(numpadEnter, "numpadEnter icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierListPage.class).info(CLASS_NAME+"-"+"numpadEnter icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click numpadEnter  icon",e);
			throw e;
		}
	}
	
	
	
	public void tapCustomKeyboardKey(String key) {
	    AppiumDriver driver = DriverManager.getMobileDriver();
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    try {
	        WebElement keyboardView = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            AppiumBy.id("cloud.effiasoft.justbillingstd:id/keyboard_view")
	        ));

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
	                case "cross": index = 0; break;
	                case "clr":   index = 1; break;
	                case "enter": index = 2; break;
	                default:
	                    throw new IllegalArgumentException("Unsupported key: " + key);
	            }

	            int specialKeyHeight = height / 3;
	            tapX = startX + leftWidth + (rightWidth / 2);
	            tapY = startY + index * specialKeyHeight + (specialKeyHeight / 2);
	        }

	        performTap(tapX, tapY);
	        BaseTest.getLogger(getClass()).info(CLASS_NAME+"-"+"Tapped key: " + key);

	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to tap key: " + key, e);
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
			String categorynametext=getAttributeValue(nextInvoiceHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Next");
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Next Invoice name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Next Invoice name validation fail",e);
			throw e;
		}
		
	}
	

public void clickOnNextInvoiceicon() {
	try {
		clickCustom(NextInvoiceIcon, "Next InvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Next InvoiceIcon clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Next InvoiceIcon",e);
		throw e;
	}
}
	
	
	
public void nextEstimaationHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(nextEstimationHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "NEXT ESTIMATION");
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Next Invoice name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Next Invoice name validation fail",e);
			throw e;
		}
		
	}
	
	public void clickOnNextEstimationicon() {
		try {
			clickCustom(nextEstimationIcon, "Next InvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"Next InvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Next InvoiceIcon",e);
			throw e;
		}
	}
	
	
	public void selectStars( int starCount) {
		   // WebElement ratingBar = driver.findElement(AppiumBy.xpath("//android.widget.RatingBar"));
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
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"FeedBack value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter FeedBack ",e);
			throw e;
		}
	}

	public void clickOnDoneButton() {
		try {
			clickCustom(keyPadDoneBtn, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"feedBackSubmitIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click feedBackSubmitIocn ",e);
			throw e;
		}
	}
	
	public void clickFeedbackSubmitBTN() {
		try {
			clickCustom(feedBackSubmitIocn, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"feedBackSubmitIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click feedBackSubmitIocn ",e);
			throw e;
		}
	}
	
	public void warningPopupValidation() {

		try {
			String discountnametext = getAttributeValue(warningPopupMessage, DriverManager.getMobileDriver(), TIMEOUT,
					"name");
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
			clickCustom(batchAndSerialIocn, "BatchAndSerialIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME+"-"+"BatchAndSerialIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click BatchAndSerialIocn",e);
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
	
	public void clickOnRadioBtnStockOutPage() {
		try {
			clickCustom(radioBtnStockOutPage, "RadioBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "serialNoRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click RadioBtn", e);
			throw e;
		}
	}
	
	
	public void SaveBtnHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(saveHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "SAVE");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "BatchNoHeader validation successful");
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
			clickCustom(batchAndSerialPopupSaveIocn, "BatchAndSerialpopupSaveIocn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "BatchAndSerialpopupSaveIocn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click BatchAndSerialpopupSaveIocn icon", e);
			throw e;
		}
	}
	
	
	public void convertEstimationToInvoice(String EstimationNo) {
		clickOnSearchIcon();
		enterDataIntoSearchbarField(EstimationNo);
		clickOnSearchedEstimation(EstimationNo);
		invoiceHeaderValidation();
		clickOnInvoiceicon();
		
		selectPaymentMode("Cash");
		clickOnNumpadEnter();
		nextEstimaationHeaderValidation();
		clickOnNextEstimationicon();
		selectStars(3);
		enterDataIntoFeedbackField("good product");
		clickOnDoneButton();
		clickFeedbackSubmitBTN();
		clickOnEstimationBackIcon();
	}
	

	
	
}
