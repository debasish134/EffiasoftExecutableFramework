package webPages.Home.Transaction.SalesManagement.Salesinvoice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class InvoiceListPage  extends WebDriverUtility{
	PropertyFileUtility putil = new PropertyFileUtility();

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	public InvoiceListPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickInvoiceAddIcon() {
		try {
			//threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
			//frameByIndex(2);
			frameByName("SAL_SalesInvoices");
			WebElement addicon = DriverManager.getWebDriver().findElement(By.xpath("//span[.='New']"));
			clickCustom(addicon, "product add icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(InvoiceListPage.class).info(CLASS_NAME + "-" + "product add icon clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click add icon", e);
			throw e;
		}
	}

}
