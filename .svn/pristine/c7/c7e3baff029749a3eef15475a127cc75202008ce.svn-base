package mobilePages.Master.PriceCatalog;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class PriceCatalogCreationPage extends WebDriverUtility{

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_price_list")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement priceCatalogHeader;
	
	@AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\" and @text=\"Standard Sales Price\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement priceCatalogDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement priceCatalogSearchBar;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	private WebElement priceCatalogSearchedValue;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Unit Price']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement unitPriceHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/et_product_price\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField")
	private WebElement unitPriceTextField;
	
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txtViewProductPrice'])[1]")
	private WebElement unitPriceInPreview;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Maximum Retail Price']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement mrpHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/et_max_retail_price\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField")
	private WebElement mrpTextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Minimum Selling Price']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement mspHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/et_min_selling_price\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField")
	private WebElement mspTextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Tax Group\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement taxGroupHeader;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc=\"Price Catalog\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement taxGroupDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement taxGroupSearchBar;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"]")
	private WebElement taxGroupSearchedValue;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Discount Name\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement discountNameHeader;
	
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"])[3]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement discountNameDropdown;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/search_box\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement discountNameSearchBar;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"]")
	private WebElement discountNameSearchedValue;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_fixed_price")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Check Allow Fractional Checkbox\"]")
	private WebElement fixedPriceCheckbox;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_inventory_save")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SAVE' and @label='SAVE']")
	private WebElement saveIcon;
	
	
	public PriceCatalogCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void enterProductPriceIntoProductPriceTextField(int unitprice) {
		try {
			String up = String.valueOf(unitprice);
			// clickCustom(unitpricetextfield, "unitpricetextfield", timeout, DriverManager.getMobileDriver());
			unitPriceTextField.clear();
			// clickCustom(unitpricetextfield, "unitpricetextfield", timeout, DriverManager.getMobileDriver());
			sendKeys(unitPriceTextField, "unitprice field", up, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "unit price entered into  unit price text field");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter product code into text field", e);
			throw e;
		}
	}

	public void clickonSaveIcon() {
		try {
			clickCustom(saveIcon, "Save Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PriceCatalogCreationPage.class)
					.info(CLASS_NAME + "-" + "save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click save icon ", e);
			throw e;
		}
	}
	
	public String fetchUnitPriceInPreview() {
	    try {
	        String price = getAttributeValue(unitPriceInPreview, DriverManager.getMobileDriver(), TIMEOUT, "text");

	        // Remove everything except numbers and decimal point
	        String cleaned = price.replaceAll("[^0-9.]", "");

	        // Remove trailing ".00" if present
	        cleaned = cleaned.replaceAll("\\.00$", "");

	        BaseTest.getLogger(PriceCatalogCreationPage.class)
	                .info(CLASS_NAME + "-" + "unit price fetched successfully: " + cleaned);

	        return cleaned;

	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "unit price fetching failed", e);
	        return null;
	    }
	}

}
