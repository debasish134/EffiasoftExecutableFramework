package JBBackOffice.Retail;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
//TakeScreenshots;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_Dashboard extends WebDriverUtility {
	@FindBy(xpath = "//input[@id = 'body_cmb_QuickLaunch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id='body_cmb_QuickLaunch_B-1']")
	WebElement imgSearchButton;
	@FindBy(xpath = "//div[@id='div_Menu']")
	WebElement menuButton;
	@FindBy(xpath = "//div[@id='body_div_Help']")
	WebElement referDocForHelp;
	@FindBy(xpath = "//div[@id='div_Notification']")
	WebElement pendingNotification;
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0_P']")
	WebElement btnUserMenu;
	@FindBy(xpath = "//div[@id='card_CRD_SAL_SalesAmountAndCount']")
	WebElement btnSales;
	@FindBy(xpath = "//div[@id='cardPrimaryInfo_CRD_PUR_PurchaseAmountAndCount']")
	WebElement btnPurchase;
	@FindBy(xpath = "//*[@id='card_CRD_SCM_SalePurchaseDue']")
	WebElement btnSalesDue;
	@FindBy(xpath = "//div[@id='card_CRD_FRM_ExpenseAmountAndCount']")
	WebElement btnExpense;
	@FindBy(xpath = "//div[@id='card_CRD_CRM_ReturningCustomers']")
	WebElement btnCustomer;
	@FindBy(xpath = "//*[@id='card_CRD_INV_ItemsAndBelowMinStock']")
	WebElement btnProduct;
	// Elements list present under UserMenu
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0i0_T']")
	WebElement btnMyProfile;
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0i1_T']")
	WebElement btnMyDashboard;
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0i2_T']")
	WebElement btnHowToUse;
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0i3_T']")
	WebElement btnQuickTour;
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0i4_T']")
	WebElement btnSupportLogin;
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0i5_T']")
	WebElement btnLogout;
    @FindBy(xpath = "//*[@id='tabConfig']")
	WebElement clickMaster;
    @FindBy(xpath = "//*[@id='ui-id-17']")
	WebElement clickProductManagement;
    @FindBy(xpath = "//*[@id='ui-id-18']/div[1]/div[2]")
 	WebElement clickProductcategories;

	// Confirm Logout Pop-up Element
	@FindBy(xpath = "//div[@id = 'body_popupLogOut_btnLogOutYes_CD']")
	WebElement btnLogoutConfirmYes;
	@FindBy(xpath = "//div[@id = 'body_popupLogOut_btnLogOutNo_CD']")
	WebElement btnLogoutConfirmNo;

	// Login page element for verification
	@FindBy(xpath = "//input[@id = 'AppLogin_txt_UserName_I']")
	WebElement txtUsername;

	public BackOffice_Retail_Dashboard() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void Check_Element_DisplayIn_Dashboard() {

		if (txtSearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search box is display on screen");
		} else {
			//fnWriteSteps("Fail", "Search box is not display on screen");
		}

		if (imgSearchButton.isDisplayed()) {
			//fnWriteSteps("Pass", "Search icon is display on screen");
		} else {
			//fnWriteSteps("Fail", "Search icon is not display on screen");
		}

		if (menuButton.isDisplayed()) {
			//fnWriteSteps("Pass", "Menu button is display on screen");
		} else {
			//fnWriteSteps("Fail", "Menu button is not display on screen");
		}

		if (referDocForHelp.isDisplayed()) {
			//fnWriteSteps("Pass", "Help button is display on screen");
		} else {
			//fnWriteSteps("Fail", "Help button is not display on screen");
		}

		if (pendingNotification.isDisplayed()) {
			//fnWriteSteps("Pass", "Notification button is display on screen");
		} else {
			//fnWriteSteps("Fail", "Notification button is not display on screen");
		}

		if (btnUserMenu.isDisplayed()) {
			//fnWriteSteps("Pass", "UserMenu button is display on screen");
		} else {
			//fnWriteSteps("Fail", "UserMenu button is not display on screen");
		}
	}

	public void Check_Element_EnabledIn_Dashboard() {
		if (imgSearchButton.isDisplayed()) {
			//fnWriteSteps("Pass", "Search icon is Enabled");
		} else {
			//fnWriteSteps("Fail", "Search icon is not display on screen");
		}
		if (menuButton.isEnabled()) {
			//fnWriteSteps("Pass", "Menu button is Enabled ");
		} else {
			//fnWriteSteps("Fail", "Menu button is not Enabled");
		}
		if (referDocForHelp.isEnabled()) {
			//fnWriteSteps("Pass", "Reference Doc button is Enabled ");
		} else {
			//fnWriteSteps("Fail", "Reference Doc button is not Enabled ");
		}
		if (pendingNotification.isEnabled()) {
			//fnWriteSteps("Pass", "pendingNotification  button is Enabled ");
		} else {
			//fnWriteSteps("Fail", "pendingNotification button is not Enabled ");
		}
		if (btnUserMenu.isEnabled()) {
			//fnWriteSteps("Pass", "UserMenu  button is Enabled ");
		} else {
			//fnWriteSteps("Fail", "UserMenu button is not Enabled ");
		}
		if (txtSearchBox.isEnabled()) {
			//fnWriteSteps("Pass", "Search Box is Enabled");
		} else {
			//fnWriteSteps("Fail", "Search Box is not Enabled");
		}

	}

	public void fn_login_And_Open_Page(String strSearchPage) {

		String Username = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		//System.out.println("Username is:" + Username);

		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		//System.out.println("Password is: " + Password);

		 
		BackOffice_Retail_Login refLoginBackOffice = new BackOffice_Retail_Login();
		refLoginBackOffice.fnVerifly_Login(Username, Password);
		//System.out.println("User login successful");
		
		GenericMethods.fnwait(7);
		menuButton.click();
		GenericMethods.fnwait(5);
		BaseTest.getLogger(getClass()).info("************************Successfully Logged In*************************************");
		fn_Open_SearchPage(strSearchPage);

	}

	public void fn_Open_SearchPage(String strSearchPage) {
		GenericMethods.fnwait(7);
		if (txtSearchBox.isDisplayed() && txtSearchBox.isEnabled()) {
			GenericMethods.fn_WebElement_Highlight("Web", txtSearchBox);
			GenericMethods.fnwait(3);
			txtSearchBox.click();
			GenericMethods.fnwait(3);
			txtSearchBox.sendKeys(strSearchPage);
			GenericMethods.fnwait(2);
		} else {
			//fnWriteSteps("Fail", "Search Box is not displyed or not Enabled ");
			//TakeScreenshots.fn_take_Screenshot_Web("SerchBox not Working");
		}
		if (imgSearchButton.isDisplayed() && imgSearchButton.isEnabled()) {
			GenericMethods.fnwait(2);
			imgSearchButton.click();
		} else {
			//fnWriteSteps("Fail", "SearchBoxIcon Not Displayed");
			//TakeScreenshots.fn_take_Screenshot_Web("SearchBoxIcon Not Displayed");
		}

	}

	public void fn_Logout_Application() {
		GenericMethods.fnwait(3);
		if (btnUserMenu.isDisplayed() && btnUserMenu.isEnabled()) {
			btnUserMenu.click();
		} else {
			//fnWriteSteps("Fail", "User Menu Button is Not Displayed");
			//TakeScreenshots.fn_take_Screenshot_Web("User Menu Button Not Working");
		}
		GenericMethods.fnwait(2);
		if (btnLogout.isDisplayed() && btnLogout.isEnabled()) {
			btnLogout.click();
		} else {
			//fnWriteSteps("Fail", "Logout Button Is Not Displayed ");
			//TakeScreenshots.fn_take_Screenshot_Web("Logout Button Is Not Working");
		}
		GenericMethods.fnwait(3);
		if (btnLogoutConfirmYes.isDisplayed() && btnLogoutConfirmYes.isEnabled()) {
			btnLogoutConfirmYes.click();
		} else {
			//fnWriteSteps("Fail", "LogOut Confirm button YES is not Displayed");
			//TakeScreenshots.fn_take_Screenshot_Web("LogOut Confirm button not Displayed");
		}
		GenericMethods.fnwait(3);

	}

	public void fn_closeMenuList() {
		GenericMethods.fn_ConditionalWaitForElement("web", menuButton, 30);
		if (menuButton.isEnabled()) {
			menuButton.click();
			GenericMethods.fnwait(2);
			//fnWriteSteps("Pass", "Menu List has open");
		} else {
			//fnWriteSteps("Fail", "Menu List has not open");
			//TakeScreenshots.fn_take_Screenshot_Web("Menu List has not open.");
		}

	}

	public void fn_openNotification() {
		if (pendingNotification.isEnabled()) {
			pendingNotification.click();
			GenericMethods.fnwait(2);
			//fnWriteSteps("Pass", "Notification List has open");
		} else {
			//fnWriteSteps("Fail", "Notification List has not open");
			//TakeScreenshots.fn_take_Screenshot_Web("Notification List has not open.");
		}

	}

	public void fn_clickUserMenu() {
		btnUserMenu.click();
	}

	public void fn_clickHelp() {
		GenericMethods.fnwait(3);
		if (referDocForHelp.isDisplayed() && referDocForHelp.isEnabled()) {
			String expectedTitle = "Documentation for Just Billing Professional";

			if (DriverManager.getWebDriver().getTitle().equals(expectedTitle)) {
				//fnWriteSteps("Pass", "Help documentation page has open");
			} else {
				//fnWriteSteps("Fail", "Help documentation page has not open");
				//TakeScreenshots.fn_take_Screenshot_Web("Help page not opening.");
			}

		}
	}
	
	public void fn_ClickOn_Page(){
		String Username = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username is:" + Username);

		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password is: " + Password);

		 
		BackOffice_Retail_Login refLoginBackOffice = new BackOffice_Retail_Login();
		refLoginBackOffice.fnVerifly_Login(Username, Password);
		System.out.println("User login successful");
		
		GenericMethods.fnwait(5);
		if(clickMaster.isDisplayed()){
			clickMaster.click();
		}
		GenericMethods.fnwait(5);
		clickProductManagement.click();
		GenericMethods.fnwait(5);
		clickProductcategories.click();
		GenericMethods.fnwait(1);
	}

}
