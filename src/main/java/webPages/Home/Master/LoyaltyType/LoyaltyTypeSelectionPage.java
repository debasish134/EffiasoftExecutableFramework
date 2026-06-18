package webPages.Home.Master.LoyaltyType;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import mobilePages.Master.Products.ProductCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class LoyaltyTypeSelectionPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@FindBy(id = "body_ParentGrid_appGrid_DXCBtn0Img")
	private WebElement editicon;

	@FindBy(css = "#body_ParentGrid_appGrid_DXPEForm_ef0_OrderAmountPerPoint_0_I")
	private WebElement orderAmountPerAmountEle;

	@FindBy(css = "#body_ParentGrid_appGrid_DXPEForm_ef0_RedeemAmountPerPoint_0_I")
	private WebElement redeemAmountPerAmountEle;

	@FindBy(css = "#body_ParentGrid_appGrid_DXPEForm_ef0_JoiningBonus_0_I")
	private WebElement joiningBonusEle;

	@FindBy(css = "#body_ParentGrid_appGrid_DXPEForm_ef0_MinAmtSpentForJoiningBonus_0_I")
	private WebElement ammountSpentTogetJoiningBonusEle;

	@FindBy(css = "#body_ParentGrid_appGrid_DXPEForm_ef0_MinInvoiceAmount_0_I")
	private WebElement minimumInvoiceAmnt;

	@FindBy(xpath = "//img[@title='Save']")
	private WebElement saveBtn;

	public LoyaltyTypeSelectionPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void selectLoyaltyType() {
		// By locator = By.xpath("//div[text()='" + loyaltyType + "']");
//		By locator = By.cssSelector("[id='body_ParentGrid_appGrid_DXCBtn0Img']");
//		waitForElementVisibility(DriverManager.getWebDriver().findElement(locator), timeout,
//				DriverManager.getWebDriver());
//		WebElement loyalty = DriverManager.getWebDriver().findElement(locator);
//		//actionsDoubleClick(loyalty, timeout, DriverManager.getWebDriver());
//		loyalty.click();
		frameByIndex(2);
		clickCustom(editicon, "menu Icon", TIMEOUT, DriverManager.getWebDriver());
		// javascriptClick( editicon,DriverManager.getWebDriver());

	}

	public void enterDataIntoOrderAmountPerAmountField(String orderAmountPerPoint) throws AWTException {
		// frameByIndex( 2);

		Robot r = new Robot();

		clickCustom(orderAmountPerAmountEle, "menu Icon", TIMEOUT, DriverManager.getWebDriver());
		for (int i = 0; i <= 3; i++) {
			r.keyPress(KeyEvent.VK_BACK_SPACE);
			r.keyRelease(KeyEvent.VK_BACK_SPACE);

		}
		// clearCustom(OrderAmountPerAmount, "OrderAmountPerAmount", timeout,
		// DriverManager.getWebDriver());
		sendKeys(orderAmountPerAmountEle, "orderAmountPerPoint", orderAmountPerPoint, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(LoyaltyTypeSelectionPage.class)
				.info(CLASS_NAME + "-" + "orderAmountPerPoint value entered successful");
		// defaultFrame();
	}

	public void enterDataIntoRedeemAmountPerAmountField(String redeemAmountPerAmount) throws AWTException {
		// frameByIndex(2);
		// clearCustom(RedeemAmountPerAmount, "RedeemAmountPerAmount", timeout,
		// DriverManager.getWebDriver());
		Robot r = new Robot();

		clickCustom(redeemAmountPerAmountEle, "menu Icon", TIMEOUT, DriverManager.getWebDriver());
		for (int i = 0; i <= 2; i++) {
			r.keyPress(KeyEvent.VK_BACK_SPACE);
			r.keyRelease(KeyEvent.VK_BACK_SPACE);

		}
		sendKeys(redeemAmountPerAmountEle, "RedeemAmountPerAmount", redeemAmountPerAmount, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(LoyaltyTypeSelectionPage.class)
				.info(CLASS_NAME + "-" + "redeemAmountPerAmount value entered successful");
		// defaultFrame();
	}

	public void enterDataIntoJoiningBonusField(String joiningBonus) throws AWTException {
		//clearCustom(JoiningBonus, "joiningBonus", timeout, DriverManager.getWebDriver());
		Robot r = new Robot();

		clickCustom(joiningBonusEle, "menu Icon", TIMEOUT, DriverManager.getWebDriver());
		for (int i = 0; i <= 3; i++) {
			r.keyPress(KeyEvent.VK_BACK_SPACE);
			r.keyRelease(KeyEvent.VK_BACK_SPACE);

		}
		sendKeys(joiningBonusEle, "joiningBonus", joiningBonus, TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(LoyaltyTypeSelectionPage.class)
				.info(CLASS_NAME + "-" + "JoiningBonus value entered successful");

	}

	public void enterDataIntoMinimumInvoiceAmntField(String AmntSpentToGetjoiningBonus) throws AWTException {
		//clearCustom(AmmountSpentTogetJoiningBonus, "joiningBonus", timeout, DriverManager.getWebDriver());
		Robot r = new Robot();

		clickCustom(minimumInvoiceAmnt, "menu Icon", TIMEOUT, DriverManager.getWebDriver());
		for (int i = 0; i <= 3; i++) {
			r.keyPress(KeyEvent.VK_BACK_SPACE);
			r.keyRelease(KeyEvent.VK_BACK_SPACE);

		}
		sendKeys(minimumInvoiceAmnt, "joiningBonus", AmntSpentToGetjoiningBonus, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(LoyaltyTypeSelectionPage.class)
				.info(CLASS_NAME + "-" + "AmntSpentToGetjoiningBonus value entered successful");

	}

	
	
	public void enterDataIntoAmmountSpentTogetJoiningBonusField(String AmntSpentToGetjoiningBonus) throws AWTException {
		//clearCustom(AmmountSpentTogetJoiningBonus, "joiningBonus", timeout, DriverManager.getWebDriver());
		Robot r = new Robot();

		clickCustom(ammountSpentTogetJoiningBonusEle, "menu Icon", TIMEOUT, DriverManager.getWebDriver());
		for (int i = 0; i <= 3; i++) {
			r.keyPress(KeyEvent.VK_BACK_SPACE);
			r.keyRelease(KeyEvent.VK_BACK_SPACE);

		}
		sendKeys(ammountSpentTogetJoiningBonusEle, "joiningBonus", AmntSpentToGetjoiningBonus, TIMEOUT,
				DriverManager.getWebDriver());
		BaseTest.getLogger(LoyaltyTypeSelectionPage.class)
				.info(CLASS_NAME + "-" + "AmntSpentToGetjoiningBonus value entered successful");

	}
	
	
	public void clickLoyaltyTypeSaveIcon() {

		clickCustom(saveBtn, "save icon", TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(ProductCreationPage.class)
				.info(CLASS_NAME + "-" + "Loyalty type save icon clicked successfully");
		defaultFrame();
	}

}
