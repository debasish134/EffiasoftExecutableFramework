package JBBackOffice.Masters;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BackOffice_PricingRules  {
	
	// Elements on AppGrid tool bar
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnAdd_CD']")	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnEdit_CD']")	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnDelete_CD']")	WebElement btnDelete;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnRefresh']")	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")	WebElement btnMisc;

	// Elements Under AppGrid - Export button
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']")	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_T']")	WebElement btnExportExcel;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_T']")	WebElement btnExportXML;

	// Elements Under AppGrid - Filter button
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuFilters_DXI0i0_T']")	WebElement btnFilterActiveRecords;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuFilters_DXI0i1_T']")	WebElement btnFilterShowAll;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuFilters_DXI0i2_T']")	WebElement btnFilterAdvanceFilter;
	
	// Elements under AppGrid - Setting button
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0i0_T']")	WebElement btnSettingPersonalization;

	// Elements under AppGrid - Misc button
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0i0_T']")	WebElement btnMiscCreateReport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0i1_T']")	WebElement btnMiscViewChangeHistory;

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
	@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject_CD']") WebElement btnDeleteNoXpath;

	// Add/Edit pop-up Elements
	@FindBy(xpath = "//input[@id = 'body_date_StartDate_I']")	WebElement dteStartDate;
	@FindBy(xpath = "//input[@id = 'body_date_EndDate_I']")	WebElement dteEndDate;
	@FindBy(xpath = "//input[@id = 'body_txt_ReferralEarnedAmount_I']")	WebElement txtReferralEarnedAmount;
	@FindBy(xpath = "//input[@id = 'body_txt_RefereeEarnedAmount_I']")	WebElement txtRefereeEarnedAmount;
	@FindBy(xpath = "//input[@id = 'body_lookup_UserOrgBranchID_callbackFields_txt_TextField_I']")	WebElement lookupUserBranch;
	@FindBy(xpath = "//input[@id = 'body_lookup_CountryCode_callbackFields_txt_TextField_I']")	WebElement lookupCountry;
	@FindBy(xpath = "//input[@id = 'body_lookup_RegionID_callbackFields_txt_TextField_I']")	WebElement lookupRegion;
	@FindBy(xpath = "//input[@id = 'body_lookup_StateID_I']")	WebElement lookupState;
	@FindBy(xpath = "//input[@id = 'body_lookup_CityID_I']")	WebElement lookupCity;
}
