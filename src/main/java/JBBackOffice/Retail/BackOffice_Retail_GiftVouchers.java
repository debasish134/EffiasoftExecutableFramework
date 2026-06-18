package JBBackOffice.Retail;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_GiftVouchers extends WebDriverUtility {
	@FindBy(xpath = "//div[@id='body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//img[@id='body_ParentGrid_ctl00_btnDeleteImg']")
	WebElement btn_Delete;
	@FindBy(xpath = "//input[@id='body_ParentGrid_txt_CustomSearch_I']")
	WebElement txt_SearchBox;

	// Adding elements'
	@FindBy(xpath = "//input[@id='body_txt_VoucherPrefix_I']")
	WebElement txt_VoucherPrefix;
	@FindBy(xpath = "//input[@id='body_txt_NoOfVouchers_I']")
	WebElement txt_NoVouchers;
	@FindBy(xpath = "//input[@id='body_date_IssueDate_I']")
	WebElement txt_DateofIssue;
	@FindBy(xpath = "//input[@id='body_txt_MinimumSalesAmount_I']")
	WebElement txt_MinimumSalesAmount;
	@FindBy(xpath = "//input[@id='body_date_ExpiryDate_I']")
	WebElement txt_ExpirationDate;
	@FindBy(xpath = "//input[@id='body_txt_Amount_I']")
	WebElement txt_Amount;
	@FindBy(xpath = "//input[@id='body_lookup_IssuedToCustomerID_callbackFields_txt_TextField_I']")
	WebElement txt_IssuedtoCustomer;
	@FindBy(xpath = "//img[@id='body_lookup_UserOrgBranchID_callbackFields_txt_TextField_B1Img']/ancestor::td/preceding-sibling::td//input")
	//@FindBy(xpath = "//img[@id='body_lookup_UserOrgBranchID_callbackFields_txt_TextField_B1Img']")
	WebElement txt_UserOrganizationBranchName;
	// navigation bar
	@FindBy(xpath = "//div[@id='body_btnSaveAndClose']")
	WebElement btn_SaveAndClose;

	public BackOffice_Retail_GiftVouchers() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void fn_Click_On_New_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if (btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Add button is not working fine");
		}

	}

	public void fn_Click_On_Save_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_SaveAndClose, 10);
		if (btn_SaveAndClose.isDisplayed() && btn_SaveAndClose.isEnabled()) {
			btn_SaveAndClose.click();
			BaseTest.getLogger(getClass()).info("Save And Close button is working fine");
		} else {
			BaseTest.getLogger(getClass()).info("Save And Close button is not working fine");
		}

	}

	public int fn_Check_GiftVouchers() {
		GenericMethods.fnwait(5);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr"));
		return tableRows.size();
	}

	public void fn_Send_Values_GiftVouchers(String strVoucherPrefix, String strNoofVouchers, String strDateofIssue,
			String strMinimumSalesAmount, String strExpirationDate, String strAmount, String strIssuedtoCustomer,
			String strUserOrganizationBranchName) {
		DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		if (strVoucherPrefix != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_VoucherPrefix, 10);
			GenericMethods.fn_SetTextBoxValue(txt_VoucherPrefix, strVoucherPrefix);
			BaseTest.getLogger(getClass()).info("Voucher Prefix is Entered");
		} else {
			txt_VoucherPrefix.clear();
			BaseTest.getLogger(getClass()).info("Voucher Prefix is cleared");
		}
		if (strNoofVouchers != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_NoVouchers, 10);
			GenericMethods.fn_SetTextBoxValue(txt_NoVouchers, strNoofVouchers);
			BaseTest.getLogger(getClass()).info("No of Vouchers is Entered");
		}
		if (strDateofIssue != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_DateofIssue, 10);
			GenericMethods.fn_SetTextBoxValue(txt_DateofIssue, strDateofIssue);
			BaseTest.getLogger(getClass()).info("Date of Issue is Entered");
		} else {
			// txt_DateofIssue.clear();
			// BaseTest.getLogger(getClass()).info("Date of Issue is cleared");
		}
		if (strMinimumSalesAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_MinimumSalesAmount, 10);
			GenericMethods.fn_SetTextBoxValue(txt_MinimumSalesAmount, strMinimumSalesAmount);
			BaseTest.getLogger(getClass()).info("Minimum Sales Amount is Entered");
		}
		if (strExpirationDate != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ExpirationDate, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ExpirationDate, strExpirationDate);
			BaseTest.getLogger(getClass()).info("Date of Issue is Entered");
		} else {
			// txt_ExpirationDate.clear();
			// BaseTest.getLogger(getClass()).info("Date of Issue is cleared");
		}
		if (strAmount != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Amount, 10);
			// GenericMethods.fn_SetTextBoxValue(txt_Amount, strAmount);
			txt_Amount.clear();
			txt_Amount.sendKeys(strAmount);

			BaseTest.getLogger(getClass()).info("Amount is Entered");
		}
		if (strIssuedtoCustomer != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_IssuedtoCustomer, 10);
			GenericMethods.fn_SetDropdownBoxValue(txt_IssuedtoCustomer, strIssuedtoCustomer);
			BaseTest.getLogger(getClass()).info("Issued to Customer is Entered");
		} else {
			txt_IssuedtoCustomer.clear();
			BaseTest.getLogger(getClass()).info("Issued to Customer is cleared");
		}
		if (txt_UserOrganizationBranchName.isDisplayed()) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_UserOrganizationBranchName, 10);
			//GenericMethods.fn_SetDropdownBoxValue(txt_UserOrganizationBranchName, strUserOrganizationBranchName);
			txt_UserOrganizationBranchName.click();
			GenericMethods.fnwait(2);
			txt_UserOrganizationBranchName.sendKeys(Keys.ARROW_DOWN);
			txt_UserOrganizationBranchName.sendKeys(Keys.ENTER);
			BaseTest.getLogger(getClass()).info("Branch name Entered");
		} else {
			txt_UserOrganizationBranchName.clear();
			BaseTest.getLogger(getClass()).info("Branch Name is cleared");
		}
	}
	
	
	
	public boolean fn_Delete_GiftVochers1(String strDateofIssue) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDateofIssue);
		GenericMethods.fnwait(2);
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
		btn_Delete.click();
		DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
		ActualResult = true;
		return ActualResult;
		
	}
	
	
	
	

	public boolean fn_Delete_GiftVochers(String strDateofIssue) {
		GenericMethods.fnwait(10);
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_SearchBox, 10);
		GenericMethods.fn_SetTextBoxValue(txt_SearchBox, strDateofIssue);
		GenericMethods.fnwait(2);
		List<WebElement> tableRows = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGrid_appGrid_DXMainTable']//tbody//tr//td[3]"));
		BaseTest.getLogger(getClass()).info("finding number of rows in the table");
		for (int i = 2; i < tableRows.size(); i++) {
			if (tableRows.get(i).getText().trim().contains(strDateofIssue)) {
				BaseTest.getLogger(getClass()).info("Sale OrderType is found");

//				Actions web_Actions = new Actions(DriverManager.getWebDriver()).click(tableRows.get(i));
//				web_Actions.build().perform();
				GenericMethods.fn_ConditionalWaitForElement("Web", btn_Delete, 10);
				btn_Delete.click();
				DriverManager.getWebDriver().findElement(By.xpath("//img[@id='body_appConfirm_btnConfirmImg']")).click();
				ActualResult = true;
				BaseTest.getLogger(getClass()).info("Loyalty Type is found");
				break;

			}
		}
		return ActualResult;

	}
}
