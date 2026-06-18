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

public class BackOffice_Retail_PaymentMethods extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement btn_menuFilters;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_menuSettings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_menuExport;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_menuUtilities;
	// new
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_PaymentModeCode_I']")
	WebElement txt_PaymentModeCode;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_PaymentModeTypeCode_callbackFields_txt_TextField_I']")
	WebElement txt_PaymentModeType;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_PaymentMode_I']")
	WebElement txt_PaymentMode;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_GLCode_callbackFields_txt_TextField_I']")
	WebElement txt_Ledger;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_SeqNo_I']")
	WebElement txt_SequenceNo;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BankChargesRate_I']")
	WebElement txt_BankChargesRate;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BankChargesGLCode_callbackFields_txt_TextField_I']")
	WebElement txt_BankChargesGLCode;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement txt_Description;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ReceivableMode_S_D']")
	WebElement chk_ReceivableMode;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_PayableMode_S_D']")
	WebElement chk_PayableMode;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Active_S_D']")
	WebElement chk_IsActive;
	// Edit Payment Methods
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_PaymentModeCode_0_I']")
	WebElement txt_EditPaymentModeCode;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_PaymentModeTypeCode_0_callbackFields_0_txt_TextField_0_I']")
	WebElement txt_EditPaymentModeType;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_PaymentMode_0_I']")
	WebElement txt_EditPaymentMode;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_GLCode_0_callbackFields_0_txt_TextField_0_I']")
	WebElement txt_EditLedger;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_SeqNo_0_I']")
	WebElement txt_EditSequence;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BankChargesRate_0_I']")
	WebElement txt_EditBankChargesRate;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BankChargesGLCode_0_callbackFields_0_txt_TextField_0_I']")
	WebElement txt_EditBankChargesGLCode;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I']")
	WebElement txt_EditDescription;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ReceivableMode_0_S_D']")
	WebElement chk_editReceivableMode;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_PayableMode_0']")
	WebElement chk_EditPayableMode;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Active_0_S_D']")
	WebElement chk_EditIsActive;
	// Navigation Bar
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Save']")
	WebElement btn_Save;
	@FindBy(xpath = "//span[@class='dx-vam'][text()='Show all']")
	WebElement btn_ShaowAll;

	public BackOffice_Retail_PaymentMethods() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add Button is working");
		} else {
			BaseTest.getLogger(getClass()).info("Add Button is not Working ");
		}
	}

	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save Button is working");
		} else {
			BaseTest.getLogger(getClass()).info("Save Button is not Working ");
		}
	}

	public boolean fn_PaymentMethods_Saved_Or_Not(String strPaymentModeCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_menuFilters, 10);
		btn_menuFilters.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShaowAll, 10);
		btn_ShaowAll.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPaymentModeCode);
		GenericMethods.fnwait(3);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strPaymentModeCode.trim())) {
				GenericMethods.fnwait(10);
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Payment ModeCode mentTypes is found");
				break;
			}
		}
		return ActualResult;

	}

	public boolean fn_Edit_Record_PaymentMethods(String strPaymentModeCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_menuFilters, 10);
		btn_menuFilters.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShaowAll, 10);
		btn_ShaowAll.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPaymentModeCode);
		GenericMethods.fnwait(3);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strPaymentModeCode.trim())) {
				GenericMethods.fnwait(10);
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).doubleClick(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Payment ModeCode mentTypes is found");
				break;
			}
		}
		return ActualResult;

	}

	public boolean fn_Delete_PaymentMethods(String strPaymentModeCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_menuFilters, 10);
		btn_menuFilters.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShaowAll, 10);
		btn_ShaowAll.click();
		GenericMethods.fnwait(6);
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPaymentModeCode);
		GenericMethods.fnwait(3);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strPaymentModeCode.trim())) {
				GenericMethods.fnwait(10);
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']"))
						.click();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_btnConfirmImg']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Payment ModeCode mentTypes is found");
				break;
			}
		}
		return ActualResult;

	}

	public void fn_Create_PaymentMethods(String strPaymentModeCode, String strPaymentModeType, String strPaymentMode,
			String strLedger, String strSequenceNo, String strBankChargesRate, String strBankChargesGLCode,
			String strDescription, String strReceivableMode, String strPayableMode, String strActive) {
		if (strPaymentModeCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PaymentModeCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_PaymentModeCode, strPaymentModeCode);
			BaseTest.getLogger(getClass()).info("Payment Mode Code is entered");
		}
		if (strPaymentModeType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PaymentModeType, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_PaymentModeType, strPaymentModeType);
			BaseTest.getLogger(getClass()).info("Payment Mode Type is entered");
		}
		if (strPaymentMode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PaymentMode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_PaymentMode, strPaymentMode);
			BaseTest.getLogger(getClass()).info("Payment Mode is entered");
		}
		if (strLedger != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Ledger, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Ledger, strLedger);
			BaseTest.getLogger(getClass()).info("Ledger is entered");
		}
		if (strSequenceNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_SequenceNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_SequenceNo, strSequenceNo);
			BaseTest.getLogger(getClass()).info("Sequence No is entered");
		}
		if (strBankChargesRate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BankChargesRate, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BankChargesRate, strBankChargesRate);
			BaseTest.getLogger(getClass()).info("Bank Charges Rate is entered");
		} else {
			txt_BankChargesRate.clear();
		}
		if (strBankChargesGLCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BankChargesGLCode, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_BankChargesGLCode, strBankChargesGLCode);
			BaseTest.getLogger(getClass()).info("Bank Charges GL Code entered");
		} else {
			txt_BankChargesGLCode.clear();
		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			BaseTest.getLogger(getClass()).info("Description is entered");
		} else {
			txt_Description.clear();
		}
		if (strReceivableMode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_ReceivableMode, 10);
			GenericMethods.fn_Check_CheckBox(chk_ReceivableMode, strReceivableMode);
		}
		if (strPayableMode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_PayableMode, 10);
			GenericMethods.fn_Check_CheckBox(chk_PayableMode, strPayableMode);
		}
		if (strActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_IsActive, 10);
			GenericMethods.fn_Check_CheckBox(chk_IsActive, strActive);
		}

	}

	public void fn_Edit_Payment_Methods(String strEditPaymentModeType, String strEditPaymentMode, String strEditLedger,
			String strEditSequenceNo, String strEditBankChargesRate, String strEditBankChargesGLCode,
			String strEditDescription, String strEditReceivableMode, String strEditPayableMode,
			String strEditIsActive) {
		if (strEditPaymentModeType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditPaymentModeType, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_EditPaymentModeType, strEditPaymentModeType);
			BaseTest.getLogger(getClass()).info("Payment Mode Type modified");
		}
		if (strEditPaymentMode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditPaymentMode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditPaymentMode, strEditPaymentMode);
			BaseTest.getLogger(getClass()).info("Payment Mode is modified");
		}
		if (strEditLedger != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditLedger, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_EditLedger, strEditLedger);
			BaseTest.getLogger(getClass()).info("Ledger is modified");
		}
		if (strEditSequenceNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditSequence, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditSequence, strEditSequenceNo);
			BaseTest.getLogger(getClass()).info("Sequence No is modified");
		}
		if (strEditBankChargesRate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBankChargesRate, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditBankChargesRate, strEditBankChargesRate);
			BaseTest.getLogger(getClass()).info("Bank Charges Rate is modified");
		} else {
			txt_EditBankChargesRate.clear();
			BaseTest.getLogger(getClass()).info("Bank Charges Rate is clared");
		}
		if (strEditBankChargesGLCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBankChargesGLCode, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_EditBankChargesGLCode, strEditBankChargesGLCode);
			BaseTest.getLogger(getClass()).info("Bank Charges GL Code is modified");
		} else {
			txt_EditBankChargesGLCode.clear();
			BaseTest.getLogger(getClass()).info("Bank Charges GL Code is clared");
		}
		if (strEditDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditDescription, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditDescription, strEditDescription);
			BaseTest.getLogger(getClass()).info("Description is modified");
		} else {
			txt_EditDescription.clear();
			BaseTest.getLogger(getClass()).info("Description is clear");
		}
		if (strEditReceivableMode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_editReceivableMode, 10);
			GenericMethods.fn_Check_CheckBox(chk_editReceivableMode, strEditReceivableMode);
			BaseTest.getLogger(getClass()).info("Receivable Mode is checked or Unchecked");
		}
		if (strEditPayableMode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditPaymentMode, 10);
			GenericMethods.fn_Check_CheckBox(txt_EditPaymentMode, strEditPayableMode);
			BaseTest.getLogger(getClass()).info("Payment Mode is checked or unchecked");
		}
		if (strEditIsActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_EditIsActive, 10);
			GenericMethods.fn_Check_CheckBox(chk_EditIsActive, strEditIsActive);
			BaseTest.getLogger(getClass()).info("Isactive is checked or unchecked");
		}
	}

	public boolean fn_Check_Edit_PaymentModeCode(String strPaymentModeCode) {
		boolean value = false;
		if (strPaymentModeCode != null) {
			value = txt_EditPaymentModeCode.isEnabled();
		}
		return value;

	}
}
