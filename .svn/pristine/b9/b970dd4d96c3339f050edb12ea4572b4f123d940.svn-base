package mobilePages.Master.Products;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductPreviewPage extends WebDriverUtility {
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(accessibility = "EDIT")private WebElement editIocn;

	public ProductPreviewPage() {
		
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()),this);

	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickEditicon() {
		try {
			clickCustom(editIocn, "edit icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductPreviewPage.class).info(CLASS_NAME+"-"+"Edit icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Edit icon",e);
			throw e;
		}
	}
}
