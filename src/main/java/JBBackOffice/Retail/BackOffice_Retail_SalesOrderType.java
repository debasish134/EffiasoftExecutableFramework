package JBBackOffice.Retail;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_SalesOrderType extends WebDriverUtility {
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnEditImg']")
	WebElement btn_Edit;
	@FindBy(xpath = "//input[@id='gs_SalesOrderType']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//img[@id='body_ParentGrid_btnRefreshImg']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//img[@id='body_ParentGrid_menuFilters_DXI0_Img']")
	WebElement btn_MenuFilters;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_Img']")
	WebElement btn_MenuSettings;
	@FindBy(xpath = "//img[@id='body_ParentGrid_menuExport_DXI0_Img']")
	WebElement btn_MenuExport;
	@FindBy(xpath = "//span[@id='body_chk_Active']")
	WebElement btn_CheckDisbled;
	// Edit
	@FindBy(xpath = "//input[@id='body_txt_SalesOrderTypeCode_I']")
	WebElement txt_SalesOrderTypeCode;
	@FindBy(xpath = "//input[@id='body_txt_SalesOrderType_I']")
	WebElement txt_SalesOrderType;
	@FindBy(xpath = "//input[@id='body_lookup_PackagingChargeCode_callbackFields_txt_TextField_I']")
	WebElement ddl_PackagingProduct;
	@FindBy(xpath = "//input[@id='body_lookup_DiscountName1_callbackFields_txt_TextField_I']")
	WebElement ddl_DiscountName1;
	@FindBy(xpath = "//input[@id='body_lookup_DeliveryChargeCode_callbackFields_txt_TextField_I']")
	WebElement ddl_DeliveryProduct;
	@FindBy(xpath = "//input[@id='body_lookup_TaxGroupID_callbackFields_txt_TextField_I']")
	WebElement ddl_TaxGroupName;
	@FindBy(xpath = "//input[@id='body_txt_NoOfInvoicePrint_I']")
	WebElement txt_NoofInvoicePrint;
	@FindBy(xpath = "//input[@id='body_lookup_RoundingMethodID_callbackFields_txt_TextField_I']")
	WebElement ddl_RoundingMethod;
	@FindBy(xpath = "//textarea[@id='body_txt_Description_I']")
	WebElement txt_Description;
	@FindBy(xpath = "//span[@id='body_chk_Active_S_D']")
	WebElement chk_Active;
	@FindBy(xpath = "//span[@id='body_chk_Default_S_D']")
	WebElement chk_Default;
	@FindBy(xpath = "//span[text()='Show All']")
	WebElement btn_ShowAll;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnEditImg']")
	WebElement btn_EditButton;
	@FindBy(xpath = "//img[@id='body_btnSaveImg']")
	WebElement btn_Save;

	public BackOffice_Retail_SalesOrderType() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save Button is clicked");

		} else {
			BaseTest.getLogger(getClass()).info("Save Button is not clicked ");
		}

	}

	public boolean fn_Edit_SalesOrderType(String strSalesOrderTypeCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilters, 10);
		btn_MenuFilters.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
		btn_ShowAll.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_EnterTextBoxValue(txt_SearchBox, strSalesOrderTypeCode);
		GenericMethods.fnwait(5);

		WebElement row = DriverManager.getWebDriver().findElement(By.xpath(
			    "//table[@id='grid_VU_SAL_SalesOrderTypes']//tr[td[contains(normalize-space(),'" + strSalesOrderTypeCode + "')]]"));
			((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", row);
			row.click();


//		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
//				By.xpath("//table[@id='grid_VU_SAL_SalesOrderTypes']//tr[@role='row']/td[1]"));
//		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
//		for (int i = 1; i < tableRows.size(); i++) {
//			if (tableRows.get(i).getText().trim().equals(strSalesOrderTypeCode.trim())) {
		//new Actions(DriverManager.getWebDriver()).moveToElement(name).click().perform();

		GenericMethods.fn_ConditionalWaitForElement("Web", btn_EditButton, 10);
		btn_EditButton.click();
		ActualResult = true;
		BaseTest.getLogger(getClass()).info("Loyalty Type is found");
		return ActualResult;

	}

//	public boolean fn_SalesOrderType_Saved_Or_Not(String strSalesOrderTypeCode) {
//		GenericMethods.fnwait(10);
//		boolean ActualResult = false;
//		GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilters, 10);
//		btn_MenuFilters.click();
//		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
//		btn_ShowAll.click();
//		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
//		GenericMethods.fn_EnterTextBoxValue(txt_SearchBox, strSalesOrderTypeCode);
//		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
//				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
//		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
//		for (int i = 1; i < tableRows.size(); i++) {
//			if (tableRows.get(i).getText().trim().equals(strSalesOrderTypeCode.trim())) {
//				ActualResult = true;
//				BaseTest.getLogger(getClass()).info("Sale OrderType is found");
//
//				break;
//
//			}
//		}
//		return ActualResult;
//
//	}
	
	public boolean fn_SalesOrderType_Saved_Or_Not(String strSalesOrderTypeCode) {
	    boolean ActualResult = false;

	    GenericMethods.fnwait(3);

	    // Open filter menu and show all records
	    GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilters, 10);
	    btn_MenuFilters.click();
	    GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
	    btn_ShowAll.click();

	    // Enter the search code
	    GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
	    GenericMethods.fn_EnterTextBoxValue(txt_SearchBox, strSalesOrderTypeCode);
	    GenericMethods.fnwait(3);
	    
		WebElement row = DriverManager.getWebDriver().findElement(By.xpath(
			    "//table[@id='grid_VU_SAL_SalesOrderTypes']//tr[td[contains(normalize-space(),'" + strSalesOrderTypeCode + "')]]"));
			((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", row);
			row.click();



	        if (row.isDisplayed()) {
	            BaseTest.getLogger(getClass()).info("✅ SalesOrderType '" + strSalesOrderTypeCode + "' found in table");
	            ActualResult = true;
	        }
	    

	    if (!ActualResult) {
	        BaseTest.getLogger(getClass()).warn("❌ SalesOrderType '" + strSalesOrderTypeCode + "' not found");
	    }

	    return ActualResult;
	}



	/*
	 * public boolean Check_Element_Enable_Displayed() { boolean actual = false; if
	 * (btn_Edit.isEnabled() && btn_Edit.isDisplayed()) {
	 * BaseTest.getLogger(getClass()).info("Edit button is displayed and Enabled");
	 * if (txt_SearchBox.isEnabled() && txt_SearchBox.isDisplayed()) {
	 * BaseTest.getLogger(getClass()).info("Search Box is displayed and Enabled");
	 * if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
	 * BaseTest.getLogger(getClass()).info("Refresh is displayed and Enabled"); if
	 * (btn_MenuFilters.isDisplayed() && btn_MenuFilters.isEnabled()) {
	 * BaseTest.getLogger(getClass()).info("Menu Filters is displayed and Enabled");
	 * if (btn_MenuSettings.isDisplayed() && btn_MenuSettings.isEnabled()) {
	 * BaseTest.getLogger(getClass()).info("Menu Settings is displayed and Enabled"
	 * ); if (btn_MenuExport.isDisplayed() && btn_MenuExport.isEnabled()) {
	 * BaseTest.getLogger(getClass()).info("Menu Export is displayed and Enabled");
	 * actual = true; } else { BaseTest.getLogger(getClass()).
	 * info("Menu Export is not displayed and Enabled"); } } else {
	 * BaseTest.getLogger(getClass()).
	 * info("Menu Settings is not displayed and Enabled"); } } else {
	 * BaseTest.getLogger(getClass()).
	 * info("Menu Filters is not displayed and Enabled"); } } else {
	 * BaseTest.getLogger(getClass()).info("Refresh is not displayed and Enabled");
	 * } } /else {
	 * BaseTest.getLogger(getClass()).info("Search Box is not displayed and Enabled"
	 * ); }
	 * 
	 * } else { BaseTest.getLogger(getClass()).
	 * info("Edit button is not displayed and Enabled"); } return actual;
	 * 
	 * }
	 */

	public boolean Check_Element_Enable_Displayed() {
		boolean actual = false;
		try {
			if (btn_Edit.isDisplayed() && btn_Edit.isEnabled()) {
				BaseTest.getLogger(getClass()).info("Edit button is displayed and Enabled");

				if (btn_Refresh.isDisplayed() && btn_Refresh.isEnabled()) {
					BaseTest.getLogger(getClass()).info("Refresh button is displayed and Enabled");

					if (btn_MenuFilters.isDisplayed() && btn_MenuFilters.isEnabled()) {
						BaseTest.getLogger(getClass()).info("Menu Filters is displayed and Enabled");

						if (btn_MenuExport.isDisplayed() && btn_MenuExport.isEnabled()) {
							BaseTest.getLogger(getClass()).info("Menu Export is displayed and Enabled");
							actual = true;
						} else {
							BaseTest.getLogger(getClass()).info("Menu Export is not displayed or not Enabled");
						}
					} else {
						BaseTest.getLogger(getClass()).info("Menu Filters is not displayed or not Enabled");
					}
				} else {
					BaseTest.getLogger(getClass()).info("Refresh button is not displayed or not Enabled");
				}
			} else {
				BaseTest.getLogger(getClass()).info("Edit button is not displayed or not Enabled");
			}
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).error("Exception while checking element status: " + e.getMessage());
		}
		return actual;
	}

	public void fn_Send_Values_SalesOrderType(String strSalesOrderType, String strPackagingProduct,
			String strDiscountName1, String strDeliveryProduct, String strTaxGroupName, String strNoofInvoicePrint,
			String strDescription, String strRoundingMethod, String strDefault) {
		if (strSalesOrderType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_SalesOrderType, 10);
			GenericMethods.fn_SetTextBoxValue(txt_SalesOrderType, strSalesOrderType);
			BaseTest.getLogger(getClass()).info("Sales Order Type is Entered or modified");
		}
		if (strPackagingProduct != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_PackagingProduct, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_PackagingProduct, strPackagingProduct);
			BaseTest.getLogger(getClass()).info("Packaging Product is Entered or modified");
		} else {
			ddl_PackagingProduct.clear();
			BaseTest.getLogger(getClass()).info("Pacaging product is Clear");
		}
		if (strDiscountName1 != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_DiscountName1, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_DiscountName1, strDiscountName1);
			BaseTest.getLogger(getClass()).info("Discount Name is Entered or modified");
		} else {
			ddl_DiscountName1.clear();
			BaseTest.getLogger(getClass()).info("Discount name is Clear");
		}
		if (strDeliveryProduct != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_DeliveryProduct, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_DeliveryProduct, strDeliveryProduct);
			BaseTest.getLogger(getClass()).info("Delivery Product is Entered or modified");
		} else {
			ddl_DeliveryProduct.clear();
			BaseTest.getLogger(getClass()).info("Delivery Product is Clear");
		}
		if (strTaxGroupName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_TaxGroupName, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_TaxGroupName, strTaxGroupName);
			BaseTest.getLogger(getClass()).info("Tax Group Name is Entered or modified");
		} else {
			ddl_TaxGroupName.clear();
			BaseTest.getLogger(getClass()).info("Tax Group Name  is Clear");
		}
		if (strNoofInvoicePrint != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_NoofInvoicePrint, 10);
			GenericMethods.fn_SetTextBoxValue(txt_NoofInvoicePrint, strNoofInvoicePrint);
			BaseTest.getLogger(getClass()).info("No of Invoice Print is Entered or modified");
		} else {
			txt_NoofInvoicePrint.clear();
			BaseTest.getLogger(getClass()).info("No of Invoice Print  is Clear");
		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			BaseTest.getLogger(getClass()).info("Description is Entered or modified");
		} else {
			txt_Description.clear();
			BaseTest.getLogger(getClass()).info("Description is Clear");
		}
		if (strRoundingMethod != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_RoundingMethod, 10);
			GenericMethods.fn_SetTextBoxValue(ddl_RoundingMethod, strRoundingMethod);
			BaseTest.getLogger(getClass()).info("Rounding Method is Entered or modified");
		} else {
			ddl_RoundingMethod.clear();
			BaseTest.getLogger(getClass()).info("Rounding Method is Clear");
		}
		if (strDefault != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Default, 10);
			GenericMethods.fn_Check_CheckBox(chk_Default, strDefault);
		}

	}

	public boolean fn_Try_Modify_StandardSalesOrderType() {
		boolean actual = false;
		actual = txt_SalesOrderTypeCode.isEnabled();
		return actual;

	}

	public boolean fn_Check_Active_Box() {
		boolean actual = false;
		// actual = chk_Active.isEnabled();
		if (chk_Active.getAttribute("class").contains("Disabled")) {
			actual = true;

		}

		return actual;
	}

}
