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

public class BackOffice_Retail_RegionMaster extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_menuSettings;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_menuExport;
	@FindBy(xpath = "//div[@id='body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btn_menuUtilities;

	// Adding Region Master
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Region_I']")
	WebElement txt_Region;
	@FindBy(xpath = "//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_RegionAddress_I']")
	WebElement txt_RegionAddress;
	// Edit Region Master
	@FindBy(xpath = "//input[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Region_0_I']")
	WebElement txt_EditRegion;
	@FindBy(xpath="//textarea[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_RegionAddress_0_I']")
	WebElement txt_EditRegionAddress;
	// Navigation Bar
	@FindBy(xpath = "//div[@class='dxb']//img[@title='SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class='dxb']//img[@title='Close']")
	WebElement btn_Close;

	public BackOffice_Retail_RegionMaster() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_Add_Button() {
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button is Working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not Working");
		}
	}

	public void fn_Click_On_Save_Button() {
		if (btn_Save.isEnabled() && btn_Save.isDisplayed()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save button is Working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Save button is not Working");
		}
	}

	public void fn_Create_RegionMaster(String strRegion, String strRegionAddress) {
		if (strRegion != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Region, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Region, strRegion);
		}
		if (strRegionAddress != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_RegionAddress, 10);
			GenericMethods.fn_SetTextBoxValue(txt_RegionAddress, strRegionAddress);
		}
	}
	public void fn_Edit_RegionMaster(String strRegion, String strRegionAddress) {
		if (strRegion != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditRegion, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditRegion, strRegion);
		}
		if (strRegionAddress != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditRegionAddress, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditRegionAddress, strRegionAddress);
		}
	}

	public boolean fn_Check_RegionMaster_SavedOrNot(String strRegionMaster) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strRegionMaster);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strRegionMaster.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Region Master is found");
				break;
			}
		}
		return ActualResult;

	}

	public boolean fn_Edit_RegionMaster(String strRegionMaster) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strRegionMaster);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strRegionMaster.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0']"))
						.click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Region Master is found");
				break;
			}
		}
		return ActualResult;

	}
	public boolean fn_Delete_RegionMaster(String strRegionMaster) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strRegionMaster);
		List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
				By.xpath("//table[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strRegionMaster.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']"))
						.click();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_parentCallbackPanel_ParentGrid_btnConfirm_CD']//img")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Region Master is found");
				break;
			}
		}
		return ActualResult;

	}

}
