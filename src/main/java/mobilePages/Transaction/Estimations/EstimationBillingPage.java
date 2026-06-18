package mobilePages.Transaction.Estimations;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Orders.OrdersBillingPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class EstimationBillingPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgBack")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSearch")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsDarkSearch\"]")
	private WebElement searchIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Search product by name/code\"]")
	private WebElement searchBar;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_proceed_to_cart")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement checkoutBTN;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/rl_checkout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement checkOutBtnInModifyScreen;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_customer_search")private WebElement customerSearchBar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_total_amount")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Checkout']/preceding-sibling::XCUIElementTypeStaticText[contains(@name,'₹')]")
	private WebElement salesEstimationTotalPrice;
	
	@AndroidFindBy(xpath = "//android.widget.CheckBox[@resource-id=\"cloud.effiasoft.justbillingstd:id/chk_home_delivery\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"]")
    private WebElement homeDelivery;
	
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
    private WebElement addNewCustomer;


	public EstimationBillingPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	/*public void clickOnEstimationSearchIcon() {
		try {
			clickCustom(searchIocn, "searchIocn", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(EstimationBillingPage.class).info(className+"-"+"searchIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click searchIocn",e.getMessage());
		}
	}	
	
	public void enterDataProductSearchiconField(String productName) {
		try {
			sendKeys(searchbar, "searchbar", productName, timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(EstimationBillingPage.class).info(className+"-"+"productName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to enter productName ",e.getMessage());
		}
	}*/
	
	public void clickOnHomeDelivery() throws Exception {
        try {
            if (!homeDelivery.isSelected()) {
                clickCustom(homeDelivery, "Home Delivery checkbox", TIMEOUT, DriverManager.getMobileDriver());
                BaseTest.getLogger(EstimationBillingPage.class).info(CLASS_NAME + "-" + "Home Delivery checkbox clicked successfully");
            }
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Home Delivery checkbox", e.getMessage());
            throw e;
        }
    }
	
	public void clickOnEstimationSearchIcon() {
	    try {
	        clickCustom(searchIocn, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME + "-" +"searchIcon clicked successfully");
	        // Wait for the search bar to be visible after the click
	      //  waitForElementVisibility(searchbar, timeout, DriverManager.getMobileDriver());
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + "-" +"Failed to click searchIcon: " + e.getMessage(),e);
	        throw e;
	    }
	}
	public void enterDataProductSearchiconField(String productName) {
	    try {
	        
	        sendKeys(searchBar, "searchbar", productName, TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"productName value entered successfully");
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to enter productName: " + e);
	        throw e;
	    }
	}
	
	
public void addProductIntoCart(String productName) {
		
		try {
			
		//	scrollByText(productName, DriverManager.getMobileDriver(), BaseTest.platform);
			By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ productName +"']");
			//waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")), timeout, DriverManager.getMobileDriver());
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"product added into cart successfully");
		} catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to add product '" + productName + "' to cart", e);
	        throw e;
		}
		
		
		
	}
	
	
	public String fetchSalesEstimationPrice() {
	    try {
	    	
	    	
	        String price =salesEstimationTotalPrice.getText();
	        System.out.println("Value of price is" +price);
	        
	        //remove everything except number
	        String amount = price.replaceAll("[^0-9.]", "");
	       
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
	
	
	
	public void clickOnProductCheckoutIcon() {
		try {
			clickCustom(checkoutBTN, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(EstimationBillingPage.class).info(CLASS_NAME+"-"+"checkoutBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click checkoutBTN icon",e.getMessage(),e);
			throw e;
		}
	}	
	
	
	public void clickOnEstimationCheckoutIconInModifyScreen() {
		try {
			clickCustom(checkOutBtnInModifyScreen, "CheckoutIcon ", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(EstimationBillingPage.class).info(CLASS_NAME+"-"+"CheckoutIcon  clicked successfully in modifyy screen");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click CheckoutIcon  in modifyy screen",e.getMessage(),e);
			throw e;
		}
	}	
	
	
	public void enterDataIntocustomerSearchBarField(String customerFirstName) {
		try {
			sendKeys(customerSearchBar, "customerSearchBar", customerFirstName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(EstimationBillingPage.class).info(CLASS_NAME+"-"+"customerSearchBar value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter customerSearchBar ",e.getMessage(),e);
			throw e;
		}
	}
	
	public void clickOnSearchedCustomer(String customerName) {
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + customerName + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(EstimationBillingPage.class).info(CLASS_NAME+"-"+"searched customer"+customerName+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched customer '" + customerName + "'", e);
			throw e;
		}
		
		
	}
	
	public void clickOnEstimationBackIcon() {
		try {
			clickCustom(backIocn, "Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Invoice back icon",e.getMessage(),e);
			throw e;
		}
	}
	
	
	public void clickOnAddNewCustomerBtn() {
		try {
			clickCustom(addNewCustomer, "add New Customer", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(OrdersBillingPage.class).info(CLASS_NAME+"-"+"add New Customer clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click add New   Customer",e.getMessage(),e);
			throw e;
		}
	}
	



}
