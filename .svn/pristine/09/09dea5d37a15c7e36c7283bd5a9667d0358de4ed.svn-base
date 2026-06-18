package JBBackOffice.Retail;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_LoyaltyTypes extends WebDriverUtility {
	@FindBy(xpath = "//div[@id= 'body_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//div[@id='body_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_MenuSettings;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuExport']")
	WebElement btn_MenuExport;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuUtilities']")
	WebElement btn_MenuUtilities;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;

	// Loyalty Type
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_LoyaltyType_I']")
	WebElement txt_LoyaltyType;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_RedeemAmountPerPoint_I']")
	WebElement txt_RedeemAmtPerPoint;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_OrderAmountPerPoint_I']")
	WebElement txt_OrderAmtPerPoint;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement ddl_DiscountName;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_JoiningBonus_I']")
	WebElement txt_JoiningBonus;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_MinAmtSpentForJoiningBonus_I']")
	WebElement txt_MinAmtSpentJoiningBonus;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_ValidForDays_I']")
	WebElement txt_ValidforDays;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_MinInvoiceAmount_I']")
	WebElement txt_MinInvoiceAmount;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_MinRedeemPoints_I']")
	WebElement txt_MinRedeemPoints;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_MaxRedeemPoints_I']")
	WebElement txt_MaxRedeemPoints;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_StartDateTime_I']")
	WebElement txt_StartDateTime;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_EndDateTime_I']")
	WebElement txt_EndDateTime;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_ValidityDate_I']")
	WebElement txt_ValidityDate;
	@FindBy(xpath = "//textarea[@id='body_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement txt_Description;
	@FindBy(xpath = "//span[@id='body_ParentGrid_appGrid_DXPEForm_efnew_Default_S_D']")
	WebElement check_Default;
	@FindBy(xpath = "//span[@id='body_ParentGrid_appGrid_DXPEForm_efnew_IsAddOn_S_D']")
	WebElement check_IsAddon;
	@FindBy(xpath = "//span[@id='body_ParentGrid_appGrid_DXPEForm_efnew_IsGroupScheme_S_D']")
	WebElement check_IsGroupScheme;

	// Edit Loyalty Type
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_LoyaltyType_0_I']")
	WebElement txt_EditLoyaltyType;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_RedeemAmountPerPoint_0_I']")
	WebElement txt_EditRedeemAmountPerPoint;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_OrderAmountPerPoint_0_I']")
	WebElement txt_EditOrderAmountPerPoint;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_DiscountRuleID_0_callbackFields_0_txt_TextField_0_I']")
	WebElement ddl_EditDiscountName;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_JoiningBonus_0_I']")
	WebElement txt_EditJoiningBonus;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_MinAmtSpentForJoiningBonus_0_I']")
	WebElement txt_EditMinimumAmountSpentJoiningBonus;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_ValidForDays_0_I']")
	WebElement txt_EditValidforDays;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_MinInvoiceAmount_0_I']")
	WebElement txt_EditMinimumInvoiceAmount;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_MinRedeemPoints_0_I']")
	WebElement txt_EditMinimumRedeemPoints;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_MaxRedeemPoints_0_I']")
	WebElement txt_EditMaximumRedeemPoints;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_StartDateTime_0_I']")
	WebElement txt_EditStartDateTime;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_EndDateTime_0_I']")
	WebElement txt_EditEndDateTime;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_ValidityDate_0_I']")
	WebElement txt_EditaValidityDate;
	@FindBy(xpath = "//textarea[@id='body_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I']")
	WebElement txt_EditDescription;
	@FindBy(xpath = "//span[@id='body_ParentGrid_appGrid_DXPEForm_ef0_IsAddOn_0_S_D']")
	WebElement check_EditIsAddon;
	@FindBy(xpath = "//span[@id='body_ParentGrid_appGrid_DXPEForm_ef0_IsGroupScheme_0_S_D']")
	WebElement check_EditIsGroupScheme;
	@FindBy(xpath = "//span[@id='body_ParentGrid_appGrid_DXPEForm_ef0_Default_0_S_D']")
	WebElement check_EditDefault;

	// Navigation Bar
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;

	public BackOffice_Retail_LoyaltyTypes() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not working fine");
		}

	}

	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			GenericMethods.fn_Scroll_Web_Page(btn_Save);
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Save button is not working fine");
		}

	}

	public boolean fn_Check_LoyaltyType_Is_Saved_Or_Not(String strLoyaltyType) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strLoyaltyType);

		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strLoyaltyType.trim())) {
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Loyalty Type is found");
				break;
			}
		}
		return ActualResult;
	}

	public boolean fn_Check_Edit_LoyaltyType(String strLoyaltyType) {
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strLoyaltyType);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strLoyaltyType.trim())) {
				GenericMethods.fnwait(6);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_appGrid_DXCBtn0Img']")).click();
				System.out.println(strLoyaltyType);
				GenericMethods.fnwait(10);
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Loyalty Type is found");
				break;
			}
		}
		return ActualResult;

	}

	public boolean fn_Loyaltytype_Validation(String Name, String name2, String name3, String name4) {
		
		txt_SearchBox.click();
		txt_SearchBox.clear();
		
		GenericMethods.fnwait(5);
		
		int variable = 0;
		String grid1 = Name;
		String grid2 = name2;
		String grid3 = name3;
		String grid4 = name4;
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		Set<String> names = new HashSet<String>();
		names.add(grid1);
		names.add(grid2);
		names.add(grid3);
		names.add(grid4);
		for (int i = 1; i < tableRows.size(); i++) {
			for (String check : names) {
				if (check.equalsIgnoreCase(tableRows.get(i).getText().trim())) {
					System.out.println(check);
					variable++;

				}

			}

		}
		if (variable == tableRows.size() - 1) {
			return true;

		}
		return false;
	}

	public void fn_Send_Edit_LoyaltyType(String strLoyaltyType, String strRedeemAmountPerPoint,
			String strOrderAmountPerPoint, String strDiscountName, String strJoiningBonus,
			String strMinAmtSpentJoiningBonus, String strValidforDays, String strMinInvoiceAmt,
			String strMinRedeemPoints, String strMaxRedeemPoints, String strStartDate, String strEndDate,
			String strValidDate, String strDescription, String strDefaultValue, String strGroupScheme,
			String strIsAddon) {
		System.out.println("Entering-------");
		GenericMethods.fnwait(10);
		if (strLoyaltyType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditLoyaltyType, 15);
			GenericMethods.fn_SetTextBoxValue(txt_EditLoyaltyType, strLoyaltyType);
			BaseTest.getLogger(getClass()).info("Loyalty Type is Edited");

		}
		if (strRedeemAmountPerPoint != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditRedeemAmountPerPoint, 10);
			txt_EditRedeemAmountPerPoint.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_EditRedeemAmountPerPoint.sendKeys(Keys.DELETE);
			txt_EditRedeemAmountPerPoint.sendKeys(strRedeemAmountPerPoint);
			BaseTest.getLogger(getClass()).info("Redeem Amount Per Point is edited");

		} else {
			txt_EditRedeemAmountPerPoint.clear();
			BaseTest.getLogger(getClass()).info("Redeem Amount Per Point is clear");
		}
		if (strOrderAmountPerPoint != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditOrderAmountPerPoint, 10);
			txt_EditOrderAmountPerPoint.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_EditOrderAmountPerPoint.sendKeys(Keys.DELETE);
			txt_EditOrderAmountPerPoint.sendKeys(strOrderAmountPerPoint);
			BaseTest.getLogger(getClass()).info("Order Amount Per Point is edited");

		} else {
			txt_EditOrderAmountPerPoint.clear();
			BaseTest.getLogger(getClass()).info("Order Amount Per Point is clear");
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_EditDiscountName, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_EditDiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("Discount Name is Entered");

		} else {
			ddl_EditDiscountName.clear();
			BaseTest.getLogger(getClass()).info("Discount Name is clear");
		}
		if (strJoiningBonus != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditJoiningBonus, 10);
			txt_EditJoiningBonus.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_EditJoiningBonus.sendKeys(Keys.DELETE);
			txt_EditJoiningBonus.sendKeys(strJoiningBonus);
			BaseTest.getLogger(getClass()).info("Joining Bonus is edited");
		} else {
			txt_EditJoiningBonus.clear();
			BaseTest.getLogger(getClass()).info("Joining Bonus is clear");
		}
		if (strMinAmtSpentJoiningBonus != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditMinimumAmountSpentJoiningBonus, 10);
			txt_EditMinimumAmountSpentJoiningBonus.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_EditMinimumAmountSpentJoiningBonus.sendKeys(Keys.DELETE);
			txt_EditMinimumAmountSpentJoiningBonus.sendKeys(strMinAmtSpentJoiningBonus);
			BaseTest.getLogger(getClass()).info("Minimum Amount Spent for Joining Bonus is edited");
		} else {
			txt_EditMinimumAmountSpentJoiningBonus.clear();
			BaseTest.getLogger(getClass()).info("Minimum Amount Spent for Joining Bonus clear");
		}
		if (strValidforDays != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditValidforDays, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditValidforDays, strValidforDays);
			BaseTest.getLogger(getClass()).info("Valid for Days is entered");
		} else {
			txt_EditValidforDays.clear();
			BaseTest.getLogger(getClass()).info("Valid for Days is clear");
		}
		if (strMinInvoiceAmt != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditMinimumInvoiceAmount, 10);
			txt_EditMinimumInvoiceAmount.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_EditMinimumInvoiceAmount.sendKeys(Keys.DELETE);
			txt_EditMinimumInvoiceAmount.sendKeys(strMinInvoiceAmt);
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is edited");

		} else {
			txt_EditMinimumInvoiceAmount.clear();
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is clear ");
		}
		if (strMinRedeemPoints != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditMinimumRedeemPoints, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditMinimumRedeemPoints, strMinRedeemPoints);
			BaseTest.getLogger(getClass()).info("Minimum Redeem Points is edited");

		} else {
			txt_EditMinimumRedeemPoints.clear();
			BaseTest.getLogger(getClass()).info("Minimum Redeem Points is clear");
		}
		if (strMaxRedeemPoints != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditMaximumRedeemPoints, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditMaximumRedeemPoints, strMaxRedeemPoints);
			BaseTest.getLogger(getClass()).info("Maximun Redeem Points is edited");
		} else {
			txt_EditMaximumRedeemPoints.clear();
			BaseTest.getLogger(getClass()).info("Maximun Redeem Points is entered");
		}
		if (strStartDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditStartDateTime, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditStartDateTime, strStartDate);
			BaseTest.getLogger(getClass()).info("Start Date Time is edited");

		} else {
			txt_EditStartDateTime.clear();
			BaseTest.getLogger(getClass()).info("Start Date Time is clear");

		}
		if (strEndDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditEndDateTime, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_EditEndDateTime);
			GenericMethods.fn_SetTextBoxValue(txt_EditEndDateTime, strEndDate);
			BaseTest.getLogger(getClass()).info("strEnd Date Time is edited");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_EditEndDateTime);
			txt_EditEndDateTime.clear();
			BaseTest.getLogger(getClass()).info("End Date Time is clear");
		}
		if (strValidDate != null) {
			System.out.println(strValidDate);
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditaValidityDate, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_EditaValidityDate);
			GenericMethods.fn_SetTextBoxValue(txt_EditaValidityDate, strValidDate);
			BaseTest.getLogger(getClass()).info("Valid End Date Time is edited");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_EditaValidityDate);
			txt_EditaValidityDate.clear();
			BaseTest.getLogger(getClass()).info("Valid End Date Time is clear");
		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditDescription, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_EditDescription);
			GenericMethods.fn_SetTextBoxValue(txt_EditDescription, strDescription);
			BaseTest.getLogger(getClass()).info("Description is edited");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_EditDescription);
			txt_EditDescription.clear();
			BaseTest.getLogger(getClass()).info("Description is clear");
		}
		if (strDefaultValue != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_EditDefault, 10);
			GenericMethods.fn_Scroll_Web_Page(check_EditDefault);
			GenericMethods.fn_Check_CheckBox(check_EditDefault, strDefaultValue);
			BaseTest.getLogger(getClass()).info("Description is checked or unchecked");
		}
		if (strGroupScheme != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_EditIsGroupScheme, 10);
			GenericMethods.fn_Scroll_Web_Page(check_EditIsGroupScheme);
			GenericMethods.fn_Check_CheckBox(check_EditIsGroupScheme, strGroupScheme);
			BaseTest.getLogger(getClass()).info("Group Scheme is checked or unchecked");
		}
		if (strIsAddon != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_EditIsAddon, 10);
			GenericMethods.fn_Scroll_Web_Page(check_EditIsAddon);
			GenericMethods.fn_Check_CheckBox(check_EditIsAddon, strIsAddon);
			BaseTest.getLogger(getClass()).info("Is Addon is checked or unchecked");
		}
	}

	public void fn_Send_LoyaltyType(String strLoyaltyType, String strRedeemAmountPerPoint,
			String strOrderAmountPerPoint, String strDiscountName, String strJoiningBonus,
			String strMinAmtSpentJoiningBonus, String strValidforDays, String strMinInvoiceAmt,
			String strMinRedeemPoints, String strMaxRedeemPoints, String strStartDate, String strEndDate,
			String strValidDate, String strDescription, String strDefaultValue, String strGroupScheme,
			String strIsAddon) {

		if (strLoyaltyType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_LoyaltyType, 15);
			GenericMethods.fn_SetTextBoxValue(txt_LoyaltyType, strLoyaltyType);
			BaseTest.getLogger(getClass()).info("Loyalty Type is entered");

		}
		if (strRedeemAmountPerPoint != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_RedeemAmtPerPoint, 10);
			txt_RedeemAmtPerPoint.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_RedeemAmtPerPoint.sendKeys(Keys.DELETE);
			txt_RedeemAmtPerPoint.sendKeys(strRedeemAmountPerPoint);
			// GenericMethods.fn_Send_Descimal_Values("body_ParentGrid_appGrid_DXPEForm_efnew_RedeemAmountPerPoint_I",
			// strRedeemAmountPerPoint);

			BaseTest.getLogger(getClass()).info("Redeem Amount Per Point is entered");

		} else {
			txt_RedeemAmtPerPoint.clear();
			BaseTest.getLogger(getClass()).info("Redeem Amount Per Point is clear");
		}
		if (strOrderAmountPerPoint != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_OrderAmtPerPoint, 10);
			txt_OrderAmtPerPoint.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_OrderAmtPerPoint.sendKeys(Keys.DELETE);
			txt_OrderAmtPerPoint.sendKeys(strOrderAmountPerPoint);
			// GenericMethods.fn_Send_Descimal_Values("body_ParentGrid_appGrid_DXPEForm_efnew_OrderAmountPerPoint_I",
			// strOrderAmountPerPoint);
			BaseTest.getLogger(getClass()).info("Order Amount Per Point is entered");

		} else {
			txt_OrderAmtPerPoint.clear();
			BaseTest.getLogger(getClass()).info("Order Amount Per Point is clear");
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_DiscountName, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_DiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("Discount Name is entered");

		} else {
			ddl_DiscountName.clear();
			BaseTest.getLogger(getClass()).info("Discount Name is clear");
		}
		if (strJoiningBonus != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_JoiningBonus, 10);
			txt_JoiningBonus.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_JoiningBonus.sendKeys(Keys.DELETE);
			txt_JoiningBonus.sendKeys(strJoiningBonus);
			// GenericMethods.fn_Send_Descimal_Values("body_ParentGrid_appGrid_DXPEForm_efnew_JoiningBonus_I",
			// strJoiningBonus);
			BaseTest.getLogger(getClass()).info("Joining Bonus is entered");
		} else {
			txt_JoiningBonus.clear();
		}
		if (strMinAmtSpentJoiningBonus != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinAmtSpentJoiningBonus, 10);
			txt_MinAmtSpentJoiningBonus.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_MinAmtSpentJoiningBonus.sendKeys(Keys.DELETE);
			txt_MinAmtSpentJoiningBonus.sendKeys(strMinAmtSpentJoiningBonus);
			// GenericMethods.fn_Send_Descimal_Values("body_ParentGrid_appGrid_DXPEForm_efnew_MinAmtSpentForJoiningBonus_I",
			// strMinAmtSpentJoiningBonus);
			BaseTest.getLogger(getClass()).info("Minimum Amount Spent for Joining Bonus is entered");
		} else {
			txt_MinAmtSpentJoiningBonus.clear();
			BaseTest.getLogger(getClass()).info("Minimum Amount Spent for Joining Bonus clear");
		}
		if (strValidforDays != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ValidforDays, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ValidforDays, strValidforDays);
			BaseTest.getLogger(getClass()).info("Valid for Days is entered");
		} else {
			txt_ValidforDays.clear();
			BaseTest.getLogger(getClass()).info("Valid for Days is clear");
		}
		if (strMinInvoiceAmt != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinInvoiceAmount, 10);
			txt_MinInvoiceAmount.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			txt_MinInvoiceAmount.sendKeys(Keys.DELETE);
			txt_MinInvoiceAmount.sendKeys(strMinInvoiceAmt);
			// GenericMethods.fn_Send_Descimal_Values("body_ParentGrid_appGrid_DXPEForm_efnew_MinInvoiceAmount_I",
			// strMinInvoiceAmt);
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is entered");

		} else {
			txt_MinInvoiceAmount.clear();
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is clear ");
		}
		if (strMinRedeemPoints != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinRedeemPoints, 10);
			GenericMethods.fn_SetTextBoxValue(txt_MinRedeemPoints, strMinRedeemPoints);
			BaseTest.getLogger(getClass()).info("Minimum Redeem Points is entered");

		} else {
			txt_MinRedeemPoints.clear();
			BaseTest.getLogger(getClass()).info("Minimum Redeem Points is clear");
		}
		if (strMaxRedeemPoints != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MaxRedeemPoints, 10);
			GenericMethods.fn_SetTextBoxValue(txt_MaxRedeemPoints, strMaxRedeemPoints);
			BaseTest.getLogger(getClass()).info("Maximun Redeem Points is entered");
		} else {
			txt_MaxRedeemPoints.clear();
			BaseTest.getLogger(getClass()).info("Maximun Redeem Points is entered");
		}
		if (strStartDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_StartDateTime, 10);
			GenericMethods.fn_SetTextBoxValue(txt_StartDateTime, strStartDate);
			BaseTest.getLogger(getClass()).info("Start Date Time is entered");

		} else {
			txt_StartDateTime.clear();
			BaseTest.getLogger(getClass()).info("Start Date Time is clear");

		}
		if (strEndDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EndDateTime, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_EndDateTime);
			GenericMethods.fn_SetTextBoxValue(txt_EndDateTime, strEndDate);
			BaseTest.getLogger(getClass()).info("strEnd Date Time is entered");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_EndDateTime);
			txt_EndDateTime.clear();
			BaseTest.getLogger(getClass()).info("End Date Time is entered");
		}
		if (strValidDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ValidityDate, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_ValidityDate);
			GenericMethods.fn_SetTextBoxValue(txt_ValidityDate, strValidDate);
			BaseTest.getLogger(getClass()).info("Valid End Date Time is entered");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_ValidityDate);
			txt_ValidforDays.clear();
			BaseTest.getLogger(getClass()).info("Valid End Date Time is clear");
		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 10);
			GenericMethods.fn_Scroll_Web_Page(txt_Description);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			BaseTest.getLogger(getClass()).info("Description is entered");
		} else {
			GenericMethods.fn_Scroll_Web_Page(txt_Description);
			txt_Description.clear();
			BaseTest.getLogger(getClass()).info("Description is clear");
		}
		if (strDefaultValue != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_Default, 10);
			GenericMethods.fn_Scroll_Web_Page(check_EditDefault);
			GenericMethods.fn_Check_CheckBox(check_EditDefault, strDefaultValue);
			BaseTest.getLogger(getClass()).info("Description is checked or unchecked");
		}
		if (strGroupScheme != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_IsGroupScheme, 15);
			GenericMethods.fn_Scroll_Web_Page(check_EditIsGroupScheme);
			GenericMethods.fn_Check_CheckBox(check_EditIsGroupScheme, strGroupScheme);
			BaseTest.getLogger(getClass()).info("Group Scheme is checked or unchecked");
		}
		if (strIsAddon != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_IsAddon, 10);
			GenericMethods.fn_Scroll_Web_Page(check_EditIsAddon);
			GenericMethods.fn_Check_CheckBox(check_EditIsAddon, strIsAddon);
			BaseTest.getLogger(getClass()).info("Is Addon is checked or unchecked");
		}
	}

	public boolean fn_Delete_LoyalType(String strLoyaltyType) {
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strLoyaltyType);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strLoyaltyType.trim())) {
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_appGrid_DXCBtn1Img']")).click();
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_btnConfirmImg']")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Loyalty Type is found");
				break;
			}
		}
		return ActualResult;
	}

	public String fn_Delete_Defalut_LoyalType(String strLoyaltyType) {
		GenericMethods.fnwait(5);
		String strValue = null;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strLoyaltyType);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strLoyaltyType.trim())) {
				GenericMethods.fnwait(6);
				WebElement strdeletebtn = DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_ParentGrid_appGrid_DXCBtn1Img']"));
				strValue = strdeletebtn.getAttribute("title");
				System.out.println(strValue);
				BaseTest.getLogger(getClass()).info("Loyalty Type is found");
				BaseTest.getLogger(getClass()).info("********************Record is Deleted **********************");
				break;
			}
		}
		return strValue;

	}
	
	public void fn_Send_LoyaltyType(String strLoyaltyType) {

		if (strLoyaltyType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_LoyaltyType, 15);
			GenericMethods.fn_SetTextBoxValue(txt_LoyaltyType, strLoyaltyType);
			BaseTest.getLogger(getClass()).info("Loyalty Type is entered");
		}
		else {
			BaseTest.getLogger(getClass()).info("FAIL","Unable to enter loyaltybtype");
			}
	}
}
