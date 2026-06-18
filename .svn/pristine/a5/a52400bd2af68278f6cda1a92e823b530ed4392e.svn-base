package mobilePages.Master.BinLocations;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class BinLocationCreationPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Bin Location']")
	private WebElement BinLocationHeader;

	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_bin_location\"]")
	private WebElement BinLocationtextField;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_product_brand_save")
	private WebElement saveiocn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_bin_location_active")
	private WebElement activeRadioButton;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_bin_location_default")
	private WebElement defaultRadioButton;

	public BinLocationCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void BinLocationHeaderValidation() {

		try {
			String unitcodetext = getAttributeValue(BinLocationHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(unitcodetext, "Bin Location");
			BaseTest.getLogger(BinLocationCreationPage.class)
					.info(CLASS_NAME + "-" + "Bin Location validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Bin Location validation fail", e);
			throw e;
		}

	}

	// Created By Debasish On 05/03/2025
	public void clickDefaultBinLocationRadioButton() {
		try {
			clickCustom(defaultRadioButton, "defaultRadioButton", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(BinLocationCreationPage.class)
					.info(CLASS_NAME + "-" + "defaultRadioButton clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click defaultRadioButton", e);
			throw e;
		}
	}

	public void enterDataIntoBinLocationField(String BinLocation) {
		try {
			sendKeys(BinLocationtextField, "BinLocation", BinLocation, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(BinLocationCreationPage.class)
					.info(CLASS_NAME + "-" + "Bin location value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter bin location value", e);
			throw e;
		}
	}

	public void clickBinLocationSaveIcon() {
		try {
			clickCustom(saveiocn, "save icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(BinLocationCreationPage.class)
					.info(CLASS_NAME + "-" + "Bin location save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Bin location save icon", e);
			throw e;
		}
	}

	public void clickOnActiveRadioButton() {
		try {
			clickCustom(activeRadioButton, "active Radio button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(BinLocationCreationPage.class)
					.info(CLASS_NAME + "-" + "Bin location Active button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Bin location active button ", e);
			throw e;
		}
	}

	public void clickOnDefaultRadioButton() {
		try {
			clickCustom(activeRadioButton, "active Radio button", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(BinLocationCreationPage.class)
					.info(CLASS_NAME + "-" + "Bin location Active button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Bin location active button ", e);
			throw e;
		}
	}

	// created by Debasish(04th march 2026)
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvMsg")
	private WebElement inputLedgerErrorMsg;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	private WebElement yesIconOnPopUp;

	public void duplicateDefaultBinlocationMandatoryFieldValidation() {
		try {

			String parentcategorytext = getAttributeValue(inputLedgerErrorMsg, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(parentcategorytext, "Default Bin Location already exists. Do you want to make this default?");
			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Please select a Input Ledger validation successful");
			clickCustom(yesIconOnPopUp, "Ok iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "Ok Button Clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Ok button", e);
			throw e;
		}
	}

	public void BinLocationCreationwitAllDetails(String BinLocation) {

		BinLocationHeaderValidation();
		enterDataIntoBinLocationField(BinLocation);
		clickBinLocationSaveIcon();
	}

	public void InActiveBinLocationCreationwitAllDetails(String BinLocation) {

		BinLocationHeaderValidation();
		enterDataIntoBinLocationField(BinLocation);
		clickOnActiveRadioButton();
		clickBinLocationSaveIcon();
	}

	// Created By Debasish on 05/03/2026
	public void DefaultBinLocationCreationwitAllDetails(String BinLocation) {

		BinLocationHeaderValidation();
		enterDataIntoBinLocationField(BinLocation);
		clickDefaultBinLocationRadioButton();
		clickBinLocationSaveIcon();
	}

}
