package mobilePages.Settings.UserManagement;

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

public class UsersListingPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(accessibility = "Add")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsAddDark']")
	private WebElement addIcon;
	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"‎‏‎‎‎‎‎‏‎‏‏‏‎‎‎‎‎‎‏‎‎‏‎‎‎‎‏‏‏‏‏‏‏‏‏‏‎‏‎‎‎‏‏‎‏‎‎‎‏‏‎‎‎‏‏‏‏‎‏‎‎‎‎‏‏‎‏‏‎‏‎‎‏‎‎‏‎‎‎‎‎‎‏‎‏‎‎‎‎‏‏‏‎‎‎‎‎Navigate up‎‏‎‎‏‎\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
	private WebElement backButton;

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public UsersListingPage() {

		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);

	}

	public void clickOnAddIcon() {
		try {
			clickCustom(addIcon, "Add Icon",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			// newToJb.click();
			BaseTest.getLogger(UsersListingPage.class).info(CLASS_NAME + "-" + "Clicked on add icon successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on add icon  button");
			throw e;
		}
	}

	public void clickOnUserBackIcon() throws Exception {
		try {
			clickCustom(backButton, "Invoice Back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UsersListingPage.class).info(CLASS_NAME + "-" + "User Back icon clicked successfully");
		} catch (Exception e) {
			try {
				DriverManager.getMobileDriver().navigate().back();
				BaseTest.getLogger(UsersListingPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");

			} catch (Exception ex) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
				throw ex;
			}
		}
	}

}