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

public class BackOffice_Retail_LuckyDrawMaster extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btn_Add;
		@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnDelete_CD']")
	WebElement btn_Delete;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_searchBox;
	@FindBy(xpath = "//div[@id='body_ParentGrid_btnRefresh_CD']")
	WebElement btn_Refresh;
	@FindBy(xpath = "//li[@id='body_ParentGrid_menuFilters_DXI0_']")
	WebElement btn_menuFilters;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btn_menuSettings;
	@FindBy(xpath = "//div[@id='body_ParentGrid_menuExport_DXI0_T']")
	WebElement btn_menuExport;
	@FindBy(xpath = "//li[@id='body_ParentGrid_menuUtilities_DXI0_']")
	WebElement btn_menuUtilities;

	// Adding LuckyDrawMaster
	@FindBy(xpath = "//input[@id='body_txt_LuckyDrawName_I']")
	WebElement txt_LuckyDrawName;
	@FindBy(xpath = "//input[@id='body_txt_TotalOrderValue_I']")
	WebElement txt_TotalOrderValue;
	@FindBy(xpath = "//input[@id='body_lookup_CountryCode_callbackFields_txt_TextField_I']")
	WebElement ddl_CountryCode;
	@FindBy(xpath = "//input[@id='body_txt_TotalNoOfBills_I']")
	WebElement txt_TotalNoOfBills;
	@FindBy(xpath = "//input[@id='body_lookup_RegionID_callbackFields_txt_TextField_I']")
	WebElement ddl_Region;
	@FindBy(xpath = "//input[@id='body_txt_LoyaltyBalance_I']")
	WebElement txt_LoyaltyBalance;
	@FindBy(xpath = "//input[@id='body_lookup_StateID_I']")
	WebElement ddl_StateID;
	@FindBy(xpath = "//textarea[@id='body_txt_Description_I']")
	WebElement txt_Description;
	@FindBy(xpath = "//input[@id='body_lookup_CityID_I']")
	WebElement ddl_City;
	@FindBy(xpath = "//td[@id='body_lookup_UserOrgBranchID_callbackFields_txt_TextField_B1']//preceding-sibling::td//input")
	WebElement ddl_BranchID;
	@FindBy(xpath = "//span[@id='body_popupReport_PWH-1T']")
	WebElement txt_PrintLuckyDrawCertificate;
	@FindBy(xpath = "//div[@id='body_popupReport_HCB-1']")
	WebElement btn_PopUp;

	// @FindBy(xpath="//td[@id='body_txt_LuckyDrawName_ETC']")

	// Navigationbar
	@FindBy(xpath = "//div[@id='body_btnSaveAndClose_CD']//img")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@id='body_btnClose_CD']//img")
	WebElement btn_Close;

	public BackOffice_Retail_LuckyDrawMaster() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	
	public void fn_Click_On_Add_Button() {
		if(btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add is working fine");
		}else {
			BaseTest.getLogger(getClass()).info("Add button is not working ");
		}
		
	}
	public void fn_Click_On_Save_Button() {
		if(btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save is working fine");
		}else {
			BaseTest.getLogger(getClass()).info("Save button is not working ");
		}
		
	}
	public boolean fn_Click_On_LuckyDrawName(String strLuckyDrawName) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_searchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_searchBox, strLuckyDrawName);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			//GenericMethods.fnwait(6);
			if (tableRows.get(i).getText().trim().equalsIgnoreCase(strLuckyDrawName.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				//GenericMethods.fnwait(4);
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Lucky Draw Name is found");
				break;

			}
		}
		return ActualResult;

	}
	public boolean fn_Delete_LuckyDrawName(String strLuckyDrawName) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_searchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_searchBox, strLuckyDrawName);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[2]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			/*if (tableRows.get(i).getText().trim().contains(strLuckyDrawName.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).doubleClick(tableRows.get(i));
				web_Actions.build().perform();
				GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
				btn_Delete.click();
				GenericMethods.fnwait(3);
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_appConfirm_btnConfirm_CD']//img")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Lucky Draw Name is found");
				break;*/
			if (tableRows.get(i).getText().trim().equalsIgnoreCase(strLuckyDrawName.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				//GenericMethods.fnwait(4);
				GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
				btn_Delete.click();
				GenericMethods.fnwait(10);
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_appConfirm_btnConfirm_CD']//img")).click();
			
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Lucky Draw Name is found");
				break;


			}
		}
		return ActualResult;

	}
	public void fn_Create_LuckyDraw(String strLuckyDrawName, String strTotalOrderValue, String ddlCountry,
			String strTotalNoofBills, String ddlRegion, String strLoyaltyBalance, String ddlState, String ddlCity,
			String ddlBranch, String strDescription) {
		if (strLuckyDrawName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_LuckyDrawName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_LuckyDrawName, strLuckyDrawName);
			BaseTest.getLogger(getClass()).info("Lucky Draw Name is entered");
		}
		if (strTotalOrderValue != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TotalOrderValue, 10);
			GenericMethods.fn_SetTextBoxValue(txt_TotalOrderValue, strTotalOrderValue);
			BaseTest.getLogger(getClass()).info("Total Order Value is entered");
		} else {
			txt_TotalOrderValue.clear();
			BaseTest.getLogger(getClass()).info("Total Order Value is cleared");
		}
		if (strTotalNoofBills != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TotalNoOfBills, 10);
			GenericMethods.fn_SetTextBoxValue(txt_TotalNoOfBills, strTotalNoofBills);
			BaseTest.getLogger(getClass()).info("Total No Of Bills is entered");
		} else {
			txt_TotalNoOfBills.clear();
			BaseTest.getLogger(getClass()).info("Total No Of Bills is cleared");;
		}
		if (ddlRegion != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Region, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_Region, ddlRegion);
			BaseTest.getLogger(getClass()).info("Region is entered");
		} else {
			ddl_Region.clear();
			BaseTest.getLogger(getClass()).info("Region is cleared");
		}
		if (strLoyaltyBalance != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_LoyaltyBalance, 10);
			GenericMethods.fn_SetTextBoxValue(txt_LoyaltyBalance, strLoyaltyBalance);
			BaseTest.getLogger(getClass()).info("Loyalty Balance is entered");
		} else {
			txt_LoyaltyBalance.clear();
			BaseTest.getLogger(getClass()).info("Loyalty Balance is cleared");
		}
		if (ddlCountry != null) {
			ddl_CountryCode.clear();
			ddl_CountryCode.sendKeys(ddlCountry);
			GenericMethods.fnwait(4);
			List<WebElement> ddlList = DriverManager.getWebDriver().findElements(By.xpath("//p[@class='lookupHeader']"));
			for (int i = 0; i < ddlList.size(); i++) {
				if (ddlList.get(i).getText().equalsIgnoreCase(ddlCountry)) {
					ddlList.get(i).click();
				}
			}
			BaseTest.getLogger(getClass()).info("Country Code is Entered");
			if (ddlState != null) {
				if (ddl_CountryCode.isSelected()) {
					GenericMethods.fn_ConditionalWaitForElement("Web", ddl_StateID, 10);
					GenericMethods.fn_SetDropdownBoxValue(ddl_StateID, ddlState);
					BaseTest.getLogger(getClass()).info("State Code is Entered");
					if (ddlCity != null) {
						if (ddl_StateID.isSelected()) {
							GenericMethods.fn_ConditionalWaitForElement("Web", ddl_City, 10);
							GenericMethods.fn_SetDropdownBoxValue(ddl_City, ddlCity);
							BaseTest.getLogger(getClass()).info("City Code is Entered");
						}
					}
				}
			}
		} else {
			ddl_CountryCode.clear();
			BaseTest.getLogger(getClass()).info("Country Code is clear");

		}
		if (ddlBranch != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_BranchID, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_BranchID, ddlBranch);
			BaseTest.getLogger(getClass()).info("Branch is Entered");
			
		}else {
			ddl_BranchID.clear();
			BaseTest.getLogger(getClass()).info("Branch is cleared");
		}

	}

}
