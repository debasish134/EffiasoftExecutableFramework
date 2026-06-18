package mobilePages.SetUpInvetory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class SetUpInventoryPage extends WebDriverUtility{
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgImportData")private WebElement importYourOwnProdulistRadioBTN;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgProductLib")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name='trialCheckbox unchecked'])[2]")
	private WebElement chooseFromourProductLibraryRadioBTN;
 

	public SetUpInventoryPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()),this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
	public void clcikImportYouOwnProdctlistRadioBTN() {
		try {
			clickCustom(importYourOwnProdulistRadioBTN, "importYourOwnProdulistRadioBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SetUpInventoryPage.class).info("importYourOwnProdulistRadioBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("failed to click importYourOwnProdulistRadioBTN ",e.getMessage(),e);
			throw e;
		}
	}
	

	
	public void clickChooseFromourProductLibraryRadioBTN() {
		try {
			clickCustom(chooseFromourProductLibraryRadioBTN, "chooseFromourProductLibraryRadioBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(SetUpInventoryPage.class).info("chooseFromourProductLibraryRadioBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("failed to click chooseFromourProductLibraryRadioBTN ",e.getMessage(),e);
			throw e;
		}
	}
}
