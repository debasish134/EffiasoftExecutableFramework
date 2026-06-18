package JBBackOffice.Retail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_Supplier extends WebDriverUtility {
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd']")
	WebElement btn_Add;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")
	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btn_Delete_CD']")
	WebElement btnDelete;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnPrint_CD']")
	WebElement btnPrint;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")
	WebElement SearchCloseIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")
	WebElement SearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")
	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_Settings;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;

	@FindBy(xpath = "//span[@class='dx-vam dxm-contentText'][text()='Show All']")
	WebElement btn_ShowAll;

	@FindBy(xpath = "//input[@id = 'body_txt_Organization_I']")
	WebElement txt_Organization;
	@FindBy(xpath = "//input[@id='body_lookup_StatusCode_callbackFields_txt_TextField_I']")
	WebElement txt_Status;
	@FindBy(xpath = "//input[@id = 'body_lookup_CountryCode_callbackFields_txt_TextField_I']")
	WebElement txt_CountryCode;
	@FindBy(xpath = "//input[@id = 'body_lookup_State_I']")
	WebElement txt_StateCode;
	@FindBy(xpath = "//input[@id = 'body_lookup_City_I']")
	WebElement txt_CityCode;
	@FindBy(xpath = "//input[@id='body_txt_Email_I']")
	WebElement txt_EmailId;
	@FindBy(xpath = "//input[@id='body_cpMobile_txt_Phone_I']")
	WebElement txt_PhoneNumber;
	@FindBy(xpath = "//input[@id='body_txt_CreditDays_I']")
	WebElement txt_CreditDays;

	@FindBy(xpath = "//input[@id='body_txt_ZipCode_I']")
	WebElement txt_ZipCode;
	@FindBy(xpath = "//textarea[@id='body_txt_Address_I']")
	WebElement txt_Address;
	@FindBy(xpath = "//input[@id='body_txt_GSTNo_I']")
	WebElement txt_GSTNo;
	@FindBy(xpath = "//input[@id='body_txt_VATNo_I']")
	WebElement txt_VATNo;

	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBoxForGrid;

	@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")
	WebElement btn_Close;

	@FindBy(xpath = "//div[@id = 'body_btnSave_CD']")
	WebElement btn_Save;
	@FindBy(xpath = "//td[@id='body_txt_Organization_ETC']")
	WebElement txt_ErrorMSG;

	public BackOffice_Retail_Supplier() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);

	}

	public void fn_Click_On_Add_New_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			System.out.println("Add button is enable and displaying on UI and waiting for 2 sec");
			btn_Add.click();
			//fnWriteSteps("Pass", "Add button is displayed or not enabled");
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed or not enabled");
		}
	}

	public void fn_Click_On_CloseButton() {
		System.out.println("cliking on Close Button Wait ");
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 10);
			GenericMethods.fn_Scroll_Web_Page(btn_Close);
			btn_Close.click();
			System.out.println("Close Button is working");
			//fnWriteSteps("Pass", "Save button is displayed or not enabled");
		} else {
			//fnWriteSteps("Fail", "Save button is not displayed or not enabled");
			System.out.println("---Close Button is Not working----");
		}
	}

	public void fn_Check_Element_Enable() {
		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			//fnWriteSteps("Pass", "Add Button is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "Add Button is Not Enabled or Displyed");
		}
		if (txt_SearchBox.isEnabled() && txt_SearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "SearchBox Box is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "SearchBox Box is Not Enabled or Displyed");
		}
		if (SearchIcon.isEnabled() && SearchIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "SearchIcon  is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "SearchIcon  is Not Enabled or Displyed");
		}
		if (SearchCloseIcon.isEnabled() && SearchCloseIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Close Icon  is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "Search Close Icon  is Not Enabled or Displyed");
		}
		if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh Button is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "Refresh Button is Not Enabled or Displyed");
		}

		if (btn_Settings.isEnabled() && btn_Settings.isDisplayed()) {
			//fnWriteSteps("Pass", "Settingsr is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "Settings  is Not Enabled or Displyed");
		}
	}

	public void fn_Click_On_SaveButton() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			GenericMethods.fn_Scroll_Web_Page(btn_Save);
			btn_Save.click();
			//fnWriteSteps("Pass", "Save button is displayed or not enabled");
		} else {
			System.out.println("Save Button is not clicked");
			//fnWriteSteps("Fail", "Save button is not displayed or not enabled");
		}
	}

	public boolean fn_Check_Record_SavedOrNot(String strOraganization) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		System.out.println("Swich to Frame");
		GenericMethods.fn_ConditionalWaitForElement("Web", btnFilter, 4);
		btnFilter.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 4);
		btn_ShowAll.click();
		GenericMethods.fn_SetTextBoxValue(txt_SearchBoxForGrid, strOraganization);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Oraganization");
		List<WebElement> tableRow = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		GenericMethods.fnwait(10);
		System.out.println("Table values are found");
		for (int i = 1; i < tableRow.size(); i++) {
			System.out.println(tableRow.get(i).getText().trim());
			if (tableRow.get(i).getText().trim().equals((strOraganization).trim())) {
				ActualResult = true;
				if (ActualResult = true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;

	}

	public boolean fn_Check_Record_EditRecord(String strOraganization) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		System.out.println("Swich to Frame");
		GenericMethods.fn_ConditionalWaitForElement("Web", btnFilter, 4);
		btnFilter.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 4);
		btn_ShowAll.click();
		GenericMethods.fn_SetTextBoxValue(txt_SearchBoxForGrid, strOraganization);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Oraganization");
		List<WebElement> tableRow = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		GenericMethods.fnwait(10);
		System.out.println("Table values are found");
		for (int i = 1; i < tableRow.size(); i++) {
			System.out.println(tableRow.get(i).getText().trim());
			if (tableRow.get(i).getText().trim().equals((strOraganization).trim())) {
				Actions Web_Action = new Actions(DriverManager.getWebDriver()).doubleClick(tableRow.get(i));
				Web_Action.build().perform();
				ActualResult = true;
				if (ActualResult = true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;

	}

	public boolean fn_Check_Record_DeleteRecord(String strOraganization) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fnwait(10);
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		System.out.println("Swich to Frame");
		GenericMethods.fn_ConditionalWaitForElement("Web", btnFilter, 4);
		btnFilter.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 4);
		btn_ShowAll.click();
		GenericMethods.fn_SetTextBoxValue(txt_SearchBoxForGrid, strOraganization);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Oraganization");
		List<WebElement> tableRow = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		GenericMethods.fnwait(10);
		System.out.println("Table values are found");
		for (int i = 1; i < tableRow.size(); i++) {
			System.out.println(tableRow.get(i).getText().trim());
			if (tableRow.get(i).getText().trim().equals((strOraganization).trim())) {

				tableRow.get(i).click();
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_ctl00_btn_DeleteImg']")).click();
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
				System.out.println("Record is Deleted");
				ActualResult = true;
				if (ActualResult = true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;

	}

	public boolean fn_Check_Supplier_Creation_Mandatory_Field_Category(String strOrganization, String strStatus,
			String strCountryCode, String strStateCode, String strCityCode) {
		boolean Webelement = false;
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a franme to click on add button");
		fn_Click_On_Add_New_Button();
		if (txt_Organization.isDisplayed() && txt_Organization.isEnabled()) {
			System.out.println("Organization code is displyed or Enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_Organization, strOrganization);
			//fnWriteSteps("Pass", "Organization code is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Organization code is not displyed or Enabled");
			//fnWriteSteps("Fail", "Organization code is not displyed or Enabled");
		}
		if (txt_Status.isDisplayed() && txt_Status.isEnabled()) {
			System.out.println("Status  is displyed or Enabled");
			GenericMethods.fn_Scroll_Web_Page(txt_Status);
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetDropdownBoxValue(txt_Status, strStatus);
			//fnWriteSteps("Pass", "Status  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Status is not displyed or Enabled");
			//fnWriteSteps("Fail", "Status is not displyed or Enabled");
		}
		if (txt_CountryCode.isDisplayed() && txt_CountryCode.isEnabled()) {
			System.out.println("CountryCode  is displyed or Enabled");
			GenericMethods.fn_Scroll_Web_Page(txt_CountryCode);
			txt_CountryCode.clear();
			GenericMethods.fnwait(3);
			txt_CountryCode.sendKeys(strCountryCode);
			GenericMethods.fnwait(4);
			List<WebElement> ddlList = DriverManager.getWebDriver().findElements(By.xpath("//p[@class='lookupHeader']"));
			for (int i = 0; i < ddlList.size(); i++) {
				if (ddlList.get(i).getText().equalsIgnoreCase(strCountryCode)) {
					ddlList.get(i).click();
				}

			}
			//fnWriteSteps("Pass", "CountryCode  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("CountryCode is not displyed or Enabled");
			//fnWriteSteps("Fail", "CountryCode is not displyed or Enabled");
		}
		if (txt_StateCode.isDisplayed() && txt_StateCode.isEnabled()) {
			System.out.println("StateCode  is displyed or Enabled");
			GenericMethods.fn_Scroll_Web_Page(txt_StateCode);
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetDropdownBoxValue(txt_StateCode, strStateCode);
			//fnWriteSteps("Pass", "StateCode  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("StateCode is not displyed or Enabled");
			//fnWriteSteps("Fail", "StateCode is not displyed or Enabled");
		}
		if (txt_CityCode.isDisplayed() && txt_CityCode.isEnabled()) {
			System.out.println("CityCode  is displyed or Enabled");
			GenericMethods.fn_Scroll_Web_Page(txt_CityCode);
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetDropdownBoxValue(txt_CityCode, strCityCode);
			//fnWriteSteps("Pass", "CityCode  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("CityCode is not displyed or Enabled");
			//fnWriteSteps("Fail", "CityCode is not displyed or Enabled");
		}
		fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		return Webelement;

	}

	public void fn_Sending_Values_To_AllTextFields(String strOrganizationName, String strCountryCode, String strStatus, String strCreditDay, String strPhoneNumber,
			String strEmailId, String strState, String strCity, String StrPinCode, String strAddresss, String strVATNo,
			String strGSTNo) {

		if (strOrganizationName != null) {
			//System.out.println(strOrganizationEdit);
			//strOrganizationName = null;
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Organization, 5);
			System.out.println("Organization Value is Entering");
			GenericMethods.fn_SetTextBoxValue(txt_Organization, strOrganizationName);
			System.out.println("Organization Value is Entered");
		}
		
		if (strCountryCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_CountryCode, 5);
			System.out.println("CountryCode  is displyed or Enabled");
			GenericMethods.fn_Scroll_Web_Page(txt_CountryCode);
			txt_CountryCode.clear();
			GenericMethods.fnwait(3);
			txt_CountryCode.sendKeys(strCountryCode);
			GenericMethods.fnwait(4);
			List<WebElement> ddlList = DriverManager.getWebDriver().findElements(By.xpath("//p[@class='lookupHeader']"));
			for (int i = 0; i < ddlList.size(); i++) {
				if (ddlList.get(i).getText().equalsIgnoreCase(strCountryCode)) {
					ddlList.get(i).click();
					break;
				}

			}
		}

		if (strStatus != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Status, 5);
			System.out.println("Status Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetDropdownBoxValue(txt_Status, strStatus);
			System.out.println("Status Value is Entered");
		}
		if (strCreditDay != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_CreditDays, 5);
			System.out.println("CreditDay Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_CreditDays);
			GenericMethods.fn_SetTextBoxValue(txt_CreditDays, strCreditDay);
			System.out.println("CreditDay Value is Entered");
		}
		if (strPhoneNumber != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PhoneNumber, 10);
			System.out.println("Phone number Value is Entering");
			GenericMethods.fn_Scroll_Web_Page(txt_PhoneNumber);
			GenericMethods.fn_SetTextBoxValue(txt_PhoneNumber, strPhoneNumber);
			System.out.println("Phone number Value is Entered");
		}
		if (strEmailId != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EmailId, 5);
			System.out.println("Email Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_EmailId);
			GenericMethods.fn_SetTextBoxValue(txt_EmailId, strEmailId);
			System.out.println("Email Value is Entered");

		}
		if (strState != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_StateCode, 5);
			System.out.println("State Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_StateCode);
			GenericMethods.fn_SetDropdownBoxValue(txt_StateCode, strState);
			System.out.println("State Value is Entered");
		}
		if (strCity != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_CityCode, 5);
			System.out.println("CityCode Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_CityCode);
			GenericMethods.fn_SetDropdownBoxValue(txt_CityCode, strCity);
			System.out.println("CityCode Value is Entered");
		}
		if (StrPinCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ZipCode, 5);
			System.out.println("ZipCode Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_ZipCode);
			GenericMethods.fn_SetTextBoxValue(txt_ZipCode, StrPinCode);
			System.out.println("ZipCode Value is Entered");
		}
		if (strAddresss != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Address, 5);
			System.out.println("Address Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_Address);
			GenericMethods.fn_SetTextBoxValue(txt_Address, strAddresss);
			System.out.println("Address Value is Entered");
		}
		if (strVATNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_VATNo, 5);
			System.out.println("VATNo Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_VATNo);
			GenericMethods.fn_SetTextBoxValue(txt_VATNo, strVATNo);
			System.out.println("VATNo Value is Entered");
		}
		if (strGSTNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_GSTNo, 5);
			System.out.println("GSTNo Value is Entering");
			GenericMethods.fnwait(3);
			GenericMethods.fn_Scroll_Web_Page(txt_GSTNo);
			GenericMethods.fn_SetTextBoxValue(txt_GSTNo, strGSTNo);
			System.out.println("GSTNo Value is Entered");
		}
		GenericMethods.fnwait(10);
		fn_Click_On_SaveButton();

		GenericMethods.fnwait(10);
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 5);
		btn_Close.click();
	}

	public void fn_Removing_Supplier_Values(String strOrganizationName) {
		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		GenericMethods.fnwait(3);
		System.out.println("claar email");
		GenericMethods.fn_Scroll_Web_Page(txt_EmailId);
		txt_EmailId.clear();
		GenericMethods.fnwait(3);
		GenericMethods.fn_Scroll_Web_Page(txt_Address);
		txt_Address.clear();
		GenericMethods.fnwait(3);
		GenericMethods.fn_Scroll_Web_Page(txt_Address);
		txt_ZipCode.clear();
		GenericMethods.fnwait(3);
		GenericMethods.fn_Scroll_Web_Page(txt_CreditDays);
		txt_CreditDays.clear();
		GenericMethods.fnwait(3);
		GenericMethods.fn_Scroll_Web_Page(txt_GSTNo);
		txt_GSTNo.clear();
		GenericMethods.fnwait(3);
		GenericMethods.fn_Scroll_Web_Page(txt_VATNo);
		txt_VATNo.clear();
		GenericMethods.fnwait(3);
		GenericMethods.fn_Scroll_Web_Page(txt_PhoneNumber);
		txt_PhoneNumber.clear();
		fn_Click_On_SaveButton();
		GenericMethods.fnwait(10);
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 5);
		GenericMethods.fn_Scroll_Web_Page(btn_Close);
		btn_Close.click();
	}

	public String fn_Enter_Existing_Supplier(String strOrganization) {
		String ErrorMsg = null;

		DriverManager.getWebDriver().switchTo().frame("PUR_SuppliersB2B");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a franme to click on add button");
		fn_Click_On_Add_New_Button();
		if (txt_Organization.isDisplayed() && txt_Organization.isEnabled()) {
			System.out.println("Organization code is displyed or Enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_Organization, strOrganization);
			//fnWriteSteps("Pass", "Organization code is displyed or Enabled");
		}
		GenericMethods.fnwait(2);
		fn_Click_On_SaveButton();
		GenericMethods.fnwait(2);
		ErrorMsg = txt_ErrorMSG.getText();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 5);
		btn_Close.click();
		return ErrorMsg;

	}

}
