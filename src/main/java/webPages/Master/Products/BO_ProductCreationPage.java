package webPages.Master.Products;

import java.io.File;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.ProductBrand.BO_BrandCreationPage;
import webPages.Master.Supplier.BO_SupplierCreationPage;

public class BO_ProductCreationPage extends WebDriverUtility {


	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	
	// EntryPageObjects
	@FindBy(xpath = "//td[@id=\"body_lookup_FoodType_callbackFields_txt_TextField_B1\"]")
	WebElement lookupFoodType;
		@FindBy(xpath = "//input[@id='body_lookup_ProductTypeCode_callbackFields_txt_TextField_I']")
		WebElement lookupProductType;
		@FindBy(xpath = "//input[@id='body_lookup_CategoryID_callbackFields_txt_TextField_I']")
		WebElement lookupCategory;
		@FindBy(id = "body_lookup_CategoryID_callbackFields_txt_TextField_B1Img")
		private WebElement categoryDropdown;

		@FindBy(id = "body_lookup_BrandID_callbackFields_txt_TextField_B1Img")
		private WebElement BrandDropdown;
		@FindBy(id = "body_lookup_UnitCode_callbackFields_txt_TextField_B1Img")
		private WebElement UnitDropdown;
		@FindBy(xpath = "//input[@id='body_txt_ProductCode_I']")
		WebElement txtProductCode;
		@FindBy(xpath = "//input[@id='body_txt_Product_I']")
		WebElement txtProductName;
		@FindBy(xpath = "//input[@id='body_lookup_UnitCode_callbackFields_txt_TextField_I']")
		WebElement lookupUnit;
		@FindBy(xpath = "//input[@id='body_txt_DefaultPrice_I']")
		WebElement txtDefaultPrice;
		@FindBy(xpath = "//input[@id='body_lookup_TaxGroupID_callbackFields_txt_TextField_I']")
		WebElement lookupTaxGroup;
		@FindBy(xpath = "//input[@id='body_txt_UPC_I']")
		WebElement txtUPCGS1EAN;
		@FindBy(xpath = "//input[@id='body_txt_HSNCode_I']")
		WebElement txtHSNCode;
		@FindBy(xpath = "//input[@id='body_lookup_ParentProductCode_callbackFields_txt_TextField_I']")
		WebElement lookupParentProductCode;
		@FindBy(xpath = "//input[@id='body_lookup_DepartmentID_callbackFields_txt_TextField_I']")
		WebElement lookupDepartment;
		@FindBy(xpath = "//input[@id='body_lookup_BrandID_callbackFields_txt_TextField_I']")
		WebElement lookupBrand;
		
		@FindBy(xpath = "//input[@id=\"body_lookup_ProductManageByCode_callbackFields_txt_TextField_I\"]")
		WebElement lookupProductManagedBy;
		
		
		/*
		 * @FindBy(xpath =
		 * "//input[@id='body_lookup_UnitCode_callbackFields_txt_TextField_I']")
		 * WebElement lookupUnit;
		 */

		@FindBy(xpath = "//input[@id='body_lookup_ModeOfTransportCode_checkComboBox_I']")
		WebElement comboModeOfTransport;
		@FindBy(xpath = "//textarea[@id='body_txt_Description_I']")
		WebElement memoDescription;
		@FindBy(xpath = "//input[@id='body_lookup_ProcurementMethodCode_callbackFields_txt_TextField_I']")
		WebElement lookupProcurementMethod;
		@FindBy(xpath = "//input[@id='body_lookup_ValuationMethodCode_callbackFields_txt_TextField_I']")
		WebElement lookupValuationMethod;
		@FindBy(xpath = "//input[@id='body_lookup_DefaultDiscountRuleID_callbackFields_txt_TextField_I']")
		WebElement lookupDefaultDiscoutRule;
		@FindBy(xpath = "//span[@id ='body_chk_AllowNegativeStock_S_D']")
		WebElement chkAllowNegativeStock;
		@FindBy(xpath = "//span[@id='body_chk_PurchaseItem_S_D']")
		WebElement chkPurchaseItems;
		@FindBy(xpath = "//span[@id='body_chk_SalesItem_S_D']")
		WebElement chkSalesItems;
		
		@FindBy(xpath = "//span[@id='body_chk_ReturnAllowed_S_D']")
		WebElement chkReturnAllowed;
		
		@FindBy(xpath = "//span[@id ='body_chk_Active_S_D']")
		WebElement chkActive;
		@FindBy(xpath = "//span[@id='body_chk_ApplicableForAllBranch_S_D']")
		WebElement chkApplicableForAllBranch;

		// Entry Page bottom bar buttons
		@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")
		WebElement btnClose;
		@FindBy(xpath = "//div[@id = 'body_btnSave_CD']")
		WebElement btnSave;
		@FindBy(xpath = "//div[@id = 'body_btnSaveAndNew_CD']")
		WebElement btnSaveandCreateNew;

		// Record Delete Element
		@FindBy(xpath = "//div[@id = 'body_appConfirm_btnConfirm']")
		WebElement btnDeleteYesXpath;
		@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject']")	
		WebElement btnDeleteNoXpath;
		
		
		//Mandaory Fields Error Message
		@FindBy(xpath="//td[text()='Please select a product type']") private WebElement productTypeErrorMsg;
		@FindBy(xpath="//td[text()='Please select category']") private WebElement categoryErrorMsg;
		@FindBy(xpath="//td[text()='msg_enter_product_code']") private WebElement productCodeErrorMsg;
		@FindBy(xpath="//td[text()='Please enter product name']") private WebElement productNameErrorMsg;
		@FindBy(xpath="//td[text()='Please select unit']") private WebElement unitErrorMsg;
		@FindBy(xpath="//td[text()='Please enter a default price.']") private WebElement defaultPriceErrorMsg;
		@FindBy(xpath="//td[text()='Please select valuation method']") private WebElement valuationMethodErrorMsg;

