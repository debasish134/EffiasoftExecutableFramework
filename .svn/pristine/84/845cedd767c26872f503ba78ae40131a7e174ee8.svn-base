package webPages.Master.VariantMasters;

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
import webPages.Master.ProductCategories.ProductCategoryCreationPage;

public class VariantMasterListPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	//For variant option name
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_btnAdd_CD")
	WebElement optBtnAdd;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_txt_CustomSearch_I")
	WebElement optTxtSearchBox;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_txt_CustomSearch_B1")
	WebElement optImgSearchIcon;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_txt_CustomSearch_B0")
	WebElement optImgSearchCancelIcon;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_refreshCallback_btnRefresh_CD")
	WebElement optBtnRefresh;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_menuSettings_DXI0_")
	WebElement optBtnSetting;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_menuExport_DXI0_T")
	WebElement optBtnExport;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXCBtn0")
	WebElement optBtnEdit;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXEmptyRow")
	WebElement optGridEmptyRow;

    //Record Delete Element
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXCBtn1")
	WebElement optBtnDelete;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnConfirm")
	WebElement optBtnDelete_Confirm_Yes;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnReject")
	WebElement optBtnDelete_Confirm_No;

	// Export element
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_menuExport_DXI0i0_")
	WebElement optBtnExportPDF;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_menuExport_DXI0i1_")
	WebElement optBtnExportExcelAllColumns;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_menuExport_DXI0i2_")
	WebElement optBtnExportExcelCurrentView;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_menuExport_DXI0i3_")
	WebElement optBtnExportXML;
	
	
	//For variant option value
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnAdd_CD")
	WebElement valBtnAdd;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_txt_CustomSearch_I")
	WebElement valTxtSearchBox;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_txt_CustomSearch_B1")
	WebElement valImgSearchIcon;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_txt_CustomSearch_B0")
	WebElement valImgSearchCancelIcon;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_refreshCallback_btnRefresh_CD")
	WebElement valBtnRefresh;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuSettings_DXI0_T")
	WebElement valBtnSetting;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuExport_DXI0_T")
	WebElement valBtnExport;

    //Record Delete option value Element
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXCBtn0")
	WebElement valBtnDelete;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnConfirm_I")
	WebElement valBtnDelete_Confirm_Yes;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnReject_I")
	WebElement valBtnDelete_Confirm_No;

	// Export element
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuExport_DXI0i0_")
	WebElement valBtnExportPDF;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuExport_DXI0i1_")
	WebElement valBtnExportExcelAllColumns;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuExport_DXI0i2_")
	WebElement valBtnExportExcelCurrentView;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuExport_DXI0i3_")
	WebElement valBtnExportXML;
	
	@FindBy(xpath="//tr[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXDataRow0']")
	private WebElement searchedVariantOption;
	
	// Created By Deepshikha 24-03-2026
	public VariantMasterListPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Created By Deepshikha 24-03-2026
	public void clickOnAddButton() {

		try {

			GenericMethods.fn_WebElement_Highlight("Web", optBtnAdd);
			clickCustom(optBtnAdd, "Add new", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(VariantMasterListPage.class).info(CLASS_NAME + "-" + "successfully clicked Add icon");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click Add icon", e);
			throw e;
		}

	}
	// Created By Deepshikha 24-03-2026
	public void enteredDataIntoSearchBar(String optname) {
		
		try {
			GenericMethods.fn_WebElement_Highlight("Web", optTxtSearchBox);
			sendKeys(optTxtSearchBox, "entering data into searchbar", optname, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(VariantMasterListPage.class).info(CLASS_NAME +"-"+ "successfully clicked Add icon");
		}catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter data into search bar", e);
			throw e;
	}
}
		public void clickOnSearchButton() {

			try {
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				GenericMethods.fn_WebElement_Highlight("Web", optImgSearchIcon);
				clickCustom(optImgSearchIcon, "search icon", TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(VariantMasterListPage.class).info(CLASS_NAME + "-" + "successfully clicked search icon");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click search icon", e);
				throw e;
			}

		}
		public void validateCreatedOptionName(String expectedOptName) {
			
			try {
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				GenericMethods.fn_WebElement_Highlight("Web", searchedVariantOption);

				String actual = getElementText(searchedVariantOption, DriverManager.getWebDriver(), TIMEOUT);
				Assert.assertEquals(actual, expectedOptName);

				BaseTest.getLogger(ProductCategoryCreationPage.class)
						.info(CLASS_NAME + "-" + "successfully verified Variant option name");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify variant option name ", e);
				throw e;
			}
			
			
		}
		// Created By Deepshikha 24-03-2026
		public void clearSearchPath() {
			try {
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				clearCustom(optTxtSearchBox, "clearingthesearchbox",TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "successfully cleared search");
				
			}catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to clear search ", e);
				throw e;

} 
		}
		// Created By Deepshikha 27-03-2026
		public void clickOnEditBtnOptionname() {
			try {

				GenericMethods.fn_WebElement_Highlight("Web", optBtnAdd);
				clickCustom(optBtnEdit, "Add new", TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(VariantMasterListPage.class).info(CLASS_NAME + "-" + "successfully clicked edit icon");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click edit icon", e);
				throw e;
			}
		}
		
		// Created By Deepshikha 27-03-2026
		public void clickOnDeleteButton() {
			try {
			GenericMethods.fn_WebElement_Highlight("Web", optBtnDelete);
			clickCustom(optBtnDelete, "deletingthevariantoption", TIMEOUT, DriverManager.getWebDriver());
			clickCustom(optBtnDelete_Confirm_Yes, "variantoptionnamedeleted", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(VariantMasterListPage.class).info(CLASS_NAME + "-" + "successfully deleted option name");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to delete option name", e);
			throw e;
		}
	}
		
		// Created By Deepshikha 27-03-2026
		public void variantOptionNameValidationAfterDelete(String expectedOtpname, boolean shouldExist) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By variantLocator = By.xpath("//div[@text='" + expectedOtpname  + "']");

	            List<WebElement> elements = DriverManager.getWebDriver().findElements(variantLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getElementText(elements.get(0), DriverManager.getWebDriver(), TIMEOUT);
	                    Assert.assertEquals(actualText, expectedOtpname, "Brand name mismatch after creation!");
	                    BaseTest.getLogger(BO_BrandListPage.class)
	                            .info(CLASS_NAME + " - Brand '" + expectedOtpname + "' is displayed as expected.");
	                } else {
	                    Assert.fail("Brand '" + expectedOtpname + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(BO_BrandListPage.class)
	                            .info(CLASS_NAME + " - Brand '" + expectedOtpname + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Brand '" + expectedOtpname + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + expectedOtpname, e);
	            throw e;
	        }				
	}			
		
}
