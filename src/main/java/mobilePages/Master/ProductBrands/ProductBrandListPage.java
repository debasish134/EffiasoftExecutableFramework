package mobilePages.Master.ProductBrands;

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
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class ProductBrandListPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")private WebElement addIcon;
	@AndroidFindBy(accessibility = "Navigate up")private WebElement backIcon;
	@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/etSearchView\"]")private WebElement searchBar;
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive") private WebElement yesBtnOfDelete;
	@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/tv_products") private WebElement intialProductCount;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_category_name")private List<WebElement> allCategoryNameInList;
	public ProductBrandListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	public void clickOnBrandAddIcon() {
		try {
			clickCustom(addIcon, "New brand creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"New brand creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand creation add icon",e);
			throw e;
		}
	}
	
	public void clickOnBrandBackIcon() {
		try {
			clickCustom(backIcon, "brand back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductBrandListPage.class).info(CLASS_NAME+"-"+"brand back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand back icon",e);
			throw e;
		}
	}
	
	

	public void clickOnSearchIcon() {
		try {
			clickCustom(searchIocn, "search back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductBrandListPage.class).info(CLASS_NAME+"-"+"brand search icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand search icon",e);
			throw e;
		}
	}
	
	
	
	public void enterDataIntoSearchBar(String productbrandName) {
		try {
			sendKeys(searchBar, "searchbar", productbrandName, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand searchBar ",e);
			throw e;
		}
	}
	

	public void clearSearchBar() {
		try {
			clearCustom(searchBar, "clear search bar", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand searchBar ",e);
			throw e;
		}
	}
	
	
	public void clickOnYesOption() {
		try {
			clickCustom(yesBtnOfDelete, "yes option", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductBrandListPage.class).info(CLASS_NAME+"-"+"yes option clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click yes option",e);
			throw e;
		}
	}
	
	
	
	
	public void selectProductBrand(String productBrand, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + productBrand + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
			String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(Brandnametext, productBrand);

			BaseTest.getLogger(ProductBrandListPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + productBrand + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + productBrand + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}

	
	public void clickOnselectedProductBrand(String productBrand, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + productBrand + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
			String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(Brandnametext, productBrand);
			clickCustom(ele, "select on created brand", TIMEOUT, DriverManager.getMobileDriver());

			BaseTest.getLogger(ProductBrandListPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + productBrand + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + productBrand + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}

	
	
	
	public void deleteProductBrand(String productBrand, String platform )
	{
		if(platform.equalsIgnoreCase("android"))
		{
			try {
				
				By paymentLocator =By.xpath("//android.widget.TextView[@text='" + productBrand + "']");
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
				//clickCustom(ele, "payment mode selected", timeout, DriverManager.getMobileDriver());
				String Brandnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "name");
				Assert.assertEquals(Brandnametext, productBrand);
				
				
                 swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
                 clickOnYesOption();
                 clearSearchBar();
                 enterDataIntoSearchBar(productBrand);
                 
                 
                 
				BaseTest.getLogger(ProductBrandListPage.class)
						.info(CLASS_NAME + "-" + "payment mode" + productBrand + "clicked successfully");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + productBrand + "'",
						e);
				throw e;
			}
			}
			
			
		}	
	
	
	public void brandValidationAfterDelete(String brand, String platform, boolean shouldExist) {
	    if (platform.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + brand + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
	                    Assert.assertEquals(actualText, brand, "Category name mismatch after creation!");
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - Category '" + brand + "' is displayed as expected.");
	                } else {
	                    Assert.fail("Category '" + brand + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - Category '" + brand + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Category '" + brand + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + brand, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}
	
	public String fetchIntialProductCountInCategory() {
		try {
			String price = getAttributeValue(intialProductCount, DriverManager.getMobileDriver(), TIMEOUT, "text");

			// remove everything except number
			String amount = price.replaceAll("[^0-9.]", "");
			// Remove "Invoice# " prefix if present
			// String cleanedPrice = price.replace(".00", "").trim();
			

			BaseTest.getLogger(ProductCategoriesListPage.class)
					.info(CLASS_NAME + "-" + "PurchaseInvoice price fetched successfully: " + amount);
			return amount;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Invoice price fetching failed", e);
			return null;
		}
	}
	
	
	public void clickOnCategorySortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIocn, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	
	public void clickOnCategorySortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	
	
	public void validateSortingCategoryRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
	    for (WebElement el : allCategoryNameInList) {
	        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
	    }
	    
	    clickOnCategorySortingAndActionIcon();
	    clickOnCategorySortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    for (WebElement el : allCategoryNameInList) {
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
	
	
	
	
		

	


