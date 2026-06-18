package webPages.Login;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;
/**
 * This class used to login into JB_BO
 */
public class LoginPage extends WebDriverUtility {
	
	@FindBy(id = "AppLogin_txt_UserName_I")
	private WebElement usernameEdt;
	
	
	@FindBy(xpath = "//input[@id='AppLogin_txt_Password_I_CLND' and @type='text']")
	private WebElement passwordEdt;
	
	@FindBy(xpath = "//span[text()='Sign In']")
	private WebElement signBtn;
	
	public LoginPage() {
	
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	
	/**
	 * This method is used to log-in into JB_BO
	 * @param username
	 * @param password
	 * @throws InterruptedException 
	 */
	public void login(String username,String password) {
		usernameEdt.sendKeys(username,Keys.TAB,password);
//		usernameEdt.sendKeys(username);
//		passwordEdt.click();
//		passwordEdt.sendKeys(password);
//		new Java_Utility().robot();
		//sendkeys(usernameEdt, "Username", username,Keys.TAB,password);
	//	sendkeys(passwordEdt, "password", password);
		signBtn.click();              
}
}
