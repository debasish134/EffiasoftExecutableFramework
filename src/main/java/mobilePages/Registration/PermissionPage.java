package mobilePages.Registration;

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

public class PermissionPage extends WebDriverUtility {
	
	
	
	
	@AndroidFindBy(accessibility = "I Agree")
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='I Agree']")
	private WebElement iAgree;
	@AndroidFindBy(accessibility = "Disagree")private WebElement disAgree;
	
	
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement allowLocation;
	
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")private WebElement allowFiles;
	
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == 'Allow While Using App'`]")
	private WebElement allowWhileUsingAppBtn;
	
	
	
	
	public PermissionPage() {
		
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()),this);
		
	}
	/**
	 * This method handles the permission popup by clicking on the "I Agree" button.
	 * <p>
	 * It fetches the timeout value from the properties file and performs a click
	 * action using a reusable utility method which includes logging and exception handling.
	 * <p>
	 * High-level logging is added for better traceability in the test flow.
	 * 
	 * @throws RuntimeException if the click action fails or any exception occurs during execution.
	 */
	public void allowPermission() {
		try {
			clickCustom(iAgree, "IAgree icon", new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),DriverManager.getMobileDriver());
			//iAgree.click();
			BaseTest.getLogger(PermissionPage.class).info("clicked on I agree button");
			
		}
			catch (Exception e) {
				BaseTest.getErrorLogger().error("Failed to click on Already register with JB radio button",e.getMessage(),e);	
			throw e;	
			}
	}

	/**
	 * This method handles the permission popup by clicking on the "DisAgree" button.
	 * <p>
	 * It fetches the timeout value from the properties file and performs a click
	 * action using a reusable utility method which includes logging and exception handling.
	 * <p>
	 * High-level logging is added for better traceability in the test flow.
	 * 
	 * @throws RuntimeException if the click action fails or any exception occurs during execution.
	 */
	public void disAgreePermission() {
		
		try {
			clickCustom(disAgree, "Disagree icon", new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),DriverManager.getMobileDriver());
			BaseTest.getLogger(PermissionPage.class).info("Clicked on Already register with JB radio button successfully");
			}
			catch (Exception e) {
				BaseTest.getErrorLogger().error("Failed to click on Already register with JB radio button",e.getMessage(),e);	
			throw e;	
			}
	}
}
