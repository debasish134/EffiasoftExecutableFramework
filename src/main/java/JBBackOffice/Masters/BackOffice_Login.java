package JBBackOffice.Masters;




import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
//TakeScreenshots;
import reusableComponents.DriverManager;

public class BackOffice_Login  {

	@FindBy(xpath = "//input[@id = 'AppLogin_txt_UserName_I']")
	WebElement txtUsername;
	@FindBy(xpath = "//td[@id = 'AppLogin_txt_Password_CC']")
	WebElement txtPassowrd;
	@FindBy(xpath = "//input[@id = 'AppLogin_callbackLanguage_ComboLanguage_I']")
	WebElement lookupLanguage;
	@FindBy(xpath = "//div[@id = 'AppLogin_ButtonLogon_CD']")
	WebElement btnSingIn;
	@FindBy(xpath = "//div[@id = 'AppLogin_rightLinks']")
	WebElement linkForgotPassword;
	@FindBy(xpath = "//img[@src = '/Images/site_seal_logo.png']")
	WebElement imgComodoSecure;
	@FindBy(xpath = "//a[@id = 'supportLink']")
	WebElement linkSupport;
	@FindBy(xpath = "//a[@id = 'docLink']")
	WebElement linkDocumentation;
	@FindBy(xpath = "//a[@id = 'aboutLink']")
	WebElement linkAbout;
	@FindBy(xpath = "//a[@id = 'contactLink']")
	WebElement linkContact;
	@FindBy(xpath = "//span[@id = 'AppLogin_lblMessage']")
	WebElement lblInvalidLogin;
	@FindBy(xpath = "//table[@id = 'AppLogin_txt_Password_ET']")
	WebElement tblPassword;
	@FindBy(xpath = "//table[@id = 'AppLogin_txt_UserName_ET']")
	WebElement tblUsername;

	// Dashboard Page Element for Login Verification Since Title is same throughout
	@FindBy(xpath = "//div[@id = 'div_Menu']")
	WebElement btnMenu;
	@FindBy(xpath = "//form[@id = 'form1']")
	WebElement formDashboard;

	public BackOffice_Login() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void Check_Element_Enable() {
		if (txtUsername.isEnabled()) {
			//fnWriteSteps("Pass", "Username field is enable");
		} else {
			//fnWriteSteps("Fail", "Username field is not enable");
		}

		if (txtPassowrd.isEnabled()) {
			//fnWriteSteps("Pass", "Password field is enable");
		} else {
			//fnWriteSteps("Fail", "Password field is not enable");
		}

		if (lookupLanguage.isEnabled()) {
			//fnWriteSteps("Pass", "Language field is enable");
		} else {
			//fnWriteSteps("Fail", "Language field is not enable");
		}

		if (btnSingIn.isEnabled()) {
			//fnWriteSteps("Pass", "SingIn button is enable");
		} else {
			//fnWriteSteps("Fail", "SingIn button is not enable");
		}

		if (linkForgotPassword.isEnabled()) {
			//fnWriteSteps("Pass", "Forgot Password link is enable");
		} else {
			//fnWriteSteps("Fail", "Forgot Password link is not enable");
		}
	}

	public void Check_Element_Display() {

		if (txtUsername.isDisplayed()) {
			//fnWriteSteps("Pass", "Username field is display on screen");
		} else {
			//fnWriteSteps("Fail", "Username field is not display on screen");
			Assert.fail("Username field is not display on screen");
		}

		if (txtPassowrd.isDisplayed()) {
			//fnWriteSteps("Pass", "Password field is display on screen");
		} else {
			//fnWriteSteps("Fail", "Password field is not display on screen");
			Assert.fail("Password field is not display on screen");
		}

		if (lookupLanguage.isDisplayed()) {
			//fnWriteSteps("Pass", "Language field is display on screen");
		} else {
			//fnWriteSteps("Fail", "Language field is not display on screen");
			Assert.fail("Language field is not display on screen");
		}

		if (btnSingIn.isDisplayed()) {
			//fnWriteSteps("Pass", "SingIn button is display on screen");
		} else {
			//fnWriteSteps("Fail", "SingIn button is not display on screen");
			Assert.fail("SingIn button is not display on screen");
		}

		if (linkForgotPassword.isDisplayed()) {
			//fnWriteSteps("Pass", "Forgot Password link is display on screen");
		} else {
			//fnWriteSteps("Fail", "Forgot Password link is not display on screen");
			Assert.fail("Forgot Password link is not display on screen");
		}

	/*	if (imgComodoSecure.isDisplayed()) {
			//fnWriteSteps("Pass", "Comodo Secure image is display on screen");
		} else {
			//fnWriteSteps("Fail", "Comodo Secure image is not display on screen");
			Assert.fail("Comodo Secure image is not display on screen");
		}*/

		if (linkSupport.isDisplayed()) {
			//fnWriteSteps("Pass", "Support link is display on screen");
		} else {
			//fnWriteSteps("Fail", "Support link is not display on screen");
			Assert.fail("Support link is not display on screen");
		}

		if (linkDocumentation.isDisplayed()) {
			//fnWriteSteps("Pass", "Documentation link is display on screen");
		} else {
			//fnWriteSteps("Fail", "Documentation link is not display on screen");
			Assert.fail("Documentation link is not display on screen");
		}

		if (linkAbout.isDisplayed()) {
			//fnWriteSteps("Pass", "About link is display on screen");
		} else {
			//fnWriteSteps("Fail", "About link is not display on screen");
			Assert.fail("About link is not display on screen");
		}

		if (linkContact.isDisplayed()) {
			//fnWriteSteps("Pass", "Contact link is display on screen");
		} else {
			//fnWriteSteps("Fail", "Contact link is not display on screen");
			Assert.fail("Contact link is not display on screen");
		}
		
	}

