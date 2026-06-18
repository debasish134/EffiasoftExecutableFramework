package mobilePages.Master.PriceCatalog;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class PriceCatalogListPage extends WebDriverUtility  {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	
//	@AndroidFindBy(accessibility = "Search")private WebElement searchIocn;
	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/action_search\")")private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	private WebElement searchBar;
	@AndroidFindBy(accessibility = "Navigate up")private WebElement backIcon;
	public PriceCatalogListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	/*
	 * public void clickOnPriceCatalogSearchIcon(String ProductName) { try {
	 * 
	 * scrollToElementByText(ProductName, DriverManager.getMobileDriver());
	 * clickCustom(searchIocn, "price catalog search icon", timeout,
	 * DriverManager.getMobileDriver());
	 * BaseTest.getLogger(PriceCatalogListPage.class).info(className+
	 * "-"+"price catalog search icon clicked successfully"); } catch (Exception e)
	 * { BaseTest.getErrorLogger().error(className+
	 * "-"+"failed to click price catalog search icon",e); throw e; } }
	 */
	
	public void clickOnPriceCatalogSearchIcon() {
	    try {
	        // Ensure element is found and visible
	        WebElement searchIcon = searchIocn; // or use another locator method
	        if (searchIcon != null && searchIcon.isDisplayed()) {
	            searchIcon.click();
	            BaseTest.getLogger(PriceCatalogListPage.class).info(CLASS_NAME + " - price catalog search icon clicked successfully");
	        } else {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - price catalog search icon is not visible or is null");
	            // Handle the case where the element is not visible
	        }
	        // Scroll to the product after clicking
	        //scrollToElementByText(ProductName, DriverManager.getMobileDriver());
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click price catalog search icon", e);
	        throw e;
	    }
	}


	
	
	
	public void enterDataIntoPriceCatalogtSearchField(String priceCatalogName) {
		try {
			clearCustom(searchBar, "price catalog search bar", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(searchBar, "price catalog search bar", priceCatalogName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PriceCatalogListPage.class).info(CLASS_NAME+"-"+"price catalog value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed to enter unitName",e);
			throw e;
		}
	}
	
	public void clickOnPriceCatalogBackIcon() {
		try {
			clickCustom(backIcon, "price catalog back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PriceCatalogListPage.class).info(CLASS_NAME+"-"+"price catalog back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click price catalog back icon",e);
			throw e;
		}
	}
	
	public void selectPriceCatalog(String PriceCatalog, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + PriceCatalog + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
			String PriceCatalogtext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(PriceCatalogtext, PriceCatalog);
			BaseTest.getLogger(ProductBrandListPage.class).info(CLASS_NAME + "-" + "payment mode" + PriceCatalog + "clicked successfully");
			} 
		catch (Exception e) {BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on price catalog'" + PriceCatalog + "'",e);	
		throw e;
		}
	}	
		else {
			
		}
	}
	
	public void selectTheSearchedProduct(String productName, String platform) {
		if (platform.equalsIgnoreCase("android")) {

			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				By categoryLocator = By.xpath("//android.widget.TextView[@text='" + productName + "']");

				List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

				if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
					clickCustom(elements.get(0), "searchedTable", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(CustomerCreationPage.class)
							.info(CLASS_NAME + " - table '" + productName + "' is displayed as expected.");
				} else {
					Assert.fail("Table '" + productName + "' not found after creation!");
				}
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " -  failed: " + productName, e);
				throw e;
			}

		} else {

		}
	}
}
