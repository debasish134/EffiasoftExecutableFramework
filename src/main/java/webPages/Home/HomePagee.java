package webPages.Home;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class HomePagee extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	PropertyFileUtility putil=new PropertyFileUtility();

	
	@FindBy(xpath = "//p[text()='Masters']")
	private WebElement master;

	@FindBy(id = "skipTour1")
	private WebElement skipToor;
	
	@FindBy(css  = "#div_Menu")private WebElement menuIcon;


	
	public HomePagee() {
		
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void click_skip() {
		skipToor.click();
	}

	/**
	 * This method will perform logout operation
	 * 
	 * @param driver
	 */
	// body_callbackUserProfile_menuUserProfile
	public void logout_JB_BO() {
		threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		WebElement profileIMG = DriverManager.getWebDriver().findElement(By.id("body_callbackUserProfile_menuUserProfile_DXI0_Img"));
		mouseHover( profileIMG,putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath),DriverManager.getWebDriver());
		WebElement logOutBtn = DriverManager.getWebDriver().findElement(By.xpath("//span[text()='Logout']"));
		WebElement yes_popup = DriverManager.getWebDriver().findElement(By.id("body_popupLogOut_btnLogOutYes_I"));
		threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		logOutBtn.click();
		javascriptClick(yes_popup, DriverManager.getWebDriver());
		//yes_popup.click();
	}////span[text()='Logout']

	/**
	 * This method will click TransactionSalesmanagement options based on which option we can
	 * pass in the Argument
	 * 
	 * @param option
	 * @param driver
	 */
	public void TransactionsalesMangement(String option) {
		//threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		List<WebElement> salesMngmt = DriverManager.getWebDriver().findElements(By.xpath("//div[@class='divLinkMenuText']"));
		
		// frame_index(driver, "BIM_DashboardNew");
		for (WebElement Element : salesMngmt) {
			if (Element.getText().equalsIgnoreCase(option)) {
				JavascriptExecutor js = (JavascriptExecutor) DriverManager.getWebDriver();
				js.executeScript("arguments[0].click()", Element);

			}
		}

	}
	
	/**
	 * This method will click menu option based on the menuoption parameter we pass
	 * @param driver
	 * @param menuOption
	 */
	public void selectMenuOption(String menuOption) {
	/*	By productlocator=By.xpath("//p[text()='"+menuOption+"']");
		waitForElementVisibility(DriverManager.getWebDriver().findElement(productlocator), timeout, DriverManager.getWebDriver());
		WebElement module = DriverManager.getWebDriver().findElement(productlocator);
		//clickCustom(module, "menu Icon", timeout, DriverManager.getWebDriver());
		module.click();*/
		
		WebElement ele = DriverManager.getWebDriver().findElement(By.xpath("//p[text()='"+menuOption+"']"));
		javascriptClick( ele,DriverManager.getWebDriver());


	}
	
	/**
	 * This method will click MasterSalesmanagement options based on which option we can pass in the argument
	 * @param option
	 * @param driver
	 */
	public void mastersalesMangement(String option) {
		WebElement ele = DriverManager.getWebDriver().findElement(By.xpath("//div[text()='"+option+"']"));
		javascriptClick( ele,DriverManager.getWebDriver());
	}
	
	public void clickOnMenu() {
		try {
			clickCustom(menuIcon, "menu icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(HomePagee.class)
			.info(CLASS_NAME + "-" + "menu icon clicked successfully");

		} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click menu icon");
		throw e;
		}
	}
	
	
	public void expandOptionsFromMenu(String optionName) {

		try {
			
			By productLocator = By.xpath("//div[@id='configContainer']//h3[text()='"+optionName+"']");
			waitForElementVisibility(DriverManager.getWebDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getWebDriver());
			WebElement ele = DriverManager.getWebDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(HomePagee.class).info(CLASS_NAME + "-" + "menu feature expand successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to expand feature '" + optionName + "' from menu", e);
			throw e;

		}

	}
	
	
	
	public void waitForLoaderToDisappear(WebDriver driver,int timeInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	    By loaderLocator = By.xpath("//span[contains(text(),'Loading') and contains(@id,'LoadingPanel')]");
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(loaderLocator));
	}
	
	

}
