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

public class WelcomePage extends WebDriverUtility{


	@AndroidFindBy(accessibility   = "Just Billing")private WebElement newToJb;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgOld")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeOther[.//XCUIElementTypeStaticText[@name='Already registered with JustBilling']]//XCUIElementTypeButton)[2]")
	private WebElement alreadyRegisterBtn;
	

	
	public WelcomePage() {
		
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()),this);

	}
	
	/**
	 * This method clicks on the "New to JustBilling" radio button on the welcome screen.
	 * 
	 * It fetches the timeout value from the properties file and performs a click
	 * using a custom reusable method. Logging is included for both success and failure scenarios.
	 * 
	 * @throws RuntimeException if the click operation fails due to any exception.
	 */	
	
	public void clickNewToJustbilling() {
		try {
		clickCustom(newToJb, "New to Justbilling", new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),DriverManager.getMobileDriver());
			//newToJb.click();
			BaseTest.getLogger(WelcomePage.class).info("Clicked on New to JustBilling radio button successfully");
		}
		catch (Exception e) {
			BaseTest.getErrorLogger().error("Failed to click on New to JustBilling radio button");
			throw e;
			}
	}
		
		
		
	
	/**
	 * This method clicks on the "Already register with JB" radio button on the welcome screen.
	 * <p>
	 * It fetches the timeout value from the properties file and performs a click
	 * using a custom reusable method. Logging is included for both success and failure scenarios.
	 * 
	 * @throws RuntimeException if the click operation fails due to any exception.
	 */
	public void clickAlreadyRegisterWithJB() {
		try {
		//	Alreadyregister.click();
			clickCustom(alreadyRegisterBtn, "Already register with JB", new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),DriverManager.getMobileDriver());
			BaseTest.getLogger(WelcomePage.class).info("Clicked on Already register with JB radio button successfully");
		}
		catch (Exception e) {
			BaseTest.getErrorLogger().error("Failed to click on Already register with JB radio button",e.getMessage(),e);	
		throw e;	
		}
		
	}

}
