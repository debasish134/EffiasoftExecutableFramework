package JBBackOffice.Masters;

import java.io.File;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;


public class BackOffice_DiscountRules  {

	// Elements on AppGrid tool bar
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")
	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnDelete_CD']")
	WebElement btnDelete;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")
	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//img[@id = 'body_ParentGrid_txt_CustomSearch_B1Img']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")
	WebElement btnFilter;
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
	
	@FindBy(xpath = "//span[@title='Excel - Current View']")
	private WebElement btnExportExcelCurrentView;
	
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportXML;

	// Elements Under AppGrid - Filter button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i0_T']")
	WebElement btnFilterActiveRecords;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i1_T']")
	WebElement btnFilterShowALL;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i2_T']")
	WebElement btnFilterAdvanceFilter;

	// Elements under AppGrid - Setting button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i0_T']")
	WebElement btnSettingPersonalization;

	// Elements under AppGrid - Misc button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i0_T']")
	WebElement btnMiscCreateReport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i1_T']")
	WebElement btnMiscViewChangeHistory;

	// Element on Entry Page/pop-up footer buttons
	@FindBy(xpath = "//div[@id = 'body_btnSaveAndClose_CD']")
	WebElement btnSaveAndClose;
	@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'childPopup_HCB-1']")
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
	@FindBy(xpath = "//div[@id = 'body_appConfirm_btnConfirm_CD']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject_CD']")
	WebElement btnDelete_Confirm_No;

	// Add pop-up Elements
	//@FindBy(xpath = "//input[@id = 'body_lookup_RuleTypeCode_callbackFields_txt_TextField_I']")
	@FindBy(css = "#txt_TextField_I")
	WebElement lookupRuleType;
	@FindBy(xpath = "//input[@id = 'body_txt_DiscountName_I']")
	WebElement txtDiscountName;
	@FindBy(xpath = "//input[@id = 'body_txt_PromoCode_I']")
	WebElement txtPromoCode;
	@FindBy(xpath = "//input[@id = 'body_txt_SalesQuantity_I']")
	WebElement txtSalesQuantity;
	@FindBy(xpath = "//textarea [@id = 'body_txt_Description_I']")
	WebElement memoDescription;
	@FindBy(xpath = "//input[@id = 'body_txt_FixedAmount_I']")
	WebElement txtFixedAmount;
	@FindBy(xpath = "//input[@id = 'body_txt_Percentage_I']")
	WebElement txtPercentage;
	@FindBy(xpath = "//input[@id = 'body_txt_MinimumInvoiceAmount_I']")
	WebElement txtMinimumInvoiceAmount;
	@FindBy(xpath = "//input[@id = 'body_txt_MaximumInvoiceAmount_I']")
	WebElement txtMaximumInvoiceAmount;
	@FindBy(xpath = "//label[@id='body_lblActive' and text()='Active']")
	WebElement chkActive;

	public BackOffice_DiscountRules() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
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

	public void Click_Delete_Button() {
		if (btnDelete.isDisplayed()) {
			if (btnDelete.isEnabled()) {
				btnDelete.click();
			} else {
				//fnWriteSteps("Fail", "Delete button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Delete button is not displayed");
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

	public void fn_Search_And_Edit_Record_From_MasterData(String strSearchKeyword) {
		String Maintable_XPath = "//table[@id = 'body_ParentGrid_appGrid_DXMainTable']";
		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 2) == true) {
			btnEdit.click();
		}
	}

	public void fn_Search_And_Delete_Record_From_MasterData(String strSearchKeyword) {
		DriverManager.getWebDriver().switchTo().frame(3);
		String Maintable_XPath = "//table[@id = 'body_ParentGrid_appGrid_DXMainTable']";
		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 2) == true) {
			btnDelete.click();
			GenericMethods.fnwait(2);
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
	}

	// Test Methods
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

		if (btnDelete.isEnabled()) {
			//fnWriteSteps("Pass", "Delete button is enable");
		} else {
			//fnWriteSteps("Fail", "Delete button is not enable");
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

		if (btnDelete.isDisplayed()) {
			//fnWriteSteps("Pass", "Delete button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Delete button is not displayed on screen");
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

	/*public void fn_Export_Master_Records(String strExportFormat) {
		DriverManager.getWebDriver().switchTo().frame(3);
		switch (strExportFormat.toLowerCase().trim()) {
		case "pdf": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportPDF.click();
			GenericMethods.fnwait(5);

			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\DiscountRules.pdf");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in pdf");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in pdf");
			}
		}
			break;
		case "excel all columns": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelAllColumns.click();
			GenericMethods.fnwait(5);

			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\DiscountRules.xlsx");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in excel");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in excel");
			}
		}
			break;
		case "xml": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportXML.click();
			GenericMethods.fnwait(5);

			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\DiscountRules.xml");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in xml");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in xml");
			}
		}
			break;
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}*/
	
	
	
	public void fn_Export_Master_Records(String strExportFormat) {
	    DriverManager.getWebDriver().switchTo().frame(3);
	    String downloadPath = "C:\\Users\\EffiaSoft\\Downloads\\";
	    String expectedFilePrefix = "Discount Rules";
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


	public void fn_Verify_New_DiscountRules_Creation(String strRuleType, String strDiscountName, String strPromoCode,
			String strSalesQuantity, String strDescription, String strFixedAmount, String strPercentage,
			String strMinimumInvoiceAmount, String strMaximumInvoiceAmount, String strChkActiveStatus) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame(0);

		switch (strRuleType.toLowerCase().trim()) {
		case "item":
			GenericMethods.fn_SetDropdownBoxValue(lookupRuleType, strRuleType);
			GenericMethods.fnwait(2);
			GenericMethods.fn_SetTextBoxValue(txtDiscountName, strDiscountName);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(txtPromoCode, strPromoCode);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(txtSalesQuantity, strSalesQuantity);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(memoDescription, strDescription);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(txtFixedAmount, strFixedAmount);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(txtPercentage, strPercentage);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetActionOnCheckBoxTypeField(chkActive, strChkActiveStatus);
			GenericMethods.fnwait(1);
			break;
		case "invoice":
			GenericMethods.fn_SetDropdownBoxValue(lookupRuleType, strRuleType);
			GenericMethods.fnwait(2);
			GenericMethods.fn_SetTextBoxValue(txtDiscountName, strDiscountName);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(txtPromoCode, strPromoCode);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(memoDescription, strDescription);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(txtFixedAmount, strFixedAmount);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetTextBoxValue(txtPercentage, strPercentage);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetDecimalBoxValue(txtMinimumInvoiceAmount, strMinimumInvoiceAmount);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetDecimalBoxValue(txtMaximumInvoiceAmount, strMaximumInvoiceAmount);
			GenericMethods.fnwait(1);
			GenericMethods.fn_SetActionOnCheckBoxTypeField(chkActive, strChkActiveStatus);
			GenericMethods.fnwait(1);
			break;
		}
		GenericMethods.fnwait(2);
		Click_SaveAndClose_Button();
		DriverManager.getWebDriver().switchTo().defaultContent();
		GenericMethods.fnwait(10);
		
		DriverManager.getWebDriver().switchTo().frame(3);

		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strDiscountName,
				"//table[@id = 'body_ParentGrid_appGrid_DXMainTable']", 2) == true) {

			btnEdit.click();
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().switchTo().frame(0);
			GenericMethods.fn_ConditionalWaitForElement("Web", lookupRuleType, 20);
			GenericMethods.fnwait(2);
			switch (lookupRuleType.getAttribute("value").toLowerCase().trim()) {
			case "item":
				GenericMethods.fn_VerifyTextFieldValue(lookupRuleType, strRuleType);
				GenericMethods.fnwait(2);
				GenericMethods.fn_VerifyTextFieldValue(txtDiscountName, strDiscountName);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyTextFieldValue(txtPromoCode, strPromoCode);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyTextFieldValue(txtSalesQuantity, strSalesQuantity);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyTextFieldValue(memoDescription, strDescription);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyDecimalCurrencyFieldValue(txtFixedAmount, strFixedAmount);
				GenericMethods.fnwait(1);
				//GenericMethods.fn_VerifyTextFieldValue(txtPercentage, strPercentage+"%");
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyCheckFieldValueUsingText(chkActive, chkActive, strChkActiveStatus);
				GenericMethods.fnwait(1);
				break;
			case "invoice":
				GenericMethods.fn_VerifyTextFieldValue(lookupRuleType, strRuleType);
				GenericMethods.fnwait(2);
				GenericMethods.fn_VerifyTextFieldValue(txtDiscountName, strDiscountName);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyTextFieldValue(txtPromoCode, strPromoCode);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyTextFieldValue(memoDescription, strDescription);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyDecimalCurrencyFieldValue(txtFixedAmount, strFixedAmount);
				GenericMethods.fnwait(1);
				//GenericMethods.fn_VerifyTextFieldValue(txtPercentage, strPercentage+"%");
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyDecimalCurrencyFieldValue(txtMinimumInvoiceAmount, strMinimumInvoiceAmount);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyDecimalCurrencyFieldValue(txtMaximumInvoiceAmount, strMaximumInvoiceAmount);
				GenericMethods.fnwait(1);
				GenericMethods.fn_VerifyCheckFieldValueUsingText(chkActive, chkActive, strChkActiveStatus);
				GenericMethods.fnwait(1);
				break;
			}
			//TakeScreenshots.fn_take_Screenshot_Web("Loyalty Type created successfully");
			Click_Close_Button();
			GenericMethods.fnwait(5);
			//fnWriteSteps("Pass", "record created successfully");
		} else {
			//fnWriteSteps("Fail", "record did not create");
		}
		//DriverManager.getWebDriver().switchTo().frame(3);
		//DriverManager.getWebDriver().switchTo().parentFrame();
	}

}
