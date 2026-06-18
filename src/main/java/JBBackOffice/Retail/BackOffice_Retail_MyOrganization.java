package JBBackOffice.Retail;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.InvalidElementStateException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.WebDriverUtility;

public class BackOffice_Retail_MyOrganization extends WebDriverUtility {

	// common WebElements for All selections
	@FindBy(xpath = "//input[@id='body_txt_Email_I']")
	WebElement txt_Email_Id;
	@FindBy(xpath = "//input[@id='body_cpMobile_txt_Phone_I']")
	WebElement txt_PhoneNumber;
	@FindBy(xpath = "//input[@id='body_txt_Fax_I']")
	WebElement txt_Fax;
	@FindBy(xpath = "//input[@id='body_lookup_CountryCode_callbackFields_txt_TextField_I']")
	WebElement ddl_Country;
	@FindBy(xpath = "//input[@id='body_txt_ZipCode_I']")
	WebElement txt_ZipCode;
	@FindBy(xpath = "//textarea[@id='body_txt_Address_I']")
	WebElement txt_Address;
	@FindBy(xpath = "//input[@id='body_txt_GSTNo_I']")
	WebElement txt_GSTNo;
	@FindBy(xpath = "//input[@id='body_txt_CSTNo_I']")
	WebElement txt_CSTNo;
	@FindBy(xpath = "//input[@id='body_txt_PAN_I']")
	WebElement txt_PANNo;
	@FindBy(xpath = "//input[@id='body_txt_TINNo_I']")
	WebElement txt_TINNo;
	@FindBy(xpath = "//input[@id='body_txt_ServiceTaxNo_I']")
	WebElement txt_ServiceTaxNo;
	@FindBy(xpath = "//input[@id='body_txt_VATNo_I']")
	WebElement txt_VATNo;
	@FindBy(xpath = "//span[@id='body_chk_IsCompositeGST_S_D']")
	WebElement chk_CompositeGST;

	// Upload Img Web Elements
	@FindBy(xpath = "//td[@id='body_UploadLogo_Browse0']")
	WebElement btn_Browse;
	@FindBy(xpath = "//img[@id='body_btnDeleteLogoImg']")
	WebElement btn_Delete;
	
	//@FindBy(xpath = "//img[@id='body_btnSaveImg']")
	@FindBy(css = "#body_btnSaveImg")
	WebElement btn_Save;
	@FindBy(xpath="//img[@id='body_btnCloseImg']")
	WebElement btn_CloseButton;
	@FindBy(xpath = "//img[@id='body_callbackLogo_imgLogo']")
	WebElement imglog;
	@FindBy(xpath = "//img[@id='body_appConfirm_btnConfirmImg']")
	WebElement imgdeleteYes;
	@FindBy(xpath = "//input[@id='body_txt_Organization_I']")
	WebElement txt_OrganizationName;

	// General Settings
	@FindBy(xpath = "//input[@id='body_lookup_Industry_callbackFields_txt_TextField_I']")
	WebElement ddl_IndustryType;
	@FindBy(xpath = "//input[@id='body_txt_NatureOfBusiness_I']")
	WebElement txt_NatureofBusiness;
	@FindBy(xpath = "//input[@id='body_txt_Website_I']")
	WebElement txt_Website;
	@FindBy(xpath = "//input[@id='body_txt_EstablishmentYear_I']")
	WebElement txt_EstablishmentYear;
	@FindBy(xpath = "//input[@id='body_txt_AnnualRevenue_I']")
	WebElement txt_Revenue;
	@FindBy(xpath = "//input[@id='body_txt_Employees_I']")
	WebElement txt_noOfEmployee;

	// Contact Details
	@FindBy(xpath = "//input[@id='body_txt_State_I']")
	WebElement ddl_State;
	@FindBy(xpath = "//input[@id='body_txt_City_I']")
	WebElement ddl_City;
	@FindBy(xpath = "//input[@id='body_txt_OtherEmail_I']")
	WebElement txt_AlternateEmail;
	@FindBy(xpath = "//input[@id='body_cpMobile_txt_OtherPhone_I']")
	WebElement txt_AlternatePhoneNumber;

	// Registration Details
	@FindBy(xpath = "//input[@id='body_txt_CIN_I']")
	WebElement txt_CINNo;
	@FindBy(xpath = "//input[@id='body_txt_LicenseNo_I']")
	WebElement txt_LicenseNo;
	@FindBy(xpath = "//input[@id='body_txt_RegistrationNo_I']")
	WebElement txt_RegistrationNo;
	@FindBy(xpath = "//input[@id='body_txt_TAN_I']")
	WebElement txt_TANNo;

	// branch details
	@FindBy(xpath="//div[@id='body_ParentGridBranch_ctl00_btnAdd_CD']")
	WebElement btn_Add;
	@FindBy(xpath = "//input[@id='body_txt_BranchCode_I']")
	WebElement txt_BranchCode;
	@FindBy(xpath = "//input[@id='body_txt_BranchName_I']")
	WebElement txt_BranchName;
	@FindBy(xpath = "//input[@id='body_lookup_BranchType_callbackFields_txt_TextField_I']")
	WebElement ddl_BranchType;
	@FindBy(xpath = "//td[@id='body_upld_Photo_UploadFile_Browse0']")
	WebElement btn_UploadBrowse;
	@FindBy(xpath = "//span[@id='body_photoCallback_lblFilePath']")
	WebElement txt_BranchImgName;
	@FindBy(xpath = "//input[@id='body_cpMobile_txt_OtherPhone_I']")
	WebElement txt_BranchOtherPhoneNUmber;
	@FindBy(xpath = "//input[@id='body_lookup_State_I']")
	WebElement ddl_BranchState;
	@FindBy(xpath = "//input[@id='body_lookup_City_I']")
	WebElement ddl_BranchCity;
	@FindBy(xpath = "//input[@id='body_txt_Area_I']")
	WebElement txt_AreaSqFit;
	@FindBy(xpath = "//input[@id='body_txt_FranchiseNo_I']")
	WebElement txt_FranchiseNo;