	public void fn_Verify_Login(String strUserName, String strPassword) {

		Actions actUserName = new Actions(DriverManager.getWebDriver());
		actUserName.moveToElement(txtUsername);
		GenericMethods.fn_WebElement_Highlight("Web", txtUsername);
		actUserName.click();
		actUserName.sendKeys(strUserName);
		actUserName.build().perform();

		Actions actPassword = new Actions(DriverManager.getWebDriver());
		actPassword.moveToElement(txtPassowrd);
		GenericMethods.fn_WebElement_Highlight("Web", txtPassowrd);
		actPassword.click();
		actPassword.sendKeys(strPassword);
		actPassword.build().perform();

		if (btnSingIn.isDisplayed()) {
			GenericMethods.fn_WebElement_Highlight("Web", btnSingIn);
			btnSingIn.click();
		} else {
			//fnWriteSteps("Fail", "Sign-in field is not displaying on UI");
		}

		GenericMethods.fn_ConditionalWaitForElement("Web", btnMenu, 30);
		
		if (btnMenu.isDisplayed()) {
			//fnWriteSteps("Pass", "Application login successful");
			//TakeScreenshots.fn_take_Screenshot_Web("Successful_Login");
		} else {
			//fnWriteSteps("fail", "Application login is not successful");
			//TakeScreenshots.fn_take_Screenshot_Web("Unsuccessful_Login");
		}
		GenericMethods.fnwait(10);
	}

	public void fn_Login_Restriction_Without_UsernameAndPassword() {

		if (btnSingIn.isDisplayed()) {
			btnSingIn.click();
		} else {
			//fnWriteSteps("Fail", "Sign-In button is not displaying on UI.");
		}

		if (txtUsername.isDisplayed()) {
			//fnWriteSteps("Pass", "Application stopped user to login without credential");
		} else {
			//fnWriteSteps("Fail", "Application allowed user to login without credential");
		}
	}

	public void fn_Login_Restriction_Without_Username(String strPassword) {
		if (txtUsername.isDisplayed()) {
			txtUsername.clear();
		} else {
			//fnWriteSteps("Fail", "Username field is not displaying in UI.");
		}

		if (txtPassowrd.isDisplayed()) {
			Actions act = new Actions(DriverManager.getWebDriver());
			act.moveToElement(txtPassowrd);
			act.click();
			act.sendKeys(strPassword);
			act.build().perform();
		} else {
			//fnWriteSteps("Fail", "Password field is not displaying in UI.");
		}

		if (btnSingIn.isDisplayed()) {
			btnSingIn.click();
		} else {
			//fnWriteSteps("Fail", "Sign-In field is not displaying in UI.");
		}

		if (txtUsername.isDisplayed()) {
			//fnWriteSteps("Pass", "Application restrict user to login without Username");
		} else {
			//fnWriteSteps("Fail", "Application allow user to login without Username");
		}
	}

	public void fn_Login_Restriction_Without_Password(String strUsername) {
		if (txtUsername.isDisplayed()) {
			txtUsername.clear();
			txtUsername.sendKeys(strUsername);
		} else {
			//fnWriteSteps("Fail", "Username field is not displaying in UI.");
		}

		if (txtPassowrd.isDisplayed()) {
			Actions act = new Actions(DriverManager.getWebDriver());
			act.moveToElement(txtPassowrd);
			act.click();
			act.build().perform();
		} else {
			//fnWriteSteps("Fail", "Password field is not displaying in UI.");
		}

		if (btnSingIn.isDisplayed()) {
			btnSingIn.click();
		} else {
			//fnWriteSteps("Fail", "Sign-In field is not displaying in UI.");
		}

		if (txtUsername.isDisplayed()) {
			//fnWriteSteps("Pass", "Application stopped user to login without password");
		} else {
			//fnWriteSteps("Fail", "Application allow user to login without password");
		}
	}

}
