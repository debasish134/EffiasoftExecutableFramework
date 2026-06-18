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

public class BackOffice_Retail_BinLocations extends WebDriverUtility {
	//haeader part 
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement btn_Filters;
	@FindBy(xpath = "//span[@class='dx-vam dxm-contentText'][text()='Show All']")
	WebElement btn_ShowAll;

	// Adding Bin Location
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_UserOrgBranchID_callbackFields_txt_TextField_I']")
	WebElement txt_Branch;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BinLocation_I']")
	WebElement txt_BinLocation;
	@FindBy(css  = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Area_I")
	WebElement txt_Area;                                                                
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BinRow_I']")
	WebElement txt_BinRow;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BinStack_I']")
	WebElement txt_BinStack;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BinLevel_I']")
	WebElement txt_BinLevel;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DepartmentID_callbackFields_txt_TextField_I']")
	WebElement txt_Department;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ReferenceNo_I']")
	WebElement txt_VoucherNo;
	@FindBy(css =  "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_BinType_I")
	WebElement txt_BinType;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Default_S_D']")
	WebElement chk_Default;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Active_S_D']")
	WebElement chk_Active;
	// Edit Bin Location
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_UserOrgBranchID_0_callbackFields_0_txt_TextField_0_I']")
	WebElement txt_EditBranch;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BinLocation_0_I']")
	WebElement txt_EditBinLocation;
	@FindBy(css =  "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Area_0_I")
	WebElement txt_EditArea;
	@FindBy(css =  "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BinRow_0_I")
	WebElement txt_EditBinRow;
	@FindBy(css =  "input#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BinStack_0_I")
	WebElement txt_EditBinStack;
	@FindBy(css  = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BinLevel_0_I")
	WebElement txt_EditBinLevel;
	@FindBy(css =  "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_DepartmentID_0_callbackFields_0_txt_TextField_0_I")
	WebElement txt_EditDepartment;
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ReferenceNo_0_I")
	WebElement txt_EditVoucherNo;
	@FindBy(css =  "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_BinType_0_I")
	WebElement txt_EditBinType;
	@FindBy(id =  "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Default_0_S_D")
	WebElement chk_EditDefault;
	@FindBy(id ="body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Active_0_S_D")
	WebElement chk_EditIsActive;
	// Navigation Bar
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;

	public BackOffice_Retail_BinLocations() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	/* adding  record in grid */
	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button is working");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not working");
		}

	}
	/* saveing  record  */
	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save button is working");

		} else {
			BaseTest.getLogger(getClass()).info("Save button is not working");
		}

	}
	
	
	public void fn_Send_Values_BinLocation_WithMandatoryDetails(String strBranch, String strBinLocation) {
		if (strBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Branch, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Branch, strBranch);
			BaseTest.getLogger(getClass()).info("Branch name is entered");
		}
		if (strBinLocation != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BinLocation, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BinLocation, strBinLocation);
			BaseTest.getLogger(getClass()).info("Bin location is entered");
		}
	}
	
	
	
	/* creating bind location  */
	public void fn_Send_Values_BinLocation(String strBranch, String strBinLocation, String strArea, String strBinRow,
			String strBinStack, String strBinLevel, String strDepartment, String strVoucherNo, String strBinType,
			String strDefault, String strActive) {
		if (strBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Branch, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Branch, strBranch);
			BaseTest.getLogger(getClass()).info("Branch name is entered");
		}
		if (strBinLocation != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BinLocation, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BinLocation, strBinLocation);
			BaseTest.getLogger(getClass()).info("Bin location is entered");
		}
		if (strArea != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Area, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Area, strArea);
			BaseTest.getLogger(getClass()).info("Area is entered");
		} else {
			txt_Area.clear();
			BaseTest.getLogger(getClass()).info("Area is cleared");
		}
		if (strBinRow != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BinRow, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BinRow, strBinRow);
			BaseTest.getLogger(getClass()).info("Bin row is entered");
		} else {
			txt_BinRow.clear();
			BaseTest.getLogger(getClass()).info("Bin row is cleared");
		}
		if (strBinStack != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BinStack, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BinStack, strBinStack);
			BaseTest.getLogger(getClass()).info("Bin Stack is entered");
		} else {
			txt_BinStack.clear();
			BaseTest.getLogger(getClass()).info("Bin stack is cleared");
		}
		if (strBinLevel != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BinLevel, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BinLevel, strBinLevel);
			BaseTest.getLogger(getClass()).info("Bin Level is entered");
		} else {
			txt_BinLevel.clear();
			BaseTest.getLogger(getClass()).info("Bin Level is cleared");
		}
		if (strDepartment != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Department, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Department, strDepartment);
			BaseTest.getLogger(getClass()).info("Department is entered");
		} else {
			txt_Department.clear();
			BaseTest.getLogger(getClass()).info("Department is cleared");
		}
		if (strVoucherNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_VoucherNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_VoucherNo, strVoucherNo);
			BaseTest.getLogger(getClass()).info("VoucherNo is entered");
		} else {
			txt_VoucherNo.clear();
			BaseTest.getLogger(getClass()).info("VoucherNo is cleared");
		}
		if (strBinType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BinType, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BinType, strBinType);
			BaseTest.getLogger(getClass()).info("Bin type is entered");
		} else {
			txt_BinType.clear();
			BaseTest.getLogger(getClass()).info("Bin typr is cleared");
		}
		if (strDefault != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Default, 10);
			GenericMethods.fn_Check_CheckBox(chk_Default, strDefault);
			BaseTest.getLogger(getClass()).info("Default is checked or Unchecked");

		}
		if (strActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Active, 10);
			GenericMethods.fn_Check_CheckBox(chk_Active, strDefault);
			BaseTest.getLogger(getClass()).info("Active is checked or Unchecked");
		}

	}
	/* modification for binlocation */
	public void fn_Edit_Values_BinLocation(String strBranch, String strBinLocation, String strArea, String strBinRow,
			String strBinStack, String strBinLevel, String strDepartment, String strVoucherNo, String strBinType,
			String strDefault, String strActive) {
		if (strBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBranch, 10);
			GenericMethods.fn_SetDropdownBoxValue( txt_EditBranch, strBranch);
			BaseTest.getLogger(getClass()).info("Branch name is edited");
		}
		if (strBinLocation != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBinLocation, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditBinLocation, strBinLocation);
			BaseTest.getLogger(getClass()).info("Bin location is edited");
		}
		if (strArea != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditArea, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditArea, strArea);
			BaseTest.getLogger(getClass()).info("Area is edited");
		} else {
			txt_EditArea.clear();
			BaseTest.getLogger(getClass()).info("Area is cleared");
		}
		if (strBinRow != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBinRow, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditBinRow, strBinRow);
			BaseTest.getLogger(getClass()).info("Bin row is edited");
		} else {
			txt_EditBinRow.clear();
			BaseTest.getLogger(getClass()).info("Bin row is cleared");
		}
		if (strBinStack != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBinStack, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditBinStack, strBinStack);
			BaseTest.getLogger(getClass()).info("Bin Stack is edited");
		} else {
			txt_EditBinStack.clear();
			BaseTest.getLogger(getClass()).info("Bin stack is cleared");
		}
		if (strBinLevel != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBinLevel, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditBinLevel, strBinLevel);
			BaseTest.getLogger(getClass()).info("Bin Level is edited");
		} else {
			txt_EditBinLevel.clear();
			BaseTest.getLogger(getClass()).info("Bin Level is cleared");
		}
		/*if (strDepartment != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditDepartment, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_EditDepartment, strDepartment);
			BaseTest.getLogger(getClass()).info("Department is edited");
		} else {
			txt_EditDepartment.clear();
			BaseTest.getLogger(getClass()).info("Department is cleared");
		}*/
		if (strVoucherNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditVoucherNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditVoucherNo, strVoucherNo);
			BaseTest.getLogger(getClass()).info("VoucherNo is edited");
		} else {
			txt_EditVoucherNo.clear();
			BaseTest.getLogger(getClass()).info("VoucherNo is cleared");
		}
		if (strBinType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBinType, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditBinType, strBinType);
			BaseTest.getLogger(getClass()).info("Bin type is edited");
		} else {
			txt_EditBinType.clear();
			BaseTest.getLogger(getClass()).info("Bin typr is cleared");
		}
		/*if (strDefault != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_EditDefault, 10);
			GenericMethods.fn_Check_CheckBox(chk_EditDefault, strDefault);
			BaseTest.getLogger(getClass()).info("Default is checked or Unchecked");

		}*/
		if (strActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_EditIsActive, 10);
			GenericMethods.fn_Check_CheckBox(chk_EditIsActive, strDefault);
			BaseTest.getLogger(getClass()).info("Active is checked or Unchecked");
		}

	}

	/*Checking  BinLocation is saved or not*/
	public boolean fn_BinLocation_Saved_Or_Not(String strBinlocation) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filters, 15);
		btn_Filters.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 15);
		btn_ShowAll.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 15);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strBinlocation);
		GenericMethods.fnwait(5);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strBinlocation.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Bin location is found");
				break;
			}
		}
		return ActualResult;

	}
	/*Click on edit button in grid*/
	public boolean fn_Edit_BinLocation(String strBinlocation) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filters, 10);
		btn_Filters.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 15);
		btn_ShowAll.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strBinlocation);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strBinlocation.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(15);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Bin location is found");
				break;
			}
		}
		return ActualResult;

	}
	/*Delete finctionality for binlocation*/
	public boolean fn_Delete_BinLocation(String strBinlocation) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filters, 10);
		btn_Filters.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 15);
		btn_ShowAll.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strBinlocation);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strBinlocation.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(15);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1Img']"))
						.click();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_btnConfirmImg']")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Bin location is found");
				break;
			}
		}
		return ActualResult;

	}


}
