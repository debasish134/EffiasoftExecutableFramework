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
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_CustomerDiscounts extends WebDriverUtility {
	String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// header part
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_ctl00_btnAddImg']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_CustomSearch;

	// Add pop up
	@FindBy(xpath = "//input[@id='body_lookup_Customer_callbackFields_txt_TextField_I']")
	WebElement ddl_Customer;
	@FindBy(xpath = "//input[@id='txt_ProductCode_I']")
	WebElement ddl_ProductCode;
	@FindBy(xpath = "//input[@id='body_lookup_DiscountName_callbackFields_txt_TextField_I']")
	WebElement ddl_DiscountName;
	
	
	@FindBy(xpath = "//input[@id='body_lookup_Scheme_callbackFields_txt_TextField_I']")
	WebElement ddl_Scheme;

	// Edit
	@FindBy(xpath = "//input[@id='body_lookup_Customer_callbackFields_txt_TextField_I']")
	WebElement txt_EditCustomer;

	@FindBy(xpath = "//input[@id='body_lookup_DiscountName_callbackFields_txt_TextField_I']")
	WebElement ddl_EditDiscountName;
	@FindBy(xpath = "//input[@id='body_lookup_Scheme_callbackFields_txt_TextField_I']")
	WebElement ddl_EditScheme;

	// Navigation bar
	@FindBy(css  = "#body_btnSaveAndCloseImg")
	WebElement btn_Save;

	public BackOffice_Retail_CustomerDiscounts() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	/* click on add button */
	public void click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
		}
	}

	/* click on save button */
	public void click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
		}
	}

	public String try_To_Edit_Customer() {
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		String value = txt_EditCustomer.getAttribute("value");
		//String value = txt_EditCustomer.getText();
		return value;

	}

	/* creation for customer discount */
	public void create_Customer_Discount(String strCustomer, String strProductCode, String strDiscountName,
			String strScheme) {
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		if (strCustomer != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Customer, 10);
			GenericMethods.select_Drop_Down_Value(ddl_Customer, strCustomer);

		}
		if (strProductCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_ProductCode, 10);
			GenericMethods.select_Drop_Down_Value(ddl_ProductCode, strProductCode);
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_DiscountName, 10);
			GenericMethods.select_Drop_Down_Value(ddl_DiscountName, strDiscountName);
		}
		if (strScheme != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Scheme, 10);
			GenericMethods.select_Drop_Down_Value(ddl_Scheme, strScheme);
		}
		

	}

	/* modification of customer discount */
	public void edit_Customer_Discount(String strDiscountName, String strScheme) {
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");

		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_EditDiscountName, 10);
			GenericMethods.select_Drop_Down_Value(ddl_EditDiscountName, strDiscountName);
		}
		if (strScheme != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_EditScheme, 10);
			GenericMethods.select_Drop_Down_Value(ddl_EditScheme, strScheme);
		} else {
			ddl_EditScheme.clear();
		}
		//DriverManager.getWebDriver().switchTo().defaultContent();
	}

	/* checking customer discount is saved or not */
	public boolean check_Customer_Discount(String CustomerDiscount) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		clearCustom(txt_CustomSearch, "txt_CustomSearch", timeout, DriverManager.getWebDriver());
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, CustomerDiscount);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 0; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(CustomerDiscount.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("strAdjust mentTypes is found");
				break;

			}
		}
		return ActualResult;

	}

	/* clicking on customer discount edit button in grid */
	public boolean edit_Customer_Discount(String CustomerDiscount) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, CustomerDiscount);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 0; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().contains(CustomerDiscount.trim())) {
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("strAdjust mentTypes is found");
				break;

			}
		}
		return ActualResult;

	}
	
	public boolean newedit_Customer_Discount(String CustomerDiscount) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, CustomerDiscount);
		DriverManager.getWebDriver()
		.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_ctl00_btnEditImg']"))
		.click();
ActualResult = true;
//		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
//				By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_ctl00_btnEditImg']"));
//		for (int i = 0; i < tableRows.size(); i++) {
//			if (tableRows.get(i).getText().trim().contains(CustomerDiscount.trim())) {
//				GenericMethods.fnwait(5);
//				DriverManager.getWebDriver()
//						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img']"))
//						.click();
//				ActualResult = true;
//				BaseTest.getLogger(getClass()).info("strAdjust mentTypes is found");
//				break;
//
//			}
//		}
		return ActualResult;
	}

	/* deleting record in customer discount */
	public boolean delete_Customer_Discount(String CustomerDiscount) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, CustomerDiscount);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 0; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().contains(CustomerDiscount.trim())) {
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img']"))
						.click();
				GenericMethods.fnwait(3);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_btnConfirmImg']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("strAdjust mentTypes is found");
				break;

			}
		}
		return ActualResult;

	}

}
