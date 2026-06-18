package webPages.Master.Products;

import java.util.List;

import org.openqa.selenium.By;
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
import webPages.Master.ProductBrand.BO_BrandListPage;
import webPages.Master.Supplier.BO_SupplierCreationPage;
import webPages.Master.Supplier.BO_SupplierListPage;

public class BO_ProductListPage extends WebDriverUtility {

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	// Page object listing - App Grid objects
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnAdd']")
	WebElement btnNew;
	@FindBy(xpath = "//div[@onkeypress='RedirectToAddProductEntryScreen();']")
	private WebElement addProductButton;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnUpdate_CD']")
	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnDelete']")
	WebElement btnDelete;
	// 24-03-2026 Priyanka Z
	@FindBy(xpath = "//div[@id = 'body_appConfirm_btnConfirm_CD']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btn_ViewReq_CD']")
	WebElement btnProductView;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btn_CopyProduct_CD']")
	WebElement btnCopyProduct;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement clearSearchIcon;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement btnFilter;
	// Created By Priyanka Z 24-03-2026
	@FindBy(xpath = "//div[@id=\"body_parentCallbackPanel_ParentGrid_menuFilters_DXI0i1_T\"]")
	WebElement filterShowAllOption;

	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']/div[2]")
	WebElement btnMiscs;

	// Created By Priyanka Z 17-03-2026
	@FindBy(xpath = "//input[@id=\"body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I\"]")
	private WebElement searchBar;
	@FindBy(xpath = "//td[@id=\"body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1\"]")
	private WebElement searchIcon;

	@FindBy(xpath = "(//td[@class='dxgv'])[1]")
	//@FindBy(xpath="//img[@class=\"dxGridView_gvCollapsedButton_MetropolisCustom\"]")
	private WebElement expandCategory;

	// Created By Priyanka Z 17-03-2026
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_appGrid_tccell1_2']")
	private WebElement searchedProduct;

	// Created By Priyanka Z 17-03-2026
	@FindBy(xpath = "//td[@class='dxgvCommandColumn_MetropolisCustom dxgv']")
	private WebElement searchedProductCheckBox;

	public BO_ProductListPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Created By Priyanka Z 17-03-2026
	public void clickOnNewButton() {
		try {
			frameByIndex(3);
			threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			waitForElementVisibility(btnNew, TIMEOUT, DriverManager.getWebDriver());
			new GenericMethods().fn_WebElement_Highlight("Web", btnNew);
			clickCustom(btnNew, "Add Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "Add Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Add Button ", e);
			throw e;
		}
	}

	// Created By Priyanka Z 17-03-2026
	public void clickOnProductAddButton() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", addProductButton);

			clickCustom(addProductButton, "Add Product Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "Add Product Button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Add Product Button ", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026
	public void Check_Element_Display() {
		frameByIndex(3);
		try {

			waitForElementVisibility(btnNew, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "Add Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Add Button is not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(txtSearchBox, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "SearchBox Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " SearchBoxis not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(imgSearchIcon, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "SearchIcon Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Image Search Icon not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(clearSearchIcon, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "Image Search Cancel Icon  is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Image Search Cancel Icon not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(btnRefresh, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "Refresh Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Refresh Button not displaying", e);
			throw e;
		}
		try {

			waitForElementVisibility(btnSetting, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "Setting Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Setting Button not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(btnExport, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "Export Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Export Button not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(btnMisc, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "Misc Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Misc Button not displaying", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026
	public void clearSerachBar() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clearCustom(searchBar, "clear Search", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "clear Search Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click clear Search Icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026

	public void enterDataIntoSearchBar(String discountOption) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			sendKeys(searchBar, "txtSearchBox", discountOption, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "txtSearchBox value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter txtSearchBox value", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026
	public void clickOnSearchIcon() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clickCustom(searchIcon, " Search Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + " Search Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Search Icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 17-03-2026
	public void validatedCreatedProduct(String product) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", searchedProduct);

			String actual = getElementText(searchedProduct, DriverManager.getWebDriver(), TIMEOUT);
			Assert.assertEquals(actual, product);

			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "successfully verified Product");
			DriverManager.getWebDriver().switchTo().parentFrame();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Created Product ", e);
			throw e;
		}

	}

	// Created By Priyanka Z 18-03-2026
	public void expandSearchedProductCategory() {
		try {
			threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", expandCategory);
			clickCustom(expandCategory, "expandCategory", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "Product Category expanded successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Created Product ", e);
			throw e;
		}

	}

	// Created By Priyanka Z 24-03-2026
	public void clickOnFilter() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", btnFilter);

			clickCustom(btnFilter, "click on filter", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "filter Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click filter  Icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 24-03-2026
	public void clickOnFilterShowAllOption() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", filterShowAllOption);

			clickCustom(filterShowAllOption, "click on filter showl all option", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "filter showl all option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click filter show all option", e);
			throw e;
		}
	}

	// Created By Priyanka Z 24-03-2026
	public void clickOnEditIcon() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", btnEdit);

			clickCustom(btnEdit, "click on edit button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "edit button clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click edit button", e);
			throw e;
		}
	}

	// Created By Priyanka Z 24-03-2026
	public void selectSearchedProduct() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", searchedProductCheckBox);

			clickCustom(searchedProductCheckBox, "select searched product checkbox", TIMEOUT,
					DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "searched Product CheckBox clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click searched Product CheckBox", e);
			throw e;
		}
	}

	// Created By Priyanka Z 24-03-2026
	public void clickOnDeleteButton() {
		try {
			clickCustom(btnDelete, "Delete Button", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class).info(CLASS_NAME + "-" + "Delete Button Clicked Successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "Failed Clicked  Delete Button Successfully");
			throw e;
		}
	}

	// Created By Priyanka Z 13-03-2026
	public void clickOnYesBtnForDeleteProduct() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clickCustom(btnDelete_Confirm_Yes, " Yes Button for delete record", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_ProductListPage.class)
					.info(CLASS_NAME + "-" + "  Yes Button for delete record clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click   Yes Button for delete record", e);
			throw e;
		}
	}
	
	// Created By Priyanka Z 24-03-2026
	public void productValidationAfterDelete(String product, boolean shouldExist) {
		try {

			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			// locator for supplier name in grid
			By supplierLocator = By.xpath("//td[contains(text(),'" + product + "')]");

			List<WebElement> elements = DriverManager.getWebDriver().findElements(supplierLocator);

			if (shouldExist) {

				if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

					String actualText = elements.get(0).getText().trim();
					Assert.assertEquals(actualText, product);

					BaseTest.getLogger(BO_ProductListPage.class)
							.info(CLASS_NAME + " - Product '" + product + "' is displayed as expected.");

				} else {

					Assert.fail("Product '" + product + "' not found after creation!");

				}

			} else {

				// supplier should not exist after deletion
				if (elements.isEmpty()) {

					BaseTest.getLogger(BO_ProductListPage.class)
							.info(CLASS_NAME + " - Product '" + product + "' successfully deleted.");

				} else {

					Assert.fail("Product '" + product + "' is still visible after deletion!");

				}

			}

		} catch (Exception e) {

			BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for Supplier: " + product, e);
			throw e;

		}
	}

}
