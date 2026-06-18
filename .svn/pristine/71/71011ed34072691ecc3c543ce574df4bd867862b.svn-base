package JBBackOffice.Retail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_PriceCatalog extends WebDriverUtility {

	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnDelete_CD']")
	WebElement btn_Delete;
	@FindBy(xpath = "//div[@id='body_ParentGrid_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_Settings;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_menuExport;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_MenuUtilities;
	@FindBy(id = "body_ParentGrid_ctl00_btnEditImg")private WebElement EditICon;
	// Adding
	@FindBy(xpath = "//input[@id='body_txt_PriceListName_I']")
	WebElement txt_PriceCatalogName;
	@FindBy(xpath = "//input[@id='body_txt_PriceListCode_I']")
	WebElement txt_PriceCatalogCode;
	@FindBy(xpath = "//span[@id='body_chk_SalesPriceList_S_D']")
	WebElement check_SalesPriceCatalog;
	@FindBy(xpath = "//span[@id='body_chk_PurchasePriceList_S_D']")
	WebElement check_PurchasePriceCatalog;
	// saved
	@FindBy(xpath = "//img[@id='body_btnSaveImg']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@id='body_btnClose_CD']")
	WebElement btn_Close;

	// Adding product
	@FindBy(xpath = "//div[@id='body_GridPriceListItems_btnAdd_CD']")
	WebElement btn_gridAdd;
	@FindBy(xpath = "//input[@id='body_GridPriceListItems_appGrid_DXPEForm_efnew_ProductCode_callbackFields_txt_TextField_I']")
	WebElement txt_ProductCode;
	@FindBy(xpath = "//input[@id='body_GridPriceListItems_appGrid_DXPEForm_efnew_UnitPrice_I']")
	WebElement txt_UnitPrice;
	@FindBy(xpath = "//div[@id='body_GridPriceListItems_appGrid_DXPEForm_efnew_DXCBtn4_CD']")
	WebElement btn_ProductSave;
	@FindBy(xpath = "//input[@id='body_GridPriceListItems_txt_CustomSearch_I']")
	WebElement txt_Search;
	@FindBy(xpath = "//img[@id='body_GridPriceListItems_btnAddImg']")
	WebElement btn_imgGrid;

	@FindBy(xpath="//input[@id='body_GridPriceListItems_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement txt_Discount;
	@FindBy(xpath="//img[@id='body_GridPriceListItems_appGrid_DXPEForm_efnew_DXCBtn4Img']")
	WebElement btn_GridSave;
	@FindBy(xpath="//input[@id='body_GridPriceListItems_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement txt_MAXPRICE;
	public BackOffice_Retail_PriceCatalog() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	public void click_On_Add_grid() {
		GenericMethods.fn_Scroll_Web_Page(btn_imgGrid);
		btn_imgGrid.click();
	}
	public void click_On_Save_grid() {
		GenericMethods.fn_Scroll_Web_Page(btn_GridSave);
		btn_GridSave.click();
	}

	public void fn_Click_On_AddButton() {
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			System.out.println("Add button is Enabled or Dispplayed");
			GenericMethods.fnwait(2);
			btn_Add.click();
			GenericMethods.fnwait(2);
			//fnWriteSteps("Pass", "Add button is displayed or not enabled");
			System.out.println("Add button is Working");
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed or not enabled");
			System.out.println("Add button is not Working");
		}
	}

	public void fn_Click_On_GridSave_Button() {
		if (btn_ProductSave.isDisplayed() && btn_ProductSave.isEnabled()) {
			System.out.println("Product Add button is Enabled or Dispplayed");
			GenericMethods.fnwait(2);
			GenericMethods.fn_WebElement_Highlight("Web", btn_ProductSave);
			btn_ProductSave.click();
			GenericMethods.fnwait(2);
			//fnWriteSteps("Pass", "Product Add button is displayed or not enabled");
			System.out.println("Add Product button is Working");
		} else {
			//fnWriteSteps("Fail", "Product Add  button is not displayed or not enabled");
			System.out.println("Product Add button is not Working");
		}
	}

	public void fn_Click_On_Close_Button() {
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			System.out.println("Close button is Enabled or Dispplayed");
			GenericMethods.fnwait(2);
			btn_Close.click();
			GenericMethods.fnwait(2);
			//fnWriteSteps("Pass", "Close button is displayed or not enabled");
			System.out.println("Close button is Working");
		} else {
			//fnWriteSteps("Fail", "Close button is not displayed or not enabled");
			System.out.println("Close button is not Working");
		}
	}

	public void fn_Click_On_Save_Button() {
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			System.out.println("Save button is Enabled or Dispplayed");
			GenericMethods.fnwait(2);
			btn_Save.click();
			GenericMethods.fnwait(2);
			//fnWriteSteps("Pass", "Save button is displayed or not enabled");
			System.out.println("Save button is Working");
		} else {
			//fnWriteSteps("Fail", "Save button is not displayed or not enabled");
			System.out.println("Save button is not Working");
		}
	}

	public void fn_Check_Element_Enable() {

		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			//fnWriteSteps("Pass", "Add Button is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "Add Button is Not Enabled or Displyed");
		}
		if (txt_SearchBox.isDisplayed() && txt_SearchBox.isEnabled()) {
			//fnWriteSteps("Pass", "SearchBox is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "SearchBox is Not Enabled or Displyed");
		}
		if (btn_Refresh.isDisplayed() && btn_Refresh.isEnabled()) {
			//fnWriteSteps("Pass", "Refresh is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "Refresh is Not Enabled or Displyed");
		}
		if (btn_Delete.isDisplayed() && btn_Delete.isEnabled()) {
			//fnWriteSteps("Pass", "Delete is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "Delete is not Enabled or Displyed");
		}
		if (btn_menuExport.isDisplayed() && btn_menuExport.isEnabled()) {
			//fnWriteSteps("Pass", "menuExport is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "menuExport is not Enabled or Displyed");
		}
		if (btn_MenuUtilities.isDisplayed() && btn_MenuUtilities.isEnabled()) {
			//fnWriteSteps("Pass", "MenuUtilities is Enabled or Displyed");
		} else {
			//fnWriteSteps("Fail", "MenuUtilities is Enabled or Displyed");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();

	}

	public boolean fn_Check_Validation_Record_SavedOr_Not(String strPriceCatalogCode) {
		boolean ActualResult = false;
		System.out.println("PriceCatalog page is open");
		GenericMethods.fnwait(10);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(5);
		System.out.println("Searching products by PriceCatalog ");
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPriceCatalogCode);
		GenericMethods.fnwait(10);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the PriceCatalog  grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[6]"));
		GenericMethods.fnwait(10);
		System.out.println("PriceCatalog table row is Found");
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strPriceCatalogCode.trim())) {
				System.out.println(strPriceCatalogCode);
				tableRows.get(i).click();
				ActualResult = true;
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
			}
		}
		DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	}

	public boolean fn_Check_Validation_Edit_Record(String strPriceCatalogCode) {
		boolean ActualResult = false;
		System.out.println("PriceCatalog page is open");
		GenericMethods.fnwait(10);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(5);
		System.out.println("Searching products by PriceCatalog Brand");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPriceCatalogCode);
		GenericMethods.fnwait(10);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the PriceCatalog  grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[6]"));
		GenericMethods.fnwait(10);
		System.out.println("PriceCatalog table row is Found");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strPriceCatalogCode.trim())) {
				System.out.println(tableRows.get(i).getText().trim());
				Actions Web_Action = new Actions(DriverManager.getWebDriver()).doubleClick(tableRows.get(i));
				Web_Action.build().perform();
				ActualResult = true;
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
	}
	
	
	public boolean fn_Check_Validation_Edit_Record1(String strPriceCatalogCode) {
		boolean ActualResult = false;
		System.out.println("PriceCatalog page is open");
		GenericMethods.fnwait(10);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(5);
		System.out.println("Searching products by PriceCatalog Brand");
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPriceCatalogCode);
		GenericMethods.fnwait(10);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the PriceCatalog  grouping");
		GenericMethods.fn_WebElement_Highlight("web", EditICon);
		GenericMethods.fn_ConditionalWaitForElement("web", EditICon, 20);
		EditICon.click();
		 ActualResult = true;
		 return ActualResult;
	}
	
	

	public boolean fn_Check_Product_Saved_Not(String strProductCodeName) {
		boolean ActualResult = false;
		System.out.println("Checking Product saved or not");
		System.out.println(strProductCodeName);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_GridPriceListItems_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strProductCodeName.trim())) {
				System.out.println(strProductCodeName);
				System.out.println("strProductCodeName is saved");
				ActualResult = true;
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
	}

	public boolean fn_Check_Product_CodeDelte(String strProductCodeName) {
		boolean ActualResult = false;

		GenericMethods.fn_SetTextBoxValue(txt_Search, strProductCodeName);
		GenericMethods.fnwait(20);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_GridPriceListItems_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strProductCodeName.trim())) {
				System.out.println(strProductCodeName);
				System.out.println("click on button");
				System.out.println(i);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//table[@id='body_GridPriceListItems_appGrid_DXMainTable']//tbody//tr["
								+ (i + 1) + "]//td[9]//a[2]"))
						.click();
				GenericMethods.fnwait(4);
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_GridPriceListItems_btnConfirm_CD']")).click();
				ActualResult = true;
				if (ActualResult == true)
					break;
			} else {
				ActualResult = false;
			}
		}
		return ActualResult;
	}

	public void fn_Send_Keys(String strPriceCatalogName, String strPriceCatalogCode, String strPurchasePriceCatalog,
			String StrSalesPriceCatalog, String strPriceCatalogNameEdit) {
		if (strPriceCatalogName != null) {
			if (strPriceCatalogNameEdit.equalsIgnoreCase("Yes")) {
				GenericMethods.fnwait(3);
				GenericMethods.fn_SetTextBoxValue(txt_PriceCatalogName, strPriceCatalogName);
				GenericMethods.fnwait(3);
			} else {
				System.out.println("price catalog name is not modified or nor entered");
			}
		}
		if (strPriceCatalogCode != null) {
			GenericMethods.fnwait(3);
			GenericMethods.fn_SetTextBoxValue(txt_PriceCatalogCode, strPriceCatalogCode);
			GenericMethods.fnwait(3);

		}
		if (strPurchasePriceCatalog != null) {
			GenericMethods.fnwait(3);
			GenericMethods.fn_Check_CheckBox(check_SalesPriceCatalog, strPurchasePriceCatalog);
		}
		if (StrSalesPriceCatalog != null) {
			GenericMethods.fnwait(3);
			GenericMethods.fn_Check_CheckBox(check_PurchasePriceCatalog, StrSalesPriceCatalog);
		}
	}

	public void fn_Add_Some_Product_PriceCatalog(String strProductCode, String strUnitPrice,
			String strProductCodeName) {
		GenericMethods.fnwait(10);
		btn_gridAdd.click();
		GenericMethods.fnwait(5);

		// GenericMethods.fn_SetTextBoxValue(txt_UnitPrice, strUnitPrice);
		GenericMethods.fn_SetDropdownBoxValue(txt_ProductCode, strProductCode);
		GenericMethods.fnwait(5);
		// txt_UnitPrice

		fn_Click_On_GridSave_Button();
		System.out.println("Save button is Working for product add");
		GenericMethods.fnwait(10);

	}

	public boolean delete_PriceCatalog(String strPriceCatalogCode) {
		boolean ActualResult = false;
		System.out.println("PriceCatalog page is open");
		GenericMethods.fnwait(10);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(5);
		System.out.println("Searching products by PriceCatalog ");
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPriceCatalogCode);
		GenericMethods.fnwait(10);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the PriceCatalog  grouping");
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[6]"));
		GenericMethods.fnwait(10);
		System.out.println("PriceCatalog table row is Found");
		for (int i = 1; i < tableRows.size(); i++) {
			System.out.println(tableRows.get(i).getText().trim());
			if (tableRows.get(i).getText().trim().equals(strPriceCatalogCode.trim())) {
				System.out.println(strPriceCatalogCode);
				tableRows.get(i).click();

				btn_Delete.click();
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
				ActualResult = true;

				break;
			}
		}
		DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	}
	
	
	
	public boolean delete_PriceCatalognew(String strPriceCatalogCode) {
		boolean ActualResult = false;
		System.out.println("PriceCatalog page is open");
		GenericMethods.fnwait(10);
		System.out.println("Switching inside frame");
		DriverManager.getWebDriver().switchTo().frame("INV_ProductPriceLists");
		System.out.println("Switched inside frame");
		GenericMethods.fnwait(5);
		System.out.println("Searching products by PriceCatalog ");
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strPriceCatalogCode);
		GenericMethods.fnwait(10);
		System.out.println("------Ready to click------------");
		System.out.println("Searching for an Webelement to expand the PriceCatalog  grouping");
	
		btn_Delete.click();
		GenericMethods.fnwait(5);
		DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
		ActualResult = true;
	
		DriverManager.getWebDriver().switchTo().defaultContent();
		return ActualResult;
	
	}
	
	
	public void adding_product(String strProductCode,String strPrice,String strDiscount) {
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_ProductCode, 10);
		GenericMethods.select_Drop_Down_Value(txt_ProductCode, strProductCode);
		GenericMethods.fnwait(6);
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_MAXPRICE, 10);
		txt_MAXPRICE.click();
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_UnitPrice, 10);
		GenericMethods.select_Drop_Down_Value(txt_UnitPrice, strPrice);
		GenericMethods.fnwait(6);
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_Discount, 10);
		GenericMethods.select_Drop_Down_Value(txt_Discount, strDiscount);
		
		
	
	}

}
