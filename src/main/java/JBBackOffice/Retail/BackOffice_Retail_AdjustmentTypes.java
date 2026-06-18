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

public class BackOffice_Retail_AdjustmentTypes extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	// Saving Adjustment
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_AdjustmentType_I']")
	WebElement txt_AdjustmentType;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_StockInOut_callbackFields_txt_TextField_I']")
	WebElement txt_StockInOut;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_AdjustmentTypeCode_I']")
	WebElement txt_AdjustmentTypeCode;
	// Navigation Bar
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;

	public BackOffice_Retail_AdjustmentTypes() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	/* button click event For save*/
	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save Button is working");
		} else {
			BaseTest.getLogger(getClass()).info("Save Button is not Working ");
		}
	}
	/* button click event For Add*/
	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add Button is working");
		} else {
			BaseTest.getLogger(getClass()).info("Add Button is not Working ");
		}
	}
	/* checking record is saved or not */
	public boolean fn_AdjustmentTypes_Saved_Or_Not(String strAdjustmentTypes) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strAdjustmentTypes);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strAdjustmentTypes.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("strAdjust mentTypes is found");
				break;

			}
		}
		return ActualResult;

	}
	/* deleting record in grid */
	public boolean fn_Delete_AdjustmentTypes(String strAdjustmentTypes) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strAdjustmentTypes);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strAdjustmentTypes.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@title='Delete']")).click();
				GenericMethods.fnwait(3);
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_parentCallbackPanel_ParentGrid_btnConfirm_CD']")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("strAdjust mentTypes is found");
				break;

			}
		}
		return ActualResult;

	}
	/* creating values in adjustment screen*/
	public void fn_Send_Values_AdjustmentTypes(String strAdjustmentType, String strStockInOut,
			String strAdjustmentTypeCode) {
		if (strAdjustmentType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_AdjustmentType, 10);
			GenericMethods.fn_SetTextBoxValue(txt_AdjustmentType, strAdjustmentType);
			BaseTest.getLogger(getClass()).info("Adjustment Type is entered");
		}
		if (strStockInOut != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_StockInOut, 15);
			GenericMethods.fn_SetDropdownBoxValue(txt_StockInOut, strStockInOut);
			BaseTest.getLogger(getClass()).info("StockInOut is entered");

		}
		if (strAdjustmentTypeCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_AdjustmentTypeCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_AdjustmentTypeCode, strAdjustmentTypeCode);
			BaseTest.getLogger(getClass()).info("strAdjustment Type Code is entered");
		} else {
			txt_AdjustmentTypeCode.clear();
			BaseTest.getLogger(getClass()).info("strAdjustment Type Code is cleared");
		}
	}
}
