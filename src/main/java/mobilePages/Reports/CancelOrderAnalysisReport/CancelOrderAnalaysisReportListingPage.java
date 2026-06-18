package mobilePages.Reports.CancelOrderAnalysisReport;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Dashboard.DashboardPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class CancelOrderAnalaysisReportListingPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
	private WebElement backIcon;

	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/cvMainLayout\"]")
	private WebElement selectCancelOrder;

	PropertyFileUtility propertyFileUtility = new PropertyFileUtility();

	public CancelOrderAnalaysisReportListingPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	public void VerifyCancelOrderDetailsAnalaysisReportListingPage(String productcode, String productname) {
		try {

			scrollToElementByText(productcode, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("scroll to productcode" + productcode);
			By produccodeLocator = By.xpath("//android.widget.TextView[@text='" + productcode + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(produccodeLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(produccodeLocator);
			String procode = getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(procode, productcode);

			By productNameLocator = By.xpath("//android.widget.TextView[@text='" + productcode
					+ "']/parent::android.widget.LinearLayout/preceding-sibling::android.widget.LinearLayout/android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/tv_product_value']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productNameLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement proEle = DriverManager.getMobileDriver().findElement(productNameLocator);
			String proname = getAttributeValue(proEle, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(proname, productname);

		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Failed to scroll Productcode" + productcode, e);

			throw e;
		}

	}

	public void ClickOnBackIcon() {
		try {

			clickCustom(backIcon, "backIcon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(DashboardPage.class).info("backIcon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error("Failed to click backIcon feature", e);
			throw e;
		}
	}

}