package JBBackOffice.Masters;

import java.io.File;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;

public class BackOffice_MeasurementUnit  {

	// Elements on AppGrid tool bar
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;

	// Elements Under AppGrid - Export button
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']")
	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_T']")
	WebElement btnExportExcelAllColumns;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportExcelCurrentView;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i3_T']")
	WebElement btnExportXML;

	// Elements under AppGrid - Setting button
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0i0_T']")
	WebElement btnSettingSelectColumnsToDisplay;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0i1_T']")
	WebElement btnSettingEnableGrouping;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0i2_T']")
	WebElement btnSettingClearGrouping;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0i3_T']")
	WebElement btnSettingDefaultGrouping;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0i4_T']")
	WebElement btnSettingAdanceFilter;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0i7_T']")
	WebElement btnSettingResetToDefaultList;

	// Elements under AppGrid - Misc button
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0i0_T']")
	WebElement btnMiscCreateReport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0i2_T']")
	WebElement btnMiscViewChangeHistory;

	// Element on Entry Page/pop-up footer buttons
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btnSave;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement btnPopupClose;

	// Element on Footer of Master Page
	@FindBy(xpath = "//span[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPagerBottom_DDB']")
	WebElement lookupPageSize;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPagerBottom_PSP_DXI0_T']")
	WebElement btnPageSize25;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPagerBottom_PSP_DXI1_T']")
	WebElement btnPageSize50;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPagerBottom_PSP_DXI2_T']")
	WebElement btnPageSize75;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPagerBottom_PSP_DXI3_T']")
	WebElement btnPageSize100;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPagerBottom_PSP_DXI4_T']")
	WebElement btnPageSizeAll;

	// Elements on Delete confirmation pop-up
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnConfirm_CD']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id= 'body_parentCallbackPanel_ParentGrid_btnReject_CD']")
	WebElement btnDelete_Confirm_No;

	// Add pop-up Elements
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_UnitCode_I']")
	WebElement txtUnitCode;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Unit_I']")
	WebElement txtUnit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BaseUnitCode_callbackFields_txt_TextField_I']")
	WebElement lookupBaseUnit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Factor_I']")
	WebElement txtFactor;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_UQC_I']")
	WebElement txtUQC;
	@FindBy(xpath = "//span[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_AllowFractionalQuantity_S_D']")
	WebElement chkAllowFractionalQuantity;
	@FindBy(xpath = "//span[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Active_S_D']")
	WebElement chkActive;

	// Edit pop-up Elements
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_UnitCode_0_I']")
	WebElement txtUnitCode_Edit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Unit_0_I']")
	WebElement txtUnit_Edit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BaseUnitCode_0_callbackFields_0_txt_TextField_0_I']")
	WebElement lookupBaseUnit_Edit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Factor_0_I']")
	WebElement txtFactor_Edit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_UQC_0_I']")
	WebElement txtUQC_Edit;
	@FindBy(xpath = "//span[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_AllowFractionalQuantity_0_S_D']")
	WebElement chkAllowFractionalQuantity_Edit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_AllowFractionalQuantity_0_S']")
	WebElement chkAllowFractionalQuantity_EditValue;
	@FindBy(xpath = "//span[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Active_0_S_D']")
	WebElement chkActive_Edit;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Active_0_S']")
	WebElement chkActive_EditValue;

