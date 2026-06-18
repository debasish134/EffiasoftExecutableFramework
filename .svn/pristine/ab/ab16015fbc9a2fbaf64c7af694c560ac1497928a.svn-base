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

public class BackOffice_Retail_DiscountRules extends WebDriverUtility {
	// Finding Elements in tool bar
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")
	WebElement btn_Edit;
	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnDelete_CD']")
	WebElement btn_Delete;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")
	WebElement img_SearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")
	WebElement img_SearchIcon;
	@FindBy(xpath = "//div[@id='body_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//img[@id='body_ParentGrid_menuFilters_DXI0_Img']") //img[@id='body_ParentGrid_menuFilters_DXI0_Img']
	WebElement btn_Filter;                                                      
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_Setting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_Export;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_Misc;

	// Elements Under AppGrid - Filter button
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i0_T']")

	WebElement btnFilterActiveRecords;
	@FindBy(xpath = "//span[@class='dx-vam dxm-contentText' and text()='Show All']")
	WebElement btn_FilterShowALL;

	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0i2_T']")
	WebElement btnFilterAdvanceFilter;

	// Element on Entry Page/pop-up footer buttons
	@FindBy(xpath = "//div[@id = 'body_btnSaveAndClose_CD']")
	WebElement btn_SaveAndClose;
	@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'childPopup_HCB-1']")
	WebElement btnPopupClose;

	// Add pop-up Elements
	@FindBy(css = "#txt_TextField_I")
	WebElement ddl_RuleType;
	@FindBy(xpath = "//input[@id = 'body_txt_DiscountName_I']")
	WebElement txt_DiscountName;
	@FindBy(xpath = "//input[@id = 'body_txt_PromoCode_I']")
	WebElement txt_PromoCode;
	@FindBy(xpath = "//input[@id = 'body_txt_SalesQuantity_I']")
	WebElement txt_SalesQuantity;
	@FindBy(xpath = "//textarea [@id = 'body_txt_Description_I']")
	WebElement txt_Description;
	@FindBy(xpath = "//input[@id = 'body_txt_FixedAmount_I']")
	WebElement txt_FixedAmount;
	@FindBy(xpath = "//input[@id = 'body_txt_Percentage_I']")
	WebElement txt_Percentage;

	@FindBy(xpath = "//input[@id='body_txt_MinimumInvoiceAmount_I']")
	WebElement txt_MinimumInvoiceAmount;
	@FindBy(xpath = "//input[@id='body_txt_MaximumInvoiceAmount_I']")
	WebElement txt_MaximumInvoiceAmount;

	// status of record
	@FindBy(xpath = "//label[@id='body_lblActive' and text()='Active']")
	WebElement chk_Active;
	
	@FindBy(css = "#body_ParentGrid_ctl00_btnEditImg")private WebElement EditIcon;  

	public BackOffice_Retail_DiscountRules() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Click on Add button
	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 5);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			//fnWriteSteps("Pass", "Add button is enabled and displayed");
		} else {
			//fnWriteSteps("Fail", "Add button is not enabled and displayed");
		}
	}

	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_SaveAndClose, 5);
		if (btn_SaveAndClose.isDisplayed() && btn_SaveAndClose.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Clicked the Save button");
			btn_SaveAndClose.click();
			//fnWriteSteps("Pass", "Save button is enabled and displayed");
		} else {
			BaseTest.getLogger(getClass()).info("Save Button is not working");
			//fnWriteSteps("Fail", "Save button is not enabled and displayed");
		}
	}

	public boolean fn_Check_Record_Is_Saved_Or_Not(String strDiscountName) {

		BaseTest.getLogger(getClass()).info("********************finding the records in grid**********************");
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		//DriverManager.getWebDriver().switchTo().frame("SAL_DiscountRules");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filter, 15);
		btn_Filter.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_FilterShowALL, 15);
		btn_FilterShowALL.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		clearCustom(txt_SearchBox, "txt_SearchBox", timeout, DriverManager.getWebDriver());
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDiscountName);
		GenericMethods.fnwait(10);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr[2]//td[2]"));
		//GenericMethods.fnwait(3);
		
		for (int i = 0; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equalsIgnoreCase(strDiscountName)) {
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("********************Record is found in grid **********************");
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
				BaseTest.getLogger(getClass()).info("********************Record is not found in grid **********************");
			}
		}
		DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	}

	public boolean fn_Edit_Record(String strDiscountName) {
		BaseTest.getLogger(getClass()).info("********************finding the records in grid**********************");
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		//DriverManager.getWebDriver().switchTo().frame("SAL_DiscountRules");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filter, 10);
		btn_Filter.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_FilterShowALL, 10);
		btn_FilterShowALL.click();
		GenericMethods.fnwait(6);
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDiscountName);
		GenericMethods.fnwait(3);
		GenericMethods.fn_ConditionalWaitForElement("Web", EditIcon, 10);
		 EditIcon.click();
		 ActualResult = true;
		  /*List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		//GenericMethods.fnwait(3);
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strDiscountName)) {
				ActualResult = true;
				Actions Web_Action = new Actions(DriverManager.getWebDriver());
				Web_Action.doubleClick(tableRows.get(i)).build().perform();
				BaseTest.getLogger(getClass()).info("********************Record is in editmode **********************");
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
				BaseTest.getLogger(getClass()).info("********************Record is not in edit mode **********************");
			}
		}
		GenericMethods.fnwait(5);
		// DriverManager.getWebDriver().switchTo().defaultContent();*/
		return ActualResult;
	}

	public boolean fn_Delete_Record(String strDiscountName) {
		BaseTest.getLogger(getClass()).info("********************finding the records in grid**********************");
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Filter, 5);
		btn_Filter.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_FilterShowALL, 5);
		btn_FilterShowALL.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDiscountName);
		GenericMethods.fnwait(10);
		
		
		
		
		
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		GenericMethods.fnwait(3);
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strDiscountName.trim())) {
				//BaseTest.getLogger(getClass()).info(i);
				BaseTest.getLogger(getClass()).info("Discount name is matched");
				Actions Web_Action = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				Web_Action.build().perform();
				GenericMethods.fnwait(4);
				btn_Delete.click();
				GenericMethods.fnwait(4);
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_appConfirm_btnConfirm_CD']")).click();
				ActualResult=true;
				BaseTest.getLogger(getClass()).info("********************Record is deleted **********************");
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
				BaseTest.getLogger(getClass()).info("********************Record is not deleted **********************");
			}
		}
		//DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	}

	public void Check_Element_Enable_Displayed() {
		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			//fnWriteSteps("Pass", "Add button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Add button is not enable or displayed");
		}

		if (btn_Edit.isEnabled() && btn_Edit.isDisplayed()) {
			//fnWriteSteps("Pass", "Edit button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Edit button is not enable or displayed");
		}

		if (btn_Delete.isEnabled() && btn_Delete.isDisplayed()) {
			//fnWriteSteps("Pass", "Delete button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Delete button is not enable or displayed");
		}

		if (txt_SearchBox.isEnabled() && txt_SearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search field is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Search field is not enable or displayed");
		}

		if (img_SearchIcon.isEnabled() && img_SearchIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Search Button is not enable or displayed");
		}

		if (img_SearchCancelIcon.isEnabled() && img_SearchCancelIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Cancellation button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Search Cancellation button is not enable or displayed");
		}

		if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Refresh button is not enable or displayed");
		}

		if (btn_Filter.isEnabled() && btn_Filter.isDisplayed()) {
			//fnWriteSteps("Pass", "Filter button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Filter button is not enable or displayed");
		}

		if (btn_Setting.isEnabled() && btn_Setting.isDisplayed()) {
			//fnWriteSteps("Pass", "Setting button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Setting button is not enable or displayed");
		}

		if (btn_Export.isEnabled() && btn_Export.isDisplayed()) {
			//fnWriteSteps("Pass", "Export button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Export button is not enable or displayed");
		}

		if (btn_Misc.isEnabled() && btn_Misc.isDisplayed()) {
			//fnWriteSteps("Pass", "Misc button is enable and displayed");
		} else {
			//fnWriteSteps("Fail", "Misc button is not enable or displayed");
		}
	}

	public boolean fn_Check_Mandatory_Field_Validation(String strRuleType, String strDiscountName,
			String strSalesQuantity, String strFixedAmount, String strPercentage) {
		DriverManager.getWebDriver().switchTo().frame(0);
		boolean Webelement = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", ddl_RuleType, 5);
		if (ddl_RuleType.isDisplayed() && ddl_RuleType.isEnabled()) {
			BaseTest.getLogger(getClass()).info("RuleType code is displyed or Enabled");
			GenericMethods.fn_SetDropdownBoxValue(ddl_RuleType, strRuleType);
			//fnWriteSteps("Pass", "RuleType code is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Rule Type code is not displyed or Enabled");
			//fnWriteSteps("Fail", "Rule Type code is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 5);
		if (txt_DiscountName.isDisplayed() && txt_DiscountName.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Discount Name  is displyed or Enabled");
			GenericMethods.fn_SetTextBoxValue(txt_DiscountName, strDiscountName);
			//fnWriteSteps("Pass", "Discount Name  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Discount Nameis not displyed or Enabled");
			//fnWriteSteps("Fail", "Discount Name is not displyed or Enabled");
		}
		if (strRuleType.equalsIgnoreCase("Item")) {
			if (txt_SalesQuantity.isDisplayed() && txt_SalesQuantity.isEnabled()) {
				BaseTest.getLogger(getClass()).info("Sales Quantity   is displyed or Enabled");
				GenericMethods.fn_SetTextBoxValue(txt_SalesQuantity, strSalesQuantity);
				//fnWriteSteps("Pass", "Sales Quantity   is displyed or Enabled");
				Webelement = true;
			} else {
				Webelement = false;
				BaseTest.getLogger(getClass()).info("Sales Quantity is not displyed or Enabled");
				//fnWriteSteps("Fail", "Sales Quantity  is not displyed or Enabled");
			}
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_FixedAmount, 5);
		if (txt_FixedAmount.isDisplayed() && txt_FixedAmount.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Fixed Amount  is displyed or Enabled");
			GenericMethods.fn_SetTextBoxValue(txt_FixedAmount, strFixedAmount);
			//fnWriteSteps("Pass", "Fixed Amount  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Fixed Amount is not displyed or Enabled");
			//fnWriteSteps("Fail", "Fixed Amount is not displyed or Enabled");
		}
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_Percentage, 5);
		if (txt_Percentage.isDisplayed() && txt_Percentage.isEnabled()) {
			BaseTest.getLogger(getClass()).info("Percentage  is displyed or Enabled");
			GenericMethods.fn_SetTextBoxValue(txt_Percentage, strPercentage);
			//fnWriteSteps("Pass", "Percentage  is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			BaseTest.getLogger(getClass()).info("Percentage is not displyed or Enabled");
			//fnWriteSteps("Fail", "Percentage is not displyed or Enabled");
		}

		return Webelement;

	}
	
	
	
	public void fn_Send_Keys_Mandatory(String strRuleType, String strDiscountName, String strFixedAmount, String strSalesQuantity, String isActive) {
		DriverManager.getWebDriver().switchTo().frame(0);
		if (strRuleType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_RuleType, 5);
			System.out.println(ddl_RuleType.isEnabled());
			GenericMethods.fn_SetDropdownBoxValue(ddl_RuleType, strRuleType);
			BaseTest.getLogger(getClass()).info("RuleType is entered");
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 5);
			GenericMethods.fn_SetTextBoxValue(txt_DiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("Discount Name is entered");
		}
	
		if (strFixedAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_FixedAmount, 5);
			GenericMethods.fn_SetTextBoxValue(txt_FixedAmount, strFixedAmount);
			BaseTest.getLogger(getClass()).info("Fixed Amount is entered");
		}
		if (strSalesQuantity != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_SalesQuantity, 5);
			GenericMethods.fn_SetTextBoxValue(txt_SalesQuantity, strSalesQuantity);
			BaseTest.getLogger(getClass()).info("Sales Quantity is entered");
		}
		if (isActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Active, 10);
			GenericMethods.fn_Check_CheckBox(chk_Active, isActive);
			BaseTest.getLogger(getClass()).info("Active is checked");
		} else {
			BaseTest.getLogger(getClass()).info("Active is not checked");
		}
	}
	
	
	

	public void fn_Send_Keys(String strRuleType, String strDiscountName, String strPromoCode, String strSalesQuantity,
			String strDescription, String strFixedAmount, String strPercentage, String strMinimumInvoiceAmount,
			String strtMaximumInvoiceAmount, String isActive) {
		DriverManager.getWebDriver().switchTo().frame(0);
		if (strRuleType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_RuleType, 5);
			System.out.println(ddl_RuleType.isEnabled());
			GenericMethods.fn_SetDropdownBoxValue(ddl_RuleType, strRuleType);
			BaseTest.getLogger(getClass()).info("RuleType is entered");
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 5);
			GenericMethods.fn_SetTextBoxValue(txt_DiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("Discount Name is entered");
		}
		if (strPromoCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PromoCode, 5);
			GenericMethods.fn_SetTextBoxValue(txt_PromoCode, strPromoCode);
			BaseTest.getLogger(getClass()).info("Promo Code is entered");
		}
		if (strSalesQuantity != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_SalesQuantity, 5);
			GenericMethods.fn_SetTextBoxValue(txt_SalesQuantity, strSalesQuantity);
			BaseTest.getLogger(getClass()).info("Sales Quantity is entered");
		}

		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 5);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			BaseTest.getLogger(getClass()).info("Sales Description is entered");
		}
		if (strFixedAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_FixedAmount, 5);
			GenericMethods.fn_SetTextBoxValue(txt_FixedAmount, strFixedAmount);
			BaseTest.getLogger(getClass()).info("Fixed Amount is entered");
		}
		if (strPercentage != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Percentage, 5);
			GenericMethods.fn_SetTextBoxValue(txt_Percentage, strPercentage);
			BaseTest.getLogger(getClass()).info("Percentage is entered");
		}
		// if (strRuleType.equalsIgnoreCase("Invoice")) {
		if (strMinimumInvoiceAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinimumInvoiceAmount, 5);
			GenericMethods.fn_SetTextBoxValue(txt_MinimumInvoiceAmount, strMinimumInvoiceAmount);
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is entered");
		} else {
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is not entered");
		}
		if (strtMaximumInvoiceAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MaximumInvoiceAmount, 5);
			GenericMethods.fn_SetTextBoxValue(txt_MaximumInvoiceAmount, strtMaximumInvoiceAmount);
			BaseTest.getLogger(getClass()).info("Maximum Invoice Amount is entered");
		} else {
			BaseTest.getLogger(getClass()).info("Maximum Invoice Amount is not entered");
		}
		// }
		if (isActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Active, 10);
			GenericMethods.fn_Check_CheckBox(chk_Active, isActive);
			BaseTest.getLogger(getClass()).info("Active is checked");
		} else {
			BaseTest.getLogger(getClass()).info("Active is not checked");
		}
	}

	public void fn_Send_KeysEdit( String strDiscountName, String strPromoCode, String strSalesQuantity,
			String strDescription, String strFixedAmount, String strPercentage, String strMinimumInvoiceAmount,
			String strtMaximumInvoiceAmount, String isActive) {
		DriverManager.getWebDriver().switchTo().frame(0);
		
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 5);
			GenericMethods.fn_SetTextBoxValue(txt_DiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("Discount Name is entered");
		}
		if (strPromoCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PromoCode, 5);
			GenericMethods.fn_SetTextBoxValue(txt_PromoCode, strPromoCode);
			BaseTest.getLogger(getClass()).info("Promo Code is entered");
		}
		if (strSalesQuantity != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_SalesQuantity, 5);
			GenericMethods.fn_SetTextBoxValue(txt_SalesQuantity, strSalesQuantity);
			BaseTest.getLogger(getClass()).info("Sales Quantity is entered");
		}

		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 5);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			BaseTest.getLogger(getClass()).info("Sales Description is entered");
		}
		if (strFixedAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_FixedAmount, 5);
			GenericMethods.fn_SetTextBoxValue(txt_FixedAmount, strFixedAmount);
			BaseTest.getLogger(getClass()).info("Fixed Amount is entered");
		}
		if (strPercentage != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Percentage, 5);
			GenericMethods.fn_SetTextBoxValue(txt_Percentage, strPercentage);
			BaseTest.getLogger(getClass()).info("Percentage is entered");
		}
		// if (strRuleType.equalsIgnoreCase("Invoice")) {
		if (strMinimumInvoiceAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinimumInvoiceAmount, 5);
			GenericMethods.fn_SetTextBoxValue(txt_MinimumInvoiceAmount, strMinimumInvoiceAmount);
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is entered");
		} else {
			BaseTest.getLogger(getClass()).info("Minimum Invoice Amount is not entered");
		}
		if (strtMaximumInvoiceAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MaximumInvoiceAmount, 5);
			GenericMethods.fn_SetTextBoxValue(txt_MaximumInvoiceAmount, strtMaximumInvoiceAmount);
			BaseTest.getLogger(getClass()).info("Maximum Invoice Amount is entered");
		} else {
			BaseTest.getLogger(getClass()).info("Maximum Invoice Amount is not entered");
		}
		// }
		if (isActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_Active, 10);
			GenericMethods.fn_Check_CheckBox(chk_Active, isActive);
			BaseTest.getLogger(getClass()).info("Active is checked");
		} else {
			BaseTest.getLogger(getClass()).info("Active is not checked");
		}
	}
}

