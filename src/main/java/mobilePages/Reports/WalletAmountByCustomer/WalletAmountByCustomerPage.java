package mobilePages.Reports.WalletAmountByCustomer;


import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class WalletAmountByCustomerPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath  = "//android.widget.TextView[@text='Olen']/parent::android.widget.LinearLayout/parent::android.widget.LinearLayout//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_field4']")
	private WebElement availableWalletAmount;
	
	
	@AndroidFindBy(accessibility = "Navigate up")private WebElement backIcon;

	
	public WalletAmountByCustomerPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	/*public String fetchAvailableAmountFromReportScreen() {
	    try {
	        String price = getAttributeValue(AvailableWalletAmount, DriverManager.getMobileDriver(), timeout, "text");
	        
	        //remove everything except number
	        String amount = price.replaceAll("[^0-9.]", "");
	        // Remove "Invoice# " prefix if present
	       // String cleanedPrice = price.replace(".00", "").trim();
	        if (amount.endsWith(".00")) {
	            amount = amount.replace(".00", "");
	        }

	        BaseTest.getLogger(WalletAmountByCustomerPage.class).info(className+"-"+"availableWalletAmnt price fetched successfully: " + amount);
	        return amount;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(className+"-"+"availableWalletAmnt fetching failed", e);
	        return null;
	    }
	}*/
	public WebElement scrollToElementByTxt(String visibleText, AppiumDriver driver) {
	    try {
	        BaseTest.getLogger(WalletAmountByCustomerPage.class).info(CLASS_NAME + "Scrolling to element with text: " + visibleText);

	        String uiSelector = "new UiScrollable(new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/rcv_report_data_list\"))" +
	                            ".scrollIntoView(new UiSelector().textContains(\"" + visibleText + "\"))";

	        WebElement element = driver.findElement(AppiumBy.androidUIAutomator(uiSelector));
	        BaseTest.getLogger(WalletAmountByCustomerPage.class).info(CLASS_NAME + "Element found: " + visibleText);
	        return element;

	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + "Failed to scroll to element with text: " + visibleText, e);
	        return null;
	    }
	}

	
	public String fetchAvailableAmountFromReportScreen(String customername) {
		try {
			scrollToElementByTxt(customername, DriverManager.getMobileDriver());
			By productlocator = By.xpath("//android.widget.TextView[@text='"+customername+"']/parent::android.widget.LinearLayout/parent::android.widget.LinearLayout//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_field4']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productlocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productlocator);
			
			String price = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
 
			// Log raw input for verification
			BaseTest.getLogger(WalletAmountByCustomerPage.class).info(CLASS_NAME + " - Raw text fetched: " + price);
 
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
 
			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(CLASS_NAME + " - PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice price fetching failed", e);
			return null;
		}
	}
	
	public void clickOnBackIcon() {
		try {
			clickCustom(backIcon, " back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(WalletAmountByCustomerPage.class).info(CLASS_NAME+"-"+" back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  back icon",e.getMessage(),e);
			throw e;
		}
	}
	
	////android.widget.TextView[@text='Olen']/parent::android.widget.LinearLayout/parent::android.widget.LinearLayout//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_field4']

}
