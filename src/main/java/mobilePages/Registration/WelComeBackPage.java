package mobilePages.Registration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class WelComeBackPage extends WebDriverUtility {
	PropertyFileUtility putil=new PropertyFileUtility();
		WebDriverUtility util= new WebDriverUtility();

	@AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Welcome')]")private WebElement welcomeback;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Organization Code\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='title-label' and @label='Organization Code']")
	private WebElement organizationCodeHeader;
	
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_org_code']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeTextField")
	private WebElement organizationCodeTextField;  
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/headerTxtView\" and @text=\"Account ID\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Account ID']")
	private WebElement accountIdheader;    
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_account_id']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeWindow/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeTextField")
	private WebElement accountIdTextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Next']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Next' and @label='Next']")
	private WebElement nextHeader;
	@AndroidFindBy(accessibility = "Proceed")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Next' and @label='Next']")
	private WebElement nextIcon;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
	private WebElement done;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='I Agree']")
		private WebElement iAgree;
	
	
	
	
	
	public WelComeBackPage() {
		
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()),this);

	}
	//orgCode

       public void loginUsingOrgCodeAndAccId() {
		String timeout = putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
		try {
		String orgHeaderText = getAttributeValue(organizationCodeHeader,  DriverManager.getMobileDriver(), timeout,"label");
		Assert.assertEquals(orgHeaderText, "Organization Code");
		sendKeys(organizationCodeTextField, "orgTextField", putil.getPropertyFileData("orgCode", IpathConstant.propertyFIlepath), timeout, DriverManager.getMobileDriver());
		//hideKeyboard(DriverManager.getMobileDriver());
		String AccIdtextText = getAttributeValue(accountIdheader,  DriverManager.getMobileDriver(), timeout,"name");
		Assert.assertEquals(AccIdtextText, "Account ID");
		sendKeys(accountIdTextField, "AccIdField", putil.getPropertyFileData("AccId", IpathConstant.propertyFIlepath),timeout, DriverManager.getMobileDriver());
		//hideKeyboard(DriverManager.getMobileDriver());
		String doneText=getElementText(done, DriverManager.getMobileDriver(), timeout);
		Assert.assertEquals(doneText, "Done");
		clickCustom(done, doneText, timeout, DriverManager.getMobileDriver());
 
		String nextText = getElementText(nextHeader,  DriverManager.getMobileDriver(), timeout);
		Assert.assertEquals(nextText, "Next");
		clickCustom(nextIcon, nextText, timeout, DriverManager.getMobileDriver());
		BaseTest.getLogger(WelComeBackPage.class).info("proceed successfully with orgId and AccId");
		}
		catch (Exception e) {
			BaseTest.getErrorLogger().error("registration fail with orgcode and Acc id",e);
			throw e;
		}
	
	}

		String TIMEOUT = putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
       
		
	    public void clickOnAgreeButton()
	   	{
	   		try {
               waitForElementVisibility(iAgree, TIMEOUT, DriverManager.getMobileDriver());
	   			clickCustom(iAgree, "iAgree", TIMEOUT, DriverManager.getMobileDriver());
	   			BaseTest.getLogger(WelComeBackPage.class).info("clicked on iAgree button");
	   			util.handleLocationPermission();
	   		}
	   		catch (Exception e)  {
	   			BaseTest.getErrorLogger().error("registration fail with orgcode and Acc id",e);
				throw e;
	   			
	   		}
	   	}
		
		
		
   
}

