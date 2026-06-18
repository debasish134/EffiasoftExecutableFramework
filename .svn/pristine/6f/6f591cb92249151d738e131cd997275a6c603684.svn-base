package mobilePages.Master.ProductCategories;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class ProductCategoryCreationPage extends WebDriverUtility {
	
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Category Name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement categorynameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_product_category_name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField")
	private WebElement categorynametextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Category with the same name already exists']")
	//@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label=\"Category with the same name already exists\"]")
	private WebElement categorynameexistErrormessage;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Category Type']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Category Type\"]")
	private WebElement categoryTypeHeadertext;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Category']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement categoryTypeDropdown;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement categoryTypeSearchBar;

	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Parent Category']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Parent Category\"]")
	private WebElement parentCategoryHeadertext;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Country']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[3]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement parentCategoryDropdown;
	
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Discount Name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Discount Name\"]")
	private WebElement discountNameHeadertext;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Discount']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[4]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement discountNameDropdown;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Description']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Description\"]")
	private WebElement descriptionHeadertext;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/edt_category_description")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextView")
	private WebElement categoryDescriptiontextField;

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_product_category_save")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"SAVE\"]")
	private WebElement saveiocn;
	
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")

	private WebElement backiocn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/img_product_category")private WebElement uploadDocumentBtn;
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Gallery']")private WebElement GalaryIcon;
	@AndroidFindBy(xpath = "(//android.widget.ImageView)[1]")private WebElement FirstImage;
	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_foreground_only_button")private WebElement allowWhileUsingApp;

	@AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_all_button")private WebElement allowAllApp;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")private WebElement searchedValue;

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/errorTxtView")private WebElement mandatoryErrorMsg;


	
	
	public ProductCategoryCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void categoryNameHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(categorynameHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorynametext, "Category Name");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"category name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category name validation fail",e);
			throw e;
		}
		
	}
	
	
	public void enterDataIntoCategorynameField(String categoryname) {
		try {
			sendKeys(categorynametextField, "categoryname", categoryname, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"category name value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter category name value",e);
			throw e;
		}
	}
	
	public void categoryNameExistErrorMessageValidation(String platform) {
		
		
		if(platform.equalsIgnoreCase("android")) {
		
		try {
			String categorynameexisterrortext=getAttributeValue(categorynameexistErrormessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynameexisterrortext, "Category with the same name already exists");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"category name exist error message validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category name exist error message validation fail",e);
			throw e;
		}
		}
		
		else {
			try {
				String categorynameexisterrortext=getAttributeValue(categorynameexistErrormessage, DriverManager.getMobileDriver(), TIMEOUT, "label");
				Assert.assertEquals(categorynameexisterrortext, "Category with the same name already exists");
				BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"category name exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category name exist error message validation fail",e);
				throw e;
			}
		}
		
	}
	
	public void categoryTypeHeaderValidation() {
		
		try {
			String categorytypetext=getAttributeValue(categoryTypeHeadertext, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(categorytypetext, "Category Type");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"category type validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category type validation fail",e);
			throw e;
		}
		
	}
	
	
	public void clickProductCategoryTypeDropdown() {
		try {
			clickCustom(categoryTypeDropdown, "categoryTypeDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"product category dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click category type dropdown ",e);
			throw e;
		}
	}
	
	
	
	public void enterProductCategory() {
		try {
			clickCustom(categoryTypeDropdown, "categoryTypeDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"product category dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click category type dropdown ",e);
			throw e;
		}
	}
	
	public void enterDataIntoCategoryTypeField(String categoryname) {
		try {
			sendKeys(categoryTypeSearchBar, "categoryname", categoryname, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"category name value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter category name value",e);
			throw e;
		}
	}

	
	

	
	
	public void parentCategoryHeaderValidation() {
		
		try {
			String parentcategorytext=getAttributeValue(parentCategoryHeadertext, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(parentcategorytext, "Parent Category");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Parent category type validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Parent category type validation fail",e);
			throw e;
		}
		
	}
	
	public void clickParentCategoryTypeDropdown() {
		try {
			clickCustom(parentCategoryDropdown, "parentCategoryDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"parent category dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click parent category dropdown ",e);
			throw e;
		}
	}
	
	public void discountNameHeaderValidation() {
		
		try {
			String discountnametext=getAttributeValue(discountNameHeadertext, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(discountnametext, "Discount Name");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Discount Name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Discount Name validation fail",e);
			throw e;
		}
		
	}
	
	public void clickDiscountNameDropdown() {
		try {
			clickCustom(discountNameDropdown, "discountNameDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"discount name dropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click discount name dropdown ",e);
			throw e;
		}
	}
	
	
	/*public void selectDiscountDropdownoption(String discountOption) {
	long time = Long.parseLong(timeout);
    AppiumDriver driver = DriverManager.getMobileDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
    By optionLocator = AppiumBy.xpath("//android.widget.TextView[@text='" + discountOption + "']");

    // Scroll into view (if needed)
    scrollToElementByText(discountOption,driver); // Implemented below

    // Wait until visible
    WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));

    // Click
    clickCustom(ele, "discount Option", timeout, driver);
}*/
	
	public void selectDiscountDropdownoption(String discountOption) {
	    scrollToElementByText(discountOption,DriverManager.getMobileDriver()); 
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+discountOption+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+discountOption+"']"));
		clickCustom(ele, "discount Option", TIMEOUT, DriverManager.getMobileDriver());
	}
	
public void descrriptionHeaderValidation() {
		
		try {
			String discountnametext=getAttributeValue(descriptionHeadertext, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(discountnametext, "Description");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Description validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Description validation fail",e);
			throw e;
		}
		
	}
   
   public void enterDataIntoDescriptionField(String description) {
		try {
			sendKeys(categoryDescriptiontextField, "description", description, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter description value",e);
			throw e;
		}
	}
   
	
	public void clickProductCategorySaveIcon() {
		try {
			clickCustom(saveiocn, "save icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"product category save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click save icon",e);
			throw e;
		}
	}
	
	

	public void clickProductCategoryBackIcon() {
		try {
			clickCustom(backiocn, "back icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"product category save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click back icon",e);
			throw e;
		}
	}
	
	
//	public void clickOnSearchedPriceCatelog(String CategoryName) {
//	    AppiumDriver driver = DriverManager.getMobileDriver();
//	    By priceCatelogLocator = By.xpath("//android.widget.TextView[@text='" + CategoryName + "']");
//
//	    try {
//	        // Scroll first — ensures the element enters viewport
//	        scrollToElementByText(CategoryName, driver);
//
//	        // Wait for element to be visible and clickable
//	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//	        WebElement ele = wait.until(ExpectedConditions.visibilityOfElementLocated(priceCatelogLocator));
//
//	        // Custom click (your existing clickCustom handles logging, etc.)
//	        clickCustom(ele, CategoryName, timeout, driver);
//
//	    } catch (TimeoutException e) {
//	        BaseTest.getErrorLogger().error(className + " - Element not visible for category: " + CategoryName, e);
//	    } catch (NoSuchElementException e) {
//	        BaseTest.getErrorLogger().error(className + " - Category not found even after scrolling: " + CategoryName, e);
//	    } catch (Exception e) {
//	        BaseTest.getErrorLogger().error(className + " - Failed to click category: " + CategoryName, e);
//	        throw e;
//	    }
//	}

//		else {
//		try {
//			By PriceCatelogLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + CategoryName +"']");
//			waitForElementVisibility(DriverManager.getMobileDriver().findElement(PriceCatelogLocator), timeout,
//					DriverManager.getMobileDriver());
//			WebElement ele = DriverManager.getMobileDriver().findElement(PriceCatelogLocator);
//			clickCustom(ele, "Category Name", timeout, DriverManager.getMobileDriver());
//
//		} catch (Exception e) {
//			BaseTest.getErrorLogger().error(className+"-"+"failed to enter pricecatalogName ",e);
//			throw e;
//		}
//		}
	

//	public  void uploadFile()  {
//	    
//	    // Click the upload button (change this ID according to your app)
//	    //driver.findElement(By.id("upload_button")).click();
//		clickCustom(allowWhileUsingApp, "uploadDocumentBtn", timeout, DriverManager.getMobileDriver());
//		clickCustom(allowAllApp, "uploadDocumentBtn", timeout, DriverManager.getMobileDriver());
//
//		
//		
//		clickCustom(uploadDocumentBtn, "uploadDocumentBtn", timeout, DriverManager.getMobileDriver());
//		clickCustom(GalaryIcon, "GalaryIcon Option", timeout, DriverManager.getMobileDriver());
//		clickCustom(FirstImage, "FirstImage", timeout, DriverManager.getMobileDriver());
//	}
	
	
	
	public void clickOnSearchedPriceCatelog() {
		try {
			clickCustom(searchedValue, "searchedValue", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"product category searchedValue clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click searchedValue",e);
			throw e;
		}
	}
	
	
	
	
	public void uploadFile() {
	    try {
	        // Check and click first element if displayed
	        if (isElementDisplayed(allowWhileUsingApp)) {
	            clickCustom(allowWhileUsingApp, "Allow While Using App", TIMEOUT, DriverManager.getMobileDriver());
	        }

	        // Check and click second element if displayed
	        if (isElementDisplayed(allowAllApp)) {
	            clickCustom(allowAllApp, "Allow All App", TIMEOUT, DriverManager.getMobileDriver());
	        }

	        // Continue with normal upload flow
	        clickCustom(uploadDocumentBtn, "Upload Document Button", TIMEOUT, DriverManager.getMobileDriver());
	        clickCustom(GalaryIcon, "Gallery Icon Option", TIMEOUT, DriverManager.getMobileDriver());
	        clickCustom(FirstImage, "First Image", TIMEOUT, DriverManager.getMobileDriver());
	    } catch (Exception e) {
	        System.out.println("Exception while uploading file: " + e.getMessage());
	    }
	}

	/**
	 * Utility method to check if element is displayed.
	 */
	public boolean isElementDisplayed(WebElement ele) {
	    try {
	        
	        return ele.isDisplayed();
	    } catch (Exception e) {
	        return false; // Element not found or not visible
	    }
	}

	
	
	
	
	public void CategoryCreationwitAllDetails(String categoryname, String CategoryType, String ParentCategory, String DiscountName, String Description,String platformtype)
	{
		if(platformtype.equalsIgnoreCase("android")) {
		
			
			
		
			//uploadFile();
		
		categoryNameHeaderValidation();
		enterDataIntoCategorynameField(categoryname);
		
		
		categoryTypeHeaderValidation();
		clickProductCategoryTypeDropdown();
		enterDataIntoCategoryTypeField(CategoryType);
		//clickOnSearchedPriceCatelog(CategoryType);
		clickOnSearchedPriceCatelog();
		
		
		parentCategoryHeaderValidation();
		clickParentCategoryTypeDropdown();
		enterDataIntoCategoryTypeField(ParentCategory);
		//clickOnSearchedPriceCatelog(ParentCategory);
		clickOnSearchedPriceCatelog();
		
		discountNameHeaderValidation();
		clickDiscountNameDropdown();
		enterDataIntoCategoryTypeField(DiscountName);
		//clickOnSearchedPriceCatelog(DiscountName);
		clickOnSearchedPriceCatelog();
		descrriptionHeaderValidation();
		enterDataIntoDescriptionField(Description);
		
		
		}
		else {
			
		}
		
		
		
		
	}
	public void CategoryCreationwithDiscount(String categoryname, String CategoryType, String DiscountName,String platformtype)
	{
		if(platformtype.equalsIgnoreCase("android")) {
	
		categoryNameHeaderValidation();
		enterDataIntoCategorynameField(categoryname);
		
		
		categoryTypeHeaderValidation();
		clickProductCategoryTypeDropdown();
		enterDataIntoCategoryTypeField(CategoryType);
		//clickOnSearchedPriceCatelog(CategoryType);
		clickOnSearchedPriceCatelog();
		
		discountNameHeaderValidation();
		clickDiscountNameDropdown();
		enterDataIntoCategoryTypeField(DiscountName);
		//clickOnSearchedPriceCatelog(DiscountName);
		clickOnSearchedPriceCatelog();
		
		
		}
		else {
			
		}
		
		
		
		
	}
	
	
	
	public void mandatoryFieldErrorMsgValidation() {
		
		try {
			String parentcategorytext=getAttributeValue(mandatoryErrorMsg, DriverManager.getMobileDriver(), TIMEOUT, "name");
			Assert.assertEquals(parentcategorytext, "Please enter a category name");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Please enter a category name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter a category name validation fail",e);
			throw e;
		}
		
	}
	
	
	public void editCategory(String categoryname, String CategoryType,String platformtype)
	{
		if(platformtype.equalsIgnoreCase("android")) {
	
		categoryNameHeaderValidation();
		clearCustom(categorynametextField, "clear category", TIMEOUT, DriverManager.getMobileDriver());
		enterDataIntoCategorynameField(categoryname);
		
		
		categoryTypeHeaderValidation();
		clickProductCategoryTypeDropdown();
		enterDataIntoCategoryTypeField(CategoryType);
		//clickOnSearchedPriceCatelog(CategoryType);
		clickOnSearchedPriceCatelog();
		
		
		
		
		}
		else {
			
		}
		
		
	}
	
	
	//31-12-2025 Priyanka Zingoni
		
		public void createCategoryWithMandatoryDetails(String productcategoryname)
		{	
		
		//validate category name header
	     categoryNameHeaderValidation();
		
		
		
		//enter category name into category text field
	    enterDataIntoCategorynameField(productcategoryname);
		
		//click on save icon
	      clickProductCategorySaveIcon();

			
			
		}
		
		
	
	

}
