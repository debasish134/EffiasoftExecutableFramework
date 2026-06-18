package mobilePages.Master.ProductBrands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class ProductBrandCreationPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Brand Name']")private WebElement brandNameHeader;
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_brand_name']")
	private WebElement brandNameTextField;
	
	@AndroidFindBy(xpath="new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/imgClear\").instance(0)")
	private WebElement clearBrandNameTextField;

	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Brand with the same name already exists']")
	private WebElement brandNameExistErrorMessage;
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Manufacturer']")private WebElement manufacturerHeaderText;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_manufacturer']")
	private WebElement manufacturerTextField;
	
	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Discount Name']")private WebElement discountNameHeaderText;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Discount']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	private WebElement discountNameDropdown;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Description']")private WebElement descriptionHeaderText;
	@AndroidFindBy(xpath  = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_description']")private WebElement brandDescriptionTextField;

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_product_brand_save")
	private WebElement saveIocn;
	
	

	
	
	public ProductBrandCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void brandNameHeaderValidation() {
		
		try {
			String categorynametext=getAttributeValue(brandNameHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Brand Name");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Brand name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Brand name validation fail",e);
			throw e;
		}
		
	}
	
	
	public void enterDataIntoBrandnameField(String Brandname) {
		try {
			sendKeys(brandNameTextField, "Brandname", Brandname, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"brand name value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter brand name value",e);
			throw e;
		}
	}
	
	public void brandNameExistErrorMessageValidation() {
		
		try {
			String categorynameexisterrortext=getAttributeValue(brandNameExistErrorMessage, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynameexisterrortext, "Brand with the same name already exists");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Brand with the same name already exists error message validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Brand with the same name already exists error message validation fail",e);
			throw e;
		}
		
	}
	
	public void manufacturerHeadertextValidation() {
		
		try {
			String categorytypetext=getAttributeValue(manufacturerHeaderText, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorytypetext, "Manufacturer");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Manufacturer validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Manufacturer validation fail",e);
			throw e;
		}
		
	}
	
	
	public void enterDataIntoManufacturerField(String manufacturer) {
		try {
			sendKeys(manufacturerTextField, "manufacturer", manufacturer, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"manufacturer value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter manufacturer value",e);
			throw e;
		}
	}
	
	
	
	
	public void discountNameHeaderValidation() {
		
		try {
			String discountnametext=getAttributeValue(discountNameHeaderText, DriverManager.getMobileDriver(), TIMEOUT, "text");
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
	
	
	
	public void selectDiscountDropdownoption(String discountOption) {
		scrollToElementByText(discountOption, DriverManager.getMobileDriver());
		waitForElementVisibility(DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+discountOption+"']")), TIMEOUT, DriverManager.getMobileDriver());
		WebElement ele = DriverManager.getMobileDriver().findElement(AppiumBy.xpath("//android.widget.TextView[@text='"+discountOption+"']"));
		clickCustom(ele, "discount Option", TIMEOUT, DriverManager.getMobileDriver());
	}
	
	
   public void descrriptionHeaderValidation() {
		
		try {
			String discountnametext=getAttributeValue(descriptionHeaderText, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(discountnametext, "Description");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"Description validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Description validation fail",e);
			throw e;
		}
		
	}
   
   public void enterDataIntoDescriptionField(String description) {
		try {
			sendKeys(brandDescriptionTextField, "description", description, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter description value",e);
			throw e;
		}
	}
   
   public void clickProductBrandSaveIcon() {
		try {
			clickCustom(saveIocn, "save icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(CLASS_NAME+"-"+"product category save icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click save icon",e);
			throw e;
		}
	}
	
   
   
   public void BrandCreation_withAllData(String brandName, String Manufacture, String discount, String discription, String platform)
   {
   if (platform.equalsIgnoreCase("android"))
   {
	   brandNameHeaderValidation();
	   enterDataIntoBrandnameField(brandName);
	   manufacturerHeadertextValidation();
	   enterDataIntoManufacturerField(Manufacture);
	   discountNameHeaderValidation();
	   clickDiscountNameDropdown();
	  // enterDataIntoDiscountSearchField(discount);
	   selectDiscountDropdownoption(discount);
	   descrriptionHeaderValidation();
	   enterDataIntoDescriptionField(discription);
	   clickProductBrandSaveIcon();	   
   }
   
   else {
	   
	   
   }
}

  public void BrandCreation_withMandatoryData(String brandName, String platform) {
   if(platform.equalsIgnoreCase("android"))
   {
	   brandNameHeaderValidation();
	   enterDataIntoBrandnameField(brandName);
	   clickProductBrandSaveIcon();	   
   }
   else
   {
	   
   }

   }
  
  
  
  public void EditBrand_withAllData(String brandName, String Manufacture, String discount, String discription, String platform)
  {
  if (platform.equalsIgnoreCase("android"))
  {
	   brandNameHeaderValidation();
	   clearCustom(brandNameTextField, "clear Brandname", TIMEOUT, DriverManager.getMobileDriver());
	   enterDataIntoBrandnameField(brandName);
	   manufacturerHeadertextValidation();
	   clearCustom(manufacturerTextField, "clear Brandname", TIMEOUT, DriverManager.getMobileDriver());
	   enterDataIntoManufacturerField(Manufacture);
	   discountNameHeaderValidation();
	   clearCustom(discountNameDropdown, "clear Brandname", TIMEOUT, DriverManager.getMobileDriver());
	   clickDiscountNameDropdown();
	   selectDiscountDropdownoption(discount);
	   descrriptionHeaderValidation();
	   clearCustom(brandDescriptionTextField, "clear Brandname", TIMEOUT, DriverManager.getMobileDriver());
	   enterDataIntoDescriptionField(discription);
	   clickProductBrandSaveIcon();	   
  }
  
  else {
	   
	   
  }
}
  
  
  public void BrandNameExistErrorMessageValidation(String platform) {
			
		if(platform.equalsIgnoreCase("android")) {
		
		try {
			
			String strErrorMsg = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']")).getText();
				Assert.assertEquals(strErrorMsg.trim(), "Brand with the same name already exists");
			BaseTest.getLogger(ProductBrandCreationPage.class).info(CLASS_NAME+"-"+"category name exist error message validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category name exist error message validation fail",e);
			throw e;
		}
		}
		
		else {
			
		}
		
	}
	
  public void BrandNameMandatoryFieldValidation(String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
		
		try {
			
			String strErrorMsg = DriverManager.getMobileDriver()
					.findElement(By.xpath("//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/errorTxtView']")).getText();
				Assert.assertEquals(strErrorMsg.trim(), "Please enter a brand name");
			BaseTest.getLogger(ProductBrandCreationPage.class).info(CLASS_NAME+"-"+"category name exist error message validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"category name exist error message validation fail",e);
			throw e;
		}
		}
		
		else {
			
		}
		
	}
  
  
}
