package webPages.Home.Master.ProductManagement.Products;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.HomePagee;

public class ProductListPage  extends WebDriverUtility{
	PropertyFileUtility putil=new PropertyFileUtility();

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	//@FindBy(xpath = "//span[.='New']")private WebElement Addicon;
	
	
	public ProductListPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickProductAddIcon() {
		try {
			//threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
			//frameByIndex(2);
			frameByName("INV_Products");
			WebElement addicon = DriverManager.getWebDriver().findElement(By.xpath("//span[.='New']"));
			clickCustom(addicon, "product add icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "product add icon clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click add icon", e);
			throw e;
		}
	}
	
	
	public void selectProductCreationOption(String optionName) {

		try {
			
			By productLocator = By.xpath("//div[normalize-space(text())='"+optionName+"']");//Add Product
			waitForElementVisibility(DriverManager.getWebDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getWebDriver());
			WebElement ele = DriverManager.getWebDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(HomePagee.class).info(CLASS_NAME + "-" +optionName+ " clicked successfully");
			//defaultFrame();
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click'" + optionName + "", e);
			throw e;

		}

	}

	
	
}
