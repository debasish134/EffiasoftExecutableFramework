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

public class BackOffice_Retail_ShiftMaster extends WebDriverUtility {

	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnAddImg']")
	WebElement btn_ADD;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnUpdateImg']")
	WebElement btn_Edit;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnDeleteImg']")
	WebElement btn_Delete;
	
	@FindBy(xpath="//td[@id='body_ParentGrid_appGrid_tccell0_1']")
	WebElement SelectRecord;

	// Adding
	@FindBy(xpath = "//input[@id='body_txt_ShiftName_I']")
	WebElement txt_ShiftName;
	@FindBy(xpath = "//input[@id='body_date_StartTime_I']")
	WebElement txt_StartTime;
	@FindBy(xpath = "//input[@id='body_date_EndTime_I']")
	WebElement txt_EndTime;
	// End Of Navigation Bar
	@FindBy(xpath = "//img[@id='body_btnSaveAndNewImg']")
	WebElement btn_SaveAndNew;
	@FindBy(xpath = "//img[@id='body_btnSaveImg']")
	WebElement btn_Save;
	@FindBy(xpath = "//img[@id='body_btnCloseImg']")
	WebElement btn_Close;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_CustomSearch;
	
	@FindBy(css = "#body_ParentGrid_appGrid_DXSelBtn0_D")
	private WebElement Checkbox;

	public BackOffice_Retail_ShiftMaster() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void click_On_ADD_Button() {
		if (btn_ADD.isDisplayed() && btn_ADD.isEnabled()) {
			btn_ADD.click();
			BaseTest.getLogger(getClass()).info("Add button is working fine!! ");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not working..");
		}

	}
	public void click_On_Delete_Button() {
		if (btn_Delete.isDisplayed() && btn_Delete.isEnabled()) {
			SelectRecord.click();
			btn_Delete.click();
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
			GenericMethods.fnwait(3);
			BaseTest.getLogger(getClass()).info("Delete button is working fine!! ");
		} else {
			BaseTest.getLogger(getClass()).info("Delete button is not working..");
		}

	}

	public void click_On_Edit_Button() {
		if (btn_Edit.isDisplayed() && btn_Edit.isEnabled()) {
			btn_Edit.click();
			BaseTest.getLogger(getClass()).info("Edit button is working fine!! ");
		} else {
			BaseTest.getLogger(getClass()).info("edit button is not working..");
		}

	}
	public void click_On_Save_Button(String strSaveButton) {
		switch (strSaveButton) {
		case "Save":
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
			if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
				btn_Save.click();
				BaseTest.getLogger(getClass()).info("Save Button is working!!");
			} else {
				BaseTest.getLogger(getClass()).info("Save Button is not working..");
			}
			break;
		case "SaveAndNew":
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_SaveAndNew, 10);
			if (btn_SaveAndNew.isDisplayed() && btn_SaveAndNew.isEnabled()) {
				btn_SaveAndNew.click();
				BaseTest.getLogger(getClass()).info("Save And New Button is working!!");
			} else {
				BaseTest.getLogger(getClass()).info("Save Button is not working...");
			}

