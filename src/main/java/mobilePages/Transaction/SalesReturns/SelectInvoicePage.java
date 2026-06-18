package mobilePages.Transaction.SalesReturns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Orders.OrdersListPage;
import mobilePages.Transaction.Production.ProductionPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class SelectInvoicePage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsDarkSearch\"]")
	private WebElement searchIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Search by Invoice No./Customer Name\"]")
	private WebElement searchBar;
	
	
	@AndroidFindBy(xpath = "(//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/txt_header_number'])[1]")
	private WebElement recentCreateInvoice;
	public SelectInvoicePage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	
String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	
	
	
	
/*public void clickOnSearchIcon() {
	try {
		clickCustom(searchIocn, "searchIcon", timeout, DriverManager.getMobileDriver());
		BaseTest.getLogger(SelectInvoicePage.class).info("searchIcon clicked successfully");
	} catch (StaleElementReferenceException stale) {
		// Re-locate and retry
		WebElement freshSearchIcon = DriverManager.getMobileDriver().findElement(By.id("cloud.effiasoft.justbillingstd:id/action_search"));
		clickCustom(freshSearchIcon, "searchIcon", timeout, DriverManager.getMobileDriver());
		BaseTest.getLogger(SelectInvoicePage.class).info("searchIcon clicked successfully on retry");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error("failed to click searchIcon ", e);
	}
}*/

public void clickOnSearchIcon(String platform) {
	if(platform.equalsIgnoreCase("android"))
	{
    By searchIconLocator = By.id("cloud.effiasoft.justbillingstd:id/action_search");
    WebDriverWait wait = new WebDriverWait(DriverManager.getMobileDriver(), Duration.ofSeconds(10));

    try {

        WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(searchIconLocator));
        searchIcon.click();
    } catch (StaleElementReferenceException e) {
        // Retry once in case the element became stale
        WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(searchIconLocator));
        searchIcon.click();
    }
	}
	else {
		
		try {
			waitForElementVisibility(searchIcon, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(searchIcon, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductionPage.class).info(CLASS_NAME + "-" + "searchIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click searchIcon: " + e.getMessage());
			throw e;
		}
		
		
	}
}
	


	public void enterDataIntoSearchbarField(String InvoiceNo) {
		try {
			sendKeys(searchBar, "searchBar", InvoiceNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SelectInvoicePage.class).info(CLASS_NAME+"-"+"Invoice No value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Invoice No ",e);
			throw e;
		}
	}
	
	public void clickOnSearchedInvoice(String Invoice, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			By customerLocator = By.xpath("//android.widget.TextView[@text='" + Invoice + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
			clickCustom(ele, "searched Invoice", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SelectInvoicePage.class).info(CLASS_NAME+"-"+"searched Invoice "+Invoice+"clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched Invoice '" + Invoice + "'", e);
			throw e;
		}
		}
		else {

			try {
				By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + Invoice + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), TIMEOUT, DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
				clickCustom(ele, "searched Invoice", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(SelectInvoicePage.class).info(CLASS_NAME+"-"+"searched Invoice "+Invoice+"clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to click on searched Invoice '" + Invoice + "'", e);
				throw e;
			}
		}
	}
		
		
		public void clickOnRecentCreatedInvoice() {
			try {
				clickCustom(recentCreateInvoice, "recentCreateInvoice", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(OrdersListPage.class).info(CLASS_NAME+"-"+"recentCreateInvoice clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click recentCreateInvoice",e);
				throw e;
			}
		}
		
		
	

}
