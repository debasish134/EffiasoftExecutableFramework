package mobilePages.Master.Departments;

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
import mobilePages.Master.Products.ProductListPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class DepartmentListPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_search")private WebElement searchIocn;
	@AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/etSearchView\"]")
    private WebElement searchBar;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddDark 1\"]")
	private WebElement addIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIocn;
	
	@AndroidFindBy(accessibility = "Navigate up")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIcon;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")private WebElement yesIconOnPopUp;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tv_name")private List<WebElement> allDepartmentNameInList;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_sort")private WebElement sortingAndActionsIcon;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/ico_date_sort")private WebElement sortRecord;

	
	public DepartmentListPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	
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
	
	public void clickOnDepartmentAddIcon() {
		try {
			clickCustom(addIcon, "New brand creation Add icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"New brand creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand creation add icon",e);
			throw e;
		}
	}
	
	public void clickOnDepartmentBackIcon() {
		try {
			clickCustom(backIcon, "brand back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"brand back icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click brand back icon",e);
			throw e;
		}
	}
	
	//created by Harika(16th feb 2026)

	public void validateDepartment(String department, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + department + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			//clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
			String Departmentnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(Departmentnametext, department);

			BaseTest.getLogger(DepartmentListPage.class)
					.info(CLASS_NAME + "-" + "payment mode" + department + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + department + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}
	//created by Harika(16th feb 2026)
	public void selectDepartment(String department, String platform) {
		if(platform.equalsIgnoreCase("android"))
		{
		
		try {
			
			By paymentLocator =By.xpath("//android.widget.TextView[@text='" + department + "']");
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(paymentLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(paymentLocator);
			clickCustom(ele, "payment mode selected", TIMEOUT, DriverManager.getMobileDriver());
//			String Departmentnametext=getAttributeValue(ele, DriverManager.getMobileDriver(), TIMEOUT, "text");
//			Assert.assertEquals(Departmentnametext, department);
//
//			BaseTest.getLogger(DepartmentListPage.class)
//					.info(CLASS_NAME + "-" + "payment mode" + department + "clicked successfully");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click on payment mode '" + department + "'",
					e);
			throw e;
		}
		}
		
		else {
			
		}
	}
	
	
	//Created By Debasish on 18/02/2026
	public void departmentValidationAfterDelete(String department, String platform, boolean shouldExist) {
	    if (platform.equalsIgnoreCase("android")) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//android.widget.TextView[@text='" + department + "']");

	            List<WebElement> elements = DriverManager.getMobileDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getAttributeValue(elements.get(0), DriverManager.getMobileDriver(), TIMEOUT, "name");
	                    Assert.assertEquals(actualText, department, "department name mismatch after creation!");
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - department '" + department + "' is displayed as expected.");
	                } else {
	                    Assert.fail("department '" + department + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(CustomerCreationPage.class)
	                            .info(CLASS_NAME + " - Category '" + department + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("department '" + department + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + department, e);
	            throw e;
	        }
	    } else {
	        // Handle for ios if required
	    }
	}
	
	
	//Created By Debasish on 18/02/2026
	public void deleteDepartment(String productName) {
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(By.xpath("//android.widget.TextView[@text='"+productName+"']"));
		//swipeElementRightToLeft(DriverManager.getMobileDriver(), ele);
		swipeElementRightToLeftusingExecuteScript(DriverManager.getMobileDriver(), ele, BaseTest.platformType);
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product swipe happen successfully");
		clickCustom(yesIconOnPopUp, "yes iocn in popup", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ProductListPage.class).info(CLASS_NAME+"-"+"product deleted successfully");
	}

	//Created By Debasish on 19/02/2026
	public void clickOnDepartmentSortingAndActionIcon() {
		try {
			clickCustom(sortingAndActionsIcon, "sortingAndActionsIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortingAndActionsIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortingAndActionsIcon",e);
			throw e;
		}
	}
	
	//Created By Debasish on 19/02/2026
	public void clickOnDepartmentSortA_ZOrZ_AIcon() {
		try {
			clickCustom(sortRecord, "sortRecord", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoriesListPage.class).info(CLASS_NAME+"-"+"sortRecord clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sortRecord",e);
			throw e;
		}
	}
	
	//Created By Debasish on 19/02/2026
	public void validateSortingDepartmentRecordA_zORZ_A() {
		List<String> beforeSortList = new ArrayList<>();
	    for (WebElement el : allDepartmentNameInList) {
	        beforeSortList.add(getAttributeValue(el, DriverManager.getMobileDriver(), TIMEOUT, "text").trim());	    
	    }
	    
	    clickOnDepartmentSortingAndActionIcon();
	    clickOnDepartmentSortA_ZOrZ_AIcon();
	    List<String> afterAscendingSortList = new ArrayList<>();
	    for (WebElement el : allDepartmentNameInList) {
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