			break;

		}
	}

	public void click_On_Close_Button() {
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			btn_Close.click();
			BaseTest.getLogger(getClass()).info("Close button is working fine!! ");
		} else {
			BaseTest.getLogger(getClass()).info("Close button is not working..");
		}

	}

	/*public void create_Shift_Master(String strShiftMaster, String strStartTime, String strEndTime) {
		if (strShiftMaster != "" && strShiftMaster != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ShiftName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ShiftName, strShiftMaster);
			BaseTest.getLogger(getClass()).info("Shift Master Name is Entered in UI!!");
		} else {
			BaseTest.getLogger(getClass()).info("Shift Master Name is not Entered in UI...");
		}

		if (strStartTime != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_StartTime, 10);
			GenericMethods.set_CurrencyFieldTextBoxValue(txt_StartTime, strStartTime);
			BaseTest.getLogger(getClass()).info("Start tine is Entered in UI !! ");
		} else {
			BaseTest.getLogger(getClass()).info("Start time is not Entered in UI...");
		}
		if (strEndTime != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EndTime, 10);
			GenericMethods.set_CurrencyFieldTextBoxValue(txt_EndTime, strEndTime);
			BaseTest.getLogger(getClass()).info("End time is Entered in UI !! ");
		} else {
			BaseTest.getLogger(getClass()).info("End tine is not Entered in UI.. ");
		}
	}*/
	
	
	public void create_Shift_Master(String shiftName, String startTime, String endTime) {
	    if (shiftName != null && !shiftName.isEmpty()) {
	        GenericMethods.fn_ConditionalWaitForElement("Web", txt_ShiftName, 10);
	        GenericMethods.fn_SetTextBoxValue(txt_ShiftName, shiftName);
	        BaseTest.getLogger(getClass()).info("Shift Master Name entered in UI.");
	    } else {
	        BaseTest.getLogger(getClass()).info("Shift Master Name not provided.");
	    }

	    if (startTime != null && !startTime.isEmpty()) {
	        GenericMethods.fn_ConditionalWaitForElement("Web", txt_StartTime, 10);
	        GenericMethods.set_CurrencyFieldTextBoxValue(txt_StartTime, startTime);
	        BaseTest.getLogger(getClass()).info("Start time entered in UI.");
	    } else {
	        BaseTest.getLogger(getClass()).info("Start time not provided.");
	    }

	    if (endTime != null && !endTime.isEmpty()) {
	        GenericMethods.fn_ConditionalWaitForElement("Web", txt_EndTime, 10);
	        GenericMethods.set_CurrencyFieldTextBoxValue(txt_EndTime, endTime);
	        BaseTest.getLogger(getClass()).info("End time entered in UI.");
	    } else {
	        BaseTest.getLogger(getClass()).info("End time not provided.");
	    }
	}

	
	public void createShiftMaster(String strShiftMaster, String strStartTime, String strEndTime)
	{
		if (strShiftMaster != "" && strShiftMaster != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ShiftName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ShiftName, strShiftMaster);
			BaseTest.getLogger(getClass()).info("Shift Master Name is Entered in UI!!");
		} else {
			BaseTest.getLogger(getClass()).info("Shift Master Name is not Entered in UI...");
		}
		
		if (strStartTime != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_StartTime, 10);
			//GenericMethods.set_CurrencyFieldTextBoxValue(txt_StartTime, strStartTime);
			GenericMethods.fn_NewSetTextBoxValue(txt_StartTime, strShiftMaster);
			BaseTest.getLogger(getClass()).info("Start tine is Entered in UI !! ");
		} else {
			BaseTest.getLogger(getClass()).info("Start time is not Entered in UI...");
		}
		if (strEndTime != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EndTime, 10);
			//GenericMethods.set_CurrencyFieldTextBoxValue(txt_EndTime, strEndTime);
			GenericMethods.fn_NewSetTextBoxValue(txt_EndTime, strShiftMaster);
			BaseTest.getLogger(getClass()).info("End time is Entered in UI !! ");
		} else {
			BaseTest.getLogger(getClass()).info("End tine is not Entered in UI.. ");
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
	
	public boolean editRecord(String strShiftMasterName) {
		String name = strShiftMasterName.trim();
		Boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("web", txt_CustomSearch, 20);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strShiftMasterName);
		BaseTest.getLogger(getClass()).info("Entered Created Shift Master in CustomSearch Box");
	//	GenericMethods.fn_ConditionalWaitForElement("web", Checkbox, 20);
		//Checkbox.click();
		//By locator = By.xpath("//div[@title='"+name+"']/ancestor::tr[@class='dxgvDataRow_MetropolisCustom dxgvLVR']//span[@id='body_ParentGrid_appGrid_DXSelBtn0_D']");
		By locator =By.xpath("//div[@title='"+name+"']");
		GenericMethods.fn_ConditionalWaitForElement("web", DriverManager.getWebDriver().findElement(locator), 20);
		// DriverManager.getWebDriver().findElement(locator).click();
		WebElement ele = DriverManager.getWebDriver().findElement(locator);
		Actions act=new Actions(DriverManager.getWebDriver());
		
		act.moveToElement(ele).click(ele).perform();
		ActualResult = true;
		return ActualResult;

	}
	
	
	
	
	
	

	public Boolean edit_Existing_ShiftName_Record(String strShiftMasterName) {
		Boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strShiftMasterName);
		BaseTest.getLogger(getClass()).info("Entered Created Shift Master in CustomSearch Box");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]//div//div"));
		////table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr[2]
		
//		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
//				By.xpath("table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr[2]"));////table
		//for (int i = 0; i < tableRows.size(); i++) {
			
			for (WebElement webElement : tableRows) {
				
			
			//System.out.println(tableRows.get(i).getAttribute("title"));
			// GenericMethods.fnwait(3);
			//if (tableRows.get(i).getAttribute("title").trim().equalsIgnoreCase(strShiftMasterName.trim())) {
				if(webElement.getAttribute("title").trim().equalsIgnoreCase(strShiftMasterName.trim())) {
				/*Actions Web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				Web_Actions.build().perform();*/
				GenericMethods.fnwait(4);
				//tableRows.get(i).click();
				webElement.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Shift Master Record is Found in UI...");
				break;

			} else {
				BaseTest.getLogger(getClass()).info("Shift Master Record is not Found in UI...");
			}
		}
		return ActualResult;

	}

}
