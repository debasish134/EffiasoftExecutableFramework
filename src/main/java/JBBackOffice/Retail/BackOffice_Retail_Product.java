package JBBackOffice.Retail;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commonClass.ApplicationVariables;
import commonClass.Enumerators;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_Product extends WebDriverUtility {

	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement SearchIcon;
	@FindBy(xpath = "//td[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement SearchCloseIcon;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement btn_MenuFilteres;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_Settings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_MenuExport;
	@FindBy(xpath = "//span[@class='dx-vam dxm-contentText'][text()='Show All']")
	WebElement btn_ShowAll;

	// creating Product
	@FindBy(xpath = "//input[@id='body_lookup_ProductTypeCode_callbackFields_txt_TextField_I']")
	WebElement ddl_ProductType;
	@FindBy(xpath = "//input[@id='body_lookup_CategoryID_callbackFields_txt_TextField_I']")
	WebElement ddl_Category;
	@FindBy(xpath = "//input[@id='body_txt_ProductCode_I']")
	WebElement Txt_ProductCode;
	@FindBy(xpath = "//input[@id='body_txt_Product_I']")
	WebElement txt_ProductName;
	@FindBy(xpath = "//input[@id='body_lookup_UnitCode_callbackFields_txt_TextField_I']")
	WebElement txt_UnitCode;
	@FindBy(xpath = "//input[@id='body_txt_DefaultPrice_I']")
	WebElement txt_DefaultPrice;
	@FindBy(xpath = "//input[@id='body_lookup_ValuationMethodCode_callbackFields_txt_TextField_I']")
	WebElement txt_ValuationMethod;
	@FindBy(xpath = "//input[@id='body_lookup_DepartmentID_callbackFields_txt_TextField_I']")
	WebElement txt_Department;
	@FindBy(xpath = "//input[@id='body_lookup_BrandID_callbackFields_txt_TextField_I']")
	WebElement txt_BrandName;
	@FindBy(xpath = "//textarea[@id='body_txt_Description_I']")
	WebElement txt_Description;
	@FindBy(xpath = "//input[@id='body_lookup_ProcurementMethodCode_callbackFields_txt_TextField_I']")
	WebElement txt_ProductMathod;
	@FindBy(xpath = "//input[@id='body_txt_HSNCode_I']")
	WebElement txt_HSNCode;
	@FindBy(xpath = "//input[@id='body_lookup_DefaultDiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement txt_DefaultDiscountRule;
	@FindBy(xpath = "//input[@id='body_lookup_ProcurementMethodCode_callbackFields_txt_TextField_I']")
	WebElement ddl_ProcurementMethod;

	@FindBy(xpath = "//span[@id='body_chk_ReturnAllowed_S_D']")
	WebElement check_ReturnAllowed;
	@FindBy(xpath = "//span[@id='body_chk_PurchaseItem_S_D']")
	WebElement check_PurchaseItems;
	@FindBy(xpath = "//span[@id='body_chk_SalesItem_S_D']")
	WebElement check_SalesItems;
	@FindBy(xpath = "//span[@id ='body_chk_Active_S_D']")
	WebElement check_Active;
	@FindBy(xpath = "//span[@id='body_chk_ApplicableForAllBranch_S_D']")
	WebElement check_ApplicableForAllBranch;
	@FindBy(xpath = "//span[@id ='body_chk_AllowNegativeStock_S_D']")
	WebElement Check_NegativeStock;

	// Side Navigation bar

	@FindBy(xpath = "//div[@id='div_INV_ProductEntrySalesPrice']")
	WebElement div_SalesPrice;
	@FindBy(xpath = "//input[@id='body_lookup_PriceListID_I']")
	WebElement txt_PriceCatalogName;
	@FindBy(xpath = "//input[@id='body_txt_UnitPrice_I']")
	WebElement txt_UnitPrice;
	@FindBy(xpath = "//div[@id='body_btnAddToGrid_CD']")
	WebElement btn_GridAdd;
	@FindBy(xpath = "//input[@id='body_txt_MRP_I']")
	WebElement txt_MRPPrice;
	@FindBy(xpath = "//input[@id='body_lookup_DiscountID_I']")
	WebElement txt_DiscountName;
	@FindBy(xpath = "//input[@id='body_lookup_TaxGroupID_I']")
	WebElement txt_TaxGroupName;
	@FindBy(xpath = "//span[@id='body_chk_TaxInclusive_S_D']")
	WebElement check_TaxInclusive;
	@FindBy(xpath = "//span[@id='body_chk_FixedPrice_S_D']")
	WebElement check_FixedPrice;
	@FindBy(xpath = "//input[@id='body_lookup_ProductManageByCode_callbackFields_txt_TextField_I']")
	WebElement txt_ProductManaged;
	@FindBy(xpath = "//div[@id='div_INV_ProductImageEntry']")
	WebElement div_Product_img;
	@FindBy(xpath = "//td[@id='body_uploadCallback_usrUploadFile_UploadFile_Browse0']")
	WebElement btn_ImgBrowse;
	@FindBy(xpath = "//div[@id='body_uploadCallback_btnAdd_CD']")
	WebElement btn_AddImg;

	@FindBy(xpath = "//img[@src='https://bitkemy.justbilling.co/Images/spacer.png']")
	WebElement btn_Img;
	@FindBy(xpath = "//td[@id='body_txt_ProductCode_ETC']")
	WebElement span_Product;
	@FindBy(xpath = "//div[@id='body_appConfirm_btnConfirm_CD']")
	WebElement btn_DeleteYes;

	@FindBy(xpath = "//div[@id='div_INV_ProductEntryCostPrice']")
	WebElement div_CostPrice;

	@FindBy(xpath = "//div[@id='div_INV_ProductBarcodeEntry']")
	WebElement div_BarCode;
	@FindBy(xpath = "//input[@id='body_txt_Barcode_I']")
	WebElement txt_BarCode;

	@FindBy(xpath = "//div[@id='div_INV_ProductAliasEntry']")
	WebElement div_ProductAliasDetails;

	@FindBy(xpath = "//input[@id='body_lookup_LanguageCode_I']")
	WebElement txt_ProductLanguage;
	@FindBy(xpath = "//input[@id='body_txt_ProductAliasName_I']")
	WebElement txt_ProductAliasName;

	@FindBy(xpath = "//div[@id='div_INV_ProductVariantEntry']")
	WebElement div_ProductVariant;
	@FindBy(xpath = "//input[@id='body_lookup_OptionValueID_I']")
	WebElement ddl_OptionValue;
	@FindBy(xpath = "//img[@id='body_btnAddToGridImg']")
	WebElement btn_VarientAdd;

	@FindBy(xpath = "//div[@id = 'body_btnSave_CD']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")
	WebElement btn_Close;

	@FindBy(xpath = "//span[@id='popupMessage_lblStatusMessage'][text()='Product code already exists']")
	WebElement btn_ErrorMsg;

	@FindBy(xpath = "//div[@id='body_btn_UpdateSalesPrice_CD']")
	WebElement txt_UpdateCostPrice;
	@FindBy(xpath = "//input[@id='body_PopupUpdatePrice_txt_PLUnitPrice_I']")
	WebElement txt_UpdateUnitPrice;
	@FindBy(xpath = "//input[@id='body_PopupUpdatePrice_lookup_PLTaxGroupID_I']")
	WebElement txt_UpdateTaxGroupName;
	@FindBy(xpath = "//span[@id='body_PopupUpdatePrice_chk_PLFixedPrice_S_D']")
	WebElement check_UpdateFixedPrice;
	@FindBy(xpath = "//span[@id='body_PopupUpdatePrice_chk_PLTaxInclusive_S_D']")
	WebElement check_UpdateTaxInclusive;
	@FindBy(xpath = "//div[@id='body_PopupUpdatePrice_EditFinish_CD']")
	WebElement btn_UpdatePrice;
	@FindBy(xpath = "//span[@id='popupMessage_lblStatusMessage'][text()='Unit price should be less than or equal to maximum retail price.']")
	WebElement ErrorMsgUnitPrice;
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_ctl00_btnUpdateImg")
	private WebElement editIcon;
	
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_ctl00_btnDelete_CD']")
	private WebElement deleteIcon;
	
	public BackOffice_Retail_Product() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);

	}

	/* Added by Manjuna */
	/* clicking add button functionality */
	public void fn_Click_On_Add_New_Button() {
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			System.out.println("Add button is enable and displaying on UI and waiting for 2 sec");
			GenericMethods.fnwait(2);
			System.out.println("Clicking on add button");
			btn_Add.click();
			// fnWriteSteps("Pass", "Add button is displayed or not enabled");
		} else {
			// fnWriteSteps("Fail", "Add button is not displayed or not enabled");
		}
	}

	/* clicking on save button */
	public void fn_Click_On_SaveButton() {
		System.out.println("Start on save button");
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			System.out.println("Clicking on save button");
			GenericMethods.fnwait(2);
			btn_Save.click();
			// fnWriteSteps("Pass", "Save button is displayed or not enabled");
		} else {
			System.out.println("Save Button is not clicked");
			// fnWriteSteps("Fail", "Save button is not displayed or not enabled");
		}
	}

	/* This method is used for closing functionality */
	public void fn_Click_On_CloseButton() {
		System.out.println("cliking on Close Button Wait ");
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			GenericMethods.fnwait(2);
			btn_Close.click();
			System.out.println("---Close Button is working----");
			// fnWriteSteps("Pass", "Save button is displayed or not enabled");
		} else {
			// fnWriteSteps("Fail", "Save button is not displayed or not enabled");
			System.out.println("---Close Button is Not working----");
		}
	}

	/* This method is used for checking Enabled and Displayed sate of elements */
	public void fn_Check_Element_Enable() {
		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			// fnWriteSteps("Pass", "Add Button is Enabled or Displyed");
		} else {
			// fnWriteSteps("Fail", "Add Button is Not Enabled or Displyed");
		}
		if (txt_SearchBox.isEnabled() && txt_SearchBox.isDisplayed()) {
			// fnWriteSteps("Pass", "SearchBox Box is Enabled or Displyed");
		} else {
			// fnWriteSteps("Fail", "SearchBox Box is Not Enabled or Displyed");
		}
		if (SearchIcon.isEnabled() && SearchIcon.isDisplayed()) {
			// fnWriteSteps("Pass", "SearchIcon is Enabled or Displyed");
		} else {
			// fnWriteSteps("Fail", "SearchIcon is Not Enabled or Displyed");
		}
		if (SearchCloseIcon.isEnabled() && SearchCloseIcon.isDisplayed()) {
			// fnWriteSteps("Pass", "Search Close Icon is Enabled or Displyed");
		} else {
			// fnWriteSteps("Fail", "Search Close Icon is Not Enabled or Displyed");
		}
		if (btn_Refresh.isEnabled() && btn_Refresh.isDisplayed()) {
			// fnWriteSteps("Pass", "Refresh Button is Enabled or Displyed");
		} else {
			// fnWriteSteps("Fail", "Refresh Button is Not Enabled or Displyed");
		}
		if (btn_MenuFilteres.isEnabled() && btn_MenuExport.isDisplayed()) {
			// fnWriteSteps("Pass", "Menu Filter is Enabled or Displyed");
		} else {
			// fnWriteSteps("Fail", "Menu Filter is Not Enabled or Displyed");
		}
		if (btn_Settings.isEnabled() && btn_Settings.isDisplayed()) {
			// fnWriteSteps("Pass", "Settingsr is Enabled or Displyed");
		} else {
			// fnWriteSteps("Fail", "Settings is Not Enabled or Displyed");
		}
	}

	/* This method is used for checking Product is saved in the grid or not */
	public boolean fn_Check_Validation_Record_SavedOrNot(String strCategory, String strProductCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;

		System.out.println("Product page is open");
		GenericMethods.fnwait(5);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(2);
		System.out.println("Searching products by category");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilteres, 4);
		btn_MenuFilteres.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 4);
		btn_ShowAll.click();
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strProductCode);
		GenericMethods.fnwait(5);
		System.out.println("Searching for an Webelement to expand the category grouping");
		WebElement Tableimg = DriverManager.getWebDriver().findElement(By
				.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']/tbody/tr[2]/td[1]/img"));
		GenericMethods.fnwait(5);
		System.out.println("clicking on img");
		Tableimg.click();
		System.out.println("cliked  img");
		System.out.println("Searching the webElement in child table");
		GenericMethods.fnwait(5);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr//td[3]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			WebElement ele = tableRows.get(i);
			GenericMethods.fn_Scroll_Web_Page(ele);
			if (tableRows.get(i).getText().trim().contains(strProductCode.trim())) {
				ActualResult = true;
				tableRows.get(i).click();
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
	}
	
	
	
	
	/* This method is used for Product deletion */
	public boolean fn_NewDelete_Record(String strCategory, String strProductCode) {
		GenericMethods.fnwait(4);
		boolean ActualResult = false;
		System.out.println("Product page is open");
		GenericMethods.fnwait(4);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(5);
		System.out.println("Searching products by category");
		btn_MenuFilteres.click();
		btn_ShowAll.click();
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCategory);
		GenericMethods.fnwait(5);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the category grouping");
		WebElement Tableimg = DriverManager.getWebDriver().findElement(By
				.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']/tbody/tr[2]/td[1]/img"));
		GenericMethods.fnwait(5);
		System.out.println("clicking on img");
		Tableimg.click();
		System.out.println("cliked  img");
		GenericMethods.fnwait(5);
		System.out.println("Searching the webElement in child table");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strProductCode);
		WebElement ele = DriverManager.getWebDriver().findElement(By.xpath("//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXDataRow1']"));
		((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView(true);", ele);
//		Actions act=new Actions(BrowserDriver);
//		act.doubleClick(ele).build().perform();
		//((JavascriptExecutor) BrowserDriver).executeScript("arguments[0].dispatchEvent(new MouseEvent('dblclick', {bubbles:true}));", ele);
		Actions act = new Actions(DriverManager.getWebDriver());
		act.moveToElement(ele).click().perform();
		GenericMethods.fnwait(4);
		
		GenericMethods.fn_ConditionalWaitForElement("web", deleteIcon, 20);
		GenericMethods.fn_WebElement_Highlight("web", deleteIcon);
		deleteIcon.click();
		GenericMethods.fn_ConditionalWaitForElement("web", btn_DeleteYes, 20);
		GenericMethods.fn_WebElement_Highlight("web", btn_DeleteYes);
		btn_DeleteYes.click();
		return ActualResult = true;
	
	}

	/* This method is used for Product deletion */
	public boolean fn_Delete_Record(String strCategory, String strProductCode) {
		GenericMethods.fnwait(4);
		boolean ActualResult = false;
		System.out.println("Product page is open");
		GenericMethods.fnwait(4);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(5);
		System.out.println("Searching products by category");
		btn_MenuFilteres.click();
		btn_ShowAll.click();
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCategory);
		GenericMethods.fnwait(5);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the category grouping");
		WebElement Tableimg = DriverManager.getWebDriver().findElement(By
				.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']/tbody/tr[2]/td[1]/img"));
		GenericMethods.fnwait(5);
		System.out.println("clicking on img");
		Tableimg.click();
		System.out.println("cliked  img");
		GenericMethods.fnwait(5);
		System.out.println("Searching the webElement in child table");
		GenericMethods.fnwait(5);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr//td[3]"));
		GenericMethods.fnwait(5);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strProductCode)) {
				ActualResult = true;
				tableRows.get(i).click();
				GenericMethods.fnwait(4);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//div[@id='body_parentCallbackPanel_ParentGrid_ctl00_btnDelete_CD']"))
						.click();
				GenericMethods.fnwait(4);
				btn_DeleteYes.click();
				break;
			}
		}
		return ActualResult;

	}

	/* This method is used for Product Edit */
	/*
	 * public boolean fn_Check_Validation_EditRecord(String strCategory, String
	 * strProductCode) { boolean ActualResult = false; try {
	 * System.out.println("Product page is open"); GenericMethods.fnwait(2);
	 * 
	 * System.out.println("Switching inside frame");
	 * DriverManager.getWebDriver().switchTo().frame("INV_Products");
	 * System.out.println("Switched inside frame");
	 * 
	 * GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilteres, 10);
	 * btn_MenuFilteres.click();
	 * 
	 * GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
	 * btn_ShowAll.click();
	 * 
	 * System.out.println("Searching products by category");
	 * GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCategory);
	 * GenericMethods.fnwait(5);
	 * 
	 * System.out.println("Expanding category grouping"); WebElement Tableimg =
	 * DriverManager.getWebDriver().findElement( By.xpath(
	 * "//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']/tbody/tr[2]/td[1]/img")
	 * ); Tableimg.click(); GenericMethods.fnwait(3);
	 * 
	 * System.out.println("Searching the product in child table"); List<WebElement>
	 * tableRows = DriverManager.getWebDriver().findElements( By.xpath(
	 * "//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr//td[3]")
	 * );
	 * 
	 * WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(),
	 * Duration.ofSeconds(10));
	 * 
	 * for (int i = 1; i < tableRows.size(); i++) { String cellText =
	 * tableRows.get(i).getText().trim(); System.out.println("Row value: " +
	 * cellText);
	 * 
	 * if (cellText.equals(strProductCode)) { ActualResult = true; WebElement
	 * targetCell = tableRows.get(i);
	 * 
	 * wait.until(ExpectedConditions.elementToBeClickable(targetCell));
	 * ((JavascriptExecutor) DriverManager.getWebDriver()).executeScript(
	 * "arguments[0].scrollIntoView(true);", tableRows.get(i)); Actions actions =
	 * new Actions(DriverManager.getWebDriver());
	 * actions.moveToElement(targetCell).doubleClick(targetCell).perform();
	 * 
	 * System.out.println("Double-clicked on: " + cellText); break; } }
	 * 
	 * } catch (Exception e) {
	 * System.out.println("Exception in fn_Check_Validation_EditRecord: " +
	 * e.getMessage()); ActualResult = false; } return ActualResult; }
	 */

	// why below method is not double clicking the option
	public boolean fn_Check_Validation_EditRecord(String strCategory, String strProductCode) {
		boolean ActualResult = false;
		System.out.println("Product page is open");
		GenericMethods.fnwait(2);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(2);
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilteres, 10);
		btn_MenuFilteres.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
		btn_ShowAll.click();
		System.out.println("Searching products by category");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCategory);
		GenericMethods.fnwait(5);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the category grouping");
		WebElement Tableimg = DriverManager.getWebDriver().findElement(By
				.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']/tbody/tr[2]/td[1]/img"));
		GenericMethods.fnwait(3);
		System.out.println("clicking on img");
		Tableimg.click();
		System.out.println("clicked  img");
		GenericMethods.fnwait(3);
		System.out.println("Searching the webElement in child table");
		GenericMethods.fnwait(5);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr//td[3]"));
		GenericMethods.fnwait(10);
		System.out.println("webElementis found");
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strProductCode)) {
				ActualResult = true;
				Actions Web_Action = new Actions(DriverManager.getWebDriver());
				// .doubleClick(tableRows.get(i));
				// Web_Action.build().perform();
				Web_Action.moveToElement(tableRows.get(i)).doubleClick().perform();
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
	}

	public void fn_Check_Validation_NewEditRecord(String strCategory, String strProductCode) {
		// boolean ActualResult = false;
		System.out.println("Product page is open");
		GenericMethods.fnwait(2);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(2);
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilteres, 10);
		btn_MenuFilteres.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
		btn_ShowAll.click();
		System.out.println("Searching products by category");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCategory);
		GenericMethods.fnwait(5);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the category grouping");
		WebElement Tableimg = DriverManager.getWebDriver().findElement(By
				.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']/tbody/tr[2]/td[1]/img"));
		GenericMethods.fnwait(3);
		System.out.println("clicking on img");
		Tableimg.click();
		System.out.println("clicked  img");
		GenericMethods.fnwait(3);
		System.out.println("Searching the webElement in child table");
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strProductCode);

		// WebElement ele =
		// DriverManager.getWebDriver().findElement(By.xpath("//span[text()='"+strProductCode+"']"));
		WebElement ele = DriverManager.getWebDriver()
				.findElement(By.xpath("//tr[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXDataRow1']"));
		((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView(true);", ele);
//	Actions act=new Actions(DriverManager.getWebDriver());
//	act.doubleClick(ele).build().perform();
		// ((JavascriptExecutor)
		// DriverManager.getWebDriver()).executeScript("arguments[0].dispatchEvent(new
		// MouseEvent('dblclick', {bubbles:true}));", ele);
		Actions act = new Actions(DriverManager.getWebDriver());
		act.moveToElement(ele).click().pause(Duration.ofMillis(500)).doubleClick(ele).perform();

	}

	public void fn_Check_Validation_EditRecordnew(String strCategory, String strProductCode) {
		// boolean ActualResult = false;
		try {
			System.out.println("Product page is open");
			GenericMethods.fnwait(2);

			System.out.println("Switching inside frame");
			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			System.out.println("Switched inside frame");

			GenericMethods.fn_ConditionalWaitForElement("Web", btn_MenuFilteres, 10);
			btn_MenuFilteres.click();

			GenericMethods.fn_ConditionalWaitForElement("Web", btn_ShowAll, 10);
			btn_ShowAll.click();

			System.out.println("Searching products by category");
			GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCategory);
			GenericMethods.fnwait(5);

			System.out.println("Expanding category grouping");
			WebElement Tableimg = DriverManager.getWebDriver().findElement(By.xpath(
					"//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']/tbody/tr[2]/td[1]/img"));
			Tableimg.click();
			GenericMethods.fnwait(3);

			System.out.println("Searching the product in child table");

			List<WebElement> checkbox = DriverManager.getWebDriver().findElements(By.xpath("//div[text()='"
					+ strProductCode
					+ "']/ancestor::tr[@class='dxgvDataRow_MetropolisCustom']//span[@class='dxWeb_edtCheckBoxUnchecked_MetropolisCustom dxICheckBox_MetropolisCustom dxichSys dx-not-acc']"));

			for (WebElement ele : checkbox) {
				if (ele.getText().equalsIgnoreCase(strProductCode)) {
					System.out.println(ele.getText());
					ele.click();
					BaseTest.getLogger(getClass()).info("product code found");
				} else {
					BaseTest.getLogger(getClass()).error("product code not found");
				}
			}
			GenericMethods.fn_ConditionalWaitForElement("web", editIcon, 20);
			GenericMethods.fn_WebElement_Highlight("web", editIcon);
			editIcon.click();
			BaseTest.getLogger(getClass()).info("edit iocn clicked successfully");

		} catch (Exception e) {
			BaseTest.getLogger(getClass()).error("Failded to edit product code");
		}

	}

	public void selectProductCreationOption(String optionName) {

		try {

			// By productLocator =
			// By.xpath("//div[normalize-space(text())='"+optionName+"']");//Add Product
			By productLocator = By.xpath("//span[text()='" + optionName + "']");
			GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(),
					DriverManager.getWebDriver().findElement(productLocator), 20);

			WebElement ele = DriverManager.getWebDriver().findElement(productLocator);
			ele.click();

		} catch (Exception e) {

			throw e;

		}

	}

	/* This method is used for Checking Mandatory field validation */
	public boolean fn_Check_Product_Creation_Mandatory_Field_Category(String option) {
		boolean Webelement = false;
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a franme to click on add button");
		fn_Click_On_Add_New_Button();
		GenericMethods.fnwait(5);
		System.out.println("add button clicked");
		selectProductCreationOption(option);// Add Product

		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a subfranme to click on add button");
		GenericMethods.fn_WebElement_Highlight("Web", ddl_Category);
		GenericMethods.fnwait(2);
		System.out.println();
		if (ddl_Category.isDisplayed() && ddl_Category.isEnabled()) {
			System.out.println("Category code is displyed or Enabled");
			// fnWriteSteps("Pass", "Category code is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Category code is not displyed or Enabled");
			// fnWriteSteps("Fail", "Category code is not displyed or Enabled");
		}
		if (ddl_ProductType.isDisplayed() && ddl_ProductType.isEnabled()) {
			System.out.println("Product Type  is displyed or Enabled");
			// fnWriteSteps("Pass", "Product Type is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			// fnWriteSteps("Fail", "Product Type is not displyed or Enabled");
			System.out.println("Product Type  is not displyed or Enabled");
		}
		if (Txt_ProductCode.isDisplayed() && Txt_ProductCode.isEnabled()) {
			System.out.println("ProductCode is displyed or Enabled");
			// fnWriteSteps("Pass", "ProductCode is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			// fnWriteSteps("Fail", "ProductCode is not displyed or Enabled");
			System.out.println("ProductCode is not displyed or Enabled");
		}
		if (txt_ProductName.isDisplayed() && txt_ProductName.isEnabled()) {
			System.out.println("ProductName is displyed or Enabled");
			// fnWriteSteps("Pass", "ProductName is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			// fnWriteSteps("Fail", "ProductName is not displyed or Enabled");
			System.out.println("ProductName is not displyed or Enabled");
		}
		if (txt_UnitCode.isDisplayed() && txt_UnitCode.isEnabled()) {
			// fnWriteSteps("Fail", "Unit is displyed or Enabled");
			System.out.println("Unit is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			// fnWriteSteps("Fail", "Unit is not displyed or Enabled");
			System.out.println("Unit is not displyed or Enabled");
		}
		if (txt_DefaultPrice.isDisplayed() && txt_DefaultPrice.isEnabled()) {
			System.out.println("Default Price is displyed or Enabled");
			// fnWriteSteps("Pass", "Default Price is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			// fnWriteSteps("Fail", "Default Price is not displyed or Enabled");
			System.out.println("Default Price is not displyed or Enabled");
		}
		if (txt_ValuationMethod.isDisplayed() && txt_ValuationMethod.isEnabled()) {
			System.out.println("Valuation Method  is displyed or Enabled");
			// fnWriteSteps("Pass", "Valuation Method is displyed or Enabled");
			Webelement = true;
		} else {
			Webelement = false;
			System.out.println("Valuation Method  is not displyed or Enabled");
			// fnWriteSteps("Fail", "Valuation Method is not displyed or Enabled");
		}
		fn_Click_On_CloseButton();
		DriverManager.getWebDriver().switchTo().defaultContent();
		return Webelement;
	}

	/* This method is used for editing sales price record */
	public boolean fn_Edit_Record_SalesPrice_Grid(String strPriceCatalogName) {
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		List<WebElement> tableSalesPrice = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='grid_SalesPrice']//tbody//tr//td[6]"));
		for (int i = 1; i < tableSalesPrice.size(); i++) {
			if (tableSalesPrice.get(i).getText().trim().equals((strPriceCatalogName).trim())) {
				System.out.println(tableSalesPrice.get(i));
//				DriverManager.getWebDriver()
//						.findElement(
//								By.xpath("//table[@id='grid_SalesPrice']//tbody//tr[" + (i + 1) + "]//td[15]//img[1]"))
//						.click();
				tableSalesPrice.get(i).click();
				WebElement ele = DriverManager.getWebDriver().findElement(
						By.xpath("//td[normalize-space(@title)='" + strPriceCatalogName + "']/ancestor::tr//img[1]"));
				GenericMethods.fn_ConditionalWaitForElement("web", ele, 20);
				ele.click();
				ActualResult = true;
				if (ActualResult = true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;

	}

	public boolean create_Sales_Price_For_VarientMaster(int a) {
		System.out.println("my varient");
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		String price = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", a, 1);
		List<WebElement> tableSalesPrice = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='grid_SalesPrice']//tbody//tr//td[7]"));
		for (int i = 1; i < tableSalesPrice.size(); i++) {
			// if
			// (tableSalesPrice.get(i).getText().trim().equals((strPriceCatalogName).trim()))
			// {

			System.out.println(tableSalesPrice.get(i));
//			DriverManager.getWebDriver()
//					.findElement(By.xpath("//table[@id='grid_SalesPrice']//tbody//tr[" + (i + 1) + "]//td[16]//img[1]"))
//					.click();
			WebElement cell = DriverManager.getWebDriver()
					.findElements(By.xpath("//table[@id='grid_SalesPrice']//tbody//tr//td[7]")).get(i);
			// ((JavascriptExecutor)
			// DriverManager.getWebDriver()).executeScript("arguments[0].click();", cell);
			// Move to element, wait, then double click
			((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView(true);",
					cell);

			Actions actions = new Actions(DriverManager.getWebDriver());
			actions.moveToElement(cell).click(cell).pause(Duration.ofSeconds(1)) // pause before double-click
					.doubleClick(cell).perform();
			GenericMethods.fnwait(4);
			txt_UnitPrice.clear();
			GenericMethods.fnwait(4);
			txt_UnitPrice.sendKeys(price + i);
			System.out.println(price + i);
			GenericMethods.fnwait(4);
			btn_GridAdd.click();
			GenericMethods.fnwait(4);
			ActualResult = true;

		}
		// }
		return ActualResult;

	}

	public boolean create_Purchase_Price_For_VarientMaster(int a) {
		System.out.println("my varient");
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		String price = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", a, 1);
		List<WebElement> tableSalesPrice = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='grid_CostPrice']//tbody//tr//td[7]"));
		for (int i = 1; i < tableSalesPrice.size(); i++) {
			// if
			// (tableSalesPrice.get(i).getText().trim().equals((strPriceCatalogName).trim()))
			// {
			System.out.println(tableSalesPrice.get(i));
//			DriverManager.getWebDriver()
//					.findElement(By.xpath("//table[@id='grid_CostPrice']//tbody//tr[" + (i + 1) + "]//td[16]//img[1]"))
//					.click();

			WebElement cell = DriverManager.getWebDriver()
					.findElements(By.xpath("//table[@id='grid_CostPrice']//tbody//tr//td[7]")).get(i);
			// ((JavascriptExecutor)
			// DriverManager.getWebDriver()).executeScript("arguments[0].click();", cell);
			// Move to element, wait, then double click
			((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView(true);",
					cell);

			Actions actions = new Actions(DriverManager.getWebDriver());
			actions.moveToElement(cell).click(cell).pause(Duration.ofSeconds(1)) // pause before double-click
					.doubleClick(cell).perform();

			GenericMethods.fnwait(4);
			txt_UnitPrice.clear();
			GenericMethods.fnwait(4);
			txt_UnitPrice.sendKeys(price + i);
			System.out.println(price + i);
			GenericMethods.fnwait(4);
			btn_GridAdd.click();
			GenericMethods.fnwait(4);
			ActualResult = true;

		}
		// }
		return ActualResult;

	}

	/* This method is used for editing purchase price record */
	public boolean fn_Edit_Record_PurchasePrice_Grid(String strPriceCatalogName) {
		GenericMethods.fnwait(5);
		boolean ActualResult = false;
		List<WebElement> tableSalesPrice = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='grid_CostPrice']//tbody//tr//td[6]"));
		for (int i = 1; i < tableSalesPrice.size(); i++) {
			if (tableSalesPrice.get(i).getText().trim().equals((strPriceCatalogName).trim())) {
				System.out.println(tableSalesPrice.get(i));
				DriverManager.getWebDriver()
						.findElement(
								By.xpath("//table[@id='grid_CostPrice']//tbody//tr[" + (i + 1) + "]//td[15]//img[1]"))
						.click();
				BaseTest.getLogger(getClass()).info("Finding..");
				ActualResult = true;
				if (ActualResult = true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;

	}

	/* This method is used for Checking Existing product */
	public String fn_Check_ExistingProductCode(String strProductType, String strCategory, String strProductCode,
			String strProductName, String strUnitCode, String strDefaultPrice, String strValuationMethod,
			String option) {
		String ErrorMsg = "";
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a franme to click on add button");
		fn_Click_On_Add_New_Button();
		selectProductCreationOption(option);
		GenericMethods.fnwait(5);
		System.out.println("add button clicked");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a subfranme to click on add button");
		GenericMethods.fnwait(5);
		System.out.println("---Product Type Category--");
		if (strProductType != null) {
			GenericMethods.fnwait(2);
			GenericMethods.fn_SetDropdownBoxValue(ddl_ProductType, strProductType);
			GenericMethods.fnwait(2);
			System.out.println("---Product type send keys  are Entered---");
		}
		if (strCategory != null) {
			System.out.println("---Entering Category--");
			GenericMethods.fn_ConditionalWaitForElement("web", ddl_Category, 5);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Category, strCategory);
			System.out.println("---Category  send keys  are Entered---");
		}

		if (strProductCode != "") {
			System.out.println("---Entering ProductCode --");
			GenericMethods.fn_SetTextBoxValue(Txt_ProductCode, strProductCode);
			System.out.println("---Product codet send keys  are Entered---");
		}
		// TakeScreenshots.fn_take_Screenshot_Web("ExistingProductCreation");

		if (strProductName != null) {
			System.out.println("---Entering ProductName --");
			GenericMethods.fn_SetTextBoxValue(txt_ProductName, strProductName);
			System.out.println("---Product Name send keys  are Entered---");
		}

		if (btn_ErrorMsg.isDisplayed()) {
			System.out.println("Errormessage is displyed");
			System.out.println(btn_ErrorMsg.getText());
			ErrorMsg = btn_ErrorMsg.getText();
		}
		GenericMethods.fnwait(5);
		fn_Click_On_SaveButton();
		GenericMethods.fnwait(3);

		GenericMethods.fnwait(5);
		fn_Click_On_CloseButton();
		return ErrorMsg;

	}

	public String fn_Check_ExistingProductCodenew(String strProductType, String strCategory, String strProductCode,
			String strProductName, String strUnitCode, String strDefaultPrice, String strValuationMethod,
			String option) {
		String ErrorMsg = "";
		DriverManager.getWebDriver().switchTo().frame("INV_Products");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a frame to click on add button");
		fn_Click_On_Add_New_Button();
		selectProductCreationOption(option);
		GenericMethods.fnwait(5);
		System.out.println("add button clicked");
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		GenericMethods.fnwait(2);
		System.out.println("Moved inside a subframe to click on add button");

// Product Type
		if (strProductType != null) {
			GenericMethods.fnwait(2);
			GenericMethods.fn_SetDropdownBoxValue(ddl_ProductType, strProductType);
			System.out.println("---Product type send keys are Entered---");
		}

// Category
		if (strCategory != null) {
			System.out.println("---Entering Category--");
			GenericMethods.fn_ConditionalWaitForElement("web", ddl_Category, 5);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Category, strCategory);
			System.out.println("---Category send keys are Entered---");
		}

// Product Code
		if (strProductCode != null && !strProductCode.isEmpty()) {
			System.out.println("---Entering ProductCode --");
			GenericMethods.fn_SetTextBoxValue(Txt_ProductCode, strProductCode);
			System.out.println("---Product code send keys are Entered---");
		}

//product Name
		if (strProductName != null) {
			System.out.println("---Entering ProductName --");
			GenericMethods.fn_SetTextBoxValue(txt_ProductName, strProductName);
			System.out.println("---Product Name send keys  are Entered---");
		}

// Screenshot after entering code
		// TakeScreenshots.fn_take_Screenshot_Web("ExistingProductCreation");

// Check for error popup
		try {
			if (btn_ErrorMsg.isDisplayed()) {
				System.out.println("Error message is displayed");
				ErrorMsg = btn_ErrorMsg.getText();
				System.out.println(ErrorMsg);
				return ErrorMsg; // ✅ Test Passed (popup found)
			}
		} catch (Exception e) {
			System.out.println("No error popup displayed");
		}

// ❌ Fail the script if popup is not displayed
		Assert.fail("Expected error popup was NOT displayed after entering duplicate Product Code.");

		return ErrorMsg; // won't reach here if Assert.fail triggers
	}

	/* This method is used for Checking product code is editable or not */
	public boolean fn_Modifly_Product_Code(String strCategory, String strProductCode) {
		boolean Result = true;
		GenericMethods.fnwait(5);
		if (Txt_ProductCode.isDisplayed() && Txt_ProductCode.isEnabled()) {
			Result = false;
		}

		return Result;
	}

	/* This method is used for Checking UnitPrice and sales price functionality */
	public String fn_Checking_Max_UnitPriceAndSalesPrice(String strSalesPriceCatalogName,
			String strSalesMaximumRetailPrice, String strSalesUnitPrice, String strPurchasePriceCatalogName,
			String strPurchaseMaximumRetailPrice, String strPurchaseSalesUnitPrice) {
		String PriceErrorMsg = null;

		if (strSalesPriceCatalogName != null) {
			GenericMethods.fnwait(2);
			System.out.println("Div Img For");

			div_SalesPrice.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			fn_Edit_Record_SalesPrice_Grid(strSalesPriceCatalogName);
			if (strSalesMaximumRetailPrice != null) {
				GenericMethods.fnwait(2);
				System.out.println("Entering maximum retail price");
				GenericMethods.fn_SetTextBoxValue(txt_MRPPrice, strSalesMaximumRetailPrice);
				System.out.println("Enetered sales MRP Price");
			}
			if (strSalesUnitPrice != null) {
				GenericMethods.fnwait(2);
				System.out.println("Entering unit price");
				GenericMethods.fn_SetTextBoxValue(txt_UnitPrice, strSalesUnitPrice);
				System.out.println("Enetered unit Price");
			}
			GenericMethods.fnwait(2);
			btn_GridAdd.click();
			GenericMethods.fnwait(3);
			PriceErrorMsg = ErrorMsgUnitPrice.getText();
			System.out.println("-------------------");
			System.out.println(PriceErrorMsg);
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().switchTo().defaultContent();
		}
		GenericMethods.fnwait(8);
		if (strPurchasePriceCatalogName != null) {

			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			GenericMethods.fnwait(5);
			div_CostPrice.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			System.out.println(strPurchasePriceCatalogName);
			boolean actual = fn_Edit_Record_PurchasePrice_Grid(strPurchasePriceCatalogName);
			System.out.println(actual);
			GenericMethods.fnwait(2);
			if (strSalesMaximumRetailPrice != null) {
				GenericMethods.fnwait(2);
				System.out.println("Entering maximum retail price");
				GenericMethods.fn_SetTextBoxValue(txt_MRPPrice, strPurchaseMaximumRetailPrice);
				System.out.println("Enetered sales MRP Price");
			}
			if (strPurchaseSalesUnitPrice != null) {

				System.out.println("Entering unit price");
				GenericMethods.fnwait(4);
				GenericMethods.fn_SetTextBoxValue(txt_UnitPrice, strPurchaseSalesUnitPrice);
				System.out.println("Enetered unit Price");
			}

			btn_GridAdd.click();
			GenericMethods.fnwait(2);
			System.out.println("-------------------");
			PriceErrorMsg = ErrorMsgUnitPrice.getText();
			System.out.println(PriceErrorMsg);
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().switchTo().defaultContent();
			DriverManager.getWebDriver().switchTo().defaultContent();
		}
		return PriceErrorMsg;
	}

	public void fn_Create_ProductWithMandatoryDetails(String strProductType, String strCategory, String strProductCode,
			String strProductName, String strUnitCode, String strDefaultPrice, String strEditValue) {
		GenericMethods.fnwait(5);
		System.out.println("---Product Type Category--");
		if (strProductType != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", ddl_ProductType, 10);
				GenericMethods.fn_SetDropdownBoxValue(ddl_ProductType, strProductType);
				System.out.println("---Product type send keys  are Entered---");
			}
		}
		if (strCategory != null) {

			GenericMethods.fn_ConditionalWaitForElement("web", ddl_Category, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Category, strCategory);
			System.out.println("---Category  send keys  are Entered---");
		}
		if (strProductCode != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", Txt_ProductCode, 10);
				GenericMethods.fn_SetTextBoxValue(Txt_ProductCode, strProductCode);
				System.out.println("---Product codet send keys  are Entered---");
			}
		}
		if (strProductName != null) {
			System.out.println("---Entering ProductName --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ProductName, strProductName);
			System.out.println("---Product Name send keys  are Entered---");
		}
		if (strUnitCode != null) {
			System.out.println(strUnitCode);
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitCode, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_UnitCode, strUnitCode);
			System.out.println("---Unit code  keys  are Entered---");
		}
		if (strDefaultPrice != null) {
			System.out.println("---Entering Default Price --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DefaultPrice, 10);
			GenericMethods.fn_SetTextBoxValue(txt_DefaultPrice, strDefaultPrice);
			System.out.println("---DefaultPrice type send keys  are Entered----");
		}

		GenericMethods.fnwait(5);
		fn_Click_On_SaveButton();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();
	}

	public void fn_Create_inActiveProductWithMandatoryDetails(String strProductType, String strCategory,
			String strProductCode, String strProductName, String strUnitCode, String strDefaultPrice,
			String strEditValue, String strActive) {
		GenericMethods.fnwait(5);
		System.out.println("---Product Type Category--");
		if (strProductType != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", ddl_ProductType, 10);
				GenericMethods.fn_SetDropdownBoxValue(ddl_ProductType, strProductType);
				System.out.println("---Product type send keys  are Entered---");
			}
		}
		if (strCategory != null) {

			GenericMethods.fn_ConditionalWaitForElement("web", ddl_Category, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Category, strCategory);
			System.out.println("---Category  send keys  are Entered---");
		}
		if (strProductCode != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", Txt_ProductCode, 10);
				GenericMethods.fn_SetTextBoxValue(Txt_ProductCode, strProductCode);
				System.out.println("---Product codet send keys  are Entered---");
			}
		}
		if (strProductName != null) {
			System.out.println("---Entering ProductName --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ProductName, strProductName);
			System.out.println("---Product Name send keys  are Entered---");
		}
		if (strUnitCode != null) {
			System.out.println(strUnitCode);
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitCode, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_UnitCode, strUnitCode);
			System.out.println("---Unit code  keys  are Entered---");
		}
		if (strDefaultPrice != null) {
			System.out.println("---Entering Default Price --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DefaultPrice, 10);
			GenericMethods.fn_SetTextBoxValue(txt_DefaultPrice, strDefaultPrice);
			System.out.println("---DefaultPrice type send keys  are Entered----");
		}

		if (strActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_Active, 10);
			GenericMethods.fn_Check_CheckBox(check_Active, strActive);
		}

		GenericMethods.fnwait(5);
		fn_Click_On_SaveButton();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();
	}
	
	
	public void selectVariantOptions(String ProductVariants) {
		String var = ProductVariants.trim();
		By locator = By.xpath("//p[text()='"+var+"' and @class='lookupHeader']");
		//By locator = By.xpath("//p[contains(text(),'"+var+"') and @class='lookupHeader']");
		GenericMethods.fn_ConditionalWaitForElement("web", DriverManager.getWebDriver().findElement(locator), 20);
		DriverManager.getWebDriver().findElement(locator).click();
		
		//((JavascriptExecutor)DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", ele);
//		try {
//			ele.click();
//	    } catch (Exception e) {
//	        ((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].click();", ele);
//	    }
	}
	
	
	
	

