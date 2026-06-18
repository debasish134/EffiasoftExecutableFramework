package JBBackOffice.Masters;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;

public class BackOffice_ZoneMaster  {

	// Header elements
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_btnAdd_CD")
	WebElement btnAdd;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I")
	WebElement txtSearchBox;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1")
	WebElement imgSearchIcon;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0")
	WebElement imgSearchCancelIcon;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefreshImg")
	WebElement btnRefresh;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T")
	WebElement btnSetting;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T")
	WebElement btnExport;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_")
	WebElement btnMisc;

	// Export element
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_")
	WebElement btnExportPDF;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_")
	WebElement btnExportExcelAllColumns;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_")
	WebElement btnExportExcelCurrentView;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_menuExport_DXI0i3_")
	WebElement btnExportXML;

	// Edit & Delete element
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0")
	WebElement editIcon;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1")
	WebElement deleteIcon;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_btnConfirm_CD")
	WebElement btnDeleteYes;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_btnReject_CD")
	WebElement btnDeleteNo;

	// Add entry pop-up - element
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Zone_I")
	WebElement txtZone;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ZoneCode_I")
	WebElement txtZoneCode;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DXCBtn0_CD")
	WebElement btnSave;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DXCBtn1_CD")
	WebElement btnClose;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1")
	WebElement btnPopupClose;

	public BackOffice_ZoneMaster() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Click methods
	public void click_Add_Button() {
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

	public void click_Search_Button() {
		if (imgSearchIcon.isDisplayed()) {
			imgSearchIcon.click();
		} else {
			//fnWriteSteps("Fail", "Search Icon is not displayed");
		}
	}

	public void click_Cancel_Search_Button() {
		if (imgSearchCancelIcon.isDisplayed()) {
			imgSearchCancelIcon.click();
		} else {
			//fnWriteSteps("Fail", "Search cancel button is not displayed");
		}
	}

	public void click_Refresh_Button() {
		if (btnRefresh.isDisplayed()) {
			btnRefresh.click();
		} else {
			//fnWriteSteps("Fail", "Refresh button is not displayed");
		}
	}

	public void click_Setting_Button() {
		if (btnSetting.isDisplayed()) {
			btnSetting.click();
		} else {
			//fnWriteSteps("Fail", "Setting button is not displayed");
		}
	}

	public void click_Export_Button() {
		if (btnExport.isDisplayed()) {
			btnExport.click();
		} else {
			//fnWriteSteps("Fail", "Export button is not displayed");
		}
	}

	public void click_Misc_Button() {
		if (btnMisc.isDisplayed()) {
			btnMisc.click();
		} else {
			//fnWriteSteps("Fail", "Misc button is not displayed");
		}
	}

	public void click_Save_Button() {
		if (btnSave.isDisplayed()) {
			btnSave.click();
		} else {
			//fnWriteSteps("Fail", "Save button is not displayed");
		}
	}

	public void click_Close_Button() {
		if (btnClose.isDisplayed()) {
			btnClose.click();
		} else {
			//fnWriteSteps("Fail", "Close button is not displayed");
		}
	}

	public void click_Popup_Close_Button() {
		if (btnPopupClose.isDisplayed()) {
			btnPopupClose.click();
		} else {
			//fnWriteSteps("Fail", "Popup close button is not displayed");
		}
	}

	// Display status check
	public void check_Element_Display() {
		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Add button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed on screen");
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

	// Enable status check
	public void check_Element_Enable() {
		if (btnAdd.isEnabled()) {
			//fnWriteSteps("Pass", "Add button is enable");
		} else {
			//fnWriteSteps("Fail", "Add button is not enable");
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

	public void fn_Export_Master_Records(String strFormat) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(2);
		switch (strFormat.toLowerCase().trim()) {
		case "pdf": {
			click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportPDF.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "excel all columns": {
			click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelAllColumns.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "excel current view": {
			click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelCurrentView.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "xml": {
			click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportXML.click();
			GenericMethods.fnwait(5);
		}
			break;
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Create_ZoneRecord(String strZone, String strZoneCode) {
		DriverManager.getWebDriver().switchTo().frame(2);
		click_Add_Button();
		GenericMethods.fnwait(5);

		if (txtZone != null) {
			if (txtZone.isDisplayed()) {
				if (txtZone.isEnabled()) {
					txtZone.click();
					GenericMethods.fnwait(1);
					txtZone.sendKeys(strZone);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Zone is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Zone is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Zone can not be null");
		}

		if (txtZoneCode != null) {
			if (txtZone.isDisplayed()) {
				if (txtZone.isEnabled()) {
					txtZone.click();
					GenericMethods.fnwait(1);
					txtZone.sendKeys(strZoneCode);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Zone Code is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Zone Code is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Zone Code can not be null");
		}

		click_Save_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().parentFrame();

	}

}
