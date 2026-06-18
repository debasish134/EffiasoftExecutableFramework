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

public class BackOffice_Retail_ZoneMaster extends WebDriverUtility {
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_btnAddImg']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefreshImg']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_Img']")
	WebElement btn_menuSettings;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_Img']")
	WebElement btn_menuExport;
	@FindBy(xpath = "//img[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_Img']")
	WebElement btn_menuUtilities;

	// Adding Zone Master
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Zone_I']")
	WebElement txt_Zone;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ZoneCode_I']")
	WebElement txt_ZoneCode;
	// Editing zone master
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Zone_0_I']")
	WebElement txt_EditZone;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ZoneCode_0_I']")
	WebElement txt_EditZoneCode;

	// Navigation Bar
	@FindBy(xpath = "//div[@class='dxb']//img[@title='SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class='dxb']//img[@title='Close']")
	WebElement btn_Close;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img")
	private WebElement EditIcon;

	public BackOffice_Retail_ZoneMaster() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_AddButton() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button is Working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not enabled or displayed");
		}
	}

	public void fn_Click_On_SaveButton() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Save button is not enabled or displayed");
		}

	}

	public void fn_Click_On_CloseButton() {
		GenericMethods.fn_ConditionalWaitForElement("web", btn_Close, 10);
		if (btn_Close.isDisplayed() && btn_Close.isEnabled()) {
			btn_Close.click();
			BaseTest.getLogger(getClass()).info("Close button is Working");
		} else {

			BaseTest.getLogger(getClass()).info("Close button is not Working");
		}
	}

	public void fn_Create_Zone_Master(String strZone, String strZoneCode) {
		if (strZone != null) {
			GenericMethods.fn_ConditionalWaitForElement("web", txt_Zone, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Zone, strZone);
			BaseTest.getLogger(getClass()).info("Zone name is entered");

		}
		if (strZoneCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("web", txt_ZoneCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ZoneCode, strZoneCode);
			BaseTest.getLogger(getClass()).info("Zone Code is entered");
		}

	}

	public void fn_Edit_Zone_Master(String strZone, String strZoneCode) {
		if (strZone != null) {
			GenericMethods.fn_ConditionalWaitForElement("web", txt_EditZone, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditZone, strZone);
			BaseTest.getLogger(getClass()).info("Zone master is edited");
		}
		if (strZoneCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("web", txt_EditZoneCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditZoneCode, strZoneCode);
			BaseTest.getLogger(getClass()).info("Zone code is edited");

		}

	}

	public boolean fn_Zone_Master_Is_Saved_Or_Not(String strZoneCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strZoneCode);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strZoneCode.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Zone master code is found");
				break;

			}
		}
		return ActualResult;

	}

	public boolean fn_Zone_Master_Edit(String strZoneCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strZoneCode);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strZoneCode.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Zone master code is found");
				break;

			}
		}
		return ActualResult;

	}
	
	
	
	
	public boolean fn_Zone_Master_NewEdit(String strZoneCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strZoneCode);
		GenericMethods.fnwait(10);
		GenericMethods.fn_ConditionalWaitForElement("Web", EditIcon, 20);
		GenericMethods.fnwait(4);
		EditIcon.click();
		ActualResult = true;
		return ActualResult;
	
	}
	public boolean fn_Zone_Master_Delete(String strZoneCode) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strZoneCode);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strZoneCode.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver()
						.findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1Img']"))
						.click();
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_parentCallbackPanel_ParentGrid_btnConfirmImg']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Zone master code is found");
				break;

			}
		}
		return ActualResult;

	}

}