	// Side Navigation Bar
	@FindBy(xpath = "//p[@id='lblContactDetails']")
	WebElement div_Contact;
	@FindBy(xpath = "//div[@id='body_div_orgRegistrationDetails']")
	WebElement div_RegistrationDetails;
	@FindBy(xpath = "//div[@id='body_div_OrgBranch']")
	WebElement div_Branch;
	
	
	//TCS implementation
	@FindBy(xpath="//span[@id='body_chk_TCSApplicable_S_D']")
	WebElement TCS_Applicable;
	@FindBy(xpath="//input[@id='body_txt_TCSApplicableAmount_I']")
	WebElement TCS_ApplicableAmount;
	@FindBy(xpath="//input[@id='body_lookup_TCSRateWithoutIdentification_callbackFields_txt_TextField_I']")
	WebElement TCS_RatewithoutIdentification;
	@FindBy(xpath="//input[@id='body_lookup_TCSRateWithIdentification_callbackFields_txt_TextField_I']")
	WebElement TCS_RatewithIdentification;
	

	public BackOffice_Retail_MyOrganization() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public String fn_Upload_Log(String strLogPath) {
		String srcimg = imglog.getAttribute("src");
		if (strLogPath != null) {
			btn_Browse.click();
			GenericMethods.fn_Verifly_UploadFile(strLogPath);
		}
		return srcimg;

	}
	public void branch_Save_button() {
		WebElement btn_SaveIteam=DriverManager.getWebDriver().findElement(By.xpath("//div[@id='body_btnSave_CD']//span"));
		GenericMethods.fn_Scroll_Web_Page(btn_SaveIteam);
		btn_SaveIteam.click();
	}

