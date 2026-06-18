package mobilePages.Transaction.Estimations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.github.javafaker.Faker;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class EstimationCompletedPage extends WebDriverUtility{
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNumber")private WebElement estimationNumber;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNext")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement nextEstimationIcon;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_area\"]")
	
	//@iOSXCUITFindBy(xpath="")
    private WebElement area;
	
	
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_address\"]")
    private WebElement deliveryAddress;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvCustomerAddress")
    private WebElement addressTxt;
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/singleBtnClick\"]")
    
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsEditDark\"]")
    private WebElement orderBtn;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rlNextOrder")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
    private WebElement nextOrderBtn;
    
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvInvoiceNumber")
    private WebElement orderNumber;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rl_checkout")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
    private WebElement proceedBtn;
	
	public EstimationCompletedPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	
	
	public String fetchEstimationNumber() {
	    try {
	        // Locate the element whose name starts with "Purchase#"
	        WebElement Estimationtext =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'EST')]"));

	        // Get the name attribute (e.g. "Purchase# PUR/B1/1/24")
	        String invoiceText = Estimationtext.getText();

	        // Remove "Purchase# " prefix and return only Purchase ID
	      //String cleanedInvoice = invoiceText.replaceAll("Purchase#\\s*", "").trim();


	        BaseTest.getLogger(InvoiceCompletedPage.class)
	            .info(CLASS_NAME + " - Purchase number fetched successfully: " + invoiceText);

	        return invoiceText;

	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed", e);
	        return null;
	    }
	}
	
	
	
	public void clickNextEstimationBTN() {
		try {
			clickCustom(nextEstimationIcon, "nextEstimationIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME+"-"+"nextEstimationIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click nextEstimationIcon ",e.getMessage(),e);
			throw e;
		}
	}
	
	
    public void clickOnOrderBTN() throws Exception {
        try {
            waitForElementVisibility(orderBtn, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(orderBtn, "Order button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME + "-" + "Order button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Order button", e.getMessage());
            throw e;
        }
    }
 
    public void enterArea() throws Exception {
        try {
            Faker faker = new Faker();
            String areaName = faker.address().streetAddress();
            sendKeys(area, "Area field", areaName, TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME + "-" + "Area '" + areaName + "' entered successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to enter area", e.getMessage());
            throw e;
        }
    }
 
 
    public String fetchArea(String platform) throws Exception {
    	if(platform.equalsIgnoreCase("android"))
    	{
    	
        try {
            waitForElementVisibility(area, TIMEOUT, DriverManager.getMobileDriver());
            String extractedAreaText = getAttributeValue(area, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME + "-" + "Area fetched successfully: " + extractedAreaText);
            return extractedAreaText;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch area", e.getMessage());
            throw e;
        }
    	}
        
        else {
       	 try {
       		 
       		 WebElement add=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeTextView[contains(@value, ',')]"));
                waitForElementVisibility(add, TIMEOUT, DriverManager.getMobileDriver());
                String addText = getAttributeValue(add, DriverManager.getMobileDriver(), TIMEOUT, "value");
                BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Address fetched successfully: " + addText);
                return addText;
            } catch (Exception e) {
                BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Address fetching failed", e);
                throw e;
            }
       	}

    }
 
    
    
    
    public String fetchAddress(String platform) throws Exception {
    	if(platform.equalsIgnoreCase("android"))
    	{

        try {
            waitForElementVisibility(deliveryAddress, TIMEOUT, DriverManager.getMobileDriver());
            String extractedDeliveryAddress = getAttributeValue(deliveryAddress, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME + "-" + "Delivery address fetched successfully: " + extractedDeliveryAddress);
            return extractedDeliveryAddress;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch delivery address", e.getMessage());
            throw e;
        }
    	}
        
        else {
       	 try {
       		 
       		 WebElement add=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeTextView[contains(@value, ',')]"));
                waitForElementVisibility(add, TIMEOUT, DriverManager.getMobileDriver());
                String addText = getAttributeValue(add, DriverManager.getMobileDriver(), TIMEOUT, "value");
                BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Address fetched successfully: " + addText);
                return addText;
            } catch (Exception e) {
                BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Address fetching failed", e);
                throw e;
            }
       	}

    }
    
    
    
    
    
    public void clickOnProceedButton() throws Exception {
        try {
            waitForElementVisibility(proceedBtn, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(proceedBtn, "Proceed button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME + "-" + "Proceed button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Proceed button", e.getMessage());
            throw e;
        }
    }
 
    public String fetchAddressInSummary(String platform) throws Exception {
    	if(platform.equalsIgnoreCase("android"))
    	{
    	
    	
        try {
            waitForElementVisibility(addressTxt, TIMEOUT, DriverManager.getMobileDriver());
            String addText = getAttributeValue(addressTxt, DriverManager.getMobileDriver(), TIMEOUT, "text");
            BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME + "-" + "Address in summary fetched successfully: " + addText);
            return addText;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch address in summary", e.getMessage());
            throw e;
        }
    	}
        
        else {
          	 try {
          		 
          		 WebElement add=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeTextView[contains(@value, ',')]"));
                   waitForElementVisibility(add, TIMEOUT, DriverManager.getMobileDriver());
                   String addText = getAttributeValue(add, DriverManager.getMobileDriver(), TIMEOUT, "value");
                   BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Address fetched successfully: " + addText);
                   return addText;
               } catch (Exception e) {
                   BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Address fetching failed", e);
                   throw e;
               }
          	}
    }
 
    
    public String fetchOrderNumber(String platform) {
    	if(platform.equalsIgnoreCase("android"))
    	{
            try {
                String orderText = getAttributeValue(orderNumber, DriverManager.getMobileDriver(), TIMEOUT, "text");
                String cleanedOrder = orderText.replace("Order# ", "").trim();
                BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" + "Order number fetched successfully: " + cleanedOrder);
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
    
    
 
    public void clickOnNextOrder() throws Exception {
        try {
            waitForElementVisibility(nextOrderBtn, TIMEOUT, DriverManager.getMobileDriver());
            clickCustom(nextOrderBtn, "Next Order button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(EstimationCompletedPage.class).info(CLASS_NAME + "-" + "Next Order button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Next Order button", e.getMessage());
            throw e;
        }
    }
 

}