//	public void selectVariantOptions(String ProductVariants) {
//		String var = ProductVariants.trim();
//		By locator = By.xpath("//p[contains(text(),'"+var+"') and @class='lookupHeader']");
//		GenericMethods.fn_ConditionalWaitForElement("web", DriverManager.getWebDriver().findElement(locator), 20);
//		WebElement ele = DriverManager.getWebDriver().findElement(locator);
//		((JavascriptExecutor)DriverManager.getWebDriver()).executeScript("arguments[0].scrollIntoView({block: 'center'});", ele);
//		try {
//			ele.click();
//	    } catch (Exception e) {
//	        ((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].click();", ele);
//	    }
//	}
	
//	public void selectVariantOptions(String productVariant) {
//	    WebDriver driver = DriverManager.getWebDriver();
//	    String var = productVariant.trim();
//	    JavascriptExecutor js = (JavascriptExecutor) driver;
//
//	    By popupLocator = By.xpath("//ul[contains(@class,'ui-autocomplete')]");
//	    By optionLocator = By.xpath("//p[contains(text(),'" + var + "') and contains(@class,'lookupHeader')]");
//
//	    // Wait for the dropdown list to appear
//	    GenericMethods.fn_ConditionalWaitForElement("web", driver.findElement(popupLocator), 15);
//
//	    WebElement popup = driver.findElement(popupLocator);
//
//	    boolean isFound = false;
//	    int maxScrolls = 15; // adjust if your list is longer
//
//	    for (int i = 0; i < maxScrolls; i++) {
//	        try {
//	            WebElement option = driver.findElement(optionLocator);
//	            js.executeScript("arguments[0].scrollIntoView({block:'center'});", option);
//	            js.executeScript("arguments[0].click();", option);
//	            isFound = true;
//	            break;
//	        } catch (NoSuchElementException e) {
//	            // scroll the popup list by some pixels to load next items
//	            js.executeScript("arguments[0].scrollTop = arguments[0].scrollTop + 200;", popup);
//	            try { Thread.sleep(300); } catch (InterruptedException ex) { }
//	        }
//	    }
//
//	    if (!isFound) {
//	        throw new RuntimeException("Option '" + var + "' not found in variant list even after scrolling.");
//	    }
//	}



	/*
	 * public void selectMultipleVariants(String variants) { By locator
	 * =By.cssSelector(".lookupHeader"); List<WebElement> ele =
	 * DriverManager.getWebDriver().findElements(locator); for (WebElement e : ele)
	 * { if(e.getText().contains(variants)) e.click(); }
	 * 
	 * }
	 */

	/*
	 * public void selectMultipleVariants(String variants) { // Locator for all
	 * dropdown options By locator = By.xpath("//p[@class='lookupHeader']");
	 * List<WebElement> ele = DriverManager.getWebDriver().findElements(locator);
	 * 
	 * for (WebElement e : ele) { String text = e.getText().trim();
	 * System.out.println("Found Variant: " + text); if
	 * (text.equalsIgnoreCase(variants)) { e.click(); break; // exit after clicking
	 * the match } } }
	 */

	public void selectMultipleVariants(String variants) {
		By locator = By.xpath("//p[@class='lookupHeader']");
		List<WebElement> ele = DriverManager.getWebDriver().findElements(locator);

		for (WebElement e : ele) {
			String text = e.getText().trim();
			System.out.println("Found Variant: " + text);
			if (text.equalsIgnoreCase(variants)) {
				((JavascriptExecutor) DriverManager.getWebDriver()).executeScript("arguments[0].click();", e);
				System.out.println("Clicked Variant with JS: " + text);
				break;
			}
		}
	}

	// Modified by MANJUNA-18-09-2020
	// added ProcurementMethod drop down value
	// modified all @test methods in test class
	public void fn_My_ProductCreation(String strProductType, String strCategory, String strProductCode,
			String strProductName, String strUnitCode, String strDefaultPrice, String strDepaertment,
			String strBrandName, String strDescription, String strBatchAndSerialNumber, String strProcurementMethod,
			String strValuationMethod, String strDefaultDiscountRule, String strActive, String strReturnAllowed,
			String strNegativeStock, String strPurchaseItems, String strSalesItems, String strApplicableAllBramches,
			String strHSNCode, String strEditValue, String strImgType, String strImgPath, String strBarCodevalue,
			String strBarCode, String strAlias, String strProductAliasLanguage, String strProductAliasName,
			String strSalesPrice, String strSalesPriceCatalogName, String strSalesMaximumRetailPrice,
			String strSalesUnitPrice, String strSalesDiscountName, String strSalesTaxGroupName,
			String strSalesTaxInclusive, String strSalesFixedPrice, String strPurchasePrice,
			String strPurchasePriceCatalogName, String strPurchaseMaximumRetailPrice, String strPurchaseSalesUnitPrice,
			String strPurchaseDiscountName, String strPurchaseTaxGroupName, String strPurchaseTaxInclusive,
			String strPurchaseFixedPrice, String strProductVariants, String ProductVariants) {
		GenericMethods.fnwait(5);
		System.out.println("---Product Type Category--");
		if (strProductType != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", ddl_ProductType, 10);
				GenericMethods.fn_SetDropdownBoxValue(ddl_ProductType, strProductType);
				System.out.println("---Product type send keys  are Entered---");
			}
		}
		if (strCategory != null) {

			GenericMethods.fn_ConditionalWaitForElement("web", ddl_Category, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Category, strCategory);
			System.out.println("---Category  send keys  are Entered---");
		}
		if (strProductCode != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", Txt_ProductCode, 10);
				GenericMethods.fn_SetTextBoxValue(Txt_ProductCode, strProductCode);
				System.out.println("---Product codet send keys  are Entered---");
			}
		}
		if (strProductName != null) {
			System.out.println("---Entering ProductName --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ProductName, strProductName);
			System.out.println("---Product Name send keys  are Entered---");
		}
		if (strUnitCode != null) {
			System.out.println(strUnitCode);
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitCode, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_UnitCode, strUnitCode);
			System.out.println("---Unit code  keys  are Entered---");
		}
		if (strDefaultPrice != null) {
			System.out.println("---Entering Default Price --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DefaultPrice, 10);
			GenericMethods.fn_SetTextBoxValue(txt_DefaultPrice, strDefaultPrice);
			System.out.println("---DefaultPrice type send keys  are Entered----");
		}
		if (strDepaertment != null) {
			System.out.println("---Entering Department --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Department, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Department, strDepaertment);
			System.out.println("---Deaparement code  keys  are Entered---");
		} else {
			txt_Department.clear();
		}
		if (strBrandName != null) {
			System.out.println("---Entering BrandName --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BrandName, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_BrandName, strBrandName);
			System.out.println("---BrandName code  keys  are Entered---");
		} else {
			txt_BrandName.clear();
		}
		if (strDescription != null) {
			System.out.println("---Entering Description --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			System.out.println("---Description code  keys  are Entered---");
		} else {
			txt_Description.clear();
		}
		if (strHSNCode != null) {
			System.out.println("---Entering HSN Code --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_HSNCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_HSNCode, strHSNCode);
			System.out.println("---HSNCode code  keys  are Entered---");
		} else {
			txt_HSNCode.clear();
		}
		if (strBatchAndSerialNumber != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductManaged, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_ProductManaged, strBatchAndSerialNumber);
		}

		if (strProcurementMethod != null) {
			System.out.println("---Entering Description --");
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_ProcurementMethod, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_ProcurementMethod, strProcurementMethod);
			System.out.println("Valuation Method send keys  are Entered");
		}
		if (strValuationMethod != null) {
			System.out.println("---Entering Description --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ValuationMethod, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_ValuationMethod, strValuationMethod);
			System.out.println("Valuation Method send keys  are Entered");
		}
		if (strDefaultDiscountRule != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DefaultDiscountRule, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_DefaultDiscountRule, strDefaultDiscountRule);
		}
		if (strReturnAllowed != null) {
			System.out.println("Checking Element for retrun allowed");
			GenericMethods.fn_ConditionalWaitForElement("Web", check_ReturnAllowed, 10);
			GenericMethods.fn_Check_CheckBox(check_ReturnAllowed, strReturnAllowed);
			System.out.println("Checking Element for retrun allowed_Done");
		}
		if (strActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_Active, 10);
			GenericMethods.fn_Check_CheckBox(check_Active, strActive);
		}
		if (strPurchaseItems != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_PurchaseItems, 10);
			GenericMethods.fn_Check_CheckBox(check_PurchaseItems, strPurchaseItems);
		}
		if (strSalesItems != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_SalesItems, 10);
			GenericMethods.fn_Check_CheckBox(check_SalesItems, strSalesItems);
		}
		if (strNegativeStock != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", Check_NegativeStock, 10);
			GenericMethods.fn_Check_CheckBox(Check_NegativeStock, strNegativeStock);
		}
		if (strApplicableAllBramches != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_ApplicableForAllBranch, 10);
			GenericMethods.fn_Check_CheckBox(check_ApplicableForAllBranch, strApplicableAllBramches);
		}

		GenericMethods.fnwait(5);
		fn_Click_On_SaveButton();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();
		switch (strImgType) {
		case "Product Images":
			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			GenericMethods.fn_ConditionalWaitForElement("Web", div_Product_img, 10);
			div_Product_img.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			System.out.println("Moved inside a franme to Adding Img");
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_ImgBrowse, 10);
			btn_ImgBrowse.click();
			GenericMethods.fnwait(2);
			if (strImgPath != null) {
				System.out.println("Uploading the product img Path");
				System.out.println(strImgPath);
				GenericMethods.fn_Verifly_UploadFile(strImgPath);
				GenericMethods.fnwait(7);
				System.out.println("Product img is uploaded");
			}
			btn_AddImg.click();
			GenericMethods.fnwait(5);
			fn_Click_On_SaveButton();
			DriverManager.getWebDriver().switchTo().defaultContent();
			break;

		}
		if (strProductVariants != null) {
			switch (strProductVariants) {
			case "Product Variants":
				DriverManager.getWebDriver().switchTo().frame("INV_Products");
				GenericMethods.fn_ConditionalWaitForElement("Web", div_ProductVariant, 10);
				div_ProductVariant.click();
				DriverManager.getWebDriver().switchTo().frame("ifrmContent");
				System.out.println("Moved inside a franme to Adding Img");

				if (ProductVariants != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", ddl_OptionValue, 20);
					// GenericMethods.select_Drop_Down_Value(ddl_OptionValue, ProductVariants);
					ddl_OptionValue.click();
					System.out.println("select variants option methos execution started");
					GenericMethods.fnwait(4);
					selectVariantOptions(ProductVariants);
					GenericMethods.fnwait(4);
					GenericMethods.fn_ConditionalWaitForElement("Web", btn_VarientAdd, 20);
					btn_VarientAdd.click();
				}

				GenericMethods.fnwait(5);
				fn_Click_On_SaveButton();
				DriverManager.getWebDriver().switchTo().defaultContent();
				break;

			}

		} else {
			System.out.println("Product Variants value is NULL → skipping variant handling.");
		}
		if (strProductVariants != null) {
			switch (strProductVariants) {
			case "VariantsMoreThanOneProduct":
				DriverManager.getWebDriver().switchTo().frame("INV_Products");
				GenericMethods.fn_ConditionalWaitForElement("Web", div_ProductVariant, 10);
				div_ProductVariant.click();
				DriverManager.getWebDriver().switchTo().frame("ifrmContent");
				System.out.println("Moved inside a franme to Adding Img");

				for (int i = 206; i <= 211; i++) {
					String ProductVariants1 = ExcelUtils
							.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", i, 0).trim()
							.replace("–", "-");
					// System.out.println(ProductVariants1);

					GenericMethods.fn_ConditionalWaitForElement("Web", ddl_OptionValue, 10);
					// GenericMethods.select_Drop_Down_Value(ddl_OptionValue, ProductVariants1);
					// GenericMethods.fnwait(4);
					ddl_OptionValue.click();
					GenericMethods.fnwait(4);
					// selectVariantOptions(ProductVariants1);
					selectMultipleVariants(ProductVariants1);
					GenericMethods.fnwait(4);
					GenericMethods.fn_ConditionalWaitForElement("Web", btn_VarientAdd, 20);

					btn_VarientAdd.click();
					GenericMethods.fnwait(4);

				}

				GenericMethods.fnwait(10);
				fn_Click_On_SaveButton();
				DriverManager.getWebDriver().switchTo().defaultContent();
				break;

			}
		} else {
			System.out.println("Product Variants value is NULL → skipping variant handling.");
		}
		if (strProductVariants != null) {
			switch (strProductVariants) {
			case "FourVarientProduct":
				DriverManager.getWebDriver().switchTo().frame("INV_Products");
				GenericMethods.fn_ConditionalWaitForElement("Web", div_ProductVariant, 10);
				div_ProductVariant.click();
				DriverManager.getWebDriver().switchTo().frame("ifrmContent");
				System.out.println("Moved inside a franme to Adding Img");

				for (int i = 206; i <= 209; i++) {
					String ProductVariants1 = ExcelUtils
							.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", i, 0).trim()
							.replace("–", "-");
					// System.out.println(ProductVariants1);

					GenericMethods.fn_ConditionalWaitForElement("Web", ddl_OptionValue, 10);
//				GenericMethods.select_Drop_Down_Value(ddl_OptionValue, ProductVariants1);
//				GenericMethods.fnwait(4);
					ddl_OptionValue.click();
					GenericMethods.fnwait(4);
					selectMultipleVariants(ProductVariants1);
					GenericMethods.fnwait(4);
					GenericMethods.fn_ConditionalWaitForElement("Web", btn_VarientAdd, 20);

					btn_VarientAdd.click();
					GenericMethods.fnwait(4);

				}

				GenericMethods.fnwait(5);
				fn_Click_On_SaveButton();
				DriverManager.getWebDriver().switchTo().defaultContent();
				break;

			}
		} else {
			System.out.println("Product Variants value is NULL → skipping variant handling.");
		}
		switch (strBarCodevalue) {
		case "BarCode":
			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			System.out.println("Clicking Bar Bar");
			GenericMethods.fnwait(5);
			div_BarCode.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BarCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BarCode, strBarCode);
			btn_GridAdd.click();
			GenericMethods.fnwait(2);
			fn_Click_On_SaveButton();
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().switchTo().defaultContent();
		}
		switch (strAlias) {
		case "AliasName":

			System.out.println("Moved toframe to click on Product Language");
			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			System.out.println("Clicking Product Language Bar");
			GenericMethods.fnwait(2);
			div_ProductAliasDetails.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductLanguage, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_ProductLanguage, strProductAliasLanguage);
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductAliasName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ProductAliasName, strProductAliasName);
			btn_GridAdd.click();
			GenericMethods.fnwait(2);
			fn_Click_On_SaveButton();
			DriverManager.getWebDriver().switchTo().defaultContent();
		}
		switch (strSalesPrice) {
		case "SalesPriceSave":

			if (strSalesPriceCatalogName != null) {
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver().switchTo().frame("INV_Products");
				System.out.println("Div Img For");
				div_SalesPrice.click();
				DriverManager.getWebDriver().switchTo().frame("ifrmContent");
				GenericMethods.fnwait(4);
				System.out.println("Entering sale price catalog name");
				GenericMethods.fn_SetDropdownBoxValue(txt_PriceCatalogName, strSalesPriceCatalogName);
				System.out.println("Entered sales price catalog name");
				if (strSalesMaximumRetailPrice != null) {
					try {
						// Wait until the element is present
						GenericMethods.fn_ConditionalWaitForElement("Web", txt_MRPPrice, 10);

						// Extra wait for popup overlay to disappear
						WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(10));
						wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("popupMessage_DXPWMB-1"))); // 🔴
																														// overlay
																														// div
																														// from
																														// your
																														// logs

						System.out.println("Entering maximum retail price");

						// Now safely set the value
						GenericMethods.fn_SetTextBoxValue(txt_MRPPrice, strSalesMaximumRetailPrice);

						System.out.println("Entered sales MRP Price");
					} catch (ElementClickInterceptedException e) {
						System.out.println("MRP field not clickable due to overlay, retrying with JS...");

						// Fallback: directly set value using JavaScript
						((JavascriptExecutor) DriverManager.getWebDriver()).executeScript(
								"arguments[0].value='" + strSalesMaximumRetailPrice + "';", txt_MRPPrice);
					}
				} else {
					txt_MRPPrice.clear();
				}

				if (strSalesUnitPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitPrice, 10);
					System.out.println("Entering unit price");
					GenericMethods.fn_SetTextBoxValue(txt_UnitPrice, strSalesUnitPrice);
					System.out.println("Enetered unit Price");
				}
				if (strSalesDiscountName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 10);
					System.out.println("Entering Discount price");
					GenericMethods.fn_SetDropdownBoxValue(txt_DiscountName, strSalesDiscountName);
					System.out.println("Enetered Discount Price");
				} else {
					txt_DiscountName.clear();
				}
				if (strSalesTaxGroupName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxGroupName, 10);
					System.out.println("Entering TaxGroupName price");
					GenericMethods.fn_SetDropdownBoxValue(txt_TaxGroupName, strSalesTaxGroupName);
					System.out.println("Enetered TaxGroupName Price");
				} else {
					txt_TaxGroupName.clear();
				}

				if (strSalesTaxInclusive != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_TaxInclusive, 10);
					System.out.println("Entering TaxInclusive price");
					GenericMethods.fn_Check_CheckBox(check_TaxInclusive, strSalesTaxInclusive);
					System.out.println("Enetered TaxInclusive Price");
				}
				if (strSalesFixedPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_FixedPrice, 10);
					System.out.println("Entering FixedPrice price");
					GenericMethods.fn_Check_CheckBox(check_FixedPrice, strSalesFixedPrice);
					System.out.println("Enetered FixedPrice Price");
				}

				GenericMethods.fnwait(4);
				btn_GridAdd.click();
				GenericMethods.fnwait(4);
				fn_Click_On_SaveButton();
				DriverManager.getWebDriver().switchTo().defaultContent();
			}

		}
		switch (strSalesPrice) {
		case "SalesPriceEdit":

			if (strSalesPriceCatalogName != null) {
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().switchTo().frame("INV_Products");
				System.out.println("Div Img For");
				div_SalesPrice.click();
				DriverManager.getWebDriver().switchTo().frame("ifrmContent");
				fn_Edit_Record_SalesPrice_Grid(strSalesPriceCatalogName);
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_PriceCatalogName, 10);
				System.out.println("Entering sale price catalog name");
				GenericMethods.fn_SetDropdownBoxValue(txt_PriceCatalogName, strSalesPriceCatalogName);
				System.out.println("Entered sales price catalog name");
				if (strSalesMaximumRetailPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_MRPPrice, 10);
					System.out.println("Entering maximum retail price");
					GenericMethods.fn_SetTextBoxValue(txt_MRPPrice, strSalesMaximumRetailPrice);
					System.out.println("Enetered sales MRP Price");
				} else {
					txt_MRPPrice.clear();
				}
				if (strSalesUnitPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitPrice, 10);
					System.out.println("Entering unit price");
					GenericMethods.fn_SetTextBoxValue(txt_UnitPrice, strSalesUnitPrice);
					System.out.println("Enetered unit Price");
				}
				if (strSalesDiscountName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 10);
					System.out.println("Entering Discount price");
					GenericMethods.fn_SetDropdownBoxValue(txt_DiscountName, strSalesDiscountName);
					System.out.println("Enetered Discount Price");
				} else {
					txt_DiscountName.clear();
				}
				if (strSalesTaxGroupName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxGroupName, 10);
					System.out.println("Entering TaxGroupName price");
					GenericMethods.fn_SetDropdownBoxValue(txt_TaxGroupName, strSalesTaxGroupName);
					System.out.println("Enetered TaxGroupName Price");
				} else {
					txt_TaxGroupName.clear();
				}

				if (strSalesTaxInclusive != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_TaxInclusive, 10);
					System.out.println("Entering TaxInclusive price");
					GenericMethods.fn_Check_CheckBox(check_TaxInclusive, strSalesTaxInclusive);
					System.out.println("Enetered TaxInclusive Price");
				}
				if (strSalesFixedPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_FixedPrice, 10);
					System.out.println("Entering FixedPrice price");
					GenericMethods.fn_Check_CheckBox(check_FixedPrice, strSalesFixedPrice);
					System.out.println("Enetered FixedPrice Price");
				}

				GenericMethods.fnwait(4);
				btn_GridAdd.click();
				GenericMethods.fnwait(4);
				fn_Click_On_SaveButton();
				GenericMethods.fnwait(4);
				DriverManager.getWebDriver().switchTo().defaultContent();
			}
		}

		switch (strSalesPrice) {
		case "SalesPriceModification":
			int a = 206;
			// if (strSalesPriceCatalogName != null) {
			GenericMethods.fnwait(10);
			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			System.out.println("Div Img For");
			div_SalesPrice.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			create_Sales_Price_For_VarientMaster(a);
			GenericMethods.fnwait(4);
			fn_Click_On_SaveButton();
			GenericMethods.fnwait(4);
			DriverManager.getWebDriver().switchTo().defaultContent();
			// }
		}
		switch (strPurchasePrice) {
		case "SalesPurchasePriceSave":
			if (strPurchasePriceCatalogName != null) {

				DriverManager.getWebDriver().switchTo().frame("INV_Products");
				GenericMethods.fnwait(10);
				div_CostPrice.click();
				DriverManager.getWebDriver().switchTo().frame("ifrmContent");
				System.out.println(strPurchasePriceCatalogName);
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_PriceCatalogName, 10);
				System.out.println("Entering sale price catalog name");
				GenericMethods.fn_SetDropdownBoxValue(txt_PriceCatalogName, strPurchasePriceCatalogName);
				System.out.println("Entered sales price catalog name");
				if (strPurchaseMaximumRetailPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_MRPPrice, 10);
					System.out.println("Entering maximum retail price");
					GenericMethods.fn_SetTextBoxValue(txt_MRPPrice, strPurchaseMaximumRetailPrice);
					System.out.println("Enetered sales MRP Price");
				} else {
					txt_MRPPrice.clear();
				}
				if (strPurchaseSalesUnitPrice != null) {

					System.out.println("Entering unit price");
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitPrice, 10);
					GenericMethods.fn_SetTextBoxValue(txt_UnitPrice, strPurchaseSalesUnitPrice);
					System.out.println("Enetered unit Price");
				}
				if (strPurchaseDiscountName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 10);
					System.out.println("Entering Discount price");
					GenericMethods.fn_SetDropdownBoxValue(txt_DiscountName, strPurchaseDiscountName);
					System.out.println("Enetered Discount Price");
				} else {
					txt_DiscountName.clear();
				}
				if (strPurchaseTaxGroupName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxGroupName, 10);
					System.out.println("Entering TaxGroupName price");
					GenericMethods.fn_SetDropdownBoxValue(txt_TaxGroupName, strPurchaseTaxGroupName);
					System.out.println("Enetered TaxGroupName Price");
				} else {
					txt_TaxGroupName.clear();
				}

				if (strPurchaseTaxInclusive != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_TaxInclusive, 10);
					System.out.println("Entering TaxInclusive price");
					GenericMethods.fn_Check_CheckBox(check_TaxInclusive, strPurchaseTaxInclusive);
					System.out.println("Enetered TaxInclusive Price");
				}
				if (strPurchaseFixedPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_FixedPrice, 10);
					System.out.println("Entering FixedPrice price");
					GenericMethods.fn_Check_CheckBox(check_FixedPrice, strPurchaseFixedPrice);
					System.out.println("Enetered FixedPrice Price");
				}

				GenericMethods.fnwait(4);
				btn_GridAdd.click();
				GenericMethods.fnwait(4);
				fn_Click_On_SaveButton();
				DriverManager.getWebDriver().switchTo().defaultContent();
			}
		}

		switch (strPurchasePrice) {
		case "PurchaseModification":
			int a = 218;
			// if (strSalesPriceCatalogName != null) {
			GenericMethods.fnwait(10);
			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			System.out.println("Div Img For");
			div_CostPrice.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			create_Purchase_Price_For_VarientMaster(a);
			GenericMethods.fnwait(4);
			fn_Click_On_SaveButton();
			GenericMethods.fnwait(4);
			DriverManager.getWebDriver().switchTo().defaultContent();
			// }
		}
		switch (strPurchasePrice) {
		case "SalesPurchasePriceEdit":
			if (strPurchasePriceCatalogName != null) {
				DriverManager.getWebDriver().switchTo().frame("INV_Products");
				GenericMethods.fnwait(5);
				div_CostPrice.click();
				DriverManager.getWebDriver().switchTo().frame("ifrmContent");
				System.out.println(strPurchasePriceCatalogName);
				fn_Edit_Record_PurchasePrice_Grid(strPurchasePriceCatalogName);
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_PriceCatalogName, 10);
				System.out.println("Entering sale price catalog name");
				GenericMethods.fn_SetDropdownBoxValue(txt_PriceCatalogName, strPurchasePriceCatalogName);
				System.out.println("Entered sales price catalog name");
				if (strPurchaseMaximumRetailPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_MRPPrice, 10);
					System.out.println("Entering maximum retail price");
					GenericMethods.fn_SetTextBoxValue(txt_MRPPrice, strPurchaseMaximumRetailPrice);
					System.out.println("Enetered sales MRP Price");
				} else {
					txt_MRPPrice.clear();
				}
				if (strPurchaseSalesUnitPrice != null) {

					System.out.println("Entering unit price");
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitPrice, 10);
					GenericMethods.fn_SetTextBoxValue(txt_UnitPrice, strPurchaseSalesUnitPrice);
					System.out.println("Enetered unit Price");
				}
				if (strPurchaseDiscountName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_DiscountName, 10);
					System.out.println("Entering Discount price");
					GenericMethods.fn_SetDropdownBoxValue(txt_DiscountName, strPurchaseDiscountName);
					System.out.println("Enetered Discount Price");
				} else {
					txt_DiscountName.clear();
				}
				if (strPurchaseTaxGroupName != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_TaxGroupName, 10);
					System.out.println("Entering TaxGroupName price");
					GenericMethods.fn_SetDropdownBoxValue(txt_TaxGroupName, strPurchaseTaxGroupName);
					System.out.println("Enetered TaxGroupName Price");
				} else {
					txt_TaxGroupName.clear();
				}

				if (strPurchaseTaxInclusive != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_TaxInclusive, 10);
					System.out.println("Entering TaxInclusive price");
					GenericMethods.fn_Check_CheckBox(check_TaxInclusive, strPurchaseTaxInclusive);
					System.out.println("Enetered TaxInclusive Price");
				}
				if (strPurchaseFixedPrice != null) {
					GenericMethods.fn_ConditionalWaitForElement("Web", check_FixedPrice, 10);
					System.out.println("Entering FixedPrice price");
					GenericMethods.fn_Check_CheckBox(check_FixedPrice, strPurchaseFixedPrice);
					System.out.println("Enetered FixedPrice Price");
				}

				GenericMethods.fnwait(4);
				btn_GridAdd.click();
				GenericMethods.fnwait(4);
				fn_Click_On_SaveButton();
				DriverManager.getWebDriver().switchTo().defaultContent();
			}
		}

	}

	public void fn_My_ProductCreationnew(String strProductType, String strCategory, String strProductCode,
			String strProductName, String strUnitCode, String strDefaultPrice, String strDepaertment,
			String strBrandName, String strDescription, String strBatchAndSerialNumber, String strProcurementMethod,
			String strValuationMethod, String strDefaultDiscountRule, String strActive, String strReturnAllowed,
			String strNegativeStock, String strPurchaseItems, String strSalesItems, String strApplicableAllBramches,
			String strHSNCode, String strEditValue, String strImgType, String strImgPath, String strBarCodevalue,
			String strBarCode, String strAlias, String strProductAliasLanguage, String strProductAliasName,
			String strSalesPrice, String strSalesPriceCatalogName, String strSalesMaximumRetailPrice,
			String strSalesUnitPrice, String strSalesDiscountName, String strSalesTaxGroupName,
			String strSalesTaxInclusive, String strSalesFixedPrice, String strPurchasePrice,
			String strPurchasePriceCatalogName, String strPurchaseMaximumRetailPrice, String strPurchaseSalesUnitPrice,
			String strPurchaseDiscountName, String strPurchaseTaxGroupName, String strPurchaseTaxInclusive,
			String strPurchaseFixedPrice, String strProductVariants, String ProductVariants) {
		GenericMethods.fnwait(5);
		System.out.println("---Product Type Category--");
		if (strProductType != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", ddl_ProductType, 10);
				GenericMethods.fn_SetDropdownBoxValue(ddl_ProductType, strProductType);
				System.out.println("---Product type send keys  are Entered---");
			}
		}
		if (strCategory != null) {

			GenericMethods.fn_ConditionalWaitForElement("web", ddl_Category, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Category, strCategory);
			System.out.println("---Category  send keys  are Entered---");
		}
		if (strProductCode != null) {
			if (strEditValue.equalsIgnoreCase("yes")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", Txt_ProductCode, 10);
				GenericMethods.fn_SetTextBoxValue(Txt_ProductCode, strProductCode);
				System.out.println("---Product codet send keys  are Entered---");
			}
		}
		if (strProductName != null) {
			System.out.println("---Entering ProductName --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ProductName, strProductName);
			System.out.println("---Product Name send keys  are Entered---");
		}
		if (strUnitCode != null) {
			System.out.println(strUnitCode);
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitCode, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_UnitCode, strUnitCode);
			System.out.println("---Unit code  keys  are Entered---");
		}
		if (strDefaultPrice != null) {
			System.out.println("---Entering Default Price --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DefaultPrice, 10);
			GenericMethods.fn_SetTextBoxValue(txt_DefaultPrice, strDefaultPrice);
			System.out.println("---DefaultPrice type send keys  are Entered----");
		}
		if (strDepaertment != null) {
			System.out.println("---Entering Department --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Department, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_Department, strDepaertment);
			System.out.println("---Deaparement code  keys  are Entered---");
		} else {
			txt_Department.clear();
		}
		if (strBrandName != null) {
			System.out.println("---Entering BrandName --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BrandName, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_BrandName, strBrandName);
			System.out.println("---BrandName code  keys  are Entered---");
		} else {
			txt_BrandName.clear();
		}
		if (strDescription != null) {
			System.out.println("---Entering Description --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Description, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Description, strDescription);
			System.out.println("---Description code  keys  are Entered---");
		} else {
			txt_Description.clear();
		}
		if (strHSNCode != null) {
			System.out.println("---Entering HSN Code --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_HSNCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_HSNCode, strHSNCode);
			System.out.println("---HSNCode code  keys  are Entered---");
		} else {
			txt_HSNCode.clear();
		}
		if (strBatchAndSerialNumber != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductManaged, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_ProductManaged, strBatchAndSerialNumber);
		}

		if (strProcurementMethod != null) {
			System.out.println("---Entering Description --");
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_ProcurementMethod, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_ProcurementMethod, strProcurementMethod);
			System.out.println("Valuation Method send keys  are Entered");
		}
		if (strValuationMethod != null) {
			System.out.println("---Entering Description --");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ValuationMethod, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_ValuationMethod, strValuationMethod);
			System.out.println("Valuation Method send keys  are Entered");
		}
		if (strDefaultDiscountRule != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DefaultDiscountRule, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_DefaultDiscountRule, strDefaultDiscountRule);
		}
		if (strReturnAllowed != null) {
			System.out.println("Checking Element for retrun allowed");
			GenericMethods.fn_ConditionalWaitForElement("Web", check_ReturnAllowed, 10);
			GenericMethods.fn_Check_CheckBox(check_ReturnAllowed, strReturnAllowed);
			System.out.println("Checking Element for retrun allowed_Done");
		}
		if (strActive != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_Active, 10);
			GenericMethods.fn_Check_CheckBox(check_Active, strActive);
		}
		if (strPurchaseItems != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_PurchaseItems, 10);
			GenericMethods.fn_Check_CheckBox(check_PurchaseItems, strPurchaseItems);
		}
		if (strSalesItems != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_SalesItems, 10);
			GenericMethods.fn_Check_CheckBox(check_SalesItems, strSalesItems);
		}
		if (strNegativeStock != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", Check_NegativeStock, 10);
			GenericMethods.fn_Check_CheckBox(Check_NegativeStock, strNegativeStock);
		}
		if (strApplicableAllBramches != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", check_ApplicableForAllBranch, 10);
			GenericMethods.fn_Check_CheckBox(check_ApplicableForAllBranch, strApplicableAllBramches);
		}

		GenericMethods.fnwait(5);
		fn_Click_On_SaveButton();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().switchTo().defaultContent();

	}

	/* This method is used for Checking UnitPrice and sales price functionality */
	public void change_SalesPrice_And_PurchasePrice(String strSalesPrice, String strPurchasePrice) {
		switch (strSalesPrice) {
		case "SalesPriceModification":
			int a = 221;
			GenericMethods.fnwait(5);
			// DriverManager.getWebDriver().switchTo().frame("INV_Products");
			System.out.println("Div Img For");
			div_SalesPrice.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			create_Sales_Price_For_VarientMaster(a);
			GenericMethods.fnwait(4);
			fn_Click_On_SaveButton();
			GenericMethods.fnwait(4);
			DriverManager.getWebDriver().switchTo().defaultContent();

		}
		switch (strPurchasePrice) {
		case "PurchaseModification":
			int a = 222;
			GenericMethods.fnwait(5);
			DriverManager.getWebDriver().switchTo().frame("INV_Products");
			System.out.println("Div Img For");
			div_CostPrice.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmContent");
			create_Purchase_Price_For_VarientMaster(a);
			GenericMethods.fnwait(4);
			fn_Click_On_SaveButton();
			GenericMethods.fnwait(4);
			DriverManager.getWebDriver().switchTo().defaultContent();

		}

	}

}
