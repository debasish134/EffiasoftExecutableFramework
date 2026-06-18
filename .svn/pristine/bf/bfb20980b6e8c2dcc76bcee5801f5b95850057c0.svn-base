package JBBackOffice.Masters;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;

public class BackOffice_TaxRates  {

	// Elements on AppGrid tool bar
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd_CD']")	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")	WebElement btnEdit;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_refreshCallback_btnRefresh_CD']")	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")	WebElement btnMisc;

	// Elements Under AppGrid - Export button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i0_T']")	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i1_T']")	WebElement btnExportExcelAllColumns;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i2_T']")	WebElement btnExportExcelCurrentView;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i3_T']")	WebElement btnExportXML;

	// Elements Under AppGrid - Filter button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i0_T']")	WebElement btnFilterActiveRecords;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i1_T']")	WebElement btnFilterShowAll;

	// Elements under AppGrid - Setting button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i0_T']")	WebElement btnSettingSelectColumnToDisplay;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i1_T']")	WebElement btnSettingEnableGrouping;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i2_T']")	WebElement btnSettingClearGrouping;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i3_T']")	WebElement btnSettingDefaultGrouping;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i4_T']")	WebElement btnSettingAdvanceFilters;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i7_T']")	WebElement btnSettingResetToDefaultView;
	
	// Elements under AppGrid - Misc button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i0_T']")	WebElement btnMiscCreateReport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i2_T']")	WebElement btnMiscViewChangeHistory;

	// Element on Entry Page/pop-up footer buttons
	@FindBy(xpath = "//div[@id = 'body_btnSaveAndClose_CD']")	WebElement btnSaveAndClose;
	@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'childPopup_HCB-1']")	WebElement btnPopupClose;

	// Element on Footer of Master Page
	@FindBy(xpath = "//span[@id = 'body_ParentGrid_appGrid_DXPagerBottom_DDB']")	WebElement lookupPageSize;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI0_T']")	WebElement btnPageSize25;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI1_T']")	WebElement btnPageSize50;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI2_T']")	WebElement btnPageSize75;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI3_T']")	WebElement btnPageSize100;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI4_T']")	WebElement btnPageSizeAll;

	// Elements on Delete confirmation pop-up
	@FindBy(xpath = "//div[@id = 'body_appConfirm_btnConfirm_CD']")	WebElement btnDeleteYesXpath;
	@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject_CD']")	WebElement btnDeleteNoXpath;

	// Add/Edit pop-up Elements
	@FindBy(xpath = "//input[@id = 'body_txt_TaxName_I']")	WebElement txtTaxName;
	@FindBy(xpath = "//input[@id = 'body_lookup_TaxType_callbackFields_txt_TextField_I']")	WebElement txtTaxRate;
	@FindBy(xpath = "//input[@id = 'body_txt_TaxRate_I']")	WebElement lookupIssuedToCustomer;
	@FindBy(xpath = "//textarea[@id = 'body_txt_Description_I']")	WebElement memoDescription;
	@FindBy(xpath = "//input[@id = 'body_lookup_GLCode_callbackFields_txt_TextField_I']")	WebElement lookupLedger;
	@FindBy(xpath = "//span[@id = 'body_chk_Returnable_S_D']")	WebElement chkReturnable;
	@FindBy(xpath = "//input[@id = 'body_txt_ReturnRate_I']")	WebElement txtReturnRate;
	@FindBy(xpath = "//span[@id = 'body_chk_Active_S_D']")	WebElement chkActive;
	
	public BackOffice_TaxRates() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Enable status check
	public void Check_Element_Enable() {
		if (btnAdd.isEnabled()) {
			//fnWriteSteps("Pass", "Add button is enable");
		} else {
			//fnWriteSteps("Fail", "Add button is not enable");
		}

		if (btnEdit.isEnabled()) {
			//fnWriteSteps("Pass", "Edit button is enable");
		} else {
			//fnWriteSteps("Fail", "Edit button is not enable");
		}

		if (txtSearchBox.isEnabled()) {
			//fnWriteSteps("Pass", "Search field is enable");
		} else {
			//fnWriteSteps("Fail", "Search field is not enable");
		}

		if (imgSearchIcon.isEnabled()) {
			//fnWriteSteps("Pass", "Search Button is enable");
		} else {
			//fnWriteSteps("Fail", "Search Button is not enable");
		}

		if (imgSearchCancelIcon.isEnabled()) {
			//fnWriteSteps("Pass", "Search Cancellation button is enable");
		} else {
			//fnWriteSteps("Fail", "Search Cancellation button is not enable");
		}

		if (btnRefresh.isEnabled()) {
			//fnWriteSteps("Pass", "Refresh button is enable");
		} else {
			//fnWriteSteps("Fail", "Refresh button is not enable");
		}

		if (btnFilter.isEnabled()) {
			//fnWriteSteps("Pass", "Filter button is enable");
		} else {
			//fnWriteSteps("Fail", "Filter button is not enable");
		}

		if (btnSetting.isEnabled()) {
			//fnWriteSteps("Pass", "Setting button is enable");
		} else {
			//fnWriteSteps("Fail", "Setting button is not enable");
		}

		if (btnExport.isEnabled()) {
			//fnWriteSteps("Pass", "Export button is enable");
		} else {
			//fnWriteSteps("Fail", "Export button is not enable");
		}

		if (btnMisc.isEnabled()) {
			//fnWriteSteps("Pass", "Misc button is enable");
		} else {
			//fnWriteSteps("Fail", "Misc button is not enable");
		}
	}

	// Display status check
	public void Check_Element_Display() {
		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Add button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed on screen");
		}

		if (btnEdit.isDisplayed()) {
			//fnWriteSteps("Pass", "Edit button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Edit button is not displayed on screen");
		}

		if (txtSearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search field is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Search field is not displayed on screen");
		}

		if (imgSearchIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Search Button is not displayed on screen");
		}

		if (imgSearchCancelIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Cancellation button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Search Cancellation button is not displayed on screen");
		}

		if (btnRefresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Refresh button is not displayed on screen");
		}

		if (btnFilter.isDisplayed()) {
			//fnWriteSteps("Pass", "Filter button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Filter button is not displayed on screen");
		}

		if (btnSetting.isDisplayed()) {
			//fnWriteSteps("Pass", "Setting button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Setting button is not displayed on screen");
		}

		if (btnExport.isDisplayed()) {
			//fnWriteSteps("Pass", "Export button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Export button is not displayed on screen");
		}

		if (btnMisc.isDisplayed()) {
			//fnWriteSteps("Pass", "Misc button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Misc button is not displayed on screen");
		}
	}

	// Click methods
	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
			} else {
				//fnWriteSteps("Fail", "Add button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed");
		}
	}

	public void Click_Edit_Button() {
		if (btnEdit.isDisplayed()) {
			if (btnEdit.isEnabled()) {
				btnEdit.click();
			} else {
				//fnWriteSteps("Fail", "Edit button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Edit button is not displayed");
		}
	}

	public void Click_Search_Button() {
		if (imgSearchIcon.isDisplayed()) {
			imgSearchIcon.click();
		} else {
			//fnWriteSteps("Fail", "Search Icon is not displayed");
		}
	}

	public void Click_Cancel_Search_Button() {
		if (imgSearchCancelIcon.isDisplayed()) {
			imgSearchCancelIcon.click();
		} else {
			//fnWriteSteps("Fail", "Search cancel button is not displayed");
		}
	}

	public void Click_Refresh_Button() {
		if (btnRefresh.isDisplayed()) {
			btnRefresh.click();
		} else {
			//fnWriteSteps("Fail", "Refresh button is not displayed");
		}
	}

	public void Click_Filter_Button() {
		if (btnFilter.isDisplayed()) {
			btnFilter.click();
		} else {
			//fnWriteSteps("Fail", "Filter button is not displayed");
		}
	}

	public void Click_Setting_Button() {
		if (btnSetting.isDisplayed()) {
			btnSetting.click();
		} else {
			//fnWriteSteps("Fail", "Setting button is not displayed");
		}
	}

	public void Click_Export_Button() {
		if (btnExport.isDisplayed()) {
			btnExport.click();
		} else {
			//fnWriteSteps("Fail", "Export button is not displayed");
		}
	}

	public void Click_Misc_Button() {
		if (btnMisc.isDisplayed()) {
			btnMisc.click();
		} else {
			//fnWriteSteps("Fail", "Misc button is not displayed");
		}
	}

	public void Click_SaveAndClose_Button() {
		if (btnSaveAndClose.isDisplayed()) {
			btnSaveAndClose.click();
		} else {
			//fnWriteSteps("Fail", "SaveAndClose button is not displayed");
		}
	}

	public void Click_Close_Button() {
		if (btnClose.isDisplayed()) {
			btnClose.click();
		} else {
			//fnWriteSteps("Fail", "Close button is not displayed");
		}
	}

	public void Click_Popup_Close_Button() {
		if (btnPopupClose.isDisplayed()) {
			btnPopupClose.click();
		} else {
			//fnWriteSteps("Fail", "Popup close button is not displayed");
		}
	}

	/*
	 * @Param: pdf, excel, xml
	 */
	public void fn_Export_Master_Records(String strFormat) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(2);
		switch (strFormat.toLowerCase().trim()) {
		case "pdf": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportPDF.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "excelallcolumns": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelAllColumns.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "excelcurrentview": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelCurrentView.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "xml": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportXML.click();
			GenericMethods.fnwait(5);
		}
			break;
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

}
