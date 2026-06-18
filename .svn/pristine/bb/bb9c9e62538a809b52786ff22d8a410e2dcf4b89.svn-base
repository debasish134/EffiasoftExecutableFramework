package JBBackOffice.Retail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_ReferralRules extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnEdit_CD']")
	WebElement btn_Edit;
	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnDelete_CD']")
	WebElement btn_Delete;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//div[@id='body_ParentGrid_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuFilters_DXI0_T']")
	WebElement btn_MenuFilters;
	@FindBy(xpath = "//img[@id='body_ParentGrid_menuSettings_DXI0_Img']")
	WebElement btn_MenuSettings;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuExport']")
	WebElement btn_MenuExport;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuUtilities']")
	WebElement btn_MenuUtilities;
	// Save
	@FindBy(xpath = "//div[@id='body_headerDiv']//div[@id='body_div_StartDate']//div[@class='control']//table[@id='body_date_StartDate_ET']//td[@class='dxic']//input")
	WebElement txt_StartDate;
	@FindBy(xpath = "//div[@id='body_headerDiv']//div[@id='body_div_EndDate']//div[@class='control']//table[@id='body_date_EndDate']//td[@class='dxic']//input")
	WebElement txt_EndDate;
	@FindBy(xpath = "//input[@id='body_txt_ReferralEarnedAmount_I']")
	WebElement txt_ReferralEarnedAmount;
	@FindBy(xpath = "//input[@id='body_txt_RefereeEarnedAmount_I']")
	WebElement txt_RefereeEarnedAmount;
	@FindBy(xpath = "//div[@id='body_headerDiv']//div[@id='body_lookup_UserOrgBranchID_callbackFields']//table[@id='body_lookup_UserOrgBranchID_callbackFields_txt_TextField']//td[@class='dxic']//input")
	WebElement txt_Branch;
	@FindBy(xpath = "//input[@id='body_lookup_CountryCode_callbackFields_txt_TextField_I']")
	WebElement txt_CountryCode;
	@FindBy(xpath = "//input[@id='body_lookup_RegionID_callbackFields_txt_TextField_I']")
	WebElement txt_Region;
	@FindBy(xpath = "//input[@id='body_lookup_StateID_I']")
	WebElement txt_StateID;
	@FindBy(xpath = "//input[@id='body_lookup_CityID_I']")
	WebElement txt_CityId;
	
	@FindBy(xpath = "//span[@id='popupMessage_lblStatusMessage'][text()='Referral rule already exists']")
	private WebElement ErrorMsg;
	// Navigation Bar
	@FindBy(xpath = "//div[@id='body_btnSaveAndClose_CD']//img")
	WebElement btn_SaveAndClose;

	public BackOffice_Retail_ReferralRules() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	
	
	
	
	public String getErrorMsg() {
		GenericMethods.fn_ConditionalWaitForElement("web", ErrorMsg, 20);
		GenericMethods.fn_WebElement_Highlight("web", ErrorMsg);
		return ErrorMsg.getText();
	}
	
	

	public void fn_Click_On_New_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not working fine");
		}

	}

	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_SaveAndClose, 10);
		if (btn_SaveAndClose.isDisplayed() && btn_SaveAndClose.isEnabled()) {
			btn_SaveAndClose.click();
			BaseTest.getLogger(getClass()).info("Save And Close button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Save And Close button is not working fine");
		}

	}

	public void fn_Click_On_Edit_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Edit, 10);
		if (btn_Edit.isDisplayed() && btn_Edit.isEnabled()) {
			btn_Edit.click();
			BaseTest.getLogger(getClass()).info("Edit  button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Edit button is not working fine");
		}

	}
	

	public boolean fn_Check_ReferralRule_Is_Saved_Or_Not(String strReferralRule) {
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strReferralRule);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strReferralRule.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(5);
				BaseTest.getLogger(getClass()).info("Referral  Rule is found");
				ActualResult = true;
				break;
			}
		}
		return ActualResult;
	}
	
	
	
