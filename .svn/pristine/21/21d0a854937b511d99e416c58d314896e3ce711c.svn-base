package webPages.Master.Supplier;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.ProductBrand.BO_BrandCreationPage;
import webPages.Master.ProductCategories.ProductCategoryCreationPage;

public class BO_SupplierCreationPage extends WebDriverUtility{

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	//Add Entry page
		@FindBy(xpath = "//input[@id = 'body_txt_Organization_I']") WebElement txtOrganization;
		@FindBy(xpath = "//input[@id = 'body_txt_ShortName_I']")WebElement txtShortName;
		@FindBy(xpath = "//input[@id = 'body_lookup_SegmentID_callbackFields_txt_TextField_I']") WebElement lookupSegment;
		@FindBy(xpath = "//input[@id = 'body_lookup_OwnerOrgBranchID_callbackFields_txt_TextField_I']")WebElement lookupOwner;
		@FindBy(xpath = "//input[@id = 'body_lookup_AccountManagerUserID_callbackFields_txt_TextField_I']")WebElement lookupAccountManager;
		@FindBy(xpath = "//input[@id = 'body_lookup_Industry_callbackFields_txt_TextField_I']") WebElement lookupIndustry;
		@FindBy(xpath = "//input[@id = 'body_lookup_Priority_callbackFields_txt_TextField_I']") WebElement lookupPriority;
		@FindBy(xpath = "//input[@id = 'body_lookup_StatusCode_callbackFields_txt_TextField_I']") WebElement lookupStatus;
		@FindBy(xpath = "//input[@id = 'body_txt_AnnualRevenue_I']")WebElement txtAnnualRevenue;
		@FindBy(xpath = "//input[@id = 'body_lookup_PaymentTermsID_callbackFields_txt_TextField_I']") WebElement lookupPaymentTerms;
		@FindBy(xpath = "//input[@id = 'body_txt_CreditLimit_I']")WebElement txtCreditLimit;
		@FindBy(xpath = "//input[@id = 'body_txt_CreditDays_I']")WebElement txtCreditDays;
		@FindBy(xpath = "//input[@id = 'body_txt_InitialOutstanding_I']")WebElement txtInitialOutstandingAmount;
		@FindBy(xpath="//input[@id='body_lookup_PartyGLCode_callbackFields_txt_TextField_I']") WebElement partyLedger;
		//Contact Details-Section
		@FindBy(xpath = "//input[@id = 'body_cpMobile_txt_Phone_I']")WebElement txtPhone;
		@FindBy(xpath = "//input[@id = 'body_cpMobile_txt_OtherPhone_I']") WebElement txtAnotherPhone;
		@FindBy(xpath = "//input[@id = 'body_txt_Fax_I']")WebElement txtFax;
		@FindBy(xpath = "//input[@id = 'body_txt_Email_I']")WebElement txtEmail;
		@FindBy(xpath = "//input[@id = 'body_txt_OtherEmail_I']")WebElement txtAlternateEmail;
		@FindBy(xpath = "//input[@id = 'body_txt_Website_I']")WebElement txtWebsite;
		@FindBy(xpath = "//input[@id = 'body_txt_FaceBook_I']")WebElement txtFacebook;
		@FindBy(xpath = "//input[@id = 'body_txt_Twitter_I']")WebElement txtTwitter;
		@FindBy(xpath = "//input[@id = 'body_txt_LinkedIn_I']")WebElement txtLinkedln;
		@FindBy(xpath = "//textarea[@id = 'body_txt_Remarks_I']")WebElement memoRemarks;
		//Address Details-Section
		@FindBy(xpath = "//table[@id='body_lookup_CountryCode_callbackFields_txt_TextField']")WebElement lookupCountry;
		@FindBy(xpath = "//table[@id='body_lookup_State']")WebElement lookupState;
		@FindBy(xpath = "//table[@id='body_lookup_City']")WebElement lookupCity;
		@FindBy(xpath = "//input[@id = 'body_txt_Area_I']")WebElement txtArea;
		@FindBy(xpath = "//input[@id = 'body_txt_ZipCode_I']") WebElement txtZipCode;
		@FindBy(xpath = "//input[@id = 'body_txt_StreetName_I']")WebElement txtStreetName;
		@FindBy(xpath = "//input[@id = 'body_txt_DoorNo_I']")WebElement txtDoorNo;
		@FindBy(xpath = "//textarea[@id = 'body_txt_Address_I']")WebElement memoAddress;
		//Registration Details-Section
		@FindBy(xpath = "//input[@id = 'body_txt_RegistrationNo_I']")WebElement txtRegistrationNo;
		@FindBy(xpath = "//input[@id = 'body_txt_LicenseNo_I']")WebElement txtLicenseNo;
		@FindBy(xpath = "//input[@id = 'body_txt_TINNo_I']")WebElement txtTINNo;
		@FindBy(xpath = "//input[@id = 'body_txt_CSTNo_I']")WebElement txtCSTNo;
		@FindBy(xpath = "//input[@id = 'body_txt_PAN_I']") WebElement txtPANNo;
		@FindBy(xpath = "//input[@id = 'body_txt_VATNo_I']")WebElement txtVATNo;
		@FindBy(xpath = "//input[@id = 'body_txt_GSTNo_I']")WebElement txtGSTNo;
		
		
		// Entry Page bottom bar buttons
		@FindBy(xpath = "//div[@id = 'body_btnClose_CD']")	WebElement btnClose;
		@FindBy(xpath = "//div[@id = 'body_btnSave_CD']")	WebElement btnSave;
		
