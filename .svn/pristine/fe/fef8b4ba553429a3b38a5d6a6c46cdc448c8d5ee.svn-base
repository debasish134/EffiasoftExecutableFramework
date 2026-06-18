package mobileTests.Registration;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import mobilePages.Registration.PermissionPage;
import mobilePages.Registration.SignInPage;
import mobilePages.Registration.WelComeBackPage;
import mobilePages.Registration.WelcomePage;
import reusableComponents.BaseTest;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
@Listeners(reusableComponents.ListnerImplementation.class)
public class VerifyExistingUserRegistrationTest extends BaseTest

{
	WelcomePage wp;
	PermissionPage pp;
	WelComeBackPage wbp;
	SignInPage sp;
	WebDriverUtility wutil;
	PropertyFileUtility putil;
	//DriverManager dmanager;
	@BeforeMethod
	public void startrecording() {
	//dmanager=new DriverManager();
		//AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

		putil = new PropertyFileUtility();
		//androidDriver.activateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
		wutil = new WebDriverUtility();
		//srutil.startRecording();
		wp=new WelcomePage();
		wbp=new WelComeBackPage();
		sp=new SignInPage();
		pp=new PermissionPage();
	}
	
@Test
public void validateExistingUserRegistartionTest() {
	
	
	
	//wp.clickAlreadyRegisterWithJB();;
	wp.clickAlreadyRegisterWithJB();
	
    wbp.clickOnAgreeButton();		
	wbp.loginUsingOrgCodeAndAccId();
	new WebDriverUtility().threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
	
	sp.signInExistingUser();
}

@AfterMethod(alwaysRun = true)
public void stoprecording() {
//	AndroidDriver androidDriver = (AndroidDriver) DriverManager.getMobileDriver();

	//androidDriver.terminateApp(putil.getPropertyFileData("androidApppackage", IpathConstant.propertyFIlepath));
}

}
