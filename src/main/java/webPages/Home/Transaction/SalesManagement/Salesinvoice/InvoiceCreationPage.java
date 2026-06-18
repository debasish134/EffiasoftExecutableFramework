package webPages.Home.Transaction.SalesManagement.Salesinvoice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.HomePagee;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class InvoiceCreationPage extends WebDriverUtility {
	
	PropertyFileUtility putil = new PropertyFileUtility();

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	public InvoiceCreationPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	public void clickCustomerSelectionDropdown() {
		try {
			
			WebElement categoryDropdown = DriverManager.getWebDriver()
					.findElement(By.id("body_lookup_CustomerID_callbackFields_txt_TextField_B1Img"));
			clickCustom(categoryDropdown, "category dropdown", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCreationPage.class)
					.info(CLASS_NAME + "-" + "category dropdown clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click category dropdown", e);
			throw e;
		}
	}
	
	public void selectCustomerFromDropdownOption(String optionName) {

		try {
			WebElement data=DriverManager.getWebDriver().findElement(By.id("body_lookup_CustomerID_callbackFields_txt_TextField_I"));
			sendKeys(data, "unit option", optionName, TIMEOUT, DriverManager.getWebDriver());

			By productLocator = By.xpath("//p[text()='" + optionName + "']");// Default
			//By productLocator =By.id("ui-id-64");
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

	
	
}
