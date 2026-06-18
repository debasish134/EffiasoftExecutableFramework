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

public class BackOffice_Retail_CustomerSegments extends WebDriverUtility {
	@FindBy(xpath = "//img[@id='body_ParentGrid_btnAddImg']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_Segment_I']")
	WebElement txt_Segment;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_efnew_BusinessType_callbackFields_txt_TextField_I']")
	WebElement txt_BusinessType;
	// Edit Customer Segments
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_Segment_0_I']")
	WebElement txt_EditSegment;
	@FindBy(xpath = "//input[@id='body_ParentGrid_appGrid_DXPEForm_ef0_BusinessType_0_callbackFields_0_txt_TextField_0_I']")
	WebElement txt_EditBusinessType;

	// Navigation Bar
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btn_Save;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;

	public BackOffice_Retail_CustomerSegments() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	/* clicking on save button */
	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Save, 10);
		if (btn_Save.isDisplayed() && btn_Save.isEnabled()) {
			btn_Save.click();
			BaseTest.getLogger(getClass()).info("Save Button is clicked");

		} else {
			BaseTest.getLogger(getClass()).info("Save Button is not clicked ");
		}

	}
	/* clicking on new button */
	public void fn_Click_On_New_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add Button is clicked");

		} else {
			BaseTest.getLogger(getClass()).info("Add Button is not clicked ");
		}

	}
	/* creating customer segment record */
	public void fn_Send_Values_CustomerSegments(String strSegment, String strBusinessType) {
		if (strSegment != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Segment, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Segment, strSegment);
			BaseTest.getLogger(getClass()).info("Segment is Entered");
		}
		if (strBusinessType != null) {
			if (strBusinessType.equalsIgnoreCase("B2B")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_BusinessType, 10);
				GenericMethods.fn_SetDropdownBoxValue(txt_BusinessType, strBusinessType);
			} else {
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_BusinessType, 10);
				txt_BusinessType.clear();
				txt_BusinessType.sendKeys(strBusinessType);
				GenericMethods.fnwait(4);
				List<WebElement> ddlList = DriverManager.getWebDriver().findElements(By.xpath("//li[@class='ui-menu-item']"));
				for (int i = 0; i < ddlList.size(); i++) {
					if (ddlList.get(i).getText().equalsIgnoreCase(strBusinessType)) {
						ddlList.get(i).click();
					}

				}
			}

		}

	}
	/* modification of customer segment screen */
	public void fn_Edit_CustomerSegments(String strEditSegment, String strEditBusinessType) {
		if (strEditSegment != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditSegment, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EditSegment, strEditSegment);
			BaseTest.getLogger(getClass()).info("Segment is Entered");
		}
		if (strEditBusinessType != null) {
			if (strEditBusinessType.equalsIgnoreCase("B2B")) {
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBusinessType, 10);
				GenericMethods.fn_SetDropdownBoxValue(txt_EditBusinessType, strEditBusinessType);
			} else {
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_EditBusinessType, 10);
				txt_EditBusinessType.clear();
				txt_EditBusinessType.sendKeys(strEditBusinessType);
				GenericMethods.fnwait(4);
				List<WebElement> ddlList = DriverManager.getWebDriver().findElements(By.xpath("//li[@class='ui-menu-item']"));
				for (int i = 0; i < ddlList.size(); i++) {
					if (ddlList.get(i).getText().equalsIgnoreCase(strEditBusinessType)) {
						ddlList.get(i).click();
					}

				}
			}

		}

	}
	/*customer segment record is saved or not */
	public boolean fn_CustomerSegment_Saved_Or_Not(String strCustomerSegments) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCustomerSegments);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strCustomerSegments.trim())) {
				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
				web_Actions.build().perform();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Customer Segment is found");
				break;

			}
		}
		return ActualResult;

	}
	/*click on edit button in customer segment  */
	public boolean fn_Edit_CustomerSegment(String strCustomerSegments) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCustomerSegments);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strCustomerSegments.trim())) {
				GenericMethods.fnwait(4);
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_ParentGrid_appGrid_DXCBtn0']")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Customer Segment is found");
				break;

			}
		}
		return ActualResult;

	}
	/*delete functionality for customer segment  */
	public boolean fn_Delete_CustomerSegment(String strCustomerSegments) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strCustomerSegments);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[1]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 1; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().equals(strCustomerSegments.trim())) {
				DriverManager.getWebDriver().findElement(By.xpath("//a[@id='body_ParentGrid_appGrid_DXCBtn1']")).click();
				DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_ParentGrid_btnConfirm_CD']//img")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Customer Segment is found");
				break;
				

			}
		}
		return ActualResult;

	}
	
	
}