//	public boolean fn_Check_ClickReferralRule(String strReferralRule) {
//		GenericMethods.fnwait(5);
//		boolean ActualResult = false;
//		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
//		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strReferralRule);
//		List<WebElement> tableRows = DriverManager.getWebDriver()
//				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
//		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
//		for (int i = 1; i < tableRows.size(); i++) {
//			if (tableRows.get(i).getText().trim().equals(strReferralRule.trim())) {
//			    WebElement clickableCell = tableRows.get(i).findElement(By.xpath(".//a | .//span"));
//			    ((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView(true);", clickableCell);
//			    clickableCell.click();
//			    BaseTest.getLogger(getClass()).info("Referral Rule is found and clicked");
//			    ActualResult = true;
//			    break;
//			}
//		}
//		return ActualResult;
//	}
	
	
	public boolean fn_Check_ClickReferralRule(String strReferralRule) {
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strReferralRule);
		GenericMethods.fn_ConditionalWaitForElement("Web", DriverManager.getWebDriver().findElement(By.xpath("//span[text()='"+strReferralRule+"']")), 10);
		//((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView(true);", clickableCell);
		DriverManager.getWebDriver().findElement(By.xpath("//span[text()='"+strReferralRule+"']")).click();
		  ActualResult = true;
		  return ActualResult;

	}
	
	
	
	
	
	public boolean fn_Delete_ReferralRule(String strReferralRule) {
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strReferralRule);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strReferralRule.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				//GenericMethods.fnwait(2);
				GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
				btn_Delete.click();
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
				BaseTest.getLogger(getClass()).info("Referral  Rule is found");
				ActualResult = true;
				break;
			}
		}
		return ActualResult;
	}

	public void fn_Send_Values_Referral_Rules(String strStartDate, String strBranch, String strEndDate,
			String strCountry, String strReferralEarnedAmount, String strRegion, String strRefereeEarnedAmount,
			String strState, String strCity) {
		if (strEndDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EndDate, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EndDate, strEndDate);
			BaseTest.getLogger(getClass()).info("End is Entered");
		} else {
			txt_EndDate.clear();
			BaseTest.getLogger(getClass()).info("End is cleared");
		}
		
		if (strStartDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_StartDate, 10);
			GenericMethods.fn_SetTextBoxValue(txt_StartDate, strStartDate);
			BaseTest.getLogger(getClass()).info("Start Date is Entered");
		}
		
		
		if (strBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Branch, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Branch, strBranch);
			BaseTest.getLogger(getClass()).info("Branch is Entered");
		} else {
			txt_Branch.clear();
			BaseTest.getLogger(getClass()).info("Branch is Clear");
		}
		
		if (strCountry != null) {
			txt_CountryCode.clear();
			txt_CountryCode.sendKeys(strCountry);
			GenericMethods.fnwait(4);
			List<WebElement> ddlList = DriverManager.getWebDriver().findElements(By.xpath("//p[@class='lookupHeader']"));
			for (int i = 0; i < ddlList.size(); i++) {
				if (ddlList.get(i).getText().equalsIgnoreCase(strCountry)) {
					ddlList.get(i).click();
				}
			}
			BaseTest.getLogger(getClass()).info("Country Code is Entered");
			if (strState != null) {
				if (txt_CountryCode.isSelected()) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_StateID, 10);
					GenericMethods.fn_SetDropdownBoxValue(txt_StateID, strState);
					BaseTest.getLogger(getClass()).info("State Code is Entered");
					if (strCity != null) {
						if (txt_StateID.isSelected()) {
							GenericMethods.fn_ConditionalWaitForElement("Web", txt_CityId, 10);
							GenericMethods.fn_SetDropdownBoxValue(txt_CityId, strCity);
							BaseTest.getLogger(getClass()).info("City Code is Entered");
						}
					}
				}
			}
		} else {
			txt_CountryCode.clear();
			BaseTest.getLogger(getClass()).info("Country Code is clear");

		}
		
		if (strReferralEarnedAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ReferralEarnedAmount, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ReferralEarnedAmount, strReferralEarnedAmount);
			BaseTest.getLogger(getClass()).info("Referral Earned Amount is Entered");
		}
		if (strRegion != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Region, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Region, strRegion);
			BaseTest.getLogger(getClass()).info("Region is Entered");
		} else {
			txt_Region.clear();
			BaseTest.getLogger(getClass()).info("Region is cleared");
		}
		if (strRefereeEarnedAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_RefereeEarnedAmount, 10);
			GenericMethods.fn_SetTextBoxValue(txt_RefereeEarnedAmount, strRefereeEarnedAmount);
			BaseTest.getLogger(getClass()).info("Referee Earned Amount is Entered");
		} else {
			txt_RefereeEarnedAmount.clear();
			BaseTest.getLogger(getClass()).info("Referee EarnedAmount is Entered");
		}
		
	}

}
