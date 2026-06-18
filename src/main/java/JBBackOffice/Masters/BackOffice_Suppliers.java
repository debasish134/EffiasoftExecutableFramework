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

public class BackOffice_Suppliers {
	
	// Page object listing - App Grid objects
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd']")	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btn_Delete_CD']")	WebElement btnDelete;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnPrint_CD']")	WebElement btnPrint;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnRefresh_CD']")	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")	WebElement btnMisc;

	// Entry Page bottom bar buttons
	@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'body_btnSave_CD']")	WebElement btnSave;

	// Record Delete Element
	@FindBy(xpath = "//div[@id = 'body_appConfirm_btnConfirm']")	WebElement btnDeleteYesXpath;
	@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject']")	WebElement btnDeleteNoXpath;

	// Export element
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i0_T']")	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i1_T']")	WebElement btnExportExcel;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i2_T']")	WebElement btnExportXML;

	//Add Entry page
	@FindBy(xpath = "//input[@id = 'body_txt_Organization_I']") WebElement txtOrganization;
	@FindBy(xpath = "//input[@id = 'body_txt_ShortName_I']")WebElement txtShortName;
	@FindBy(xpath = "//input[@id = 'body_lookup_SegmentID_callbackFields_txt_TextField_I']") WebElement lookupSegment;
	@FindBy(xpath = "//input[@id = 'body_lookup_OwnerOrgBranchID_callbackFields_txt_TextField_I']")WebElement lookupOwner;
	@FindBy(xpath = "//input[@id = 'body_lookup_AccountManagerUserID_callbackFields_txt_TextField_I']")WebElement lookupAccountManager;
	@FindBy(xpath = "//input[@id = 'body_lookup_Industry_callbackFields_txt_TextField_I']") WebElement lookupIndustry;
	@FindBy(xpath = "//input[@id = 'body_lookup_Priority_callbackFields_txt_TextField_I']") WebElement lookupPriority;
	@FindBy(xpath = "//input[@id = 'body_lookup_StatusCode_callbackFields_txt_TextField_I']") WebElement lookupStatus;
	@FindBy(xpath = "//input[@id = 'body_txt_AnnualRevenue_I']")WebElement txtAnnualRevenue;
	@FindBy(xpath = "//input[@id = 'body_lookup_PaymentTermsID_callbackFields_txt_TextField_I']") WebElement lookupPaymentTerms;
	@FindBy(xpath = "//input[@id = 'body_txt_CreditLimit_I']")WebElement txtCreditLimit;
	@FindBy(xpath = "//input[@id = 'body_txt_CreditDays_I']")WebElement txtCreditDays;
	@FindBy(xpath = "//input[@id = 'body_txt_InitialOutstanding_I']")WebElement txtInitialOutstandingAmount;
	//Contact Details-Section
	@FindBy(xpath = "//input[@id = 'body_cpMobile_txt_Phone_I']")WebElement txtPhone;
	@FindBy(xpath = "//input[@id = 'body_cpMobile_txt_OtherPhone_I']") WebElement txtAnotherPhone;
	@FindBy(xpath = "//input[@id = 'body_txt_Fax_I']")WebElement txtFax;
	@FindBy(xpath = "//input[@id = 'body_txt_Email_I']")WebElement txtEmail;
	@FindBy(xpath = "//input[@id = 'body_txt_OtherEmail_I']")WebElement txtAlternateEmail;
	@FindBy(xpath = "//input[@id = 'body_txt_Website_I']")WebElement txtWebsite;
	@FindBy(xpath = "//input[@id = 'body_txt_FaceBook_I']")WebElement txtFacebook;
	@FindBy(xpath = "//input[@id = 'body_txt_Twitter_I']")WebElement txtTwitter;
	@FindBy(xpath = "//input[@id = 'body_txt_LinkedIn_I']")WebElement txtLinkedln;
	@FindBy(xpath = "//textarea[@id = 'body_txt_Remarks_I']")WebElement memoRemarks;
	//Address Details-Section
	@FindBy(xpath = "//input[@id = 'body_lookup_CountryCode_callbackFields_txt_TextField_I']")WebElement lookupCountry;
	@FindBy(xpath = "//input[@id = 'body_lookup_State_I']")WebElement lookupState;
	@FindBy(xpath = "//input[@id = 'body_lookup_City_I']")WebElement lookupCity;
	@FindBy(xpath = "//input[@id = 'body_txt_Area_I']")WebElement txtArea;
	@FindBy(xpath = "//input[@id = 'body_txt_ZipCode_I']") WebElement txtZipCode;
	@FindBy(xpath = "//input[@id = 'body_txt_StreetName_I']")WebElement txtStreetName;
	@FindBy(xpath = "//input[@id = 'body_txt_DoorNo_I']")WebElement txtDoorNo;
	@FindBy(xpath = "//textarea[@id = 'body_txt_Address_I']")WebElement memoAddress;
	//Registration Details-Section
	@FindBy(xpath = "//input[@id = 'body_txt_RegistrationNo_I']")WebElement txtRegistrationNo;
	@FindBy(xpath = "//input[@id = 'body_txt_LicenseNo_I']")WebElement txtLicenseNo;
	@FindBy(xpath = "//input[@id = 'body_txt_TINNo_I']")WebElement txtTINNo;
	@FindBy(xpath = "//input[@id = 'body_txt_CSTNo_I']")WebElement txtCSTNo;
	@FindBy(xpath = "//input[@id = 'body_txt_PAN_I']") WebElement txtPANNo;
	@FindBy(xpath = "//input[@id = 'body_txt_VATNo_I']")WebElement txtVATNo;
	@FindBy(xpath = "//input[@id = 'body_txt_GSTNo_I']")WebElement txtGSTNo;
	
	public BackOffice_Suppliers() {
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

		if (btnSetting.isEnabled()) {
			//fnWriteSteps("Pass", "Setting button is enable");
		} else {
			//fnWriteSteps("Fail", "Setting button is not enable");
		}

		if (btnFilter.isEnabled()) {
			//fnWriteSteps("Pass", "Filter button is enable");
		} else {
			//fnWriteSteps("Fail", "Filter button is not enable");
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

		if (btnSetting.isDisplayed()) {
			//fnWriteSteps("Pass", "Setting button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Setting button is not displayed on screen");
		}

		if (btnFilter.isDisplayed()) {
			//fnWriteSteps("Pass", "Filter button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Filter button is not displayed on screen");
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

	public void Click_Setting_Button() {
		if (btnSetting.isDisplayed()) {
			btnSetting.click();
		} else {
			//fnWriteSteps("Fail", "Setting button is not displayed");
		}
	}

	public void Click_Filter_Button() {
		if (btnFilter.isDisplayed()) {
			btnFilter.click();
		} else {
			//fnWriteSteps("Fail", "Filter button is not displayed");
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
		default:
			//fnWriteSteps("Fail", "enter valid format to export record");
		}
		// Moving to parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_search_and_Select_record(String strProductCode) {

		txtSearchBox.click();
		GenericMethods.fnwait(2);
		txtSearchBox.clear();
		GenericMethods.fnwait(10);
		txtSearchBox.sendKeys(strProductCode);
		GenericMethods.fnwait(10);
		imgSearchIcon.click();
		GenericMethods.fnwait(5);

		WebElement MasterRecordTable = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		List<WebElement> arrayMasterRecrodTableRow = MasterRecordTable.findElements(By.tagName("tr"));

		for (int rowcount = 2; rowcount <= arrayMasterRecrodTableRow.size(); rowcount++) {

			WebElement SelectDesiredRow = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[" + rowcount + "]//td[2]"));
			
			String RowColValue = SelectDesiredRow.getText();

			if (RowColValue.toLowerCase().equals(strProductCode.toLowerCase().trim())) {
				SelectDesiredRow.click();
			}
		}
	}

	public void fn_search_and_delete_record(String strProductCode) {

		DriverManager.getWebDriver().switchTo().frame(3);

		txtSearchBox.click();
		GenericMethods.fnwait(2);
		txtSearchBox.clear();
		GenericMethods.fnwait(10);
		txtSearchBox.sendKeys(strProductCode);
		GenericMethods.fnwait(10);
		imgSearchIcon.click();
		GenericMethods.fnwait(5);

		WebElement MasterRecordTable = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		List<WebElement> arrayMasterRecrodTableRow = MasterRecordTable.findElements(By.tagName("tr"));

		for (int rowcount = 2; rowcount <= arrayMasterRecrodTableRow.size(); rowcount++) {

			WebElement SelectDesiredRow = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[" + rowcount + "]//td[2]"));

			String RowColValue = SelectDesiredRow.getText();

			if (RowColValue.toLowerCase().equals(strProductCode.toLowerCase().trim())) {
				SelectDesiredRow.click();
				GenericMethods.fnwait(2);
				btnDelete.click();
				GenericMethods.fnwait(5);
				btnDeleteYesXpath.click();
				GenericMethods.fnwait(10);
				break;
			}
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	public void fn_Create_Supplier(String strOrganization, String strShortName, String strSegment, String strOwner,
			String strAccountManager, String strIndustry, String strPriority, String strStatus, String intAnnualRevenue,
			String strPaymentTerms, String intCreditlimit, String intCreditDays, String intInitialOutstandingAmount,
			String intPhone, String intAnotherPhone, String intFax, String strEmail, String strAnotherEmail,
			String strWebSite, String strFacebook, String strTwitter, String strLinkedln, String strRemarks,
			String strCountry, String strState, String strCity, String strArea, String intZipCode, String strStreetName,
			String intDoorNo, String strAddress, String intRegistrationNo, String intLicenseNo, String intTINNo,
			String intCSTNo, String intPANNo, String intVATNo, String intGSTNo) {

		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(2);
		Click_Add_Button();
		GenericMethods.fnwait(5);

		if (strOrganization != null) {
			if (txtOrganization.isDisplayed()) {
				if (txtOrganization.isEnabled()) {
					txtOrganization.click();
					GenericMethods.fnwait(1);
					txtOrganization.clear();
					GenericMethods.fnwait(1);
					txtOrganization.sendKeys(strOrganization);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Organization field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Organization field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Organization cannot be null");
		}

		if (strShortName != null) {
			if (txtShortName.isDisplayed()) {
				if (txtShortName.isEnabled()) {
					txtShortName.click();
					GenericMethods.fnwait(1);
					txtShortName.clear();
					GenericMethods.fnwait(1);
					txtShortName.sendKeys(strShortName);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "ShortName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ShortName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupSegment);
		if (strSegment != null) {
			if (lookupSegment.isDisplayed()) {
				if (lookupSegment.isEnabled()) {
					lookupSegment.click();
					GenericMethods.fnwait(1);
					lookupSegment.clear();
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(strSegment);
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Segment field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Segment field is not displayed");
			}
		}

//		GenericMethods.fn_Scroll_Web_Page(lookupOwner);
//		if (strOwner != null) {
//			if (lookupOwner.isDisplayed()) {
//				if (lookupOwner.isEnabled()) {
//					lookupOwner.click();
//					GenericMethods.fnwait(1);
//					lookupOwner.clear();
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(strOwner);
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(Keys.ARROW_DOWN);
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(Keys.RETURN);
//					GenericMethods.fnwait(1);
//				} else {
//					//fnWriteSteps("Fail", "Owner field is not enabled");
//				}
//			} else {
//				//fnWriteSteps("Fail", "Owner field is not displayed");
//			}
//		}

		GenericMethods.fn_Scroll_Web_Page(lookupAccountManager);
		if (strAccountManager != null) {
			if (lookupAccountManager.isDisplayed()) {
				if (lookupAccountManager.isEnabled()) {
					lookupAccountManager.click();
					GenericMethods.fnwait(1);
					lookupAccountManager.clear();
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(strAccountManager);
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AccountManager field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AccountManager field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupIndustry);
		if (strIndustry != null) {
			if (lookupIndustry.isDisplayed()) {
				if (lookupIndustry.isEnabled()) {
					lookupIndustry.click();
					GenericMethods.fnwait(1);
					lookupIndustry.clear();
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(strIndustry);
					lookupIndustry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Industry field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Industry field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPriority);
		if (strPriority != null) {
			if (lookupPriority.isDisplayed()) {
				if (lookupPriority.isEnabled()) {
					lookupPriority.click();
					GenericMethods.fnwait(1);
					lookupPriority.clear();
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(strPriority);
					lookupPriority.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Priority field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Priority field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupStatus);
		if (strStatus != null) {
			if (lookupStatus.isDisplayed()) {
				if (lookupStatus.isEnabled()) {
					lookupStatus.click();
					GenericMethods.fnwait(1);
					lookupStatus.clear();
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(strStatus);
					lookupStatus.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Status field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Status field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Status cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnnualRevenue);
		if (intAnnualRevenue != null) {
			if (txtAnnualRevenue.isDisplayed()) {
				if (txtAnnualRevenue.isEnabled()) {
					txtAnnualRevenue.click();
					GenericMethods.fnwait(1);
					txtAnnualRevenue.clear();
					GenericMethods.fnwait(1);
					txtAnnualRevenue.sendKeys(intAnnualRevenue);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AnnualRevenue field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnnualRevenue field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPaymentTerms);
		if (strPaymentTerms != null) {
			if (lookupPaymentTerms.isDisplayed()) {
				if (lookupPaymentTerms.isEnabled()) {
					lookupPaymentTerms.click();
					GenericMethods.fnwait(1);
					lookupPaymentTerms.clear();
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(strPaymentTerms);
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "PaymentTerms field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PaymentTerms field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditLimit);
		if (intCreditlimit != null) {
			if (txtCreditLimit.isDisplayed()) {
				if (txtCreditLimit.isEnabled()) {
					txtCreditLimit.click();
					GenericMethods.fnwait(1);
					txtCreditLimit.clear();
					GenericMethods.fnwait(1);
					txtCreditLimit.sendKeys(intCreditlimit);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CreditLimit field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditLimit field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditDays);
		if (intCreditDays != null) {
			if (txtCreditDays.isDisplayed()) {
				if (txtCreditDays.isEnabled()) {
					txtCreditDays.click();
					GenericMethods.fnwait(1);
					txtCreditDays.clear();
					GenericMethods.fnwait(1);
					txtCreditDays.sendKeys(intCreditDays);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CreditDays field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditDays field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtInitialOutstandingAmount);
		if (intInitialOutstandingAmount != null) {
			if (txtInitialOutstandingAmount.isDisplayed()) {
				if (txtInitialOutstandingAmount.isEnabled()) {
					txtInitialOutstandingAmount.click();
					GenericMethods.fnwait(1);
					txtInitialOutstandingAmount.clear();
					GenericMethods.fnwait(1);
					txtInitialOutstandingAmount.sendKeys(intInitialOutstandingAmount);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "InitialOutstandingAmount field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "InitialOutstandingAmount field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPhone);
		if (intPhone != null) {
			if (txtPhone.isDisplayed()) {
				if (txtPhone.isEnabled()) {
					txtPhone.click();
					GenericMethods.fnwait(1);
					txtPhone.clear();
					GenericMethods.fnwait(1);
					txtPhone.sendKeys(intPhone);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Phone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Phone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnotherPhone);
		if (intAnotherPhone != null) {
			if (txtAnotherPhone.isDisplayed()) {
				if (txtAnotherPhone.isEnabled()) {
					txtAnotherPhone.click();
					GenericMethods.fnwait(1);
					txtAnotherPhone.clear();
					GenericMethods.fnwait(1);
					txtAnotherPhone.sendKeys(intAnotherPhone);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AnotherPhone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnotherPhone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFax);
		if (intFax != null) {
			if (txtFax.isDisplayed()) {
				if (txtFax.isEnabled()) {
					txtFax.click();
					GenericMethods.fnwait(1);
					txtFax.clear();
					GenericMethods.fnwait(1);
					txtFax.sendKeys(intFax);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Fax field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Fax field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtEmail);
		if (strEmail != null) {
			if (txtEmail.isDisplayed()) {
				if (txtEmail.isEnabled()) {
					txtEmail.click();
					GenericMethods.fnwait(1);
					txtEmail.clear();
					GenericMethods.fnwait(1);
					txtEmail.sendKeys(strEmail);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Email field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Email field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAlternateEmail);
		if (strAnotherEmail != null) {
			if (txtAlternateEmail.isDisplayed()) {
				if (txtAlternateEmail.isEnabled()) {
					txtAlternateEmail.click();
					GenericMethods.fnwait(1);
					txtAlternateEmail.clear();
					GenericMethods.fnwait(1);
					txtAlternateEmail.sendKeys(strAnotherEmail);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AlternateEmail field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AlternateEmail field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtWebsite);
		if (strWebSite != null) {
			if (txtWebsite.isDisplayed()) {
				if (txtWebsite.isEnabled()) {
					txtWebsite.click();
					GenericMethods.fnwait(1);
					txtWebsite.clear();
					GenericMethods.fnwait(1);
					txtWebsite.sendKeys(strWebSite);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Website field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Website field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFacebook);
		if (strFacebook != null) {
			if (txtFacebook.isDisplayed()) {
				if (txtFacebook.isEnabled()) {
					txtFacebook.click();
					GenericMethods.fnwait(1);
					txtFacebook.clear();
					GenericMethods.fnwait(1);
					txtFacebook.sendKeys(strFacebook);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Facebook field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Facebook field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTwitter);
		if (strTwitter != null) {
			if (txtTwitter.isDisplayed()) {
				if (txtTwitter.isEnabled()) {
					txtTwitter.click();
					GenericMethods.fnwait(1);
					txtTwitter.clear();
					GenericMethods.fnwait(1);
					txtTwitter.sendKeys(strTwitter);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Twitter field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Twitter field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLinkedln);
		if (strLinkedln != null) {
			if (txtLinkedln.isDisplayed()) {
				if (txtLinkedln.isEnabled()) {
					txtLinkedln.click();
					GenericMethods.fnwait(1);
					txtLinkedln.clear();
					GenericMethods.fnwait(1);
					txtLinkedln.sendKeys(strLinkedln);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Linkedln field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Linkedln field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoRemarks);
		if (strRemarks != null) {
			if (memoRemarks.isDisplayed()) {
				if (memoRemarks.isEnabled()) {
					memoRemarks.click();
					GenericMethods.fnwait(1);
					memoRemarks.clear();
					GenericMethods.fnwait(1);
					memoRemarks.sendKeys(strRemarks);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Remarks field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Remarks field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCountry);
		if (strCountry != null) {
			if (lookupCountry.isDisplayed()) {
				if (lookupCountry.isEnabled()) {
					lookupCountry.click();
					GenericMethods.fnwait(1);
					lookupCountry.clear();
					GenericMethods.fnwait(5);
					lookupCountry.sendKeys(strCountry);
					lookupCountry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupCountry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "Country field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Country field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Country cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(lookupState);
		if (strState != null) {
			if (lookupState.isDisplayed()) {
				if (lookupState.isEnabled()) {
					lookupState.click();
					GenericMethods.fnwait(1);
					lookupState.clear();
					GenericMethods.fnwait(5);
					lookupState.sendKeys(strState);
					lookupState.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupState.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupState.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "State field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "State field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "State cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCity);
		if (strCity != null) {
			if (lookupCity.isDisplayed()) {
				if (lookupCity.isEnabled()) {
					lookupCity.click();
					GenericMethods.fnwait(1);
					lookupCity.clear();
					GenericMethods.fnwait(5);
					lookupCity.sendKeys(strCity);
					lookupCity.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupCity.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "City field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "City field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "City cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(txtArea);
		if (strArea != null) {
			if (txtArea.isDisplayed()) {
				if (txtArea.isEnabled()) {
					txtArea.click();
					GenericMethods.fnwait(1);
					txtArea.clear();
					GenericMethods.fnwait(1);
					txtArea.sendKeys(strArea);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Area field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Area field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtZipCode);
		if (intZipCode != null) {
			if (txtZipCode.isDisplayed()) {
				if (txtZipCode.isEnabled()) {
					txtZipCode.click();
					GenericMethods.fnwait(1);
					txtZipCode.clear();
					GenericMethods.fnwait(1);
					txtZipCode.sendKeys(intZipCode);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "ZipCode field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ZipCode field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtStreetName);
		if (strStreetName != null) {
			if (txtStreetName.isDisplayed()) {
				if (txtStreetName.isEnabled()) {
					txtStreetName.click();
					GenericMethods.fnwait(1);
					txtStreetName.clear();
					GenericMethods.fnwait(1);
					txtStreetName.sendKeys(strStreetName);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "StreetName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "StreetName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtDoorNo);
		if (intDoorNo != null) {
			if (txtDoorNo.isDisplayed()) {
				if (txtDoorNo.isEnabled()) {
					txtDoorNo.click();
					GenericMethods.fnwait(1);
					txtDoorNo.clear();
					GenericMethods.fnwait(1);
					txtDoorNo.sendKeys(intDoorNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "DoorNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "DoorNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoAddress);
		if (strAddress != null) {
			if (memoAddress.isDisplayed()) {
				if (memoAddress.isEnabled()) {
					memoAddress.click();
					GenericMethods.fnwait(1);
					memoAddress.clear();
					GenericMethods.fnwait(1);
					memoAddress.sendKeys(strAddress);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Address field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Address field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtRegistrationNo);
		if (intRegistrationNo != null) {
			if (txtRegistrationNo.isDisplayed()) {
				if (txtRegistrationNo.isEnabled()) {
					txtRegistrationNo.click();
					GenericMethods.fnwait(1);
					txtRegistrationNo.clear();
					GenericMethods.fnwait(1);
					txtRegistrationNo.sendKeys(intRegistrationNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "RegistrationNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "RegistrationNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLicenseNo);
		if (intLicenseNo != null) {
			if (txtLicenseNo.isDisplayed()) {
				if (txtLicenseNo.isEnabled()) {
					txtLicenseNo.click();
					GenericMethods.fnwait(1);
					txtLicenseNo.clear();
					GenericMethods.fnwait(1);
					txtLicenseNo.sendKeys(intLicenseNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "LicenseNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "LicenseNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTINNo);
		if (intTINNo != null) {
			if (txtTINNo.isDisplayed()) {
				if (txtTINNo.isEnabled()) {
					txtTINNo.click();
					GenericMethods.fnwait(1);
					txtTINNo.clear();
					GenericMethods.fnwait(1);
					txtTINNo.sendKeys(intTINNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "TINNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "TINNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCSTNo);
		if (intCSTNo != null) {
			if (txtCSTNo.isDisplayed()) {
				if (txtCSTNo.isEnabled()) {
					txtCSTNo.click();
					GenericMethods.fnwait(1);
					txtCSTNo.clear();
					GenericMethods.fnwait(1);
					txtCSTNo.sendKeys(intCSTNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CSTNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPANNo);
		if (intPANNo != null) {
			if (txtPANNo.isDisplayed()) {
				if (txtPANNo.isEnabled()) {
					txtPANNo.click();
					GenericMethods.fnwait(1);
					txtPANNo.clear();
					GenericMethods.fnwait(1);
					txtPANNo.sendKeys(intPANNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "PANNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PANNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtVATNo);
		if (intVATNo != null) {
			if (txtVATNo.isDisplayed()) {
				if (txtVATNo.isEnabled()) {
					txtVATNo.click();
					GenericMethods.fnwait(1);
					txtVATNo.clear();
					GenericMethods.fnwait(1);
					txtVATNo.sendKeys(intVATNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "VATNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "VATNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtGSTNo);
		if (intGSTNo != null) {
			if (txtGSTNo.isDisplayed()) {
				if (txtGSTNo.isEnabled()) {
					txtGSTNo.click();
					GenericMethods.fnwait(1);
					txtGSTNo.clear();
					GenericMethods.fnwait(1);
					txtGSTNo.sendKeys(intGSTNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "GSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "GSTNo field is not displayed");
			}
		}
		Click_Save_Button();
		GenericMethods.fnwait(15);
		Click_Close_Button();
		GenericMethods.fnwait(15);
		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Supplier created");
		} else {
			//fnWriteSteps("Fail", "Supplier not created");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Create_multiple_Supplier_record(int StartRowNumberToCreate, int NumberOfRecordToBeCreated) {

		for (int RowCnt = StartRowNumberToCreate; RowCnt < (StartRowNumberToCreate
				+ NumberOfRecordToBeCreated); RowCnt++) {

			String strOrganization = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 0)+GenericMethods.fnGenRandNumber(999, 1);
			String strShortName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 1);
			String strSegment = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 2);
			String strOwner = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 3);
			String strAccountManager = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 4);
			String strIndustry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 5);
			String strPriority = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 6);
			String strStatus = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 7);
			String intAnnualRevenue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 8);
			String strPaymentTerms = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 9);
			String intCreditlimit = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 10);
			String intCreditDays = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 11);
			String intInitialOutstandingAmount = ExcelUtils
					.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers", RowCnt, 12);
			String intPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 13);
			String intAnotherPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 14);
			String intFax = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 15);
			String strEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 16);
			String strAnotherEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 17);
			String strWebSite = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 18);
			String strFacebook = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 19);
			String strTwitter = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 20);
			String strLinkedln = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 21);
			String strRemarks = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 22);
			String strCountry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 23);
			String strState = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 24);
			String strCity = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 25);
			String strArea = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 26);
			String intZipCode = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 27);
			String strStreetName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 28);
			String intDoorNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 29);
			String strAddress = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 30);
			String intRegistrationNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 31);
			String intLicenseNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 32);
			String intTINNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 33);
			String intCSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 34);
			String intPANNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 35);
			String intVATNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 36);
			String intGSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 37);

			fn_Create_Supplier(strOrganization, strShortName, strSegment, strOwner, strAccountManager, strIndustry,
					strPriority, strStatus, intAnnualRevenue, strPaymentTerms, intCreditlimit, intCreditDays,
					intInitialOutstandingAmount, intPhone, intAnotherPhone, intFax, strEmail, strAnotherEmail,
					strWebSite, strFacebook, strTwitter, strLinkedln, strRemarks, strCountry, strState, strCity,
					strArea, intZipCode, strStreetName, intDoorNo, strAddress, intRegistrationNo, intLicenseNo,
					intTINNo, intCSTNo, intPANNo, intVATNo, intGSTNo);
		}

	}
	
	
	public void fn_verify_Newmultiple_created_supplier(int StartRowNumberToCreate, int NumberOfRecordToBeCreated) {

		for (int RowCnt = StartRowNumberToCreate; RowCnt < (StartRowNumberToCreate
				+ NumberOfRecordToBeCreated); RowCnt++) {

			String strOrganization = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 0)+GenericMethods.fnGenRandNumber(999, 1);
			String strShortName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 1);
			String strSegment = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 2);
			String strOwner = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 3);
			String strAccountManager = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 4);
			String strIndustry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 5);
			String strPriority = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 6);
			String strStatus = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 7);
			String intAnnualRevenue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 8);
			String strPaymentTerms = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 9);
			String intCreditlimit = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 10);
			String intCreditDays = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 11);
			String intInitialOutstandingAmount = ExcelUtils
					.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers", RowCnt, 12);
			String intPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 13);
			String intAnotherPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 14);
			String intFax = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 15);
			String strEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 16);
			String strAnotherEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 17);
			String strWebSite = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 18);
			String strFacebook = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 19);
			String strTwitter = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 20);
			String strLinkedln = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 21);
			String strRemarks = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 22);
			String strCountry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 23);
			String strState = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 24);
			String strCity = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 25);
			String strArea = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 26);
			String intZipCode = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 27);
			String strStreetName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 28);
			String intDoorNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 29);
			String strAddress = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 30);
			String intRegistrationNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 31);
			String intLicenseNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 32);
			String intTINNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 33);
			String intCSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 34);
			String intPANNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 35);
			String intVATNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 36);
			String intGSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 37);
	
			fn_verify_created_And_Edit_Supplier(strOrganization, strShortName, strSegment, strOwner, strAccountManager,
					strIndustry, strPriority, strStatus, intAnnualRevenue, strPaymentTerms, intCreditlimit,
					intCreditDays, intInitialOutstandingAmount, intPhone, intAnotherPhone, intFax, strEmail,
					strAnotherEmail, strWebSite, strFacebook, strTwitter, strLinkedln, strRemarks, strCountry, strState,
					strCity, strArea, intZipCode, strStreetName, intDoorNo, strAddress, intRegistrationNo, intLicenseNo,
					intTINNo, intCSTNo, intPANNo, intVATNo, intGSTNo);
		}
	
	
		}
public void fn_Delete_NewMultiple_Created_Suppliers(int StartRowNumberToCreate, int NumberOfRecordToBeCreated) {
		
		for (int RowCnt = StartRowNumberToCreate; RowCnt < (StartRowNumberToCreate+NumberOfRecordToBeCreated); RowCnt++) {
			String strOrganization = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 0)+GenericMethods.fnGenRandNumber(999, 1);
			String strShortName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 1);
			String strSegment = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 2);
			String strOwner = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 3);
			String strAccountManager = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 4);
			String strIndustry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 5);
			String strPriority = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 6);
			String strStatus = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 7);
			String intAnnualRevenue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 8);
			String strPaymentTerms = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 9);
			String intCreditlimit = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 10);
			String intCreditDays = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 11);
			String intInitialOutstandingAmount = ExcelUtils
					.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers", RowCnt, 12);
			String intPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 13);
			String intAnotherPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 14);
			String intFax = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 15);
			String strEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 16);
			String strAnotherEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 17);
			String strWebSite = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 18);
			String strFacebook = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 19);
			String strTwitter = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 20);
			String strLinkedln = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 21);
			String strRemarks = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 22);
			String strCountry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 23);
			String strState = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 24);
			String strCity = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 25);
			String strArea = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 26);
			String intZipCode = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 27);
			String strStreetName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 28);
			String intDoorNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 29);
			String strAddress = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 30);
			String intRegistrationNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 31);
			String intLicenseNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 32);
			String intTINNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 33);
			String intCSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 34);
			String intPANNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 35);
			String intVATNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 36);
			String intGSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 37);
			
			fn_verify_created_And_Delete_Supplier( strOrganization,  strShortName,  strSegment,
					 strOwner,  strAccountManager,  strIndustry,  strPriority,  strStatus,
					 intAnnualRevenue,  strPaymentTerms,  intCreditlimit,  intCreditDays,
					 intInitialOutstandingAmount,  intPhone,  intAnotherPhone,  intFax,  strEmail,
					 strAnotherEmail,  strWebSite,  strFacebook,  strTwitter,  strLinkedln,
					 strRemarks,  strCountry,  strState,  strCity,  strArea,  intZipCode,
					 strStreetName,  intDoorNo,  strAddress,  intRegistrationNo,  intLicenseNo,
					 intTINNo,  intCSTNo,  intPANNo,  intVATNo,  intGSTNo);
		}
	}
	
	
	
	
	public void fn_verify_created_And_Delete_Supplier(String strOrganization, String strShortName, String strSegment,
			String strOwner, String strAccountManager, String strIndustry, String strPriority, String strStatus,
			String intAnnualRevenue, String strPaymentTerms, String intCreditlimit, String intCreditDays,
			String intInitialOutstandingAmount, String intPhone, String intAnotherPhone, String intFax, String strEmail,
			String strAnotherEmail, String strWebSite, String strFacebook, String strTwitter, String strLinkedln,
			String strRemarks, String strCountry, String strState, String strCity, String strArea, String intZipCode,
			String strStreetName, String intDoorNo, String strAddress, String intRegistrationNo, String intLicenseNo,
			String intTINNo, String intCSTNo, String intPANNo, String intVATNo, String intGSTNo) {
		
		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(2);
		Click_Add_Button();
		GenericMethods.fnwait(5);

		if (strOrganization != null) {
			if (txtOrganization.isDisplayed()) {
				if (txtOrganization.isEnabled()) {
					txtOrganization.click();
					GenericMethods.fnwait(1);
					txtOrganization.clear();
					GenericMethods.fnwait(1);
					txtOrganization.sendKeys(strOrganization);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Organization field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Organization field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Organization cannot be null");
		}

		if (strShortName != null) {
			if (txtShortName.isDisplayed()) {
				if (txtShortName.isEnabled()) {
					txtShortName.click();
					GenericMethods.fnwait(1);
					txtShortName.clear();
					GenericMethods.fnwait(1);
					txtShortName.sendKeys(strShortName);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "ShortName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ShortName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupSegment);
		if (strSegment != null) {
			if (lookupSegment.isDisplayed()) {
				if (lookupSegment.isEnabled()) {
					lookupSegment.click();
					GenericMethods.fnwait(1);
					lookupSegment.clear();
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(strSegment);
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Segment field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Segment field is not displayed");
			}
		}

//		GenericMethods.fn_Scroll_Web_Page(lookupOwner);
//		if (strOwner != null) {
//			if (lookupOwner.isDisplayed()) {
//				if (lookupOwner.isEnabled()) {
//					lookupOwner.click();
//					GenericMethods.fnwait(1);
//					lookupOwner.clear();
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(strOwner);
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(Keys.ARROW_DOWN);
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(Keys.RETURN);
//					GenericMethods.fnwait(1);
//				} else {
//					//fnWriteSteps("Fail", "Owner field is not enabled");
//				}
//			} else {
//				//fnWriteSteps("Fail", "Owner field is not displayed");
//			}
//		}

		GenericMethods.fn_Scroll_Web_Page(lookupAccountManager);
		if (strAccountManager != null) {
			if (lookupAccountManager.isDisplayed()) {
				if (lookupAccountManager.isEnabled()) {
					lookupAccountManager.click();
					GenericMethods.fnwait(1);
					lookupAccountManager.clear();
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(strAccountManager);
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AccountManager field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AccountManager field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupIndustry);
		if (strIndustry != null) {
			if (lookupIndustry.isDisplayed()) {
				if (lookupIndustry.isEnabled()) {
					lookupIndustry.click();
					GenericMethods.fnwait(1);
					lookupIndustry.clear();
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(strIndustry);
					lookupIndustry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Industry field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Industry field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPriority);
		if (strPriority != null) {
			if (lookupPriority.isDisplayed()) {
				if (lookupPriority.isEnabled()) {
					lookupPriority.click();
					GenericMethods.fnwait(1);
					lookupPriority.clear();
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(strPriority);
					lookupPriority.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Priority field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Priority field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupStatus);
		if (strStatus != null) {
			if (lookupStatus.isDisplayed()) {
				if (lookupStatus.isEnabled()) {
					lookupStatus.click();
					GenericMethods.fnwait(1);
					lookupStatus.clear();
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(strStatus);
					lookupStatus.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Status field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Status field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Status cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnnualRevenue);
		if (intAnnualRevenue != null) {
			if (txtAnnualRevenue.isDisplayed()) {
				if (txtAnnualRevenue.isEnabled()) {
					txtAnnualRevenue.click();
					GenericMethods.fnwait(1);
					txtAnnualRevenue.clear();
					GenericMethods.fnwait(1);
					txtAnnualRevenue.sendKeys(intAnnualRevenue);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AnnualRevenue field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnnualRevenue field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPaymentTerms);
		if (strPaymentTerms != null) {
			if (lookupPaymentTerms.isDisplayed()) {
				if (lookupPaymentTerms.isEnabled()) {
					lookupPaymentTerms.click();
					GenericMethods.fnwait(1);
					lookupPaymentTerms.clear();
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(strPaymentTerms);
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "PaymentTerms field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PaymentTerms field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditLimit);
		if (intCreditlimit != null) {
			if (txtCreditLimit.isDisplayed()) {
				if (txtCreditLimit.isEnabled()) {
					txtCreditLimit.click();
					GenericMethods.fnwait(1);
					txtCreditLimit.clear();
					GenericMethods.fnwait(1);
					txtCreditLimit.sendKeys(intCreditlimit);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CreditLimit field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditLimit field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditDays);
		if (intCreditDays != null) {
			if (txtCreditDays.isDisplayed()) {
				if (txtCreditDays.isEnabled()) {
					txtCreditDays.click();
					GenericMethods.fnwait(1);
					txtCreditDays.clear();
					GenericMethods.fnwait(1);
					txtCreditDays.sendKeys(intCreditDays);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CreditDays field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditDays field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtInitialOutstandingAmount);
		if (intInitialOutstandingAmount != null) {
			if (txtInitialOutstandingAmount.isDisplayed()) {
				if (txtInitialOutstandingAmount.isEnabled()) {
					txtInitialOutstandingAmount.click();
					GenericMethods.fnwait(1);
					txtInitialOutstandingAmount.clear();
					GenericMethods.fnwait(1);
					txtInitialOutstandingAmount.sendKeys(intInitialOutstandingAmount);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "InitialOutstandingAmount field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "InitialOutstandingAmount field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPhone);
		if (intPhone != null) {
			if (txtPhone.isDisplayed()) {
				if (txtPhone.isEnabled()) {
					txtPhone.click();
					GenericMethods.fnwait(1);
					txtPhone.clear();
					GenericMethods.fnwait(1);
					txtPhone.sendKeys(intPhone);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Phone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Phone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnotherPhone);
		if (intAnotherPhone != null) {
			if (txtAnotherPhone.isDisplayed()) {
				if (txtAnotherPhone.isEnabled()) {
					txtAnotherPhone.click();
					GenericMethods.fnwait(1);
					txtAnotherPhone.clear();
					GenericMethods.fnwait(1);
					txtAnotherPhone.sendKeys(intAnotherPhone);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AnotherPhone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnotherPhone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFax);
		if (intFax != null) {
			if (txtFax.isDisplayed()) {
				if (txtFax.isEnabled()) {
					txtFax.click();
					GenericMethods.fnwait(1);
					txtFax.clear();
					GenericMethods.fnwait(1);
					txtFax.sendKeys(intFax);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Fax field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Fax field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtEmail);
		if (strEmail != null) {
			if (txtEmail.isDisplayed()) {
				if (txtEmail.isEnabled()) {
					txtEmail.click();
					GenericMethods.fnwait(1);
					txtEmail.clear();
					GenericMethods.fnwait(1);
					txtEmail.sendKeys(strEmail);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Email field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Email field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAlternateEmail);
		if (strAnotherEmail != null) {
			if (txtAlternateEmail.isDisplayed()) {
				if (txtAlternateEmail.isEnabled()) {
					txtAlternateEmail.click();
					GenericMethods.fnwait(1);
					txtAlternateEmail.clear();
					GenericMethods.fnwait(1);
					txtAlternateEmail.sendKeys(strAnotherEmail);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AlternateEmail field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AlternateEmail field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtWebsite);
		if (strWebSite != null) {
			if (txtWebsite.isDisplayed()) {
				if (txtWebsite.isEnabled()) {
					txtWebsite.click();
					GenericMethods.fnwait(1);
					txtWebsite.clear();
					GenericMethods.fnwait(1);
					txtWebsite.sendKeys(strWebSite);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Website field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Website field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFacebook);
		if (strFacebook != null) {
			if (txtFacebook.isDisplayed()) {
				if (txtFacebook.isEnabled()) {
					txtFacebook.click();
					GenericMethods.fnwait(1);
					txtFacebook.clear();
					GenericMethods.fnwait(1);
					txtFacebook.sendKeys(strFacebook);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Facebook field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Facebook field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTwitter);
		if (strTwitter != null) {
			if (txtTwitter.isDisplayed()) {
				if (txtTwitter.isEnabled()) {
					txtTwitter.click();
					GenericMethods.fnwait(1);
					txtTwitter.clear();
					GenericMethods.fnwait(1);
					txtTwitter.sendKeys(strTwitter);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Twitter field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Twitter field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLinkedln);
		if (strLinkedln != null) {
			if (txtLinkedln.isDisplayed()) {
				if (txtLinkedln.isEnabled()) {
					txtLinkedln.click();
					GenericMethods.fnwait(1);
					txtLinkedln.clear();
					GenericMethods.fnwait(1);
					txtLinkedln.sendKeys(strLinkedln);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Linkedln field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Linkedln field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoRemarks);
		if (strRemarks != null) {
			if (memoRemarks.isDisplayed()) {
				if (memoRemarks.isEnabled()) {
					memoRemarks.click();
					GenericMethods.fnwait(1);
					memoRemarks.clear();
					GenericMethods.fnwait(1);
					memoRemarks.sendKeys(strRemarks);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Remarks field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Remarks field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCountry);
		if (strCountry != null) {
			if (lookupCountry.isDisplayed()) {
				if (lookupCountry.isEnabled()) {
					lookupCountry.click();
					GenericMethods.fnwait(1);
					lookupCountry.clear();
					GenericMethods.fnwait(5);
					lookupCountry.sendKeys(strCountry);
					lookupCountry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupCountry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "Country field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Country field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Country cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(lookupState);
		if (strState != null) {
			if (lookupState.isDisplayed()) {
				if (lookupState.isEnabled()) {
					lookupState.click();
					GenericMethods.fnwait(1);
					lookupState.clear();
					GenericMethods.fnwait(5);
					lookupState.sendKeys(strState);
					lookupState.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupState.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupState.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "State field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "State field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "State cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCity);
		if (strCity != null) {
			if (lookupCity.isDisplayed()) {
				if (lookupCity.isEnabled()) {
					lookupCity.click();
					GenericMethods.fnwait(1);
					lookupCity.clear();
					GenericMethods.fnwait(5);
					lookupCity.sendKeys(strCity);
					lookupCity.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupCity.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "City field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "City field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "City cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(txtArea);
		if (strArea != null) {
			if (txtArea.isDisplayed()) {
				if (txtArea.isEnabled()) {
					txtArea.click();
					GenericMethods.fnwait(1);
					txtArea.clear();
					GenericMethods.fnwait(1);
					txtArea.sendKeys(strArea);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Area field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Area field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtZipCode);
		if (intZipCode != null) {
			if (txtZipCode.isDisplayed()) {
				if (txtZipCode.isEnabled()) {
					txtZipCode.click();
					GenericMethods.fnwait(1);
					txtZipCode.clear();
					GenericMethods.fnwait(1);
					txtZipCode.sendKeys(intZipCode);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "ZipCode field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ZipCode field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtStreetName);
		if (strStreetName != null) {
			if (txtStreetName.isDisplayed()) {
				if (txtStreetName.isEnabled()) {
					txtStreetName.click();
					GenericMethods.fnwait(1);
					txtStreetName.clear();
					GenericMethods.fnwait(1);
					txtStreetName.sendKeys(strStreetName);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "StreetName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "StreetName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtDoorNo);
		if (intDoorNo != null) {
			if (txtDoorNo.isDisplayed()) {
				if (txtDoorNo.isEnabled()) {
					txtDoorNo.click();
					GenericMethods.fnwait(1);
					txtDoorNo.clear();
					GenericMethods.fnwait(1);
					txtDoorNo.sendKeys(intDoorNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "DoorNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "DoorNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoAddress);
		if (strAddress != null) {
			if (memoAddress.isDisplayed()) {
				if (memoAddress.isEnabled()) {
					memoAddress.click();
					GenericMethods.fnwait(1);
					memoAddress.clear();
					GenericMethods.fnwait(1);
					memoAddress.sendKeys(strAddress);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Address field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Address field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtRegistrationNo);
		if (intRegistrationNo != null) {
			if (txtRegistrationNo.isDisplayed()) {
				if (txtRegistrationNo.isEnabled()) {
					txtRegistrationNo.click();
					GenericMethods.fnwait(1);
					txtRegistrationNo.clear();
					GenericMethods.fnwait(1);
					txtRegistrationNo.sendKeys(intRegistrationNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "RegistrationNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "RegistrationNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLicenseNo);
		if (intLicenseNo != null) {
			if (txtLicenseNo.isDisplayed()) {
				if (txtLicenseNo.isEnabled()) {
					txtLicenseNo.click();
					GenericMethods.fnwait(1);
					txtLicenseNo.clear();
					GenericMethods.fnwait(1);
					txtLicenseNo.sendKeys(intLicenseNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "LicenseNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "LicenseNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTINNo);
		if (intTINNo != null) {
			if (txtTINNo.isDisplayed()) {
				if (txtTINNo.isEnabled()) {
					txtTINNo.click();
					GenericMethods.fnwait(1);
					txtTINNo.clear();
					GenericMethods.fnwait(1);
					txtTINNo.sendKeys(intTINNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "TINNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "TINNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCSTNo);
		if (intCSTNo != null) {
			if (txtCSTNo.isDisplayed()) {
				if (txtCSTNo.isEnabled()) {
					txtCSTNo.click();
					GenericMethods.fnwait(1);
					txtCSTNo.clear();
					GenericMethods.fnwait(1);
					txtCSTNo.sendKeys(intCSTNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CSTNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPANNo);
		if (intPANNo != null) {
			if (txtPANNo.isDisplayed()) {
				if (txtPANNo.isEnabled()) {
					txtPANNo.click();
					GenericMethods.fnwait(1);
					txtPANNo.clear();
					GenericMethods.fnwait(1);
					txtPANNo.sendKeys(intPANNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "PANNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PANNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtVATNo);
		if (intVATNo != null) {
			if (txtVATNo.isDisplayed()) {
				if (txtVATNo.isEnabled()) {
					txtVATNo.click();
					GenericMethods.fnwait(1);
					txtVATNo.clear();
					GenericMethods.fnwait(1);
					txtVATNo.sendKeys(intVATNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "VATNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "VATNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtGSTNo);
		if (intGSTNo != null) {
			if (txtGSTNo.isDisplayed()) {
				if (txtGSTNo.isEnabled()) {
					txtGSTNo.click();
					GenericMethods.fnwait(1);
					txtGSTNo.clear();
					GenericMethods.fnwait(1);
					txtGSTNo.sendKeys(intGSTNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "GSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "GSTNo field is not displayed");
			}
		}
		Click_Save_Button();
		GenericMethods.fnwait(15);
		Click_Close_Button();
		GenericMethods.fnwait(15);
		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Supplier created");
		} else {
			//fnWriteSteps("Fail", "Supplier not created");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
		
		DriverManager.getWebDriver().switchTo().frame(3);

		txtSearchBox.click();
		GenericMethods.fnwait(2);
		txtSearchBox.clear();
		GenericMethods.fnwait(10);
		txtSearchBox.sendKeys(strOrganization);
		GenericMethods.fnwait(10);
		imgSearchIcon.click();
		GenericMethods.fnwait(5);

		WebElement MasterRecordTable = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		List<WebElement> arrayMasterRecrodTableRow = MasterRecordTable.findElements(By.tagName("tr"));

		for (int rowcount = 2; rowcount <= arrayMasterRecrodTableRow.size(); rowcount++) {

			WebElement SelectDesiredRow = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[" + rowcount + "]//td[2]"));

			String RowColValue = SelectDesiredRow.getText();

			if (RowColValue.toLowerCase().equals(strOrganization.toLowerCase().trim())) {
				SelectDesiredRow.click();
				GenericMethods.fnwait(2);
				btnDelete.click();
				GenericMethods.fnwait(5);
				btnDeleteYesXpath.click();
				GenericMethods.fnwait(10);
				break;
			}
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
		
		
	}
	
	
	public void fn_verify_created_And_Edit_Supplier(String strOrganization, String strShortName, String strSegment,
			String strOwner, String strAccountManager, String strIndustry, String strPriority, String strStatus,
			String intAnnualRevenue, String strPaymentTerms, String intCreditlimit, String intCreditDays,
			String intInitialOutstandingAmount, String intPhone, String intAnotherPhone, String intFax, String strEmail,
			String strAnotherEmail, String strWebSite, String strFacebook, String strTwitter, String strLinkedln,
			String strRemarks, String strCountry, String strState, String strCity, String strArea, String intZipCode,
			String strStreetName, String intDoorNo, String strAddress, String intRegistrationNo, String intLicenseNo,
			String intTINNo, String intCSTNo, String intPANNo, String intVATNo, String intGSTNo) {
		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(2);
		Click_Add_Button();
		GenericMethods.fnwait(5);

		if (strOrganization != null) {
			if (txtOrganization.isDisplayed()) {
				if (txtOrganization.isEnabled()) {
					txtOrganization.click();
					GenericMethods.fnwait(1);
					txtOrganization.clear();
					GenericMethods.fnwait(1);
					txtOrganization.sendKeys(strOrganization);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Organization field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Organization field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Organization cannot be null");
		}

		if (strShortName != null) {
			if (txtShortName.isDisplayed()) {
				if (txtShortName.isEnabled()) {
					txtShortName.click();
					GenericMethods.fnwait(1);
					txtShortName.clear();
					GenericMethods.fnwait(1);
					txtShortName.sendKeys(strShortName);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "ShortName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ShortName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupSegment);
		if (strSegment != null) {
			if (lookupSegment.isDisplayed()) {
				if (lookupSegment.isEnabled()) {
					lookupSegment.click();
					GenericMethods.fnwait(1);
					lookupSegment.clear();
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(strSegment);
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupSegment.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Segment field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Segment field is not displayed");
			}
		}

//		GenericMethods.fn_Scroll_Web_Page(lookupOwner);
//		if (strOwner != null) {
//			if (lookupOwner.isDisplayed()) {
//				if (lookupOwner.isEnabled()) {
//					lookupOwner.click();
//					GenericMethods.fnwait(1);
//					lookupOwner.clear();
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(strOwner);
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(Keys.ARROW_DOWN);
//					GenericMethods.fnwait(1);
//					lookupOwner.sendKeys(Keys.RETURN);
//					GenericMethods.fnwait(1);
//				} else {
//					//fnWriteSteps("Fail", "Owner field is not enabled");
//				}
//			} else {
//				//fnWriteSteps("Fail", "Owner field is not displayed");
//			}
//		}

		GenericMethods.fn_Scroll_Web_Page(lookupAccountManager);
		if (strAccountManager != null) {
			if (lookupAccountManager.isDisplayed()) {
				if (lookupAccountManager.isEnabled()) {
					lookupAccountManager.click();
					GenericMethods.fnwait(1);
					lookupAccountManager.clear();
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(strAccountManager);
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupAccountManager.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AccountManager field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AccountManager field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupIndustry);
		if (strIndustry != null) {
			if (lookupIndustry.isDisplayed()) {
				if (lookupIndustry.isEnabled()) {
					lookupIndustry.click();
					GenericMethods.fnwait(1);
					lookupIndustry.clear();
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(strIndustry);
					lookupIndustry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupIndustry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Industry field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Industry field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPriority);
		if (strPriority != null) {
			if (lookupPriority.isDisplayed()) {
				if (lookupPriority.isEnabled()) {
					lookupPriority.click();
					GenericMethods.fnwait(1);
					lookupPriority.clear();
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(strPriority);
					lookupPriority.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupPriority.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Priority field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Priority field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupStatus);
		if (strStatus != null) {
			if (lookupStatus.isDisplayed()) {
				if (lookupStatus.isEnabled()) {
					lookupStatus.click();
					GenericMethods.fnwait(1);
					lookupStatus.clear();
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(strStatus);
					lookupStatus.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupStatus.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Status field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Status field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Status cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnnualRevenue);
		if (intAnnualRevenue != null) {
			if (txtAnnualRevenue.isDisplayed()) {
				if (txtAnnualRevenue.isEnabled()) {
					txtAnnualRevenue.click();
					GenericMethods.fnwait(1);
					txtAnnualRevenue.clear();
					GenericMethods.fnwait(1);
					txtAnnualRevenue.sendKeys(intAnnualRevenue);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AnnualRevenue field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnnualRevenue field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPaymentTerms);
		if (strPaymentTerms != null) {
			if (lookupPaymentTerms.isDisplayed()) {
				if (lookupPaymentTerms.isEnabled()) {
					lookupPaymentTerms.click();
					GenericMethods.fnwait(1);
					lookupPaymentTerms.clear();
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(strPaymentTerms);
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupPaymentTerms.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "PaymentTerms field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PaymentTerms field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditLimit);
		if (intCreditlimit != null) {
			if (txtCreditLimit.isDisplayed()) {
				if (txtCreditLimit.isEnabled()) {
					txtCreditLimit.click();
					GenericMethods.fnwait(1);
					txtCreditLimit.clear();
					GenericMethods.fnwait(1);
					txtCreditLimit.sendKeys(intCreditlimit);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CreditLimit field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditLimit field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditDays);
		if (intCreditDays != null) {
			if (txtCreditDays.isDisplayed()) {
				if (txtCreditDays.isEnabled()) {
					txtCreditDays.click();
					GenericMethods.fnwait(1);
					txtCreditDays.clear();
					GenericMethods.fnwait(1);
					txtCreditDays.sendKeys(intCreditDays);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CreditDays field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditDays field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtInitialOutstandingAmount);
		if (intInitialOutstandingAmount != null) {
			if (txtInitialOutstandingAmount.isDisplayed()) {
				if (txtInitialOutstandingAmount.isEnabled()) {
					txtInitialOutstandingAmount.click();
					GenericMethods.fnwait(1);
					txtInitialOutstandingAmount.clear();
					GenericMethods.fnwait(1);
					txtInitialOutstandingAmount.sendKeys(intInitialOutstandingAmount);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "InitialOutstandingAmount field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "InitialOutstandingAmount field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPhone);
		if (intPhone != null) {
			if (txtPhone.isDisplayed()) {
				if (txtPhone.isEnabled()) {
					txtPhone.click();
					GenericMethods.fnwait(1);
					txtPhone.clear();
					GenericMethods.fnwait(1);
					txtPhone.sendKeys(intPhone);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Phone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Phone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnotherPhone);
		if (intAnotherPhone != null) {
			if (txtAnotherPhone.isDisplayed()) {
				if (txtAnotherPhone.isEnabled()) {
					txtAnotherPhone.click();
					GenericMethods.fnwait(1);
					txtAnotherPhone.clear();
					GenericMethods.fnwait(1);
					txtAnotherPhone.sendKeys(intAnotherPhone);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AnotherPhone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnotherPhone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFax);
		if (intFax != null) {
			if (txtFax.isDisplayed()) {
				if (txtFax.isEnabled()) {
					txtFax.click();
					GenericMethods.fnwait(1);
					txtFax.clear();
					GenericMethods.fnwait(1);
					txtFax.sendKeys(intFax);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Fax field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Fax field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtEmail);
		if (strEmail != null) {
			if (txtEmail.isDisplayed()) {
				if (txtEmail.isEnabled()) {
					txtEmail.click();
					GenericMethods.fnwait(1);
					txtEmail.clear();
					GenericMethods.fnwait(1);
					txtEmail.sendKeys(strEmail);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Email field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Email field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAlternateEmail);
		if (strAnotherEmail != null) {
			if (txtAlternateEmail.isDisplayed()) {
				if (txtAlternateEmail.isEnabled()) {
					txtAlternateEmail.click();
					GenericMethods.fnwait(1);
					txtAlternateEmail.clear();
					GenericMethods.fnwait(1);
					txtAlternateEmail.sendKeys(strAnotherEmail);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "AlternateEmail field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AlternateEmail field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtWebsite);
		if (strWebSite != null) {
			if (txtWebsite.isDisplayed()) {
				if (txtWebsite.isEnabled()) {
					txtWebsite.click();
					GenericMethods.fnwait(1);
					txtWebsite.clear();
					GenericMethods.fnwait(1);
					txtWebsite.sendKeys(strWebSite);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Website field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Website field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFacebook);
		if (strFacebook != null) {
			if (txtFacebook.isDisplayed()) {
				if (txtFacebook.isEnabled()) {
					txtFacebook.click();
					GenericMethods.fnwait(1);
					txtFacebook.clear();
					GenericMethods.fnwait(1);
					txtFacebook.sendKeys(strFacebook);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Facebook field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Facebook field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTwitter);
		if (strTwitter != null) {
			if (txtTwitter.isDisplayed()) {
				if (txtTwitter.isEnabled()) {
					txtTwitter.click();
					GenericMethods.fnwait(1);
					txtTwitter.clear();
					GenericMethods.fnwait(1);
					txtTwitter.sendKeys(strTwitter);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Twitter field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Twitter field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLinkedln);
		if (strLinkedln != null) {
			if (txtLinkedln.isDisplayed()) {
				if (txtLinkedln.isEnabled()) {
					txtLinkedln.click();
					GenericMethods.fnwait(1);
					txtLinkedln.clear();
					GenericMethods.fnwait(1);
					txtLinkedln.sendKeys(strLinkedln);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Linkedln field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Linkedln field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoRemarks);
		if (strRemarks != null) {
			if (memoRemarks.isDisplayed()) {
				if (memoRemarks.isEnabled()) {
					memoRemarks.click();
					GenericMethods.fnwait(1);
					memoRemarks.clear();
					GenericMethods.fnwait(1);
					memoRemarks.sendKeys(strRemarks);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Remarks field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Remarks field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCountry);
		if (strCountry != null) {
			if (lookupCountry.isDisplayed()) {
				if (lookupCountry.isEnabled()) {
					lookupCountry.click();
					GenericMethods.fnwait(1);
					lookupCountry.clear();
					GenericMethods.fnwait(5);
					lookupCountry.sendKeys(strCountry);
					lookupCountry.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupCountry.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCountry.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "Country field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Country field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "Country cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(lookupState);
		if (strState != null) {
			if (lookupState.isDisplayed()) {
				if (lookupState.isEnabled()) {
					lookupState.click();
					GenericMethods.fnwait(1);
					lookupState.clear();
					GenericMethods.fnwait(5);
					lookupState.sendKeys(strState);
					lookupState.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupState.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupState.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "State field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "State field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "State cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCity);
		if (strCity != null) {
			if (lookupCity.isDisplayed()) {
				if (lookupCity.isEnabled()) {
					lookupCity.click();
					GenericMethods.fnwait(1);
					lookupCity.clear();
					GenericMethods.fnwait(5);
					lookupCity.sendKeys(strCity);
					lookupCity.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(10);
					lookupCity.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupCity.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(10);
				} else {
					//fnWriteSteps("Fail", "City field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "City field is not displayed");
			}
		} else {
			//fnWriteSteps("Fail", "City cannot be null");
		}

		GenericMethods.fn_Scroll_Web_Page(txtArea);
		if (strArea != null) {
			if (txtArea.isDisplayed()) {
				if (txtArea.isEnabled()) {
					txtArea.click();
					GenericMethods.fnwait(1);
					txtArea.clear();
					GenericMethods.fnwait(1);
					txtArea.sendKeys(strArea);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Area field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Area field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtZipCode);
		if (intZipCode != null) {
			if (txtZipCode.isDisplayed()) {
				if (txtZipCode.isEnabled()) {
					txtZipCode.click();
					GenericMethods.fnwait(1);
					txtZipCode.clear();
					GenericMethods.fnwait(1);
					txtZipCode.sendKeys(intZipCode);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "ZipCode field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ZipCode field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtStreetName);
		if (strStreetName != null) {
			if (txtStreetName.isDisplayed()) {
				if (txtStreetName.isEnabled()) {
					txtStreetName.click();
					GenericMethods.fnwait(1);
					txtStreetName.clear();
					GenericMethods.fnwait(1);
					txtStreetName.sendKeys(strStreetName);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "StreetName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "StreetName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtDoorNo);
		if (intDoorNo != null) {
			if (txtDoorNo.isDisplayed()) {
				if (txtDoorNo.isEnabled()) {
					txtDoorNo.click();
					GenericMethods.fnwait(1);
					txtDoorNo.clear();
					GenericMethods.fnwait(1);
					txtDoorNo.sendKeys(intDoorNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "DoorNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "DoorNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoAddress);
		if (strAddress != null) {
			if (memoAddress.isDisplayed()) {
				if (memoAddress.isEnabled()) {
					memoAddress.click();
					GenericMethods.fnwait(1);
					memoAddress.clear();
					GenericMethods.fnwait(1);
					memoAddress.sendKeys(strAddress);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "Address field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Address field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtRegistrationNo);
		if (intRegistrationNo != null) {
			if (txtRegistrationNo.isDisplayed()) {
				if (txtRegistrationNo.isEnabled()) {
					txtRegistrationNo.click();
					GenericMethods.fnwait(1);
					txtRegistrationNo.clear();
					GenericMethods.fnwait(1);
					txtRegistrationNo.sendKeys(intRegistrationNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "RegistrationNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "RegistrationNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLicenseNo);
		if (intLicenseNo != null) {
			if (txtLicenseNo.isDisplayed()) {
				if (txtLicenseNo.isEnabled()) {
					txtLicenseNo.click();
					GenericMethods.fnwait(1);
					txtLicenseNo.clear();
					GenericMethods.fnwait(1);
					txtLicenseNo.sendKeys(intLicenseNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "LicenseNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "LicenseNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTINNo);
		if (intTINNo != null) {
			if (txtTINNo.isDisplayed()) {
				if (txtTINNo.isEnabled()) {
					txtTINNo.click();
					GenericMethods.fnwait(1);
					txtTINNo.clear();
					GenericMethods.fnwait(1);
					txtTINNo.sendKeys(intTINNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "TINNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "TINNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCSTNo);
		if (intCSTNo != null) {
			if (txtCSTNo.isDisplayed()) {
				if (txtCSTNo.isEnabled()) {
					txtCSTNo.click();
					GenericMethods.fnwait(1);
					txtCSTNo.clear();
					GenericMethods.fnwait(1);
					txtCSTNo.sendKeys(intCSTNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "CSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CSTNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPANNo);
		if (intPANNo != null) {
			if (txtPANNo.isDisplayed()) {
				if (txtPANNo.isEnabled()) {
					txtPANNo.click();
					GenericMethods.fnwait(1);
					txtPANNo.clear();
					GenericMethods.fnwait(1);
					txtPANNo.sendKeys(intPANNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "PANNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PANNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtVATNo);
		if (intVATNo != null) {
			if (txtVATNo.isDisplayed()) {
				if (txtVATNo.isEnabled()) {
					txtVATNo.click();
					GenericMethods.fnwait(1);
					txtVATNo.clear();
					GenericMethods.fnwait(1);
					txtVATNo.sendKeys(intVATNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "VATNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "VATNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtGSTNo);
		if (intGSTNo != null) {
			if (txtGSTNo.isDisplayed()) {
				if (txtGSTNo.isEnabled()) {
					txtGSTNo.click();
					GenericMethods.fnwait(1);
					txtGSTNo.clear();
					GenericMethods.fnwait(1);
					txtGSTNo.sendKeys(intGSTNo);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "GSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "GSTNo field is not displayed");
			}
		}
		Click_Save_Button();
		GenericMethods.fnwait(15);
		Click_Close_Button();
		GenericMethods.fnwait(15);
		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Supplier created");
		} else {
			//fnWriteSteps("Fail", "Supplier not created");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
		
		
		
		//----------------------------------------------------------------------------
		
		
		DriverManager.getWebDriver().switchTo().frame(3);
		fn_search_and_Select_record(strOrganization);
		GenericMethods.fnwait(5);
		Click_Edit_Button();
		GenericMethods.fnwait(10);

		if (strOrganization != null) {
			if (txtOrganization.isDisplayed()) {
				if (txtOrganization.isEnabled()) {
					if (txtOrganization.getText().toLowerCase().trim().equals(strOrganization.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Organization field value got saved");
					} else {
						//fnWriteSteps("Fail", "Organization field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Organization field is not enable");
				}

			} else {
				//fnWriteSteps("Fail", "Organization field is not displaying");
			}
		}

		if (strShortName != null) {
			if (txtShortName.isDisplayed()) {
				if (txtShortName.isEnabled()) {
					if (txtShortName.getText().toLowerCase().trim().equals(strShortName.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "ShortName field value got saved");
					} else {
						//fnWriteSteps("Fail", "ShortName field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "ShortName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ShortName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupSegment);
		if (strSegment != null) {
			if (lookupSegment.isDisplayed()) {
				if (lookupSegment.isEnabled()) {
					if (lookupSegment.getText().toLowerCase().trim().equals(strSegment.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Segment field value got saved");
					} else {
						//fnWriteSteps("Fail", "Segment field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Segment field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Segment field is not displayed");
			}
		}

//		GenericMethods.fn_Scroll_Web_Page(lookupOwner);
//		if (strOwner != null) {
//			if (lookupOwner.isDisplayed()) {
//				if (lookupOwner.isEnabled()) {
//					if (lookupOwner.getText().toLowerCase().trim().equals(strOwner.toLowerCase().trim())) {
//						//fnWriteSteps("Fail", "Owner field value got saved");
//					} else {
//						//fnWriteSteps("Fail", "Owner field value didn't get saved");
//					}
//				} else {
//					//fnWriteSteps("Fail", "Owner field is not enabled");
//				}
//			} else {
//				//fnWriteSteps("Fail", "Owner field is not displayed");
//			}
//		}

		GenericMethods.fn_Scroll_Web_Page(lookupAccountManager);
		if (strAccountManager != null) {
			if (lookupAccountManager.isDisplayed()) {
				if (lookupAccountManager.isEnabled()) {
					if (lookupAccountManager.getText().toLowerCase().trim()
							.equals(strAccountManager.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AccountManager field value got saved");
					} else {
						//fnWriteSteps("Fail", "AccountManager field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AccountManager field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AccountManager field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupIndustry);
		if (strIndustry != null) {
			if (lookupIndustry.isDisplayed()) {
				if (lookupIndustry.isEnabled()) {
					if (lookupIndustry.getText().toLowerCase().trim().equals(strIndustry.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Industry field value got saved");
					} else {
						//fnWriteSteps("Fail", "Industry field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Industry field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Industry field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPriority);
		if (strPriority != null) {
			if (lookupPriority.isDisplayed()) {
				if (lookupPriority.isEnabled()) {
					if (lookupPriority.getText().toLowerCase().trim().equals(strPriority.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Priority field value got saved");
					} else {
						//fnWriteSteps("Fail", "Priority field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Priority field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Priority field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupStatus);
		if (strStatus != null) {
			if (lookupStatus.isDisplayed()) {
				if (lookupStatus.isEnabled()) {
					if (lookupStatus.getText().toLowerCase().trim().equals(strStatus.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Status field value got saved");
					} else {
						//fnWriteSteps("Fail", "Status field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Status field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Status field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnnualRevenue);
		if (intAnnualRevenue != null) {
			if (txtAnnualRevenue.isDisplayed()) {
				if (txtAnnualRevenue.isEnabled()) {
					if (txtAnnualRevenue.getText().toLowerCase().trim().equals(intAnnualRevenue.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AnnualRevenue field value got saved");
					} else {
						//fnWriteSteps("Fail", "AnnualRevenue field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AnnualRevenue field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnnualRevenue field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPaymentTerms);
		if (strPaymentTerms != null) {
			if (lookupPaymentTerms.isDisplayed()) {
				if (lookupPaymentTerms.isEnabled()) {
					if (lookupPaymentTerms.getText().toLowerCase().trim()
							.equals(strPaymentTerms.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "PaymentTerms field value got saved");
					} else {
						//fnWriteSteps("Fail", "PaymentTerms field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "PaymentTerms field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PaymentTerms field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditLimit);
		if (intCreditlimit != null) {
			if (txtCreditLimit.isDisplayed()) {
				if (txtCreditLimit.isEnabled()) {
					if (txtCreditLimit.getText().toLowerCase().trim().equals(intCreditlimit.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "CreditLimit field value got saved");
					} else {
						//fnWriteSteps("Fail", "CreditLimit field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "CreditLimit field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditLimit field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditDays);
		if (intCreditDays != null) {
			if (txtCreditDays.isDisplayed()) {
				if (txtCreditDays.isEnabled()) {
					if (txtCreditDays.getText().toLowerCase().trim().equals(intCreditDays.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "CreditDays field value got saved");
					} else {
						//fnWriteSteps("Fail", "CreditDays field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "CreditDays field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditDays field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtInitialOutstandingAmount);
		if (intInitialOutstandingAmount != null) {
			if (txtInitialOutstandingAmount.isDisplayed()) {
				if (txtInitialOutstandingAmount.isEnabled()) {
					if (txtInitialOutstandingAmount.getText().toLowerCase().trim()
							.equals(intInitialOutstandingAmount.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "InitialOutstandingAmount field value got saved");
					} else {
						//fnWriteSteps("Fail", "InitialOutstandingAmount field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "InitialOutstandingAmount field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "InitialOutstandingAmount field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPhone);
		if (intPhone != null) {
			if (txtPhone.isDisplayed()) {
				if (txtPhone.isEnabled()) {
					if (txtPhone.getText().toLowerCase().trim().equals(intPhone.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Phone field value got saved");
					} else {
						//fnWriteSteps("Fail", "Phone field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Phone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Phone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnotherPhone);
		if (intAnotherPhone != null) {
			if (txtAnotherPhone.isDisplayed()) {
				if (txtAnotherPhone.isEnabled()) {
					if (txtAnotherPhone.getText().toLowerCase().trim().equals(intAnotherPhone.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AnotherPhone field value got saved");
					} else {
						//fnWriteSteps("Fail", "AnotherPhone field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AnotherPhone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnotherPhone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFax);
		if (intFax != null) {
			if (txtFax.isDisplayed()) {
				if (txtFax.isEnabled()) {
					if (txtFax.getText().toLowerCase().trim().equals(intFax.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Fax field value got saved");
					} else {
						//fnWriteSteps("Fail", "Fax field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Fax field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Fax field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtEmail);
		if (strEmail != null) {
			if (txtEmail.isDisplayed()) {
				if (txtEmail.isEnabled()) {
					if (txtEmail.getText().toLowerCase().trim().equals(strEmail.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Email field value got saved");
					} else {
						//fnWriteSteps("Fail", "Email field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Email field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Email field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAlternateEmail);
		if (strAnotherEmail != null) {
			if (txtAlternateEmail.isDisplayed()) {
				if (txtAlternateEmail.isEnabled()) {
					if (txtAlternateEmail.getText().toLowerCase().trim().equals(strAnotherEmail.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AlternateEmail field value got saved");
					} else {
						//fnWriteSteps("Fail", "AlternateEmail field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AlternateEmail field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AlternateEmail field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtWebsite);
		if (strWebSite != null) {
			if (txtWebsite.isDisplayed()) {
				if (txtWebsite.isEnabled()) {
					if (txtWebsite.getText().toLowerCase().trim().equals(strWebSite.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Website field value got saved");
					} else {
						//fnWriteSteps("Fail", "Website field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Website field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Website field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFacebook);
		if (strFacebook != null) {
			if (txtFacebook.isDisplayed()) {
				if (txtFacebook.isEnabled()) {
					if (txtFacebook.getText().toLowerCase().trim().equals(strFacebook.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Facebook field value got saved");
					} else {
						//fnWriteSteps("Fail", "Facebook field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Facebook field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Facebook field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTwitter);
		if (strTwitter != null) {
			if (txtTwitter.isDisplayed()) {
				if (txtTwitter.isEnabled()) {
					if (txtTwitter.getText().toLowerCase().trim().equals(strTwitter.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Twitter field value got saved");
					} else {
						//fnWriteSteps("Fail", "Twitter field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Twitter field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Twitter field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLinkedln);
		if (strLinkedln != null) {
			if (txtLinkedln.isDisplayed()) {
				if (txtLinkedln.isEnabled()) {
					if (txtLinkedln.getText().toLowerCase().trim().equals(strLinkedln.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Linkedln field value got saved");
					} else {
						//fnWriteSteps("Fail", "Linkedln field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Linkedln field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Linkedln field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoRemarks);
		if (strRemarks != null) {
			if (memoRemarks.isDisplayed()) {
				if (memoRemarks.isEnabled()) {
					if (memoRemarks.getText().toLowerCase().trim().equals(strRemarks.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Remarks field value got saved");
					} else {
						//fnWriteSteps("Fail", "Remarks field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Remarks field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Remarks field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCountry);
		if (strCountry != null) {
			if (lookupCountry.isDisplayed()) {
				if (lookupCountry.isEnabled()) {
					if (lookupCountry.getText().toLowerCase().trim().equals(strCountry.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Country field value got saved");
					} else {
						//fnWriteSteps("Fail", "Country field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Country field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Country field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupState);
		if (strState != null) {
			if (lookupState.isDisplayed()) {
				if (lookupState.isEnabled()) {
					if (lookupState.getText().toLowerCase().trim().equals(strState.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "State field value got saved");
					} else {
						//fnWriteSteps("Fail", "State field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "State field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "State field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCity);
		if (strCity != null) {
			if (lookupCity.isDisplayed()) {
				if (lookupCity.isEnabled()) {
					if (lookupCity.getText().toLowerCase().trim().equals(strCity.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "City field value got saved");
					} else {
						//fnWriteSteps("Fail", "City field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "City field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "City field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtArea);
		if (strArea != null) {
			if (txtArea.isDisplayed()) {
				if (txtArea.isEnabled()) {
					if (txtArea.getText().toLowerCase().trim().equals(strArea.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Area field value got saved");
					} else {
						//fnWriteSteps("Fail", "Area field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Area field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Area field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtZipCode);
		if (intZipCode != null) {
			if (txtZipCode.isDisplayed()) {
				if (txtZipCode.isEnabled()) {
					if (txtZipCode.getText().toLowerCase().trim().equals(intZipCode.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "ZipCode field value got saved");
					} else {
						//fnWriteSteps("Fail", "ZipCode field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "ZipCode field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ZipCode field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtStreetName);
		if (strStreetName != null) {
			if (txtStreetName.isDisplayed()) {
				if (txtStreetName.isEnabled()) {
					if (txtStreetName.getText().toLowerCase().trim().equals(strStreetName.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "StreetName field value got saved");
					} else {
						//fnWriteSteps("Fail", "StreetName field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "StreetName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "StreetName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtDoorNo);
		if (intDoorNo != null) {
			if (txtDoorNo.isDisplayed()) {
				if (txtDoorNo.isEnabled()) {
					if (txtDoorNo.getText().toLowerCase().trim().equals(intDoorNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "DoorNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "DoorNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "DoorNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "DoorNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoAddress);
		if (strAddress != null) {
			if (memoAddress.isDisplayed()) {
				if (memoAddress.isEnabled()) {
					if (memoAddress.getText().toLowerCase().trim().equals(strAddress.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Address field value got saved");
					} else {
						//fnWriteSteps("Fail", "Address field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Address field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Address field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtRegistrationNo);
		if (intRegistrationNo != null) {
			if (txtRegistrationNo.isDisplayed()) {
				if (txtRegistrationNo.isEnabled()) {
					if (txtRegistrationNo.getText().toLowerCase().trim()
							.equals(intRegistrationNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "RegistrationNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "RegistrationNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "RegistrationNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "RegistrationNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLicenseNo);
		if (intLicenseNo != null) {
			if (txtLicenseNo.isDisplayed()) {
				if (txtLicenseNo.isEnabled()) {
					if (txtLicenseNo.getText().toLowerCase().trim().equals(intLicenseNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "LicenseNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "LicenseNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "LicenseNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "LicenseNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTINNo);
		if (intTINNo != null) {
			if (txtTINNo.isDisplayed()) {
				if (txtTINNo.isEnabled()) {
					if (txtTINNo.getText().toLowerCase().trim().equals(intTINNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "TINNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "TINNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "TINNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "TINNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCSTNo);
		if (intCSTNo != null) {
			if (txtCSTNo.isDisplayed()) {
				if (txtCSTNo.isEnabled()) {
					if (txtCSTNo.getText().toLowerCase().trim().equals(strOrganization.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "CSTNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "CSTNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "CSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CSTNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPANNo);
		if (intPANNo != null) {
			if (txtPANNo.isDisplayed()) {
				if (txtPANNo.isEnabled()) {
					if (txtPANNo.getText().toLowerCase().trim().equals(intPANNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "PANNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "PANNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "PANNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PANNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtVATNo);
		if (intVATNo != null) {
			if (txtVATNo.isDisplayed()) {
				if (txtVATNo.isEnabled()) {
					if (txtVATNo.getText().toLowerCase().trim().equals(intVATNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "VATNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "VATNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "VATNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "VATNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtGSTNo);
		if (intGSTNo != null) {
			if (txtGSTNo.isDisplayed()) {
				if (txtGSTNo.isEnabled()) {
					if (txtGSTNo.getText().toLowerCase().trim().equals(intGSTNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "GSTNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "GSTNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "GSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "GSTNo field is not displayed");
			}
		}
		Click_Close_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().parentFrame();
		
	}
	
	
	
	
	
	
	
	

	public void fn_Verify_Created_Supplier(String strOrganization, String strShortName, String strSegment,
			String strOwner, String strAccountManager, String strIndustry, String strPriority, String strStatus,
			String intAnnualRevenue, String strPaymentTerms, String intCreditlimit, String intCreditDays,
			String intInitialOutstandingAmount, String intPhone, String intAnotherPhone, String intFax, String strEmail,
			String strAnotherEmail, String strWebSite, String strFacebook, String strTwitter, String strLinkedln,
			String strRemarks, String strCountry, String strState, String strCity, String strArea, String intZipCode,
			String strStreetName, String intDoorNo, String strAddress, String intRegistrationNo, String intLicenseNo,
			String intTINNo, String intCSTNo, String intPANNo, String intVATNo, String intGSTNo) {
		DriverManager.getWebDriver().switchTo().frame(3);
		fn_search_and_Select_record(strOrganization);
		GenericMethods.fnwait(5);
		Click_Edit_Button();
		GenericMethods.fnwait(10);

		if (strOrganization != null) {
			if (txtOrganization.isDisplayed()) {
				if (txtOrganization.isEnabled()) {
					if (txtOrganization.getText().toLowerCase().trim().equals(strOrganization.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Organization field value got saved");
					} else {
						//fnWriteSteps("Fail", "Organization field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Organization field is not enable");
				}

			} else {
				//fnWriteSteps("Fail", "Organization field is not displaying");
			}
		}

		if (strShortName != null) {
			if (txtShortName.isDisplayed()) {
				if (txtShortName.isEnabled()) {
					if (txtShortName.getText().toLowerCase().trim().equals(strShortName.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "ShortName field value got saved");
					} else {
						//fnWriteSteps("Fail", "ShortName field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "ShortName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ShortName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupSegment);
		if (strSegment != null) {
			if (lookupSegment.isDisplayed()) {
				if (lookupSegment.isEnabled()) {
					if (lookupSegment.getText().toLowerCase().trim().equals(strSegment.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Segment field value got saved");
					} else {
						//fnWriteSteps("Fail", "Segment field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Segment field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Segment field is not displayed");
			}
		}

//		GenericMethods.fn_Scroll_Web_Page(lookupOwner);
//		if (strOwner != null) {
//			if (lookupOwner.isDisplayed()) {
//				if (lookupOwner.isEnabled()) {
//					if (lookupOwner.getText().toLowerCase().trim().equals(strOwner.toLowerCase().trim())) {
//						//fnWriteSteps("Fail", "Owner field value got saved");
//					} else {
//						//fnWriteSteps("Fail", "Owner field value didn't get saved");
//					}
//				} else {
//					//fnWriteSteps("Fail", "Owner field is not enabled");
//				}
//			} else {
//				//fnWriteSteps("Fail", "Owner field is not displayed");
//			}
//		}

		GenericMethods.fn_Scroll_Web_Page(lookupAccountManager);
		if (strAccountManager != null) {
			if (lookupAccountManager.isDisplayed()) {
				if (lookupAccountManager.isEnabled()) {
					if (lookupAccountManager.getText().toLowerCase().trim()
							.equals(strAccountManager.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AccountManager field value got saved");
					} else {
						//fnWriteSteps("Fail", "AccountManager field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AccountManager field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AccountManager field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupIndustry);
		if (strIndustry != null) {
			if (lookupIndustry.isDisplayed()) {
				if (lookupIndustry.isEnabled()) {
					if (lookupIndustry.getText().toLowerCase().trim().equals(strIndustry.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Industry field value got saved");
					} else {
						//fnWriteSteps("Fail", "Industry field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Industry field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Industry field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPriority);
		if (strPriority != null) {
			if (lookupPriority.isDisplayed()) {
				if (lookupPriority.isEnabled()) {
					if (lookupPriority.getText().toLowerCase().trim().equals(strPriority.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Priority field value got saved");
					} else {
						//fnWriteSteps("Fail", "Priority field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Priority field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Priority field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupStatus);
		if (strStatus != null) {
			if (lookupStatus.isDisplayed()) {
				if (lookupStatus.isEnabled()) {
					if (lookupStatus.getText().toLowerCase().trim().equals(strStatus.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Status field value got saved");
					} else {
						//fnWriteSteps("Fail", "Status field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Status field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Status field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnnualRevenue);
		if (intAnnualRevenue != null) {
			if (txtAnnualRevenue.isDisplayed()) {
				if (txtAnnualRevenue.isEnabled()) {
					if (txtAnnualRevenue.getText().toLowerCase().trim().equals(intAnnualRevenue.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AnnualRevenue field value got saved");
					} else {
						//fnWriteSteps("Fail", "AnnualRevenue field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AnnualRevenue field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnnualRevenue field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupPaymentTerms);
		if (strPaymentTerms != null) {
			if (lookupPaymentTerms.isDisplayed()) {
				if (lookupPaymentTerms.isEnabled()) {
					if (lookupPaymentTerms.getText().toLowerCase().trim()
							.equals(strPaymentTerms.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "PaymentTerms field value got saved");
					} else {
						//fnWriteSteps("Fail", "PaymentTerms field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "PaymentTerms field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PaymentTerms field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditLimit);
		if (intCreditlimit != null) {
			if (txtCreditLimit.isDisplayed()) {
				if (txtCreditLimit.isEnabled()) {
					if (txtCreditLimit.getText().toLowerCase().trim().equals(intCreditlimit.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "CreditLimit field value got saved");
					} else {
						//fnWriteSteps("Fail", "CreditLimit field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "CreditLimit field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditLimit field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCreditDays);
		if (intCreditDays != null) {
			if (txtCreditDays.isDisplayed()) {
				if (txtCreditDays.isEnabled()) {
					if (txtCreditDays.getText().toLowerCase().trim().equals(intCreditDays.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "CreditDays field value got saved");
					} else {
						//fnWriteSteps("Fail", "CreditDays field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "CreditDays field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CreditDays field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtInitialOutstandingAmount);
		if (intInitialOutstandingAmount != null) {
			if (txtInitialOutstandingAmount.isDisplayed()) {
				if (txtInitialOutstandingAmount.isEnabled()) {
					if (txtInitialOutstandingAmount.getText().toLowerCase().trim()
							.equals(intInitialOutstandingAmount.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "InitialOutstandingAmount field value got saved");
					} else {
						//fnWriteSteps("Fail", "InitialOutstandingAmount field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "InitialOutstandingAmount field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "InitialOutstandingAmount field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPhone);
		if (intPhone != null) {
			if (txtPhone.isDisplayed()) {
				if (txtPhone.isEnabled()) {
					if (txtPhone.getText().toLowerCase().trim().equals(intPhone.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Phone field value got saved");
					} else {
						//fnWriteSteps("Fail", "Phone field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Phone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Phone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAnotherPhone);
		if (intAnotherPhone != null) {
			if (txtAnotherPhone.isDisplayed()) {
				if (txtAnotherPhone.isEnabled()) {
					if (txtAnotherPhone.getText().toLowerCase().trim().equals(intAnotherPhone.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AnotherPhone field value got saved");
					} else {
						//fnWriteSteps("Fail", "AnotherPhone field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AnotherPhone field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AnotherPhone field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFax);
		if (intFax != null) {
			if (txtFax.isDisplayed()) {
				if (txtFax.isEnabled()) {
					if (txtFax.getText().toLowerCase().trim().equals(intFax.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Fax field value got saved");
					} else {
						//fnWriteSteps("Fail", "Fax field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Fax field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Fax field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtEmail);
		if (strEmail != null) {
			if (txtEmail.isDisplayed()) {
				if (txtEmail.isEnabled()) {
					if (txtEmail.getText().toLowerCase().trim().equals(strEmail.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Email field value got saved");
					} else {
						//fnWriteSteps("Fail", "Email field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Email field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Email field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtAlternateEmail);
		if (strAnotherEmail != null) {
			if (txtAlternateEmail.isDisplayed()) {
				if (txtAlternateEmail.isEnabled()) {
					if (txtAlternateEmail.getText().toLowerCase().trim().equals(strAnotherEmail.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "AlternateEmail field value got saved");
					} else {
						//fnWriteSteps("Fail", "AlternateEmail field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "AlternateEmail field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "AlternateEmail field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtWebsite);
		if (strWebSite != null) {
			if (txtWebsite.isDisplayed()) {
				if (txtWebsite.isEnabled()) {
					if (txtWebsite.getText().toLowerCase().trim().equals(strWebSite.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Website field value got saved");
					} else {
						//fnWriteSteps("Fail", "Website field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Website field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Website field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtFacebook);
		if (strFacebook != null) {
			if (txtFacebook.isDisplayed()) {
				if (txtFacebook.isEnabled()) {
					if (txtFacebook.getText().toLowerCase().trim().equals(strFacebook.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Facebook field value got saved");
					} else {
						//fnWriteSteps("Fail", "Facebook field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Facebook field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Facebook field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTwitter);
		if (strTwitter != null) {
			if (txtTwitter.isDisplayed()) {
				if (txtTwitter.isEnabled()) {
					if (txtTwitter.getText().toLowerCase().trim().equals(strTwitter.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Twitter field value got saved");
					} else {
						//fnWriteSteps("Fail", "Twitter field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Twitter field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Twitter field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLinkedln);
		if (strLinkedln != null) {
			if (txtLinkedln.isDisplayed()) {
				if (txtLinkedln.isEnabled()) {
					if (txtLinkedln.getText().toLowerCase().trim().equals(strLinkedln.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Linkedln field value got saved");
					} else {
						//fnWriteSteps("Fail", "Linkedln field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Linkedln field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Linkedln field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoRemarks);
		if (strRemarks != null) {
			if (memoRemarks.isDisplayed()) {
				if (memoRemarks.isEnabled()) {
					if (memoRemarks.getText().toLowerCase().trim().equals(strRemarks.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Remarks field value got saved");
					} else {
						//fnWriteSteps("Fail", "Remarks field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Remarks field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Remarks field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCountry);
		if (strCountry != null) {
			if (lookupCountry.isDisplayed()) {
				if (lookupCountry.isEnabled()) {
					if (lookupCountry.getText().toLowerCase().trim().equals(strCountry.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Country field value got saved");
					} else {
						//fnWriteSteps("Fail", "Country field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Country field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Country field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupState);
		if (strState != null) {
			if (lookupState.isDisplayed()) {
				if (lookupState.isEnabled()) {
					if (lookupState.getText().toLowerCase().trim().equals(strState.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "State field value got saved");
					} else {
						//fnWriteSteps("Fail", "State field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "State field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "State field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(lookupCity);
		if (strCity != null) {
			if (lookupCity.isDisplayed()) {
				if (lookupCity.isEnabled()) {
					if (lookupCity.getText().toLowerCase().trim().equals(strCity.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "City field value got saved");
					} else {
						//fnWriteSteps("Fail", "City field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "City field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "City field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtArea);
		if (strArea != null) {
			if (txtArea.isDisplayed()) {
				if (txtArea.isEnabled()) {
					if (txtArea.getText().toLowerCase().trim().equals(strArea.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Area field value got saved");
					} else {
						//fnWriteSteps("Fail", "Area field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Area field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Area field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtZipCode);
		if (intZipCode != null) {
			if (txtZipCode.isDisplayed()) {
				if (txtZipCode.isEnabled()) {
					if (txtZipCode.getText().toLowerCase().trim().equals(intZipCode.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "ZipCode field value got saved");
					} else {
						//fnWriteSteps("Fail", "ZipCode field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "ZipCode field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "ZipCode field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtStreetName);
		if (strStreetName != null) {
			if (txtStreetName.isDisplayed()) {
				if (txtStreetName.isEnabled()) {
					if (txtStreetName.getText().toLowerCase().trim().equals(strStreetName.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "StreetName field value got saved");
					} else {
						//fnWriteSteps("Fail", "StreetName field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "StreetName field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "StreetName field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtDoorNo);
		if (intDoorNo != null) {
			if (txtDoorNo.isDisplayed()) {
				if (txtDoorNo.isEnabled()) {
					if (txtDoorNo.getText().toLowerCase().trim().equals(intDoorNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "DoorNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "DoorNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "DoorNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "DoorNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(memoAddress);
		if (strAddress != null) {
			if (memoAddress.isDisplayed()) {
				if (memoAddress.isEnabled()) {
					if (memoAddress.getText().toLowerCase().trim().equals(strAddress.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "Address field value got saved");
					} else {
						//fnWriteSteps("Fail", "Address field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "Address field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "Address field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtRegistrationNo);
		if (intRegistrationNo != null) {
			if (txtRegistrationNo.isDisplayed()) {
				if (txtRegistrationNo.isEnabled()) {
					if (txtRegistrationNo.getText().toLowerCase().trim()
							.equals(intRegistrationNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "RegistrationNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "RegistrationNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "RegistrationNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "RegistrationNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtLicenseNo);
		if (intLicenseNo != null) {
			if (txtLicenseNo.isDisplayed()) {
				if (txtLicenseNo.isEnabled()) {
					if (txtLicenseNo.getText().toLowerCase().trim().equals(intLicenseNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "LicenseNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "LicenseNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "LicenseNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "LicenseNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtTINNo);
		if (intTINNo != null) {
			if (txtTINNo.isDisplayed()) {
				if (txtTINNo.isEnabled()) {
					if (txtTINNo.getText().toLowerCase().trim().equals(intTINNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "TINNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "TINNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "TINNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "TINNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtCSTNo);
		if (intCSTNo != null) {
			if (txtCSTNo.isDisplayed()) {
				if (txtCSTNo.isEnabled()) {
					if (txtCSTNo.getText().toLowerCase().trim().equals(strOrganization.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "CSTNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "CSTNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "CSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "CSTNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtPANNo);
		if (intPANNo != null) {
			if (txtPANNo.isDisplayed()) {
				if (txtPANNo.isEnabled()) {
					if (txtPANNo.getText().toLowerCase().trim().equals(intPANNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "PANNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "PANNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "PANNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "PANNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtVATNo);
		if (intVATNo != null) {
			if (txtVATNo.isDisplayed()) {
				if (txtVATNo.isEnabled()) {
					if (txtVATNo.getText().toLowerCase().trim().equals(intVATNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "VATNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "VATNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "VATNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "VATNo field is not displayed");
			}
		}

		GenericMethods.fn_Scroll_Web_Page(txtGSTNo);
		if (intGSTNo != null) {
			if (txtGSTNo.isDisplayed()) {
				if (txtGSTNo.isEnabled()) {
					if (txtGSTNo.getText().toLowerCase().trim().equals(intGSTNo.toLowerCase().trim())) {
						//fnWriteSteps("Fail", "GSTNo field value got saved");
					} else {
						//fnWriteSteps("Fail", "GSTNo field value didn't get saved");
					}
				} else {
					//fnWriteSteps("Fail", "GSTNo field is not enabled");
				}
			} else {
				//fnWriteSteps("Fail", "GSTNo field is not displayed");
			}
		}
		Click_Close_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	public void fn_verify_multiple_created_supplier(int StartRowNumberToCreate, int NumberOfRecordToBeCreated) {

		for (int RowCnt = StartRowNumberToCreate; RowCnt < (StartRowNumberToCreate
				+ NumberOfRecordToBeCreated); RowCnt++) {

			String strOrganization = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 0);
			String strShortName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 1);
			String strSegment = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 2);
			String strOwner = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 3);
			String strAccountManager = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 4);
			String strIndustry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 5);
			String strPriority = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 6);
			String strStatus = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 7);
			String intAnnualRevenue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 8);
			String strPaymentTerms = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 9);
			String intCreditlimit = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 10);
			String intCreditDays = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 11);
			String intInitialOutstandingAmount = ExcelUtils
					.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers", RowCnt, 12);
			String intPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 13);
			String intAnotherPhone = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 14);
			String intFax = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 15);
			String strEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 16);
			String strAnotherEmail = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 17);
			String strWebSite = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 18);
			String strFacebook = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 19);
			String strTwitter = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 20);
			String strLinkedln = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 21);
			String strRemarks = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 22);
			String strCountry = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 23);
			String strState = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 24);
			String strCity = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 25);
			String strArea = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 26);
			String intZipCode = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 27);
			String strStreetName = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 28);
			String intDoorNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 29);
			String strAddress = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 30);
			String intRegistrationNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 31);
			String intLicenseNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 32);
			String intTINNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 33);
			String intCSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 34);
			String intPANNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 35);
			String intVATNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 36);
			String intGSTNo = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Suppliers",
					RowCnt, 37);

			fn_Verify_Created_Supplier(strOrganization, strShortName, strSegment, strOwner, strAccountManager,
					strIndustry, strPriority, strStatus, intAnnualRevenue, strPaymentTerms, intCreditlimit,
					intCreditDays, intInitialOutstandingAmount, intPhone, intAnotherPhone, intFax, strEmail,
					strAnotherEmail, strWebSite, strFacebook, strTwitter, strLinkedln, strRemarks, strCountry, strState,
					strCity, strArea, intZipCode, strStreetName, intDoorNo, strAddress, intRegistrationNo, intLicenseNo,
					intTINNo, intCSTNo, intPANNo, intVATNo, intGSTNo);

		}
	}
	
	public void fn_Delete_Multiple_Created_Suppliers(int StartRowNumberToCreate, int NumberOfRecordToBeCreated) {
		
		for (int RowCnt = StartRowNumberToCreate; RowCnt < (StartRowNumberToCreate+NumberOfRecordToBeCreated); RowCnt++) {

			String strSearchKeyword = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Suppliers", RowCnt, 0);
			fn_search_and_delete_record(strSearchKeyword);

		}
	}
	
}
