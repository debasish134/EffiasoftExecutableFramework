package JBBackOffice.Masters;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.DriverManager;

public class BackOffice_Dashboard  {

	// AppGrid Tool bar elements
	@FindBy(xpath = "//input[@id = 'body_cmb_QuickLaunch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_cmb_QuickLaunch_B-1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'div_Menu']")
	WebElement btnMenu;
	@FindBy(xpath = "//div[@id = 'body_div_Help']")
	WebElement btnHelp;
	@FindBy(xpath = "//div[@id = 'div_Notification']")
	WebElement btnNotification;
	@FindBy(xpath = "//div[@id = 'body_callbackUserProfile_menuUserProfile_DXI0_P']")
	WebElement btnUserMenu;
	@FindBy(xpath = "//div[@id = 'body_cmb_QuickLaunch_DDD_L_D']")
	WebElement LstSearchBoxElements;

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

	// Confirm Logout Pop-up Element
	@FindBy(xpath = "//div[@id = 'body_popupLogOut_btnLogOutYes_CD']")
	WebElement btnLogoutConfirmYes;
	@FindBy(xpath = "//div[@id = 'body_popupLogOut_btnLogOutNo_CD']")
	WebElement btnLogoutConfirmNo;

	// Login page element for verification
	@FindBy(xpath = "//input[@id = 'AppLogin_txt_UserName_I']")
	WebElement txtUsername;

	public BackOffice_Dashboard() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void Check_Element_Display() {

		if (txtSearchBox.isDisplayed()) {
			//fnWriteSteps("Pass", "Search box is display on screen");
		} else {
			//fnWriteSteps("Fail", "Search box is not display on screen");
		}

		if (imgSearchIcon.isDisplayed()) {
			//fnWriteSteps("Pass", "Search icon is display on screen");
		} else {
			//fnWriteSteps("Fail", "Search icon is not display on screen");
		}

		if (btnMenu.isDisplayed()) {
			//fnWriteSteps("Pass", "Menu button is display on screen");
		} else {
			//fnWriteSteps("Fail", "Menu button is not display on screen");
		}

		if (btnHelp.isDisplayed()) {
			//fnWriteSteps("Pass", "Help button is display on screen");
		} else {
			//fnWriteSteps("Fail", "Help button is not display on screen");
		}

		if (btnNotification.isDisplayed()) {
			//fnWriteSteps("Pass", "Notification button is display on screen");
		} else {
			//fnWriteSteps("Fail", "Notification button is not display on screen");
		}

		if (btnUserMenu.isDisplayed()) {
			//fnWriteSteps("Pass", "UserMenu button is display on screen");
		} else {
			//fnWriteSteps("Fail", "UserMenu button is not display on screen");
		}
		//TakeScreenshots.fn_take_Screenshot_Web("Dashboard button display screenshot");
	}

	public void Check_Element_Enable() {

		if (txtSearchBox.isEnabled()) {
			//fnWriteSteps("Pass", "Search box is enable");
		} else {
			//fnWriteSteps("Fail", "Search box is not enable");
		}

		if (imgSearchIcon.isEnabled()) {
			//fnWriteSteps("Pass", "Search icon is Enable");
		} else {
			//fnWriteSteps("Fail", "Search icon is not Enable");
		}

		if (btnMenu.isEnabled()) {
			//fnWriteSteps("Pass", "Menu button is enable");
		} else {
			//fnWriteSteps("Fail", "Menu button is not enable");
		}

		if (btnHelp.isEnabled()) {
			//fnWriteSteps("Pass", "Help button is enable");
		} else {
			//fnWriteSteps("Fail", "Help button is not enable");
		}

		if (btnNotification.isEnabled()) {
			//fnWriteSteps("Pass", "Notification button is enable");
		} else {
			//fnWriteSteps("Fail", "Notification button is not enable");
		}

		if (btnUserMenu.isEnabled()) {
			//fnWriteSteps("Pass", "UserMenu button is enable");
		} else {
			//fnWriteSteps("Fail", "UserMenu button is not enable");
		}
		//TakeScreenshots.fn_take_Screenshot_Web("Dashboard button Enable screenshot");
	}

