package webTests.LoyaltyRules;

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
import webPages.Home.Master.LoyaltyRule.LoyaltyRuleConfigurationPage;
import webPages.Login.LoginPage;
import webTests.LoyaltyTypes.LoyaltyTypeConfigurationTest;

public class LoyaltyRuleConfigurationTest extends BaseTest {

	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	LoginPage loginpage;
	HomePagee homePage;
	PropertyFileUtility propertyFileUtility;
	WebDriverUtility webDriverUtility;
	LoyaltyRuleConfigurationPage loyaltyRuleConfiguration;
	@BeforeMethod
	public void logInToApp() {
		propertyFileUtility = new PropertyFileUtility();
		webDriverUtility = new WebDriverUtility();
		loginpage = new LoginPage();
		homePage = new HomePagee();
		loyaltyRuleConfiguration=new LoyaltyRuleConfigurationPage();
		String LoginpageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(propertyFileUtility.getPropertyFileData("loginpageUrl", IpathConstant.propertyFIlepath),
				LoginpageUrl);
		String USERNAME = propertyFileUtility.getPropertyFileData("username", IpathConstant.propertyFIlepath);
		String PASSWORD = propertyFileUtility.getPropertyFileData("BOpassword", IpathConstant.propertyFIlepath);
		loginpage.login(USERNAME, PASSWORD);
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class)
				.info(className + "Back office logIn happen successfully ");
		webDriverUtility.threadSleep(
				propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

	}
	
	
	@Test
	public void validateLoyaltyRuleConfiguration() throws AWTException {
		homePage.selectMenuOption("Transaction");
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		homePage.selectMenuOption("Masters");
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Master option clicked successfully ");

		//click on loyalty types
		//homePage.TransactionsalesMangement("Loyalty Types");
		homePage.mastersalesMangement("Loyalty Rules");
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Loyalty Type clicked successfully ");
		
		//Select loyalty type to configure
		webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		loyaltyRuleConfiguration.clickOnAddNewIcon();
		
		//select loyalty type from dropdown
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		//
		//loyaltyRuleConfiguration.clickOnLoyaltyTypeDropdown();
		//webDriverUtility.threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		//loyaltyRuleConfiguration.clickOnBranchDropdown();
		
		
		String orderAmountPerPoint="100";
		String redeemAmountPerPoint="1";
		String joiningBonus="100";
		String amountSpentForJoiningBonus="500";
		String minimumInvoiceAMnt="100";
		
		
		loyaltyRuleConfiguration.enterDataIntoOrderAmountPerAmountField(orderAmountPerPoint);
		loyaltyRuleConfiguration.enterDataIntoRedeemAmountPerAmountField(redeemAmountPerPoint);
		loyaltyRuleConfiguration.enterDataIntoJoiningBonusField(joiningBonus);
		loyaltyRuleConfiguration.enterDataIntoAmmountSpentTogetJoiningBonusField(amountSpentForJoiningBonus);
		loyaltyRuleConfiguration.enterDataIntoMinimumInvoiceAmntField(minimumInvoiceAMnt);
		loyaltyRuleConfiguration.clickLoyaltyTypeSaveIcon();
		
		
		
	}
	
	
	
	
	
	@AfterMethod(alwaysRun = true)
	public void logOut() {
		homePage.logout_JB_BO();
		BaseTest.getLogger(LoyaltyTypeConfigurationTest.class).info(className+"Back office logout happen successfully ");


	}

}