		@FindBy(xpath="//td[text()='Please enter organization']") WebElement supplierMandatoryFieldError;

		//Addding Noted
		@FindBy(xpath="//p[text()='Notes']") private WebElement notedHeader;
		@FindBy(xpath="(//div[@class='tabAddButton'])[2]")private WebElement addBtnForNotes;
		@FindBy(xpath="//span[text()='Subject']")private WebElement noteSubjectHeader;
		@FindBy(xpath="//input[@id='body_txt_NotesSubject_I']")private WebElement subjectTxt;
		@FindBy(xpath="//iframe[@name=\"body_txt_Notes_DesignIFrame\"]")private WebElement noteText;
		@FindBy(xpath="//div[@settingsvalidation-validationgroup='NotesEntry']")private WebElement saveBtnOnNote;
		
		//Adding Documentd
		@FindBy(xpath="//p[text()='Documents']")private WebElement documentHeader;
		String documentstxt="Documents";
		@FindBy(xpath="(//div[@class='tabAddButton'])[1]")private WebElement addBtnForDocuments;
		@FindBy(xpath="//label[text()='Document ID']")private WebElement documentsIdHeader;
		@FindBy(xpath="//div[@settingsvalidation-validationgroup='NotesEntry']")private WebElement saveBtnOnDocuments;
		@FindBy(xpath = "//td[@id = 'body_upld_DocumentID_UploadFile_Browse0']")
		WebElement btnDocumentBrowse;
		 String contactDetails ="Contact Details";
		 
			@FindBy(xpath="//td[text()='Organization name must be unique']") WebElement supplierOrganizationExistError;

		
		public BO_SupplierCreationPage() {
			PageFactory.initElements(DriverManager.getWebDriver(), this);
		}