         //25-03-2026 Priyanka Z
		//Documnet Section Element 
		@FindBy(xpath="//div[@id='div_INV_ProductDocumets']")private WebElement documentSection;
		@FindBy(xpath="//input[@id='body_lookup_DocumentType_callbackFields_txt_TextField_I']")private WebElement lookupDocumentType;
		@FindBy(xpath="//input[@id='body_txt_DocumentNo_I']")private WebElement documentNumberText;
		@FindBy(xpath="//input[@id='body_txt_FileTitle_I']")private WebElement documentFileTitleText;
		@FindBy(xpath="//textarea[@id=\"body_txt_Remarks_I\"]")private WebElement documentRemarkText;
		@FindBy(xpath="//span[@id='body_chk_Verified']")private WebElement documentVerifiedChkBox;
		@FindBy(xpath="//td[@id='body_upld_DocumentID_UploadFile_Browse0']")private WebElement documentBrowsebtn;
        @FindBy(xpath="//div[@id=\"body_btnAddToGrid\"]")private WebElement documentAddBtn;
        @FindBy(xpath="//div[@id=\"body_btnReset\"]")private WebElement documenClearBtn;
        //26-03-2026
        @FindBy(xpath="//div[@id='body_callbackpanel_btnDocumentDelete_CD']") private WebElement deleteUploadedDocument;
        @FindBy(xpath="//img[@title=\"Edit\"]")private WebElement editDocumentBtn;
        @FindBy(xpath="//img[@title='Delete']")private WebElement deleteDocumentBtn;
        @FindBy(xpath="//img[@title='Download']")private WebElement downloadDocumentBtn;

        
        //26-03-2026 Priyanka Z
        //Sales Price Section Weblement
		@FindBy(xpath="//div[@id='div_INV_ProductEntrySalesPrice']")private WebElement salesPriceSection;
		@FindBy(xpath="//input[@id='body_lookup_PriceListID_I']")private WebElement lookupPriceCatalogName;
		@FindBy(xpath="//input[@id='body_txt_UnitPrice_I']")private WebElement unitPriceText;
        @FindBy(xpath="//div[@id='body_btnAddToGrid_CD']")private WebElement salesPriceAddBtn;
        @FindBy(xpath="//span[text()='A record already exists with the same price catalog name.']")private WebElement priceCatalogExistErrMsg;


      //26-03-2026 Priyanka Z
        //Note Section Weblement
		@FindBy(xpath="//div[@id='div_INV_ProductNotes']")private WebElement noteSection;
		@FindBy(xpath="//input[@id='body_txt_NotesSubject_I']")private WebElement noteSubjectField;
		@FindBy(xpath="//body[@class=\"dxheDesignViewArea_MetropolisCustom dxheViewArea_MetropolisCustom dxhe-docTypeXHTML dxheDesignViewArea\"]")private WebElement noteBodyTextArea;
        @FindBy(xpath="//div[@id=\"body_btnAddToGrid\"]")private WebElement noteAddBtn;
        @FindBy(xpath="//div[@id='body_btnReset']")private WebElement noteClearBtn;
        @FindBy(xpath="//img[@title=\"Edit\"]") private WebElement noteEditButton;
        @FindBy(xpath="//img[@title=\"Delete\"]") private WebElement noteDeleteButton;

        
        
        

		public BO_ProductCreationPage() {
			PageFactory.initElements(DriverManager.getWebDriver(), this);
		}

		
		
		
		
