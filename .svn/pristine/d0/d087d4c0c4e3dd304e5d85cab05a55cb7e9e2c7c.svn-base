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


public class BackOffice_Retail_Categories extends WebDriverUtility {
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
	@FindBy(xpath = "//*[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_CategoryTypeCode_callbackFields_txt_TextField_I']")
	WebElement categoryType;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Category_I']")
	WebElement category;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ParentCategoryID_callbackFields_txt_TextField_I']")
	WebElement parentCategory;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement discountName;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_SeqNo_I']")
	WebElement sequenceNo;
	@FindBy(xpath = "//*[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement description;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_Browse0']")
	WebElement btnImageBrowse;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_TextBox0_Input']")
	WebElement imageUploadBox;
	@FindBy(xpath = "//*[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_DXEditingErrorRow']/td")
	WebElement errorMsg;
	/* Finding footer Elements */
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btnSave;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement PopUpBtnClose;
	@FindBy(xpath = "//a[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']")
	WebElement btnDelete;

	// EditRecord
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_CategoryTypeCode_0_callbackFields_0_txt_TextField_0_I']")
	WebElement editCategoryType;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Category_0_I']")
	WebElement editCategory;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_DiscountRuleID_0_callbackFields_0_txt_TextField_0_I']")
	WebElement editDiscountName;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Photo_0_Photo_0_Browse0']")
	WebElement editBrowsebtn;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I']")
	WebElement editDescription;
	@FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ParentCategoryID_0_callbackFields_0_txt_TextField_0_I']")
	WebElement editParentCategory;
    @FindBy(xpath="//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_SeqNo_0_I']") 
	WebElement txt_SeqNumber;
	public BackOffice_Retail_Categories() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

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
		if (menuFilters.isEnabled()) {
			//fnWriteSteps("Pass", "Filters is Enabled");
		} else {
			//fnWriteSteps("Fail", "Filters is Not Enabled");
		}
	}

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
		if (menuFilters.isDisplayed()) {
			//fnWriteSteps("Pass", "Filters is Displayed in UI Screen");
		} else {
			//fnWriteSteps("Fail", "Filters is Not Displayed in UI Screen");
		}
	}

	public void fn_Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", category, 20);
				if (category.isDisplayed()) {
					//fnWriteSteps("Pass", "Add Button is Working");
				} else {
					//fnWriteSteps("Fail", "Add Button is Not Working");
				}
			} else {
				//fnWriteSteps("Fail", "Add button is not Enabled");
			}

		} else {
			//fnWriteSteps("Fail", "Add button is not displayed");
		}

	}

	public void fn_Click_Save_Button() {
		if (btnSave.isDisplayed()) {
			btnSave.click();
		} else {
			//fnWriteSteps("Fail", "Save Button is not Displayed");
		}
	}

	public void fn_Click_Close_Button() {
		if (btnClose.isDisplayed()) {
			btnClose.click();
		} else {
			//fnWriteSteps("Fail", "Close Button is not Displayed");
		}
	}

	public boolean fn_Add_NewCategory_Creation_With_Mandatory_field(String strCategoryType, String strCategory) {
		boolean Webelement = false;
		GenericMethods.fnwait(2);
		//DriverManager.getWebDriver().switchTo().frame("INV_ProductCategories");
		//GenericMethods.fnwait(2);
		fn_Click_Add_Button();
		GenericMethods.fnwait(4);
		if (category.isDisplayed() && category.isEnabled()) {
			System.out.println("Category code is displyed or Enabled");
			GenericMethods.fnwait(2);
			GenericMethods.fn_SetDropdownBoxValue(category, strCategory);
			//fnWriteSteps("Pass", "Category code is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Category code is not displyed or Enabled");
			//fnWriteSteps("Fail", "Category code is not displyed or Enabled");
		}
		if (categoryType.isDisplayed() && categoryType.isEnabled()) {
			System.out.println("categoryType code is displyed or Enabled");
			GenericMethods.fnwait(2);
			GenericMethods.fn_SetDropdownBoxValue(categoryType, strCategoryType);

			//fnWriteSteps("Pass", "categoryType code is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("categoryType code is not displyed or Enabled");
			//fnWriteSteps("Fail", "categoryType code is not displyed or Enabled");
		}
		fn_Click_Close_Button();
		return Webelement;
	}

	public boolean fn_Check_Validation_For_Record_SavedOrNot(String strCategory) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		System.out.println("Searching products by Product Category");
		GenericMethods.fn_SetTextBoxValue(btnSearchBox, strCategory);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Category grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strCategory.trim())) {
				ActualResult = true;
				break;
			}
		}
		return ActualResult;
	}

	public boolean fn_Check_Validation_Record_Edit_Record(String strCategory) {
		boolean ActualResult = false;
		GenericMethods.fnwait(5);
		System.out.println("Searching products by Category");
		GenericMethods.fn_SetTextBoxValue(btnSearchBox, strCategory);
		GenericMethods.fnwait(15);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the Category");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strCategory)) {
				ActualResult = true;
				Actions Web_Action = new Actions(DriverManager.getWebDriver()).doubleClick(tableRows.get(i));
				Web_Action.build().perform();
					break;
			}
		}
		return ActualResult;
	}

	public boolean fn_Check_Validation_Record_Remove_Record(String strCategory) {
		System.out.println(strCategory);
		boolean ActualResult = false;
		System.out.println("Product page is open");
		GenericMethods.fnwait(10);
		System.out.println("Searching products by Product Brand");
		GenericMethods.fn_SetTextBoxValue(btnSearchBox, strCategory);
		GenericMethods.fnwait(10);
		System.out.println("Searching for an Webelement to expand the Brand grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 0; i <= tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strCategory)) {
				System.out.println("Ready to click the Record");
				System.out.println(i);
				DriverManager.getWebDriver().findElement(
						By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr["
								+ (i + 1) + "]//td[5]//a[2]"))
						.click();
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//div[@id='body_parentCallbackPanel_ParentGrid_btnConfirm_CD']//img"))
						.click();
				System.out.println("Record id is deleted");

				ActualResult = true;
					break;
			}
		}
	
		return ActualResult;
	}
	
	
	
	public void fn_Create_Product_Category_With_MandatoryDetails(String strCategoryType, String strCategory) {
		if (strCategoryType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", categoryType, 10);
			GenericMethods.fn_SetDropdownBoxValue(categoryType, strCategoryType);
			BaseTest.getLogger(getClass()).info("categoryType is enetered");
		}
		if (strCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", category, 10);
			GenericMethods.fn_SetTextBoxValue(category, strCategory);
			BaseTest.getLogger(getClass()).info("category is enetered");
		}
	}
	
	public void fn_Create_Product_Category_With_MandatoryDetails_WithImg(String strCategoryType, String strCategory, String strImgPath) {
		if (strCategoryType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", categoryType, 10);
			GenericMethods.fn_SetDropdownBoxValue(categoryType, strCategoryType);
			BaseTest.getLogger(getClass()).info("categoryType is enetered");
		}
		if (strCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", category, 10);
			GenericMethods.fn_SetTextBoxValue(category, strCategory);
			BaseTest.getLogger(getClass()).info("category is enetered");
		}
		if (strImgPath != null) {
			GenericMethods.fn_WebElement_Highlight("Web", btnImageBrowse);
			GenericMethods.fnwait(2);
			btnImageBrowse.click();
			GenericMethods.fnwait(2);
			System.out.println(strImgPath);
			GenericMethods.fn_Verifly_UploadFile(strImgPath);

		}
	}

	public void fn_Create_Product_Category(String strCategoryType, String strCategory, String strParentCategory,
			String strDiscountName, String strSequenceNo, String strImgPath, String strDescription) {
		if (strCategoryType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", categoryType, 10);
			GenericMethods.fn_SetDropdownBoxValue(categoryType, strCategoryType);
			BaseTest.getLogger(getClass()).info("categoryType is enetered");
		}
		if (strCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", category, 10);
			GenericMethods.fn_SetTextBoxValue(category, strCategory);
			BaseTest.getLogger(getClass()).info("category is enetered");
		}
		if (strParentCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", parentCategory, 10);
			GenericMethods.fn_SetDropdownBoxValue(parentCategory, strParentCategory);
			BaseTest.getLogger(getClass()).info("parent Category is enetered");
		} else {
			BaseTest.getLogger(getClass()).info("parent Category is cleared");
			parentCategory.clear();
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", discountName, 10);
			GenericMethods.fn_SetDropdownBoxValue(discountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("discountName  is enetered");
		} else {
			discountName.clear();
			BaseTest.getLogger(getClass()).info("discountName  is cleared");
		}
		if (strSequenceNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", sequenceNo, 10);
			GenericMethods.fn_SetTextBoxValue(sequenceNo, strSequenceNo);
			BaseTest.getLogger(getClass()).info("sequenceNo  is enetered");

		} else {
			sequenceNo.clear();
			BaseTest.getLogger(getClass()).info("sequenceNo  is cleared");
		}
		if (strImgPath != null) {
			GenericMethods.fn_WebElement_Highlight("Web", btnImageBrowse);
			GenericMethods.fnwait(2);
			btnImageBrowse.click();
			GenericMethods.fnwait(2);
			System.out.println(strImgPath);
			GenericMethods.fn_Verifly_UploadFile(strImgPath);

		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", description, 10);
			GenericMethods.fn_SetTextBoxValue(description, strDescription);
		} else {
			description.clear();
			BaseTest.getLogger(getClass()).info("description   is cleared");
		}
	}

	public void fn_Edit_Product_Category(String strCategoryType, String strCategory, String strParentCategory,
			String strDiscountName, String strSequenceNo, String strImgPath, String strDescription) {
		if (strCategoryType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", editCategoryType, 10);
			GenericMethods.fn_SetDropdownBoxValue(editCategoryType, strCategoryType);
			BaseTest.getLogger(getClass()).info("categoryType is enetered");
		}
		if (strCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", editCategory, 10);
			GenericMethods.fn_SetTextBoxValue(editCategory, strCategory);
			BaseTest.getLogger(getClass()).info("category is enetered");
		}
		if (strParentCategory != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", editParentCategory, 10);
			GenericMethods.fn_SetDropdownBoxValue(editParentCategory, strParentCategory);
			BaseTest.getLogger(getClass()).info("parent Category is enetered");
		} else {
			BaseTest.getLogger(getClass()).info("parent Category is cleared");
			editParentCategory.clear();
		}
		if (strDiscountName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", editDiscountName, 10);
			GenericMethods.fn_SetDropdownBoxValue(editDiscountName, strDiscountName);
			BaseTest.getLogger(getClass()).info("discountName  is enetered");
		} else {
			discountName.clear();
			BaseTest.getLogger(getClass()).info("editDiscountName  is cleared");
		}
		if (strSequenceNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_SeqNumber, 10);
			GenericMethods.fn_SetTextBoxValue(txt_SeqNumber, strSequenceNo);
			BaseTest.getLogger(getClass()).info("sequenceNo  is enetered");

		} else {
			txt_SeqNumber.clear();
			BaseTest.getLogger(getClass()).info("sequenceNo  is cleared");
		}
		if (strImgPath != null) {
			GenericMethods.fn_WebElement_Highlight("Web", editBrowsebtn);
			GenericMethods.fnwait(2);
			editBrowsebtn.click();
			GenericMethods.fnwait(2);
			System.out.println(strImgPath);
			GenericMethods.fn_Verifly_UploadFile(strImgPath);

		}
		if (strDescription != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", editDescription, 10);
			GenericMethods.fn_SetTextBoxValue(editDescription, strDescription);
		} else {
			editDescription.clear();
			BaseTest.getLogger(getClass()).info("description   is cleared");
		}
	}


	

}
