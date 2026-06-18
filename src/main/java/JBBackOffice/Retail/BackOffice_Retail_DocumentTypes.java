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

public class BackOffice_Retail_DocumentTypes extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_CustomSearch;
	@FindBy(xpath = "//div[@id='body_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//li[@id='body_ParentGrid_menuSettings_DXI0_']")
	WebElement btn_menuSettings;
	@FindBy(xpath = "//li[@id='body_ParentGrid_menuExport_DXI0_']")
	WebElement btn_menuExport;
	@FindBy(xpath = "//li[@id='body_ParentGrid_menuUtilities_DXI0_']")
	WebElement btn_menuUtilities;
	// Adding New Document Types
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_DocumentType_I']")
	WebElement txt_DocumentType;
	@FindBy(xpath = "//span[@id='body_ParentGrid_appGrid_DXPEForm_efnew_ShowInReceipt_S_D']")
	WebElement chk_ShowInReceipt;
	// Navigation bar

	//Edit Document Type
	@FindBy(xpath="//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_DocumentType_0_I']")
	WebElement txt_EditDocumentType;
	@FindBy(xpath="//span[@id='body_ParentGrid_appGrid_DXPEForm_ef0_ShowInReceipt_0_S_D']")
	WebElement txt_EditShowInReceipt;
	
	
	
	
	@FindBy(xpath = "//div[@class='dxb']//img[@title='SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class='dxb']//img[@title='Close']")
	WebElement btn_Close;

	public BackOffice_Retail_DocumentTypes() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_Add_Button() {
		if (btn_Add.isEnabled() && btn_Add.isDisplayed()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add is Working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Add is not Working ");
		}
	}

	public void fn_Click_On_Save_Button() {
		//GenericMethods.fnwait(10);
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isEnabled() && btn_Save.isDisplayed()) {
		GenericMethods.fn_WebElement_Highlight("Web", btn_Save);
			btn_Save.click();
			BaseTest.getLogger(getClass()).info(" Save button is working");
		} else {
			BaseTest.getLogger(getClass()).info(" Save button is not working");
		}
	}

	public void fn_Click_On_Close_Button() {
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			btn_Close.click();
			BaseTest.getLogger(getClass()).info("Close button is working fine");

		} else {
			BaseTest.getLogger(getClass()).info("Close button is not working ");
		}
	}
	public boolean fn_DocumentTypes_Is_SavedOrNot(String strDocumentType) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strDocumentType);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strDocumentType.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Document Types is found");
				break;

			}
		}
		return ActualResult;

	}
	public boolean fn_Edit_DocumentTypes(String strDocumentType) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strDocumentType);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strDocumentType.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_ParentGrid_appGrid_DXCBtn0']")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Document Types is found");
				break;
			}
		}
		return ActualResult;

	}
	public boolean fn_Delete_DocumentTypes(String strDocumentType) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_CustomSearch, 10);
		GenericMethods.fn_SetTextBoxValue(txt_CustomSearch, strDocumentType);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strDocumentType.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_appGrid_DXCBtn1Img']")).click();
				GenericMethods.fnwait(5);
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_ParentGrid_btnConfirmImg']")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Document Types is found");
				break;
			}
		}
		return ActualResult;

	}
	
	
	
	public void fn_Create_DocumentTypes(String strDocumentType,String strShowInReceipt) {
		if(strDocumentType!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DocumentType, 10);
			GenericMethods.fn_SetTextBoxValue(txt_DocumentType, strDocumentType);
			BaseTest.getLogger(getClass()).info("Document Type is entered");
		}if(strShowInReceipt!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_ShowInReceipt, 10);
			GenericMethods.fn_Check_CheckBox(chk_ShowInReceipt, strShowInReceipt);
			BaseTest.getLogger(getClass()).info("check box is checked or unchecked");
		}
		
		
	}
	public void fn_Edit_DocumentTypes(String strDocumentType,String strShowInReceipt) {
		if(strDocumentType!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditDocumentType, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditDocumentType, strDocumentType);
			BaseTest.getLogger(getClass()).info("Document Type is edited");
		}if(strShowInReceipt!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditShowInReceipt, 10);
			GenericMethods.fn_Check_CheckBox(txt_EditShowInReceipt, strShowInReceipt);
			BaseTest.getLogger(getClass()).info("check box is checked or unchecked");
		}
		
		
	}
}