		public void enterDataIntoProductType(String productType)
		{	try {
			threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clearCustom(lookupProductType, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());
			clickCustom(lookupProductType, " Product TYpe Button", TIMEOUT, DriverManager.getWebDriver());

					//waitForElementVisibility(lookupProductType, TIMEOUT, DriverManager.getWebDriver());
					new GenericMethods().fn_WebElement_Highlight("Web", lookupProductType);
		          new GenericMethods().backOffice_SetDropdownBoxValue(lookupProductType,  productType);
					BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "product type selected ");
			}
			catch(Exception e)		
			{
				BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select product type");
				throw e;
				}	
				}
		
		
	

		public void enterDataIntoProductCategory(String productCatagory)
		{	try {
					waitForElementVisibility(lookupCategory, TIMEOUT, DriverManager.getWebDriver());
					
					new GenericMethods().fn_WebElement_Highlight("Web", lookupCategory);
					clearCustom(lookupCategory, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());
		          new GenericMethods().backOffice_SetDropdownBoxValue(lookupCategory,  productCatagory);
					BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "discount rule selected ");
			}
			catch(Exception e)		
			{
				BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select product type");
				throw e;
				}	
				}
		
		
		

		//Created By Priyanka Z 17-03-2026
				public void enterDataIntoProductCodeField(String productCode) {
					try {
						new GenericMethods().fn_WebElement_Highlight("Web", txtProductCode);
						sendKeys(txtProductCode, "product Code", productCode, TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"product Code value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter product code value",e);
						throw e;
					}
				}
		
		
				//Created By Priyanka Z 17-03-2026
				public void enterDataIntoProductNameField(String productName) {
					try {
						new GenericMethods().fn_WebElement_Highlight("Web", txtProductName);
						clearCustom(txtProductName, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());
						sendKeys(txtProductName, "Product Name", productName, TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"product Code value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter product code value",e);
						throw e;
					}
				}
		
				//Created By Priyanka Z 17-03-2026
				public void enterDataIntoUnitDropDown(String unit)
				{	try {
							//waitForElementVisibility(lookupUnit, TIMEOUT, DriverManager.getWebDriver());
							new GenericMethods().fn_WebElement_Highlight("Web", lookupUnit);
							clearCustom(lookupUnit, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());
				          new GenericMethods().backOffice_SetDropdownBoxValue(lookupUnit,  unit);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "unit value selected ");
					}
					catch(Exception e)		
					{
						BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select unit value");
						throw e;
						}	
						}
		
		
				//Created By Priyanka Z 17-03-2026
				public void enterDataIntoDefaultPriceField(String defaultPrice) {
					try {
						new GenericMethods().fn_WebElement_Highlight("Web", txtDefaultPrice);
						clearCustom(txtDefaultPrice, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());
						sendKeys(txtDefaultPrice, "Product Name", defaultPrice, TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"default price value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter default price value",e);
						throw e;
					}
				}
	
				//Created By Priyanka Z 25-03-2026
				public void enterDataIntoTaxGroupDropDown(String taxGroup)
				{	try {
							//waitForElementVisibility(lookupUnit, TIMEOUT, DriverManager.getWebDriver());
							new GenericMethods().fn_WebElement_Highlight("Web", lookupTaxGroup);
							clearCustom(lookupTaxGroup, "Tax Group DropDown", TIMEOUT, DriverManager.getWebDriver());
				          new GenericMethods().backOffice_SetDropdownBoxValue(lookupTaxGroup,  taxGroup);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "tax group selected ");
					}
					catch(Exception e)		
					{
						BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select tax group value");
						throw e;
						}	
						}
				
				
		
				//Created By Priyanka Z 17-03-2026
				public void enterDataIntoProductManagedByDropDown(String productManagedBy)
				{	try {
					
							waitForElementVisibility(lookupProductManagedBy, TIMEOUT, DriverManager.getWebDriver());
							clearCustom(lookupProductManagedBy, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());
							new GenericMethods().fn_WebElement_Highlight("Web", lookupProductManagedBy);
				          new GenericMethods().backOffice_SetDropdownBoxValue(lookupProductManagedBy,  productManagedBy);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ " Product Managed By dropdown value selected ");
					}
					catch(Exception e)		
					{
						BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select  Product Managed By dropdown value");
						throw e;
						}	
						}
		
				//Created By Priyanka Z 17-03-2026
				public void enterDataIntoProcurementMethodDropDown(String procurementMethod)
				{	try {
					
							waitForElementVisibility(lookupProcurementMethod, TIMEOUT, DriverManager.getWebDriver());
							clearCustom(lookupProcurementMethod, " Product Managed By dropdown", TIMEOUT, DriverManager.getWebDriver());

							new GenericMethods().fn_WebElement_Highlight("Web", lookupProcurementMethod);
				          new GenericMethods().backOffice_SetDropdownBoxValue(lookupProcurementMethod,  procurementMethod);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ " Procurement Method dropdown value selected ");
					}
					catch(Exception e)		
					{
						BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select  Procurement Method dropdown value");
						throw e;
						}	
						}
				
				
				
				//Created By Priyanka Z 17-03-2026
				public void enterDataIntoValuationMethodDropDown(String valuationMethod)
				{	try {
					
							waitForElementVisibility(lookupValuationMethod, TIMEOUT, DriverManager.getWebDriver());
							clearCustom(lookupValuationMethod, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());

							new GenericMethods().fn_WebElement_Highlight("Web", lookupValuationMethod);
				          new GenericMethods().backOffice_SetDropdownBoxValue(lookupValuationMethod,  valuationMethod);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "valuation Method value selected ");
					}
					catch(Exception e)		
					{
						BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select valuation Method value");
						throw e;
						}	
						}
				
				
				//Created By Priyanka Z 25-03-2026
				public void enterDataIntoDefaultDiscountRulesDropDown(String defaultDiscountRules)
				{	try {
							waitForElementVisibility(lookupDefaultDiscoutRule, TIMEOUT, DriverManager.getWebDriver());
							new GenericMethods().fn_WebElement_Highlight("Web", lookupDefaultDiscoutRule);
							clearCustom(lookupDefaultDiscoutRule, "Default Discount Rule DropDown", TIMEOUT, DriverManager.getWebDriver());
				          new GenericMethods().backOffice_SetDropdownBoxValue(lookupDefaultDiscoutRule,  defaultDiscountRules);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "Default Discount Rule selected ");
					}
					catch(Exception e)		
					{
						BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select Default Discount Rule value");
						throw e;
						}	
						}
				
		
				//Created By Priyanka Z 25-03-2026
				public void clickOnApplicableForAllBranchButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", chkApplicableForAllBranch);
						clickCustom(chkApplicableForAllBranch, "Applicable For All Branch Check Box", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Applicable For All Branch Check Box clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Applicable For All Branch Check Box",e);
						throw e;
					}
				}
				
				//Created By Priyanka Z 25-03-2026
				public void clickOnReturnAllowedCheckBox() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", chkReturnAllowed);
						clickCustom(chkReturnAllowed, "Return Allowed Check Box", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Return Allowed Check Box clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Return Allowed Check Box",e);
						throw e;
					}
				}
				
				
				//Created By Priyanka Z 17-03-2026
				public void clickAllowNegativeStockButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", chkAllowNegativeStock);
						clickCustom(chkAllowNegativeStock, "Allow Negative Stock Check Box", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Allow Negative Stock Check Box clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Allow Negative Stock Check Box",e);
						throw e;
					}
				}
				
				
				//Created By Priyanka Z 17-03-2026
				public void clickOnProductSaveButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

						clickCustom(btnSave, " Product Save Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Save Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Product Save Button ",e);
						throw e;
					}
				}
				
				
				
				

				//Created By Priyanka Z 17-03-2026
				public void clickOnProductCloseButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", btnClose);

						clickCustom(btnClose, " Product Close Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Close Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Product Close Button ",e);
						throw e;
					}
				}
				
				
				
				

				//Created By Priyanka Z 24-03-2026
				public void clickOnActiveButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

						clickCustom(chkActive, " Product Active Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Active Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Product Active Button ",e);
						throw e;
					}
				}
				
				
				
				
				
				
				
				
				
				
				
				
				
				
				   
					public void createProductWithAllDetails(String foodType,String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String groupTax, String hsnCode,String parentProduct, String department,String brand,
							String productManagedBy, String description,String procurementMethod,String valuationMethod, String defaultDiscountRule)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

			             try {
			 				new GenericMethods().fn_WebElement_Highlight("Web", lookupFoodType);
			   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupFoodType,  foodType);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" food type entered successful");

						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter food type",e);
							throw e;
						}
			             
			             try {
								enterDataIntoProductType(productType);
								enterDataIntoProductCategory(productCatagory);
								enterDataIntoProductCodeField(productCode);
								enterDataIntoProductNameField(productName);
								enterDataIntoUnitDropDown(unit);
								enterDataIntoDefaultPriceField(defaultPrice);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"productType, productCatagory,productCode,productName, unit, defaultPrice entered successful");

			             }catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter productType, productCatagory,productCode,productName, unit, defaultPrice",e);
								throw e;
							}
			             
			             try {
				 				new GenericMethods().fn_WebElement_Highlight("Web", lookupTaxGroup);
				   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupTaxGroup,  groupTax);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" group tax entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter group tax",e);
								throw e;
							}
			             try {
								new GenericMethods().fn_WebElement_Highlight("Web", txtHSNCode);
								sendKeys(txtHSNCode, "HSN Code", hsnCode, TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"HSN Code value entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter HSN code value",e);
								throw e;
							}
			             
						try {
							new GenericMethods().fn_WebElement_Highlight("Web",lookupParentProductCode );
				   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupParentProductCode,  parentProduct);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Parent Product Code value entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Parent Product Code",e);
								throw e;
							}
				    
						try {
							new GenericMethods().fn_WebElement_Highlight("Web",lookupDepartment );
				   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupDepartment,  department);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Department value entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Department value",e);
								throw e;
							}
				    
						try {
							new GenericMethods().fn_WebElement_Highlight("Web",lookupBrand );
				   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupBrand,  brand);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Brand value entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Brand value",e);
								throw e;
							}

						try {
							new GenericMethods().fn_WebElement_Highlight("Web",lookupProductManagedBy );
				   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupProductManagedBy,  productManagedBy);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" product ManagedBy value entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter product ManagedBy value",e);
								throw e;
							}
						
						try {
							new GenericMethods().fn_WebElement_Highlight("Web", memoDescription);
							sendKeys(memoDescription, "Description Field", productCode, TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Description value entered successful");

						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Description value",e);
							throw e;
						}
						try {
							new GenericMethods().fn_WebElement_Highlight("Web",lookupProcurementMethod );
				   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupProcurementMethod,  procurementMethod);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" lookupProcurement Method value entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter lookup Procurement Method value",e);
								throw e;
							}
						
						try
						{
						enterDataIntoValuationMethodDropDown(valuationMethod);
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" valuation Method  value entered successful");
						}catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter lookup Pvaluation Method value",e);
							throw e;
						}
						try {
							new GenericMethods().fn_WebElement_Highlight("Web",lookupDefaultDiscoutRule );
				   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupDefaultDiscoutRule,  defaultDiscountRule);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Default Discount Rule value entered successful");

							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Default Discount Rule value",e);
								throw e;
							}
						try {
							clickCustom(chkAllowNegativeStock, "allow Negative Stock Check Box", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"allow Negative Stock Check Box clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click allow Negative Stock Check Box",e);
							throw e;
						}
						try {
							clickCustom(chkAllowNegativeStock, "allow Negative Stock Check Box", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"allow Negative Stock Check Box clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click allow Negative Stock Check Box",e);
							throw e;
						}
						try {
							clickCustom(chkPurchaseItems, "purchase item Check Box", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"purchase item Check Box clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click purchase item Check Box",e);
							throw e;
						}
						try {
							clickCustom(chkSalesItems, "sales item Check Box", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"sales item Check Box clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click sales item Check Box",e);
							throw e;
						}
						try {
							clickCustom(chkReturnAllowed, "return Allowed Check Box", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"return Allowed Check Box clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click return Allowed Check Box",e);
							throw e;
						}
					}	
				
					
					
					//Created By Priyanka Z 17-03-2026
					   public void mandatoryFieldValidationForProduct() {	
							DriverManager.getWebDriver().switchTo().frame("ifrmContent");
						   clickOnProductSaveButton();
							try {
								new GenericMethods().fn_WebElement_Highlight("Web", categoryErrorMsg);
								String strErrorMsg = getElementText(categoryErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please select category");
								BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Please select category error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please select category error message validation fail",e);
								throw e;
							}
							
							try {
								new GenericMethods().fn_WebElement_Highlight("Web",  productCodeErrorMsg);
								String strErrorMsg = getElementText( productCodeErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "msg_enter_product_code");
								BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"msg_enter_product_code error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"msg_enter_product_code error message validation fail",e);
								throw e;
							}
							try {
								new GenericMethods().fn_WebElement_Highlight("Web",  productNameErrorMsg);
								String strErrorMsg = getElementText( productNameErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please enter product name");
								BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Please enter product name error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter product name error message validation fail",e);
								throw e;
							}
							try {
								new GenericMethods().fn_WebElement_Highlight("Web",  unitErrorMsg);
								String strErrorMsg = getElementText( unitErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please select unit");
								BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Please select unit error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please select unit error message validation fail",e);
								throw e;
							}
							try {
								new GenericMethods().fn_WebElement_Highlight("Web",  defaultPriceErrorMsg);
								String strErrorMsg = getElementText( defaultPriceErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please enter a default price.");
								BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"Please enter a default price. error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter a default price. error message validation fail",e);
								throw e;
							}
							
							clickOnProductCloseButton();
							DriverManager.getWebDriver().switchTo().parentFrame();

							}
					   	
					
					   
					   
				
					
					//Created By Priyanka 17-3-2026

					public void createProductWithMandatoryDetails(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickOnProductSaveButton();
				}
					
					//Created By Priyanka 18-3-2026
					public void createBatchAndSerialProductDetails(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String productManagedBy, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoProductManagedByDropDown(productManagedBy);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();

						
						
					}
			
					
					//Created By Priyanka 18-3-2026
					public void createMakeProduct(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String procurementMethod, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoProcurementMethodDropDown(procurementMethod);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();

						
						
					}
					
					

					//Created By Priyanka 18-3-2026
					public void createAllowNegativeProduct(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickAllowNegativeStockButton();
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();

						
						
					}
					
				

					//Created By Priyanka 24-3-2026
					public void createInactiveProduct(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickOnActiveButton();
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();					
						
					}
					
					
					

					//Created By Priyanka 17-3-2026

					public void editProductWithMandatoryDetails( String productCatagory, String productName
							,String unit, String defaultPrice, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						//enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						//enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();

						
						
					}
			
					//Created By Priyanka 25-3-2026
					public void createProductWithDisablingApplicableForAllBranch(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickOnApplicableForAllBranchButton();
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();					
					}
					
				
					//Created By Priyanka 25-3-2026
					public void createReturnableProduct(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						clickOnReturnAllowedCheckBox();
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();					
					}
							
					//Created By Priyanka 25-3-2026
					public void createProductWithTaxGroupAndDefaultDiscountRule(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String taxGroup, String valuationMethod, String defaultDiscountRule)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoTaxGroupDropDown(taxGroup);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						enterDataIntoDefaultDiscountRulesDropDown(defaultDiscountRule);
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();					
					}
							
					 //Created By Priyanka 17-3-2026

					public void createProductWithAssetCatagory(String productType, String productCatagory, String productCode, String productName
							,String unit, String defaultPrice, String valuationMethod)
					{
						DriverManager.getWebDriver().switchTo().frame("ifrmContent");

						enterDataIntoProductType(productType);
						enterDataIntoProductCategory(productCatagory);
						enterDataIntoProductCodeField(productCode);
						enterDataIntoProductNameField(productName);
						enterDataIntoUnitDropDown(unit);
						enterDataIntoDefaultPriceField(defaultPrice);
						enterDataIntoValuationMethodDropDown(valuationMethod);
						//WebElement salesItemCheckbox = driver.findElement(By.xpath("//span[contains(@id,'chk_SalesItem')]//input"));
						//WebElement returnAllowedCheckbox = driver.findElement(By.xpath("//span[contains(@id,'chk_ReturnAllowed')]//input"));

						// check Sales Item
						String salesClass = chkSalesItems.getDomAttribute("class");

						if (salesClass != null && salesClass.contains("Disabled")) {
						    System.out.println("Sales Item checkbox is NOT clickable");
						} else {
						    System.out.println("Sales Item checkbox is clickable");
						}

						// check Return Allowed
						String returnClass = chkReturnAllowed.getDomAttribute("class");

						if (returnClass != null && returnClass.contains("Disabled")) {
						    System.out.println("Return Allowed checkbox is NOT clickable");
						} else {
						    System.out.println("Return Allowed checkbox is clickable");
						}
						
						
						clickOnProductSaveButton();
						clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();					

				}
					
				   
					
					//Created By Priyanka Z 11-03-2026
					   public void productMandatoryFieldValidation() {
							new GenericMethods().fn_WebElement_Highlight("Web", lookupProductType);
							clearCustom(lookupProductType, " Product Type DropDown", TIMEOUT, DriverManager.getWebDriver());
							new GenericMethods().fn_WebElement_Highlight("Web", valuationMethodErrorMsg);
							clearCustom(valuationMethodErrorMsg, " Valuation Method DropDown", TIMEOUT, DriverManager.getWebDriver());
							clickOnProductSaveButton();

							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
									new GenericMethods().fn_WebElement_Highlight("Web", productTypeErrorMsg);
									String strErrorMsg = getElementText(productTypeErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please select a product type");
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Please select a product type error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please select a product type validation fail",e);
								throw e;
							}  
							
							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
									new GenericMethods().fn_WebElement_Highlight("Web", categoryErrorMsg);
									String strErrorMsg = getElementText(categoryErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please select category");
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Please select category error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please select category validation fail",e);
								throw e;
							} 
							

							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
									new GenericMethods().fn_WebElement_Highlight("Web", productCodeErrorMsg);
									String strErrorMsg = getElementText(productCodeErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "msg_enter_product_code");
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"msg_enter_product_code error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"msg_enter_product_code validation fail",e);
								throw e;
							}  
							
							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
									new GenericMethods().fn_WebElement_Highlight("Web", productNameErrorMsg);
									String strErrorMsg = getElementText(productNameErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please enter product name");
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Please enter product name error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter product name validation fail",e);
								throw e;
							}  
					   		
							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
									new GenericMethods().fn_WebElement_Highlight("Web", unitErrorMsg);
									String strErrorMsg = getElementText(unitErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please select unit");
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Please select unit error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please select unit validation fail",e);
								throw e;
							}  
					   		
							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));								   
									new GenericMethods().fn_WebElement_Highlight("Web", defaultPriceErrorMsg);
									String strErrorMsg = getElementText(defaultPriceErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;
									Assert.assertEquals(strErrorMsg.trim(), "Please enter a default price.");
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Please enter a default price. error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter a default price. validation fail",e);
								throw e;
							}  
							
							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								    
									new GenericMethods().fn_WebElement_Highlight("Web", valuationMethodErrorMsg);

									String strErrorMsg = getElementText(valuationMethodErrorMsg, DriverManager.getWebDriver(), TIMEOUT);;

									Assert.assertEquals(strErrorMsg.trim(), "Please select valuation method");
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Please select valuation method error message validation successful");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please select valuation method validation fail",e);
								throw e;
							}  
							
							clickOnProductCloseButton();
							
					   }
					
					
					   //Adding Document All required methods
						//Created By Priyanka Z 25-03-2026
						public void clickOnProductDocumentSection() {
							try {
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime1", IpathConstant.propertyFIlepath));
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime1", IpathConstant.propertyFIlepath));
								waitForElementVisibility(documentSection, TIMEOUT, DriverManager.getWebDriver());
								new GenericMethods().fn_WebElement_Highlight("Web", documentSection);
								clickCustom(documentSection, " Product Document Section", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Document Section clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document Section ",e);
								throw e;
							}
						}
					 //Created By Priyanka Z 25-03-2026
						public void enterDataIntoDcoumentTypeDropDown(String documentTyepe)
						{	try {							
								waitForElementVisibility(lookupDocumentType, TIMEOUT, DriverManager.getWebDriver());
								clearCustom(lookupDocumentType, "document type dropdown", TIMEOUT, DriverManager.getWebDriver());
								new GenericMethods().fn_WebElement_Highlight("Web", lookupDocumentType);
						        new GenericMethods().backOffice_SetDropdownBoxValue(lookupDocumentType,  documentTyepe);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "document type dropdown value selected ");
							}
							catch(Exception e){
							BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to select valuation Method document type dropdown value");
							throw e;
								}	
								}
						
						 //Created By Priyanka Z 25-03-2026
						public void enterDataIntoDocumentNumberField(String documentNumber)
						{	try {
									waitForElementVisibility(documentNumberText, TIMEOUT, DriverManager.getWebDriver());
									new GenericMethods().fn_WebElement_Highlight("Web", documentNumberText);
									clearCustom(documentNumberText, "Document Number", TIMEOUT, DriverManager.getWebDriver());
						            new GenericMethods().backOffice_SetDropdownBoxValue(documentNumberText,  documentNumber);
									BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "Entered data into Document Number fields ");
							}
							catch(Exception e){
								BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to Entere data into Document Number fields");
								throw e;
								}	
								}
					   
						 //Created By Priyanka Z 25-03-2026
						public void enterDataIntoDocumentFileTitleField(String fileTitle)
						{	try {
									waitForElementVisibility(documentFileTitleText, TIMEOUT, DriverManager.getWebDriver());
									new GenericMethods().fn_WebElement_Highlight("Web", documentFileTitleText);
									clearCustom(documentFileTitleText, "File Title", TIMEOUT, DriverManager.getWebDriver());
						            new GenericMethods().backOffice_SetDropdownBoxValue(documentFileTitleText,  fileTitle);
									BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "Entered data into Document File Title fields ");
							}
							catch(Exception e){
								BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to Entere data into Document File Title fields");
								throw e;
								}	
								}
						
						
						 //Created By Priyanka Z 25-03-2026
						public void enterDataIntoDocumentRemarkField(String docRemark)
						{	try {
									waitForElementVisibility(documentRemarkText, TIMEOUT, DriverManager.getWebDriver());
									new GenericMethods().fn_WebElement_Highlight("Web", documentRemarkText);
									clearCustom(documentRemarkText, "Document Remark", TIMEOUT, DriverManager.getWebDriver());
						            new GenericMethods().backOffice_SetDropdownBoxValue(documentRemarkText,  docRemark);
									BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "Entered data into Document Remark fields ");
							}
							catch(Exception e){
								BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to Entere data into Document Remark fields");
								throw e;
								}	
								}

					
					   
						//Created By Priyanka Z 25-03-2026
						public void clickOnProductDocumentBrowseButton() {
							try {
								//threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", documentBrowsebtn);

								clickCustom(documentBrowsebtn, " Product Document Browse Button", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Document Browse Button clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document Browse Button ",e);
								throw e;
							}
						}
					   
						//Created By Priyanka Z 25-03-2026
						public void clickOnDocumentVerifiedCheckBox() {
							try {
								//threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", documentVerifiedChkBox);
								clickCustom(documentVerifiedChkBox, "Document Verified CheckBox", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Document Verified CheckBox clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Document Verified CheckBox ",e);
								throw e;
							}
						}
						
						//Created By Priyanka Z 25-03-2026
						public void clickOnProductDocumentAddButton() {
							try {
								//threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", documentAddBtn);
	    						clickCustom(documentAddBtn, " Product Document Add Button", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Document Add Button clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document Add Button ",e);
								throw e;
							}
						}
					   
 
						//Created By Priyanka Z 25-03-2026
						public void clickOnProductDocumentClearButton() {
							try {
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", documenClearBtn);
	    						clickCustom(documenClearBtn, " Product Document Clear Button", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Document Clear Button clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document Clear Button ",e);
								throw e;
							}
						}
					   

						//Created By Priyanka Z 26-03-2026
						public void clickOnProductUploadedDocumentDeleteText() {
							try {
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", deleteUploadedDocument);
	    						clickCustom(deleteUploadedDocument, " Product Document delete text", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" Product Document delete text clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document delete text ",e);
								throw e;
							}
						}
						//Created By Priyanka Z 26-03-2026
						public void clickOnDocumentEditButton() {
							try {
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", editDocumentBtn);
	    						clickCustom(editDocumentBtn, "  Document edit button", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"  Document edit button clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document edit button ",e);
								throw e;
							}
						}
						//Created By Priyanka Z 26-03-2026
						public void clickOnDocumentDeleteButton() {
							try {
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", deleteDocumentBtn);
	    						clickCustom(deleteDocumentBtn, "  Document delete button", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"  Document delete button clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document delete button ",e);
								throw e;
							}
						}
					   
						//Created By Priyanka Z 26-03-2026
						public void clickOnDocumentDownloadButton() {
							try {
								threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", downloadDocumentBtn);
	    						clickCustom(downloadDocumentBtn, "  Document download button", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"  Document download button clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Document download button ",e);
								throw e;
							}
						}
					   

						//Created By Priyanka Z 25-03-2026
					 public void createDocumentwithMandatoryFieldsForProduct(String filePath)
					 {
						clickOnProductDocumentSection();
     					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
						clickOnProductDocumentBrowseButton();
						GenericMethods.fileUpload(filePath);
						clickOnProductDocumentAddButton();
						clickOnProductSaveButton();

					 }
					   
						//Created By Priyanka Z 25-03-2026
					 public void createDocumentwithAllFieldsForProduct(String documentType,String docNumber,String docFileTitle,String filePath,String docRemark)
					 {   					 
						clickOnProductDocumentSection();
     					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
					    enterDataIntoDcoumentTypeDropDown(documentType);
						enterDataIntoDocumentNumberField(docNumber);
						enterDataIntoDocumentFileTitleField(docFileTitle);
						clickOnProductDocumentBrowseButton();
						GenericMethods.fileUpload(filePath);
						enterDataIntoDocumentRemarkField(docRemark);
						clickOnDocumentVerifiedCheckBox();
						clickOnProductDocumentAddButton();
						clickOnProductSaveButton();

					 }
					   
						//Created By Priyanka Z 25-03-2026
					 public void clearDocumnet(String documentType,String docNumber,String docFileTitle,String filePath,String docRemark)
					 {   					 
						clickOnProductDocumentSection();
     					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
					    enterDataIntoDcoumentTypeDropDown(documentType);
						enterDataIntoDocumentNumberField(docNumber);
						enterDataIntoDocumentFileTitleField(docFileTitle);
						clickOnProductDocumentBrowseButton();
						GenericMethods.fileUpload(filePath);
						enterDataIntoDocumentRemarkField(docRemark);
						clickOnDocumentVerifiedCheckBox();
						clickOnProductDocumentClearButton();
					 }
					 
					 
						//Created By Priyanka Z 26-03-2026
					 public void verifyDocumentFieldsAreEmpty() {
					    try {

					        // Wait for page load
							threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

					        // Text fields validation
							String docType=getElementText(lookupDocumentType, DriverManager.getWebDriver(), TIMEOUT);
					        Assert.assertEquals(docType, "");
					    	String docNum=getElementText(documentNumberText, DriverManager.getWebDriver(), TIMEOUT);
					        Assert.assertEquals(docNum, "");
					        String docFileTitle=getElementText(documentFileTitleText, DriverManager.getWebDriver(), TIMEOUT);
					        Assert.assertEquals(docFileTitle, "");
					        String docRemark=getElementText(documentRemarkText, DriverManager.getWebDriver(), TIMEOUT);
					        Assert.assertEquals(docRemark, "");
					        // Checkbox validation
					        Assert.assertFalse(documentVerifiedChkBox.isSelected(), "Verified checkbox is selected");

					        BaseTest.getLogger(getClass()).info("All document fields are empty and checkbox is unselected");

					    } catch (Exception e) {
					        BaseTest.getErrorLogger().error("Validation failed for empty document fields", e);
					        throw e;
					    }
					}
				
						//Created By Priyanka Z 26-03-2026
					 public void EditDocumentwithAllFieldsForProduct(String documentType,String docNumber,String docFileTitle,String filePath,String docRemark)
					 {   					 
						clickOnProductDocumentSection();
     					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
     					clickOnDocumentEditButton();
     					clearCustom(lookupDocumentType, "document type dropdown", TIMEOUT, DriverManager.getWebDriver());
					    enterDataIntoDcoumentTypeDropDown(documentType);
     					clearCustom(documentNumberText, "document number field", TIMEOUT, DriverManager.getWebDriver());
						enterDataIntoDocumentNumberField(docNumber);
     					clearCustom(documentFileTitleText, "document file title field", TIMEOUT, DriverManager.getWebDriver());
						enterDataIntoDocumentFileTitleField(docFileTitle);
						clickOnProductUploadedDocumentDeleteText();
						clickOnProductDocumentBrowseButton();
						GenericMethods.fileUpload(filePath);
						enterDataIntoDocumentRemarkField(docRemark);
						clickOnDocumentVerifiedCheckBox();
						clickOnProductDocumentAddButton();
						clickOnProductSaveButton();
					 }
					   
				

						//Created By Priyanka Z 11-03-2026
					public void fn_Export_Master_Records(String strExportFormat) {
					    String downloadPath = PropertyFileUtility.readDataFromJson(
								IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "downloadPathforSystem");
					       
					    String fileExtension = "";
					    
					    switch (strExportFormat.toLowerCase().trim()) {
					        case "pdf":
					        	clickOnDocumentDownloadButton ();
					            GenericMethods.fnwait(2);
					            fileExtension = ".pdf";
					            break;

					        case "excel all columns":
					        	clickOnDocumentDownloadButton ();
					            GenericMethods.fnwait(2);
					            fileExtension = ".png";
					            break;

					        case "excel current view":
					        	clickOnDocumentDownloadButton ();
					            GenericMethods.fnwait(2);
					            fileExtension = ".jpg";
					            break;

					    }

					    GenericMethods.fnwait(5); // Wait for download to complete

					    boolean fileFound = false;
					    File folder = new File(downloadPath);
					    File[] files = folder.listFiles();

					    if (files != null) {
					        for (File file : files) {
					            if (file.getName().endsWith(fileExtension)) {
					                fileFound = true;
					                break;
					            }
					        }
					    }				 
					}
					
					
				
					//Sales Price Related  required  ALl methods
					//Created By Priyanka Z 26-03-2026
					public void clickOnSalesPriceSection() {
						try {
							threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime1", IpathConstant.propertyFIlepath));
							threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
							new GenericMethods().fn_WebElement_Highlight("Web", salesPriceSection);
    						clickCustom(salesPriceSection, "Sales Price Section", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" sales Price Section clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Sales Price Section",e);
							throw e;
						}
					}
					
					//Created By Priyanka Z 26-03-2026
					public void enterDataIntoPriceCatalogNameDropDown(String priceCatalog)
					{	try {							
							waitForElementVisibility(lookupPriceCatalogName, TIMEOUT, DriverManager.getWebDriver());
							clearCustom(lookupPriceCatalogName, "price catalog dropdown", TIMEOUT, DriverManager.getWebDriver());
							new GenericMethods().fn_WebElement_Highlight("Web", lookupPriceCatalogName);
					        new GenericMethods().backOffice_SetDropdownBoxValue(lookupPriceCatalogName,  priceCatalog);
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "price catalog dropdown value selected ");
						}
						catch(Exception e){
						BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to selectprice catalog dropdown value");
						throw e;
							}	
							}
					
					

					 //Created By Priyanka Z 26-03-2026
					public void enterDataIntoUnitPriceField(String unitPrice)
					{	try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								new GenericMethods().fn_WebElement_Highlight("Web", unitPriceText);
								clearCustom(unitPriceText, "unit price text field", TIMEOUT, DriverManager.getWebDriver());
					            new GenericMethods().backOffice_SetDropdownBoxValue(unitPriceText,  unitPrice);
								BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "Entered data into unit price field");
						}
						catch(Exception e){
							BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to Entere data into unit price field");
							throw e;
							}	
							}
					
					
					//Created By Priyanka Z 26-03-2026
					public void clickOnSalesPriceAddButton() {
						try {
							threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
							//threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

							new GenericMethods().fn_WebElement_Highlight("Web", salesPriceAddBtn);
    						clickCustom(salesPriceAddBtn, " add  button", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+" add button clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  add button ",e);
							throw e;
						}
					}
					
					
					
					public void priceCatalogExistErrorMessage()
					{
						try {
							new GenericMethods().fn_WebElement_Highlight("Web", priceCatalogExistErrMsg);
							String strErrorMsg = getElementText(priceCatalogExistErrMsg, DriverManager.getWebDriver(), TIMEOUT);;
								Assert.assertEquals(strErrorMsg.trim(), "A record already exists with the same price catalog name.");
							BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"error message validation successfully passed");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"errr message  validation fail",e);
							throw e;
						}
					}
				
					
				public void validateErrorMessage(String priceCatalog, String price)
				{
					clickOnSalesPriceSection();
 					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
					enterDataIntoPriceCatalogNameDropDown(priceCatalog);
					enterDataIntoUnitPriceField(price);
					clickOnSalesPriceAddButton();
					priceCatalogExistErrorMessage();					
					
				}
					
				public void createSpecialOfferPriceCatalog(String priceCatalog, String price)
				{
					clickOnSalesPriceSection();
 					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
					enterDataIntoPriceCatalogNameDropDown(priceCatalog);
					enterDataIntoUnitPriceField(price);
					clickOnSalesPriceAddButton();
					clickOnProductSaveButton();
					 clickOnProductCloseButton();
						DriverManager.getWebDriver().switchTo().parentFrame();				
				}
					
				

				//Note Section Related  required  ALl methods
				//Created By Priyanka Z 26-03-2026
				public void clickOnNoteSection() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime1", IpathConstant.propertyFIlepath));
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", noteSection);
						clickCustom(noteSection, "Note Section", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Note Section clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Note Section",e);
						throw e;
					}
				}	
				
				
				
				//Created By Priyanka Z 26-03-2026
				public void enterDataIntoNoteSubjectField(String noteSubject)
				{	try {							
						waitForElementVisibility(noteSubjectField, TIMEOUT, DriverManager.getWebDriver());
						clearCustom(noteSubjectField, "Note Subject Field", TIMEOUT, DriverManager.getWebDriver());
						new GenericMethods().fn_WebElement_Highlight("Web", noteSubjectField);
				        new GenericMethods().backOffice_SetDropdownBoxValue(noteSubjectField,  noteSubject);
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "Data Entered into Note Subject Field ");
					}
					catch(Exception e){
					BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to Enter data into Note Subject Field");
					throw e;
						}	
						}
				
				//Created By Priyanka Z 26-03-2026
				public void enterDataIntoNoteBodyField(String noteSubject)
				{	try {							
						waitForElementVisibility(noteBodyTextArea, TIMEOUT, DriverManager.getWebDriver());
						clearCustom(noteBodyTextArea, "Note Subject Field", TIMEOUT, DriverManager.getWebDriver());
						new GenericMethods().fn_WebElement_Highlight("Web", noteBodyTextArea);
				        new GenericMethods().backOffice_SetDropdownBoxValue(noteBodyTextArea,  noteSubject);
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+ "Data Entered into Note body  Field ");
					}
					catch(Exception e){
					BaseTest.getErrorLogger().error(CLASS_NAME +"-"+ "failed to Enter data into Note body Field");
					throw e;
						}	
						}
				
				//Created By Priyanka Z 26-03-2026
				public void clickOnNoteAddButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", noteAddBtn);
						clickCustom(noteAddBtn, "Note Add Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Note Add Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Note Add Button",e);
						throw e;
					}
				}	
				
				
				//Created By Priyanka Z 26-03-2026
				public void clickOnNoteEditButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", noteEditButton);
						clickCustom(noteEditButton, "Note Edit Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Note Edit Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Note Edit Button",e);
						throw e;
					}
				}	
				
				//Created By Priyanka Z 27-03-2026
				public void clickOnNoteDeleteButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", noteDeleteButton);
						clickCustom(noteDeleteButton, "Note delete Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Note delete Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Note delete Button",e);
						throw e;
					}
				}	
				//Created By Priyanka Z 26-03-2026
				public void clickOnNoteClearButton() {
					try {
						threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", noteClearBtn);
						clickCustom(noteClearBtn, "Note Clear Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_ProductCreationPage.class).info(CLASS_NAME+"-"+"Note Clear Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Note Clear Button",e);
						throw e;
					}
				}	
				
				//Created By Priyanka Z 26-03-2026
				public void createNote(String noteSubject, String noteBody)
				{
					clickOnNoteSection();
 					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
 					enterDataIntoNoteSubjectField(noteSubject);
 					DriverManager.getWebDriver().switchTo().frame("body_txt_Notes_DesignIFrame");
 					enterDataIntoNoteBodyField(noteSubject);
					DriverManager.getWebDriver().switchTo().parentFrame();
					clickOnNoteAddButton();
					clickOnProductSaveButton();
				    clickOnProductCloseButton();
					DriverManager.getWebDriver().switchTo().parentFrame();

					
				}
				
				//Created By Priyanka Z 26-03-2026
				public void editNote(String noteSubject, String noteBody)
				{
					clickOnNoteSection();
 					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
 					clickOnNoteEditButton();
 					clearCustom(noteSubjectField, "Note subject", TIMEOUT, DriverManager.getWebDriver());
 					enterDataIntoNoteSubjectField(noteSubject);
 					DriverManager.getWebDriver().switchTo().frame("body_txt_Notes_DesignIFrame");
 					clearCustom(noteBodyTextArea, "Note Body Text Area", TIMEOUT, DriverManager.getWebDriver());
 					enterDataIntoNoteBodyField(noteSubject);
					DriverManager.getWebDriver().switchTo().parentFrame();
					clickOnNoteAddButton();
					clickOnProductSaveButton();
				    clickOnProductCloseButton();
					DriverManager.getWebDriver().switchTo().parentFrame();

				}
				
				
				//Created By Priyanka Z 27-03-2026
				public void clearNote()
				{
					clickOnNoteSection();
 					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
 					clickOnNoteEditButton();
 					clickOnNoteClearButton();
 					DriverManager.getWebDriver().switchTo().frame("body_txt_Notes_DesignIFrame");
					//new GenericMethods().fn_WebElement_Highlight("Web", noteSubjectField);
 					String noteSubject=getElementText(noteSubjectField, DriverManager.getWebDriver(), TIMEOUT);
					//new GenericMethods().fn_WebElement_Highlight("Web", noteBodyTextArea);
			    	String noteBody=getElementText(noteBodyTextArea, DriverManager.getWebDriver(), TIMEOUT);
			    	Assert.assertTrue(noteSubject == null || noteSubject.trim().isEmpty(), "Note Subject is not empty");
			    	Assert.assertTrue(noteBody == null || noteBody.trim().isEmpty(), "Note Body is not empty");
					DriverManager.getWebDriver().switchTo().parentFrame();
				    clickOnProductCloseButton();
				
				}
				
				
				//Created By Priyanka Z 27-03-2026
				public void deleteNote()
				{
					clickOnNoteSection();
 					DriverManager.getWebDriver().switchTo().frame("ifrmContent");
 					clickOnNoteEditButton();
 					clickOnNoteDeleteButton();
				
				}
				
				
					
					
					}
