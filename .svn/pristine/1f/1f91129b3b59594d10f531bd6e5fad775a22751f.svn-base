package JBBackOffice.Masters;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.DriverManager;

public class BackOffice_ReferralRules  {

	// Elements on AppGrid tool bar
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd_CD']")	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnDelete_CD']")	WebElement btnDelete;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnRefresh_CD']")	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")	WebElement btnMisc;

	// Elements Under AppGrid - Export button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i0_T']")	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i0_T']")	WebElement btnExportExcel;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i2_T']")	WebElement btnExportXML;

	// Elements Under AppGrid - Filter button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i0_T']")	WebElement btnFilterAdvanceFilter;

	// Elements under AppGrid - Setting button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0i0_T']")	WebElement btnSettingPersonalization;

	// Elements under AppGrid - Misc button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i0_T']")	WebElement btnMiscCreateReport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0i1_T']")	WebElement btnMiscViewChangeHistory;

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
	@FindBy(xpath = "//div[@id='body_headerDiv']//div[@id='body_div_StartDate']//div[@class='control']//table[@id='body_date_StartDate_ET']//td[@class='dxic']//input")	WebElement dteStartDate;
	@FindBy(xpath = "//div[@id='body_headerDiv']//div[@id='body_div_EndDate']//div[@class='control']//table[@id='body_date_EndDate']//td[@class='dxic']//input")	WebElement dteEndDate;
	@FindBy(xpath = "//input[@id = 'body_txt_ReferralEarnedAmount_I']")	WebElement txtReferralEarnedAmount;
	@FindBy(xpath = "//input[@id = 'body_txt_RefereeEarnedAmount_I']")	WebElement txtRefereeEarnedAmount;
	@FindBy(xpath = "//input[@id = 'body_lookup_UserOrgBranchID_callbackFields_txt_TextField_I']")	WebElement lookupUserBranch;
	@FindBy(xpath = "//input[@id = 'body_lookup_CountryCode_callbackFields_txt_TextField_I']")	WebElement lookupCountry;
	@FindBy(xpath = "//input[@id = 'body_lookup_RegionID_callbackFields_txt_TextField_I']")	WebElement lookupRegion;
	@FindBy(xpath = "//input[@id = 'body_lookup_StateID_I']")	WebElement lookupState;
	@FindBy(xpath = "//input[@id = 'body_lookup_CityID_I']")	WebElement lookupCity;

	public BackOffice_ReferralRules() {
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

	/*
	 * @Param: pdf, excel, xml
	 */
	public void fn_Export_Master_Records(String strFormat) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(3);
		switch (strFormat.toLowerCase().trim()) {
		case "pdf": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportPDF.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "excel": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcel.click();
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

	public void fn_Search_And_Delete_Record(String strSearchKeyword) {

		DriverManager.getWebDriver().switchTo().frame(3);

		txtSearchBox.click();
		GenericMethods.fnwait(1);
		txtSearchBox.clear();
		GenericMethods.fnwait(1);
		txtSearchBox.sendKeys(strSearchKeyword);

		GenericMethods.fnwait(5);
		imgSearchIcon.click();

		GenericMethods.fnwait(5);

		// finding the main table which contains all rows
		WebElement TableElement = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		// Creating array of all rows present under main table for running loop.
		List<WebElement> arrayTableRow = TableElement.findElements(By.tagName("tr"));

		// Running a loop for finding the row in which expected value is present.
		for (int RowNum = 1; RowNum <= arrayTableRow.size(); RowNum++) {

			// finding out the element for each loop for first column.
			WebElement rowColumnElement = TableElement.findElement(
					By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[" + RowNum + "]//td[6]"));

			if (rowColumnElement.getText() != null) {
				// Comparing the found element text with expected value.
				if (rowColumnElement.getText().toLowerCase().equals(strSearchKeyword.toLowerCase().trim())) {
					rowColumnElement.click();
					btnDelete.click();// Performing 'click' action on row wise delete button element.
					GenericMethods.fnwait(5);// Waiting for delete confirmation message to appear.
					btnDeleteYesXpath.click();// Performing 'Yes' action from delete confirmation message.
					GenericMethods.fnwait(10);// Waiting to get back to master page.
				}
			}
		}

		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Search_And_Edit_Record(String strSearchKeyword) {

		txtSearchBox.click();
		GenericMethods.fnwait(1);
		txtSearchBox.clear();
		GenericMethods.fnwait(1);
		txtSearchBox.sendKeys(strSearchKeyword);

		GenericMethods.fnwait(5);
		imgSearchIcon.click();
		GenericMethods.fnwait(5);

		// find the table
		WebElement TableElement = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		List<WebElement> arrayTableRow = TableElement.findElements(By.tagName("tr"));

		for (int RowNum = 1; RowNum <= arrayTableRow.size(); RowNum++) {
			WebElement rowColumnElement = TableElement.findElement(
					By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[" + RowNum + "]//td[6]"));

			if (rowColumnElement.getText().toLowerCase().equals(strSearchKeyword.toLowerCase().trim())) {

				rowColumnElement.click();

				btnEdit.click();

				GenericMethods.fnwait(10);
			}
		}
	}
	
	public void fn_Edit_Any_Record() {

		GenericMethods.fnwait(5);

		WebElement TableElement = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		WebElement rowColumnElement = TableElement
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[1]"));

		rowColumnElement.click();
		btnEdit.click();
		GenericMethods.fnwait(5);
	}
	
	public void fn_Delete_Any_Record() {

		DriverManager.getWebDriver().switchTo().frame(3);

		GenericMethods.fnwait(5);

		WebElement TableElement = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		WebElement rowColumnElement = TableElement
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[1]"));

		rowColumnElement.click();
		btnDelete.click();
		GenericMethods.fnwait(5);
		btnDeleteYesXpath.click();
		GenericMethods.fnwait(10);

		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Create_Referral_Rules(String strStartDate, String strEndDate, String strReferralEarnedAmount,
			String strRefereeEarnedAmount, String strCountry, String strRegion, String strState, String strCity) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame(0);

		if (strEndDate != null) {
			if (dteEndDate.isDisplayed()) {
				if (dteEndDate.isEnabled()) {					
					GenericMethods.fn_ConditionalWaitForElement("Web", dteEndDate, 10);
					GenericMethods.fn_SetTextBoxValue(dteEndDate, strEndDate);
				} else {
					//fnWriteSteps("Fail", "EndDate field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "EndDate field is not displayed.");
			}
		}
		
		
		if (strStartDate != null) {
			if (dteStartDate.isDisplayed()) {
				if (dteStartDate.isEnabled()) {
					GenericMethods.fn_ConditionalWaitForElement("Web", dteStartDate, 10);
					GenericMethods.fn_SetTextBoxValue(dteStartDate, strStartDate);
				} else {
					//fnWriteSteps("Fail", "StartDate field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "StartDate field is not displayed.");
			}
		}

	
		
		if (strReferralEarnedAmount != null) {
			if (txtReferralEarnedAmount.isDisplayed()) {
				if (txtReferralEarnedAmount.isEnabled()) {
					txtReferralEarnedAmount.clear();
					GenericMethods.fnwait(1);
					txtReferralEarnedAmount.click();
					GenericMethods.fnwait(1);
					txtReferralEarnedAmount.sendKeys(strReferralEarnedAmount);
				} else {
					//fnWriteSteps("Fail", "ReferralEarnedAmount field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "ReferralEarnedAmount field is not displayed.");
			}
		}
		
		if (strRefereeEarnedAmount != null) {
			if (txtRefereeEarnedAmount.isDisplayed()) {
				if (txtRefereeEarnedAmount.isEnabled()) {
					txtRefereeEarnedAmount.clear();
					GenericMethods.fnwait(1);
					txtRefereeEarnedAmount.click();
					GenericMethods.fnwait(1);
					txtRefereeEarnedAmount.sendKeys(strRefereeEarnedAmount);
				} else {
					//fnWriteSteps("Fail", "RefereeEarnedAmount field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "RefereeEarnedAmount field is not displayed.");
			}
		}

		if (strCountry != null) {
			if (lookupCountry.isDisplayed()) {
				if (lookupCountry.isEnabled()) {
					lookupCountry.click();
					GenericMethods.fnwait(1);
					lookupCountry.clear();
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(strCountry);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Country field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "Country field is not displayed.");
			}
		}

		if (strRegion != null) {
			if (lookupRegion.isDisplayed()) {
				if (lookupRegion.isEnabled()) {
					lookupRegion.click();
					GenericMethods.fnwait(1);
					lookupRegion.clear();
					GenericMethods.fnwait(1);
					lookupRegion.sendKeys(strRegion);
					GenericMethods.fnwait(1);
					lookupRegion.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupRegion.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupRegion.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Region field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "Region field is not displayed.");
			}
		}

		if (strState != null) {
			if (lookupState.isDisplayed()) {
				if (lookupState.isEnabled()) {
					lookupState.click();
					GenericMethods.fnwait(1);
					lookupState.clear();
					GenericMethods.fnwait(1);
					lookupState.sendKeys(strState);
					GenericMethods.fnwait(1);
					lookupState.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupState.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupState.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "State field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "State field is not displayed.");
			}
		}

		if (strCity != null) {
			if (lookupCity.isDisplayed()) {
				if (lookupCity.isEnabled()) {
					lookupCity.click();
					GenericMethods.fnwait(1);
					lookupCity.clear();
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(strCity);
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "City field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "City field is not displayed.");
			}
		}

		GenericMethods.fnwait(2);
		Click_SaveAndClose_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame(3);

		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Referral Rule created.");
		} else {
			//fnWriteSteps("Pass", "Referral Rule didn't create.");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	public void fn_Create_Multiple_Referral_Rules(int StartExcelRowNumber, int NumberOfRecords) {

		for (int RowCnt = StartExcelRowNumber; RowCnt < (StartExcelRowNumber + NumberOfRecords); RowCnt++) {

			String strStartDate = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 0);
			String strEndDate = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 1);
			String strReferralEarnedAmount = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 2);
			String strRefereeEarnedAmount = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 3);
			String strCountry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 4);
			String strRegion = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 5);
			String strState = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 6);
			String strCity = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Referral Rules", RowCnt, 7);

			fn_Create_Referral_Rules(strStartDate, strEndDate, strReferralEarnedAmount, strRefereeEarnedAmount,
					strCountry, strRegion, strState, strCity);
		}
	}
	
}
