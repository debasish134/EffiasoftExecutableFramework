package JBBackOffice.Masters;

import java.io.File;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;

public class BackOffice_CustomerSegments  {
	// Elements on AppGrid tool bar
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")
	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;

	// Elements Under AppGrid - Export button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i0_T']")
	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i1_T']")
	WebElement btnExportExcelAllColumns;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportExcelCurrentView;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i3_T']")
	WebElement btnExportXML;

	// Elements under AppGrid - Setting button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i0_T']")
	WebElement btnSettingSelectColumnsToDisplay;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i1_T']")
	WebElement btnSettingEnableGrouping;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i2_T']")
	WebElement btnSettingClearGrouping;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i3_T']")
	WebElement btnSettingDefaultGrouping;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i4_T']")
	WebElement btnSettingAdanceFilter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i7_T']")
	WebElement btnSettingResetToDefaultList;

	// Elements under AppGrid - Misc button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i0_T']")
	WebElement btnMiscCreateReport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i1_T']")
	WebElement btnMiscViewChangeHistory;

	// Element on Entry Page/pop-up footer buttons
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btnSave;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement btnPopupClose;

	// Element on Footer of Master Page
	@FindBy(xpath = "//span[@id = 'body_ParentGrid_appGrid_DXPagerBottom_DDB']")
	WebElement lookupPageSize;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI0_T']")
	WebElement btnPageSize25;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI1_T']")
	WebElement btnPageSize50;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI2_T']")
	WebElement btnPageSize75;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI3_T']")
	WebElement btnPageSize100;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPagerBottom_PSP_DXI4_T']")
	WebElement btnPageSizeAll;

	// Elements on Delete confirmation pop-up
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnConfirm_CD']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject_CD']")
	WebElement btnDelete_Confirm_No;

	// Add pop-up Elements
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_Segment_I']")
	WebElement txtSegment;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_BusinessType_callbackFields_txt_TextField_I']")
	WebElement lookupBusinessType;

	// Edit pop-up Elements
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_ef0_Segment_0_I']")
	WebElement txtSegment_Edit;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_ef0_BusinessType_0_callbackFields_0_txt_TextField_0_I']")
	WebElement lookupBusinessType_Edit;

	public BackOffice_CustomerSegments() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", txtSegment, 20);
				if (!txtSegment.isDisplayed()) {
					//fnWriteSteps("Fail", "Add button did not work");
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
		} else {
			//fnWriteSteps("Fail", "Save button is not displayed");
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

	public void fn_Search_And_Edit_Record_From_MasterData(String strSearchKeyword) {
		String Maintable_XPath = "//table[@id = 'body_ParentGrid_appGrid_DXMainTable']";
		GenericMethods.fn_Search_And_Edit_Record_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1);
	}

	public void fn_Search_And_Delete_Record_From_MasterData(String strSearchKeyword) {

		DriverManager.getWebDriver().switchTo().frame(3);
		String Maintable_XPath = "//table[@id = 'body_ParentGrid_appGrid_DXMainTable']";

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

	// TestMethod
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

	public void fn_Verify_New_CustomerSegment_Creation(String strSegment, String strBusinessType) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();
		GenericMethods.fnwait(5);

		if (strSegment != null) {
			GenericMethods.fn_SetTextBoxValue(txtSegment, strSegment);
		}

		if (strBusinessType != null) {
			GenericMethods.fn_SetDropdownBoxValue(lookupBusinessType, strBusinessType);
		}

		GenericMethods.fnwait(2);
		Click_Save_Button();
		GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
		GenericMethods.fnwait(10);

		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strSegment,
				"//table[@id = 'body_ParentGrid_appGrid_DXMainTable']", 1) == true) {
			
			fn_Search_And_Edit_Record_From_MasterData(strSegment);
			
			if (txtSegment_Edit.isDisplayed()) {
				if (txtSegment_Edit.isEnabled()) {
					if (txtSegment_Edit.getAttribute("value").toLowerCase().trim()
							.equals(strSegment.toLowerCase().trim())) {
						//fnWriteSteps("Pass", "Segment field value saved sucessfully");
					} else {
						//fnWriteSteps("Fail", "Segment field value is not saved sucessfully");
					}
				} else {
					//fnWriteSteps("Fail", "Segment field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "Segment field is not displayed.");
			}

			if (strBusinessType != null) {
				if (lookupBusinessType_Edit.isDisplayed()) {
					if (lookupBusinessType_Edit.isEnabled()) {
						if (lookupBusinessType_Edit.getAttribute("value").toLowerCase().trim()
								.equals(strBusinessType.toLowerCase().trim())) {
							//fnWriteSteps("Pass", "BusinessType field value saved sucessfully");
						} else {
							//fnWriteSteps("Fail", "BusinessType field value is not saved sucessfully");
						}
					} else {
						//fnWriteSteps("Fail", "BusinessType field is not enabled.");
					}
				} else {
					//fnWriteSteps("Fail", "BusinessType field is not displayed.");
				}
			}
			
			//fnWriteSteps("Pass", "record created successfully");
		} else {
			//fnWriteSteps("Fail", "record did not create");
		}

		GenericMethods.fnwait(2);
		Click_Close_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Export_Master_Records(String strExportFormat) {
	    DriverManager.getWebDriver().switchTo().frame(3);
	    String downloadPath = "C:\\Users\\EffiaSoft\\Downloads\\";
	    String expectedFilePrefix = "Customer Segments";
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
