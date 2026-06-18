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

public class BackOffice_LoyaltyRules {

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
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnRefresh_CD']")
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
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i0_T']")
	WebElement btnExportExcel;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportXML;

	// Elements Under AppGrid - Filter button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i0_T']")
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
	WebElement btnDeleteYesXpath;
	@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject_CD']")
	WebElement btnDeleteNoXpath;

	// Add/Edit pop-up Elements
	@FindBy(xpath = "//input[@id = 'body_lookup_LoyaltyTypeID_callbackFields_txt_TextField_I']")
	WebElement lookupLoyaltyType;
	@FindBy(xpath = "//input[@id = 'body_lookup_CountryCode_callbackFields_txt_TextField_I']")
	WebElement lookupCountry;
	@FindBy(xpath = "//input[@id = 'body_lookup_RegionID_callbackFields_txt_TextField_I']")
	WebElement lookupRegion;
	@FindBy(xpath = "//input[@id = 'body_lookup_StateID_I']")
	WebElement lookupState;
	@FindBy(xpath = "//input[@id = 'body_lookup_CityID_I']")
	WebElement lookupCity;
	@FindBy(xpath = "//input[@id = 'body_txt_ValidForDays_I']")
	WebElement txtValidForDays;
	@FindBy(xpath = "//input[@id = 'body_date_ValidityDate_I']")
	WebElement dteValidityDate;
	@FindBy(xpath = "//input[@id = 'body_date_StartDateTime_I']")
	WebElement dteStartDateTime;
	@FindBy(xpath = "//input[@id = 'body_date_EndDateTime_I']")
	WebElement dteEndDateTime;
	@FindBy(xpath = "//input[@id = 'body_lookup_UserOrgBranchID_callbackFields_txt_TextField_I']")
	WebElement lookupUserBranch;
	@FindBy(xpath = "//input[@id = 'body_txt_RedeemAmountPerPoint_I']")
	WebElement txtRedeemAmountPerPoint;
	@FindBy(xpath = "//input[@id = 'body_txt_OrderAmountPerPoint_I']")
	WebElement txtOrderAmountPerPoint;
	@FindBy(xpath = "//input[@id = 'body_lookup_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement lookupDiscountRules;
	@FindBy(xpath = "//input[@id = 'body_txt_JoiningBonus_I']")
	WebElement txtJoiningBonus;
	@FindBy(xpath = "//input[@id = 'body_txt_MinAmtSpentForJoiningBonus_I']")
	WebElement txtMinAmtSpentForJoiningBonus;
	@FindBy(xpath = "//input[@id = 'body_txt_MinInvoiceAmount_I']")
	WebElement txtMinInvoiceAmount;
	@FindBy(xpath = "//input[@id = 'body_txt_MinRedeemPoints_I']")
	WebElement txtMinRedeemPoints;
	@FindBy(xpath = "//input[@id = 'body_txt_MaxRedeemPoints_I']")
	WebElement txtMaxRedeemPoints;

	public BackOffice_LoyaltyRules() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Enable status check
	public void Check_Element_Enable() {
		if (btnAdd.isEnabled()) {
			// fnWriteSteps("Pass", "Add button is enable");
		} else {
			// fnWriteSteps("Fail", "Add button is not enable");
		}

		if (btnEdit.isEnabled()) {
			// fnWriteSteps("Pass", "Edit button is enable");
		} else {
			// fnWriteSteps("Fail", "Edit button is not enable");
		}

		if (btnDelete.isEnabled()) {
			// fnWriteSteps("Pass", "Delete button is enable");
		} else {
			// fnWriteSteps("Fail", "Delete button is not enable");
		}

		if (txtSearchBox.isEnabled()) {
			// fnWriteSteps("Pass", "Search field is enable");
		} else {
			// fnWriteSteps("Fail", "Search field is not enable");
		}

		if (imgSearchIcon.isEnabled()) {
			// fnWriteSteps("Pass", "Search Button is enable");
		} else {
			// fnWriteSteps("Fail", "Search Button is not enable");
		}

		if (imgSearchCancelIcon.isEnabled()) {
			// fnWriteSteps("Pass", "Search Cancellation button is enable");
		} else {
			// fnWriteSteps("Fail", "Search Cancellation button is not enable");
		}

		if (btnRefresh.isEnabled()) {
			// fnWriteSteps("Pass", "Refresh button is enable");
		} else {
			// fnWriteSteps("Fail", "Refresh button is not enable");
		}

		if (btnFilter.isEnabled()) {
			// fnWriteSteps("Pass", "Filter button is enable");
		} else {
			// fnWriteSteps("Fail", "Filter button is not enable");
		}

		if (btnSetting.isEnabled()) {
			// fnWriteSteps("Pass", "Setting button is enable");
		} else {
			// fnWriteSteps("Fail", "Setting button is not enable");
		}

		if (btnExport.isEnabled()) {
			// fnWriteSteps("Pass", "Export button is enable");
		} else {
			// fnWriteSteps("Fail", "Export button is not enable");
		}

		if (btnMisc.isEnabled()) {
			// fnWriteSteps("Pass", "Misc button is enable");
		} else {
			// fnWriteSteps("Fail", "Misc button is not enable");
		}
	}

	// Display status check
	public void Check_Element_Display() {
		if (btnAdd.isDisplayed()) {
			// fnWriteSteps("Pass", "Add button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Add button is not displayed on screen");
		}

		if (btnEdit.isDisplayed()) {
			// fnWriteSteps("Pass", "Edit button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Edit button is not displayed on screen");
		}

		if (btnDelete.isDisplayed()) {
			// fnWriteSteps("Pass", "Delete button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Delete button is not displayed on screen");
		}

		if (txtSearchBox.isDisplayed()) {
			// fnWriteSteps("Pass", "Search field is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Search field is not displayed on screen");
		}

		if (imgSearchIcon.isDisplayed()) {
			// fnWriteSteps("Pass", "Search Button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Search Button is not displayed on screen");
		}

		if (imgSearchCancelIcon.isDisplayed()) {
			// fnWriteSteps("Pass", "Search Cancellation button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Search Cancellation button is not displayed on
			// screen");
		}

		if (btnRefresh.isDisplayed()) {
			// fnWriteSteps("Pass", "Refresh button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Refresh button is not displayed on screen");
		}

		if (btnFilter.isDisplayed()) {
			// fnWriteSteps("Pass", "Filter button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Filter button is not displayed on screen");
		}

		if (btnSetting.isDisplayed()) {
			// fnWriteSteps("Pass", "Setting button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Setting button is not displayed on screen");
		}

		if (btnExport.isDisplayed()) {
			// fnWriteSteps("Pass", "Export button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Export button is not displayed on screen");
		}

		if (btnMisc.isDisplayed()) {
			// fnWriteSteps("Pass", "Misc button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Misc button is not displayed on screen");
		}
	}

	// Click methods
	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
			} else {
				// fnWriteSteps("Fail", "Add button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "Add button is not displayed");
		}
	}

	public void Click_Edit_Button() {
		if (btnEdit.isDisplayed()) {
			if (btnEdit.isEnabled()) {
				btnEdit.click();
			} else {
				// fnWriteSteps("Fail", "Edit button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "Edit button is not displayed");
		}
	}

	public void Click_Delete_Button() {
		if (btnDelete.isDisplayed()) {
			if (btnDelete.isEnabled()) {
				btnDelete.click();
			} else {
				// fnWriteSteps("Fail", "Delete button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "Delete button is not displayed");
		}
	}

	public void Click_Search_Button() {
		if (imgSearchIcon.isDisplayed()) {
			imgSearchIcon.click();
		} else {
			// fnWriteSteps("Fail", "Search Icon is not displayed");
		}
	}

	public void Click_Cancel_Search_Button() {
		if (imgSearchCancelIcon.isDisplayed()) {
			imgSearchCancelIcon.click();
		} else {
			// fnWriteSteps("Fail", "Search cancel button is not displayed");
		}
	}

	public void Click_Refresh_Button() {
		if (btnRefresh.isDisplayed()) {
			btnRefresh.click();
		} else {
			// fnWriteSteps("Fail", "Refresh button is not displayed");
		}
	}

	public void Click_Filter_Button() {
		if (btnFilter.isDisplayed()) {
			btnFilter.click();
		} else {
			// fnWriteSteps("Fail", "Filter button is not displayed");
		}
	}

	public void Click_Setting_Button() {
		if (btnSetting.isDisplayed()) {
			btnSetting.click();
		} else {
			// fnWriteSteps("Fail", "Setting button is not displayed");
		}
	}

	public void Click_Export_Button() {
		if (btnExport.isDisplayed()) {
			btnExport.click();
		} else {
			// fnWriteSteps("Fail", "Export button is not displayed");
		}
	}

	public void Click_Misc_Button() {
		if (btnMisc.isDisplayed()) {
			btnMisc.click();
		} else {
			// fnWriteSteps("Fail", "Misc button is not displayed");
		}
	}

	public void Click_SaveAndClose_Button() {
		if (btnSaveAndClose.isDisplayed()) {
			btnSaveAndClose.click();
		} else {
			// fnWriteSteps("Fail", "SaveAndClose button is not displayed");
		}
	}

	public void Click_Close_Button() {
		if (btnClose.isDisplayed()) {
			btnClose.click();
		} else {
			// fnWriteSteps("Fail", "Close button is not displayed");
		}
	}

	public void Click_Popup_Close_Button() {
		if (btnPopupClose.isDisplayed()) {
			btnPopupClose.click();
		} else {
			// fnWriteSteps("Fail", "Popup close button is not displayed");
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

	public void fn_Create_Loyalty_Rules(String strLoyaltyType, String strCountry, String strRegion, String strState,
			String strCity, String strValidForDays, String strValidityDate, String strStartDateTime,
			String strEndDateTime, String strUserBranch, String strRedeemAmountPerPoint, String strOrderAmountPerPoint,
			String strDiscountRules, String strJoiningBonus, String strMinAmtSpentForJoiningBonus,
			String strMinInvoiceAmount, String strMinRedeemPoints, String strMaxRedeemPoints) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame(0);

		if (strLoyaltyType != null) {
			if (lookupLoyaltyType.isDisplayed()) {
				if (lookupLoyaltyType.isEnabled()) {
					lookupLoyaltyType.click();
					GenericMethods.fnwait(1);
					lookupLoyaltyType.clear();
					GenericMethods.fnwait(1);
					lookupLoyaltyType.sendKeys(strLoyaltyType);
					GenericMethods.fnwait(1);
					lookupLoyaltyType.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupLoyaltyType.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupLoyaltyType.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					// fnWriteSteps("Fail", "LoyaltyType field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "LoyaltyType field is not displayed.");
			}
		} else {
			// fnWriteSteps("Fail", "LoyaltyType field cannot be empty.");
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
					// lookupCountry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.ARROW_DOWN);
					lookupCountry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					// fnWriteSteps("Fail", "Country field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "Country field is not displayed.");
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
					// fnWriteSteps("Fail", "Region field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "Region field is not displayed.");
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
					lookupState.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupState.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					// fnWriteSteps("Fail", "State field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "State field is not displayed.");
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
					lookupCity.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					// fnWriteSteps("Fail", "City field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "City field is not displayed.");
			}
		}

		if (strValidForDays != null) {
			if (txtValidForDays.isDisplayed()) {
				if (txtValidForDays.isEnabled()) {
					txtValidForDays.clear();
					GenericMethods.fnwait(1);
					txtValidForDays.click();
					GenericMethods.fnwait(1);
					txtValidForDays.sendKeys(strValidForDays);
				} else {
					// fnWriteSteps("Fail", "ValidForDays field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "ValidForDays field is not displayed.");
			}
		}

		if (strValidityDate != null) {
			if (dteValidityDate.isDisplayed()) {
				if (dteValidityDate.isEnabled()) {
					dteValidityDate.clear();
					GenericMethods.fnwait(1);
					dteValidityDate.click();
					GenericMethods.fnwait(1);
					dteValidityDate.sendKeys(strValidityDate);
				} else {
					// fnWriteSteps("Fail", "ValidityDate field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "ValidityDate field is not displayed.");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(dteStartDateTime);
		if (strStartDateTime != null) {
			if (dteStartDateTime.isDisplayed()) {
				if (dteStartDateTime.isEnabled()) {
					dteStartDateTime.clear();
					GenericMethods.fnwait(1);
					dteStartDateTime.click();
					GenericMethods.fnwait(1);
					dteStartDateTime.sendKeys(strStartDateTime);
				} else {
					// fnWriteSteps("Fail", "StartDateTime field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "StartDateTime field is not displayed.");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(dteEndDateTime);
		if (strEndDateTime != null) {
			if (dteEndDateTime.isDisplayed()) {
				if (dteEndDateTime.isEnabled()) {
					dteEndDateTime.clear();
					GenericMethods.fnwait(1);
					dteEndDateTime.click();
					GenericMethods.fnwait(1);
					dteEndDateTime.sendKeys(strEndDateTime);
				} else {
					// fnWriteSteps("Fail", "EndDateTime field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "EndDateTime field is not displayed.");
			}
		}

		if (strUserBranch != null) {
			if (lookupUserBranch.isDisplayed()) {
				if (lookupUserBranch.isEnabled()) {
					lookupUserBranch.click();
					GenericMethods.fnwait(1);
					lookupUserBranch.clear();
					GenericMethods.fnwait(1);
					lookupUserBranch.sendKeys(strUserBranch);
					GenericMethods.fnwait(1);
					lookupUserBranch.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupUserBranch.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupUserBranch.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					// fnWriteSteps("Fail", "UserBranch field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "UserBranch field is not displayed.");
			}
		}

		if (strRedeemAmountPerPoint != null) {
			if (txtRedeemAmountPerPoint.isDisplayed()) {
				if (txtRedeemAmountPerPoint.isEnabled()) {
					txtRedeemAmountPerPoint.clear();
					GenericMethods.fnwait(1);
					txtRedeemAmountPerPoint.click();
					GenericMethods.fnwait(1);
					txtRedeemAmountPerPoint.sendKeys(strRedeemAmountPerPoint);
				} else {
					// fnWriteSteps("Fail", "RedeemAmountPerPoint field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "RedeemAmountPerPoint field is not displayed.");
			}
		}

		if (strOrderAmountPerPoint != null) {
			if (txtOrderAmountPerPoint.isDisplayed()) {
				if (txtOrderAmountPerPoint.isEnabled()) {
					txtOrderAmountPerPoint.clear();
					GenericMethods.fnwait(1);
					txtOrderAmountPerPoint.click();
					GenericMethods.fnwait(1);
					txtOrderAmountPerPoint.sendKeys(strOrderAmountPerPoint);
				} else {
					// fnWriteSteps("Fail", "OrderAmountPerPoint field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "OrderAmountPerPoint field is not displayed.");
			}
		}

		if (strDiscountRules != null) {
			if (lookupDiscountRules.isDisplayed()) {
				if (lookupDiscountRules.isEnabled()) {
					lookupDiscountRules.click();
					GenericMethods.fnwait(1);
					lookupDiscountRules.clear();
					GenericMethods.fnwait(1);
					lookupDiscountRules.sendKeys(strDiscountRules);
					GenericMethods.fnwait(1);
					lookupDiscountRules.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupDiscountRules.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupDiscountRules.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					// fnWriteSteps("Fail", "DiscountRules field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "DiscountRules field is not displayed.");
			}
		}

		if (strJoiningBonus != null) {
			if (txtJoiningBonus.isDisplayed()) {
				if (txtJoiningBonus.isEnabled()) {
					txtJoiningBonus.clear();
					GenericMethods.fnwait(1);
					txtJoiningBonus.click();
					GenericMethods.fnwait(1);
					txtJoiningBonus.sendKeys(strJoiningBonus);
				} else {
					// fnWriteSteps("Fail", "JoiningBonus field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "JoiningBonus field is not displayed.");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtMinAmtSpentForJoiningBonus);
		if (strMinAmtSpentForJoiningBonus != null) {
			if (txtMinAmtSpentForJoiningBonus.isDisplayed()) {
				if (txtMinAmtSpentForJoiningBonus.isEnabled()) {
					txtMinAmtSpentForJoiningBonus.clear();
					GenericMethods.fnwait(1);
					txtMinAmtSpentForJoiningBonus.click();
					GenericMethods.fnwait(1);
					txtMinAmtSpentForJoiningBonus.sendKeys(strMinAmtSpentForJoiningBonus);
				} else {
					// fnWriteSteps("Fail", "MinAmtSpentForJoiningBonus field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MinAmtSpentForJoiningBonus field is not displayed.");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtMinInvoiceAmount);
		if (strMinInvoiceAmount != null) {
			if (txtMinInvoiceAmount.isDisplayed()) {
				if (txtMinInvoiceAmount.isEnabled()) {
					txtMinInvoiceAmount.clear();
					GenericMethods.fnwait(1);
					txtMinInvoiceAmount.click();
					GenericMethods.fnwait(1);
					txtMinInvoiceAmount.sendKeys(strMinInvoiceAmount);
				} else {
					// fnWriteSteps("Fail", "MinInvoiceAmount field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MinInvoiceAmount field is not displayed.");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtMinRedeemPoints);
		if (strMinRedeemPoints != null) {
			if (txtMinRedeemPoints.isDisplayed()) {
				if (txtMinRedeemPoints.isEnabled()) {
					txtMinRedeemPoints.clear();
					GenericMethods.fnwait(1);
					txtMinRedeemPoints.click();
					GenericMethods.fnwait(1);
					txtMinRedeemPoints.sendKeys(strMinRedeemPoints);
				} else {
					// fnWriteSteps("Fail", "MinRedeemPoints field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MinRedeemPoints field is not displayed.");
			}
		}

		if (strMinRedeemPoints != null) {
			if (txtMinRedeemPoints.isDisplayed()) {
				if (txtMinRedeemPoints.isEnabled()) {
					txtMinRedeemPoints.clear();
					GenericMethods.fnwait(1);
					txtMinRedeemPoints.click();
					GenericMethods.fnwait(1);
					txtMinRedeemPoints.sendKeys(strMinRedeemPoints);
				} else {
					// fnWriteSteps("Fail", "MinRedeemPoints field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MinRedeemPoints field is not displayed.");
			}
		}

		if (strMaxRedeemPoints != null) {
			if (txtMaxRedeemPoints.isDisplayed()) {
				if (txtMaxRedeemPoints.isEnabled()) {
					txtMaxRedeemPoints.clear();
					GenericMethods.fnwait(1);
					txtMaxRedeemPoints.click();
					GenericMethods.fnwait(1);
					txtMaxRedeemPoints.sendKeys(strMaxRedeemPoints);
				} else {
					// fnWriteSteps("Fail", "MaxRedeemPoints field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MaxRedeemPoints field is not displayed.");
			}
		}

		GenericMethods.fnwait(2);
		Click_SaveAndClose_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame(3);

		if (btnAdd.isDisplayed()) {
			// fnWriteSteps("Pass", "Loyalty Rule created.");
		} else {
			// fnWriteSteps("Pass", "Loyalty Rule didn't create.");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Verify_Created_Loyalty_Rules(String strLoyaltyType, String strCountry, String strRegion,
			String strState, String strCity, String strValidForDays, String strValidityDate, String strStartDateTime,
			String strEndDateTime, String strUserBranch, String strRedeemAmountPerPoint, String strOrderAmountPerPoint,
			String strDiscountRules, String strJoiningBonus, String strMinAmtSpentForJoiningBonus,
			String strMinInvoiceAmount, String strMinRedeemPoints, String strMaxRedeemPoints) {

		DriverManager.getWebDriver().switchTo().frame(3);
		fn_Search_And_Edit_Record(strLoyaltyType);
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame(0);

		if (lookupLoyaltyType.isDisplayed()) {
			if (lookupLoyaltyType.isEnabled()) {
				if (lookupLoyaltyType.getAttribute("value").toLowerCase().trim()
						.equals(strLoyaltyType.toLowerCase().trim())) {
					// fnWriteSteps("Pass", "LoyaltyType field value saved sucessfully");
				} else {
					// fnWriteSteps("Fail", "LoyaltyType field value is not saved sucessfully");
				}
			} else {
				// fnWriteSteps("Fail", "LoyaltyType field is not enabled.");
			}
		} else {
			// fnWriteSteps("Fail", "LoyaltyType field is not displayed.");
		}

		if (strCountry != null) {
			if (lookupCountry.isDisplayed()) {
				if (lookupCountry.isEnabled()) {
					if (lookupCountry.getAttribute("value").toLowerCase().trim()
							.equals(strCountry.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "Country field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "Country field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "Country field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "Country field is not displayed.");
			}
		}

		if (strRegion != null) {
			if (lookupRegion.isDisplayed()) {
				if (lookupRegion.isEnabled()) {
					if (lookupRegion.getAttribute("value").toLowerCase().trim()
							.equals(strRegion.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "Region field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "Region field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "Region field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "Region field is not displayed.");
			}
		}

		if (strState != null) {
			if (lookupState.isDisplayed()) {
				if (lookupState.isEnabled()) {
					if (lookupState.getAttribute("value").toLowerCase().trim().equals(strState.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "State field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "State field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "State field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "State field is not displayed.");
			}
		}

		if (strCity != null) {
			if (lookupCity.isDisplayed()) {
				if (lookupCity.isEnabled()) {
					if (lookupCity.getAttribute("value").toLowerCase().trim().equals(strCity.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "City field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "City field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "City field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "City field is not displayed.");
			}
		}

		if (strValidForDays != null) {
			if (txtValidForDays.isDisplayed()) {
				if (txtValidForDays.isEnabled()) {
					if (txtValidForDays.getAttribute("value").toLowerCase().trim()
							.equals(strValidForDays.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "ValidForDays field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "ValidForDays field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "ValidForDays field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "ValidForDays field is not displayed.");
			}
		}

		if (strValidityDate != null) {
			if (dteValidityDate.isDisplayed()) {
				if (dteValidityDate.isEnabled()) {
					if (dteValidityDate.getAttribute("value").toLowerCase().trim()
							.equals(strValidityDate.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "ValidityDate field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "ValidityDate field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "ValidityDate field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "ValidityDate field is not displayed.");
			}
		}

		if (strStartDateTime != null) {
			if (dteStartDateTime.isDisplayed()) {
				if (dteStartDateTime.isEnabled()) {
					if (dteStartDateTime.getAttribute("value").toLowerCase().trim()
							.equals(strStartDateTime.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "StartDateTime field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "StartDateTime field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "StartDateTime field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "StartDateTime field is not displayed.");
			}
		}

		if (strEndDateTime != null) {
			if (dteEndDateTime.isDisplayed()) {
				if (dteEndDateTime.isEnabled()) {
					if (dteEndDateTime.getAttribute("value").toLowerCase().trim()
							.equals(strEndDateTime.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "EndDateTime field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "EndDateTime field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "EndDateTime field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "EndDateTime field is not displayed.");
			}
		}

		if (strUserBranch != null) {
			if (lookupUserBranch.isDisplayed()) {
				if (lookupUserBranch.isEnabled()) {
					if (lookupUserBranch.getAttribute("value").toLowerCase().trim()
							.equals(strUserBranch.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "UserBranch field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "UserBranch field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "UserBranch field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "UserBranch field is not displayed.");
			}
		}

		if (strRedeemAmountPerPoint != null) {
			if (txtRedeemAmountPerPoint.isDisplayed()) {
				if (txtRedeemAmountPerPoint.isEnabled()) {
					if (txtRedeemAmountPerPoint.getAttribute("value").toLowerCase().trim()
							.equals(strRedeemAmountPerPoint.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "RedeemAmountPerPoint field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "RedeemAmountPerPoint field value is not saved
						// sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "RedeemAmountPerPoint field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "RedeemAmountPerPoint field is not displayed.");
			}
		}

		if (strOrderAmountPerPoint != null) {
			if (txtOrderAmountPerPoint.isDisplayed()) {
				if (txtOrderAmountPerPoint.isEnabled()) {
					if (txtOrderAmountPerPoint.getAttribute("value").toLowerCase().trim()
							.equals(strOrderAmountPerPoint.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "OrderAmountPerPoint field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "OrderAmountPerPoint field value is not saved
						// sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "OrderAmountPerPoint field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "OrderAmountPerPoint field is not displayed.");
			}
		}

		if (strDiscountRules != null) {
			if (lookupDiscountRules.isDisplayed()) {
				if (lookupDiscountRules.isEnabled()) {
					if (lookupDiscountRules.getAttribute("value").toLowerCase().trim()
							.equals(strDiscountRules.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "DiscountRules field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "DiscountRules field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "DiscountRules field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "DiscountRules field is not displayed.");
			}
		}

		if (strJoiningBonus != null) {
			if (txtJoiningBonus.isDisplayed()) {
				if (txtJoiningBonus.isEnabled()) {
					if (txtJoiningBonus.getAttribute("value").toLowerCase().trim()
							.equals(strJoiningBonus.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "JoiningBonus field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "JoiningBonus field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "JoiningBonus field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "JoiningBonus field is not displayed.");
			}
		}

		if (strMinAmtSpentForJoiningBonus != null) {
			if (txtMinAmtSpentForJoiningBonus.isDisplayed()) {
				if (txtMinAmtSpentForJoiningBonus.isEnabled()) {
					if (txtMinAmtSpentForJoiningBonus.getAttribute("value").toLowerCase().trim()
							.equals(strMinAmtSpentForJoiningBonus.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "MinAmtSpentForJoiningBonus field value saved
						// sucessfully");
					} else {
						// fnWriteSteps("Fail", "MinAmtSpentForJoiningBonus field value is not saved
						// sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "MinAmtSpentForJoiningBonus field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MinAmtSpentForJoiningBonus field is not displayed.");
			}
		}

		if (strMinInvoiceAmount != null) {
			if (txtMinInvoiceAmount.isDisplayed()) {
				if (txtMinInvoiceAmount.isEnabled()) {
					if (txtMinInvoiceAmount.getAttribute("value").toLowerCase().trim()
							.equals(strMinInvoiceAmount.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "MinInvoiceAmount field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "MinInvoiceAmount field value is not saved
						// sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "MinInvoiceAmount field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MinInvoiceAmount field is not displayed.");
			}
		}

		if (strMinRedeemPoints != null) {
			if (txtMinRedeemPoints.isDisplayed()) {
				if (txtMinRedeemPoints.isEnabled()) {
					if (txtMinRedeemPoints.getAttribute("value").toLowerCase().trim()
							.equals(strMinRedeemPoints.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "MinRedeemPoints field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "MinRedeemPoints field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "MinRedeemPoints field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MinRedeemPoints field is not displayed.");
			}
		}

		if (strMaxRedeemPoints != null) {
			if (txtMaxRedeemPoints.isDisplayed()) {
				if (txtMaxRedeemPoints.isEnabled()) {
					if (txtMaxRedeemPoints.getAttribute("value").toLowerCase().trim()
							.equals(strMaxRedeemPoints.toLowerCase().trim())) {
						// fnWriteSteps("Pass", "MaxRedeemPoints field value saved sucessfully");
					} else {
						// fnWriteSteps("Fail", "MaxRedeemPoints field value is not saved sucessfully");
					}
				} else {
					// fnWriteSteps("Fail", "MaxRedeemPoints field is not enabled.");
				}
			} else {
				// fnWriteSteps("Fail", "MaxRedeemPoints field is not displayed.");
			}
		}

		GenericMethods.fnwait(2);
		Click_Close_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Create_Multiple_Loyalty_Rules(int StartExcelRowNumber, int NumberOfRecords) {

		for (int RowCnt = StartExcelRowNumber; RowCnt < (StartExcelRowNumber + NumberOfRecords); RowCnt++) {

			String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 0);
			String strCountry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 1);
			String strRegion = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 2);
			String strState = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 5);
			String strCity = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Loyalty Rules",
					RowCnt, 6);
			String strValidForDays = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 7);
			String strValidityDate = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 8);
			String strStartDateTime = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 9);
			String strEndDateTime = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 10);
			String strUserBranch = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 11);
			String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 12);
			String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 13);
			String strDiscountRules = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 14);
			String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 15);
			String strMinAmtSpentForJoiningBonus = ExcelUtils
					.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Loyalty Rules", RowCnt, 16);
			String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 17);
			String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 18);
			String strMaxRedeemPoints = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 19);

			fn_Create_Loyalty_Rules(strLoyaltyType, strCountry, strRegion, strState, strCity, strValidForDays,
					strValidityDate, strStartDateTime, strEndDateTime, strUserBranch, strRedeemAmountPerPoint,
					strOrderAmountPerPoint, strDiscountRules, strJoiningBonus, strMinAmtSpentForJoiningBonus,
					strMinInvoiceAmount, strMinRedeemPoints, strMaxRedeemPoints);
		}
	}

	public void fn_Verify_Multiple_Created_Loyalty_Rules(int StartExcelRowNumber, int NumberOfRecords) {

		for (int RowCnt = StartExcelRowNumber; RowCnt < (StartExcelRowNumber + NumberOfRecords); RowCnt++) {

			String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 0);
			String strCountry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 1);
			String strRegion = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 2);
			String strState = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 5);
			String strCity = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Loyalty Rules",
					RowCnt, 6);
			String strValidForDays = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 7);
			String strValidityDate = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 8);
			String strStartDateTime = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 9);
			String strEndDateTime = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 10);
			String strUserBranch = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 11);
			String strRedeemAmountPerPoint = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 12);
			String strOrderAmountPerPoint = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 13);
			String strDiscountRules = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 14);
			String strJoiningBonus = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 15);
			String strMinAmtSpentForJoiningBonus = ExcelUtils
					.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Loyalty Rules", RowCnt, 16);
			String strMinInvoiceAmount = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 17);
			String strMinRedeemPoints = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 18);
			String strMaxRedeemPoints = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 19);

			fn_Verify_Created_Loyalty_Rules(strLoyaltyType, strCountry, strRegion, strState, strCity, strValidForDays,
					strValidityDate, strStartDateTime, strEndDateTime, strUserBranch, strRedeemAmountPerPoint,
					strOrderAmountPerPoint, strDiscountRules, strJoiningBonus, strMinAmtSpentForJoiningBonus,
					strMinInvoiceAmount, strMinRedeemPoints, strMaxRedeemPoints);
		}
	}

	public void fn_Verify_Multiple_Delete_Loyalty_Rules(int StartExcelRowNumber, int NumberOfRecords) {

		for (int RowCnt = StartExcelRowNumber; RowCnt < (StartExcelRowNumber + NumberOfRecords); RowCnt++) {

			String strLoyaltyType = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Loyalty Rules", RowCnt, 0);

			fn_Search_And_Delete_Record(strLoyaltyType);
		}
	}

}
