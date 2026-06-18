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

public class BackOffice_Retail_Department extends WebDriverUtility {
	// header part
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_menuSettings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_MenuExport;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_menuUtilities;
	// Adding new iteam
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Department_I']")
	WebElement txt_Department;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement txt_DiscountRule;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement txt_Description;
	// Editing Record
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Department_0_I']")
	WebElement edit_txtDepartment;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_DiscountRuleID_0_callbackFields_0_txt_TextField_0_I']")
	WebElement edit_txtDiscountRule;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I']")
	WebElement edit_txtDescription;
	// Saving and closing
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btn_Close;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ChildCallbackPanel_PageControlChild_ChildGrid1_btnConfirmImg']")
	WebElement btn_DeleteYes;

	public BackOffice_Retail_Department() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	/* button click event For Add*/
	public void fn_Click_On_Add_Button() {
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
			btn_Add.click();
			//fnWriteSteps("Pass", "Add button is Working");
		} else {
			//fnWriteSteps("Fail", "Add button is not Working");
		}
	}
	/* button click event For save*/
	public void fn_Click_On_Save_Button() {
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
			btn_Save.click();
			//fnWriteSteps("Pass", "Save button is Working");
		} else {
			//fnWriteSteps("Fail", "Save button is not Working");
		}
	}
	/* button click event For close*/
	public void fn_Click_On_Close_Button() {
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 10);
			btn_Close.click();
			//fnWriteSteps("Pass", "Close button is Working");
		} else {
			//fnWriteSteps("Fail", "Close button is not Working");
		}
	}
	/*checking element for enable or not*/
	public void fn_Check_Element_Enable_And_Displayed() {

		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			//fnWriteSteps("Pass", "Add Button is Enabled or Displayed ");
		} else {
			//fnWriteSteps("Fail", "Add Button is Not Enabled or Displayed");
		}
		if (txt_SearchBox.isEnabled() && txt_SearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Box is Enabled or Displayed");
		} else {
			//fnWriteSteps("Pass", "Search Box is Not Enabled or Displayed");
		}
		if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh Button is Enabled or Displayed");
		} else {
			//fnWriteSteps("Fail", "Refresh Button is Not Enabled or Displayed");
		}
		if (btn_menuSettings.isEnabled() && btn_menuSettings.isDisplayed()) {
			//fnWriteSteps("Pass", "Settings Button is Enabled and Displayed");
		} else {
			//fnWriteSteps("Fail", "Settings Button is Not Enabled and Displayed");
		}
		if (btn_menuUtilities.isEnabled() && btn_menuUtilities.isDisplayed()) {
			//fnWriteSteps("Pass", "Menu Utilities is Enabled and Displayed");
		} else {
			//fnWriteSteps("Fail", "Menu Utilities is Not Enabled and Displayed");
		}

	}
	/*creating mandatory filed validation*/
	public boolean fn_Check_Mandatory_Field_Validation(String strDepartment) {
		boolean Webelement = false;

		GenericMethods.fnwait(4);
		if (txt_Description.isDisplayed() && txt_Description.isEnabled()) {
			System.out.println("Description  is displyed or Enabled");
			System.out.println(strDepartment);
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_Department, strDepartment);
			//fnWriteSteps("Pass", "Description is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Description not displyed or Enabled");
			//fnWriteSteps("Fail", "Description not displyed or Enabled");
		}
		return Webelement;
	}
	/* creation for department*/
	public void fn_Enetring_Values(String strDepartment, String strDiscountRule, String strDescription) {
		if (strDepartment != null) {
			GenericMethods.fnwait(4);
			System.out.println("Entering Description value");
			GenericMethods.fn_SetTextBoxValue(txt_Department, strDepartment);
			System.out.println("Department value is Entered");
		}
		if (strDiscountRule != null) {
			GenericMethods.fnwait(4);
			System.out.println("Enetering discount trule value");
			GenericMethods.fn_SetDropdownBoxValue(txt_DiscountRule, strDiscountRule);
			System.out.println("Entered discount rule value");
		}
		if (strDescription != null) {
			GenericMethods.fnwait(4);
			System.out.println("Enetering Description trule value");
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			System.out.println("Entered Description rule value");
		}

	}
	/* modification of department screen*/
	public void fn_Enetring_Values_In_Edit(String strDepartment, String strDiscountRule, String strDescription) {
		if (strDepartment != null) {
			GenericMethods.fnwait(4);
			System.out.println("Entering Department value");
			GenericMethods.fn_SetTextBoxValue(edit_txtDepartment, strDepartment);
			System.out.println("Department value is Entered");
		}
		if (strDiscountRule != null) {
			GenericMethods.fnwait(4);
			System.out.println("Enetering discount trule value");
			GenericMethods.fn_SetDropdownBoxValue(edit_txtDiscountRule, strDiscountRule);
			System.out.println("Entered discount rule value");
		}
		if (strDescription != null) {
			GenericMethods.fnwait(4);
			System.out.println("Enetering Description trule value");
			GenericMethods.fn_SetTextBoxValue(edit_txtDescription, strDescription);
			System.out.println("Entered Description rule value");
		}

	}
	/* removing of department values*/
	public void fn_Removing_Values(String strDepartment, String strDiscountRule, String strDescription) {
		if (strDepartment != null) {
			GenericMethods.fnwait(4);
			System.out.println("Entering Department value");
			GenericMethods.fn_SetTextBoxValue(edit_txtDepartment, strDepartment);
			System.out.println("Department value is Entered");
		}
		if (strDiscountRule == null) {
			edit_txtDiscountRule.clear();
		}
		if (strDescription == null) {
			edit_txtDescription.clear();
		}
	}
	/* checking department is saved or not*/
	public boolean fn_Record_Is_Saved_Or_Not(String strDepartment) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDepartment);
		GenericMethods.fnwait(5);
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strDepartment).trim())) {
				ActualResult = true;
				if (ActualResult = true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
	}
	/* click on edit button in department */
	public boolean fn_Edit_Record(String strDepartment) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDepartment);
		GenericMethods.fnwait(5);
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strDepartment).trim())) {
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
	/* delete record in department */
	public boolean fn_Delete_Record(String strDepartment) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDepartment);
		GenericMethods.fnwait(5);
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strDepartment).trim())) {
				System.out.println(i);
				DriverManager.getWebDriver().findElement(
						By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr["
								+ (i + 1) + "]//td[5]//a[2]"))
						.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", btn_DeleteYes, 5);
				btn_DeleteYes.click();

				ActualResult = true;
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
	}

}
