package mobilePages.Master.Agents;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.github.javafaker.Faker;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Transaction.Expenses.ExpensesCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class AgentsListPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(uiAutomator = "new UiSelector().description(\"Navigate up\")")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;

	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/action_search\")")
	private WebElement searchIcon;

	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/action_add\")")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
	private WebElement addIcon;

	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/action_sort\")")
	private WebElement sortIcon;

	@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/etSearchView\")")
	private WebElement searchBar;

	@AndroidFindBy(xpath = "(//androidx.recyclerview.widget.RecyclerView[@resource-id=\"cloud.effiasoft.justbillingstd:id/rcv_agents\"]/android.widget.LinearLayout/android.widget.LinearLayout/android.widget.LinearLayout)[1]")
	private WebElement firstAgent;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_first_name']")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeTextField[1]")
	private WebElement addName;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_last_name']")
	private WebElement agentLastName;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edtMobileNumber\"]")

	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeTextField[1]")
	private WebElement addNumber;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_email\"]")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeTextField[2]")
	private WebElement addEmail;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Email\"]")
	private WebElement emailText;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_save")
	@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"SAVE\"]")
	private WebElement saveButton;

	// Agent Date of birth icon
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imageButton")
	private WebElement agentDateCalanderIcon;

	// Agent Anniversary Date
	@AndroidFindBy(xpath = "(//android.widget.ImageButton[@resource-id=\"cloud.effiasoft.justbillingstd:id/imageButton\"])[2]")
	private WebElement agentAnniversaryCalanderIcon;

	@AndroidFindBy(id = "android:id/button1")
	private WebElement calanderPoupOkIcon;

	// Agent Date of birth icon
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_area']")
	private WebElement agentAreaField;

	// Agent Date of birth icon
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_address']")
	private WebElement agentAddressField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_document")
	private WebElement agentAddDocumentIcon;

	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")
	private WebElement allowWhileUsingApp;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_document_title\"]")
	private WebElement agentTitleTextField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_open_document")
	private WebElement selectDocumentFile;

	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='android:id/title' and contains(@text,'Screenshot')]")
	private WebElement selectFile;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnTwo")
	private WebElement addButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	private WebElement mandatoryErrorMsg;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_active")
	private WebElement activeRadioButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement yesIconOnPopUp;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_status")
	private WebElement agentStatus;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_edit")
	private WebElement editIcon;

	public AgentsListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Created By Debasish on 24/02/2026
	public void clickOnEditIcon() {
		try {
			clickCustom(editIcon, "editIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "editIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click editIcon ", e);
			throw e;
		}
	}
	
	

	// Created By Debasish on 23/02/2026
	public void enterDataIntoDocumentTitleField(String title) {
		try {
			sendKeys(agentTitleTextField, "agentTitleTextField", title, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "title value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter title ", e);
			throw e;
		}
	}

	// Created By Debasish on 23/02/2026
	public void clickOnSelectDocumentFile() {
		try {
			clickCustom(selectDocumentFile, "selectDocumentFile", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "selectDocumentFile clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click selectDocumentFile ", e);
			throw e;
		}
	}

	// Created By Debasish on 23/02/2026
	public void uploadDocument() {
		try {
			// Check and click first element if displayed
			if (isElementDisplayed(allowWhileUsingApp)) {
				clickCustom(allowWhileUsingApp, "Allow While Using App", TIMEOUT, DriverManager.getMobileDriver());
			}

		} catch (Exception e) {
			System.out.println("Exception while uploading file: " + e.getMessage());
		}
	}

	// Created By Debasish on 23/02/2026
	/**
	 * Utility method to check if element is displayed.
	 */
	public boolean isElementDisplayed(WebElement ele) {
		try {

			return ele.isDisplayed();
		} catch (Exception e) {
			return false; // Element not found or not visible
		}
	}

	public void clickOnBackIcon() {
		try {
			clickCustom(backIcon, "Back Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "Back icon clicked successfully");
		} catch (Exception e) {
			try {
				DriverManager.getMobileDriver().navigate().back();
				BaseTest.getLogger(AgentsListPage.class)
						.info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");

			} catch (Exception ex) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
				throw ex;
			}
		}
	}

	public void clickOnSearchIcon() {
		try {
			clickCustom(searchIcon, "Search Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "Search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Search icon", e);
			throw e;
		}
	}

	public void clickOnAddIcon() {
		try {
			clickCustom(addIcon, "Add Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Add icon", e);
			throw e;
		}
	}

	public void clickOnSortIcon() {
		try {
			clickCustom(sortIcon, "Sort Icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "Sort icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Sort icon", e);
			throw e;
		}
	}

	public void enterDataIntoSearchBar(String agentData) {
		try {
			sendKeys(searchBar, "Search Bar", agentData, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent search data enetred successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter data in agent search bar", e);
			throw e;
		}
	}

	public void clickOnFirstAgent() {
		try {
			clickCustom(firstAgent, "First Agent", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "Agent clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Agent", e);
			throw e;
		}
	}

	public void clickOnSaveButton() {
		try {
			waitForElementVisibility(saveButton, TIMEOUT, DriverManager.getMobileDriver());
			clickCustom(saveButton, "Save Button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "Save clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Save", e);
			throw e;
		}
	}

	// Created By Debasish on 16/01/2026
	public String createNewAgentForInvoice() {
		clickOnAddIcon();

		Faker faker = new Faker();
		String name = faker.name().firstName();
		String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
		if (mobile.length() > 10) {
			mobile = mobile.substring(0, 10); // Truncate to 10 digits
		} else if (mobile.length() < 10) {
			// Pad with random digits if less than 10 (optional, adjust as needed)
			while (mobile.length() < 10) {
				mobile += faker.number().digit();
			}
		}
		String email = name + "@email.com";
		try {
			sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
			throw e;
		}

		try {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent email entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
			throw e;
		}

		try {

			// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
			throw e;
		}

		return name;
	}

	public String createNewAgent(String platform) {

		if (platform.equalsIgnoreCase("android")) {
			clickOnAddIcon();

			Faker faker = new Faker();
			String name = faker.name().firstName();
			String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
			if (mobile.length() > 10) {
				mobile = mobile.substring(0, 10); // Truncate to 10 digits
			} else if (mobile.length() < 10) {
				// Pad with random digits if less than 10 (optional, adjust as needed)
				while (mobile.length() < 10) {
					mobile += faker.number().digit();
				}
			}
			String email = name + "@email.com";
			try {
				sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
				throw e;
			}
			try {
				scrollToElementByText("Email", DriverManager.getMobileDriver());
				// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");
//            hideKeyboard(DriverManager.getMobileDriver());
//            DriverManager.getMobileDriver().navigate().back();
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
				throw e;
			}
			try {
				// scrollToElementByText("Area", DriverManager.getMobileDriver());
				sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent email entered successfully");
				DriverManager.getMobileDriver().navigate().back();
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
				throw e;
			}
			return name;
		}

		else {
			{
				clickOnAddIcon();

				Faker faker = new Faker();
				String name = faker.name().firstName();
				String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
				if (mobile.length() > 10) {
					mobile = mobile.substring(0, 10); // Truncate to 10 digits
				} else if (mobile.length() < 10) {
					// Pad with random digits if less than 10 (optional, adjust as needed)
					while (mobile.length() < 10) {
						mobile += faker.number().digit();
					}
				}
				String email = name + "@email.com";
				try {
					sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
					throw e;
				}
				try {
					scrollByText("Email", DriverManager.getMobileDriver(), BaseTest.platform);
					clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
					sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(AgentsListPage.class)
							.info(CLASS_NAME + "-" + "agent number entered successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
					throw e;
				}
				try {
					// clickCustom(addEmail, "addEmail", timeout, DriverManager.getMobileDriver());
					sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(AgentsListPage.class)
							.info(CLASS_NAME + "-" + "agent email entered successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
					throw e;
				}
				return name;
			}

		}

	}

	// Created By Debasish on 23/02/2026
	public void agentValidationAfterDelete(String agent, String platform, boolean shouldExist) {
		if (platform.equalsIgnoreCase("android")) {
			try {
				threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
				By categoryLocator = By.xpath("//android.widget.TextView[@text='" + agent + "']");

				List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

				if (shouldExist) {
					// Validation for created category (it should exist)
					if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
						String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT,
								"text");
						Assert.assertEquals(actualText, agent, "Category name mismatch after creation!");
						BaseTest.getLogger(CustomerCreationPage.class)
								.info(CLASS_NAME + " - agent '" + agent + "' is displayed as expected.");
					} else {
						Assert.fail("Category '" + agent + "' not found after creation!");
					}
				} else {
					// Validation for deleted category (it should not exist)
					if (elements.isEmpty()) {
						BaseTest.getLogger(CustomerCreationPage.class)
								.info(CLASS_NAME + " - agent '" + agent + "' is successfully deleted and not visible.");
					} else {
						Assert.fail("Category '" + agent + "' is still visible after deletion!");
					}
				}

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + agent, e);
				throw e;
			}
		} else {
			// Handle for ios if required
		}
	}

	// Created By Debasish on 23/02/2026
	public void clickAgentDateCalanderIcon() {
		try {
			clickCustom(agentDateCalanderIcon, "agentDateCalanderIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesCreationPage.class)
					.info(CLASS_NAME + "-" + "agentDateCalanderIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "agentDateCalanderIcon icon failed to click", e);
			throw e;
		}

	}

	// Created By Debasish on 23/02/2026
	public void clickAgentAnniversaryCalanderIcon() {
		try {
			clickCustom(agentAnniversaryCalanderIcon, "agentAnniversaryCalanderIcon", TIMEOUT,
					DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesCreationPage.class)
					.info(CLASS_NAME + "-" + "agentAnniversaryCalanderIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "agentAnniversaryCalanderIcon icon failed to click", e);
			throw e;
		}

	}

	// Created By Debasish on 20/02/2026
	public void selectDateByClickingBackIocn(String expectedDate) {
		By backIconLocator = By.id("android:id/prev"); // replace with your locator
		By dateLocator = By.xpath("//android.view.View[@content-desc='" + expectedDate + "']");

		while (true) {
			try {
				// Wait for the date element visibility - you can tweak your wait method as
				// needed
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(dateLocator), TIMEOUT,
						DriverManager.getMobileDriver());

				WebElement dateElement = DriverManager.getMobileDriver().findElement(dateLocator);
				clickCustom(dateElement, "dateElement", TIMEOUT, DriverManager.getMobileDriver());

				BaseTest.getLogger(ExpensesCreationPage.class).info(CLASS_NAME + "-" + "Date selected:" + expectedDate);
				break; // Exit loop

			} catch (Exception e) { // Catch all exceptions to retry
				try {
					// Find back icon fresh every time to avoid stale element reference
					WebElement backIcon = DriverManager.getMobileDriver().findElement(backIconLocator);
					clickCustom(backIcon, "calendarBackIcon", TIMEOUT, DriverManager.getMobileDriver());
					Thread.sleep(500);
				} catch (Exception ex) {
					BaseTest.getErrorLogger()
							.error(CLASS_NAME + "-" + "Back icon not found or not clickable. Exiting loop.");
					break; // Avoid infinite loop on failure to go back
				}
			}
		}
	}

	// Created By Debasish on 23/02/2026
	public void selectDateByClickingForwardIocn(String expectedDate) {
		By forwardIconLocator = By.id("android:id/next"); // replace with your locator
		By dateLocator = By.xpath("//android.view.View[@content-desc='" + expectedDate + "']");

		while (true) {
			try {
				// Wait for the date element visibility - you can tweak your wait method as
				// needed
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(dateLocator), TIMEOUT,
						DriverManager.getMobileDriver());

				WebElement dateElement = DriverManager.getMobileDriver().findElement(dateLocator);
				clickCustom(dateElement, "dateElement", TIMEOUT, DriverManager.getMobileDriver());

				BaseTest.getLogger(CustomerCreationPage.class).info(CLASS_NAME + "-" + "Date selected:" + expectedDate);
				break; // Exit loop

			} catch (Exception e) { // Catch all exceptions to retry
				try {
					// Find forward icon fresh every time to avoid stale element reference
					WebElement forwardIcon = DriverManager.getMobileDriver().findElement(forwardIconLocator);
					clickCustom(forwardIcon, "calendarFOrwardIcon", TIMEOUT, DriverManager.getMobileDriver());
					Thread.sleep(500);
				} catch (Exception ex) {
					BaseTest.getErrorLogger()
							.error(CLASS_NAME + "-" + "forward icon not found or not clickable. Exiting loop.");
					break; // Avoid infinite loop on failure to go back
				}
			}
		}
	}

	// Created By Debasish on 23/02/2026
	public void clickCalanderPopupOkIcon() {
		try {
			clickCustom(calanderPoupOkIcon, "calanderPoupOkIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(CustomerCreationPage.class)
					.info(CLASS_NAME + "-" + "calanderPoupOkIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " failed to click Calander popup icon", e);
			throw e;
		}

	}

	// Created By Debasish on 23/02/2026
	public String createNewAgentWithAllDetails(String dateOfBirth, String anniversaryDate, String area, String address,
			String title) {
		clickOnAddIcon();

		Faker faker = new Faker();
		String name = faker.name().firstName();
		String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
		if (mobile.length() > 10) {
			mobile = mobile.substring(0, 10); // Truncate to 10 digits
		} else if (mobile.length() < 10) {
			// Pad with random digits if less than 10 (optional, adjust as needed)
			while (mobile.length() < 10) {
				mobile += faker.number().digit();
			}
		}
		String email = name + "@email.com";
		try {
			sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
			throw e;
		}

		try {
			sendKeys(agentLastName, "Agent last Name", name, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent last name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent last name", e);
			throw e;
		}

		// select Date of borth date
		clickAgentDateCalanderIcon();
		selectDateByClickingBackIocn(dateOfBirth);
		clickCalanderPopupOkIcon();

		// Select Anniversary date
		clickAgentAnniversaryCalanderIcon();
		selectDateByClickingForwardIocn(anniversaryDate);
		clickCalanderPopupOkIcon();

		try {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent email entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
			throw e;
		}

		try {

			// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
			throw e;
		}

		try {
			sendKeys(agentAreaField, "agentAreaField", area, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agentAreaField entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agentAreaField", e);
			throw e;
		}

		try {
			sendKeys(agentAddressField, "agentAddressField", address, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agentAddressField entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agentAddressField", e);
			throw e;
		}

		try {

			clickCustom(agentAddDocumentIcon, "agentAddDocumentIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent add document successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed click agent add document successfully", e);
			throw e;
		}

		uploadDocument();

		try {
			if (isElementDisplayed(agentAddDocumentIcon)) {
				clickCustom(agentAddDocumentIcon, "agentAddDocumentIcon", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent add document successfully");
			}

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Already agent add document clicked successfully");

		}

		enterDataIntoDocumentTitleField(title);
		clickOnSelectDocumentFile();

		try {

			clickCustom(selectFile, "selectFile", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent add document successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "selectFile clicked successfully");

		}

		try {

			clickCustom(addButton, "addButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent add button clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "addButton failed to  click");

		}

		return name;
	}

	public void agentMandatoryFieldValidation() {
		mandatoryFieldErrorMsgValidationForAgentName();
		Faker faker = new Faker();
		String name = faker.name().firstName();
		String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
		if (mobile.length() > 10) {
			mobile = mobile.substring(0, 10); // Truncate to 10 digits
		} else if (mobile.length() < 10) {
			// Pad with random digits if less than 10 (optional, adjust as needed)
			while (mobile.length() < 10) {
				mobile += faker.number().digit();
			}
		}
		String email = name + "@email.com";
		try {
			sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
			throw e;
		}

		clickOnSaveButton();

		mandatoryFieldErrorMsgValidationForAgentNumber();

		try {

			// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
			throw e;
		}

		clickOnSaveButton();
		scrollToElementByText("Area", DriverManager.getMobileDriver());

		mandatoryFieldErrorMsgValidationForAgentEmail();

	}

	// created by Debasish(23th feb 2026)
	public void mandatoryFieldErrorMsgValidationForAgentName() {

		try {
			String parentcategorytext = getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Please enter a first name");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Please enter a first name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please enter a first name validation fail", e);
			throw e;
		}

	}

	// created by Debasish(23th feb 2026)
	public void mandatoryFieldErrorMsgValidationForAgentEmail() {

		try {
			String parentcategorytext = getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Please enter a valid email ID");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Please enter a valid email ID validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please enter a valid email ID validation fail", e);
			throw e;
		}

	}

	// created by Debasish(23th feb 2026)
	public void mandatoryFieldErrorMsgValidationForAgentNumber() {

		try {
			String parentcategorytext = getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Please enter a mobile number");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Please enter a mobile number validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Please enter a mobile number validation fail", e);
			throw e;
		}

	}

	// created by Debasish(23th feb 2026)
	public void agentStatusValidation() {

		try {
			String parentcategorytext = getAttributeValue(agentStatus, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Inactive");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "agent status validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "agent status validation fail", e);
			throw e;
		}

	}

	// Created By Debasish on 23/02/2026
	public String createNewInActiveAgent() {
		clickOnAddIcon();

		Faker faker = new Faker();
		String name = faker.name().firstName();
		String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
		if (mobile.length() > 10) {
			mobile = mobile.substring(0, 10); // Truncate to 10 digits
		} else if (mobile.length() < 10) {
			// Pad with random digits if less than 10 (optional, adjust as needed)
			while (mobile.length() < 10) {
				mobile += faker.number().digit();
			}
		}
		String email = name + "@email.com";
		try {
			sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
			throw e;
		}

		try {

			clickCustom(activeRadioButton, "activeRadioButton", TIMEOUT, DriverManager.getMobileDriver());
			// sendKeys(addNumber, "Agent Number", mobile, TIMEOUT,
			// DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class)
					.info(CLASS_NAME + "-" + "agent active radio button clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click agent active radio button", e);
			throw e;
		}

		try {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent email entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
			throw e;
		}

		try {

			// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
			throw e;
		}

		return name;
	}

	// Created By Debasish on 18/02/2026
	public void deleteAgent(String agentName) {
		waitForElementVisibility(
				DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@text='" + agentName + "']")),
				TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver()
				.findElement(By.xpath("//android.widget.TextView[@text='" + agentName + "']"));
		// swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "agent swipe happen successfully");
		clickCustom(yesIconOnPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "agent deleted successfully");
	}

	// Created By Debasish on 24/02/2026
	public void selectSearchedAgent(String agent) {
		try {
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			By categoryLocator = By.xpath("//android.widget.TextView[@text='" + agent + "']");

			WebElement elements = DriverManager.getMobileDriver().findElement(categoryLocator);

			clickCustom(elements, "elements", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "searched Agent clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click searched agent", e);
			throw e;
		}

	}
	
	//Created by Debasish on 24/02/2026
	public String editCreatedAgent(String area,String address) {
		clickOnEditIcon();

		Faker faker = new Faker();
		String name = faker.name().firstName();
		String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
		if (mobile.length() > 10) {
			mobile = mobile.substring(0, 10); // Truncate to 10 digits
		} else if (mobile.length() < 10) {
			// Pad with random digits if less than 10 (optional, adjust as needed)
			while (mobile.length() < 10) {
				mobile += faker.number().digit();
			}
		}
		String email = name + "@email.com";
		try {
			clearCustom(addName, "Agent Name", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
			throw e;
		}


		try {
			clearCustom(agentLastName, "Agent last Name", TIMEOUT, DriverManager.getMobileDriver());

			sendKeys(agentLastName, "Agent last Name", name, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent last name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent last name", e);
			throw e;
		}

		

		try {
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			clearCustom(addEmail, "Agent Email", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent email entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
			throw e;
		}

		try {

			// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
			clearCustom(addNumber, "Agent Email", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
			throw e;
		}

		try {
			clearCustom(agentAreaField, "agentAreaField", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(agentAreaField, "agentAreaField", area, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agentAreaField entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agentAreaField", e);
			throw e;
		}

		try {
			clearCustom(agentAddressField, "agentAddressField", TIMEOUT, DriverManager.getMobileDriver());
			sendKeys(agentAddressField, "agentAddressField", address, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agentAddressField entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agentAddressField", e);
			throw e;
		}

		

		return name;
	}
	
	
	
	// created by Debasish(24th feb 2026)
		public void existingMobileNumberErrorMsgValidationForAgentMobileNumber() {

			try {
				String parentcategorytext = getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
						"text");
				Assert.assertEquals(parentcategorytext, "This mobile no. already exists for another agent");
				BaseTest.getLogger(ProductCategoryCreationPage.class)
						.info(CLASS_NAME + "-" + "This mobile no. already exists for another agent validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "This mobile no. already exists for another agent validation fail", e);
				throw e;
			}

		}
	
	
	
	// Created By Debasish on 24/02/2026
		public String verifyErrorMessageWhileCreatingAgentWithSameMobileNumber() {
			clickOnAddIcon();

			Faker faker = new Faker();
			String name = faker.name().firstName();
			String mobile = faker.phoneNumber().cellPhone().replaceAll("[^0-9]", "");
			if (mobile.length() > 10) {
				mobile = mobile.substring(0, 10); // Truncate to 10 digits
			} else if (mobile.length() < 10) {
				// Pad with random digits if less than 10 (optional, adjust as needed)
				while (mobile.length() < 10) {
					mobile += faker.number().digit();
				}
			}
			String email = name + "@email.com";
			try {
				sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
				throw e;
			}

			try {
				scrollToElementByText("Email", DriverManager.getMobileDriver());
				sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent email entered successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
				throw e;
			}

			try {

				// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
				throw e;
			}
			
			clickOnSaveButton();
			clickOnAddIcon();
			
			
			try {
				sendKeys(addName, "Agent Name", name, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent name entered successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent name", e);
				throw e;
			}

			try {
				scrollToElementByText("Email", DriverManager.getMobileDriver());
				sendKeys(addEmail, "Agent Email", email, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent email entered successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent email", e);
				throw e;
			}

			try {

				// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(addNumber, "Agent Number", mobile, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "agent number entered successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter agent number", e);
				throw e;
			}
			
			clickOnSaveButton();
			existingMobileNumberErrorMsgValidationForAgentMobileNumber();
			clickOnBackIcon();
			
			

			return name;
		}
		
		
		//Created By Debasish on 25/02/2026
		public void clickOnAgentSortingAndActionIcon() {
			try {
				clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
				throw e;
			}
		}
		
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIcon;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_name")private List<WebElement> allAgentNameInList;

		
		//Created By Debasish on 25/02/2026
		public void clickOnAgentSortA_ZOrZ_AIcon() {
			try {
				clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
				throw e;
			}
		}
		
		
		//Created By Debasish on 25/02/2026
		public void validateSortingAgentRecordA_zORZ_A() {
			List<String> beforeSortList = new ArrayList<>();
		    for (WebElement el : allAgentNameInList) {
		        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
		    }
		    
		    clickOnAgentSortingAndActionIcon();
		    clickOnAgentSortA_ZOrZ_AIcon();
		    List<String> afterAscendingSortList = new ArrayList<>();
		    for (WebElement el : allAgentNameInList) {
		        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
		    }
		    
		 // Step 4: Verify Z→A  order
		    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
		    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
		    Collections.reverse(expectedAscendingList);
		    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

		    System.out.println("A→Z sorting verified successfully.");

		    System.out.println("Z→A sorting verified successfully.");
		    
		}
		
		
		//Created By Debasish on 25/02/2026
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgDelete")private WebElement documentDeleteIcon;
		public void editAgentAndDeleteAddedDocument() {
			clickOnEditIcon();
			scrollToElementByText("Email", DriverManager.getMobileDriver());
			try {
				clickCustom(documentDeleteIcon, "documentDeleteIcon", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"documentDeleteIcon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click documentDeleteIcon",e);
				throw e;
			}
			try {
				clickCustom(yesIconOnPopUp, "yesIconOnPopUp", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"yesIconOnPopUp clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click yesIconOnPopUp",e);
				throw e;
			}
			clickOnSaveButton();
			
			
		}
		
		//Created By Debasish on 25/02/2026
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add_user")private WebElement agentToUserConversionIcon;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_token']")
		private WebElement passwordTextField;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/spn_role_code")private WebElement roleNameDropdown;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/search_box']")
		private WebElement roleNameTextField;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")private WebElement selectUserRole;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_user_save")private WebElement userSaveBtn;
		@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_confirm_password']")
		private WebElement confirmPasswordTextField;
		public void agentToUserConversion(String password,String userRole) {
			try {
				clickCustom(agentToUserConversionIcon, "agentToUserConversionIcon", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"agentToUserConversionIcon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click agentToUserConversionIcon",e);
				throw e;
			}
			
			try {

				// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(passwordTextField, "passwordTextField", password, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "password entered successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter password", e);
				throw e;
			}
			
			
			try {

				// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(confirmPasswordTextField, "confirmPasswordTextField", password, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "confirmPassword entered successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter confirm password", e);
				throw e;
			}
			
			try {
				clickCustom(roleNameDropdown, "roleNameDropdown", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"roleNameDropdown clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click roleNameDropdown",e);
				throw e;
			}
			
			try {

				// clickCustom(addNumber, "addNum", TIMEOUT, DriverManager.getMobileDriver());
				sendKeys(roleNameTextField, "roleNameTextField", userRole, TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(AgentsListPage.class).info(CLASS_NAME + "-" + "User role entered successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter user role", e);
				throw e;
			}
			
			try {
				clickCustom(selectUserRole, "selectUserRole", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"selectUserRole clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click selectUserRole",e);
				throw e;
			}
			
			try {
				clickCustom(userSaveBtn, "userSaveBtn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"userSaveBtn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click userSaveBtn",e);
				throw e;
			}
			
			
		}

	

}