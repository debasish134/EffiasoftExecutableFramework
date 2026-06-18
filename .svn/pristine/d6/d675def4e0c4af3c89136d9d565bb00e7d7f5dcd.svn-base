package mobilePages.Registration;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class SignInPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='User ID']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='User ID']")
	private WebElement userIdHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_email_address']")
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=' ']")
	private WebElement usernameTextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Password']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Password']")
	private WebElement passwordHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_password']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeSecureTextField[@value=' ']")
	private WebElement passwordTextfield;
	
	@AndroidFindBy(xpath = "(//android.widget.TextView[@text='Sign In'])[2]")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='Sign In'])[2]")
	private WebElement signInHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbLogin")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='Sign In'])[2]")
	private WebElement signInBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ll_next")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='Sign In'])[2]")
	private WebElement noresetSignInBtn;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
	private WebElement done;
	
	
	
	
	public SignInPage() {
		
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver(),Duration.ofSeconds(IpathConstant.timeout)),this);

	
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void signInExistingUser() {
		String username=new PropertyFileUtility().getPropertyFileData("username", IpathConstant.propertyFIlepath);
		String password=new PropertyFileUtility().getPropertyFileData("passwrd", IpathConstant.propertyFIlepath);
 
		try {
			String UserIdtext = getAttributeValue(userIdHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(UserIdtext, "User ID");
			//screenshotEntirePage(DriverManager.getMobileDriver(), UserIdtext);
			BaseTest.getLogger(SignInPage.class).info("username header validation success");
			sendKeys(usernameTextField, "username", username, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SignInPage.class).info("username entered into username text field");
			String passwordtext = getAttributeValue(passwordHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(passwordtext, "Password");
			BaseTest.getLogger(SignInPage.class).info("password header validation success");
			sendKeys(passwordTextfield, "password", password, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SignInPage.class).info("password entered into password text field");
			clickCustom(done, "donebtn", TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(signInBtn, "signinbtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SignInPage.class).info("Sign in button clicked ");
 
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("sign in  fail with username and password",e);
			throw e;
		}
	}
	
	
	
	
	public void clickOnSignInBtn() {
		try {
			clickCustom(noresetSignInBtn, "signinbtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SignInPage.class).info("Sign in button clicked ");
			
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("failed to click signin button",e);
			throw e;
		}
		
		
	}
	
	
public void signInWithCreatedUser(String username, String password) {
		
		try {
			//String UserIdtext = getAttributeValue(UserIdHeader, DriverManager.getMobileDriver(), timeout, "label");
			//Assert.assertEquals(UserIdtext, "User ID");
			//Assert.fail();
			//screenshotEntirePage(DriverManager.getMobileDriver(), UserIdtext);
			//BaseTest.getLogger(SignInPage.class).info(className + "-" + "username header validation success");
			usernameTextField.clear();
			sendKeys(usernameTextField, "username", username, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SignInPage.class).info(CLASS_NAME + "-" + "username entered into username text field");
			String passwordtext = getAttributeValue(passwordHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
			Assert.assertEquals(passwordtext, "Password");
			BaseTest.getLogger(SignInPage.class).info(CLASS_NAME + "-" + "password header validation success");
			passwordTextfield.clear();
			sendKeys(passwordTextfield, "password", password, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SignInPage.class).info(CLASS_NAME + "-" + "password entered into password text field");
			
 
			
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "sign in  fail with username and password",e);
			throw e;
		}
	}

}
