package webPages.Home.Master.LoyaltyRule;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class LoyaltyRuleConfigurationPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@FindBy(xpath = "//span[.='New']")private WebElement AddNewIcon;
	@FindBy(xpath   = "//label[text()='Loyalty Type']/parent::div/following-sibling::div//img[@id='body_lookup_LoyaltyTypeID_callbackFields_txt_TextField_B1Img']")
	private WebElement loyaltyDropdown;
	
	
	@FindBy(xpath = "//table/tbody/tr/td[@id='body_lookup_UserOrgBranchID_callbackFields_txt_TextField_B1']")
	private WebElement branchDropdown;
	
	@FindBy(css  = "[id='body_txt_RedeemAmountPerPoint_I']")private WebElement redeemAmountPerPoint;
	
	@FindBy(css  = "#body_txt_OrderAmountPerPoint_I")private WebElement OrderAmountPerPointEle;
	@FindBy(css  = "#body_txt_JoiningBonus_I")private WebElement joiningBonus;
	@FindBy(css  = "#body_txt_MinAmtSpentForJoiningBonus_I")private WebElement minAmtSpentForJoiningBonus;
	@FindBy(css  = "body_txt_MinInvoiceAmount_I")private WebElement minInvoiceAmount;
	@FindBy(xpath = "//span[text()='Save & Close']")private WebElement saveAndCloseIcon;


	
	
	public LoyaltyRuleConfigurationPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	public void clickOnAddNewIcon() {
		frameByIndex(2);
		clickCustom(AddNewIcon, "menu Icon", TIMEOUT, DriverManager.getWebDriver());
		defaultFrame();
	}

	//After clicking add icon, dropdown element is present in child popup frame
	
	public void clickOnLoyaltyTypeDropdown() throws AWTException {
		frameByIndex(2);
		clickCustom(loyaltyDropdown, "loyaltyDropdown", TIMEOUT, DriverManager.getWebDriver());
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);


	}
	
	public void clickOnBranchDropdown() throws AWTException {
		clickCustom(branchDropdown, "branchDropdown", TIMEOUT, DriverManager.getWebDriver());
		Robot r=new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

	}
	
	public void enterDataIntoOrderAmountPerAmountField(String orderAmountPerPoint)  {
		
		sendKeys(OrderAmountPerPointEle, "orderAmountPerPoint", orderAmountPerPoint, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "orderAmountPerPoint value entered successful");
	
	}

	public void enterDataIntoRedeemAmountPerAmountField(String redeemAmountPerAmount)  {
	
		sendKeys(redeemAmountPerPoint, "RedeemAmountPerAmount", redeemAmountPerAmount, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "redeemAmountPerAmount value entered successful");
		
	}

	public void enterDataIntoJoiningBonusField(String JoiningBonus) {
 
		sendKeys(joiningBonus, "joiningBonus", JoiningBonus, TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "JoiningBonus value entered successful");

	}

	public void enterDataIntoMinimumInvoiceAmntField(String minimumInvoiceAmnt) throws AWTException {
				
		sendKeys(minInvoiceAmount, "joiningBonus", minimumInvoiceAmnt, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "AmntSpentToGetjoiningBonus value entered successful");

	}

	
	
	public void enterDataIntoAmmountSpentTogetJoiningBonusField(String AmntSpentToGetjoiningBonus) throws AWTException {

		sendKeys(minAmtSpentForJoiningBonus, "joiningBonus", AmntSpentToGetjoiningBonus, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "AmntSpentToGetjoiningBonus value entered successful");

	}
	
	
	public void clickLoyaltyTypeSaveIcon() {

		clickCustom(saveAndCloseIcon, "save icon", TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "Loyalty type save icon clicked successfully");
		defaultFrame();
	}

}