	public void fn_Close_MenuList() {
		btnMenu.click();
	}

	public void fn_Open_Notification() {
		btnNotification.click();
	}

	public void fn_Open_Login_UserMenu() {
		btnUserMenu.click();
	}

	public void fn_Open_Help() {
		btnHelp.click();
		String expectedTitle = "Documentation for Just Billing Professional";

		if (DriverManager.getWebDriver().getTitle().equals(expectedTitle)) {
			//fnWriteSteps("Pass", "Help documentation page has open");
		} else {
			//fnWriteSteps("Fail", "Help documentation page has not open");
			//TakeScreenshots.fn_take_Screenshot_Web("Help page not opening.");
		}
	}

	public void fn_Click_Search_Icon() {
		imgSearchIcon.click();
	}

	public void fn_Open_Page(String strPageName) {

		GenericMethods.fnwait(1);
		if (txtSearchBox.isDisplayed() && txtSearchBox.isEnabled()) {
			GenericMethods.fn_WebElement_Highlight("Web", txtSearchBox);
			txtSearchBox.click();
			GenericMethods.fnwait(1);
			txtSearchBox.sendKeys(strPageName);
			GenericMethods.fnwait(2);
		} else {
			//fnWriteSteps("Fail", "Search box either not displaying or not in enable");
			//TakeScreenshots.fn_take_Screenshot_Web("QuickSearchBox not working");
		}

		if (imgSearchIcon.isDisplayed()) {
			imgSearchIcon.click();
		} else {
			//fnWriteSteps("Fail", "SearchIcon is not displaying");
			//TakeScreenshots.fn_take_Screenshot_Web("SearchIcon not working");
		}

	}

	public void fn_Verify_Logout_Process() {

		GenericMethods.fnwait(5);
		if (btnUserMenu.isDisplayed()) {
			btnUserMenu.click();
		} else {
			//fnWriteSteps("Fail", "UserMenu button is not displaying");
			//TakeScreenshots.fn_take_Screenshot_Web("UserMenu button not present");
			Assert.fail("UserMenu button not present");
		}
		GenericMethods.fnwait(2);

		if (btnLogout.isDisplayed()) {
			btnLogout.click();
		} else {
			//fnWriteSteps("Fail", "Logout button is not displaying");
			//TakeScreenshots.fn_take_Screenshot_Web("Logout button not present");
			Assert.fail("Logout button is not displaying");
		}
		GenericMethods.fnwait(2);

		if (btnLogoutConfirmYes.isDisplayed()) {
			btnLogoutConfirmYes.click();
		} else {
			//fnWriteSteps("Fail", "LogoutConfirm 'Yes' button is not displaying");
			//TakeScreenshots.fn_take_Screenshot_Web("LogoutConfirm button not present");
			Assert.fail("LogoutConfirm 'Yes' button is not displaying");
		}
		GenericMethods.fnwait(5);

		if (txtUsername.isDisplayed()) {
			//fnWriteSteps("Pass", "Logout Process completed");
		} else {
			//fnWriteSteps("Fail", "Logout Process didn't complete");
			//TakeScreenshots.fn_take_Screenshot_Web("Logout process not completed");
			Assert.fail("Logout Process didn't complete");
		}
	}

	public void fn_Login_And_Open_Page(String strPageName) {

		String Username = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "Username");
		System.out.println("Username : " + Username);

		String Password = ExcelUtils.fn_Get_Expected_Cell_Value_based_on_Execution_Status(
				ApplicationVariables.loginMasterExcel, "EnvironmentDetails", "Execution", "Yes", "password");
		System.out.println("Password : " + Password);

		BackOffice_Login refLoginBackOffice = new BackOffice_Login();
		refLoginBackOffice.fn_Verify_Login(Username, Password);
		System.out.println("Login Complete");
		
		GenericMethods.fnwait(6);
		btnMenu.click();
		GenericMethods.fnwait(1);

		fn_Open_Page(strPageName);
		GenericMethods.fnwait(5);
	}

}
