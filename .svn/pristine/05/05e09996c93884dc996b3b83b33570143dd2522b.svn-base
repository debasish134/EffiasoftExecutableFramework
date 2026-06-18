package mobilePages.Master.Suppliers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Units.UnitsListPage;
import mobilePages.Transaction.Purchases.PurchaseListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
 
public class SupplierProductsPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
 
 
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
    private WebElement searchIcon;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
    private WebElement searchField;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")
    private WebElement sortIcon;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_product")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
    private WebElement addProduct;
    
    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Navigate up\")")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")    
    private WebElement backButton;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Supplier Products\"]")
    private WebElement supplierPageText;
    @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/txt_products")private WebElement productDropdownHeader;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_products")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeApplication[@name=\"JustBilling\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeButton")
    private WebElement productDropdown;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
    private WebElement productSearch;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
    private WebElement productSelect;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_mapping_save")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"SAVE\"]")
    private WebElement saveButton;
    @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/chk_default")private WebElement productDefaultButton;
 
    public SupplierProductsPage() {
        PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
    }
 
    String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
 
    public void clickOnSearchIcon() throws Exception {
        try {
            clickCustom(searchIcon, "Search icon", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Supplier search icon clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Supplier search icon", e.getMessage());
            throw e;
        }
    }
 
    public void clickOnSortIcon() throws Exception {
        try {
            clickCustom(sortIcon, "Sort icon", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Supplier sort icon clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Supplier sort icon", e.getMessage());
            throw e;
        }
    }
 
    public void clickOnAddProducts() throws Exception {
        try {
            clickCustom(addProduct, "Add Product button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Supplier add product button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Supplier add product button", e.getMessage());
            throw e;
        }
    }
    
    public void productHeaderValidation()
	{
			try {
				String productheadertext=getAttributeValue(productDropdownHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
				Assert.assertEquals(productheadertext, "Product");
				BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME+"-"+"Product Header validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed validate Product Header validation",e);
				throw e;
			}		
	}
	
 
    public void clickOnproductDropdown() throws Exception {
        try {
            clickCustom(productDropdown, "Product Dropdown", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Product Dropdown clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Product Dropdown", e.getMessage());
            throw e;
        }
    }
 
    public void clickOnproductSearch() throws Exception {
        try {
            clickCustom(productSearch, "Product Search field", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Product search field clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Product search field", e.getMessage());
            throw e;
        }
    }
 
    public void enterProductName(String productName) throws Exception {
        try {
            sendKeys(productSearch, "search field", productName, TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Product name '" + productName + "' entered in search field successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product name '" + productName + "' in the search field", e.getMessage());
            throw e;
        }
    }
    
    public void searchProductName(String productName) throws Exception {
        try {
            sendKeys(searchField, "search field", productName, TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Product name '" + productName + "' entered in search field successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product name '" + productName + "' in the search field", e.getMessage());
            throw e;
        }
    }
 
    public void clickOnproductSelect() throws Exception {
        try {
            clickCustom(productSelect, "Product Select", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Product selected successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to select product", e.getMessage());
            throw e;
        }
    }
    
    public void clickOnproductDefaultButton() {
		try {
			clickCustom(productDefaultButton, "product default button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME+"-"+"product default button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click product default button",e);
			throw e;
		}
	}
	
    

	public void clickOnSearchedproduct(String productname, String PlatformType) {
		if(PlatformType.equalsIgnoreCase("android"))
		{
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='"+ productname +"']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME+"-"+"searched invoice"+productname+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched invoice '" + productname + "'", e);
			throw e;
		}
		}
		
		else {
			try {
				By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ productname +"']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
				clickCustom(ele, "searched product", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(PurchaseListPage.class).info(CLASS_NAME+"-"+"searched invoice"+productname+"clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched invoice '" + productname + "'", e);
				throw e;
			}
			
		}
	}
	
    
 
    public void clickOnSaveButton() throws Exception {
        try {
            clickCustom(saveButton, "Save Button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Mapped product saved successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to save mapped product", e.getMessage());
            throw e;
        }
    }
 
    public void clickOnBackButton() throws Exception {
        try {
            clickCustom(backButton, "Back Button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "Back button clicked successfully");
        } catch (Exception e) {
        	try {
				DriverManager.getMobileDriver().navigate().back();
				BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");
 
			}catch (Exception ex) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
				throw ex;
			}
        }
    }
    
    public void selectProductName(String productname, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {
				// scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
				// scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));

				By productLocator = By.xpath("//android.widget.TextView[@text='" + productname + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				// clickCustom(ele, "payment mode selected", timeout,DriverManager.getMobileDriver());
				String productnametext = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(productnametext, productname);
				BaseTest.getLogger(SupplierProductsPage.class).info(CLASS_NAME + "-" + "product name" + productname + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on product name '" + productname + "'", e);
				throw e;
			}
		}

		else {

		}
	}
		
   
	/*
	 * public void productAddingToSupplier(String ProductName)throws Exception {
	 * clickOnAddProducts(); productHeaderValidation(); clickOnproductDropdown();
	 * enterProductName(ProductName); clickOnproductSelect(); clickOnSaveButton(); }
	 */
}
