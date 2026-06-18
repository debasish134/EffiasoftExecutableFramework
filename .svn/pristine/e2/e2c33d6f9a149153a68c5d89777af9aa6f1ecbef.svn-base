package webTests.appLogin;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.RetryAnalyser;
import reusableComponents.WebDriverUtility;
import webPages.Home.HomePagee;
import webPages.Login.LoginPage;

@Listeners(reusableComponents.ListnerImplementation.class)
public class VerifyUserLogin extends BaseTest {
	protected PropertyFileUtility putil;
	WebDriverUtility wutil;
	HomePagee hp;
	//protected DriverManager dmanager;
	LoginPage lp;
	@BeforeMethod
	public void before() {
		//dmanager=new DriverManager();
		putil = new PropertyFileUtility();
		wutil=new WebDriverUtility();
		hp=new HomePagee();
		lp=new LoginPage();
	}
	@Test(priority = 1,retryAnalyzer = reusableComponents.RetryAnalyser.class)
	public void validateLoginTest()   {
		RetryAnalyser.setRetryCount(2);
		
		
		String LoginpageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(putil.getPropertyFileData("loginpageUrl",IpathConstant.propertyFIlepath), LoginpageUrl);
		String USERNAME = putil.getPropertyFileData("username",IpathConstant.propertyFIlepath);
		String PASSWORD = putil.getPropertyFileData("BOpassword",IpathConstant.propertyFIlepath);
		lp.login(USERNAME,PASSWORD);
		//Reporter.log("Sucessfully login to App",true);
		
		
	
	}
	
	
	
	
	@Test(priority = 2,retryAnalyzer = reusableComponents.RetryAnalyser.class)
	public void validateLogoutTest() {
		
		//RetryAnalyser.setRetryCount(2);
		
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		String HomepageUrl = DriverManager.getWebDriver().getCurrentUrl();
		Assert.assertEquals(putil.getPropertyFileData("HomepageUrl",IpathConstant.propertyFIlepath), HomepageUrl);
		
		//hp.click_Skip(driver,1);
		//Assert.fail();
		wutil.threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		hp.logout_JB_BO();
		Reporter.log("LogOut From App",true);
		
		
		
	}
	

}
