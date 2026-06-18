package mobilePages.Transaction.Invoices;



import static java.time.Duration.ofMillis;

import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

public class InvoiceCompletedPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNumber")
	private WebElement invoiceNumber;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNext")private WebElement nextInvoiceHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnNext")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement nextInvoiceIcon;
	
	@AndroidFindBy(xpath = "//android.widget.RatingBar")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='Rating']")
	private WebElement ratingBar;
	
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextView")
	private WebElement feedBackTextField;

	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
	private WebElement keyPadDoneBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnNext")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='forward white']")
	private WebElement feedBackSubmitIcon;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_balance_amount']")
    private WebElement balanceAmount;
	
	  @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_balance_amount")
	    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Grand Total\"]/following-sibling::XCUIElementTypeStaticText[1]")
	    private WebElement grandTotal;
 
    @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/imgEditCustomer")
    private WebElement addCustomer;

	
	public InvoiceCompletedPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	/*public String fetchInvoiceNumber() {
		
		try {
			//scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String invoicetext=getAttributeValue(invoiceNumber, DriverManager.getMobileDriver(), timeout, "text");
			BaseTest.getLogger(InvoiceCompletedPage.class).info("invoiceNumber  fetched successful");
			return invoicetext;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("invoiceNumber fetching fail",e);
			return null;
		}

}*/
	
	
	public String fetchInvoiceNumber(String platform) {
		
		if(platform.equalsIgnoreCase("android"))
		{
			try {
		        String invoiceText = getAttributeValue(invoiceNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
	 
		        // Remove "Invoice# " prefix if present
		        String cleanedInvoice = invoiceText.replace("Invoice# ", "").trim();
	 
		        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"Invoice number fetched successfully: " + cleanedInvoice);
		        return cleanedInvoice;
		    } catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice number fetching failed", e);
		        return null;
		    }
		}
		else {
			 try {
			        // Locate the element whose name starts with "Invoice#"
			        WebElement invoiceElement =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'Invoice#')]"));

			        // Get the name attribute (e.g. "Invoice# INV/B1/1/24")
			        String invoiceText = invoiceElement.getText();

			        // Remove "Invoice# " prefix and return only invoice ID
			        String cleanedInvoice = invoiceText.replace("Invoice# ", "").trim();

			        BaseTest.getLogger(InvoiceCompletedPage.class)
			            .info(CLASS_NAME + " - Invoice number fetched successfully: " + cleanedInvoice);

			        return cleanedInvoice;

			    } catch (Exception e) {
			        BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed", e);
			        return null;
			    }		
		}
	
	}


	 public String fetchInvoiceNumberInCustFeedbackPage(String platfrom) {
	    	if(platfrom.equalsIgnoreCase("android"))
	    	{
	        try {
	            String invoiceText = getAttributeValue(invoiceNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + "-" + "Invoice number fetched successfully: " + invoiceText);
	            return invoiceText;
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice number fetching failed", e);
	            return null;
	        }
	    	}else {
	    		 try {
	    		        // Locate the element whose name starts with "Purchase#"
	    		        WebElement Estimationtext =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'INV')]"));

	    		        // Get the name attribute (e.g. "Purchase# PUR/B1/1/24")
	    		        String invoiceText = Estimationtext.getText();
	    		        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + " - Purchase number fetched successfully: " + invoiceText);

	    		        return invoiceText;

	    		    } catch (Exception e) {
	    		        BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed", e);
	    		        return null;
	    		    }	
			}
	    }
	    
	    
	    
	/*public void nextInvoiceHeaderValidation() {
		
		try {
			//scrollToElementByText("Aadhaar", DriverManager.getMobileDriver());
			String NextInvoicetext=getAttributeValue(nextInvoiceHeader, DriverManager.getMobileDriver(), timeout, "text");
			Assert.assertEquals(NextInvoicetext, "Next\r\n"
					+ "Invoice");
			BaseTest.getLogger(CustomerCreationPage.class).info("nextInvoiceHeader  validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("nextInvoiceHeader validation fail",e);
		}
		
	}*/
	
	
	public void clickNextInvoiceBTN() {
		try {
			clickCustom(nextInvoiceIcon, "nextInvoiceIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"nextInvoiceIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click nextInvoiceIcon ",e);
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
			BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"FeedBack value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter FeedBack ",e);
			throw e;
		}
	}
	
	public void clickFeedbackSubmitBTN() {
		try {
			clickCustom(feedBackSubmitIcon, "feedBackSubmitIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"feedBackSubmitIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click feedBackSubmitIocn ",e);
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
	
	   public void clickAddCustomer() throws Exception {
	        try {
	            clickCustom(addCustomer, "Add Customer button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + "-" + "Add Customer button clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Add Customer button", e.getMessage());
	            throw e;
	        }
	    }
	 
	 
	public String fetchTotal() throws Exception {
	        try {
	            String price = getAttributeValue(balanceAmount, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            Pattern pattern = Pattern.compile("\\d{1,3}(,\\d{3})*(\\.\\d+)?");
	            Matcher matcher = pattern.matcher(price);
	            String amount = null;
	            if (matcher.find()) {
	                amount = matcher.group().replace(",", "");
	                if (amount.endsWith(".00")) {
	                    amount = amount.replace(".00", "");
	                }
	                BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME + "-" + "Total amount fetched successfully: " + amount);
	            } else {
	                BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "No price pattern matched in: " + price);
	            }
	            return amount;
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch total amount", e.getMessage());
	            throw e;
	        }
	    }

	
	
	
	public float fetchGrandTotal(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
			String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "text");
			float grandTotalValue = extractNumericValue(grandTotalRaw);
			return grandTotalValue;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
			throw e;
		}
		}
		else {
			try {
				scrollToElementByText("Grand Total", DriverManager.getMobileDriver());
				String grandTotalRaw = getAttributeValue(grandTotal, DriverManager.getMobileDriver(), TIMEOUT, "name");
				float grandTotalValue = extractNumericValue(grandTotalRaw);
				return grandTotalValue;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch grand total: " + e.getMessage());
				throw e;
			}
			
		}
	}
	
	public float extractNumericValue(String input) {
		try {
			if (input == null || input.isEmpty()) {
				return 0.0f;
			}
			String numericString = input.replaceAll("[^0-9.]", "");
			Pattern pattern = Pattern.compile("\\d*\\.?\\d*");
			Matcher matcher = pattern.matcher(numericString);
			if (matcher.find()) {
				return Float.parseFloat(matcher.group());
			}
			return 0.0f;
		} catch (NumberFormatException e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to parse numeric value from: " + input);
			throw e;
		}
	}
	

	
}
