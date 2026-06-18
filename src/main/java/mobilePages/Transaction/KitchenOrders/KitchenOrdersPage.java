package mobilePages.Transaction.KitchenOrders;


import java.util.NoSuchElementException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class KitchenOrdersPage extends WebDriverUtility{
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	
	@FindBy(xpath = "//img[@src='../../../Images/baseline_arrow_drop_down_black_36pt_3x.png']")private WebElement kitchenDepartmentDropdown;
	@AndroidFindBy(xpath = "//android.widget.Image[@text='Departments-64px']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name=\"Departments\"]")
	private WebElement departmentIcon;
	
	@AndroidFindBy(id  = "cloud.effiasoft.justbillingstd:id/imgBack")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement backIcon;
	
	@AndroidFindBy(xpath = "(//android.view.View[contains(@resource-id, 'KT/B1')])[1]")
	private WebElement firstKOT;
	public KitchenOrdersPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public String getContext() {
		
	
	AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

	Set<String> contexts = androidDriver.getContextHandles();
	for (String ctx : contexts) {
	    BaseTest.getLogger(KitchenOrdersPage.class).info(CLASS_NAME+"-"+"Available context: " + ctx);  // look for WEBVIEW_*
	    if (ctx.toLowerCase().contains("webview")) {
            return ctx; // Return only WebView context
        }
	    return ctx;
	}
	return null; // No WebView context found
}
	
	
	public void firstKOT() {
		 
		// Wait for KOT container to be visible
		waitForElementVisibility(firstKOT, TIMEOUT, DriverManager.getMobileDriver());
 
	}
	
	 public void clickOnCompleteOrderQueueDropdown() {
		   try {
			clickCustom(kitchenDepartmentDropdown, "kitchenDepartmentDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(KitchenOrdersPage.class).info(CLASS_NAME+"-"+"successfully clicked kitchenDepartmentDropdown");
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click kitchenDepartmentDropdown",e);
			throw e;
		}
	   }
	 
	 public void clickOndepartmenticon() {
		   try {
			clickCustom(departmentIcon, "departmenticon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(KitchenOrdersPage.class).info(CLASS_NAME+"-"+"successfully clicked departmenticon");
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click departmenticon",e);
			throw e;
		}
	   }
	 
	 public void departmentValidationInKOT(String departmentName, String platform) {
		 if(platform.equalsIgnoreCase("android"))
		 {

			try {
				By productLocator = By.xpath("//android.widget.Button[@text='" + departmentName + "']");
				// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
				// timeout, DriverManager.getMobileDriver());
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				String departmentnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(departmentnametext, departmentName);
				BaseTest.getLogger(KitchenOrdersPage.class).info(CLASS_NAME + "-" + "department name validation successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to validate department '" + departmentName + "", e);
				throw e;

			}
		 }
		 else
		 {try {
				By productLocator = By.xpath("//XCUIElementTypeButton[@name='" + departmentName + "']");
				// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
				// timeout, DriverManager.getMobileDriver());
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				String departmentnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(departmentnametext, departmentName);
				BaseTest.getLogger(KitchenOrdersPage.class).info(CLASS_NAME + "-" + "department name validation successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to validate department '" + departmentName + "", e);
				throw e;

			}
			 
			 
		 }

		}
	 
	 public void clickOnKitchOrderBackIcon() {
			try {
				clickCustom(backIcon, "KitchOrder back icon", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"KitchOrder back icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click KitchOrder back icon",e.getMessage());
				throw e;
			}
		}
	 
	 public String kotListCustomerName(String customerName, String platform) {
		 if(platform.equalsIgnoreCase("android"))
		 {

			try {
				scrollToElementByText(customerName, DriverManager.getMobileDriver());
				By productLocator = By.xpath("//android.widget.TextView[@text='" + customerName + "']");
				// waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")),
				// timeout, DriverManager.getMobileDriver());
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				String departmentnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Customer name fetched successfully");
				return departmentnametext;
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch '" + customerName + "' from KOT", e);
				return null;
			}
		 }
		 else
		 {
			 try {
					scrollByText(customerName, DriverManager.getMobileDriver(),BaseTest.platform);
				   By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+customerName+"']");
					waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
							DriverManager.getMobileDriver());
					WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
					String departmentnametext= getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
					BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Customer name fetched successfully");
					return departmentnametext;
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch '" + customerName + "' from KOT", e);
					return null;
				} 
			 
		 }

		}
	 
	 
	 
	 
	 
	 public String fetchedUpdatedKOTWithStrikeOffProductQuantity(String customerName,String productInvoiceQuantity) {
		
		 try {
			
				scrollToElementByText(customerName, DriverManager.getMobileDriver());
				By productLocator = By.xpath("//android.widget.TextView[@text='" + customerName + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				String departmentnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Customer name fetched successfully");
				if(customerName.equalsIgnoreCase(departmentnametext)) {
					By productLocator1 = By.xpath("(//android.widget.TextView[@text='" + customerName + "']/following-sibling::android.widget.TextView[@text='"+productInvoiceQuantity+"'])[1]");
					waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator1), TIMEOUT,
							DriverManager.getMobileDriver());
					WebElement ele1 = DriverManager.getMobileDriver().findElement(productLocator1);
					String productquantity=getAttributeValue(ele1, DriverManager.getMobileDriver(), TIMEOUT, "text");
					return productquantity;
				}
				else {
		            BaseTest.getLogger(InvoiceBillingPage.class)
		                    .warn(CLASS_NAME + " - Customer name did not match.");
		            return null;
		        }
				
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch '" + customerName + "' from KOT", e);
				return null;
			}
	 }
		
	 
	 public String fetchedUpdatedKOTWithoutStrikeOffProductQuantity(String customerName,String productInvoiceQuantity) {
			
		 try {
			
				scrollToElementByText(customerName, DriverManager.getMobileDriver());
				By productLocator = By.xpath("//android.widget.TextView[@text='" + customerName + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				String departmentnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "Customer name fetched successfully");
				if(customerName.equalsIgnoreCase(departmentnametext)) {
					By productLocator1 = By.xpath("(//android.widget.TextView[@text='" + customerName + "']/following-sibling::android.widget.TextView[@text='"+productInvoiceQuantity+"'])[2]");
					waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator1), TIMEOUT,
							DriverManager.getMobileDriver());
					WebElement ele1 = DriverManager.getMobileDriver().findElement(productLocator1);
					String productquantity=getAttributeValue(ele1, DriverManager.getMobileDriver(), TIMEOUT, "text");
					return productquantity;
				}
				else {
		            BaseTest.getLogger(InvoiceBillingPage.class)
		                    .warn(CLASS_NAME + " - Customer name did not match.");
		            return null;
		        }
				
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to fetch '" + customerName + "' from KOT", e);
				return null;
			}
	 }
	 
	 
	 public void verifyKOTIsAbsent(String productName) {
			if (productName == null || productName.trim().isEmpty()) {
				BaseTest.getErrorLogger().error("Invalid product name: " + productName);
				return;
			}
	 
			try {
				BaseTest.getLogger(KitchenOrdersPage.class).info("Verifying KOT absence for product: " + productName);
	 
				boolean isFound = scrollToElementByText(productName);
				if (isFound) {
					BaseTest.getErrorLogger().error("❌ KOT unexpectedly found for product: " + productName);
					throw new AssertionError("KOT should not be present for product: " + productName);
				} else {
					BaseTest.getLogger(KitchenOrdersPage.class).info("✅ KOT correctly absent for product: " + productName);
				}
			} catch (Exception e) {
				BaseTest.getErrorLogger()
						.error("Error verifying KOT absence for product: " + productName + ". Error: " + e.getMessage());
				throw e;
			}
		}
	 
	 
		public void verifyKOTIsPresent(String productName) {
			if (productName == null || productName.trim().isEmpty()) {
				BaseTest.getErrorLogger().error("Invalid product name: " + productName);
				return;
			}
	 
			try {
				BaseTest.getLogger(KitchenOrdersPage.class).info("Verifying KOT presence for product: " + productName);
	 
				boolean isFound = scrollToElementByText(productName);
				if (!isFound) {
					throw new NoSuchElementException("Element with text '" + productName + "' not found in KOT list.");
				}
	 
				By ele = By.xpath("//android.widget.TextView[@text='" + productName + "']");
				WebElement elef = DriverManager.getMobileDriver().findElement(ele);
				waitForElementVisibility(elef, TIMEOUT, DriverManager.getMobileDriver());
	 
				BaseTest.getLogger(KitchenOrdersPage.class).info("✅ KOT found for product: " + productName);
			} catch (Exception e) {
				BaseTest.getErrorLogger()
						.error("❌ KOT not found for product: " + productName + ". Error: " + e.getMessage());
				throw e;
			}
		}
		
		public boolean scrollToElementByText(String text) {
			try {
				WebElement element = DriverManager.getMobileDriver()
						.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))"
								+ ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"));
				return element != null;
			} catch (NoSuchElementException e) {
				return false;
			}
		}
	
	

}

