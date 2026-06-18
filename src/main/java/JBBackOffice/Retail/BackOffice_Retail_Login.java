package JBBackOffice.Retail;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_Login extends WebDriverUtility {
	@FindBy(xpath = "//input[@id = 'AppLogin_txt_UserName_I']")
	WebElement txtUsername;
	
	@FindBy(xpath = "//td[@id = 'AppLogin_txt_Password_CC']")
	//@FindBy(xpath = "//td[@id = 'appLogin_txt_Password_CC']")
	WebElement txtPassword;
	@FindBy(xpath = "//input[@id = 'AppLogin_callbackLanguage_ComboLanguage_I']")
	WebElement selectLanguage;
	@FindBy(xpath = "//div[@id = 'AppLogin_ButtonLogon_CD']")
	WebElement signIn;
	@FindBy(xpath = "//span[@id ='AppLogin_lblMessage']")
	WebElement lblInvalidLogin;
	@FindBy(xpath = "//div[@id = 'AppLogin_rightLinks']")
	WebElement accessYourAccount;
	@FindBy(xpath = "//a[@id = 'supportLink']")
	WebElement supportLink;
	@FindBy(xpath = "//a[@id = 'docLink']")
	WebElement docLink;
	@FindBy(xpath = "//a[@id = 'aboutLink']")
	WebElement aboutLink;
	@FindBy(xpath = "//a[@id = 'contactLink']")
	WebElement linkContact;
	@FindBy(xpath = "//input[@id = 'AppLogin_pwdRecoveryPopup_txtUserName_I']")
	WebElement pwdRecoveryTxtUsername;
	@FindBy(xpath = "//input[@id = 'AppLogin_pwdRecoveryPopup_txtDomain_I']")
	WebElement pwdRecoverytxtPassword;
	@FindBy(xpath = "//span[@id = 'AppLogin_pwdRecoveryPopup_lblPwdMsg']")
	WebElement lblInvalidpopLogin;
	@FindBy(xpath = "//div[@id = 'div_Menu']")
	WebElement btnMenu;
	@FindBy(xpath = "//form[@id = 'form1']")
	WebElement formDashboard;
	@FindBy(xpath="//a[@title='Recover Password']")
	WebElement btn_Cant_Access_Youraccount;
	@FindBy(xpath="//input[@id='AppLogin_pwdRecoveryPopup_txtUserName_I']")
	WebElement txt_UserName;
	@FindBy(xpath="//img[@id='AppLogin_pwdRecoveryPopup_btnRecoverPasswordImg']")
	WebElement btn_Retrieve;
	@FindBy(xpath="//span[@id='AppLogin_pwdRecoveryPopup_lblPwdMsg']")
	WebElement txt_strErrorMsg;
	

	public BackOffice_Retail_Login() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void click_On_Recovery_Password() {
		GenericMethods.fn_ConditionalWaitForElement("web", btn_Cant_Access_Youraccount, 10);
		btn_Cant_Access_Youraccount.click();
	}
	public void click_On_RetrieveButton() {
		GenericMethods.fn_ConditionalWaitForElement("web", btn_Retrieve, 10);
		btn_Retrieve.click();
	}
	public void fnCheckElement_Enabled() {
		DriverManager.getWebDriver().navigate().refresh();
		GenericMethods.fnwait(2);
		if (txtUsername.isEnabled()) {
			//fnWriteSteps("Pass", "User Name Field is Enable");
		} else {
			//fnWriteSteps("Fail", "User Name Field is not Enable");
		}
		if (txtPassword.isEnabled()) {
			//fnWriteSteps("Pass", "Password Field is Enable");
		} else {
			//fnWriteSteps("Fail", "Password Field is not Enable");
		}
		if (selectLanguage.isEnabled()) {
			//fnWriteSteps("Pass", "Language Field is Enable");
		} else {
			//fnWriteSteps("Fail", "Language Field is not Enable");
		}
		if (accessYourAccount.isEnabled()) {
			//fnWriteSteps("Pass", "Forgot Password link is enable");
		} else {
			//fnWriteSteps("Fail", "Forgot Password link is not enable");
		}
		if (signIn.isEnabled()) {
			//fnWriteSteps("Pass", "Sign In button is Enable");
		} else {
			//fnWriteSteps("Fail", "Sign In button is not Enable");
		}
		if (supportLink.isEnabled()) {
			//fnWriteSteps("Pass", "Support link is enable");
		} else {
			//fnWriteSteps("Fail", "Support link is not enable");
		}
		if (docLink.isEnabled()) {
			//fnWriteSteps("Pass", "documentation link is enable");
		} else {
			//fnWriteSteps("Fail", "documentation link is not enable");
		}
		if (aboutLink.isEnabled()) {
			//fnWriteSteps("Pass", "about link is enable");
		} else {
			//fnWriteSteps("Fail", "about link is not enable");
		}
		if (linkContact.isEnabled()) {
			//fnWriteSteps("Pass", "Contact link is enable");
		} else {
			//fnWriteSteps("Fail", "contact link is not enable");
		}
	}

	public void fnCheckElement_Display() {
		DriverManager.getWebDriver().navigate().refresh();
		GenericMethods.fnwait(2);
		if (txtUsername.isDisplayed()) {
			//fnWriteSteps("Pass", "User Name Field is display on screen");
		} else {
			//fnWriteSteps("Fail", "User Name Field is not display on screen");
		}
		if (txtPassword.isDisplayed()) {
			//fnWriteSteps("Pass", "Password Field is display on screen");
		} else {
			//fnWriteSteps("Fail", "Password Field is not display on screen");
		}
		if (selectLanguage.isDisplayed()) {
			//fnWriteSteps("Pass", "Language Field is display on screen");
		} else {
			//fnWriteSteps("Fail", "Language Field is not display on screen");
		}
		if (accessYourAccount.isDisplayed()) {
			//fnWriteSteps("Pass", "Forgot Password link is display on screen");
		} else {
			//fnWriteSteps("Fail", "Forgot Password link is not display on screen");

		}
		if (signIn.isDisplayed()) {
			//fnWriteSteps("Pass", "Sign In button is display on screen");
		} else {
			//fnWriteSteps("Fail", "Sign In button is not display on screen");
		}
		if (supportLink.isDisplayed()) {
			//fnWriteSteps("Pass", "Support link is display on screen");
		} else {
			//fnWriteSteps("Fail", "Support link is not display on screen");
		}
		if (docLink.isDisplayed()) {
			//fnWriteSteps("Pass", "documentation link is display on screen");
		} else {
			//fnWriteSteps("Fail", "documentation link is not display on screen");
		}
		if (aboutLink.isDisplayed()) {
			//fnWriteSteps("Pass", "about link is display on screen");
		} else {
			//fnWriteSteps("Fail", "about link is not display on screen");
		}
		if (linkContact.isDisplayed()) {
			//fnWriteSteps("Pass", "Contact link is display on screen");
		} else {
			//fnWriteSteps("Fail", "contact link is not display on screen");
		}
	}

	public boolean fnVerifly_Login(String Username, String Password) {
		boolean WebElement=false;
		DriverManager.getWebDriver().navigate().refresh();
		GenericMethods.fnwait(2);
		if (txtUsername.isDisplayed()) {
			txtUsername.sendKeys(Username);
		} else {
			//fnWriteSteps("Fail", "UserName is Not Displayed");
		}
		GenericMethods.fnwait(2);
		if (txtPassword.isDisplayed()) {
			//System.out.println("Password is Displayed");
			GenericMethods.fnwait(2);
			Actions actPassword = new Actions(DriverManager.getWebDriver());
			actPassword.moveToElement(txtPassword);
			GenericMethods.fn_WebElement_Highlight("Web", txtPassword);
			actPassword.click();
			actPassword.sendKeys(Password);
			actPassword.build().perform();
		} else {
			//fnWriteSteps("Fail", "Password is Not Displayed");
		}
		GenericMethods.fnwait(2);
		if (signIn.isDisplayed()) {
			signIn.click();
			//fnWriteSteps("Pass", "UserName is Not Displayed");
		} else {
			//fnWriteSteps("Fail", "Sign In Button is Not Displayed");
		}
		GenericMethods.fnwait(10);
		if (btnMenu.isDisplayed()) {
			WebElement = btnMenu.isDisplayed();
		}
		return WebElement;
	}

	public boolean fnLoginWithOut_UserName(String Password) {
		boolean WebElement=false;
		DriverManager.getWebDriver().navigate().refresh();
		if (txtUsername.isDisplayed()) {
			txtUsername.clear();
			//fnWriteSteps("Pass", "Application restrict user to login without Username");
		} else {
			//fnWriteSteps("Fail", "UserName is Not Displayed");
		}
		GenericMethods.fnwait(2);
		if (txtPassword.isDisplayed()) {
			Actions actPassword = new Actions(DriverManager.getWebDriver());
			actPassword.moveToElement(txtPassword);
			GenericMethods.fn_WebElement_Highlight("Web", txtPassword);
			actPassword.click();
			actPassword.sendKeys(Password);
			actPassword.build().perform();
			//fnWriteSteps("Pass", "Application restrict user to login without Username");
		} else {
			//fnWriteSteps("Fail", "Password is Not Displayed");
		}
		GenericMethods.fnwait(2);
		if (signIn.isDisplayed()) {
			signIn.click();
		} else {
			//fnWriteSteps("Fail", "SignIn field is Not Displayed");
		}
		GenericMethods.fnwait(2);
		GenericMethods.fnwait(10);
		if (txtUsername.isDisplayed()) {
			WebElement = txtUsername.isDisplayed();
		}
		return WebElement;
	}

	public boolean fnLoginWithOut_Password(String UserName) {
		boolean WebElement = false;
		DriverManager.getWebDriver().navigate().refresh();
		if (txtUsername.isDisplayed()) {
			txtUsername.sendKeys(UserName);
		} else {
			//fnWriteSteps("Fail", "UserName is Not Displayed");
		}
		GenericMethods.fnwait(2);
		if (txtPassword.isDisplayed()) {
			Actions act = new Actions(DriverManager.getWebDriver());
			act.moveToElement(txtPassword);
			act.click();
			act.build().perform();
			act.sendKeys(Keys.BACK_SPACE);
			act.build().perform();
		} else {
			//fnWriteSteps("Fail", "Password field is not displaying in UI.");
		}
		GenericMethods.fnwait(2);
		if (signIn.isDisplayed()) {
			signIn.click();
		} else {
			//fnWriteSteps("Fail", "SignIn field is Not Displayed");
		}
		GenericMethods.fnwait(2);
		if (txtUsername.isDisplayed()) {
			WebElement = txtUsername.isDisplayed();
		}
		return WebElement;
	}

	public boolean fnLoginWithOut_UserNameAndPassword() {
		boolean WebElement = false;
		if (signIn.isDisplayed()) {
			signIn.click();
		} else {
			//fnWriteSteps("Fail", "SignIn button is not displaying");
		}
		GenericMethods.fnwait(2);
		if (txtUsername.isDisplayed()) {
			WebElement = txtUsername.isDisplayed();
			if (txtPassword.isDisplayed()) {
				WebElement = txtPassword.isDisplayed();
			}
		}
		return WebElement;
	}
	public String  check_Recovery_Password(String strRecoveryMail) {
		click_On_Recovery_Password();
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txt_UserName, strRecoveryMail);
		GenericMethods.fnwait(3);
		click_On_RetrieveButton();
		GenericMethods.fnwait(3);
		String strErrorMsg=txt_strErrorMsg.getText();
		return strErrorMsg;
		
		
		
	}

}
