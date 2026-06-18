package JBBackOffice.Retail;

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

public class BackOffice_Retail_Tax_Rates extends WebDriverUtility {
	// Elements on AppGrid tool bar
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")
	WebElement btn_Edit;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")
	WebElement img_SearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")
	WebElement img_SearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")
	WebElement btn_Filter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_Setting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_Export;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_Misc;
	// Add/Edit
	@FindBy(xpath = "//input[@id = 'body_txt_TaxName_I']")
	WebElement txt_TaxName;
	@FindBy(xpath = "//input[@id = 'body_lookup_TaxType_callbackFields_txt_TextField_I']")
	WebElement txt_TaxType;
	@FindBy(xpath = "//input[@id = 'body_txt_TaxRate_I']")
	WebElement txt_TaxRate;
	@FindBy(xpath = "//textarea[@id = 'body_txt_Description_I']")
	WebElement txt_Description;
	@FindBy(xpath = "//input[@id = 'body_lookup_GLCode_callbackFields_txt_TextField_I']")
	WebElement txt_InputLedger;
	@FindBy(xpath = "//span[@id = 'body_chk_Returnable_S_D']")
	WebElement chk_Returnable;
	@FindBy(xpath = "//input[@id = 'body_txt_ReturnRate_I']")
	WebElement txt_ReturnRate;
	@FindBy(xpath = "//span[@id = 'body_chk_Active_S_D']")
	WebElement chk_Active;

	//Show All
	@FindBy(xpath="//div[@id='body_ParentGrid_menuFilters_DXI0i1_T']")
	WebElement btn_ShowAll;
	
