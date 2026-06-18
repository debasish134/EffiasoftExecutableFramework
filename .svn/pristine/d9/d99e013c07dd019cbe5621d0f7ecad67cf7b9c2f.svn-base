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

public class BackOffice_Retail_ExpenseCategories extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_MenuSettings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_MenuExport;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_MenuUtilities;

	// Adding
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ExpenseCategory_I']")
	WebElement txt_ExpenseCategory;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ParentExpenseCategoryID_callbackFields_txt_TextField_I']")
	WebElement txt_ParentExpenseCategory;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_UserOrgBranchID_callbackFields_txt_TextField_I']")
	WebElement txt_Branch;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement txt_Description;
	// Edit
	@FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ExpenseCategory_0_I']")
	WebElement txt_EditExpenseCategory;
	@FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ParentExpenseCategoryID_0_callbackFields_0_txt_TextField_0_I']")
	WebElement txt_EditParentExpenseCategory;
	@FindBy(xpath="//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I']")
	WebElement txt_EditDescription;
	

	// Navigation Bar
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btn_Close;

	public BackOffice_Retail_ExpenseCategories() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_Add_Button() {
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button id Working ");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not Working");
		}
	}

	public void fn_Click_On_Save_Button() {
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save button is working");
		} else {
			BaseTest.getLogger(getClass()).info("Save button is not working");
		}
	}

	public boolean fn_ExpenseCategories_Is_Saved_Or_Not(String strExpenseCategory) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strExpenseCategory);
		GenericMethods.fnwait(3);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strExpenseCategory.trim())) {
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

	public boolean fn_Edit_ExpenseCategories(String strExpenseCategory) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strExpenseCategory);
		GenericMethods.fnwait(3);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strExpenseCategory.trim())) {
				GenericMethods.fnwait(10);
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Payment ModeCode mentTypes is found");
				break;
			}
		}
		return ActualResult;

	}
	public boolean fn_Delete_ExpenseCategories(String strExpenseCategory) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strExpenseCategory);
		GenericMethods.fnwait(3);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strExpenseCategory.trim())) {
				GenericMethods.fnwait(10);
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']"))
						.click();
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_parentCallbackPanel_ParentGrid_btnConfirm_CD']//img")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Payment ModeCode mentTypes is found");
				break;
			}
		}
		return ActualResult;

	}
	
	
	public void fn_Create_Expense_Categories(String strExpenseCategory, String strParentExpenseCategory,
			String strDescription) {
		if (strExpenseCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ExpenseCategory, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ExpenseCategory, strExpenseCategory);
			BaseTest.getLogger(getClass()).info("Expense Category is entered");
		}
		if (strParentExpenseCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ParentExpenseCategory, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_ParentExpenseCategory, strParentExpenseCategory);
			BaseTest.getLogger(getClass()).info("Parent Expense Category is entered");
		} else {
			txt_ParentExpenseCategory.clear();
			BaseTest.getLogger(getClass()).info("Parent Expense Category is clear");
		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			BaseTest.getLogger(getClass()).info("Description is entered");
		} else {
			txt_Description.clear();
			BaseTest.getLogger(getClass()).info("Description is clear");
		}
	}
	public void fn_Edit_Expense_Categories(String strExpenseCategory, String strParentExpenseCategory,
			String strDescription) {
		if (strExpenseCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditExpenseCategory, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditExpenseCategory, strExpenseCategory);
			BaseTest.getLogger(getClass()).info("Expense Category is modified");
		}
		if (strParentExpenseCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditParentExpenseCategory, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_EditParentExpenseCategory, strParentExpenseCategory);
			BaseTest.getLogger(getClass()).info("Parent Expense Category is modified");
		} else {
			txt_EditParentExpenseCategory.clear();
			BaseTest.getLogger(getClass()).info("Parent Expense Category is clear");
		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditDescription, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditDescription, strDescription);
			BaseTest.getLogger(getClass()).info("Description is Modified");
		} else {
			txt_EditDescription.clear();
			BaseTest.getLogger(getClass()).info("Description is clear");
		}
	}
}
