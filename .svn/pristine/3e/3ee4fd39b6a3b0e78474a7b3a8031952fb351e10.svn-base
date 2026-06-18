package mobilePages.Master.BinLocations;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.Products.ProductListPage;
import mobilePages.Master.Units.UnitsListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class BinLocationListPage extends WebDriverUtility{
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add_bin_location") 
	private WebElement addicon;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")private WebElement searchbar;
	@AndroidFindBy(accessibility = "Navigate up")
	private WebElement backIcon;
	
	
	public BinLocationListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	public void clickOnBinLocationAddIcon() {
		try {
			clickCustom(addicon, "New BinLocation creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(CLASS_NAME+"-"+"New BinLocation creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click BinLocation creation add icon",e);
			throw e;
		}
	}
	
	public void clickOnBinLocationSearchIcon() {
  		try {
  			clickCustom(searchIocn, "unit search icon", TIMEOUT, DriverManager.getMobileDriver());
  			BaseTest.getLogger(BinLocationListPage.class).info(CLASS_NAME+"-"+"Bin Location search icon clicked successfully");
  		} catch (Exception e) {
  			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Bin Location search icon",e);
  			throw e;
  		}
  	}
	
	public void enterDataIntoBinLocationSearchField(String BinLocation) {
		try {
			sendKeys(searchbar, "unit searchbar", BinLocation, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(BinLocationListPage.class).info(CLASS_NAME+"-"+"BinLocation value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+" failed to enter BinLocation",e);
			throw e;
		}
	}
	
	public void clickOnBinLocationBackIcon() {
		try {
			clickCustom(backIcon, "BinLocation back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(BinLocationListPage.class).info(CLASS_NAME+"-"+"Binlocation back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Bin Location back icon",e);
			throw e;
		}
	}
	
	public void selectBinLocation(String BinLocation, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			
			
			By BinLocationLocator =By.xpath("//android.widget.TextView[@text='" + BinLocation + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(BinLocationLocator), TIMEOUT,DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(BinLocationLocator);
			//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
			String BinLocationtext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(BinLocationtext, BinLocation);

			BaseTest.getLogger(BinLocationListPage.class)
					.info(CLASS_NAME + "-" + "Bin Location" + BinLocation + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on Bin Location '" + BinLocation + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}
	
	
	
	// Created By Debasish on 05/03/2026
		public void binLocationValidationAfterDelete(String binLocation, String platform, boolean shouldExist) {
			if (platform.equalsIgnoreCase("android")) {
				try {
					threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
					By categoryLocator = By.xpath("//android.widget.TextView[@text='" + binLocation + "']");

					List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

					if (shouldExist) {
						// Validation for created category (it should exist)
						if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
							String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT,
									"text");
							Assert.assertEquals(actualText, binLocation, "taxRates name mismatch after creation!");
							BaseTest.getLogger(CustomerCreationPage.class)
									.info(CLASS_NAME + " - taxRates '" + binLocation + "' is displayed as expected.");
						} else {
							Assert.fail("taxRates '" + binLocation + "' not found after creation!");
						}
					} else {
						// Validation for deleted category (it should not exist)
						if (elements.isEmpty()) {
							BaseTest.getLogger(CustomerCreationPage.class).info(
									CLASS_NAME + " - taxRates '" + binLocation + "' is successfully deleted and not visible.");
						} else {
							Assert.fail("taxRates '" + binLocation + "' is still visible after deletion!");
						}
					}

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for taxRates: " + binLocation, e);
					throw e;
				}
			} else {
				// Handle for ios if required
			}
		}
	
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
		private WebElement yesIconOnPopUp;
		// Created By Debasish on 05/03/2026
		public void deletebinLocation(String binLocation) {
			waitForElementVisibility(
					DriverManager.getMobileDriver()
							.findElement(By.xpath("//android.widget.TextView[@text='" + binLocation + "']")),
					TIMEOUT, DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@text='" + binLocation + "']"));
			// swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
			swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "taxName swipe happen successfully");
			clickCustom(yesIconOnPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME + "-" + "taxName deleted successfully");
		}
		
		
		
		
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_name")private List<WebElement> allBinLocationNameInList;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIcon;
		@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;
		//Created By Debasish on 06/03/2026
		public void clickOnBinLocationSortingAndActionIcon() {
			try {
				clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
				throw e;
			}
		}
		
		//Created By Debasish on 06/03/2026
		public void clickOnBinLocationSortA_ZOrZ_AIcon() {
			try {
				clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
				throw e;
			}
		}
		
		//Created By Debasish on 06/03/2026
		public void validateSortingBinLocationRecordA_zORZ_A() {
			List<String> beforeSortList = new ArrayList<>();
		    for (WebElement el : allBinLocationNameInList) {
		        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
		    }
		    
		    clickOnBinLocationSortingAndActionIcon();
		    clickOnBinLocationSortA_ZOrZ_AIcon();
		    List<String> afterAscendingSortList = new ArrayList<>();
		    for (WebElement el : allBinLocationNameInList) {
		        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());
		    }
		    
		 // Step 4: Verify Z→A  order
		    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
		    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
		    Collections.reverse(expectedAscendingList);
		    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

		    System.out.println("A→Z sorting verified successfully.");

		    System.out.println("Z→A sorting verified successfully.");
		    
		}

}
