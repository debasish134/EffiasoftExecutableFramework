package JBBackOffice.Masters;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.ApplicationVariables;
import commonClass.GenericMethods;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_GiftVouchers extends WebDriverUtility {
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
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i1_T']")	WebElement btnExportExcel;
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
	@FindBy(xpath = "//input[@id = 'body_txt_VoucherPrefix_I']")	WebElement txtVoucherPrefix;
	@FindBy(xpath = "//input[@id = 'body_date_IssueDate_I']")	WebElement dteIssueDate;
	@FindBy(xpath = "//input[@id = 'body_date_ExpiryDate_I']")	WebElement dteExpiryDate;
	@FindBy(xpath = "//input[@id = 'body_lookup_IssuedToCustomerID_callbackFields_txt_TextField_I']")	WebElement lookupIssuedToCustomer;
	@FindBy(xpath = "//input[@id = 'body_txt_NoOfVouchers_I']")	WebElement txtNoOfVouchers;
	@FindBy(xpath = "//input[@id = 'body_txt_MinimumSalesAmount_I']")	WebElement txtMinimumSalesAmount;
	@FindBy(xpath = "//input[@id = 'body_txt_Amount_I']")	WebElement txtAmount;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnDeleteImg']")
	WebElement btn_Delete;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	
	@FindBy(xpath = "//img[@id='body_appConfirm_btnConfirmImg']")
	private WebElement yesIcon;
	

	public BackOffice_GiftVouchers() {
			PageFactory.initElements(DriverManager.getWebDriver(), this);
		}

	// Enable status check
	public void Check_Element_Enable() {
		if (btnAdd.isEnabled()) {
			//fnWriteSteps("Pass", "Add button is enable");
		} else {
			//fnWriteSteps("Fail", "Add button is not enable");
		}

		/*if (btnEdit.isEnabled()) {
			//fnWriteSteps("Pass", "Edit button is enable");
		} else {
			//fnWriteSteps("Fail", "Edit button is not enable");
		}*/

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

	/*	if (btnEdit.isDisplayed()) {
			//fnWriteSteps("Pass", "Edit button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Edit button is not displayed on screen");
		}*/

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

	public void fn_Create_Gift_Vouchers(String strVoucherPrefix, String strIssueDate, String strExpiryDate,
			String strIssuedToCustomer, String strMinimumSalesAmount, String strNoOfVouchers, String strAmount) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame(0);

		if (strVoucherPrefix != null) {
			if (txtVoucherPrefix.isDisplayed()) {
				if (txtVoucherPrefix.isEnabled()) {
					txtVoucherPrefix.clear();
					GenericMethods.fnwait(1);
					txtVoucherPrefix.click();
					GenericMethods.fnwait(1);
					txtVoucherPrefix.sendKeys(strVoucherPrefix);
				} else {
					//fnWriteSteps("Fail", "VoucherPrefix field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "VoucherPrefix field is not displayed.");
			}
		}

		if (strIssueDate != null) {
			if (dteIssueDate.isDisplayed()) {
				if (dteIssueDate.isEnabled()) {
					dteIssueDate.clear();
					GenericMethods.fnwait(1);
					dteIssueDate.click();
					GenericMethods.fnwait(1);
					dteIssueDate.sendKeys(strIssueDate);
				} else {
					//fnWriteSteps("Fail", "IssueDate field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "IssueDate field is not displayed.");
			}
		}

		if (strExpiryDate != null) {
			if (dteExpiryDate.isDisplayed()) {
				if (dteExpiryDate.isEnabled()) {
					dteExpiryDate.clear();
					GenericMethods.fnwait(1);
					dteExpiryDate.click();
					GenericMethods.fnwait(1);
					dteExpiryDate.sendKeys(strExpiryDate);
				} else {
					//fnWriteSteps("Fail", "ExpiryDate field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "ExpiryDate field is not displayed.");
			}
		}

		if (strIssuedToCustomer != null) {
			if (lookupIssuedToCustomer.isDisplayed()) {
				if (lookupIssuedToCustomer.isEnabled()) {
					lookupIssuedToCustomer.click();
					GenericMethods.fnwait(1);
					lookupIssuedToCustomer.clear();
					GenericMethods.fnwait(1);
					lookupIssuedToCustomer.sendKeys(strIssuedToCustomer);
					GenericMethods.fnwait(1);
					lookupIssuedToCustomer.sendKeys(Keys.BACK_SPACE);
					GenericMethods.fnwait(1);
					lookupIssuedToCustomer.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupIssuedToCustomer.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(1);
				} else {
					//fnWriteSteps("Fail", "IssuedToCustomer field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "IssuedToCustomer field is not displayed.");
			}
		}

		if (strMinimumSalesAmount != null) {
			if (txtMinimumSalesAmount.isDisplayed()) {
				if (txtMinimumSalesAmount.isEnabled()) {
					txtMinimumSalesAmount.clear();
					GenericMethods.fnwait(1);
					txtMinimumSalesAmount.click();
					GenericMethods.fnwait(1);
					txtMinimumSalesAmount.sendKeys(strMinimumSalesAmount);
				} else {
					//fnWriteSteps("Fail", "MinimumSalesAmount field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "MinimumSalesAmount field is not displayed.");
			}
		}

		if (strNoOfVouchers != null) {
			if (txtNoOfVouchers.isDisplayed()) {
				if (txtNoOfVouchers.isEnabled()) {
					txtNoOfVouchers.clear();
					GenericMethods.fnwait(1);
					txtNoOfVouchers.click();
					GenericMethods.fnwait(1);
					txtNoOfVouchers.sendKeys(strNoOfVouchers);
				} else {
					//fnWriteSteps("Fail", "NoOfVouchers field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "NoOfVouchers field is not displayed.");
			}
		}

		if (strAmount != null) {
			if (txtAmount.isDisplayed()) {
				if (txtAmount.isEnabled()) {
					txtAmount.clear();
					GenericMethods.fnwait(1);
					txtAmount.click();
					GenericMethods.fnwait(1);
					txtAmount.sendKeys(strAmount);
				} else {
					//fnWriteSteps("Fail", "Amount field is not enabled.");
				}
			} else {
				//fnWriteSteps("Fail", "Amount field is not displayed.");
			}
		}

		GenericMethods.fnwait(2);
		Click_SaveAndClose_Button();
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame(3);

		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Gift_Vouchers created.");
		} else {
			//fnWriteSteps("Pass", "Gift_Vouchers didn't create.");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	public void fn_Create_Multiple_Gift_Vouchers
(int StartExcelRowNumber, int NumberOfRecords) {

		for (int RowCnt = StartExcelRowNumber; RowCnt < (StartExcelRowNumber + NumberOfRecords); RowCnt++) {

			String strVoucherPrefix = ExcelFileUtility.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Gift Vouchers", RowCnt, 0);
			String strIssueDate = ExcelFileUtility.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Gift Vouchers", RowCnt, 1);
			String strExpiryDate = ExcelFileUtility.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Gift Vouchers", RowCnt, 2);
			String strIssuedToCustomer = ExcelFileUtility.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Gift Vouchers", RowCnt, 3);
			String strMinimumSalesAmount = ExcelFileUtility.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Gift Vouchers", RowCnt, 4);
			String strNoOfVouchers = ExcelFileUtility.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Gift Vouchers", RowCnt, 5);
			String strAmount = ExcelFileUtility.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Gift Vouchers", RowCnt, 6);

			fn_Create_Gift_Vouchers(strVoucherPrefix, strIssueDate, strExpiryDate, strIssuedToCustomer,
					strMinimumSalesAmount, strNoOfVouchers, strAmount);
		}
	}
	
	String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	public boolean fn_Delete_GiftVochers1(String strDateofIssue) {
		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDateofIssue);
		GenericMethods.fnwait(2);
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
		clickCustom(btn_Delete, "Delete button", timeout, DriverManager.getWebDriver());		
		clickCustom(yesIcon, "Yes Icon", timeout, DriverManager.getWebDriver());

		ActualResult = true;
		DriverManager.getWebDriver().switchTo().parentFrame();
		return ActualResult;
		
		
	}
	

}
