package mobilePages.Transaction.Purchases;

import static java.time.Duration.ofMillis;

import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class PurchaseCompletedPage extends WebDriverUtility{
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNumber")private WebElement invoiceNumber;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNext")private WebElement nextInvoiceHeader;
	
	//Modified by Vivek on 9/12/25
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnNext")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement nextInvoiceIcon;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"PROCEED\"]")
	private WebElement proceedBtn;
	
	@AndroidFindBy(xpath = "//android.widget.RatingBar")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='Rating']")
	private WebElement ratingBar;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextView")
	private WebElement feedBackTextField;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
	private WebElement keyPadDoneBtn;

	//Modified by Vivek on 9/12/25
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnNext")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='forward white']")
	private WebElement feedBackSubmitIcon;


	
	public PurchaseCompletedPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	//Modified by Vivek on 24/12/25
	//Purchase# PUR/B1/1/2
	public String fetchPurchaseInvoiceNumber(String PlatformType) {
		
		if(PlatformType.equalsIgnoreCase("android"))
		{
			try {
	            String invoiceText = getAttributeValue(invoiceNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            String cleanedInvoice = invoiceText.replaceAll("Purchase#", "").trim();
	            BaseTest.getLogger(PurchaseCompletedPage.class).info("PurchaseInvoice number fetched successfully: " + cleanedInvoice);
	            return cleanedInvoice;
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error("Invoice number fetching failed", e);
	            throw e;
	        }
			
		}		
	else {
	    try {
	        // Locate the element whose name starts with "Purchase#"
	        WebElement PurchaseElement =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'Purchase#')]"));

	        // Get the name attribute (e.g. "Purchase# PUR/B1/1/24")
	        String invoiceText = PurchaseElement.getText();

	        // Remove "Purchase# " prefix and return only Purchase ID
	      String cleanedInvoice = invoiceText.replaceAll("Purchase#\\s*", "").trim();


	        BaseTest.getLogger(PurchaseCompletedPage.class)
	            .info(CLASS_NAME + " - Purchase number fetched successfully: " + cleanedInvoice);

	        return cleanedInvoice;

	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed", e);
	        return null;
	    }
	}
	}
	
	
	
	public void clickNextPurchaseBTN() {
		try {
			clickCustom(nextInvoiceIcon, "nextPurchaseInvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseCompletedPage.class).info(CLASS_NAME+"-"+"nextPurchaseInvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click nextPurchaseInvoiceIcon ",e);
			throw e;
		}
	}
	
	public void clickOnProceedButton() {
		try {
			clickCustom(proceedBtn, "nextPurchaseInvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseCompletedPage.class).info(CLASS_NAME+"-"+"nextPurchaseInvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click nextPurchaseInvoiceIcon ",e);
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
				BaseTest.getLogger(PurchaseCompletedPage.class).info(CLASS_NAME+"-"+"FeedBack value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter FeedBack ",e);
				throw e;
			}
		}
		
		
		public void clickOnDoneButton() {
			try {
				clickCustom(keyPadDoneBtn, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(PurchaseCompletedPage.class).info(CLASS_NAME+"-"+"feedBackSubmitIocn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click feedBackSubmitIocn ",e);
				throw e;
			}
		}
		
		public void clickFeedbackSubmitBTN() {
			try {
				clickCustom(feedBackSubmitIcon, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(PurchaseCompletedPage.class).info(CLASS_NAME+"-"+"feedBackSubmitIocn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click feedBackSubmitIocn ",e);
				throw e;
			}
		}
	
}
