package mobilePages.ProductLibrary;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductLibrarySearchresultPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/addBtn")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Add']")	
	private List<WebElement> addBtnElements;
	String AddButtontext="Add";

	
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/reviewProductBtn")
	@iOSXCUITFindBy(iOSNsPredicate = "name CONTAINS 'Review Products' AND label CONTAINS 'Review Products' AND value CONTAINS 'Review Products'")
	private WebElement reviewProducts;
	String ReviewButtonText="Review Products";
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Complete Setup']")
	private WebElement completeSetuText;
	
	
	public ProductLibrarySearchresultPage() {

		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);

	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	public void clickOnReviewProductBtn() {
		scrollByText(ReviewButtonText, DriverManager.getMobileDriver(), BaseTest.platform);
		clickCustom(reviewProducts, "ReviewproductsBtn", TIMEOUT, DriverManager.getMobileDriver());
	}      
	
public void clickOnCompleteSetup() {
		
		waitForElementVisibility(completeSetuText, TIMEOUT, DriverManager.getMobileDriver());
		WebElement completeSetup= DriverManager.getMobileDriver().findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeButton' AND name == 'forward white'"));
		completeSetup.click();
		//clickCustom(completeSetuparrow, "ReviewproductsBtn", timeout, DriverManager.getMobileDriver());
	}	



public void clickOnGoToDashboard() {
	 
	//waitForElementVisibility(YourInventoryHasBeenSetupSuccessfully, timeout, DriverManager.getMobileDriver());
	WebElement completeSetup= DriverManager.getMobileDriver().findElement(AppiumBy.iOSNsPredicateString("type == 'XCUIElementTypeStaticText' AND name == 'Go To Dashboard'"));
	completeSetup.click();
	//clickCustom(goToDshboard, "ReviewproductsBtn", timeout, DriverManager.getMobileDriver());
}
	
	public int getAddButtonCount() {
	    return addBtnElements.size();
	}
	
	
public void AddProductForReview1() {
    int count = getAddButtonCount();
    System.out.println("Total Add buttons found initially: " + count);

    int clickedCount = 0;
    boolean reachedEnd = false;

    while (!reachedEnd) {
        // Get currently visible Add buttons
        List<WebElement> visibleAddButtons = DriverManager.getMobileDriver()
            .findElements(AppiumBy.xpath("//XCUIElementTypeButton[@name='Add']"));

        for (WebElement ele : visibleAddButtons) {
            try {
                if (ele.isDisplayed()) {
                    clickCustom(ele, "Add button", TIMEOUT, DriverManager.getMobileDriver());
                    clickedCount++;
                    System.out.println("Clicked on Add button number: " + clickedCount);
                }
            } catch (Exception e) {
                System.out.println("Could not click element, maybe already clicked or gone.");
            }
        }

        // If we already clicked all expected buttons, stop
        if (clickedCount >= count) {
            reachedEnd = true;
            break;
        }

        // ✅ Scroll down inside the table (instead of scrollByText)
        scrollDown();
    }

    System.out.println("Finished clicking all Add buttons. Total clicked: " + clickedCount);
}


private void scrollDown() {
    IOSDriver driver = (IOSDriver) DriverManager.getMobileDriver();
    WebElement table = driver.findElement(AppiumBy.className("XCUIElementTypeTable"));

    Map<String, Object> params = new HashMap<>();
    params.put("element", ((RemoteWebElement) table).getId());
    params.put("direction", "down");   // can also use "up"
    driver.executeScript("mobile: scroll", params);
}

	


}
