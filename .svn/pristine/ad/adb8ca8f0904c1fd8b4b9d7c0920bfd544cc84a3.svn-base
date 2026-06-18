package webTests.LoyaltyTypes;

import java.awt.AWTException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.HomePagee;
import webPages.Home.Master.LoyaltyType.LoyaltyTypeSelectionPage;
import webPages.Login.LoginPage;

public class LoyaltyTypeConfigurationTest extends BaseTest {
	
	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	LoginPage loginpage;
	HomePagee homePage;
	PropertyFileUtility propertyFileUtility;
	WebDriverUtility webDriverUtility;
	LoyaltyTypeSelectionPage loyaltyTypeSelectionPage;
	@BeforeMethod
	public void logInToApp() {
		propertyFileUtility=new PropertyFileUtility();
		webDriverUtility=new WebDriverUtility();
		loginpage=new LoginPage();
		homePage=new HomePagee();
		loyaltyTypeSelectionPage=new LoyaltyTypeSelectionPage();
		
		String LoginpageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(propertyFileUtility.getPropertyFileData("loginpageUrl",IpathConstant.propertyFIlepath), LoginpageUrl);
		String USERNAME = propertyFileUtility.getPropertyFileData("username",IpathConstant.propertyFIlepath);
		String PASSWORD = propertyFileUtility.getPropertyFileData("BOpassword",IpathConstant.propertyFIlepath);
		loginpage.login(USERNAME,PASSWORD);
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Back office logIn happen successfully ");
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		

	
	}
	
	
	@Test
	public void validateLoyaltyTypeConfiguration() throws AWTException {
		
		
		/*String homePageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(homePageUrl, propertyFileUtility.getPropertyFileData("HomepageUrl", IpathConstant.propertyFIlepath));
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Back office home Page URL validation successfully ");
		*/
		//select Master from menu option
		homePage.selectMenuOption("Transaction");
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		homePage.selectMenuOption("Masters");
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Master option clicked successfully ");

		//click on loyalty types
		//homePage.TransactionsalesMangement("Loyalty Types");
		homePage.mastersalesMangement("Loyalty Types");
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Loyalty Type clicked successfully ");
		
		//Select loyalty type to configure
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		loyaltyTypeSelectionPage.selectLoyaltyType();
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Bronze Loyalty Type clicked successfully ");
		
		
		
		String orderAmountPerPoint="50";
		String redeemAmountPerPoint="1";
		String joiningBonus="100";
		String amountSpentForJoiningBonus="500";
		String minimumInvoiceAMnt="100";
		//Fill all required details 
		loyaltyTypeSelectionPage.enterDataIntoOrderAmountPerAmountField(orderAmountPerPoint);
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		loyaltyTypeSelectionPage.enterDataIntoRedeemAmountPerAmountField(redeemAmountPerPoint);
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		loyaltyTypeSelectionPage.enterDataIntoJoiningBonusField(joiningBonus);
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		loyaltyTypeSelectionPage.enterDataIntoAmmountSpentTogetJoiningBonusField(amountSpentForJoiningBonus);
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		loyaltyTypeSelectionPage.enterDataIntoMinimumInvoiceAmntField(minimumInvoiceAMnt);
		//click on save icon
		loyaltyTypeSelectionPage.clickLoyaltyTypeSaveIcon();	

	}
	
	
	
	
	@AfterMethod(alwaysRun = true)
	public void logOut() {
		homePage.logout_JB_BO();
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Back office logout happen successfully ");


	}
	

}
