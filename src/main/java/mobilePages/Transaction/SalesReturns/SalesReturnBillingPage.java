package mobilePages.Transaction.SalesReturns;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class SalesReturnBillingPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSearch")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsDarkSearch\"]")
	private WebElement searchIocn;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Search product by name/code\"]")
	private WebElement searchBar;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_total_amount")
	private WebElement salesInvoiceTotalPrice;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_proceed_to_cart")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement checkoutBTN;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Exchange']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Exchange\"]")
	private WebElement exchangeHeader;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Sales return   exchange\"]")
	private WebElement exchangeBTN;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Refund']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Refund\"]")
	private WebElement refundHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Sales return   Refund \"]")
	private WebElement refundBTN;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_invoice_amount")
	private WebElement refundPopupInvoiceAmount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_refund_amount")
	private WebElement refundPopupRefundAmnt;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Cash']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Cash\"]")
	private WebElement cashHeader;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=' ']")
	private WebElement cashBtn;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Wallet']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Wallet\"]")
	private WebElement walletHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Returns   Refund   Wallet\"]")
	private WebElement walletBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement informationPopupOkBtn;
	
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Yes\"]/parent::XCUIElementTypeButton")
	private WebElement yesBtn;

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	
	private WebElement priceInInformationPopup;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_exchange_limit")
	private WebElement exchangeLimit;

	public SalesReturnBillingPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnSalesReturnProductSearchIcon() {
		try {
			clickCustom(searchIocn, "searchIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SalesReturnBillingPage.class).info(CLASS_NAME + "-" + "searchIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click searchIocn", e);
			throw e;
		}
	}

	public void enterDataProductSearchiconField(String productName) {
		try {
			sendKeys(searchBar, "searchbar", productName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + "-" + "productName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter productName ", e);
			throw e;
		}
	}

	
	public void addProductIntoCart(String productName, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			
			scrollToElementByText(productName, DriverManager.getMobileDriver());
			By productLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product added into cart successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + productName + "' to cart", e);
			throw e;

		}
		}
		
		else {
			try {
				
				scrollByText(productName, DriverManager.getMobileDriver(), BaseTest.platform);
				By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product added into cart successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + productName + "' to cart", e);
				throw e;

			}
			
		}

	}
	
	

	
    public String fetchSalesReturnInvoicePrice(String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		try {
			String price = getAttributeValue(salesInvoiceTotalPrice, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			// String cleanedPrice = price.replace(".00", "").trim();
			if (amount.endsWith(".00")) {
				amount = amount.replace(".00", "");
			}

			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
		}
		else {
			try {
				
				WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeStaticText[starts-with(@name, '₹ ')])[2]"));
				String price = totalPrice.getText();

				// remove everything except number
				String amount = price.replaceAll("[^0-9.]", "");
				// Remove "Invoice# " prefix if present
				// String cleanedPrice = price.replace(".00", "").trim();
				if (amount.endsWith(".00")) {
					amount = amount.replace(".00", "");
				}

				BaseTest.getLogger(InvoiceCompletedPage.class)
						.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
				return amount;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
				return null;
			}
	}
	}

	

	public void clickOnProductCheckoutIcon() {
		try {
			clickCustom(checkoutBTN, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + "-" + "checkoutBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click checkoutBTN icon", e);
			throw e;
		}
	}

	public void refundHeaderValidation(String platform) {
		if(platform.equalsIgnoreCase("aandroid"))
		{

		try {
			String categorynametext = getAttributeValue(refundHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Refund");
			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + "-" + "RefundHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "RefundHeader validation fail", e);
			throw e;
		}
		}
		else {
			try {
				String categorynametext = getAttributeValue(refundHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(categorynametext, "Refund");
				BaseTest.getLogger(SalesReturnBillingPage.class)
						.info(CLASS_NAME + "-" + "RefundHeader validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "RefundHeader validation fail", e);
				throw e;
			}
			
		}

	}

	public void clickOnRefundBTNicon() {
		try {
			clickCustom(refundBTN, "RefundBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "RefundBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click RefundBTN", e);
			throw e;
		}
	}

	public void exchangeHeaderValidation(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			String categorynametext = getAttributeValue(exchangeHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Exchange");
			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + "-" + "ExchangeHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "ExchangeHeader validation fail", e);
			throw e;
		}
		}
		else {
		try {
			String categorynametext = getAttributeValue(exchangeHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"name");
			Assert.assertEquals(categorynametext, "Exchange");
			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + "-" + "ExchangeHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "ExchangeHeader validation fail", e);
			throw e;
		}
		}

	}

	public void clickOnExchangeBTNicon() {
		try {
			clickCustom(exchangeBTN, "ExchangeBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "ExchangeBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click ExchangeBTN", e);
			throw e;
		}
	}

	public String fetchInvoiceAmountInRefundPopup(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			String price = getAttributeValue(refundPopupInvoiceAmount, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			// String cleanedPrice = price.replace(".00", "").trim();
			if (amount.endsWith(".00")) {
				amount = amount.replace(".00", "");
			}

			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}}
		
		else {
			try {
		    	WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='Invoice Amount']/following-sibling::XCUIElementTypeStaticText"));
				String price = totalPrice.getText();
				System.out.println("price is " +price);

		        //remove everything except number
		        String amount = price.replaceAll("[^0-9.]", "");
		        // Remove "Invoice# " prefix if present
		       // String cleanedPrice = price.replace(".00", "").trim();
		        if (amount.endsWith(".00")) {
		            amount = amount.replace(".00", "");
		        }

		        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"exchange limit price fetched successfully: " + amount);
		        return amount;
		    } catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"exchange limit price fetching failed", e);
		        return null;
		    }
			
		}
	}

	
	
	
	
	
	public String fetchRefundAmountInRefundPopup(String platform) {
		if (platform.equalsIgnoreCase("android"))
		{
		
		try {
			String price = getAttributeValue(refundPopupRefundAmnt, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			// String cleanedPrice = price.replace(".00", "").trim();
			if (amount.endsWith(".00")) {
				amount = amount.replace(".00", "");
			}

			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
		}

		else {
			try {
		    	WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"Refund Amount\"]/following-sibling::XCUIElementTypeStaticText"));
				String price = totalPrice.getText();
				System.out.println("price is " +price);

		        //remove everything except number
		        String amount = price.replaceAll("[^0-9.]", "");
		        // Remove "Invoice# " prefix if present
		       // String cleanedPrice = price.replace(".00", "").trim();
		        if (amount.endsWith(".00")) {
		            amount = amount.replace(".00", "");
		        }

		        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"exchange limit price fetched successfully: " + amount);
		        return amount;
		    } catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"exchange limit price fetching failed", e);
		        return null;
		    }
			
		}
		
	}

	
	
	
	
	
	
	public void cashHeaderValidation(String platform) {
		if (platform.equalsIgnoreCase("aandroid"))
		{

		try {
			String categorynametext = getAttributeValue(cashHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Cash");
			BaseTest.getLogger(SalesReturnBillingPage.class).info(CLASS_NAME + "-" + "CashHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CashHeader validation fail", e);
			throw e;
		}
		}
		else {
			try {
				String categorynametext = getAttributeValue(cashHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(categorynametext, "Cash");
				BaseTest.getLogger(SalesReturnBillingPage.class).info(CLASS_NAME + "-" + "CashHeader validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "CashHeader validation fail", e);
				throw e;
			}
			
		}

	}

	public void clickOnCashBTNicon() {
		try {
			clickCustom(cashBtn, "CashdBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "CashdBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click CashdBTN", e);
			throw e;
		}
	}

	public void walletHeaderValidation(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{

		try {
			String categorynametext = getAttributeValue(walletHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Wallet");
			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + "-" + "WalletHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "WalletHeader validation fail", e);
			throw e;
		}
		}
		try {
			String categorynametext = getAttributeValue(walletHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "Wallet");
			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + "-" + "WalletHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "WalletHeader validation fail", e);
			throw e;
		}

	}

	public void clickOnWalletBTNicon() {
		try {
			clickCustom(walletBtn, "WalletBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME + "-" + "WalletBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click WalletBTN", e);
			throw e;
		}
	}

	public String fetchReturnPriceInInformationPopup(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
		
			
			String price = getAttributeValue(priceInInformationPopup, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// Log raw input for verification
			BaseTest.getLogger(SalesReturnBillingPage.class).info(CLASS_NAME + " - Raw text fetched: " + price);

			// Use regex to match numbers with optional commas and decimal part
			Pattern pattern = Pattern.compile("\\d{1,3}(,\\d{3})*(\\.\\d+)?");
			Matcher matcher = pattern.matcher(price);

			String amount = null;
			if (matcher.find()) {
				amount = matcher.group(); // e.g., "1,640.00"

				// Remove commas
				amount = amount.replace(",", "");

				// Remove trailing .00
				if (amount.endsWith(".00")) {
					amount = amount.replace(".00", "");
				}
			}

			BaseTest.getLogger(SalesReturnBillingPage.class)
					.info(CLASS_NAME + " - PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice price fetching failed", e);
			return null;
		}
		}
		else
		{
			try {
				WebElement infoPopUp=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeTextView[starts-with(@name, 'Please refund the customer an amount of')]"));
				
				String price = getAttributeValue(infoPopUp, DriverManager.getMobileDriver(), TIMEOUT, "name");

				// Log raw input for verification
				BaseTest.getLogger(SalesReturnBillingPage.class).info(CLASS_NAME + " - Raw text fetched: " + price);

				// Use regex to match numbers with optional commas and decimal part
				Pattern pattern = Pattern.compile("\\d{1,3}(,\\d{3})*(\\.\\d+)?");
				Matcher matcher = pattern.matcher(price);

				String amount = null;
				if (matcher.find()) {
					amount = matcher.group(); // e.g., "1,640.00"

					// Remove commas
					amount = amount.replace(",", "");

					// Remove trailing .00
					if (amount.endsWith(".00")) {
						amount = amount.replace(".00", "");
					}
				}

				BaseTest.getLogger(SalesReturnBillingPage.class)
						.info(CLASS_NAME + " - PurchaseInvoice price fetched successfully: " + amount);
				return amount;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice price fetching failed", e);
				return null;
			}
			
			
		}
	}
	
	
	public String fetchReturnWalletPriceInInformationPopup() {
	    try {
	        // Locate the popup text element
	        WebElement infoPopUp = DriverManager.getMobileDriver()
	            .findElement(By.xpath("//XCUIElementTypeTextView[contains(@name, 'An amount of')]"));

	        // Try fetching full text from value attribute instead of name
	        String price = getAttributeValue(infoPopUp, DriverManager.getMobileDriver(), TIMEOUT, "value");
	        if (price == null || price.trim().isEmpty()) {
	            // fallback if value is not available, try name
	            price = getAttributeValue(infoPopUp, DriverManager.getMobileDriver(), TIMEOUT, "name");
	        }

	        // Log raw input for verification
	        BaseTest.getLogger(SalesReturnBillingPage.class)
	            .info(CLASS_NAME + " - Raw text fetched: " + price);

	        // Use regex to match numbers with optional commas and decimal part
	        Pattern pattern = Pattern.compile("\\d+(?:,\\d{3})*(?:\\.\\d+)?");
	        Matcher matcher = pattern.matcher(price);

	        String amount = null;
	        if (matcher.find()) {
	            amount = matcher.group(); // e.g., "1586.00"

	            // Remove commas
	            amount = amount.replace(",", "");

	            // If you still want to remove .00 specifically:
	            if (amount.endsWith(".00")) {
	                amount = amount.replace(".00", "");
	            }
	        }

	        BaseTest.getLogger(SalesReturnBillingPage.class)
	            .info(CLASS_NAME + " - Wallet price fetched successfully: " + amount);

	        return amount;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + " - Wallet price fetching failed", e);
	        return null;
	    }
	}

	
	
	
	
	
	
	
	public String fetchExchangeLimitInExchangeAmountPopup(String platform) {
		if(platform.equalsIgnoreCase("android"))
		
		{

		    try {
		        String price = getAttributeValue(exchangeLimit, DriverManager.getMobileDriver(), TIMEOUT, "text");
		        
		        //remove everything except number
		        String amount = price.replaceAll("[^0-9.]", "");
		        // Remove "Invoice# " prefix if present
		       // String cleanedPrice = price.replace(".00", "").trim();
		        if (amount.endsWith(".00")) {
		            amount = amount.replace(".00", "");
		        }

		        BaseTest.getLogger(SalesReturnBillingPage.class).info(CLASS_NAME+"-"+"exchange limit price fetched successfully: " + amount);
		        return amount;
		    } catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"exchange limit price fetching failed", e);
		        return null;
		    }
			
			
		}
		else {
			 try {
			    	WebElement totalPrice=DriverManager.getMobileDriver().findElement(By.xpath("(//XCUIElementTypeStaticText[starts-with(@name, '₹ ')])[2]"));
					String price = totalPrice.getText();

			        //remove everything except number
			        String amount = price.replaceAll("[^0-9.]", "");
			        // Remove "Invoice# " prefix if present
			       // String cleanedPrice = price.replace(".00", "").trim();
			        if (amount.endsWith(".00")) {
			            amount = amount.replace(".00", "");
			        }

			        BaseTest.getLogger(SalesReturnBillingPage.class).info(CLASS_NAME+"-"+"exchange limit price fetched successfully: " + amount);
			        return amount;
			    } catch (Exception e) {
			        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"exchange limit price fetching failed", e);
			        return null;
			    }
		}
	}
	
	
	
	

	public void clickOnInformationPopupOkBTN() {
		try {
			clickCustom(informationPopupOkBtn, "InformationPopupOkBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "InformationPopupOkBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click InformationPopupOkBTN", e);
			throw e;
		}
	}
	
	
	public void clickOnInformationPopupYesBTN() {
		try {
			clickCustom(yesBtn, "InformationPopupOkBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "InformationPopupOkBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click InformationPopupOkBTN", e);
			throw e;
		}
	}

}
