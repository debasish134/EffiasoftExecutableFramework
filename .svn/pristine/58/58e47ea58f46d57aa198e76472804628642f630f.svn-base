package webPages.Home.Master.ProductManagement.Products;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.HomePagee;

public class ProductCreationPage extends WebDriverUtility {
	PropertyFileUtility putil = new PropertyFileUtility();

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	// @FindBy(id =
	// "body_lookup_CategoryID_callbackFields_txt_TextField_B1Img")private
	// WebElement categoryDropdown;
	@FindBy(css = "#body_txt_ProductCode_I")
	private WebElement productCodeEle;
	@FindBy(css = "#body_txt_Product_I")
	private WebElement productNameEle;
	
	@FindBy(css = "#body_txt_DefaultPrice_I")
	private WebElement productPriceEle;
	
	@FindBy(css = "#body_btnSaveImg")
	private WebElement saveIcon;


	public ProductCreationPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickProductCategoryDropdown() {
		try {
			// threadSleep(putil.getPropertyFileData("timeout",
			// IpathConstant.propertyFIlepath));
			// frameByIndex(2);
			frameByName("ifrmContent");
			WebElement categoryDropdown = DriverManager.getWebDriver()
					.findElement(By.id("body_lookup_CategoryID_callbackFields_txt_TextField_B1Img"));
			clickCustom(categoryDropdown, "category dropdown", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "category dropdown clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click category dropdown", e);
			throw e;
		}
	}

	public void selectProductCategoryOption(String optionName) {

		try {
			WebElement data=DriverManager.getWebDriver().findElement(By.id("body_lookup_CategoryID_callbackFields_txt_TextField_I"));
			sendKeys(data, "unit option", optionName, TIMEOUT, DriverManager.getWebDriver());

			By productLocator = By.xpath("//p[text()='" + optionName + "']");// Default
			waitForElementVisibility(DriverManager.getWebDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getWebDriver());
			WebElement ele = DriverManager.getWebDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(HomePagee.class).info(CLASS_NAME + "-" + optionName + " clicked successfully");
			// defaultFrame();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click'" + optionName + "", e);
			throw e;

		}

	}

	public void enterDataIntoProductCodeField(String productCode) {

		sendKeys(productCodeEle, "ProductCode", productCode, TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "productCode value entered successful");

	}

	public void enterDataIntoProductNameField(String productName) {

		sendKeys(productNameEle, "ProductCode", productName, TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "productName value entered successful");

	}
	
	
	public void clickProductUnitDropdown(String optionName) {
		try {
			
			WebElement categoryDropdown = DriverManager.getWebDriver()
					.findElement(By.id("body_lookup_UnitCode_callbackFields_txt_TextField_B1Img"));
			
			clickCustom(categoryDropdown, "category dropdown", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "category dropdown clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click category dropdown", e);
			throw e;
		}
	}
	
	public void selectProductUnitOption(String optionName) {

		try {
			WebElement data=DriverManager.getWebDriver().findElement(By.id("body_lookup_UnitCode_callbackFields_txt_TextField_I"));
			sendKeys(data, "unit option", optionName, TIMEOUT, DriverManager.getWebDriver());

			
			By productLocator = By.xpath("//p[text()='" + optionName + "']");// Default
			waitForElementVisibility(DriverManager.getWebDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getWebDriver());
			WebElement ele = DriverManager.getWebDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(HomePagee.class).info(CLASS_NAME + "-" + optionName + " clicked successfully");
			// defaultFrame();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click'" + optionName + "", e);
			throw e;

		}

	}
	
	public void enterDataIntoProductPriceField(int productprice) {
		String pp = String.valueOf(productprice);

		sendKeys(productPriceEle, "ProductCode", pp, TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "productprice value entered successful");

	}
	
	
	public void clickOnSaveicon() {
		try {
			
			clickCustom(saveIcon, "save icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "save icon clicked successfully");
			defaultFrame();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click save icon", e);
			throw e;
		}
	}


}
