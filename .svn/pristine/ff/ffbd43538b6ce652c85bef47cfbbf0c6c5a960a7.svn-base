package mobilePages.ProductLibrary;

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

public class ProductLibraryWelcomePage extends WebDriverUtility {
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/searchEditText")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Find products (enter at least 3 characters)']")
	private WebElement searchBar;
	
	public ProductLibraryWelcomePage() {
		
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
		
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	public void searchproduct(String productname) {
		try {
			waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getMobileDriver());
			searchBar.sendKeys(productname);
			BaseTest.getLogger(ProductLibraryWelcomePage.class).info("products related to searched content"+productname+"displaying succesfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("failed to fetch the products",e);
			throw e;
		}
		
		
	}


}
