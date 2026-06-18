package JBBackOffice.Retail;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_ShiftConfiguration extends WebDriverUtility {

	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnAddImg']")
	WebElement btn_ADD;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnDeleteImg']")
	WebElement btn_Delete;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_CustomSearch;
	@FindBy(xpath = "//input[@id='body_lookup_ShiftName_callbackFields_txt_TextField_I']")
	WebElement txt_Shift;
	@FindBy(xpath = "//input[@id='body_lookup_Branch_callbackFields_txt_TextField_I']")
	WebElement txt_Branch;
	@FindBy(xpath = "//img[@id='body_lookup_BranchUser_checkComboBox_B-1Img']")
	WebElement btn_DropDown;

	@FindBy(xpath = "//td[starts-with(@id,'body_lookup_BranchUser_checkComboBox_DDD_checkListBox')][2]")
	WebElement txt_Username;

	@FindBy(xpath = "//img[@id='body_btnSaveAndNewImg']")
	WebElement btn_SaveAndNew;
	@FindBy(xpath = "//img[@id='body_btnSaveAndCloseImg']")
	WebElement btn_SaveAndClose;
	@FindBy(xpath = "//img[@id='body_btnSaveImg']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@id='body_btnClose_CD']")
	WebElement btn_Close;
	@FindBy(css = "#body_lookup_ShiftName_callbackFields_txt_TextField_ETC")
	private WebElement shiftError;
	@FindBy(css = "#body_lookup_Branch_callbackFields_txt_TextField_ETC")
	private WebElement branchError;
	
	
	public BackOffice_Retail_ShiftConfiguration() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);

	}

	public void click_On_Delete_Button() {
		if (btn_Delete.isDisplayed() && btn_Delete.isEnabled()) {
			btn_Delete.click();
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
			GenericMethods.fnwait(3);
			DriverManager.getWebDriver().findElement(By.xpath("//textarea[@id='body_remarks_popupDeleteRemarks_txt_Remarks_I']")).sendKeys("Yes");
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_remarks_popupDeleteRemarks_TPCFCm1_btnSave_CD']")).click();
			GenericMethods.fnwait(7);
			//DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
			BaseTest.getLogger(getClass()).info("Delete button is working fine!! ");
		} else {
			BaseTest.getLogger(getClass()).info("Delete button is not working..");
		}

	}
	
	
	public void click_On_ADD_Button() {
		if (btn_ADD.isDisplayed() && btn_ADD.isEnabled()) {
			btn_ADD.click();
			BaseTest.getLogger(getClass()).info("Add button is working fine!! ");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not working..");
		}

	}

	public void click_On_Save_Button(String strSaveButton) {
		switch (strSaveButton) {
		case "Save":
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
			if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
				btn_Save.click();
				GenericMethods.fnwait(10);
				btn_Close.click();
				BaseTest.getLogger(getClass()).info("Save Button is working!!");
			} else {
				BaseTest.getLogger(getClass()).info("Save Button is not working..");
			}
			break;
		case "SaveAndNew":
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_SaveAndNew, 10);
			if (btn_SaveAndNew.isDisplayed() && btn_SaveAndNew.isEnabled()) {
				btn_SaveAndNew.click();
				GenericMethods.fnwait(10);
				btn_Close.click();
				BaseTest.getLogger(getClass()).info("Save And New Button is working!!");
			} else {
				BaseTest.getLogger(getClass()).info("Save Button is not working...");
			}

			break;

		case "SaveAndClose":
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_SaveAndClose, 10);
			if (btn_SaveAndClose.isDisplayed() && btn_SaveAndClose.isEnabled()) {
				btn_SaveAndClose.click();
				BaseTest.getLogger(getClass()).info("Save And Close Button is working!!");
			} else {
				BaseTest.getLogger(getClass()).info("Save And Close is not working...");
			}

			break;

		}

	}
	
	public void clickOnSaveBtn() {
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save Button is working!!");
		} else {
			BaseTest.getLogger(getClass()).info("Save Button is not working..");
		}
	}
	
	public void  clickOnCloseBtn() {
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
						
			btn_Close.click();
			BaseTest.getLogger(getClass()).info("close Button is working!!");
		} else {
			BaseTest.getLogger(getClass()).info("close Button is not working..");
		}
	}
	
	
	
	
	public void shiftErrorMessageValidation(String message) {
		String ShiftError;
		
		GenericMethods.fn_ConditionalWaitForElement("web", shiftError, 20);
		if(shiftError.isDisplayed()&& shiftError.isEnabled()) {
			ShiftError=shiftError.getText();
			Assert.assertEquals(ShiftError, message);
		}
		else {
			BaseTest.getLogger(getClass()).error("failed to fetch shift error text");
			throw new NoSuchElementException();
		}
		
		
		
	}

	
	public void branchErrorMessageValidation(String message) {
		String ShiftError;
		
		GenericMethods.fn_ConditionalWaitForElement("web", branchError, 20);
		if(branchError.isDisplayed()&& branchError.isEnabled()) {
			ShiftError=branchError.getText();
			Assert.assertEquals(ShiftError, message);
		}
		else {
			BaseTest.getLogger(getClass()).error("failed to fetch shift error text");
			throw new NoSuchElementException();
		}
		
		
		
	}

	

	public void create_And_Modifly_ShifConfiguration(String strShift, String strBranch, String strUserNameType,
			String strUseName) {
		if (strShift != " " || strShift != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Shift, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Shift, strShift);
		}
		if (strBranch != " " || strBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Branch, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Branch, strBranch);
		}
		switch (strUserNameType) {
		case "SingleUser":
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_DropDown, 10);
			if(strUserNameType!="" || strUserNameType!=null) {
			btn_DropDown.click();

			List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
					By.xpath("//td[starts-with(@id,'body_lookup_BranchUser_checkComboBox_DDD_checkListBox')][2]"));

			for (int i = 1; i < tableRows.size(); i++) {
				if (tableRows.get(i).getText().trim().equals(strUseName.trim())) {
					Actions Web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
					Web_Actions.build().perform();

					break;

				}
			}
		}
		}
	}

	public Boolean check_ShiftName_Record_Is_Created_Or_Not(String strShiftMasterName) {
		Boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strShiftMasterName);
		BaseTest.getLogger(getClass()).info("Entered Created Shift Master in CustomSearch Box");
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]//div"));
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strShiftMasterName.trim())) {
				Actions Web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				Web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Shift Master Record is Found in UI...");
				break;

			} else {
				BaseTest.getLogger(getClass()).info("Shift Master Record is not Found in UI...");
			}
		}
		return ActualResult;

	}
	public Boolean click_Existing_User_Record(String strShiftMasterName) {
		Boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strShiftMasterName);
		BaseTest.getLogger(getClass()).info("Entered Created Shift Master in CustomSearch Box");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]//div//div"));
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getAttribute("title"));
			// GenericMethods.fnwait(3);
			if (tableRows.get(i).getAttribute("title").trim().equalsIgnoreCase(strShiftMasterName.trim())) {
				/*Actions Web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				Web_Actions.build().perform();*/
				tableRows.get(i).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Shift Master Record is Found in UI...");
				break;

			} else {
				BaseTest.getLogger(getClass()).info("Shift Master Record is not Found in UI...");
			}
		}
		return ActualResult;

	}
	public Boolean check_ShiftName_With_UserDetails_Record_Is_Created_Or_Not(String strShiftMasterName,String Username) {
		Boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strShiftMasterName);
		BaseTest.getLogger(getClass()).info("Entered Created Shift Master in CustomSearch Box");
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[4]//div"));
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(Username.trim())) {
				Actions Web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				Web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Shift Master Record is Found in UI...");
				break;

			} else {
				BaseTest.getLogger(getClass()).info("Shift Master Record is not Found in UI...");
			}
		}
		return ActualResult;

	}
	public void search_User_Record(String strShiftMasterName) {
	
		GenericMethods.fn_ConditionalWaitForElement("web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strShiftMasterName);
		
	}
	public void check_SelectedUsers(String strBranch) {
		if (strBranch != " " || strBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Branch, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Branch, strBranch);
		}
	}
	public boolean check_MutipleCheckBox(String strUserNameType) {
		boolean actual=false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_DropDown, 10);
		if(strUserNameType!="" || strUserNameType!=null) {
		btn_DropDown.click();

		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//td[starts-with(@id,'body_lookup_BranchUser_checkComboBox_DDD_checkListBox')][2]"));

		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strUserNameType.trim())) {
				actual=true;
				break;

			}
		}
	}
		return actual;
	}
}
