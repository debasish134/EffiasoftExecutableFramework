package webPages.Master.ProductCategories;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductCategoryListPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Header elements
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;

	// Record Delete Element
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnConfirm']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id= 'body_parentCallbackPanel_ParentGrid_btnReject']")
	WebElement btnDelete_Confirm_No;

	// Export element
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']")
	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_T']")
	WebElement btnExportExcelAllColumns;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportExcelCurrentView;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i3_T']")
	WebElement btnExportXML;
	
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_cell0_7_Category_0")
	private WebElement searchedCategory;
	
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img")
	private WebElement searchedCategoryEditicon;

	public ProductCategoryListPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Created By Debasish on 10/03/2026
	public void checkProductCategoryElementDisplay() {
		// frameByIndex(3);
		try {
			waitForElementVisibility(btnAdd, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Add button is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Add button is missing on the Category List screen");
		}

		try {
			waitForElementVisibility(txtSearchBox, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Search box is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Search box is missing on the Category List screen");
		}

		try {
			waitForElementVisibility(imgSearchIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Search icon is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Search icon is missing on the Category List screen");
		}

		try {
			waitForElementVisibility(imgSearchCancelIcon, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Search cancelicon is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + " Search cancelicon is missing on the Category List screen");
		}

		try {
			waitForElementVisibility(btnRefresh, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Refresh button is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + " Refresh button is missing on the Category List screen");
		}

		try {
			waitForElementVisibility(btnSetting, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Settings button is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + " Settings button is missing on the Category List screen");
		}

		try {
			waitForElementVisibility(btnExport, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Export button is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Export button is missing on the Category List screen");
		}

		try {
			waitForElementVisibility(btnMisc, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryListPage.class)
					.info(CLASS_NAME + "-" + " Misc button is displayed on the Category List screen");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Misc button is missing on the Category List screen");
		}

	}

	// Created By Debasish on 10/03/2026
	public void enterCategoryNameIntoSearchbar(String categoryName) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clearCustom(txtSearchBox, categoryName, TIMEOUT, DriverManager.getWebDriver());
			sendKeys(txtSearchBox, categoryName, categoryName, TIMEOUT, DriverManager.getWebDriver());

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "Category name entered successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter category name", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void clickOnSearchIcon() {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", imgSearchIcon);
			clickCustom(imgSearchIcon, "imgSearchIcon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCategoryListPage.class).info(CLASS_NAME + "-" + "successfully clicked imgSearchIcon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click imgSearchIcon", e);
			throw e;
		}

	}

	// Created By Debasish on 10/03/2026
	public void clickOnAddButton() {

		try {

			GenericMethods.fn_WebElement_Highlight("Web", btnAdd);
			clickCustom(btnAdd, "menu icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductCategoryListPage.class).info(CLASS_NAME + "-" + "successfully clicked Add icon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Add icon", e);
			throw e;
		}

	}
	
	// Created By Debasish on 10/03/2026
	public void validateCreatedCategory(String expectedCategory) {
		
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", searchedCategory);

			String actual = getElementText(searchedCategory, DriverManager.getWebDriver(), TIMEOUT);
			Assert.assertEquals(actual, expectedCategory);

			BaseTest.getLogger(ProductCategoryCreationPage.class)
					.info(CLASS_NAME + "-" + "successfully verified category");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify category ", e);
			throw e;
		}
		
		
	}
	
	
	// Created By Debasish on 11/03/2026
		public void clickOnSearchedCategoryEditIcon() {

			try {

				GenericMethods.fn_WebElement_Highlight("Web", searchedCategoryEditicon);
				clickCustom(searchedCategoryEditicon, "edit icon", TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(ProductCategoryListPage.class).info(CLASS_NAME + "-" + "successfully clicked edit icon");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click edit icon", e);
				throw e;
			}

		}

}
