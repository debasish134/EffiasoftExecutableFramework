package mobilePages.Master.Units;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import mobilePages.Master.Products.ProductCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class UnitsCreationPage extends WebDriverUtility {
	
	String className = Thread.currentThread().getStackTrace()[1].getClassName();
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Unit Code']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement unitcodeHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_unit_code\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField")
	private WebElement unitcodetextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Unit with the same code already exists']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label=\"Unit with the same code already exists\"]")
	private WebElement unitcodeexistErrormessage;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Unit Name']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\"]")
	private WebElement unitnameHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"cloud.effiasoft.justbillingstd:id/edt_unit_name\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeTextField")
	private WebElement unitnametextField;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_base_unit\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"base unit\"]")
	private WebElement baseUnitHeader;
	
	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc=\"Base Unit\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement baseUnitDropdown;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
	private WebElement baseUnitSearchBar;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvTitle")
	private WebElement searchedValue;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_allow_fractional")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Check Allow Fractional Checkbox\"]")
	private WebElement allowFractionalCheckbox;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_active")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Check Active Checkbox\"]")
	private WebElement activeCheckbox;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_unit_save")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"SAVE\"]")
	private WebElement saveiocn;
	
	@AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"BackIcon\"]")
	private WebElement backicon;
	

	public UnitsCreationPage() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}
	String timeout=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void unitCodeHeaderValidation() {
		
		try {
			String unitcodetext=getAttributeValue(unitcodeHeader, DriverManager.getMobileDriver(), timeout, "text");
			Assert.assertEquals(unitcodetext, "Unit Code");
			BaseTest.getLogger(ProductCategoryCreationPage.class).info(className+"-"+"unit code validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"unit code validation fail",e);
			throw e;
		}
		
	}
		
		public void enterDataIntoUnitcodeField(String unitcode) {
			try {
				sendKeys(unitcodetextField, "unitcode", unitcode, timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"unit code value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to enter unit code value",e);
				throw e;
			}
		}
		
		public void unitCodeExistErrorMessageValidation(String platform) {
			
			
			if(platform.equalsIgnoreCase("android")) {
			
			try {
				String unitcodeexisterrortext=getAttributeValue(unitcodeexistErrormessage, DriverManager.getMobileDriver(), timeout, "text");
				Assert.assertEquals(unitcodeexistErrormessage, "Unit Code with the same name already exists");
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"Unit Code exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"Unit Code exist error message validation fail",e);
				throw e;
			}
			}
			
			else {
				try {
					String unitcodeexisterrortext=getAttributeValue(unitcodeexistErrormessage, DriverManager.getMobileDriver(), timeout, "label");
					Assert.assertEquals(unitcodeexistErrormessage, "Unit Code with the same name already exists");
					BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"Unit Code exist error message validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(className+"-"+"Unit Code exist error message validation fail",e);
					throw e;
				}
			}
			
		}
		
		public void unitNameHeaderValidation() {
			
			try {
				String unitnametext=getAttributeValue(unitnameHeader, DriverManager.getMobileDriver(), timeout, "name");
				Assert.assertEquals(unitnametext, "Unit Name");
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"unit name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"unit name validation fail",e);
				throw e;
			}
			
		}
		
		public void enterDataIntoUnitnameField(String unitname) {
			try {
				sendKeys(unitnametextField, "categoryname", unitname, timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"unit name value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to enter unit name value",e);
				throw e;
			}
		}
		
		public void baseUnitHeaderValidation() {
			
			try {
				String baseunittext=getAttributeValue(baseUnitHeader, DriverManager.getMobileDriver(), timeout, "name");
				Assert.assertEquals(baseunittext, "Base Unit");
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"base unit validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"base unit validation fail",e);
				throw e;
			}
			
		}
		
		public void clickBaseUnitDropdown() {
			try {
				clickCustom(baseUnitDropdown, "baseUnitDropdown", timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"base unit dropdown clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to click base unit dropdown ",e);
				throw e;
			}
		}
		
		public void enterdataintobaseUnitDropDownSearchBar(String dropdownOption) {
			try {
				sendKeys(baseUnitSearchBar, "baseunit field", dropdownOption, timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"base unit text entered into search field");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to enter base unit text into text field",e);
				throw e;
			}
		}
		
		public void clickOnSearchedBaseUnit() {
			try {
				clickCustom(searchedValue, "searchedValue", timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(ProductCreationPage.class).info(className+"-"+"unit searched value clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to category click searched value",e);
				throw e;
			}
		}
		
		public void clickAllowFractionalQuantityCheckbox() {
			try {
				clickCustom(allowFractionalCheckbox, "allowFractionalCheckbox", timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"allowFractionalCheckbox clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to click allowFractionalCheckbox",e);
				throw e;
			}
		}
		
		public void clickUnitSaveIcon() {
			try {
				clickCustom(saveiocn, "save icon", timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"Unit save icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to click unit save icon",e);
				throw e;
			}
		}
		

		public void clickUnitBackIcon() {
			try {
				clickCustom(backicon, "back icon", timeout, DriverManager.getMobileDriver());
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"unit back icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"failed to click unit back icon",e);
				throw e;
			}
		}
		
		public void UnitCreationwitAllDetails(String UnitCode, String UnitName,String BaseUnitName)
		{
					
			unitCodeHeaderValidation();
			enterDataIntoUnitcodeField(UnitCode);
			
			unitNameHeaderValidation();
			enterDataIntoUnitnameField(UnitName);
			
			baseUnitHeaderValidation();
			clickBaseUnitDropdown();
			enterdataintobaseUnitDropDownSearchBar(BaseUnitName);
			clickOnSearchedBaseUnit();
			clickUnitSaveIcon();
		}
		
		public void UnitCreationwitMandatoryDetails(String UnitCode, String UnitName)
		{
			
			unitCodeHeaderValidation();
			enterDataIntoUnitcodeField(UnitCode);
			
			unitNameHeaderValidation();
			enterDataIntoUnitnameField(UnitName);
	
			clickUnitSaveIcon();
		}
		
		public void EditUnit_withAllData(String UnitName, String platform)
		  {
		  if (platform.equalsIgnoreCase("android"))
		  {
			   unitCodeHeaderValidation();
	
		
			   unitNameHeaderValidation();
			   clearCustom(unitnametextField, "clear unitname", timeout, DriverManager.getMobileDriver());
			   enterDataIntoUnitnameField(UnitName);
			   baseUnitHeaderValidation();
		
			   clickUnitSaveIcon();	   
		  }
		  
		  else {
			   
			   
		  }
		}
		
		public void UnitNameExistErrorMessageValidation(String platform) {
			
			if(platform.equalsIgnoreCase("android")) {
			
			try {
				
				String strErrorMsg = DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/errorTxtView\"]")).getText();
					Assert.assertEquals(strErrorMsg.trim(), "Unit with the same name already exists");
				BaseTest.getLogger(ProductBrandCreationPage.class).info(className+"-"+"Unit name exist error message validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"category name exist error message validation fail",e);
				throw e;
			}
			}
			
			else {
				
			}
			
		}
		
public void UnitCodeMandatoryFieldValidation(String platform) {
			
			if(platform.equalsIgnoreCase("android")) {
			
			try {
				
				String strErrorMsg = DriverManager.getMobileDriver()
						.findElement(By.xpath("//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/errorTxtView\"]\r\n"
								+ "")).getText();
					Assert.assertEquals(strErrorMsg.trim(), "Please enter a unit code");
				BaseTest.getLogger(UnitsCreationPage.class).info(className+"-"+"Unit code Mandatory field validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(className+"-"+"Unit code Mandatory field validation fail",e);
				throw e;
			}
			}
			
			else {
				
			}
			
		}
		
	
	
		}
