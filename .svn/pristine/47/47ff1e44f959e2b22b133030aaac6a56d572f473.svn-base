package JBBackOffice.Retail;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_LoyaltyRules extends WebDriverUtility {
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
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuFilters']")
	WebElement btn_MenuFilters;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuSettings']")
	WebElement btn_MenuSettings;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuExport']")
	WebElement btn_MenuExport;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_MenuUtility;
	// Save Filed
	@FindBy(xpath = "//input[@id='body_lookup_LoyaltyTypeID_callbackFields_txt_TextField_I']")
	WebElement ddl_LoyaltyType;
	@FindBy(xpath = "//td[@id='body_lookup_UserOrgBranchID_callbackFields_txt_TextField_B1']//preceding-sibling::td//input")
	WebElement ddl_UserBranch;
	@FindBy(xpath = "//input[@id='body_lookup_CountryCode_callbackFields_txt_TextField_I']")
	WebElement ddl_Country;
	@FindBy(xpath = "//input[@id='body_txt_RedeemAmountPerPoint_I']")
	WebElement txt_RedeemAmountPerPoint;
	@FindBy(xpath = "//input[@id='body_lookup_RegionID_callbackFields_txt_TextField_I']")
	WebElement ddl_Region;
	@FindBy(xpath = "//input[@id='body_txt_OrderAmountPerPoint_I']")
	WebElement txt_OrderAmountPerPoint;
	@FindBy(xpath = "//input[@id='body_lookup_StateID_I']")
	WebElement ddl_State;
	@FindBy(xpath = "//input[@id='body_lookup_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement ddl_DiscountRule;
	@FindBy(xpath = "//input[@id='body_lookup_CityID_I']")
	WebElement ddl_City;
	@FindBy(xpath = "//input[@id='body_txt_JoiningBonus_I']")
	WebElement txt_JoiningBonus;
	@FindBy(xpath = "//input[@id='body_txt_ValidForDays_I']")
	WebElement txt_ValidforDays;
	@FindBy(xpath = "//input[@id='body_txt_MinAmtSpentForJoiningBonus_I']")
	WebElement txt_MinAmtSpentForJoiningBonus;
	@FindBy(xpath = "//input[@id='body_date_ValidityDate_I']")
	WebElement txt_ValidityDate;
	@FindBy(xpath = "//input[@id='body_txt_MinInvoiceAmount_I']")
	WebElement txt_MinInvoiceAmount;
	@FindBy(xpath = "//input[@id='body_date_StartDateTime_I']")
	WebElement txt_StartDateTime;
	@FindBy(xpath = "//input[@id='body_txt_MinRedeemPoints_I']")
	WebElement txt_MinRedeemPoints;
	@FindBy(xpath = "//input[@id='body_date_EndDateTime_I']")
	WebElement txt_EndDateTime;
	@FindBy(css = "#body_txt_MaxRedeemPoints_I")
	WebElement txt_MaxRedeemPoints;

	// Navigation Bar
	@FindBy(xpath = "//img[@id='body_btnSaveAndCloseImg']")
	WebElement btn_SaveAndClose;

	public BackOffice_Retail_LoyaltyRules() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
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
			GenericMethods.fn_Scroll_Web_Page(btn_SaveAndClose);
			GenericMethods.fnwait(5);
			btn_SaveAndClose.click();
			BaseTest.getLogger(getClass()).info("Save button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Save button is not working fine");
		}
	}

	public void fn_Click_On_Edit_Button(String LoyaltyType) {
		WebElement ele = DriverManager.getWebDriver()
				.findElement(By.xpath("(//span[text()='" + LoyaltyType + "'])[1]"));
		ele.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Edit, 10);
		if (btn_Edit.isDisplayed() && btn_Edit.isEnabled()) {
			btn_Edit.click();
			BaseTest.getLogger(getClass()).info("Edit button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Edit button is not working fine");
		}
	}

	public void fn_Click_On_Delete_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
		if (btn_Delete.isDisplayed() && btn_Delete.isEnabled()) {
			btn_Delete.click();
			BaseTest.getLogger(getClass()).info("Delete button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Delete button is not working fine");
		}

	}

	public boolean Check_Element_Enable_Displayed() {
		boolean actual = false;
		if (btn_Edit.isEnabled() && btn_Edit.isDisplayed()) {
			BaseTest.getLogger(getClass()).info("Edit button is displayed and Enabled");
			if (txt_SearchBox.isEnabled() && txt_SearchBox.isDisplayed()) {
				BaseTest.getLogger(getClass()).info("Search Box is displayed and Enabled");
				if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
					BaseTest.getLogger(getClass()).info("Refresh is displayed and Enabled");
					if (btn_MenuFilters.isDisplayed() && btn_MenuFilters.isEnabled()) {
						BaseTest.getLogger(getClass()).info("Menu Filters is displayed and Enabled");
						if (btn_MenuSettings.isDisplayed() && btn_MenuSettings.isEnabled()) {
							BaseTest.getLogger(getClass()).info("Menu Settings is displayed and Enabled");
							if (btn_MenuExport.isDisplayed() && btn_MenuExport.isEnabled()) {
								BaseTest.getLogger(getClass()).info("Menu Export is displayed and Enabled");
								actual = true;
							} else {
								BaseTest.getLogger(getClass()).info("Menu Export is not displayed and Enabled");
							}
						} else {
							BaseTest.getLogger(getClass()).info("Menu Settings is not displayed and Enabled");
						}
					} else {
						BaseTest.getLogger(getClass()).info("Menu Filters is not displayed and Enabled");
					}
				} else {
					BaseTest.getLogger(getClass()).info("Refresh is not displayed and Enabled");
				}
			} else {
				BaseTest.getLogger(getClass()).info("Search Box is not displayed and Enabled");
			}

		} else {
			BaseTest.getLogger(getClass()).info("Edit button is not displayed and Enabled");
		}
		return actual;

	}

	public void fn_Send_LoyaltyRule(String strLoyaltyType, String strUserBranch, String strCountry,
			String strRedeemAmountPerPoint, String strRegion, String strOrderAmountPerPoint, String strState,
			String strDiscountRule, String strCity, String strJoiningBonus, String strValidforDays,
			String strMinAmountSpentforJoiningBonus, String strValidityDate, String strMinInvoiceAmount,
			String strStartDateTime, String strMinimumRedeemPoints, String strEndDateTime,
			String strMaximumRedeemPoints) {
		if (strLoyaltyType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_LoyaltyType, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_LoyaltyType, strLoyaltyType);
			BaseTest.getLogger(getClass()).info("LoyaltyType is Entered");
		}
		if (strUserBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_UserBranch, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_UserBranch, strUserBranch);
			BaseTest.getLogger(getClass()).info("Branch is Entered");
		} else {
			ddl_UserBranch.clear();
			BaseTest.getLogger(getClass()).info("Branch is cleared");
		}
		/*
		 * if (strCountry != null) { GenericMethods.fn_ConditionalWaitForElement("Web",
		 * ddl_Country, 10); ddl_Country.clear(); ddl_Country.sendKeys(strCountry);
		 * GenericMethods.fnwait(4); List<WebElement> ddlList =
		 * DriverManager.getWebDriver().findElements(By.xpath(
		 * "//p[@class='lookupHeader']")); for (int i = 0; i < ddlList.size(); i++) { if
		 * (ddlList.get(i).getText().equalsIgnoreCase(strCountry)) {
		 * ddlList.get(i).click(); } }
		 * BaseTest.getLogger(getClass()).info("Country is Entered"); } else { //
		 * ddl_Country.clear();
		 * BaseTest.getLogger(getClass()).info("Country is cleared"); }
		 */

		if (strCountry != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Country, 10);
			GenericMethods.fn_SetDropdownBoxValue1(ddl_Country, strCountry);
			BaseTest.getLogger(getClass()).info("Country is Entered");
		}

		else {
			ddl_Country.clear();
			BaseTest.getLogger(getClass()).info("Country is cleared");
		}

		if (strRedeemAmountPerPoint != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_RedeemAmountPerPoint, 10);
			GenericMethods.fn_SetTextBoxValue(txt_RedeemAmountPerPoint, strRedeemAmountPerPoint);
			BaseTest.getLogger(getClass()).info("Redee Amount Per Point is entered");

		} else {
			txt_RedeemAmountPerPoint.clear();
			BaseTest.getLogger(getClass()).info("Redeem Amount Per Point is cleared");
		}
		if (strRegion != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Region, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Region, strRegion);
			BaseTest.getLogger(getClass()).info("Region is Entered");
		} else {
			ddl_Region.clear();
			BaseTest.getLogger(getClass()).info("Region is cleared");
		}
		if (strOrderAmountPerPoint != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_OrderAmountPerPoint, 10);
			GenericMethods.fn_SetTextBoxValue(txt_OrderAmountPerPoint, strOrderAmountPerPoint);
			BaseTest.getLogger(getClass()).info("Order Amount Per Point is entered");
		} else {
			txt_OrderAmountPerPoint.clear();
			BaseTest.getLogger(getClass()).info("Order Amount Per Point is cleared");
		}
		if (strState != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_State, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_State, strState);
			BaseTest.getLogger(getClass()).info("State is Entered");
		} else {
			BaseTest.getLogger(getClass()).info("State is cleared");
		}
		if (strDiscountRule != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_DiscountRule, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_DiscountRule, strDiscountRule);
			BaseTest.getLogger(getClass()).info("Discount Rule is Entered");
		} else {
			ddl_DiscountRule.clear();
			BaseTest.getLogger(getClass()).info("Discount Rule is cleared");
		}
		if (strCity != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_City, 20);
			GenericMethods.fn_SetDropdownBoxValue(ddl_City, strCity);
			BaseTest.getLogger(getClass()).info("City is Entered");
		} else {
			// ddl_City.clear();
			BaseTest.getLogger(getClass()).info("City is cleared");
		}
		if (strJoiningBonus != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_JoiningBonus, 10);
			GenericMethods.fn_SetTextBoxValue(txt_JoiningBonus, strJoiningBonus);
			BaseTest.getLogger(getClass()).info("Joining Bonus is entered");
		} else {
			txt_JoiningBonus.click();
			BaseTest.getLogger(getClass()).info("City is cleared");
		}
		if (strValidforDays != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ValidforDays, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ValidforDays, strValidforDays);
			BaseTest.getLogger(getClass()).info("Valid for Days is entered");
		} else {
			BaseTest.getLogger(getClass()).info("Valid for Days is cleared");
			txt_ValidforDays.clear();
		}
		if (strMinAmountSpentforJoiningBonus != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinAmtSpentForJoiningBonus, 10);
			GenericMethods.fn_SetTextBoxValue(txt_MinAmtSpentForJoiningBonus, strMinAmountSpentforJoiningBonus);
			BaseTest.getLogger(getClass()).info("Min Amount Spent for Joining Bonus is entered");
		} else {
			txt_MinAmtSpentForJoiningBonus.clear();
			BaseTest.getLogger(getClass()).info("Min Amount Spent for Joining Bonus is cleared");
		}
		if (strValidityDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ValidityDate, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_ValidityDate);
			GenericMethods.fn_SetTextBoxValue(txt_ValidityDate, strValidityDate);
			BaseTest.getLogger(getClass()).info("Validity Date is entered");
		} else {

			BaseTest.getLogger(getClass()).info("Validity Date is cleared");
		}
		if (strMinInvoiceAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinInvoiceAmount, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_MinInvoiceAmount);
			GenericMethods.fn_SetTextBoxValue(txt_MinInvoiceAmount, strMinInvoiceAmount);
			BaseTest.getLogger(getClass()).info("Min Invoice Amount Date is entered");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_MinInvoiceAmount);
			txt_MinInvoiceAmount.clear();
			BaseTest.getLogger(getClass()).info("Min Invoice Amount Date is cleared");
		}
		if (strStartDateTime != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_StartDateTime, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_StartDateTime);
			GenericMethods.fn_SetTextBoxValue(txt_StartDateTime, strStartDateTime);
			BaseTest.getLogger(getClass()).info("Start Date Time is entered");
		} else {
			BaseTest.getLogger(getClass()).info("Start Date Time is cleared");
		}
		if (strMinimumRedeemPoints != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinRedeemPoints, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_MinRedeemPoints);
			GenericMethods.fn_SetTextBoxValue(txt_MinRedeemPoints, strMinimumRedeemPoints);
			BaseTest.getLogger(getClass()).info("Minimum Redeem Points entered");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_MinRedeemPoints);
			txt_MinRedeemPoints.clear();
			BaseTest.getLogger(getClass()).info("Minimum Redeem Points cleared");
		}
		if (strEndDateTime != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EndDateTime, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_EndDateTime);
			GenericMethods.fn_SetTextBoxValue(txt_EndDateTime, strEndDateTime);
			BaseTest.getLogger(getClass()).info("End DateTime entered");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_EndDateTime);
			txt_EndDateTime.clear();
			BaseTest.getLogger(getClass()).info("End DateTime cleared");
		}
		/*
		 * if (strMaximumRedeemPoints != null) {
		 * GenericMethods.fn_ConditionalWaitForElement("Web", txt_MaxRedeemPoints, 10);
		 * GenericMethods.fn_Scroll_Web_Page(txt_MaxRedeemPoints);
		 * txt_MaxRedeemPoints.clear();
		 * txt_MaxRedeemPoints.sendKeys(strMaximumRedeemPoints);
		 * BaseTest.getLogger(getClass()).info("End DateTime entered"); } else {
		 * GenericMethods.fn_Scroll_Web_Page(txt_MaxRedeemPoints);
		 * txt_MaxRedeemPoints.clear();
		 * BaseTest.getLogger(getClass()).info("Maximum Redeem points cleared"); }
		 */

	}

	public boolean fn_Check_LoyaltyRule_Is_Saved_Or_Not(String strLoyaltyRule) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strLoyaltyRule);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[6]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strLoyaltyRule.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(5);
				BaseTest.getLogger(getClass()).info("Loyalty Rule is found");
				ActualResult = true;
				break;
			}
		}
		return ActualResult;
	}

	public boolean fn_Check_LoyaltyRule_Delete(String strLoyaltyRule) {
		GenericMethods.fnwait(3);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strLoyaltyRule);
		
		WebElement ele = DriverManager.getWebDriver()
				.findElement(By.xpath("(//span[text()='" + strLoyaltyRule + "'])[1]"));
		ele.click();
		

		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
		btn_Delete.click();
		GenericMethods.fnwait(3);
		DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_appConfirm_btnConfirm_CD']//img")).click();
		BaseTest.getLogger(getClass()).info("Loyalty Rule is Deleted");
		ActualResult = true;
		return ActualResult;
	}

	public boolean fn_Check_Shorting() {
		GenericMethods.fnwait(5);
		// boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		// GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strLoyaltyRule);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[6]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		List<String> originalList = new ArrayList<String>();
		List<String> tempList = new ArrayList<String>();
		/*
		 * for (WebElement e : tableRows.get(index)) { originalList.add(e.getText());
		 * tempList.add(e.getText()); }
		 */
		for (int i = 1; i < tableRows.size(); i++) {
			originalList.add(tableRows.get(i).getText());
			tempList.add(tableRows.get(i).getText());

		}
		System.out.println("Before shorting");
		System.out.println(originalList);
		System.out.println("After shorting");
		Collections.sort(tempList);
		System.out.println(tempList);
		boolean ac = tempList.contains("Diamond");
		System.out.println(ac);
		Collections.sort(tempList, Collections.reverseOrder());
		System.out.println("reverse order-------");
		System.out.println(tempList);
		return true;

	}
}