		// Created By Debasish on 10/03/2026
		public void waitForLoaderToDisappear(WebDriver driver) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions
					.invisibilityOfElementLocated(By.id("body_parentCallbackPanel_ParentGrid_ParentLoadingPnl_LD")));
		}
		

		//Created By Priyanka Z 12-03-2026
		public void clickOnSupplierSaveButton() {
			try {
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", btnSave);
				clickCustom(btnSave, "Save Button", TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Save Button clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Save Button ",e);
				throw e;
			}
		}
		
		
		//Created By Priyanka Z 12-03-2026
				public void clickOnSupplierCloseButton() {
					try {
				          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
							new GenericMethods().fn_WebElement_Highlight("Web", btnClose);
						clickCustom(btnClose, "Close Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Close Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Close Button ",e);
						throw e;
					}
				}
				
				//Created By Priyanka Z 12-03-2026
		public void createSupplierWithMandatoryDetails(String organizationName)
		{
        try {
				
				sendKeys(txtOrganization, "Brandname", organizationName, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" organization Namevalue entered successful");
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          clickOnSupplierSaveButton();
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          clickOnSupplierCloseButton();
		          
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter organization Name",e);
				throw e;
			}		
		}
		
	
		//Created By Priyanka Z 11-03-2026
		   public void supllierNameMandatoryFieldValidation() {
				
				
				try {
					   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						String strErrorMsg = getElementText(supplierMandatoryFieldError, DriverManager.getWebDriver(), TIMEOUT);;

						Assert.assertEquals(strErrorMsg.trim(), "Please enter organization");
					BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Please enter organization error message validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter organization validation fail",e);
					throw e;
				}  
		   		
		   }
		   
		 //Created By Priyanka Z 13-03-2026
		   public void supllierOranizationNameALreadyExistErrorMessage() {
				
				
				try {
					   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						String strErrorMsg = getElementText(supplierOrganizationExistError, DriverManager.getWebDriver(), TIMEOUT);;
						new GenericMethods().fn_WebElement_Highlight("Web", supplierOrganizationExistError);

						Assert.assertEquals(strErrorMsg.trim(), "Organization name must be unique");
					BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Please enter organization error message validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Please enter organization validation fail",e);
					throw e;
				}  
		   		
		   }
		   
		   
		 //Created By Priyanka Z 12-03-2026
			 public void notesSectionHeaderValidation() {
					
					try {
						String notesNameText=getElementText(notedHeader, DriverManager.getWebDriver(), TIMEOUT);
						Assert.assertEquals(notesNameText, "Notes");
						BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Notes validation successful");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Notes validation fail",e);
						throw e;
					}
					
				}
		   
			 
			//Created By Priyanka Z 12-03-2026
				public void clickOnSupplierNotesAddButton() {
					try {
						clickCustom(addBtnForNotes, "Add Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Add Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Add Button ",e);
						throw e;
					}
				}
				//Created By Priyanka Z 12-03-2026
				 public void subjectFieldHeaderValidation() {
						
						try {
							String notesNameText=getElementText(noteSubjectHeader, DriverManager.getWebDriver(), TIMEOUT);
							Assert.assertEquals(notesNameText, "Subject");
							BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Subject validation successful");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Subject validation fail",e);
							throw e;
						}
						
					}
				
				
			//Created By Priyanka Z 12-03-2026
			   public void enterDataIntoSubjectField(String subject) {
					try {
						sendKeys(subjectTxt, "subject", subject, TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"subject value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter subject value",e);
						throw e;
					}
				}
			   
			   
				
				//Created By Priyanka Z 12-03-2026
				   public void enterDataIntoNoteField(String note) {
						try {
							sendKeys(noteText, "note", note, TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"note value entered successful");

						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter note value",e);
							throw e;
						}
					}
		   
				   
				   
					//Created By Priyanka Z 12-03-2026
					public void clickOnNotesSaveButton() {
						try {
							clickCustom(saveBtnOnNote, "Save Button", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Save Button clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Save Button ",e);
							throw e;
						}
					}
			//Created By Priyanka Z 12-03-2026
		public void createSupplierWithNotes(String organizationName, String subject, String note)
		{
       try {
				
				sendKeys(txtOrganization, "Brandname", organizationName, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" organization Namevalue entered successful");
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          notesSectionHeaderValidation();
		          clickOnSupplierNotesAddButton();
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		          subjectFieldHeaderValidation();
		          enterDataIntoSubjectField(subject);
		          enterDataIntoNoteField(note);
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          clickOnNotesSaveButton();
					DriverManager.getWebDriver().switchTo().parentFrame();
		          clickOnSupplierSaveButton();
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          clickOnSupplierCloseButton();
		          
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter organization Name",e);
				throw e;
			}
			
		}
		
	
		
		//Created By Priyanka Z 12-03-2026
		 public void  documentSectionHeaderValidation() {
				
				try {
					String notesNameText=getElementText(documentHeader, DriverManager.getWebDriver(), TIMEOUT);
					Assert.assertEquals(notesNameText, "Documents");
					BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Document validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Document validation fail",e);
					throw e;
				}
				
			}
		
		
		 
			//Created By Priyanka Z 12-03-2026
				public void clickOnSupplierDocumentsAddButton() {
					try {
						clickCustom(addBtnForDocuments, "Add Button", TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Add Button clicked successfully");
					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Add Button ",e);
						throw e;
					}
				}
		 
		 
				
				
		 
				//Created By Priyanka Z 12-03-2026
				 public void  documentIdFieldHeaderValidation() {
						
						try {
							String notesNameText=getElementText(documentsIdHeader, DriverManager.getWebDriver(), TIMEOUT);
							Assert.assertEquals(notesNameText, "Document ID");
							BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Document validation successful");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Document validation fail",e);
							throw e;
						}
						
					}
		 
				//Created By Priyanka Z 12-03-2026
					public void clickOnDocumentsSaveButton() {
						try {
							clickCustom(saveBtnOnDocuments, "Save Button", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"Save Button clicked successfully");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click Save Button ",e);
							throw e;
						}
					}
		 
		 
					// Created By Debasish on 10/03/2026
					public void clickOnFileUploadBrowseButton() {

						try {
							waitForLoaderToDisappear(DriverManager.getWebDriver());
							threadSleep(
									new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
							GenericMethods.fn_WebElement_Highlight("Web", btnDocumentBrowse);
							clickCustom(btnDocumentBrowse, "browse button", TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(ProductCategoryCreationPage.class)
									.info(CLASS_NAME + "-" + "successfully clicked browse button");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click browse button", e);
							throw e;
						}

					}
					//Created By Priyanka Z 12-03-2026
					public void createSupplierWithDocuments(String organizationName, String filePath)
					{
			       try {
							
							sendKeys(txtOrganization, "Brandname", organizationName, TIMEOUT, DriverManager.getWebDriver());
							BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" organization Namevalue entered successful");
					          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					          documentSectionHeaderValidation();
								new GenericMethods().fn_WebElement_Highlight("Web", addBtnForDocuments);
					          clickOnSupplierDocumentsAddButton();
					          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					          DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
								new GenericMethods().fn_WebElement_Highlight("Web", documentsIdHeader);
					          documentIdFieldHeaderValidation();
								new GenericMethods().fn_WebElement_Highlight("Web", btnDocumentBrowse);
					          clickOnFileUploadBrowseButton();
					  		GenericMethods.fileUpload(filePath);					          
					          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					          clickOnDocumentsSaveButton();
								DriverManager.getWebDriver().switchTo().parentFrame();
					          clickOnSupplierSaveButton();
					          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					          clickOnSupplierCloseButton();
					          
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter organization Name",e);
							throw e;
						}
						
					}
					
				
					
		 
		 
					public void enterdataIntoOrganizationField(String orgName)
					{
				          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						try {sendKeys(txtOrganization, "organization name", orgName, TIMEOUT, DriverManager.getWebDriver());
						BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" organization Name value entered successful");

						}
						catch(Exception e)
						{
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter organization Name",e);
							throw e;
						}
					}
		 
		 
		 
	
		 
			public void createSupplierAllDetails(String organizationName, String shortName, String segment,  String accountManager,String industry,String priority,
					String paymentTerms, String creditLimits,String creditDays, String initialOutsatnding, String strpartyLedger, String phoneNumber, String alternatePhoneNumber,
					String fax, String email, String alternateEmail,String website, String remarks, String facebook, String twitter, String linkedln,
					String country, String state, String city, String area, String zipCode, String streetName, String doorNo, String address,String regNumber,
					String licenseNumber, String tin, String cstNum, String pan, String vatNum, String gstin, String filePath, String subject, String note)
			{
	        try {
				new GenericMethods().fn_WebElement_Highlight("Web", txtOrganization);
					sendKeys(txtOrganization, "txtOrganization", organizationName, TIMEOUT, DriverManager.getWebDriver());
					BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" organization Name value entered successful");

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter organization Name",e);
					throw e;
				}
	        
	        
	        try {
				new GenericMethods().fn_WebElement_Highlight("Web", txtShortName);
				sendKeys(txtShortName, "shortName", shortName, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" short Name value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter short Name",e);
				throw e;
			}
	        
	        
             try {
 				new GenericMethods().fn_WebElement_Highlight("Web", lookupSegment);
   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupSegment,  shortName);
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" segment value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter segment value",e);
				throw e;
			}
             
             try {
  				new GenericMethods().fn_WebElement_Highlight("Web", lookupAccountManager);
      			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupAccountManager,  accountManager);
    				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"account Manager entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter account Manager value",e);
				throw e;
			}
	        
             
             try {
   				new GenericMethods().fn_WebElement_Highlight("Web", lookupIndustry);
     			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupIndustry,  industry);
     				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"industry entered successful");

  			} catch (Exception e) {
  				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter industry value",e);
  				throw e;
  			}
              
             
             try {
   				
    			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupPriority,  priority);
   				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"priority entered successful");

   			} catch (Exception e) {
   				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter priority value",e);
   				throw e;
   			}           
             try {
    				new GenericMethods().fn_WebElement_Highlight("Web", txtAnnualRevenue);
 				sendKeys(txtAnnualRevenue, "AnnualRevenue", shortName, TIMEOUT, DriverManager.getWebDriver());
 				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" Annual Revenue value entered successful");
  			} catch (Exception e) {
  				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Annual Revenue value",e);
  				throw e;
  			}
             try {
 				new GenericMethods().fn_WebElement_Highlight("Web", lookupPaymentTerms);
   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupPaymentTerms,  paymentTerms);
  				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" payment Terms value entered successful");
   			} catch (Exception e) {
   				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter payment Terms value",e);
   				throw e;
   			}
             try {
  				new GenericMethods().fn_WebElement_Highlight("Web", txtCreditLimit);
  				sendKeys(txtCreditLimit, "creditLimits", shortName, TIMEOUT, DriverManager.getWebDriver());
  				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" credit Limits value entered successful");
   			} catch (Exception e) {
   				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter credit Limits value",e);
   				throw e;
   			}
             
             try {
   				new GenericMethods().fn_WebElement_Highlight("Web", txtCreditDays);
   				sendKeys(txtCreditDays, "creditDays", creditDays, TIMEOUT, DriverManager.getWebDriver());
   				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" credit days value entered successful");
    			} catch (Exception e) {
    				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter credit days value",e);
    				throw e;
    			}
             try {
    				new GenericMethods().fn_WebElement_Highlight("Web", txtInitialOutstandingAmount);
       				sendKeys(txtInitialOutstandingAmount, "initialOutsatnding", initialOutsatnding, TIMEOUT, DriverManager.getWebDriver());
       				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" initial Outsatnding value entered successful");
        			} catch (Exception e) {
        			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter initial Outsatnding value",e);
        			throw e;
        			}
             try {
 				new GenericMethods().fn_WebElement_Highlight("Web", partyLedger);
      			  new GenericMethods().backOffice_SetDropdownBoxValue(partyLedger,  strpartyLedger);
     				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"party Ledger value entered successful");
      			} catch (Exception e) {
      				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter party Ledger value",e);
      				throw e;
      			}
             try {
  				new GenericMethods().fn_WebElement_Highlight("Web", txtPhone);
    				sendKeys(txtPhone, "phoneNumber", phoneNumber, TIMEOUT, DriverManager.getWebDriver());
    				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" phone Number value entered successful");
     			} catch (Exception e) {
     			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter phone Number value",e);
     			throw e;
     			}
             try {
   				new GenericMethods().fn_WebElement_Highlight("Web", txtAnotherPhone);
 				sendKeys(txtAnotherPhone, "phoneNumber", alternatePhoneNumber, TIMEOUT, DriverManager.getWebDriver());
 				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" alternate Phone Number value entered successful");
  			} catch (Exception e) {
  			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter alternate Phone Number value",e);
  			throw e;
  			}
             try {
    				new GenericMethods().fn_WebElement_Highlight("Web", txtFax);
  				sendKeys(txtFax, "Fax", fax, TIMEOUT, DriverManager.getWebDriver());
  				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" fax value entered successful");
   			} catch (Exception e) {
   			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter fax value",e);
   			throw e;
   			}           
             try {
 				new GenericMethods().fn_WebElement_Highlight("Web", txtEmail);
   				sendKeys(txtEmail, "email", email, TIMEOUT, DriverManager.getWebDriver());
   				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" email value entered successful");
    			} catch (Exception e) {
    			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter email value",e);
    			throw e;
    			}
             
             try {
  				new GenericMethods().fn_WebElement_Highlight("Web", txtAlternateEmail);
    				sendKeys(txtAlternateEmail, "email", email, TIMEOUT, DriverManager.getWebDriver());
    				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" email value entered successful");
     			} catch (Exception e) {
     			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter email value",e);
     			throw e;
     			}
             try {
   				new GenericMethods().fn_WebElement_Highlight("Web", txtWebsite);
 				sendKeys(txtWebsite, "website", website, TIMEOUT, DriverManager.getWebDriver());
 				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" website value entered successful");
  			} catch (Exception e) {
  			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter website value",e);
  			throw e;
  			}
             try {
    				new GenericMethods().fn_WebElement_Highlight("Web", memoRemarks);
  				sendKeys(memoRemarks, "remarks", remarks, TIMEOUT, DriverManager.getWebDriver());
  				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" remarks value entered successful");
   			} catch (Exception e) {
   			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter remarks value",e);
   			throw e;
   			}
             try {
 				new GenericMethods().fn_WebElement_Highlight("Web", txtFacebook);
   				sendKeys(txtFacebook, "Facebook", facebook, TIMEOUT, DriverManager.getWebDriver());
   				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" facebook value entered successful");
    			} catch (Exception e) {
    			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter facebook value",e);
    			throw e;
    			}
             
             try {
  				new GenericMethods().fn_WebElement_Highlight("Web", txtTwitter);
    				sendKeys(txtTwitter, "Twitter", twitter, TIMEOUT, DriverManager.getWebDriver());
    				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" twitter value entered successful");
     			} catch (Exception e) {
     			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter twitter value",e);
     			throw e;
     			}
             try {
   				new GenericMethods().fn_WebElement_Highlight("Web", txtLinkedln);
 				sendKeys(txtLinkedln, "Linkedln", linkedln, TIMEOUT, DriverManager.getWebDriver());
 				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" linkedln value entered successful");
  			} catch (Exception e) {
  			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter linkedln value",e);
  			throw e;
  			}
             try {	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", lookupCountry);
					clearCustom(addBtnForNotes, "Add Button", TIMEOUT, DriverManager.getWebDriver());
     			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupCountry,  country);
    				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"country value entered successful");
     			} catch (Exception e) {
     				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter country value",e);
     				throw e;
     			}
             
             try {
   	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", lookupState);
    			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupState,  state);
   				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"state value entered successful");
    			} catch (Exception e) {
    				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter state value",e);
    				throw e;
    			}
             try {
   	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", lookupCity);
   			  new GenericMethods().backOffice_SetDropdownBoxValue(lookupCity,  city);
  				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+"city value entered successful");
   			} catch (Exception e) {
   				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter city value",e);
   				throw e;
   			}
             try {	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", txtArea);
  				sendKeys(txtArea, "Area", area, TIMEOUT, DriverManager.getWebDriver());
  				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" area value entered successful");
   			} catch (Exception e) {
   			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter area value",e);
   			throw e;
   			}  
                       
             try {
   	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", txtZipCode);
   				sendKeys(txtZipCode, "Zip Code", zipCode, TIMEOUT, DriverManager.getWebDriver());
   				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" Zip Code value entered successful");
    			} catch (Exception e) {
    			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter Zip Code value",e);
    			throw e;
    			}  
             
             try {
   	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", txtStreetName);
    				sendKeys(txtStreetName, "Street Name", streetName, TIMEOUT, DriverManager.getWebDriver());
    				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" street Name value entered successful");
     			} catch (Exception e) {
     			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter street Name value",e);
     			throw e;
     			}
             
             try {	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", txtDoorNo);
 				sendKeys(txtDoorNo, "Door No", doorNo, TIMEOUT, DriverManager.getWebDriver());
 				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" door no value entered successful");
  			} catch (Exception e) {
  			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter door no value",e);
  			throw e;
  			}
             try {
   	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					new GenericMethods().fn_WebElement_Highlight("Web", memoAddress);
				sendKeys(memoAddress, "Address", address, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" address value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter address value",e);
			throw e;
			}
             try {
            	 

					new GenericMethods().fn_WebElement_Highlight("Web", txtRegistrationNo);
				sendKeys(txtRegistrationNo, "Registration Number", regNumber, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" registration number value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter registration number value",e);
			throw e;
			} 
             try {
					new GenericMethods().fn_WebElement_Highlight("Web", txtLicenseNo);
				sendKeys(txtLicenseNo, "License Number", licenseNumber, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" license number value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter license number value",e);
			throw e;
			} 
             try {
					new GenericMethods().fn_WebElement_Highlight("Web", txtTINNo);
				sendKeys(txtTINNo, "TIN Number", tin, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" TIN number value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter TIN number value",e);
			throw e;
			}  
             
             try {
					new GenericMethods().fn_WebElement_Highlight("Web", txtCSTNo);
				sendKeys(txtCSTNo, "CST Number", tin, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" CST number value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter CST number value",e);
			throw e;
			}   
             
             try {
					new GenericMethods().fn_WebElement_Highlight("Web", txtPANNo);
				sendKeys(txtPANNo, "PAN Number", tin, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" PAN number value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter PAN number value",e);
			throw e;
			}   
           
             try {
					new GenericMethods().fn_WebElement_Highlight("Web", txtVATNo);
				sendKeys(txtVATNo, "VAT Number", tin, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" VAT number value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter VAT number value",e);
			throw e;
			}  
             
             try {
					new GenericMethods().fn_WebElement_Highlight("Web", txtGSTNo);
				sendKeys(txtGSTNo, "GSTIN Number", tin, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" GSTIN number value entered successful");
			} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter GSTIN number value",e);
			throw e;
			}   
             
	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
 			scrollToElementByText(documentstxt, DriverManager.getWebDriver());
             documentSectionHeaderValidation();
				new GenericMethods().fn_WebElement_Highlight("Web", addBtnForDocuments);
	          clickOnSupplierDocumentsAddButton();
	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
	          DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
				new GenericMethods().fn_WebElement_Highlight("Web", documentsIdHeader);
	          documentIdFieldHeaderValidation();
				new GenericMethods().fn_WebElement_Highlight("Web", btnDocumentBrowse);
	          clickOnFileUploadBrowseButton();
	  		GenericMethods.fileUpload(filePath);					          
	          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
	          clickOnDocumentsSaveButton();
				DriverManager.getWebDriver().switchTo().parentFrame();
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				 notesSectionHeaderValidation();
		          clickOnSupplierNotesAddButton();
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          DriverManager.getWebDriver().switchTo().frame("childPopup_CIF-1");
		          subjectFieldHeaderValidation();
		          enterDataIntoSubjectField(subject);
		          enterDataIntoNoteField(note);
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          clickOnNotesSaveButton();
					DriverManager.getWebDriver().switchTo().parentFrame();
		          clickOnSupplierSaveButton();
		          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		          clickOnSupplierCloseButton();
				
				
			}
		

			//Created By Priyanka Z 13-03-2026
			public void editSupplierWithMandatoryDetails(String organizationName)
			{
	        try {
					clearCustom(txtOrganization, "txtOrganization", TIMEOUT, DriverManager.getWebDriver());
					sendKeys(txtOrganization, "Organiaztion Name", organizationName, TIMEOUT, DriverManager.getWebDriver());
					BaseTest.getLogger(BO_SupplierCreationPage.class).info(CLASS_NAME+"-"+" organization Namevalue entered successful");
			          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			          clickOnSupplierSaveButton();
			          threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			          clickOnSupplierCloseButton();
			          
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to enter organization Name",e);
					throw e;
				}		
			}
			

}
