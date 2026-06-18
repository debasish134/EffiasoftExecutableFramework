package mobilePages.Transaction.SalesReturns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ReturnCompletedPage extends WebDriverUtility {

	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement nextReturnBTN;
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvGrandTotal")private WebElement payableAmount;

	public void clickOnNextReturnIcon() {
		try {
			clickCustom(nextReturnBTN, "NextReturnBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ReturnCompletedPage.class).info(CLASS_NAME+"-"+"NextReturnBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click NextReturnBTN",e);
			throw e;
		}
	}

	
	
	public ReturnCompletedPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	
	
	public String fetchPayalbleAmnt(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
	    try {
	        String price = getAttributeValue(payableAmount, DriverManager.getMobileDriver(), TIMEOUT, "text");
	        
	        //remove everything except number
	        String amount = price.replaceAll("[^0-9.]", "");
	        // Remove "Invoice# " prefix if present
	       // String cleanedPrice = price.replace(".00", "").trim();
	        if (amount.endsWith(".00")) {
	            amount = amount.replace(".00", "");
	        }

	        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"PurchaseInvoice price fetched successfully: " + amount);
	        return amount;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice price fetching failed", e);
	        return null;
	    }
		}
		else
		{ try {
			
			WebElement payableAmount=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"Payable Amount\"]/following-sibling::XCUIElementTypeStaticText"));
	        String price = getAttributeValue(payableAmount, DriverManager.getMobileDriver(), TIMEOUT, "name");
	        
	        //remove everything except number
	        String amount = price.replaceAll("[^0-9.]", "");
	        // Remove "Invoice# " prefix if present
	       // String cleanedPrice = price.replace(".00", "").trim();
	        if (amount.endsWith(".00")) {
	            amount = amount.replace(".00", "");
	        }

	        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"PurchaseInvoice price fetched successfully: " + amount);
	        return amount;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice price fetching failed", e);
	        return null;
	    }
			
			
			
		}
	}
	
	
	
}
