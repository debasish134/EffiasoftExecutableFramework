package mobilePages.Settings.UserManagement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.github.javafaker.Faker;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class NewUserCreationPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_name\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=' ']")
	private WebElement name;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_email\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[2]")
	private WebElement email;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_mobile_number\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[3]")
	private WebElement mobile;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_user_name\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField[4]")
	private WebElement userName;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_token\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeSecureTextField[1]")
	private WebElement password;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_confirm_password\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeSecureTextField[2]")
	private WebElement confirmPass;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	//@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Role Name']/following::XCUIElementTypeButton[1]")
	@iOSXCUITFindBy(iOSNsPredicate = "value == '--Select--'")
	private WebElement roleNameWE;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Type here to search']")
	private WebElement roleNameSearch;
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Restaurant Cashier\")")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Restaurant Cashier']")
	private WebElement selectCashier;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	private WebElement roleNameSearchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_enabled")
	private WebElement enabled;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_activation_date\"]")
	private WebElement activationDate;
	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/edt_expiry_date\")")
	private WebElement expiryDate;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeNavigationBar[@name='JustBilling.UsersEntryVC']")
	private WebElement userEntry;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_user_save")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='SAVE']")
	private WebElement saveButton;
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsBackDark']")
	@AndroidFindBy(accessibility = "Navigate up")
	private WebElement Backbutton;
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement roleNameDropdown;
	
	
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public NewUserCreationPage() {

		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);

	}

	public void clickOnNameField() {
		try {
			clickCustom(name, "Name TextField",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			// newToJb.click();
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Name TextField successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Name TextField");
			throw e;
		}
	}

	public void clickOnEmailField() {
		try {
			clickCustom(email, "Email TextField",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			// newToJb.click();
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Email TextField successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Email TextField");
			throw e;
		}
	}

	public void clickOnMobileField() {
		try {
			clickCustom(mobile, "Email TextField",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Mobile TextField successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Mobile TextField");
			throw e;
		}
	}

	public void clickOnUsernameField() {
		try {
			clickCustom(userName, "Username TextField",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Username TextField successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Username TextField");
			throw e;
		}
	}

	public void clickOnPasswordField() {
		try {
			clickCustom(password, "Password TextField",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Password TextField successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Password TextField");
			throw e;
		}
	}

	public void clickOnRoleNameDropdown() {
		try {
			clickCustom(roleNameWE, "RoleName Dropdown",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on RoleName Dropdown successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on RoleName Dropdown");
			throw e;
		}
	}

	public void clickOnEnabledCheckbox() {
		try {
			clickCustom(enabled, "Enabled Checkbox",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Enabled Checkbox successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Enabled Checkbox");
			throw e;
		}
	}

	public void clickOnActivationdate() {
		try {
			clickCustom(activationDate, "Activationdate Calender",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Activationdate successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Activationdate");
			throw e;
		}
	}

	public void clickOnExpirydate() {
		try {
			clickCustom(expiryDate, "Expirydate Calender",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Expirydate successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Expirydate");
			throw e;
		}
	}

	public void clickOnSavebutton() {
		try {
			clickCustom(saveButton, "Save button",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Savebutton successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Savebutton");
			throw e;
		}
	}

	public void clickOnBackbutton() {
		try {
			clickCustom(Backbutton, "Back button",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Backbutton successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Backbutton");
			throw e;
		}
	}

	public void enterRoleNameIntoSearchiconField(String rolename) {
		try {
			sendKeys(roleNameSearchIocn, "searchbar", rolename, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "rolename value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter rolename ", e.getMessage());
		}
	}

	public void selectDropdownOption(String rolename) {

		try {
			By productLocator = By.xpath(
					"//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\" and @text="
							+ rolename + "]");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "rolename", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "rolename Selected from the dropdown successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to select rolename '" + rolename + "' from the dropdown", e);

		}
	}
	
	
	public void clickOnuserEntryplane() {
		try {
			clickCustom(userEntry, "Email TextField",
					new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath),
					DriverManager.getMobileDriver());
			BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "Clicked on Mobile TextField successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Mobile TextField");
			throw e;
		}
	}
	
	public void enterRoleNametoSearchiconField(String RoleName) {
		try {
			sendKeys(roleNameSearch, "searchbar", RoleName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"pricecatalogName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter pricecatalogName ",e);
			throw e;
		}
	}

	public void clickOnSearchedRoleName(String RoleName, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		try {
			By RoleNameLocator = By.xpath("//android.widget.TextView[@text='" + RoleName +"']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(RoleNameLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(RoleNameLocator);
			clickCustom(ele, "rolename", TIMEOUT, DriverManager.getMobileDriver());

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter pricecatalogName ",e);
			throw e;
		}}
		else {
			try {
				By RoleNameLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + RoleName +"']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(RoleNameLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(RoleNameLocator);
				clickCustom(ele, "rolename", TIMEOUT, DriverManager.getMobileDriver());

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter pricecatalogName ",e);
				throw e;
			}
			
		}
	}

	
	
	
	

	public String[] createNewUser(String RoleNamePAR) {

		Faker faker = new Faker();
		String Us_Name = faker.name().firstName();
		String Us_Email = Us_Name + "@email.com";

		String mobileNumber = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", ""); // Remove non-digits
		if (mobileNumber.length() > 10) {
			mobileNumber = mobileNumber.substring(0, 10); // Truncate to 10 digits
		} else if (mobileNumber.length() < 10) {
			// Pad with random digits if less than 10 (optional, adjust as needed)
			while (mobileNumber.length() < 10) {
				mobileNumber += faker.number().digit();
			}
		}

		String Us_username = Us_Email;
		String Pass = mobileNumber;
		String ConfirmPassword = Pass;

		clickCustom(name, "Name", TIMEOUT, DriverManager.getMobileDriver());
		//hideKeyboard(DriverManager.getMobileDriver());
	     sendKeys(name, "Name", Us_Name, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "User name value entered successfully");

		clickCustom(email, "Email", TIMEOUT, DriverManager.getMobileDriver());
		//hideKeyboard(DriverManager.getMobileDriver());
		sendKeys(email, "Email", Us_Email, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "User Email value entered successfully");

		clickCustom(mobile, "Mobile", TIMEOUT, DriverManager.getMobileDriver());
		//hideKeyboard(DriverManager.getMobileDriver());
		sendKeys(mobile, "Mobile", mobileNumber, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "User Mobile Number  value entered successfully");

		clickCustom(userName, "Username", TIMEOUT, DriverManager.getMobileDriver());
		//hideKeyboard(DriverManager.getMobileDriver());
		sendKeys(userName, "Username", Us_username, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "User Name entered successfully");

		clickCustom(password, "Password", TIMEOUT, DriverManager.getMobileDriver());
		//hideKeyboard(DriverManager.getMobileDriver());
		sendKeys(password, "Password", Pass, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "User Password entered successfully");

		clickCustom(confirmPass, "ConfirmPass", TIMEOUT, DriverManager.getMobileDriver());
	//	hideKeyboard(DriverManager.getMobileDriver());
		sendKeys(confirmPass, "ConfirmPass", ConfirmPassword, TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(NewUserCreationPage.class).info(CLASS_NAME + "-" + "User Password entered successfully");

		// click on RoleName Dropdown
		clickCustom(roleNameDropdown, "RoleNameWE", TIMEOUT, DriverManager.getMobileDriver()); 
		//clickCustom(RoleNameWE, "RoleNameWE", timeout, DriverManager.getMobileDriver()); 
		clickCustom(roleNameSearch, "RoleNameWE", TIMEOUT, DriverManager.getMobileDriver());
		// Selecting Dropdown Value
		enterRoleNametoSearchiconField(RoleNamePAR);
		clickOnSearchedRoleName(RoleNamePAR, BaseTest.platform);
		// click on save button
		//clickCustom(userEntry, "USer Enter Plane", timeout, DriverManager.getMobileDriver());

		clickCustom(saveButton, "Savebutton", TIMEOUT, DriverManager.getMobileDriver());

		return new String[] { Us_username, Pass };
	}

}