	public BackOffice_MeasurementUnit() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Click methods
	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", txtUnit, 20);
				if (!txtUnit.isDisplayed()) {
					//fnWriteSteps("Fail", "Add button didn't work.");
				}
			} else {
				//fnWriteSteps("Fail", "Add button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed");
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

	public void Click_Save_Button() {
		if (btnSave.isDisplayed()) {
			btnSave.click();
			GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
		} else {
			//fnWriteSteps("Fail", "Save button is not displayed");
		}
	}

	public void Click_Close_Button() {
		if (btnClose.isDisplayed()) {
			btnClose.click();
			GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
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

	public void fn_Search_And_Edit_Record_From_MasterData(String strSearchKeyword) {

		String Maintable_XPath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_Search_And_Edit_Record_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1);

	}

	public void fn_Search_And_Delete_Record_From_MasterData(String strSearchKeyword) {

		DriverManager.getWebDriver().switchTo().frame(3);
		String Maintable_XPath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_Search_And_Delete_Record_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1);

		btnDelete_Confirm_Yes.click();
		GenericMethods.fnwait(10);
		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1) == false) {
			//fnWriteSteps("Pass", "record deleted successfully");
		} else {
			//fnWriteSteps("Fail", "record did not delete");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	//Test Methods
	public void Check_Element_Enable() {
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

	public void Check_Element_Display() {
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
	
	public void fn_Verify_New_MeasurementUnits_Creation(String strUnitCode, String strUnit, String strBaseUnit,
			String strFactor, String strUQC, String strCheckBoxAllowFractionalStatus, String strCheckBoxActiveStatus) {

		DriverManager.getWebDriver().switchTo().frame("INV_MeasurementUnits");
		GenericMethods.fnwait(5);
		Click_Add_Button();
		GenericMethods.fnwait(5);

		GenericMethods.fn_SetTextBoxValue(txtUnitCode, strUnitCode);
		GenericMethods.fnwait(1);

		GenericMethods.fn_SetTextBoxValue(txtUnit, strUnit);
		GenericMethods.fnwait(1);

		if (strBaseUnit != null) {
			GenericMethods.fn_SetDropdownBoxValue(lookupBaseUnit, strBaseUnit);
			GenericMethods.fnwait(2);
		}

		GenericMethods.fn_SetTextBoxValue(txtFactor, strFactor);
		GenericMethods.fnwait(1);

		if (strUQC != null) {
			GenericMethods.fn_SetTextBoxValue(txtUQC, strUQC);
			GenericMethods.fnwait(1);
		}

		GenericMethods.fn_SetActionOnCheckBoxTypeField(chkAllowFractionalQuantity, strCheckBoxAllowFractionalStatus);
		GenericMethods.fnwait(1);

		GenericMethods.fn_SetActionOnCheckBoxTypeField(chkActive, strCheckBoxActiveStatus);
		GenericMethods.fnwait(1);

		Click_Save_Button();
		GenericMethods.fnwait(10);
		GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
		GenericMethods.fnwait(10);

		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strUnitCode,
				"//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']", 1) == true) {
			
			fn_Search_And_Edit_Record_From_MasterData(strUnitCode);

			if (txtUnitCode_Edit.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", txtUnitCode_Edit);
				if (txtUnitCode_Edit.getAttribute("value").toLowerCase().trim().equals(strUnitCode.toLowerCase().trim())) {
					//fnWriteSteps("Pass", "UnitCode field value saved sucessfully");
				} else {
					//fnWriteSteps("Fail", "UnitCode field value is not saved sucessfully");
				}
			} else {
				//fnWriteSteps("Fail", "UnitCode field is not displayed.");
			}

			GenericMethods.fnwait(1);

			if (txtUnit_Edit.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", txtUnit_Edit);
				if (txtUnit_Edit.getAttribute("value").toLowerCase().trim().equals(strUnit.toLowerCase().trim())) {
					//fnWriteSteps("Pass", "Unit field value saved sucessfully");
				} else {
					//fnWriteSteps("Fail", "Unit field value is not saved sucessfully");
				}
			} else {
				//fnWriteSteps("Fail", "Unit field is not displayed.");
			}

			GenericMethods.fnwait(1);

			if (strBaseUnit != null) {
				if (lookupBaseUnit_Edit.isDisplayed()) {
					GenericMethods.fn_WebElement_Highlight("Web", lookupBaseUnit_Edit);
					if (lookupBaseUnit_Edit.getAttribute("value").toLowerCase().trim()
							.equals(strBaseUnit.toLowerCase().trim())) {
						//fnWriteSteps("Pass", "BaseUnit field value saved sucessfully");
					} else {
						//fnWriteSteps("Fail", "BaseUnit field value is not saved sucessfully");
					}
				} else {
					//fnWriteSteps("Fail", "BaseUnit field is not displayed.");
				}
			}

			GenericMethods.fnwait(1);

			if (txtFactor_Edit.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", txtFactor_Edit);
				if (txtFactor_Edit.getAttribute("value").toLowerCase().trim().equals(strFactor.trim()+".000")) {
					//fnWriteSteps("Pass", "Factor field value saved sucessfully");
				} else {
					//fnWriteSteps("Fail", "Factor field value is not saved sucessfully");
				}
			} else {
				//fnWriteSteps("Fail", "Factor field is not displayed.");
			}

			GenericMethods.fnwait(1);

			if (strUQC != null) {
				if (txtUQC_Edit.isDisplayed()) {
					GenericMethods.fn_WebElement_Highlight("Web", txtUQC_Edit);
					if (txtUQC_Edit.getAttribute("value").toLowerCase().trim().equals(strUQC.toLowerCase().trim())) {
						//fnWriteSteps("Pass", "UQC field value saved sucessfully");
					} else {
						//fnWriteSteps("Fail", "UQC field value is not saved sucessfully");
					}
				} else {
					//fnWriteSteps("Fail", "UQC field is not displayed.");
				}
			}

			GenericMethods.fnwait(1);

			if (chkAllowFractionalQuantity_Edit.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", chkAllowFractionalQuantity_Edit);
				String CheckBoxStatusInEditForm = null;
				switch (strCheckBoxAllowFractionalStatus.toLowerCase().trim()) {
				case "check":
					CheckBoxStatusInEditForm = "c";
					break;
				case "uncheck":
					CheckBoxStatusInEditForm = "U";
					break;
				}

				String CheckBoxValue = chkAllowFractionalQuantity_EditValue.getAttribute("value").toLowerCase().trim();
				if (CheckBoxValue.equals(CheckBoxStatusInEditForm)) {
					//fnWriteSteps("Pass", "AllowFractionalQuantity field value saved successfully");
				} else {
					//fnWriteSteps("Fail", "AllowFractionalQuantity field value is not saved successfully");
				}
			} else {
				//fnWriteSteps("Fail", "AllowFractionalQuantity field is not displayed.");
			}

			GenericMethods.fnwait(1);

			if (chkActive_Edit.isDisplayed()) {
				GenericMethods.fn_WebElement_Highlight("Web", chkActive_Edit);
				String CheckBoxStatusInEditForm = null;
				switch (strCheckBoxActiveStatus.toLowerCase().trim()) {
				case "check":
					CheckBoxStatusInEditForm = "c";
					break;
				case "uncheck":
					CheckBoxStatusInEditForm = "U";
					break;
				}

				String CheckBoxValue = chkActive_EditValue.getAttribute("value").toLowerCase().trim();
				if (CheckBoxValue.equals(CheckBoxStatusInEditForm)) {
					//fnWriteSteps("Pass", "Active field value saved successfully");
				} else {
					//fnWriteSteps("Fail", "Active field value is not saved successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Active field is not displayed.");
			}

			GenericMethods.fnwait(5);
			Click_Close_Button();
			GenericMethods.fnwait(10);
			
			//fnWriteSteps("Pass", "record created successfully");
		} else {
			//fnWriteSteps("Fail", "record did not create");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Export_Master_Records(String strExportFormat) {
	    DriverManager.getWebDriver().switchTo().frame(3);
	    String downloadPath = "C:\\Users\\EffiaSoft\\Downloads\\";
	    String expectedFilePrefix = "Measurement Units";
	    String fileExtension = "";
	    
	    switch (strExportFormat.toLowerCase().trim()) {
	        case "pdf":
	            Click_Export_Button();
	            GenericMethods.fnwait(2);
	            btnExportPDF.click();
	            fileExtension = ".pdf";
	            break;

	        case "excel all columns":
	            Click_Export_Button();
	            GenericMethods.fnwait(2);
	            btnExportExcelAllColumns.click();
	            fileExtension = ".xlsx";
	            break;

	        case "excel current view":
	            Click_Export_Button();
	            GenericMethods.fnwait(2);
	            btnExportExcelCurrentView.click();
	            fileExtension = ".xlsx";
	            break;

	        case "xml":
	            Click_Export_Button();
	            GenericMethods.fnwait(2);
	            btnExportXML.click();
	            fileExtension = ".xml";
	            break;
	    }

	    GenericMethods.fnwait(5); // Wait for download to complete

	    boolean fileFound = false;
	    File folder = new File(downloadPath);
	    File[] files = folder.listFiles();

	    if (files != null) {
	        for (File file : files) {
	            if (file.getName().startsWith(expectedFilePrefix) && file.getName().endsWith(fileExtension)) {
	                fileFound = true;
	                break;
	            }
	        }
	    }

	    if (fileFound) {
	        //fnWriteSteps("Pass", "Master records have been exported in " + strExportFormat);
	    } else {
	        //fnWriteSteps("Fail", "Master records have NOT been exported in " + strExportFormat);
	    }

	    DriverManager.getWebDriver().switchTo().parentFrame();
	}
}
