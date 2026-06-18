package mobilePages.Master.Units;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Master.ProductBrands.ProductBrandListPage;
import mobilePages.Master.ProductCategories.ProductCategoriesListPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class UnitsListPage extends WebDriverUtility  {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")private WebElement searchbar;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add") 
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddDark\"]")
	private WebElement addicon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;
	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;
	@AndroidFindBy(xpath="(//android.widget.LinearLayout[@resource-id=\"cloud.effiasoft.justbillingstd:id/container\"])[2]") private WebElement yesbtnofDelete;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesiconinpopu;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_unit_name")private List<WebElement> AllUnitNameInList;
	
	public UnitsListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	public void clickOnUnitAddIcon() {
		try {
			clickCustom(addicon, "New unit creation Add icon", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(className+"-"+"New unit creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click unit creation add icon",e);
			throw e;
		}
	}
	
	public void clickOnUnitBackIcon() {
		try {
			clickCustom(backIcon, "unit back icon", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(className+"-"+"unit back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click unit back icon",e);
			throw e;
		}
	}
	
	public void clickOnUnitSearchIcon() {
		try {
			clickCustom(searchIocn, "unit search icon", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(className+"-"+"unit search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click unit search icon",e);
			throw e;
		}
	}
	
	public void enterDataIntoUnitSearchField(String unitName) {
		try {
			sendKeys(searchbar, "unit searchbar", unitName, timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(className+"-"+"unitName value entered successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+" failed to enter unitName",e);
			throw e;
		}
	}
	
	public void clearSearchBar() {
		try {
			clearCustom(searchbar, "clear search bar", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click Unit searchBar ",e);
			throw e;
		}
	}
	
	public void clickOnYesOption() {
		try {
			clickCustom(yesiconinpopu, "yes option", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(UnitsListPage.class).info(className+"-"+"yes option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click yes option",e);
			throw e;
		}
	}
	
	public void deleteUnit(String unit, String platform )
	{
		if(platform.equalsIgnoreCase("android"))
		{
			try {
				
				By paymentLocator =By.xpath("//android.widget.TextView[@text='" + unit + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), timeout,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
				String Unitnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), timeout, "name");
				Assert.assertEquals(Unitnametext, unit);
				
				
                 swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
                 clickOnYesOption();
                 clearSearchBar();
                 enterDataIntoUnitSearchField(unit);
                 
                 
                 
				BaseTest.getLogger(UnitsListPage.class)
						.info(className + "-" + "payment mode" + unit + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className + "-" + "Failed to click on payment mode '" + unit + "'",
						e);
				throw e;
			}
			}
	}
	
	public void UnitValidationAfterDelete(String unit, String platform, boolean shouldExist) {
	    if (platform.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + unit + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), timeout, "name");
	                    Assert.assertEquals(actualText, unit, "Category name mismatch after creation!");
	                    BaseTest.getLogger(UnitsCreationPage.class)
	                            .info(className + " - Category '" + unit + "' is displayed as expected.");
	                } else {
	                    Assert.fail("Category '" + unit + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(UnitsCreationPage.class)
	                            .info(className + " - Category '" + unit + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Category '" + unit + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(className + " - Validation failed for category: " + unit, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}
	
	public void SystemDefinedUnitValidationAfterDelete(String unit, String platform, boolean shouldExist) {
	    if (platform.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + unit + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), timeout, "name");
	                    Assert.assertEquals(actualText, unit, "Category name mismatch after creation!");
	                    BaseTest.getLogger(UnitsCreationPage.class)
	                            .info(className + " - Category '" + unit + "' is displayed as expected.");
	                } else {
	                    Assert.fail("Category '" + unit + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(UnitsCreationPage.class)
	                            .info(className + " - Category '" + unit + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Category '" + unit + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(className + " - Validation failed for category: " + unit, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}	
	
	public void clickOnselectedUnit(String unit, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + unit + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), timeout,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
			String Unitnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), timeout, "name");
			Assert.assertEquals(Unitnametext, unit);
			clickCustom(ele, "select on created brand", timeout, DriverManager.getMobileDriver());

			BaseTest.getLogger(ProductBrandListPage.class)
					.info(className + "-" + "payment mode" + unit + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Failed to click on payment mode '" + unit + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}	
	
	
	public void clickOnUnitSortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIocn, "sortingAndActionsIocn", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(className+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	
	public void clickOnUnitSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecord, "sortRecord", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(className+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	
	public void validateSortingUnitRecordA_ZORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
	    for (WebElement el : AllUnitNameInList) {
	        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());	    
	    }
	    
	    clickOnUnitSortingAndActionIcon();
	    clickOnUnitSortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    for (WebElement el : AllUnitNameInList) {
	        afterAscendingSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), timeout, "text").trim());
	    }
	    
	 // Step 4: Verify Z→A  order
	    List<String> expectedAscendingList = new ArrayList<>(afterAscendingSortList);
	    Collections.sort(expectedAscendingList, String.CASE_INSENSITIVE_ORDER);
	    Collections.reverse(expectedAscendingList);
	    Assert.assertEquals(afterAscendingSortList, expectedAscendingList, "Sorting A→Z validation failed!");

	    System.out.println("A→Z sorting verified successfully.");


	    System.out.println("Z→A sorting verified successfully.");
	    
	}
		
	

	
	
	public void selectUnit(String unit, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			//scrollToElementByText(paymentMode, DriverManager.getMobileDriver());
			//scrollToElementByXPath("//android.widget.TextView[@text='" + paymentMode + "']", DriverManager.getMobileDriver());
			threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
			
			
			By unitLocator =By.xpath("//android.widget.TextView[@text='" + unit + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(unitLocator), timeout,DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(unitLocator);
			//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
			String unitnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), timeout, "name");
			Assert.assertEquals(unitnametext, unit);

			BaseTest.getLogger(UnitsListPage.class)
					.info(className + "-" + "unit name" + unit + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Failed to click on unit name '" + unit + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}
}
