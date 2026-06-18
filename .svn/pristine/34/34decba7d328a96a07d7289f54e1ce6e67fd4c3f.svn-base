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

public class BackOffice_Retail_PaymentTerms extends WebDriverUtility {
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnAddImg']")
	WebElement btn_Add;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnUpdateImg']")
	WebElement btn_Edit;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnDeleteImg']")
	WebElement btn_Delete;
	// pop
	@FindBy(xpath = "//input[@id='body_txt_PaymentTerms_I']")
	WebElement txt_PaymentTerms;
	@FindBy(xpath = "//input[@id='body_txt_NoOfDays_I']")
	WebElement txt_Days;
	@FindBy(xpath = "//input[@id='body_lookup_PTermDiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement txt_DiscountName;
	@FindBy(xpath="//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_CustomSearch;

	// Navigation Bar
	@FindBy(xpath = "//img[@id='body_btnSaveImg']")
	WebElement btn_Save;
	@FindBy(xpath="//img[@id='body_btnCloseImg']")
	WebElement btn_Close;

	public BackOffice_Retail_PaymentTerms() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	
	public void click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		btn_Add.click();
	}
	public void click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		btn_Save.click();
	}
	public void click_On_Close_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Close, 10);
		btn_Close.click();
	}
	public void create_PaymentTerms(String strPaymentTerms, String strDays, String strDiscountName) {
		if(strPaymentTerms!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PaymentTerms, 10);
			GenericMethods.fn_SetTextBoxValue(txt_PaymentTerms, strPaymentTerms);
			
		}
		if(strDays!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Days, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Days, strDays);
			
		}
		if(strDiscountName!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 10);
			GenericMethods.select_Drop_Down_Value(txt_DiscountName, strDiscountName);
			
		}

	}
	
	public boolean check_PaymentTerms(String strPaymentTerms) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strPaymentTerms);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		for (int i = 0; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().contains(strPaymentTerms.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("element is found");
				break;

			}
		}
		return ActualResult;

	}

}
