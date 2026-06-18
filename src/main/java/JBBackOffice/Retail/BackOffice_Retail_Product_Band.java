package JBBackOffice.Retail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_Product_Band extends WebDriverUtility {
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement btnSearchBox;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement btnSearchCancle;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement btnSearchIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSettings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement menuExport;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMenuUtilities;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement menuFilters;

	// Elements for Adding Iteam
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Brand_I']")
	WebElement txt_Brand;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Manufacturer_I']")
	WebElement txt_Manufacturer;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I")
	WebElement txt_DiscountName;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_Browse0")
	WebElement btn_Browse;
	@FindBy(xpath = "//textarea[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement txt_description;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement txt_SearchBoxIcon;

	// navigation bar xpath
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btn_Close;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement btn_Close_PopUp;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement btn_Close_Search;

	// Search parameters
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Brand_0_I']")
	WebElement txt_EditBrandName;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Manufacturer_0_I']")
	WebElement txt_EditManufactureName;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_DiscountRuleID_0_callbackFields_0_txt_TextField_0_I']")
	WebElement txt_EditDiscountName;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Photo_0_Photo_0_Browse0']")
	WebElement txt_EditimgPath;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I']")
	WebElement txt_EditDescription;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img']")private WebElement EditIcon;
	public BackOffice_Retail_Product_Band() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	/* Checking webelements is enabled or not */
	public void fn_Check_Element_Enable() {
		if (btnAdd.isEnabled()) {
			//fnWriteSteps("Pass", "Add Button is Enabled");
		} else {
			//fnWriteSteps("Fail", "Add Button is Not Enabled");
		}
		if (btnSearchBox.isEnabled()) {
			//fnWriteSteps("Pass", "Search Box is Enabled");
		} else {
			//fnWriteSteps("Pass", "Search Box is Not Enabled");
		}
		if (btnSearchIcon.isEnabled()) {
			//fnWriteSteps("Pass", "Search Icon is  Enabled");
		} else {
			//fnWriteSteps("Fail", "Search Icon is Not Enabled");
		}
		if (btnSearchCancle.isEnabled()) {
			//fnWriteSteps("Pass", "Search Cancle Icon is  Enabled");
		} else {
			//fnWriteSteps("Fail", "Search Cancle Icon is Not Enabled");
		}
		if (btnRefresh.isEnabled()) {
			//fnWriteSteps("Pass", "Refresh Button is Enabled");
		} else {
			//fnWriteSteps("Fail", "Refresh Button is Not Enabled");
		}
		if (btnSettings.isEnabled()) {
			//fnWriteSteps("Pass", "Settings Button is Enabled");
		} else {
			//fnWriteSteps("Fail", "Settings Button is Not Enabled");
		}
		if (menuExport.isEnabled()) {
			//fnWriteSteps("Pass", "Export Button is Enabled");
		} else {
			//fnWriteSteps("Fail", "Export Button Not is Enabled");
		}
		if (btnMenuUtilities.isEnabled()) {
			//fnWriteSteps("Pass", "Menu Utilities is Enabled");
		} else {
			//fnWriteSteps("Fail", "Menu Utilities is Not Enabled");
		}

	}

	/* Checking webelements is displayed or not */
	public void fn_Check_Element_Displayed() {
		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Add Button is Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Add Button is Not Displayed in UI Screen");
		}
		if (btnSearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Box is Displayed in UI Screen");
		} else {
			//fnWriteSteps("Pass", "Search Box is Not Displayed in UI Screen");
		}
		if (btnSearchIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Icon is  Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Search Icon is Not Displayed in UI Screen");
		}
		if (btnSearchCancle.isDisplayed()) {
			//fnWriteSteps("Pass", "Search Cancle Icon is  Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Search Cancle Icon is Not Displayed in UI Screen");
		}
		if (btnRefresh.isDisplayed()) {
			//fnWriteSteps("Pass", "Refresh Button is Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Refresh Button is Not Displayed in UI Screen");
		}
		if (btnSettings.isDisplayed()) {
			//fnWriteSteps("Pass", "Settings Button is Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Settings Button is Not Displayed in UI Screen");
		}
		if (menuExport.isDisplayed()) {
			//fnWriteSteps("Pass", "Export Button is Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Export Button Not is Displayed in UI Screen");
		}
		if (btnMenuUtilities.isDisplayed()) {
			//fnWriteSteps("Pass", "Menu Utilities is Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Menu Utilities is Not Displayed in UI Screen");
		}

	}

	/* clicking on add button functionality */
	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
		if (btnAdd.isDisplayed() && btnAdd.isEnabled()) {
			GenericMethods.fnwait(2);
			btnAdd.click();
			//fnWriteSteps("Pass", "Add button is displayed or not enabled");
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed or not enabled");
		}
	}

	/* clicking on save button functionality */
	public void fn_Click_On_SaveButton() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 20);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			GenericMethods.fnwait(2);
			btn_Save.click();
			//fnWriteSteps("Pass", "Save button is displayed or not enabled");
		} else {
			//fnWriteSteps("Fail", "Save button is not displayed or not enabled");
		}
	}

	/* clicking on close button functionality */
	public void fn_Click_On_Close_Button() {
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			GenericMethods.fnwait(2);
			btn_Close.click();
			//fnWriteSteps("Pass", "Close button is displayed or not enabled");
		} else {
			//fnWriteSteps("Fail", "Close button is not displayed or not enabled");
		}
	}

	/* clicking on search box functionality */
	public void fn_Click_On_SearchBox(String BrandName) {
		DriverManager.getWebDriver().switchTo().frame(2);
		if (btnSearchBox.isDisplayed()) {
			GenericMethods.fn_SetTextBoxValue(btnSearchBox, BrandName);

		}
		GenericMethods.fnwait(2);
		if (btnSearchIcon.isDisplayed()) {
			GenericMethods.fn_WebElement_Highlight("Web", btnSearchIcon);
			btnSearchIcon.click();
		}
	}

	/* checking Brand record is saved or not */
	public boolean fn_Check_Validation_Record_SavedOr_Not(String strBrandName) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		System.out.println("Searching products by Product Brand");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strBrandName);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Brand grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strBrandName)) {
				ActualResult = true;
				if (ActualResult == true)
					break;
			}
		}

		return ActualResult;
	}

	/* edit brand record in grid */
	public boolean fn_Edit_Product_Brand(String strBrandName) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		System.out.println("Searching products by Product Brand");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strBrandName);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Brand grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr[2]//td[1]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strBrandName)) {
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img']"))
						.click();
				ActualResult = true;

				break;
			}
		}

		return ActualResult;
	}
	
	
	
	
	/* edit brand record in grid */
	public boolean fn_Edit_Product_Brandnew(String strBrandName) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		System.out.println("Searching products by Product Brand");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strBrandName);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Brand grouping");
		GenericMethods.fn_ConditionalWaitForElement("web", EditIcon, 20);
		GenericMethods.fn_WebElement_Highlight("web", EditIcon);
		EditIcon.click();
		ActualResult = true;
		return ActualResult;
		
		
	}
	/* deleting brand record in grid */
	public boolean fn_Delete_Product_Brand(String strBrandName) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		System.out.println("Searching products by Product Brand");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strBrandName);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Brand grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strBrandName)) {
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1Img']"))
						.click();
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_btnConfirmImg']"))
						.click();
				ActualResult = true;

				break;
			}
		}

		return ActualResult;
	}

	// Modified by manjuna-24-11-2020
	/* creating brand record */
	public void fn_Create_Brand(String strBrand, String strManufacturer, String strDiscountName,
			String strDescription) {
		if (strBrand != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Brand, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Brand, strBrand);
			BaseTest.getLogger(getClass()).info("Brand name is entered");
		}
		if (strManufacturer != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Manufacturer, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Manufacturer, strManufacturer);
			BaseTest.getLogger(getClass()).info("Manufacturer name is entered");
		} else {
			txt_Manufacturer.clear();
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_DiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("Discount Name is entered");
		} else {
			txt_DiscountName.clear();
		}
		/*
		 * if (strImgPath != null) { GenericMethods.fn_ConditionalWaitForElement("Web",
		 * btn_Browse, 10); GenericMethods.fn_WebElement_Highlight("Web", btn_Browse);
		 * btn_Browse.click(); GenericMethods.fnwait(1);
		 * GenericMethods.fn_Verifly_UploadFile(strImgPath);
		 * BaseTest.getLogger(getClass()).info("Img is Uploaded"); }
		 */
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_description, 10);
			GenericMethods.fn_SetTextBoxValue(txt_description, strDescription);
			BaseTest.getLogger(getClass()).info("description name is modified");
		} else {
			txt_description.clear();
		}

	}
	// Modified by manjuna-24-11-2020
	/* Editing brand record in grid */
	public void fn_Edit_Brand(String strBrand, String strManufacturer, String strDiscountName, 
			String strDescription) {
		if (strBrand != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBrandName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditBrandName, strBrand);
			BaseTest.getLogger(getClass()).info("Brand name is modified");
		}
		if (strManufacturer != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditManufactureName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditManufactureName, strManufacturer);
			BaseTest.getLogger(getClass()).info("Manufacturer name is modified");
		} else {
			txt_EditManufactureName.clear();
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditDiscountName, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_EditDiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("Discount Name is modified");
		} else {
			txt_EditDiscountName.clear();
		}
		/*if (strImgPath != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditimgPath, 10);
			GenericMethods.fn_WebElement_Highlight("Web", txt_EditimgPath);
			txt_EditimgPath.click();
			GenericMethods.fnwait(1);
			GenericMethods.fn_Verifly_UploadFile(strImgPath);
			BaseTest.getLogger(getClass()).info("Img is Uploaded");
		}*/
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditDescription, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditDescription, strDescription);
			BaseTest.getLogger(getClass()).info("Manufacturer name is modified");
		} else {
			txt_EditDescription.clear();
		}
	}

}
