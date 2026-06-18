package mobilePages.Transaction.SalesReturns;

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

public class SalesReturnsListPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")private WebElement searchIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIcon;
	@AndroidFindBy(accessibility = "Filter")private WebElement filterIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
	private WebElement addIcon;
	
	
	public SalesReturnsListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnSalesReturnsBackIcon() {
		try {
			clickCustom(backIcon, "Invoice back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SalesReturnsListPage.class).info(CLASS_NAME+"-"+"Invoice back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Invoice back icon",e.getMessage(),e);
			throw e;
		}
	}
	
	public void clickOnSalesReturnsAddIcon() {
		try {
			clickCustom(addIcon, "SalesReturn add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SalesReturnsListPage.class).info(CLASS_NAME+"-"+"SalesReturn add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click SalesReturn add icon",e.getMessage(),e);
			throw e;
		}
	}


}