	public void fn_Click_On_Save_Button() {
	    try {
	        WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(20));

	        // ✅ Wait until loading overlay disappears
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("masterLoadingPanel_LD")));

	        // ✅ Wait until Save button is clickable
	        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(btn_Save));

	        // ✅ Scroll into view (in case it's not visible)
	        GenericMethods.fn_Scroll_Web_Page(saveBtn);

	        // ✅ Click once
	        saveBtn.click();
	        BaseTest.getLogger(getClass()).info("✅ Save Button clicked successfully");
	        
		    GenericMethods.fnwait(2);
	    } catch (Exception e) {
	        BaseTest.getLogger(getClass()).error("❌ Save Button is not working: " + e.getMessage());
	        throw e; // rethrow so TestNG marks failure
	    }
	    

	}

	public void fn_Click_On_Close_Button() {
	    try {
	        WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(20));

	        // ✅ If popup overlay appears, wait for it to disappear
	        By popupOverlay = By.id("popupMessage_DXPWMB-1");
	        try {
	            wait.until(ExpectedConditions.invisibilityOfElementLocated(popupOverlay));
	        } catch (TimeoutException e) {
	            BaseTest.getLogger(getClass()).info("No popup overlay found, continuing...");
	        }

	        // ✅ Wait for close button to be clickable
	        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(btn_CloseButton));

	        // ✅ Scroll to the button if needed
	        GenericMethods.fn_Scroll_Web_Page(closeBtn);

	        closeBtn.click();
	        BaseTest.getLogger(getClass()).info("✅ Close Button clicked successfully");
	        
	        GenericMethods.fnwait(10);

	    } catch (Exception e) {
	        BaseTest.getLogger(getClass()).error("❌ Close Button is not working: " + e.getMessage());
	        throw e;
	    }
	    
	    GenericMethods.fnwait(5);
	}

	public void fn_Click_On_Add_Button() {
		GenericMethods.fn_ConditionalWaitForElement("Web", div_Branch, 10);
		div_Branch.click();
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		GenericMethods.fn_ConditionalWaitForElement("Web", btn_Add, 10);
		if(btn_Add.isDisplayed() && btn_Add.isEnabled()) {
			btn_Add.click();
			BaseTest.getLogger(getClass()).info("Add button is working fine");
		}else {
			BaseTest.getLogger(getClass()).info("Add button is not working ");
		}
		
	}

	public boolean fn_DeleteLog() {
		boolean Actual = false;
		if (btn_Delete.isDisplayed()) {
			btn_Delete.click();
			GenericMethods.fn_ConditionalWaitForElement("Web", imgdeleteYes, 5);
			imgdeleteYes.click();
			Actual = true;

		}
		return Actual;

	}

	public void fn_Check_Send_Keys(String strOrganizationName, String strIndustryType, String strNatureofBusiness,
			String strWebsite, String strEstablishmentYear, String strAnnualRevenue, String strNoOfEmployees) {

		if (strOrganizationName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_OrganizationName, 6);
			GenericMethods.fn_SetTextBoxValue(txt_OrganizationName, strOrganizationName);
			BaseTest.getLogger(getClass()).info("Organization is Enetered");
		}
		if (strIndustryType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_IndustryType, 6);
			GenericMethods.fn_SetDropdownBoxValue(ddl_IndustryType, strIndustryType);
			BaseTest.getLogger(getClass()).info("Industry Type is entered");
		} else {
			ddl_IndustryType.clear();
		}

		if (strNatureofBusiness != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_NatureofBusiness, 10);
			GenericMethods.fn_SetTextBoxValue(txt_NatureofBusiness, strNatureofBusiness);
			BaseTest.getLogger(getClass()).info("Natureof Business is entered");

		} else {
			txt_NatureofBusiness.clear();
		}
		if (strWebsite != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Website, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Website, strWebsite);
			BaseTest.getLogger(getClass()).info("Web Site is is entered");
		} else {
			txt_Website.clear();
		}

		if (strEstablishmentYear != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_EstablishmentYear, 10);
			GenericMethods.fn_SetTextBoxValue(txt_EstablishmentYear, strEstablishmentYear);
			BaseTest.getLogger(getClass()).info("Establishment Year is entered");
		} else {
			txt_EstablishmentYear.clear();
		}
		if (strAnnualRevenue != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Revenue, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Revenue, strAnnualRevenue);
			BaseTest.getLogger(getClass()).info("Annual Revenue is entered");
		} else {
			txt_Revenue.clear();
		}
		if (strNoOfEmployees != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_noOfEmployee, 10);
			GenericMethods.fn_SetTextBoxValue(txt_noOfEmployee, strNoOfEmployees);
			BaseTest.getLogger(getClass()).info("NoOf Employees is entered");
		} else {
			txt_noOfEmployee.clear();
		}
	}

	public boolean fn_Check_General_Details(String strOrganization, String strIndustryType, String strNatureofBusiness,
			String strWebsite, String strEstablishmentYear, String strAnnualRevenue, String NoofEmployees) {
		boolean Actual = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_OrganizationName, 10);
		if (txt_OrganizationName.getText().equals("")
				|| txt_OrganizationName.getText().contentEquals(strOrganization)) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_IndustryType, 10);
			if (ddl_IndustryType.getAttribute("value").equals("")
					|| ddl_IndustryType.getAttribute("value").equalsIgnoreCase(strIndustryType)) {
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_NatureofBusiness, 10);
				if (txt_NatureofBusiness.getAttribute("value").equals("")
						|| (txt_NatureofBusiness.getAttribute("value").equalsIgnoreCase(strNatureofBusiness))) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_Website, 10);
					if (txt_Website.getAttribute("value").equals("")
							|| txt_Website.getAttribute("value").equalsIgnoreCase(strWebsite)) {
						GenericMethods.fn_ConditionalWaitForElement("Web", txt_EstablishmentYear, 10);
						if (txt_EstablishmentYear.getAttribute("value").equals("")
								|| txt_EstablishmentYear.getAttribute("value").equalsIgnoreCase(strEstablishmentYear)) {

							GenericMethods.fn_ConditionalWaitForElement("Web", txt_noOfEmployee, 10);
							if (txt_noOfEmployee.getAttribute("value").equals("")
									|| txt_noOfEmployee.getAttribute("value").equalsIgnoreCase(NoofEmployees)) {
								Actual = true;
							} else {
								BaseTest.getLogger(getClass()).info("No of Employee is not same in saving or edit");
							}

						} else {
							BaseTest.getLogger(getClass()).info("Establishment Year is not same in save or edit");
						}
					} else {
						BaseTest.getLogger(getClass()).info("Web site is not same in save or edit");
					}
				} else {
					BaseTest.getLogger(getClass()).info("Nature of Business is not same in save or edit");
				}
			} else {

				BaseTest.getLogger(getClass()).info("Industry Type is not same in save or edit");
			}

		} else {
			BaseTest.getLogger(getClass()).info("OrganizationName is not same in save or edit");
		}

		return Actual;

	}

	public boolean fn_Check_Contact_Details_DuringSubscription(String strAddress, String strCountry, String strState,
			String strCity, String strZipCode, String strEmailId, String strPhoneNumber, String strAlternateEmail,
			String strAlternatePhoneNumber, String strFax) {
		boolean Actual = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", div_Contact, 10);
		if (div_Contact.isDisplayed() && div_Contact.isDisplayed()) {
			div_Contact.click();
			DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Address, 10);
			if (txt_Address.getText().equals("") || txt_Address.getText().equals(strAddress)) {
				GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Country, 10);
				if (ddl_Country.getAttribute("value").equals("")
						|| (ddl_Country.getAttribute("value").contains(strCountry))) {
					GenericMethods.fn_ConditionalWaitForElement("Web", ddl_State, 10);
					if (ddl_State.getAttribute("value").equals("")
							|| ddl_State.getAttribute("value").contains(strState)) {
						GenericMethods.fn_ConditionalWaitForElement("Web", ddl_City, 10);
						if (ddl_City.getAttribute("value").equals("")
								|| ddl_City.getAttribute("value").contains(strCity)) {
							GenericMethods.fn_ConditionalWaitForElement("Web", txt_ZipCode, 10);
							if ((txt_ZipCode.getAttribute("value").equals("")
									|| txt_ZipCode.getAttribute("value").contains(strZipCode))) {
								GenericMethods.fn_ConditionalWaitForElement("Web", txt_Email_Id, 10);
								if (txt_Email_Id.getAttribute("value").equals("")
										|| txt_Email_Id.getAttribute("value").contains(strEmailId)) {
									GenericMethods.fn_ConditionalWaitForElement("Web", txt_AlternateEmail, 10);
									if ((txt_AlternateEmail.getAttribute("value").equals("")
											|| txt_AlternateEmail.getAttribute("value").contains(strAlternateEmail))) {
										GenericMethods.fn_ConditionalWaitForElement("Web", txt_PhoneNumber, 10);
										if (txt_PhoneNumber.getAttribute("value").equals("")
												|| txt_PhoneNumber.getAttribute("value").contains(strPhoneNumber)) {
											GenericMethods.fn_ConditionalWaitForElement("Web", txt_AlternatePhoneNumber,
													10);
											if (txt_AlternatePhoneNumber.getAttribute("value").equals("")
													|| (txt_AlternatePhoneNumber.getAttribute("value")
															.contains(strAlternatePhoneNumber))) {
												GenericMethods.fn_ConditionalWaitForElement("Web", txt_Fax, 10);
												if (txt_Fax.getAttribute("value").equals("")
														|| (txt_Fax.getAttribute("value").contains(strFax))) {
													Actual = true;
												} else {
													BaseTest.getLogger(getClass()).info("Fax number is not same in during subscription");
												}
											} else {
												BaseTest.getLogger(getClass()).info("Alternate PhoneNumber is not same in during subscription");
											}
										} else {
											BaseTest.getLogger(getClass()).info("PhoneNumber is not same in during subscription");
										}
									} else {
										BaseTest.getLogger(getClass()).info("Alternate mail is not same in during subscription");
									}
								} else {
									BaseTest.getLogger(getClass()).info(" mail is not same in during subscription");
								}
							} else {
								BaseTest.getLogger(getClass()).info("Zip Code is not same in during subscription");
							}
						} else {

							BaseTest.getLogger(getClass()).info("City Code is not same in during subscription");
						}
					} else {
						System.out.println(ddl_State.getAttribute("value"));
						System.out.println(strState);
						BaseTest.getLogger(getClass()).info("sate Code is not same in during subscription");
					}
				} else {
					System.out.println(ddl_Country.getAttribute("value"));
					System.out.println(strCountry);
					BaseTest.getLogger(getClass()).info("Country is not same in during subscription");
				}
			} else {
				BaseTest.getLogger(getClass()).info("Address is not same in during subscription");
			}
		} else {
			BaseTest.getLogger(getClass()).info("Contact div is not clicked!! try gain");
		}
		return Actual;

	}

	public void fn_Send_Values_Org_ContactDetails(String strAddress, String strCountry, String strState, String strCity,
			String strZipCode, String strEmail, String strAlternateEmail, String strPhone, String strAlternatePhone,
			String strFax) {
		GenericMethods.fn_ConditionalWaitForElement("Web", div_Contact, 10);
		div_Contact.click();
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		if (strAddress != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Address, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Address, strAddress);
			BaseTest.getLogger(getClass()).info("Address is entered or modified");
		}
		if (strCountry != null) {
		    GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Country, 20);

		    try {
		        // Try normal clear
		        ddl_Country.clear();
		    } catch (InvalidElementStateException e) {
		        // Fallback: CTRL + A + DELETE
		        ddl_Country.sendKeys(Keys.CONTROL + "a");
		        ddl_Country.sendKeys(Keys.DELETE);
		    }

		    // Enter the new value
		    ddl_Country.sendKeys(strCountry);

		    // Keep your wait (though better to replace with explicit wait later)
		    GenericMethods.fnwait(4);
		

			// ddl_Country.sendKeys(Keys.BACK_SPACE);

			List<WebElement> ddlList = DriverManager.getWebDriver()
					.findElements(By.xpath("//ul[@id='ui-id-1']//li//p[@class='lookupHeader']"));
			for (int i = 0; i < ddlList.size(); i++) {
				if (ddlList.get(i).getText().equalsIgnoreCase(strCountry)) {
					ddlList.get(i).click();
				}

			}
			BaseTest.getLogger(getClass()).info("Country is entered or modified");
		}
		if (strState != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_State, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_State, strState);
			BaseTest.getLogger(getClass()).info("State is entered or modified");

		}
		if (strCity != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_City, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_City, strCity);
			BaseTest.getLogger(getClass()).info("State is entered or modified");
		}
		if (strZipCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ZipCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ZipCode, strZipCode);
			BaseTest.getLogger(getClass()).info("Zip code is entered or modified");

		}
		if (strEmail != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Email_Id, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Email_Id, strEmail);
			BaseTest.getLogger(getClass()).info("Email id is entered or modified");
		}
		if (strAlternateEmail != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_AlternateEmail, 10);
			GenericMethods.fn_SetTextBoxValue(txt_AlternateEmail, strAlternateEmail);
			BaseTest.getLogger(getClass()).info("Alternate Email is entered or modified");
		} else {
			txt_AlternateEmail.clear();
			BaseTest.getLogger(getClass()).info("Alternate Email is cleared");
		}
		if (strPhone != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PhoneNumber, 10);
			GenericMethods.fn_SetTextBoxValue(txt_PhoneNumber, strPhone);
			BaseTest.getLogger(getClass()).info("Phone is entered or modified");
		}
		if (strAlternatePhone != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_AlternatePhoneNumber, 10);
			GenericMethods.fn_SetTextBoxValue(txt_AlternatePhoneNumber, strAlternatePhone);
			BaseTest.getLogger(getClass()).info("Alternate Phone number is enetered or modified ");
		} else {
			txt_AlternatePhoneNumber.clear();
			BaseTest.getLogger(getClass()).info("Alternate phone number is cleared");
		}
		if (strFax != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Fax, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Fax, strFax);
			BaseTest.getLogger(getClass()).info("Tax is enetered or modified");
		} else {
			txt_Fax.clear();
			BaseTest.getLogger(getClass()).info("Tax is cleared");
		}
	}

	public void fn_Send_values_Registration_Details(String strPANNo, String strGSTINo, String strTINo, String strVATNo,
			String strCompositeGST, String strCINNo, String strCSTNo, String strLicenseNo, String strRegistrationNo,
			String strServiceTaxNo, String strTANo) {
		GenericMethods.fn_ConditionalWaitForElement("Web", div_RegistrationDetails, 10);
		div_RegistrationDetails.click();
		System.out.println("div is clicked!!");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		System.out.println("Frame is swiched to....");
		if (strPANNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PANNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_PANNo, strPANNo);
			BaseTest.getLogger(getClass()).info("PAN number is entered");
		} else {
			txt_PANNo.clear();
			BaseTest.getLogger(getClass()).info("PAN number is clear");
		}
		if (strGSTINo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_GSTNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_GSTNo, strGSTINo);
			BaseTest.getLogger(getClass()).info("GST number is entered");
		} else {
			txt_GSTNo.clear();
			BaseTest.getLogger(getClass()).info("GST number is clear");
		}
		if (strTINo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TINNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_TINNo, strTINo);
			BaseTest.getLogger(getClass()).info("TIN number is entered");
		} else {
			txt_TINNo.clear();
			BaseTest.getLogger(getClass()).info("TIN number is clear");
		}
		if (strVATNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_VATNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_VATNo, strVATNo);
			BaseTest.getLogger(getClass()).info("VAT number is entered");
		} else {
			txt_VATNo.clear();
			BaseTest.getLogger(getClass()).info("VAT number is clear");
		}
		if (strCompositeGST != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_CompositeGST, 10);
			GenericMethods.fn_Check_CheckBox(chk_CompositeGST, strCompositeGST);
			BaseTest.getLogger(getClass()).info("Composite GST is checked");
		} else {
			// chk_CompositeGST.clear();
			// BaseTest.getLogger(getClass()).info("Composite GST is clear");
		}
		if (strCINNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_CINNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_CINNo, strCINNo);
			BaseTest.getLogger(getClass()).info("CIN number is entered");

		} else {
			txt_CINNo.clear();
			BaseTest.getLogger(getClass()).info("CIN number is clear");
		}
		if (strGSTINo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_GSTNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_GSTNo, strGSTINo);
			BaseTest.getLogger(getClass()).info("GST number is entered");
		} else {
			txt_GSTNo.clear();
			BaseTest.getLogger(getClass()).info("GST number is clear");
		}
		if (strCSTNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_CSTNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_CSTNo, strCSTNo);
			BaseTest.getLogger(getClass()).info("CST number is entered");

		} else {
			txt_CSTNo.clear();
			BaseTest.getLogger(getClass()).info("CST number is clear");
		}
		if (strLicenseNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_LicenseNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_LicenseNo, strLicenseNo);
			BaseTest.getLogger(getClass()).info("License number is entered");

		} else {
			txt_LicenseNo.clear();
			BaseTest.getLogger(getClass()).info("License number is clear");
		}
		if (strRegistrationNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_RegistrationNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_RegistrationNo, strRegistrationNo);
			BaseTest.getLogger(getClass()).info("Registration number is entered");

		} else {
			txt_RegistrationNo.clear();
			BaseTest.getLogger(getClass()).info("Registration number is clear");
		}
		if (strServiceTaxNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ServiceTaxNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ServiceTaxNo, strServiceTaxNo);
			BaseTest.getLogger(getClass()).info("Service Tax Number is entered");

		} else {
			txt_ServiceTaxNo.clear();
			BaseTest.getLogger(getClass()).info("Service Tax Number is clear");
		}
		if (strTANo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TANNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_TANNo, strTANo);
			BaseTest.getLogger(getClass()).info("TAN number is entered");
		} else {
			txt_TANNo.clear();
			BaseTest.getLogger(getClass()).info("TAN number is clear");
		}

	}

	public boolean fn_Check_Registration_Details(String strPANNo, String strGSTINo, String strTINo, String strVATNo,
			String strCompositeGST, String strCINNo, String strCSTNo, String strLicenseNo, String strRegistrationNo,
			String strServiceTaxNo, String strTANo) {
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", div_Contact, 10);
		if (div_RegistrationDetails.isDisplayed() && div_RegistrationDetails.isDisplayed()) {
			div_RegistrationDetails.click();
		}
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_PANNo, 10);
		if (txt_PANNo.getAttribute("value").equals("") || txt_PANNo.getAttribute("value").equals(strPANNo)) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_GSTNo, 10);
			if (txt_GSTNo.getAttribute("value").equals("") || txt_GSTNo.getAttribute("value").contains(strGSTINo)) {
				GenericMethods.fn_ConditionalWaitForElement("Web", txt_GSTNo, 10);
				if (txt_TINNo.getAttribute("value").equals("") || txt_TINNo.getAttribute("value").contains(strTINo)) {
					GenericMethods.fn_ConditionalWaitForElement("Web", txt_VATNo, 10);
					if (txt_VATNo.getAttribute("value").equals("")
							|| txt_VATNo.getAttribute("value").contains(strVATNo)) {
						GenericMethods.fn_ConditionalWaitForElement("Web", txt_CINNo, 10);
						if (txt_CINNo.getAttribute("value").equals("")
								|| txt_CINNo.getAttribute("value").contains(strCINNo)) {
							GenericMethods.fn_ConditionalWaitForElement("Web", txt_CSTNo, 10);
							if (txt_CSTNo.getAttribute("value").equals("")
									|| txt_CSTNo.getAttribute("value").contains(strCSTNo)) {
								GenericMethods.fn_ConditionalWaitForElement("Web", txt_LicenseNo, 10);
								if (txt_LicenseNo.getAttribute("value").equals("")
										|| txt_LicenseNo.getAttribute("value").contains(strLicenseNo)) {
									GenericMethods.fn_ConditionalWaitForElement("Web", txt_RegistrationNo, 10);
									if (txt_RegistrationNo.getAttribute("value").equals("")
											|| txt_RegistrationNo.getAttribute("value").contains(strRegistrationNo)) {
										GenericMethods.fn_ConditionalWaitForElement("Web", txt_ServiceTaxNo, 10);
										if (txt_ServiceTaxNo.getAttribute("value").equals("")
												|| txt_ServiceTaxNo.getAttribute("value").contains(strServiceTaxNo)) {
											GenericMethods.fn_ConditionalWaitForElement("Web", txt_TANNo, 10);
											if (txt_TANNo.getAttribute("value").equals("")
													|| txt_TANNo.getAttribute("value").contains(strTANo)) {
												ActualResult = true;
											} else {
												BaseTest.getLogger(getClass()).info(txt_TANNo.getAttribute("value"));
												BaseTest.getLogger(getClass()).info(strTANo);
												BaseTest.getLogger(getClass()).info("TAN  number is not matched");
											}
										} else {
											BaseTest.getLogger(getClass()).info("Service tax number is not matched");
										}

									} else {
										BaseTest.getLogger(getClass()).info("Registration number is not matched");
									}

								} else {
									BaseTest.getLogger(getClass()).info("License number is not matched");
								}

							} else {
								BaseTest.getLogger(getClass()).info("CST number is not matched");
							}
						} else {
							BaseTest.getLogger(getClass()).info("CIN number is not matched");
						}

					} else {
						BaseTest.getLogger(getClass()).info("VAT number is not matched");
					}

				} else {
					BaseTest.getLogger(getClass()).info("TIN number is not matched");
				}

			} else {
				BaseTest.getLogger(getClass()).info("GST number is not matched");
			}

		} else {
			BaseTest.getLogger(getClass()).info("pan number is not matched");
		}

		return ActualResult;
	}

	public boolean fn_Check_Branch_Name_During(String strBranchName) {
		boolean actual = false;
		div_Branch.click();
		BaseTest.getLogger(getClass()).info("Clicked in branch selection...");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		GenericMethods.fnwait(10);
		List<WebElement> tableRow = DriverManager.getWebDriver()
				.findElements(By.xpath("//table[@id='body_ParentGridBranch_appGrid_DXMainTable']//tbody//tr//td[1]"));
		for (int i = 1; i < tableRow.size(); i++) {
			if (tableRow.get(i).getText().trim().equals(strBranchName)) {
				BaseTest.getLogger(getClass()).info(tableRow.get(i).getText().trim());
				BaseTest.getLogger(getClass()).info("--------------branch name is found----------------");
				actual = true;
				if (actual == true)
					break;
			} else {
				actual = false;
				BaseTest.getLogger(getClass()).info("--------------branch name is not found----------------");
			}

		}
		return actual;

	}

	public boolean fn_Edit_Branch_Name(String strBranchName) {
	    boolean actual = false;

	    div_Branch.click();
	    DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");

	    // Collect all cells from the first column
	    List<WebElement> branchCells = DriverManager.getWebDriver().findElements(
	        By.xpath("//table[@id='body_ParentGridBranch_appGrid_DXMainTable']//tbody//tr//td[1]")
	    );

	    BaseTest.getLogger(getClass()).info("Total branches found: " + branchCells.size());

	    for (WebElement cell : branchCells) {
	        String cellText = cell.getText().trim();
	        BaseTest.getLogger(getClass()).info("Checking branch: " + cellText);

	        if (cellText.equalsIgnoreCase(strBranchName.trim())) {
	            ((JavascriptExecutor) DriverManager.getWebDriver()).executeScript(
	                "arguments[0].scrollIntoView(true);", cell
	            );

	            Actions act = new Actions(DriverManager.getWebDriver());
	            act.doubleClick(cell).perform();

	            BaseTest.getLogger(getClass()).info("✅ Branch name found and double-clicked: " + cellText);
	            actual = true;
	            break;
	        }
	    }

	    if (!actual) {
	        BaseTest.getLogger(getClass()).info("❌ Branch name NOT found: " + strBranchName);
	    }

	    return actual;
	}
	
	public boolean fn_Check_Branch_Name_Exist_OR_Not(String strBranchName) {
	    boolean isFound = false;
	    int retryCount = 0;

	    while (retryCount < 2) { // limit retries to prevent infinite recursion
	        try {
	            WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(15));

	            // Wait until table rows load
	            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
	                By.xpath("//table[@id='body_ParentGridBranch_appGrid_DXMainTable']//tbody//tr//td[1]")
	            ));

	            List<WebElement> tableRows = DriverManager.getWebDriver().findElements(
	                By.xpath("//table[@id='body_ParentGridBranch_appGrid_DXMainTable']//tbody//tr//td[1]")
	            );

	            for (WebElement row : tableRows) {
	                try {
	                    String branchName = row.getText().trim();
	                    if (branchName.equalsIgnoreCase(strBranchName)) {
	                        wait.until(ExpectedConditions.elementToBeClickable(row));
	                        new Actions(DriverManager.getWebDriver()).doubleClick(row).perform();

	                        BaseTest.getLogger(getClass()).info("✅ Branch name found: " + branchName);
	                        return true;
	                    }
	                } catch (StaleElementReferenceException se) {
	                    BaseTest.getLogger(getClass()).warn("⚠ Row became stale, skipping it...");
	                }
	            }

	            BaseTest.getLogger(getClass()).info("❌ Branch name NOT found: " + strBranchName);
	            return false;

	        } catch (StaleElementReferenceException e) {
	            retryCount++;
	            BaseTest.getLogger(getClass()).warn("⚠ Stale element exception — retry #" + retryCount);
	        } catch (Exception e) {
	            BaseTest.getLogger(getClass()).error("❌ Error in checking branch", e);
	            return false;
	        }
	    }

	    BaseTest.getLogger(getClass()).error("❌ Failed after multiple retries due to stale elements.");
	    return false;
	}



	public boolean fn_Check_Default_Branch_Name() {
		boolean strResult = false;
		String strBranchCode = txt_BranchCode.getAttribute("value");
		if (strBranchCode != null || strBranchCode != "") {
			strResult = true;
			BaseTest.getLogger(getClass()).info(strBranchCode);
		}

		return strResult;

	}

	public boolean fn_Try_To_Modifly_BranchCode() {
		boolean strBranchCode = txt_BranchCode.isEnabled();
		return strBranchCode;
	}

	public boolean fn_Check_Branch_Details_During_Subscription(String strBranchName, String strBranchCode,
			String strBranchType, String strBranchImg, String strBranchPhoneNo, String strBranchEmailId,
			String strBranchFax, String strBranchCountry, String strBranchState, String strBranchCity,
			String strBranchZipCode, String strBranchAddress, String strBranchAreaSqFit, String strBranchGSTNo,
			String strBranchCSTNo, String strBranchPANNo, String strBranchFranchiseNo, String strBranchTINNo,
			String strBranchServiceTaxNo, String strBranchVATNo) {
		boolean ActualResult = false;
		GenericMethods.fn_ConditionalWaitForElement("Web", txt_BranchName, 10);
		if (txt_BranchName.getAttribute("value").equals("")
				|| txt_BranchName.getAttribute("value").equals(strBranchName)) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BranchCode, 10);
			if (txt_BranchCode.getAttribute("value").equals("")
					|| txt_BranchCode.getAttribute("value").equals(strBranchCode)) {
				GenericMethods.fn_ConditionalWaitForElement("Web", ddl_BranchType, 10);
				if (ddl_BranchType.getAttribute("value").equals("")
						|| ddl_BranchType.getAttribute("value").equals(strBranchType)) {
					// GenericMethods.fn_ConditionalWaitForElement("Web", txt_BranchImgName, 10);
					/*
					 * if (txt_BranchImgName.getAttribute("value").equals("") ||
					 * txt_BranchImgName.getAttribute("value").equals(strBranchImg)) {
					 */ GenericMethods.fn_ConditionalWaitForElement("Web", txt_PhoneNumber, 10);
					if (txt_PhoneNumber.getAttribute("value").equals("")
							|| txt_PhoneNumber.getAttribute("value").equals(strBranchPhoneNo)) {
						GenericMethods.fn_ConditionalWaitForElement("Web", txt_Email_Id, 10);
						if (txt_Email_Id.getAttribute("value").equals("")
								|| txt_Email_Id.getAttribute("value").equals(strBranchEmailId)) {
							GenericMethods.fn_ConditionalWaitForElement("Web", txt_Fax, 10);
							if (txt_Fax.getAttribute("value").equals("")
									|| txt_Fax.getAttribute("value").equals(strBranchFax)) {
								GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Country, 10);
								if (ddl_Country.getAttribute("value").equals("")
										|| ddl_Country.getAttribute("value").equals(strBranchCountry)) {
									GenericMethods.fn_ConditionalWaitForElement("Web", ddl_BranchState, 10);
									if (ddl_BranchState.getAttribute("value").equals("")
											|| ddl_BranchState.getAttribute("value").equals(strBranchState)) {
										GenericMethods.fn_ConditionalWaitForElement("Web", ddl_BranchCity, 10);
										if (ddl_BranchCity.getAttribute("value").equals("")
												|| ddl_BranchCity.getAttribute("value").equals(strBranchCity)) {
											GenericMethods.fn_ConditionalWaitForElement("Web", txt_ZipCode, 10);
											if (txt_ZipCode.getAttribute("value").equals("")
													|| txt_ZipCode.getAttribute("value").equals(strBranchZipCode)) {
												GenericMethods.fn_ConditionalWaitForElement("Web", txt_Address, 10);
												if (txt_Address.getAttribute("value").equals("")
														|| txt_Address.getAttribute("value").equals(strBranchAddress)) {
													GenericMethods.fn_ConditionalWaitForElement("Web", txt_AreaSqFit,
															10);
													if (txt_AreaSqFit.getAttribute("value").equals("") || txt_AreaSqFit
															.getAttribute("value").equals(strBranchAreaSqFit)) {
														GenericMethods.fn_ConditionalWaitForElement("Web", txt_GSTNo,
																10);
														if (txt_GSTNo.getAttribute("value").equals("") || txt_GSTNo
																.getAttribute("value").equals(strBranchGSTNo)) {
															GenericMethods.fn_ConditionalWaitForElement("Web",
																	txt_CSTNo, 10);
															if (txt_CSTNo.getAttribute("value").equals("") || txt_CSTNo
																	.getAttribute("value").equals(strBranchCSTNo)) {
																GenericMethods.fn_ConditionalWaitForElement("Web",
																		txt_PANNo, 10);
																if (txt_PANNo.getAttribute("value").equals("")
																		|| txt_PANNo.getAttribute("value")
																				.equals(strBranchPANNo)) {
																	GenericMethods.fn_ConditionalWaitForElement("Web",
																			txt_FranchiseNo, 10);
																	if (txt_FranchiseNo.getAttribute("value").equals("")
																			|| txt_FranchiseNo.getAttribute("value")
																					.equals(strBranchFranchiseNo)) {
																		GenericMethods.fn_ConditionalWaitForElement(
																				"Web", txt_TINNo, 10);
																		if (txt_TINNo.getAttribute("value").equals("")
																				|| txt_TINNo.getAttribute("value")
																						.equals(strBranchTINNo)) {
																			GenericMethods.fn_ConditionalWaitForElement(
																					"Web", txt_ServiceTaxNo, 10);
																			if (txt_ServiceTaxNo.getAttribute("value")
																					.equals("")
																					|| txt_ServiceTaxNo
																							.getAttribute("value")
																							.equals(strBranchServiceTaxNo)) {
																				GenericMethods
																						.fn_ConditionalWaitForElement(
																								"Web", txt_VATNo, 10);
																				if (txt_VATNo.getAttribute("value")
																						.equals("")
																						|| txt_VATNo
																								.getAttribute("value")
																								.equals(strBranchVATNo)) {
																					ActualResult = true;
																				} else {
																					BaseTest.getLogger(getClass()).info(
																							"VAT Number is not matched");
																				}
																			} else {
																				BaseTest.getLogger(getClass()).info(
																						"ServiceTax Number is not matched");
																			}
																		} else {
																			BaseTest.getLogger(getClass()).info("TIN Number is not matched");
																		}

																	} else {
																		BaseTest.getLogger(getClass()).info("Franchise Number is not matched");
																	}
																} else {
																	BaseTest.getLogger(getClass()).info("PAN Number is not matched");
																}

															} else {
																BaseTest.getLogger(getClass()).info("CST Number is not matched");
															}

														} else {
															BaseTest.getLogger(getClass()).info("GST Number is not matched");
														}
													} else {
														BaseTest.getLogger(getClass()).info("Area is not matched");
													}

												} else {
													BaseTest.getLogger(getClass()).info("Address is not matched");
												}

											} else {
												BaseTest.getLogger(getClass()).info("Zip Code is not matched");
											}
										} else {
											BaseTest.getLogger(getClass()).info("City is not matched");
										}

									} else {
										BaseTest.getLogger(getClass()).info("Sate is not matched");
									}
								} else {
									BaseTest.getLogger(getClass()).info("Country is not matched");
								}

							} else {
								BaseTest.getLogger(getClass()).info("Branch fax is not matched");
							}
						} else {
							BaseTest.getLogger(getClass()).info("Branch Mail is not matched");
						}
					} else {
						BaseTest.getLogger(getClass()).info("Branch Phone number is not matched");
					}

					/*
					 * } else { BaseTest.getLogger(getClass()).info("Branch img name is not matched"); }
					 */
				} else {
					BaseTest.getLogger(getClass()).info("Branch Type is not matched");
				}
			} else {
				BaseTest.getLogger(getClass()).info("Branch code is not matched");
			}
		} else {
			BaseTest.getLogger(getClass()).info("Branch Name is not matched");
		}

		return ActualResult;

	}

	public void fn_Send_Branch_Details(String strBranchName, String strBranchCode, String strBranchType,
			String strBranchImg, String strBranchPhoneNo, String strSecondPhoneNo, String strBranchEmailId,
			String strBranchFax, String strBranchCountry, String strBranchState, String strBranchCity,
			String strBranchZipCode, String strBranchAddress, String strBranchAreaSqFit, String strBranchGSTNo,
			String strBranchCSTNo, String strBranchPANNo, String strBranchFranchiseNo, String strBranchTINNo,
			String strBranchServiceTaxNo, String strBranchVATNo, String strCompositeGST) {
		if (strBranchName != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BranchName, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BranchName, strBranchName);
			BaseTest.getLogger(getClass()).info("Branch Name is entered or Modified");
		}
		if (strBranchCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BranchCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BranchCode, strBranchCode);
			BaseTest.getLogger(getClass()).info("Branch Code is entered or Modified");
		}
		if (strBranchType != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_BranchType, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_BranchType, strBranchType);
			BaseTest.getLogger(getClass()).info("Branch type is entered or Modified");
		} else {
			ddl_BranchType.clear();
			BaseTest.getLogger(getClass()).info("Branch type is clear");
		}
		if (strBranchImg != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", btn_UploadBrowse, 10);
			btn_UploadBrowse.click();
			GenericMethods.fn_Verifly_UploadFile(strBranchImg);
			BaseTest.getLogger(getClass()).info("Branch Log is uploaded or Modified");
		}
		if (strBranchPhoneNo != null) {

			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PhoneNumber, 10);
			GenericMethods.fn_SetTextBoxValue(txt_PhoneNumber, strBranchPhoneNo);
			BaseTest.getLogger(getClass()).info("Branch Phone is entered or Modified");
		} else {

			txt_PhoneNumber.clear();
			BaseTest.getLogger(getClass()).info("Branch phone is clear");
		}
		if (strSecondPhoneNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_BranchOtherPhoneNUmber, 10);
			GenericMethods.fn_SetTextBoxValue(txt_BranchOtherPhoneNUmber, strSecondPhoneNo);
			BaseTest.getLogger(getClass()).info("Branch second phone is entered or Modified");
		} else {
			txt_BranchOtherPhoneNUmber.clear();
			BaseTest.getLogger(getClass()).info("Branch other phone is clear");
		}
		if (strBranchEmailId != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Email_Id, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Email_Id, strBranchEmailId);
			BaseTest.getLogger(getClass()).info("Branch email is entered or Modified");
		} else {
			txt_Email_Id.clear();
			BaseTest.getLogger(getClass()).info("Branch email is clear");
		}
		if (strBranchFax != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Fax, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Fax, strBranchFax);
			BaseTest.getLogger(getClass()).info("Branch fax is entered or Modified");
		} else {
			BaseTest.getLogger(getClass()).info("Branch fax is clear");
			txt_Fax.clear();
		}
		if (strBranchCountry != null) {
		    GenericMethods.fn_ConditionalWaitForElement("Web", ddl_Country, 10);

		    try {
		        // Instead of clear(), select all + delete
		        ddl_Country.sendKeys(Keys.CONTROL + "a");
		        ddl_Country.sendKeys(Keys.DELETE);
		    } catch (Exception e) {
		        // Fallback to JS clear if above fails
		        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getWebDriver();
		        js.executeScript("arguments[0].value = '';", ddl_Country);
		    }

		    ddl_Country.sendKeys(strBranchCountry);
		    GenericMethods.fnwait(2);

		    List<WebElement> ddlList = DriverManager.getWebDriver().findElements(
		        By.xpath("//p[@class='lookupHeader']")
		    );

		    boolean countrySelected = false;
		    for (WebElement option : ddlList) {
		        if (option.getText().trim().equalsIgnoreCase(strBranchCountry.trim())) {
		            option.click();
		            BaseTest.getLogger(getClass()).info("✅ Country selected: " + option.getText());
		            countrySelected = true;
		            break;
		        }
		    }

		    if (!countrySelected) {
		        BaseTest.getLogger(getClass()).info("⚠ Country not found in dropdown: " + strBranchCountry);
		    }
		}

		if (strBranchState != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_BranchState, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_BranchState, strBranchState);
			BaseTest.getLogger(getClass()).info("Branch state is entered or Modified");
		}
		if (strBranchCity != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", ddl_BranchCity, 10);
			GenericMethods.fn_SetDropdownBoxValue(ddl_BranchCity, strBranchCity);
			BaseTest.getLogger(getClass()).info("Branch city is entered or Modified");
		}
		if (strBranchZipCode != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ZipCode, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ZipCode, strBranchZipCode);
			BaseTest.getLogger(getClass()).info("Branch Zip is entered or Modified");
		} else {

			txt_ZipCode.clear();
			BaseTest.getLogger(getClass()).info("Branch zip code is clear");
		}
		if (strBranchAddress != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_Address, 10);
			GenericMethods.fn_SetTextBoxValue(txt_Address, strBranchAddress);
			BaseTest.getLogger(getClass()).info("Branch Address is entered or Modified");
		} else {

			txt_Address.clear();
			BaseTest.getLogger(getClass()).info("Branch Address is clear");
		}
		if (strBranchAreaSqFit != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_AreaSqFit, 10);
			GenericMethods.fn_SetTextBoxValue(txt_AreaSqFit, strBranchAreaSqFit);
			BaseTest.getLogger(getClass()).info("Branch Area is entered or Modified");
		} else {

			txt_AreaSqFit.clear();
			BaseTest.getLogger(getClass()).info("Area sqfit  is clear");
		}
		if (strBranchGSTNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_GSTNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_GSTNo, strBranchGSTNo);
			BaseTest.getLogger(getClass()).info("Branch Gst is entered or Modified");
		} else {

			txt_GSTNo.clear();
			BaseTest.getLogger(getClass()).info("Branch Gst  is clear");
		}
		if (strBranchCSTNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_CSTNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_CSTNo, strBranchCSTNo);
			BaseTest.getLogger(getClass()).info("Branch cst number is entered or Modified");
		} else {

			txt_CSTNo.clear();
			BaseTest.getLogger(getClass()).info("Branch CST No  is clear");
		}
		if (strBranchPANNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_PANNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_PANNo, strBranchPANNo);
			BaseTest.getLogger(getClass()).info("Branch PAN number is entered or Modified");
		} else {

			txt_PANNo.clear();
			BaseTest.getLogger(getClass()).info("Branch PAN number  is clear");
		}
		if (strBranchFranchiseNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_FranchiseNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_FranchiseNo, strBranchFranchiseNo);
			BaseTest.getLogger(getClass()).info("Branch franchiseNo is entered or Modified");
		} else {

			txt_FranchiseNo.clear();
			BaseTest.getLogger(getClass()).info("Branch franchiseNo  is clear");
		}
		if (strBranchTINNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_TINNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_TINNo, strBranchTINNo);
			BaseTest.getLogger(getClass()).info("Branch TIN number is entered or Modified");
		} else {

			txt_TINNo.clear();
			BaseTest.getLogger(getClass()).info("Branch TIN  is clear");
		}
		if (strBranchServiceTaxNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_ServiceTaxNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_ServiceTaxNo, strBranchServiceTaxNo);
			BaseTest.getLogger(getClass()).info("Branch ServiceTax number is entered or Modified");
		} else {

			txt_ServiceTaxNo.clear();
			BaseTest.getLogger(getClass()).info("Branch ServiceTax  is clear");
		}
		if (strBranchVATNo != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", txt_VATNo, 10);
			GenericMethods.fn_SetTextBoxValue(txt_VATNo, strBranchVATNo);
			BaseTest.getLogger(getClass()).info("Branch VAT number is entered or Modified");
		} else {

			txt_VATNo.clear();
			BaseTest.getLogger(getClass()).info("Branch VAT  is clear");
		}
		if (strCompositeGST != null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", chk_CompositeGST, 10);
			GenericMethods.fn_Check_CheckBox(chk_CompositeGST, strCompositeGST);
		}
	}
	public void enable_TCS_CheckBox(String strTCSApplicable) {
		try {
		GenericMethods.fn_Scroll_Web_Page(TCS_Applicable);
		GenericMethods.fn_ConditionalWaitForElement("Web", TCS_Applicable, 20);
		GenericMethods.fn_Check_CheckBox(TCS_Applicable, strTCSApplicable);		
		GenericMethods.fnwait(5);
		}
		catch (Exception e) {
			BaseTest.getErrorLogger().error("Unable to click on checkbox");
			throw e;
		}
	}
	public void entering_Values_For_TCS(String strTCSApplicableAmount,String strTCSRatewithoutIdentification,String strTCSRatewithIdentification) {
		if(strTCSApplicableAmount!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", TCS_ApplicableAmount, 10);
			GenericMethods.fn_Scroll_Web_Page(TCS_ApplicableAmount);
			GenericMethods.fn_SetTextBoxValue(TCS_ApplicableAmount, strTCSApplicableAmount);
		}
		if(strTCSRatewithIdentification!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", TCS_RatewithIdentification, 10);
			GenericMethods.fn_Scroll_Web_Page(TCS_RatewithIdentification);
			GenericMethods.select_Drop_Down_Value(TCS_RatewithIdentification, strTCSRatewithIdentification);
		}
		if(strTCSRatewithoutIdentification!=null) {
			GenericMethods.fn_ConditionalWaitForElement("Web", TCS_RatewithoutIdentification, 10);
			GenericMethods.fn_Scroll_Web_Page(TCS_RatewithoutIdentification);
			GenericMethods.select_Drop_Down_Value(TCS_RatewithoutIdentification, strTCSRatewithoutIdentification);
		}
	}

}