	//Navigation bar Save button
	@FindBy(xpath = "//div[@id = 'body_btnSaveAndClose_CD']")	WebElement btn_SaveAndClose;
	@FindBy(xpath="//img[@id='body_ParentGrid_btnConfirmImg']") WebElement btn_Delete;
	public BackOffice_Retail_Tax_Rates() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	
	// Click on Add button
	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 5);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			//fnWriteSteps("Pass", "Add button is enabled and displayed");
		} else {
			//fnWriteSteps("Fail", "Add button is not enabled and displayed");
		}
	}
	//Save Button
	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_SaveAndClose, 5);
		if (btn_SaveAndClose.isDisplayed() && btn_SaveAndClose.isEnabled()) {
			btn_SaveAndClose.click();
			BaseTest.getLogger(getClass()).info("**************************Save button is clicked*****************************");
			//fnWriteSteps("Pass", "Save button is enabled and displayed");
		} else {
			BaseTest.getLogger(getClass()).info("**************************Record is Not Saved*****************************");

			//fnWriteSteps("Fail", "Save button is not enabled and displayed");
		}
	}

	public void Check_Element_Enable_And_Displayed() {
		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			//fnWriteSteps("Pass", "Add button is enable and Displayed");
		} else {
			//fnWriteSteps("Fail", "Add button is not enable or Displayed");
		}

		if (btn_Edit.isEnabled() && btn_Edit.isDisplayed()) {
			//fnWriteSteps("Pass", "Edit button is enable and Displayed");
		} else {
			//fnWriteSteps("Fail", "Edit button is not enable or Displayed");
		}

		if (txt_SearchBox.isEnabled() && txt_SearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search field is enable and Displayed");
		} else {
			//fnWriteSteps("Fail", "Search field is not enable or Displayed");
		}

		if (img_SearchIcon.isEnabled() && img_SearchIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Button is enable and Displayed");
		} else {
			//fnWriteSteps("Fail", "Search Button is not enable or Displayed");
		}

		if (img_SearchCancelIcon.isEnabled() && img_SearchCancelIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Cancellation button is enable and Displayed");
		} else {
			//fnWriteSteps("Fail", "Search Cancellation button is not enable or Displayed");
		}

		if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh button is enable and Displayed");
		} else {
			//fnWriteSteps("Fail", "Refresh button is not enable or Displayed");
		}

		if (btn_Filter.isEnabled() && btn_Filter.isDisplayed()) {
			//fnWriteSteps("Pass", "Filter button is enable  and Displayed");
		} else {
			//fnWriteSteps("Fail", "Filter button is not enable or Displayed");
		}

		if (btn_Setting.isEnabled() && btn_Setting.isDisplayed()) {
			//fnWriteSteps("Pass", "Setting button is enable and Displayed");
		} else {
			//fnWriteSteps("Fail", "Setting button is not enable or Displayed");
		}

		if (btn_Export.isEnabled() && btn_Export.isDisplayed()) {
			//fnWriteSteps("Pass", "Export button is enable  and Displayed");
		} else {
			//fnWriteSteps("Fail", "Export button is not enable or Displayed");
		}

		if (btn_Misc.isEnabled() && btn_Misc.isDisplayed()) {
			//fnWriteSteps("Pass", "Misc button is enable");
		} else {
			//fnWriteSteps("Fail", "Misc button is not enable or Displayed");
		}
	}

	public boolean fn_Check_MandatoryField_Validation(String strTaxName, String strTaxType, String strTaxRate,
			String strInputLedger, String strReturnable, String strReturnRate, String strActive) {
		boolean Webelement = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxName, 5);
		if (txt_TaxName.isDisplayed() && txt_TaxName.isEnabled()) {
			BaseTest.getLogger(getClass()).info("TaxName  is displyed or Enabled");
			GenericMethods.fn_SetTextBoxValue(txt_TaxName, strTaxName);
			//fnWriteSteps("Pass", "Tax Name  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Tax Name is not displyed or Enabled");
			//fnWriteSteps("Fail", "Tax Name is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxType, 5);
		if (txt_TaxType.isDisplayed() && txt_TaxType.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Tax Type is displyed or Enabled");
			GenericMethods.fn_SetDropdownBoxValue(txt_TaxType, strTaxType);
			//fnWriteSteps("Pass", "Tax Type  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Tax Type is not displyed or Enabled");
			//fnWriteSteps("Fail", "Tax Type is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxRate, 5);
		if (txt_TaxRate.isDisplayed() && txt_TaxRate.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Tax Rate is displyed or Enabled");
			GenericMethods.fn_SetTextBoxValue(txt_TaxRate, strTaxRate);
			//fnWriteSteps("Pass", "Tax Rate  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Tax Rate is not displyed or Enabled");
			//fnWriteSteps("Fail", "Tax Rate is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_InputLedger, 5);
		if (txt_InputLedger.isDisplayed() && txt_InputLedger.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Input Ledger is displyed or Enabled");
			GenericMethods.fn_SetDropdownBoxValue(txt_InputLedger, strInputLedger);
			//fnWriteSteps("Pass", "Input Ledger  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Input Ledger is not displyed or Enabled");
			//fnWriteSteps("Fail", "Input Ledger is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", chk_Returnable, 5);
		if (chk_Returnable.isDisplayed() && chk_Returnable.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Returnable is displyed or Enabled");
			GenericMethods.fn_Check_CheckBox(chk_Returnable, strReturnable);
			//fnWriteSteps("Pass", "Returnable is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Returnable is not displyed or Enabled");
			//fnWriteSteps("Fail", "Returnable is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_ReturnRate, 5);
		if (txt_ReturnRate.isDisplayed() && txt_ReturnRate.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Returnable Rate is displyed or Enabled");
			GenericMethods.fn_SetTextBoxValue(txt_ReturnRate, strReturnRate);
			//fnWriteSteps("Pass", "Returnable Rate is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Returnable Rate is not displyed or Enabled");
			//fnWriteSteps("Fail", "Returnable Rate is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", chk_Active, 5);
		if (chk_Active.isDisplayed() && chk_Active.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Returnable Rate is displyed or Enabled");
			GenericMethods.fn_Check_CheckBox(chk_Active, strActive);
			//fnWriteSteps("Pass", "Returnable Rate is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Returnable Rate is not displyed or Enabled");
			//fnWriteSteps("Fail", "Returnable Rate is not displyed or Enabled");
		}
		return Webelement;
	}

	public void fn_Send_Values_TaxRate(String strTaxName, String strTaxType, String strTaxRate, String strDescription,
			String strInputLedger, String strReturnable, String strReturnRate, String strActive) {
		if (strTaxName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxName, 5);
			GenericMethods.fn_SetTextBoxValue(txt_TaxName, strTaxName);
			BaseTest.getLogger(getClass()).info("Tax name is Entered");
		}
		if (strTaxType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxType, 5);
			GenericMethods.fn_SetDropdownBoxValue(txt_TaxType, strTaxType);
			BaseTest.getLogger(getClass()).info("Tax Type is Enetered");
		}
		if (strTaxRate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxRate, 5);
			GenericMethods.fn_SetTextBoxValue(txt_TaxRate, strTaxRate);
			BaseTest.getLogger(getClass()).info("Tax Rate is Entered");
		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 5);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			BaseTest.getLogger(getClass()).info("Description is Entered");
		}
		if (strInputLedger != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_InputLedger, 5);
			GenericMethods.fn_SetDropdownBoxValue(txt_InputLedger, strInputLedger);
			BaseTest.getLogger(getClass()).info("Input Ledger is Entered");
		}
		if (strReturnable != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Returnable, 5);
			GenericMethods.fn_Check_CheckBox(chk_Returnable, strReturnable);
			BaseTest.getLogger(getClass()).info("Returnable is Entered");
		}
		if (strReturnRate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ReturnRate, 5);
			GenericMethods.fn_SetTextBoxValue(txt_ReturnRate, strReturnRate);
			BaseTest.getLogger(getClass()).info("Return Rate is Entered");
		}
		if (strActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Active, 5);
			GenericMethods.fn_Check_CheckBox(chk_Active, strActive);
			BaseTest.getLogger(getClass()).info("Active is checked");
		}

	}

	public boolean fn_Check_Record_Is_Saved_Or_Not(String strTaxName) {
		BaseTest.getLogger(getClass()).info("********************finding the records in grid**********************");
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().frame("COM_TaxRates");
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		//DriverManager.getWebDriver().switchTo().frame("COM_TaxRates");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filter, 10);
		btn_Filter.click();
		BaseTest.getLogger(getClass()).info("filter button is clicked");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
		btn_ShowAll.click();
		BaseTest.getLogger(getClass()).info("Show all button is clicked");
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fnwait(10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strTaxName);
		GenericMethods.fnwait(10);
		List<WebElement> tableRows=DriverManager.getWebDriver().findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strTaxName.trim())) {
				BaseTest.getLogger(getClass()).info("tax name is found");
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("********************Record is found in grid **********************");
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
				BaseTest.getLogger(getClass()).info("********************Record is not found in grid **********************");
			}
		}
		//DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	}
	public boolean fn_Check_Edit_Record(String strTaxName) {
		BaseTest.getLogger(getClass()).info("********************finding the records in grid**********************");
		GenericMethods.fnwait(5);
		//DriverManager.getWebDriver().switchTo().frame("COM_TaxRates");
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		//DriverManager.getWebDriver().switchTo().frame("COM_TaxRates");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filter, 10);
		btn_Filter.click();
		BaseTest.getLogger(getClass()).info("filter button is clicked");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
		btn_ShowAll.click();
		BaseTest.getLogger(getClass()).info("Show all button is clicked");
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strTaxName);
		GenericMethods.fnwait(10);
		List<WebElement> tableRows=DriverManager.getWebDriver().findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strTaxName.trim())) {
				Actions Web_Action = new Actions(DriverManager.getWebDriver()).doubleClick(tableRows.get(i));
				Web_Action.build().perform();
				BaseTest.getLogger(getClass()).info("tax name is found");
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("********************Record is in Edit Mode**********************");
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
				BaseTest.getLogger(getClass()).info("********************Record Is not in Edit Mode **********************");
			}
		}
		//DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	}
	public boolean fn_Check_Delete_Record(String strTaxName) {
		BaseTest.getLogger(getClass()).info("********************finding the records in grid**********************");
		GenericMethods.fnwait(5);
		//DriverManager.getWebDriver().switchTo().frame("COM_TaxRates");
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		//DriverManager.getWebDriver().switchTo().frame("COM_TaxRates");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filter, 10);
		btn_Filter.click();
		BaseTest.getLogger(getClass()).info("filter button is clicked");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
		btn_ShowAll.click();
		BaseTest.getLogger(getClass()).info("Show all button is clicked");
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strTaxName);
		GenericMethods.fnwait(10);
		List<WebElement> tableRows=DriverManager.getWebDriver().findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strTaxName.trim())) {
				BaseTest.getLogger(getClass()).info("tax name is found");
				DriverManager.getWebDriver().findElement(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr["+(i+1)+"]//td[5]")).click();
				GenericMethods.fnwait(5);
				btn_Delete.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("********************Record is Deleted**********************");
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
				BaseTest.getLogger(getClass()).info("********************Record Is not Deleted **********************");
			}
		}
		//DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	}
}
