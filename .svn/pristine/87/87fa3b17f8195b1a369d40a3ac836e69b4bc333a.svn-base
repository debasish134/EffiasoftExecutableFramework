package JBBackOffice.Retail;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_VariantMaster extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_splitter_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_CustomSearch;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_MenuSettings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_menuExport;

	// Adding Option Name
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_efnew_OptionName_I']")
	WebElement txt_OptionName;
	@FindBy(name = "ctl00$body$parentCallbackPanel$splitter$ParentGrid$appGrid$DXPEForm$ef0$TC$OptionName")
	//@FindBy(css = "ctl00$body$parentCallbackPanel$splitter$ParentGrid$appGrid$DXPEForm$ef0$TC$OptionName")
	WebElement edit_OptionName;

	// Saving Option Name Details
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btn_Close;

	// Adding Option values
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnAdd_CD']")
	//div[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnAdd_CD']
	WebElement btn_OptionValueAdd;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBoxOptionValue;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_OptionValueRefresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuSettings_DXI0_T']")
	WebElement btn_OptionValueSettings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_menuExport_DXI0_T']")
	WebElement btn_OptionValuemenuExport;

	// Saving Option Name And Value
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXPEForm_efnew_OptionID_callbackFields_txt_TextField_I']")
	WebElement txt_OptionNameValue;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXPEForm_efnew_OptionValue_I']")
	WebElement txt_OptionValue;
	
	//@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_tccell0_6")
	@FindBy(xpath = "//img[@alt='Edit']")
	private WebElement EditIcon;
	
	@FindBy(xpath = "//tr[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXPEForm_DXEditingErrorItem']/td")
	private WebElement ErrorMsg;
	
	@FindBy(xpath = "//tr[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem']/td")
	private WebElement OptionalErrorMsg;
	
	@FindBy(xpath = "//img[@src='https://jagannath1.justbilling.co/Images/MsgIcons/error.png']//parent::div//following-sibling::div//span")
	private WebElement DeleteErrorMsg;
	
	public String  getDeleteErrorMessage() {
		GenericMethods.fn_ConditionalWaitForElement("web", DeleteErrorMsg, 20);
		GenericMethods.fn_WebElement_Highlight("web", DeleteErrorMsg);
		return DeleteErrorMsg.getText();
	}
	
	public String  getOptionaNameErrorMessage() {
		GenericMethods.fn_ConditionalWaitForElement("web", OptionalErrorMsg, 20);
		GenericMethods.fn_WebElement_Highlight("web", OptionalErrorMsg);
		return OptionalErrorMsg.getText();
	}
	
	public String  getErrorMessage() {
		GenericMethods.fn_ConditionalWaitForElement("web", ErrorMsg, 20);
		GenericMethods.fn_WebElement_Highlight("web", ErrorMsg);
		return ErrorMsg.getText();
	}
	
	
	public BackOffice_Retail_VariantMaster() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	/*
	 * Option Name Add and Edit and Test Case Functionality in Variant Master
	 * Screen
	 */

	public void fn_Click_On_OptionName_Add_Button() {
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
			btn_Add.click();
			//fnWriteSteps("Pass", "Add button is working");
		} else {
			//fnWriteSteps("Fail", "Add button is not working");
		}
	}

	public void fn_Click_On_SaveButton() {
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
			btn_Save.click();
			//fnWriteSteps("Pass", "Save button is working");
		} else {
			//fnWriteSteps("Fail", "Save button is not working");
		}
	}

	public void fn_Click_On_CloseButton() {
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 10);
			btn_Close.click();
			//fnWriteSteps("Pass", "Close button is working");
		} else {
			//fnWriteSteps("Fail", "Close button is not wsorking");
		}
	}

	public boolean fn_Check_Record_Is_Saved_Or_Not(String strOptionName) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strOptionName);
		GenericMethods.fnwait(10);
		System.out.println("Finding the web element for table");
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(By.xpath(
				"//table[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strOptionName).trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRow.get(i));
				web_Actions.build().perform();
				ActualResult = true;
			
					break;
			} 
		}
		return ActualResult;
	}

	public boolean fn_Click_On_Edit_Record(String strOptionName) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strOptionName);
		GenericMethods.fnwait(10);
		System.out.println("Finding the web element for table");
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(By.xpath(
				"//table[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		for (int i = 2; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strOptionName).trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRow.get(i)).pause(Duration.ofSeconds(20)).doubleClick(tableRow.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				
					break;
			} 
		}
		return ActualResult;
	}

	
	
	public boolean fn_Click_On_NewEdit_Record(String strOptionName) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strOptionName);
		GenericMethods.fnwait(10);
		System.out.println("Finding the web element for table");
		GenericMethods.fn_ConditionalWaitForElement("web", EditIcon, 20);
		GenericMethods.fn_WebElement_Highlight("web", EditIcon);
		EditIcon.click();
		ActualResult = true;
		return ActualResult;
	
	}
	
	public boolean fn_Click_On_Delete_Record_OptionName(String strOptionName) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strOptionName);
		GenericMethods.fnwait(10);
		System.out.println("Finding the web element for table");
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(By.xpath(
				"//table[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().contains((strOptionName).trim())) {
				System.out.println(i);
				DriverManager.getWebDriver().findElement(By
						.xpath("//table[@id='body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXMainTable']//tbody//tr["
								+ (i + 1) + "]//td[2]//a[2]"))
						.click();
				GenericMethods.fnwait(6);
				DriverManager.getWebDriver()
						.findElement(By
								.xpath("//img[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnConfirmImg']"))
						.click();
				System.out.println("True value from table");
				ActualResult = true;
					break;
			} 
		}
		return ActualResult;
	}

	public boolean fn_Click_On_Delete_Record_OptionValue(String strOptionValue) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBoxOptionValue, strOptionValue);
		GenericMethods.fnwait(10);
		System.out.println("Finding the web element for table");
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(By.xpath(
				"//table[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strOptionValue).trim())) {
				System.out.println(tableRow.get(i));
				DriverManager.getWebDriver().findElement(By
						.xpath("//table[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXMainTable']//tbody//tr["
								+ (i + 1) + "]//td[2]//a"))
						.click();
				DriverManager.getWebDriver()
						.findElement(By
								.xpath("//div[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnConfirm_CD']"))
						.click();
				ActualResult = true;
				
					break;
			} 
		}
		return ActualResult;
	}

	public void fn_Check_Element_Enable_And_Displayed() {
		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			//fnWriteSteps("Pass", "Add Button is enabled and displayed ");
		} else {
			//fnWriteSteps("Fail", "Add Button is not enabled or displayed");
		}
		if (txt_CustomSearch.isEnabled() && txt_CustomSearch.isDisplayed()) {
			//fnWriteSteps("Pass", "Custom Search is enabled and displayed ");
		} else {
			//fnWriteSteps("Fail", "Custom Search is not enabled or displayed");
		}
		if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh is enabled and displayed ");
		} else {
			//fnWriteSteps("Fail", "Refresh is not enabled or displayed");
		}
		if (btn_MenuSettings.isEnabled() && btn_MenuSettings.isDisplayed()) {
			//fnWriteSteps("Pass", "Menu Settings  enabled and displayed ");
		} else {
			//fnWriteSteps("Fail", "Menu Settings is not enabled or displayed");
		}
		if (btn_menuExport.isEnabled() && btn_menuExport.isDisplayed()) {
			//fnWriteSteps("Pass", "Menu Export is enabled and displayed ");
		} else {
			//fnWriteSteps("Fail", "Menu Export is not enabled or displayed");
		}
	}

	public boolean fn_Mandatory_Validation_OptionName(String strOptionName) {
		boolean Webelement = false;
		if (strOptionName != null) {
			System.out.println("Option name is displyed and enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_OptionName, strOptionName);
			//fnWriteSteps("Pass", "Option name displyed or enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Unit code is not displyed and enabled");
			//fnWriteSteps("Fail", "Option name not displyed or enabled");
		}
		return Webelement;
	}

	public void fn_Create_Record_With_OptionName(String strOptionName) {
		GenericMethods.fnwait(5);
		if (strOptionName != null) {
			System.out.println("Option Name is displyed and enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_OptionName, strOptionName);
			//fnWriteSteps("Pass", "Option Name is displyed or Enabled");
		}

	}

	public void fn_Edit_Record_With_OptionName(String strOptionName) {
		if (strOptionName != null) {
			System.out.println("Option Name is displyed or Enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(edit_OptionName, strOptionName);
			//fnWriteSteps("Pass", "Option Name is displyed and enabled");
		} else {
			System.out.println("Option Name not is displyed or enabled");
		}
	}

	/* Option Name and Value Screen Add And Edit And Delete Functionality */
	public boolean fn_Option_Value_Record_Is_Saved_Or_Not(String strOptionName) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBoxOptionValue, strOptionName);
		GenericMethods.fnwait(10);
		System.out.println("Finding the web element for table");
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(By.xpath(
				"//table[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strOptionName).trim())) {
				ActualResult = true;
			
					break;
			} 
		}
		return ActualResult;
	}

//	public void fn_Click_On_Button_For_OptionValue() {
//		BaseTest.getLogger(getClass()).info("-------------Log_Click_On_Button_For_OptionValue-------------");
//		if (btn_OptionValueAdd.isDisplayed() && btn_OptionValueAdd.isEnabled()) {
//			GenericMethods.fn_ConditionalWaitForElement("Web", btn_OptionValueAdd, 20);
//			((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView(true);", btn_OptionValueAdd);
//			btn_OptionValueAdd.click();
//			//fnWriteSteps("Pass", "Option value add button is working");
//		} else {
//			//fnWriteSteps("Fail", "Option value add button is not working");
//		}
//	}
	
	public void fn_Click_On_Button_For_OptionValue() {
	    BaseTest.getLogger(getClass()).info("-------------Log_Click_On_Button_For_OptionValue-------------");

	    // Use locator so we can re-fetch element when DOM refreshes
	    By btnLocator = By.xpath("//img[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_btnAddImg']");

	    for (int attempt = 1; attempt <= 3; attempt++) {
	        try {
	            WebDriver driver = DriverManager.getWebDriver();
	            
	            // Re-locate the element every attempt to avoid stale reference
	            WebElement btn_OptionValueAdd = driver.findElement(btnLocator);

	            // Use your existing custom wait method
	            GenericMethods.fn_ConditionalWaitForElement("Web", btn_OptionValueAdd, 20);

	            // Scroll into view to prevent interception
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn_OptionValueAdd);

	            // Click the button
	            btn_OptionValueAdd.click();

	            BaseTest.getLogger(getClass()).info("Option value add button clicked successfully on attempt: " + attempt);
	            break; // ✅ success — exit retry loop

	        } catch (StaleElementReferenceException e) {
	            BaseTest.getLogger(getClass()).warn("StaleElementReferenceException on attempt " + attempt + ", retrying...");
	        } catch (ElementClickInterceptedException e) {
	            BaseTest.getLogger(getClass()).warn("ElementClickInterceptedException on attempt " + attempt + ", retrying...");
	            try {
	                Thread.sleep(500); // wait briefly before retry
	            } catch (InterruptedException ex) {
	                Thread.currentThread().interrupt();
	            }
	        } catch (Exception e) {
	            BaseTest.getLogger(getClass()).error("Failed to click Option Value Add button. Exception: " + e.getMessage());
	        }
	    }
	}


	public void fn_Check_Element_Enable_And_Displayed_For_OptionValue() {
		BaseTest.getLogger(getClass()).info("-------------Log_Check_Element_Enable_And_Displayed_For_OptionValue-------------");
		if (btn_OptionValueAdd.isEnabled() && btn_OptionValueAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Option Value Add Button is enabled and displayed ");
		} else {
			//fnWriteSteps("Fail", "Option Value Add Button is not enabled/displayed");
		}
		if (txt_SearchBoxOptionValue.isEnabled() && txt_SearchBoxOptionValue.isDisplayed()) {
			//fnWriteSteps("Pass", "SearchBox option Value is enabled and displayed ");
		} else {
			//fnWriteSteps("Pass", "SearchBox option Value is not enabled or displayed ");
		}
		if (btn_OptionValueRefresh.isEnabled() && btn_OptionValueRefresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Option value refresh button is enabled and displayed");
		} else {
			//fnWriteSteps("Fail", "Option value refresh button is not enabled or not displayed");
		}
		if (btn_OptionValuemenuExport.isEnabled() && btn_OptionValuemenuExport.isEnabled()) {
			//fnWriteSteps("Pass", "Option value menu export button is enabled and displayed");
		} else {
			//fnWriteSteps("Fail", "Option value menu export button is not enabled or displayed");
		}

	}

	public boolean fn_Mandatory_Validation_Option_Value(String strOptionName, String StrOptionValue) {
		boolean Webelement = false;
		if (strOptionName != null) {
			System.out.println("Option name is displyed and enabled");
			BaseTest.getLogger(getClass()).info("Option name is displyed and enabled");
			GenericMethods.fnwait(3);
			//GenericMethods.fn_SetDropdownBoxValue(txt_OptionNameValue, strOptionName);
			GenericMethods.fn_NewSetDropdownBoxValue(txt_OptionNameValue, strOptionName);
			//fnWriteSteps("Pass", "Option name displyed or enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Option name is not displyed and enabled");
			//fnWriteSteps("Fail", "Option name not displyed or enabled");
			BaseTest.getLogger(getClass()).info("--Option name is not displyed and enabled--");
		}
		if (StrOptionValue != null) {
			System.out.println("Option name is displyed and enabled");
			BaseTest.getLogger(getClass()).info("Option name is displyed and enabled");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_OptionValue, StrOptionValue);
			//fnWriteSteps("Pass", "Option value displyed or enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Option value is not displyed and enabled");
			//fnWriteSteps("Fail", "Option value not displyed or enabled");
			BaseTest.getLogger(getClass()).info("--Option value is not displyed and enabled--");
		}
		return Webelement;
	}

	public void fn_Create_Record_With_OptionNameAnd_OptionValue(String strOptionName, String StrOptionValue) {

		if (strOptionName != null) {
			BaseTest.getLogger(getClass()).info("Enetering the Option Name");
			GenericMethods.fnwait(3);
			//GenericMethods.fn_SetDropdownBoxValue(txt_OptionNameValue, strOptionName);
			GenericMethods.fn_NewSetDropdownBoxValue(txt_OptionNameValue, StrOptionValue);
			BaseTest.getLogger(getClass()).info("Entered the Option Name");
		}
		if (StrOptionValue != null) {
			BaseTest.getLogger(getClass()).info("Entering the option value");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_OptionValue, StrOptionValue);
			BaseTest.getLogger(getClass()).info("Entered the option value");
		}
	}
	
	public void Create_Record_With_OptionNameAnd_OptionValue(String StrOptionValue) {

		if (StrOptionValue != null) {
			BaseTest.getLogger(getClass()).info("Entering the option value");
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_OptionValue, StrOptionValue);
			BaseTest.getLogger(getClass()).info("Entered the option value");
		}
	}
	public boolean fn_Click_On_Edit_Record_OptionValueName(String strOptionValue) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBoxOptionValue, strOptionValue);
		GenericMethods.fnwait(10);
		System.out.println("Finding the web element for table");
		List<WebElement> tableRow = DriverManager.getWebDriver().findElements(By.xpath(
				"//table[@id='body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals((strOptionValue).trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).doubleClick(tableRow.get(i));
				web_Actions.build().perform();
				ActualResult = true;
					break;
			}
		}
		return ActualResult;
	}

}
