package mobilePages.Transaction.Expenses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ExpenseCompletedPage extends WebDriverUtility{
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();


	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNext")private WebElement nextExpenseHeader;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")private WebElement nextExpensesIcon;
	@AndroidFindBy(id= "cloud.effiasoft.justbillingstd:id/tvInvoiceNumber") private WebElement expenseNumber;
	
	// created by Harika (29-12-2025)
	@AndroidFindBy(xpath= "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTds\"]") private WebElement tds_Amount;
	
	
	// created by Harika (30-12-2025)
		@AndroidFindBy(xpath= "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTotal\"]") private WebElement modifiedAmount;
		

	public ExpenseCompletedPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	public void clickNextExpenseBTN() {
		try {
			clickCustom(nextExpensesIcon, "nextExpensesIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpenseCompletedPage.class).info(CLASS_NAME+"-"+"nextExpensesIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click nextExpensesIcon ",e.getMessage(),e);
			throw e;
		}
	}
	
	//created by Harika (24-12-2025)
	
	public String fetchExpenseNumber(String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
	        try {
	            String orderText = getAttributeValue(expenseNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
	            String cleanedOrder = orderText.replace("Voucher No# ", "").trim();
	            BaseTest.getLogger(ExpenseCompletedPage.class).info(CLASS_NAME + "-" + "Order number fetched successfully: " + cleanedOrder);
	            return cleanedOrder;
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Order number fetching failed", e);
	            throw e;
	        }
		}
		else {
			 try {
			        // Locate the element whose name starts with "Purchase#"
			        WebElement PurchaseElement =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'Order#')]"));

			        // Get the name attribute (e.g. "Order# PUR/B1/1/24")
			        String invoiceText = PurchaseElement.getText();

			        // Remove "Order# " prefix and return only Purchase ID
			      String cleanedInvoice = invoiceText.replaceAll("Order#\\s*", "").trim();


			        BaseTest.getLogger(InvoiceCompletedPage.class)
			            .info(CLASS_NAME + " - Order number fetched successfully: " + cleanedInvoice);

			        return cleanedInvoice;

			    } catch (Exception e) {
			        BaseTest.getErrorLogger().error(CLASS_NAME + " - Order number fetching failed", e);
			        return null;
			    }
			 }
		}
		
		//created by Harika (29-12-2025)
		
		public String fetchTDSAmount(String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
		        try {
		        //	String TDSValue = tds_Amount.getText();
		            String TDSValue = getAttributeValue(tds_Amount, DriverManager.getMobileDriver(), TIMEOUT, "text");
		           
		            //String cleanedOrder = TDSValue.replace("Voucher No# ", "").trim();
		            BaseTest.getLogger(ExpenseCompletedPage.class).info(CLASS_NAME + "-" + "TDS amount fetched successfully: ");
		           return TDSValue;
		           
		        } catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "TDS Amount fetching failed", e.getMessage());
		            return null;
		           
		        }
			}
			else {
				
				    }
			return null;
			}
		


//created by Harika (29-12-2025)

		public String fetchmodifiedamount(String platform) {
			if(platform.equalsIgnoreCase("android"))
			{
		        try {
		            String totalamount =modifiedAmount.getText();
		            //String cleanedOrder = TDSValue.replace("Voucher No# ", "").trim();
		            BaseTest.getLogger(ExpenseCompletedPage.class).info(CLASS_NAME + "-" + "TDS amount fetched successfully: ");
		           return totalamount;
		           
		        } catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "TDS Amount fetching failed", e.getMessage());
		            return null;
		           
		        }
			}
			else {
				
				    }
			return null;
			}
		}
	

