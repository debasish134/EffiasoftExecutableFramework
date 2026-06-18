package webPages.Master.ProductBrand;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
import io.appium.java_client.AppiumBy;
import mobilePages.Master.ProductBrands.ProductBrandCreationPage;
import mobilePages.Master.ProductCategories.ProductCategoryCreationPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class BO_BrandCreationPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	//Created By Priyanka Z 10-03-2026
	// Add entry popup
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Brand_I']")
	WebElement txtBrand;
	@FindBy(xpath="//label[text()='Brand']")
	WebElement brandNameHeader;
	//Created By Priyanka Z 10-03-2026
	@FindBy(xpath = "//label[text()='Manufacturer']")
	WebElement manufacturerHeaderText;
	
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Manufacturer_I']")
	WebElement txtManufacturer;
	@FindBy(xpath = "//label[text()='Discount Name']")
	WebElement discountNameHeaderText;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement discountNameDropDown;
	
	
	@FindBy(xpath = "//label[text()='Description']")
	WebElement descriptionHeaderText;
	@FindBy(xpath = "//textarea[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement memoDescription;
	
	
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_Browse0']")
	WebElement btnImageUploadBrowse;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_TextBox0_Input']")
	WebElement imageUploadBox;

	
	
	// Edit mode element
		//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[3]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
		@FindBy(css  = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Brand_0_I")
		WebElement txtBrandEdit;
		//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[4]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
		@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Manufacturer_0_I")
		WebElement txtManufacturerEdit;
		//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[5]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
		@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_DiscountRuleID_0_callbackFields_0_txt_TextField_0_I")
		WebElement lookupDiscountEdit;
		
		//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[9]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/textarea[1]")
		@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I")
		WebElement memoBrandDescriptionEdit;

	
	// Footer element
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btnSave;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement btnPopupClose;
	@FindBy(xpath = "//a[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']")
	WebElement btnGridDelete;
	@FindBy(xpath = "//a[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0']")
	WebElement btnGridEdit;
	
	
	//Priyanka Z 11/3/2026
	@FindBy(xpath="//span[text()='Brand name already exists.']")WebElement brandNameExistErrorMessage;
	
	public BO_BrandCreationPage()		
	{
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}
	
		String TIMEOUT=new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	
		//Created By Priyanka Z 10-03-2026
		public void brandNameHeaderValidation() {
			
			try {
				String categorynametext=getElementText(brandNameHeader, DriverManager.getWebDriver(), TIMEOUT);
				Assert.assertEquals(categorynametext, "Brand");
				BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Brand name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Brand name validation fail",e);
				throw e;
			}
			
		}
	
		//Created By Priyanka Z 10-03-2026
		public void enterDataIntoBrandnameField(String Brandname) {
			try {
				
				sendKeys(txtBrand, "Brandname", Brandname, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"brand name value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter brand name value",e);
				throw e;
			}
		}
		
		
		//Created By Priyanka Z 10-03-2026
				public void enterDataIntoEditBrandnameField(String Brandname) {
					try {
						
						sendKeys(txtBrandEdit, "Brandname", Brandname, TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"brand name value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter brand name value",e);
						throw e;
					}
				}
			
		
		//Created By Priyanka Z 10-03-2026
		public void manufacturerHeadertextValidation() {
			
			try {
				String categorytypetext=getElementText(manufacturerHeaderText, DriverManager.getWebDriver(), TIMEOUT );
				Assert.assertEquals(categorytypetext, "Manufacturer");
				BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Manufacturer validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Manufacturer validation fail",e);
				throw e;
			}
			
		}
	
		//Created By Priyanka Z 10-03-2026
		public void enterDataIntoManufacturerField(String manufacturer) {
			try {
				sendKeys(txtManufacturer, "manufacturer", manufacturer, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"manufacturer value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter manufacturer value",e);
				throw e;
			}
		}
		
		//Created By Priyanka Z 10-03-2026
				public void enterDataIntoEditManufacturerField(String manufacturer) {
					try {
						sendKeys(txtManufacturerEdit, "manufacturer", manufacturer, TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"manufacturer value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter manufacturer value",e);
						throw e;
					}
				}
			
	
		//Created By Priyanka Z 10-03-2026
		public void discountNameHeaderValidation() {
			
			try {
				String discountnametext=getElementText(discountNameHeaderText, DriverManager.getWebDriver(),TIMEOUT);
				Assert.assertEquals(discountnametext, "Discount Name");
				BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Discount Name validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Discount Name validation fail",e);
				throw e;
			}
			
		}
		

		
		//Created By Priyanka Z 10-03-2026
		public void clickDiscountNameDropdown() {
			try {
				clickCustom(discountNameDropDown, "discountNameDropdown", TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"discount name dropdown clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click discount name dropdown ",e);
				throw e;
			}
		}
		
		//Created By Priyanka Z 10-03-2026
		public void enterDataIntoDiscountField(String discountOption) {
			try {
				sendKeys(discountNameDropDown, "discountNameDropDown", discountOption, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"manufacturer value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter manufacturer value",e);
				throw e;
			}
		}
	
		//Created By Priyanka Z 10-03-2026
		public void selectDiscountDropdownoption(String discountOption) {
			scrollToElementByText(discountOption, DriverManager.getWebDriver());
			waitForElementVisibility(DriverManager.getWebDriver().findElement(By.xpath("//p[@text='"+discountOption+"']")), TIMEOUT, DriverManager.getWebDriver());
			WebElement ele = DriverManager.getWebDriver().findElement(By.xpath("//p[@text='"+discountOption+"']"));
			clickCustom(ele, "discount Option", TIMEOUT, DriverManager.getWebDriver());
		}
		
		
		//Created By Priyanka Z 10-03-2026
		 public void descrriptionHeaderValidation() {
				
				try {
					String discountnametext=getElementText(descriptionHeaderText, DriverManager.getWebDriver(), TIMEOUT);
					Assert.assertEquals(discountnametext, "Description");
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Description validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Description validation fail",e);
					throw e;
				}
				
			}
		   
			//Created By Priyanka Z 10-03-2026
		   public void enterDataIntoDescriptionField(String description) {
				try {
					sendKeys(memoDescription, "description", description, TIMEOUT, DriverManager.getWebDriver());
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter description value",e);
					throw e;
				}
			}
	
		 //Created By Priyanka Z 10-03-2026
		   public void enterDataIntoEditDescriptionField(String description) {
				try {
					sendKeys(memoBrandDescriptionEdit, "description", description, TIMEOUT, DriverManager.getWebDriver());
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"description value entered successful");

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter description value",e);
					throw e;
				}
			}
		   
		   
			//Created By Priyanka Z 10-03-2026
		   public void clickProductBrandSaveIcon() {
				try {
					clickCustom(btnSave, "save icon", TIMEOUT, DriverManager.getWebDriver());
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"product category save icon clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click save icon",e);
					throw e;
				}
			}
		   
		   
			//Created By Priyanka Z 10-03-2026
		   public void clickProductBrandCloseIcon() {
				try {
					clickCustom(btnClose, "Close icon", TIMEOUT, DriverManager.getWebDriver());
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"product category Close icon clicked successfully");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to category click Close icon",e);
					throw e;
				}
			}
		   
		   
		   
			//Created By Priyanka Z 10-03-2026
		   public void BrandCreation_withAllData(String brandName, String Manufacture, String discount, String discription)
		   {
			   brandNameHeaderValidation();
			   enterDataIntoBrandnameField(brandName);
			   manufacturerHeadertextValidation();
			   enterDataIntoManufacturerField(Manufacture);
			   discountNameHeaderValidation();
			  new GenericMethods().backOffice_SetDropdownBoxValue(discountNameDropDown,  discount);
			   descrriptionHeaderValidation();
			   enterDataIntoDescriptionField(discription);
			   clickProductBrandSaveIcon();	 

		   }
		   
		   
		   
			//Created By Priyanka Z 10-03-2026
		   public void EditBrand_withAllData(String brandName, String Manufacture, String discount, String discription)
		   {
		   
		 	   brandNameHeaderValidation();
		 	   clearCustom(txtBrandEdit, "clear Brandname", TIMEOUT, DriverManager.getWebDriver());
		 	   enterDataIntoEditBrandnameField(brandName);
		 	   manufacturerHeadertextValidation();
		 	   clearCustom(txtManufacturerEdit, "clear ManufactureName", TIMEOUT, DriverManager.getWebDriver());
		 	   enterDataIntoEditManufacturerField(Manufacture);
		 	   discountNameHeaderValidation();
		 	   clearCustom(lookupDiscountEdit, "clear discount", TIMEOUT, DriverManager.getWebDriver());
				  new GenericMethods().backOffice_SetDropdownBoxValue(lookupDiscountEdit,  discount);
		 	   descrriptionHeaderValidation();
		 	   clearCustom(memoBrandDescriptionEdit, "clear description", TIMEOUT, DriverManager.getWebDriver());
		 	   enterDataIntoEditDescriptionField(discription);
		 	   clickProductBrandSaveIcon();	   
		   }
		   
		   
			//Created By Priyanka Z 11-03-2026
		   public void BrandCreation_withMandatoryData(String brandName)
		   {
			   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		    
				   brandNameHeaderValidation();
				   enterDataIntoBrandnameField(brandName);
				   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				   clickProductBrandSaveIcon();	   

			   }
		   
		   
			//Created By Priyanka Z 11-03-2026
		   public void BrandNameMandatoryFieldValidation() {
				
				
				try {
					   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					String strErrorMsg = DriverManager.getWebDriver()
							.findElement(By.xpath("//tr[@class='dxgvEditingErrorRow_MetropolisCustom']")).getText();
						Assert.assertEquals(strErrorMsg.trim(), "Field  'Brand' must be entered.");
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"category name exist error message validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Field  'Brand' must be entered. validation fail",e);
					throw e;
				}  
		   		
		   }
		   
		   
		   
		   
			//Created By Priyanka Z 11-03-2026
		   public void BrandNameExistErrorMessageValidation() {			
				try {
					new GenericMethods().fn_WebElement_Highlight("Web", brandNameExistErrorMessage);
					String strErrorMsg = getElementText(brandNameExistErrorMessage, DriverManager.getWebDriver(), TIMEOUT);;
						Assert.assertEquals(strErrorMsg.trim(), "Brand name already exists.");
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Brand name exist error message validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Brand name exist error message validation fail",e);
					throw e;
				}
				}
		   
		   
		   
		   
		   
		   
		}
		   
		   

