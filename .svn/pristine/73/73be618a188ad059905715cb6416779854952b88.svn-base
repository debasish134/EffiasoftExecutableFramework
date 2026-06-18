package mobilePages.Transaction.DineIn;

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
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Invoices.InvoiceListPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class DineInBillingPage extends WebDriverUtility {
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgBack")
	private WebElement backIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSearch")
	private WebElement searchIocn;
	@AndroidFindBy(xpath = "//android.widget.EditText[@text='Search product by name/code']")
	private WebElement searchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	private WebElement checkoutBTN;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	private WebElement chooseCustomerBTN;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSorting")
	private WebElement sortingAndActionBTN;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_customer_search")
	private WebElement customerSearchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_total_amount")
	private WebElement SalesOrderTotalPrice;
	
	
	//19-02-2026 Priyanka Z
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llClearCart")
	private WebElement paymentIocnInCheckout;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	private WebElement nextOrderBtn;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	private WebElement feedBackTextField;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	private WebElement feedBackSubmitIocn;
	
	@AndroidFindBy(xpath = "//android.widget.RatingBar")
	private WebElement ratingBar;
	
	//17-2-2026 --->PriyankaZ
	@AndroidFindBy (id="cloud.effiasoft.justbillingstd:id/btn_add_product")
	private WebElement addProductButton;
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Add New Customer\")")
	private WebElement runtimeCustomerAddBtn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgAdvance")
	private WebElement showAdvanceOption;
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='cloud.effiasoft.justbillingstd:id/ll_plus']/android.widget.FrameLayout")
	private WebElement plusBtn;
	
	//20-02-2026 Priyanka Z
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llSkipStep")
	private WebElement customerSkipBtn;


	
	public DineInBillingPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	//17-2-2026 --->PriyankaZ
	public void clickOnAddiconforProduct() {
		try {
			clickCustom(addProductButton, " Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME + "-" + "Add Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click oAdd Icon", e.getMessage());
			throw e;
		}
	}
	
	public void clickOnProductSearchIcon() {
		try {
			clickCustom(searchIocn, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "searchIcon clicked successfully");
			// Wait for the search bar to be visible after the click
			waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click searchIcon: " + e.getMessage(),e);
			throw e;
		}
	}
	
	
	public void enterDataProductSearchiconField(String productName) {
		try {
			sendKeys(searchBar, "searchBar", productName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME+"-"+"Invoice No value entered successful");
			
					
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter productName: " + e);
			throw e;
		}
	}
	public void addProductIntoCart(String productName) {

		try {
			scrollToElementByText(productName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
			// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
			// timeout, DriverManager.getMobileDriver());
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "product added into cart successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + productName + "' to cart", e);
			throw e;

		}

	}

	public String fetchSalesOrderPrice() {
		try {
			String price = getAttributeValue(SalesOrderTotalPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			// String cleanedPrice = price.replace(".00", "").trim();
			if (amount.endsWith(".00")) {
				amount = amount.replace(".00", "");
			}

			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "SalesOrder price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "SalesOrder  fetching failed", e);
			return null;
		}
	}
	
	
	public void clickOnPaymentIconInCheckoutScreen() {
		try {
			clickCustom(paymentIocnInCheckout, "paymentIocnInCheckout  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "paymentIocnInCheckout icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click paymentIocnInCheckout icon", e.getMessage(),e);
			throw e;
		}
	}
	
	
	public void clickOnProductCheckoutIcon() {
		try {
			clickCustom(checkoutBTN, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "checkoutBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click checkoutBTN icon", e.getMessage(),e);
			throw e;
		}
	}
	
	public void clickOnChooseCustomerIconInModifyScreen() {
		try {
			clickCustom(chooseCustomerBTN, "chooseCustomerBTN ", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "chooseCustomerBTN  clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click chooseCustomerBTN  in modifyy screen",
					e.getMessage(),e);
			throw e;
		}
	}

	public void enterDataIntocustomerSearchBarField(String customerFirstName) {
		try {
			sendKeys(customerSearchBar, "customerSearchBar", customerFirstName, TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "customerSearchBar value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter customerSearchBar ", e.getMessage(),e);
			throw e;
		}
	}

	public void clickOnSearchedCustomer(String customerName) {
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + customerName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class)
					.info(CLASS_NAME + "-" + "searched customer" + customerName + "clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to click on searched customer '" + customerName + "'", e);
			throw e;
		}

	}
	
	
	public void selectPaymentMode(String paymentMode) {
		try {
			scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			By paymentLocator = By.xpath("//android.widget.TextView[@text='" + paymentMode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"payment mode"+paymentMode+"clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on payment mode '" + paymentMode + "'", e);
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
	
	public void clickOnNextOrder() {
		try {
			clickCustom(nextOrderBtn, "nextOrderBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "nextOrderBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click nextOrderBtn", e.getMessage(),e);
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
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter FeedBack ", e.getMessage(),e);
			throw e;
		}
	}

	public void clickFeedbackSubmitBTN() {
		try {
			clickCustom(feedBackSubmitIocn, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "feedBackSubmitIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click feedBackSubmitIocn ", e.getMessage(),e);
			throw e;
		}
	}

	
	//17-2-2026 Priyanka Z

	public void clickOnRuntimeCustomerAddBtn() {
		try {
			clickCustom(runtimeCustomerAddBtn, "RuntimeCustomerAddBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME+"-"+"RuntimeCustomerAddBtn  clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to RuntimeCustomerAddBtn",e);
			throw e;
		}
	}
	
	
	

	//Priyanka Z 19-2-2026
	public void longPressElementA(AppiumDriver driver, WebElement element, int durationInMillis) {

	    try {
	        BaseTest.getLogger(WebDriverUtility.class)
	                .info("Attempting to long press on the element");

	        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

	        Sequence longPress = new Sequence(finger, 1);

	        longPress.addAction(finger.createPointerMove(
	                Duration.ZERO,
	                PointerInput.Origin.fromElement(element),
	                0, 0
	        ));

	        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

	        longPress.addAction(finger.createPointerMove(
	                Duration.ofMillis(durationInMillis),
	                PointerInput.Origin.fromElement(element),
	                0, 0
	        ));

	        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	        driver.perform(Collections.singletonList(longPress));

	        BaseTest.getLogger(WebDriverUtility.class)
	                .info("Successfully performed long press");

	    } catch (Exception e) {
	        BaseTest.getErrorLogger()
	                .error("Failed to perform long press", e);
	        throw e;
	    }
	}



	//Priyanka Z 19-2-2026
	public void longPressProduct(String productName, int duration, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			scrollToElementByText(productName, DriverManager.getMobileDriver());
		    By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			longPressElementA(DriverManager.getMobileDriver(), ele, duration);
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "product long pressed successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to long press product '" + productName + "'", e);
			throw e;
		}
		}
		else
		{
			try {
				scrollByText(productName, DriverManager.getMobileDriver(), BaseTest.platform);
				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				longPressElementA(DriverManager.getMobileDriver(), ele, duration);
				BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "product long pressed successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to long press product '" + productName + "'", e);
				throw e;
			}
			
		}
	
	}
	
	//Priyanka Z 19-2-2026

	public void clickOnShowAdvanceOption() {
		try {
			clickCustom(showAdvanceOption, "showAdvanceOption  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class)
					.info(CLASS_NAME + "-" + "showAdvanceOption icon clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(
					CLASS_NAME + "-" + "failed to click showAdvanceOption icon in modifyy screen", e);
			throw e;
		}
	}
	public void clickOnPlusIconToIncreaseProductInModifyScreen() {
		try {
			clickCustom(plusBtn, "plusBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "plusBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click plusBtn icon", e);
			throw e;
		}
	}

//20-2-2026 Priyanka Z	
	public void clickOnCustomerSkipBtn() {
		try {
			clickCustom(customerSkipBtn, "customerSkipBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "customerSkipBtn clicked successfully");
			// Wait for the search bar to be visible after the click
			// waitForElementVisibility(searchbar, timeout,
			// DriverManager.getMobileDriver());
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click customerSkipBtn: " + e);
			throw e;
		}
	}
	
	//24-2-2026 Priyanka Z	
		public void clickOnBackIcon() {
			try {
				clickCustom(backIocn, "Back Iocn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Back Iocn clicked successfully");
				// Wait for the search bar to be visible after the click
				// waitForElementVisibility(searchbar, timeout,
				// DriverManager.getMobileDriver());
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Back Iocn: " + e);
				throw e;
			}
		}
	
	
		
		//Priyanka Z 5-3-2026	
		public void validateProductAfterSearch(String productName, String platform, boolean shouldExist) {
		  if (platform.equalsIgnoreCase("android")) {
		      try {
		          threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
		          By categoryLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");

		          List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

		          if (shouldExist) {
		              // Validation for created category (it should exist)
		              if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
		                  String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
		                  Assert.assertEquals(actualText, productName, "Category name mismatch after creation!");
		                  BaseTest.getLogger(OrdersBillingPage.class)
		                          .info(CLASS_NAME + " - Category '" + productName + "' is displayed as expected.");
		              } else {
		                  Assert.fail("Category '" + productName + "' not found after creation!");
		              }
		          } else {
		              // Validation for deleted category (it should not exist)
		              if (elements.isEmpty()) {
		                  BaseTest.getLogger(OrdersBillingPage.class)
		                          .info(CLASS_NAME + " - Category '" + productName + "' is successfully deleted and not visible.");
		              } else {
		                  Assert.fail("Category '" + productName + "' is still visible after deletion!");
		              }
		          }

		      } catch (Exception e) {
		          BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + productName, e);
		          throw e;
		      }
		  } else {
		      // Handle for ios if required
		  }
		}


	
}

