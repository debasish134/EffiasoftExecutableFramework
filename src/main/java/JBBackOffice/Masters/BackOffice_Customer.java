package JBBackOffice.Masters;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.github.javafaker.Faker;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Customer  {
    
    // AppGrid toolbar elements
    @FindBy(xpath = "//img[@id = 'body_ParentGrid_ctl00_btnAddImg']")
    WebElement btnAdd;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")
    WebElement txtSearchBox;
    
    @FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")
    WebElement imgSearchCancelIcon;
    
    @FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")
    WebElement imgSearchIcon;
    
    @FindBy(xpath = "//img[@id = 'body_ParentGrid_btnRefreshImg']")
    WebElement btnRefresh;
    
    @FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")
    WebElement btnSetting;
    
    @FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")
    WebElement btnExport;
    
    @FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")
    WebElement btnMisc;
    
    // Footer buttons
    @FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
    private WebElement btnSave;
    
    @FindBy(xpath = "//img[@id='body_btnSaveImg']")
    private WebElement SaveBtn;
    
    @FindBy(xpath = "//img[@id='body_btnCloseImg']")
    private WebElement CloseBtn;
    
    
    
    @FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
    private WebElement btnClose;
    
    @FindBy(xpath = "//div[@id = 'body_ParentGrid_appGrid_DXPEForm_HCB-1']")
    private WebElement btnPopupClose;
    
 // Customer creation form elements
    @FindBy(xpath = "//label[text='First Name']")
    private WebElement txtCustomerName;
    
	@FindBy(xpath = "//input[@id = 'body_txt_Organization_I']") WebElement txtOrganization;

	@FindBy(xpath = "//input[@id = 'body_cpMobile_txt_Phone_I']")WebElement txtMno;

    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_ShortName_I']")
    private WebElement txtShortName;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_Phone_I']")
    private WebElement txtPhone;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_Email_I']")
    private WebElement txtEmail;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_Address_I']")
    private WebElement txtAddress;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_City_I']")
    private WebElement txtCity;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_State_I']")
    private WebElement txtState;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_ZipCode_I']")
    private WebElement txtZipCode;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_Country_I']")
    private WebElement txtCountry;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_CustomerType_callbackFields_txt_TextField_I']")
    private WebElement lookupCustomerType;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_Segment_callbackFields_txt_TextField_I']")
    private WebElement lookupSegment;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_CreditLimit_I']")
    private WebElement txtCreditLimit;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_CreditDays_I']")
    private WebElement txtCreditDays;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_OpeningBalance_I']")
    private WebElement txtOpeningBalance;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_OpeningDate_I']")
    private WebElement txtOpeningDate;
    
    @FindBy(xpath = "//input[@id = 'body_ParentGrid_appGrid_DXPEForm_efnew_Notes_I']")
    private WebElement txtNotes;
    
    // Delete confirmation elements
    @FindBy(xpath = "//div[@id = 'body_ParentGrid_btnConfirm_CD']")
    private WebElement btnDelete_Confirm_Yes;
    
    @FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject_CD']")
    private WebElement btnDelete_Confirm_No;
    
    @FindBy(xpath = "//input[@id='body_lookup_LoyaltyTypeID_callbackFields_txt_TextField_I']")
    private WebElement lookupLoyaltyType;
    
    public BackOffice_Customer() {
        PageFactory.initElements(DriverManager.getWebDriver(), this);
    }
    
    // AppGrid toolbar methods
    public void clickAddButton() {
        if (btnAdd.isDisplayed()) {
            if (btnAdd.isEnabled()) {
                GenericMethods.fn_WebElement_Highlight("Web", btnAdd);
                btnAdd.click();
                GenericMethods.fn_ConditionalWaitForElement("Web", txtCustomerName, 20);
                if (!txtCustomerName.isDisplayed()) {
                    //fnWriteSteps("Fail", "Add button did not work - Customer form not displayed");
                } else {
                    //fnWriteSteps("Pass", "Add button clicked successfully - Customer form displayed");
                }
            } else {
                //fnWriteSteps("Fail", "Add button is not enabled");
            }
        } else {
            //fnWriteSteps("Fail", "Add button is not displayed");
        }
    }
    
    public void clickSearchButton() {
        if (imgSearchIcon.isDisplayed()) {
            GenericMethods.fn_WebElement_Highlight("Web", imgSearchIcon);
            imgSearchIcon.click();
            //fnWriteSteps("Pass", "Search button clicked successfully");
        } else {
            //fnWriteSteps("Fail", "Search Icon is not displayed");
        }
    }
    
    public void clickCancelSearchButton() {
        if (imgSearchCancelIcon.isDisplayed()) {
            GenericMethods.fn_WebElement_Highlight("Web", imgSearchCancelIcon);
            imgSearchCancelIcon.click();
            //fnWriteSteps("Pass", "Search cancel button clicked successfully");
        } else {
            //fnWriteSteps("Fail", "Search cancel button is not displayed");
        }
    }
    
    public void clickRefreshButton() {
        if (btnRefresh.isDisplayed()) {
            GenericMethods.fn_WebElement_Highlight("Web", btnRefresh);
            btnRefresh.click();
            //fnWriteSteps("Pass", "Refresh button clicked successfully");
        } else {
            //fnWriteSteps("Fail", "Refresh button is not displayed");
        }
    }
    
    public void clickSaveButton() {
        if (btnSave.isDisplayed()) {
            GenericMethods.fn_WebElement_Highlight("Web", btnSave);
            btnSave.click();
            //fnWriteSteps("Pass", "Save button clicked successfully");
        } else {
            //fnWriteSteps("Fail", "Save button is not displayed");
        }
    }
    
    public void clickCloseButton() {
        if (btnClose.isDisplayed()) {
            GenericMethods.fn_WebElement_Highlight("Web", btnClose);
            btnClose.click();
            //fnWriteSteps("Pass", "Close button clicked successfully");
        } else {
            //fnWriteSteps("Fail", "Close button is not displayed");
        }
    }
    
    // Customer form methods using GenericMethods
    public void enterCustomerName(String customerName) {
        GenericMethods.fn_SetTextBoxValue(txtCustomerName, customerName);
        //fnWriteSteps("Pass", "Customer name entered: " + customerName);
    }
    
    public void enterShortName(String shortName) {
        GenericMethods.fn_SetTextBoxValue(txtShortName, shortName);
        //fnWriteSteps("Pass", "Short name entered: " + shortName);
    }
    
    public void enterPhone(String phone) {
        GenericMethods.fn_SetTextBoxValue(txtPhone, phone);
        //fnWriteSteps("Pass", "Phone number entered: " + phone);
    }
    
    public void enterEmail(String email) {
        GenericMethods.fn_SetTextBoxValue(txtEmail, email);
        //fnWriteSteps("Pass", "Email entered: " + email);
    }
    
    public void enterAddress(String address) {
        GenericMethods.fn_SetTextBoxValue(txtAddress, address);
        //fnWriteSteps("Pass", "Address entered: " + address);
    }
    
    public void enterCity(String city) {
        GenericMethods.fn_SetTextBoxValue(txtCity, city);
        //fnWriteSteps("Pass", "City entered: " + city);
    }
    
    public void enterState(String state) {
        GenericMethods.fn_SetTextBoxValue(txtState, state);
        //fnWriteSteps("Pass", "State entered: " + state);
    }
    
    public void enterZipCode(String zipCode) {
        GenericMethods.fn_SetTextBoxValue(txtZipCode, zipCode);
        //fnWriteSteps("Pass", "Zip code entered: " + zipCode);
    }
    
    public void enterCountry(String country) {
        GenericMethods.fn_SetTextBoxValue(txtCountry, country);
        //fnWriteSteps("Pass", "Country entered: " + country);
    }
    
    public void selectCustomerType(String customerType) {
        GenericMethods.fn_SetDropdownBoxValue(lookupCustomerType, customerType);
        //fnWriteSteps("Pass", "Customer type selected: " + customerType);
    }
    
    public void selectSegment(String segment) {
        GenericMethods.fn_SetDropdownBoxValue(lookupSegment, segment);
        //fnWriteSteps("Pass", "Segment selected: " + segment);
    }
    
    public void enterCreditLimit(String creditLimit) {
        GenericMethods.fn_SetDecimalBoxValue(txtCreditLimit, creditLimit);
        //fnWriteSteps("Pass", "Credit limit entered: " + creditLimit);
    }
    
    public void enterCreditDays(String creditDays) {
        GenericMethods.fn_SetTextBoxValue(txtCreditDays, creditDays);
        //fnWriteSteps("Pass", "Credit days entered: " + creditDays);
    }
    
    public void enterOpeningBalance(String openingBalance) {
        GenericMethods.fn_SetDecimalBoxValue(txtOpeningBalance, openingBalance);
        //fnWriteSteps("Pass", "Opening balance entered: " + openingBalance);
    }
    
    public void enterOpeningDate(String openingDate) {
        GenericMethods.fn_SetTextBoxValue(txtOpeningDate, openingDate);
        //fnWriteSteps("Pass", "Opening date entered: " + openingDate);
    }
    
    public void enterNotes(String notes) {
        GenericMethods.fn_SetTextBoxValue(txtNotes, notes);
        //fnWriteSteps("Pass", "Notes entered: " + notes);
    }
    
    // Search and verification methods
    public void searchCustomer(String searchKeyword) {
        //fnWriteSteps("Pass", "Customer searched with keyword: " + searchKeyword);
    	GenericMethods.fn_SearchRecordFromList(txtSearchBox, imgSearchIcon, searchKeyword);
    }
    
    public void verifyCustomerName(String expectedCustomerName) {
        GenericMethods.fn_VerifyTextFieldValue(txtCustomerName, expectedCustomerName);
        //fnWriteSteps("Pass", "Customer name verified: " + expectedCustomerName);
    }
    
    public void verifyPhone(String expectedPhone) {
        GenericMethods.fn_VerifyTextFieldValue(txtPhone, expectedPhone);
        //fnWriteSteps("Pass", "Phone number verified: " + expectedPhone);
    }
    
    public void verifyEmail(String expectedEmail) {
        GenericMethods.fn_VerifyTextFieldValue(txtEmail, expectedEmail);
        //fnWriteSteps("Pass", "Email verified: " + expectedEmail);
    }
    
    // Utility methods
    public void scrollToCustomerForm() {
        GenericMethods.fn_Scroll_Web_Page(txtCustomerName);
        //fnWriteSteps("Pass", "Scrolled to customer form");
    }
    
    public void highlightCustomerForm() {
        GenericMethods.fn_WebElement_Highlight("Web", txtCustomerName);
        //fnWriteSteps("Pass", "Customer form highlighted");
    }
    
    // Delete confirmation methods
    public void confirmDelete() {
        if (btnDelete_Confirm_Yes.isDisplayed()) {
            GenericMethods.fn_WebElement_Highlight("Web", btnDelete_Confirm_Yes);
            btnDelete_Confirm_Yes.click();
            //fnWriteSteps("Pass", "Delete confirmed successfully");
        } else {
            //fnWriteSteps("Fail", "Delete confirmation button is not displayed");
        }
    }
    
    public void rejectDelete() {
        if (btnDelete_Confirm_No.isDisplayed()) {
            GenericMethods.fn_WebElement_Highlight("Web", btnDelete_Confirm_No);
            btnDelete_Confirm_No.click();
            //fnWriteSteps("Pass", "Delete rejected successfully");
        } else {
            //fnWriteSteps("Fail", "Delete rejection button is not displayed");
        }
    }
    
    // Element display and enable check methods (following existing pattern)
    public void Check_Element_Display() {
        if (btnAdd.isDisplayed()) {
            //fnWriteSteps("Pass", "Add button is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Add button is not displayed on screen");
        }

        if (txtSearchBox.isDisplayed()) {
            //fnWriteSteps("Pass", "Search field is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Search field is not displayed on screen");
        }

        if (imgSearchIcon.isDisplayed()) {
            //fnWriteSteps("Pass", "Search Button is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Search Button is not displayed on screen");
        }

        if (imgSearchCancelIcon.isDisplayed()) {
            //fnWriteSteps("Pass", "Search Cancellation button is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Search Cancellation button is not displayed on screen");
        }

        if (btnRefresh.isDisplayed()) {
            //fnWriteSteps("Pass", "Refresh button is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Refresh button is not displayed on screen");
        }

        if (btnSetting.isDisplayed()) {
            //fnWriteSteps("Pass", "Setting button is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Setting button is not displayed on screen");
        }

        if (btnExport.isDisplayed()) {
            //fnWriteSteps("Pass", "Export button is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Export button is not displayed on screen");
        }

        if (btnMisc.isDisplayed()) {
            //fnWriteSteps("Pass", "Misc button is displayed on screen");
        } else {
            //fnWriteSteps("Fail", "Misc button is not displayed on screen");
        }
    }

    public void Check_Element_Enable() {
        if (btnAdd.isEnabled()) {
            //fnWriteSteps("Pass", "Add button is enable");
        } else {
            //fnWriteSteps("Fail", "Add button is not enable");
        }

        if (txtSearchBox.isEnabled()) {
            //fnWriteSteps("Pass", "Search field is enable");
        } else {
            //fnWriteSteps("Fail", "Search field is not enable");
        }

        if (imgSearchIcon.isEnabled()) {
            //fnWriteSteps("Pass", "Search Button is enable");
        } else {
            //fnWriteSteps("Fail", "Search Button is not enable");
        }

        if (imgSearchCancelIcon.isEnabled()) {
            //fnWriteSteps("Pass", "Search Cancellation button is enable");
        } else {
            //fnWriteSteps("Fail", "Search Cancellation button is not enable");
        }

        if (btnRefresh.isEnabled()) {
            //fnWriteSteps("Pass", "Refresh button is enable");
        } else {
            //fnWriteSteps("Fail", "Refresh button is not enable");
        }

        if (btnSetting.isEnabled()) {
            //fnWriteSteps("Pass", "Setting button is enable");
        } else {
            //fnWriteSteps("Fail", "Setting button is not enable");
        }

        if (btnExport.isEnabled()) {
            //fnWriteSteps("Pass", "Export button is enable");
        } else {
            //fnWriteSteps("Fail", "Export button is not enable");
        }

        if (btnMisc.isEnabled()) {
            //fnWriteSteps("Pass", "Misc button is enable");
        } else {
            //fnWriteSteps("Fail", "Misc button is not enable");
        }
    }
    
    public void Customer_Creation_ForLoyaltyTtpes(String LoyaltyType) {
    	Faker faker = new Faker();
   	
    	GenericMethods.fn_ConditionalWaitForElement("web",btnAdd, 30);

    	if(btnAdd.isDisplayed() && btnAdd.isEnabled()) {
    		btnAdd.click();
    	}
    	
    	String custName = faker.name().firstName();
    	String mNo = faker.number().digits(10);
    	
    	GenericMethods.fn_ConditionalWaitForElement("web",txtOrganization, 30);
    	
    	if(txtOrganization.isDisplayed() && txtOrganization.isEnabled()) {
  		  GenericMethods.fn_SetDropdownBoxValue(txtOrganization,custName);
  	}
    	
    	GenericMethods.fn_Scroll_Web_Page(txtMno);
    	
    	GenericMethods.fn_ConditionalWaitForElement("web",txtMno, 30);
    	
    	
    	if(txtMno.isDisplayed() && txtMno.isEnabled()) {
  		  GenericMethods.fn_SetDropdownBoxValue(txtMno,mNo);
  	}
    	
    	GenericMethods.fn_Scroll_Web_Page(lookupLoyaltyType);
    	
    	
    	GenericMethods.fn_ConditionalWaitForElement("web",lookupLoyaltyType, 30);

    	
    	if(lookupLoyaltyType.isDisplayed() && lookupLoyaltyType.isEnabled()) {
    		  GenericMethods.fn_SetDropdownBoxValue(lookupLoyaltyType,LoyaltyType);
    	}
    	
		BaseTest.getLogger(getClass()).info("Customer details filled successfully");
		

		
    	GenericMethods.fn_ConditionalWaitForElement("web",SaveBtn, 30);
		
		if(SaveBtn.isDisplayed() && SaveBtn.isEnabled()) {
			SaveBtn.click();
		}
		
		GenericMethods.fnwait(10);
		
		
		GenericMethods.fn_ConditionalWaitForElement("web",CloseBtn, 30);
		
		if(CloseBtn.isDisplayed() && CloseBtn.isEnabled()) {
			CloseBtn.click();
		}
		
		GenericMethods.fnwait(5);


		BaseTest.getLogger(getClass()).info("Saving customer...");
		GenericMethods.fnwait(3);

    	
    }
}

