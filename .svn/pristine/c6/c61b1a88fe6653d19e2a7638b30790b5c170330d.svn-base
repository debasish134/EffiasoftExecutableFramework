package JBBackOffice.Masters;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import commonClass.Enumerators;
import commonClass.GenericMethods;
import reusableComponents.DriverManager;


public class BackOffice_ProductsBrand  {

	// Header elements
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;

	// Add entry popup
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Brand_I']")
	WebElement txtBrand;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Manufacturer_I']")
	WebElement txtManufacturer;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement lookupDiscountName;
	@FindBy(xpath = "//textarea[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement memoDescription;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_Browse0']")
	WebElement btnImageUploadBrowse;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_TextBox0_Input']")
	WebElement imageUploadBox;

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
//body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img")
	private WebElement editIcon;
	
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

	// Record Delete Element
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnConfirm']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id= 'body_parentCallbackPanel_ParentGrid_btnReject']")
	WebElement btnDelete_Confirm_No;

	// Export element
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']")
	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_T']")
	WebElement btnExportExcelAllColumns;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportExcelCurrentView;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i3_T']")
	WebElement btnExportXML;
	
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I")private WebElement searchBar;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1Img")private WebElement searchIcon;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1Img")private WebElement deleteIcon;


	// LoadingPanel
	@FindBy(xpath = "//div[@id ='body_parentCallbackPanel_ParentGrid_loadingPanelHolder']")
	WebElement Loadingpanel;

	public BackOffice_ProductsBrand() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Click methods
	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
			} else {
				//fnWriteSteps("Fail", "Add button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed");
		}
	}

	public void Click_Search_Button() {
		if (imgSearchIcon.isDisplayed()) {
			imgSearchIcon.click();
		} else {
			//fnWriteSteps("Fail", "Search Icon is not displayed");
		}
	}

	public void Click_Cancel_Search_Button() {
		if (imgSearchCancelIcon.isDisplayed()) {
			imgSearchCancelIcon.click();
		} else {
			//fnWriteSteps("Fail", "Search cancel button is not displayed");
		}
	}

	public void Click_Refresh_Button() {
		if (btnRefresh.isDisplayed()) {
			btnRefresh.click();
		} else {
			//fnWriteSteps("Fail", "Refresh button is not displayed");
		}
	}

	public void Click_Setting_Button() {
		if (btnSetting.isDisplayed()) {
			btnSetting.click();
		} else {
			//fnWriteSteps("Fail", "Setting button is not displayed");
		}
	}

	public void Click_Export_Button() {
		if (btnExport.isDisplayed()) {
			btnExport.click();
		} else {
			//fnWriteSteps("Fail", "Export button is not displayed");
		}
	}

	public void Click_Misc_Button() {
		if (btnMisc.isDisplayed()) {
			btnMisc.click();
		} else {
			//fnWriteSteps("Fail", "Misc button is not displayed");
		}
	}

	public void Click_Save_Button() {
		if (btnSave.isDisplayed()) {
			btnSave.click();
		} else {
			//fnWriteSteps("Fail", "Save button is not displayed");
		}
	}

	public void Click_Close_Button() {
		if (btnClose.isDisplayed()) {
			btnClose.click();
		} else {
			//fnWriteSteps("Fail", "Close button is not displayed");
		}
	}

	public void Click_Delete_From_Grid_Button() {
		if (btnGridDelete.isDisplayed()) {
			btnGridDelete.click();
		} else {
			//fnWriteSteps("Fail", "Grid Delete button is not displayed");
		}
	}

	public void Click_Edit_From_Grid_Button() {
		if (btnGridEdit.isDisplayed()) {
			btnGridEdit.click();
		} else {
			//fnWriteSteps("Fail", "Grid Edit button is not displayed");
		}
	}

	public void Click_Popup_Close_Button() {
		if (btnPopupClose.isDisplayed()) {
			btnPopupClose.click();
		} else {
			//fnWriteSteps("Fail", "Popup close button is not displayed");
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
	
	public void fn_Search_And_Edit_Record_From_MasterData(String strSearchKeyword) {

		String Maintable_XPath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";
		GenericMethods.fn_Search_And_Edit_Record_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1);

	}

	public void fn_Search_And_Delete_Record_From_MasterData(String strSearchKeyword) {

		DriverManager.getWebDriver().switchTo().frame(3);
		String Maintable_XPath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_Search_And_Delete_Record_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 2);

		btnDelete_Confirm_Yes.click();
		GenericMethods.fnwait(2);
		
		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1) == false) {
			//fnWriteSteps("Pass", "record deleted successfully");
		} else {
			//fnWriteSteps("Fail", "record did not delete");
		}
		
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	public void deleteCreatedBrand(String strBrandName) {
		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), searchBar, 20);
		GenericMethods.fn_WebElement_Highlight("Web", searchBar);
		searchBar.clear();
		searchBar.sendKeys(strBrandName);
		
//		GenericMethods.fnwait(2);
//		GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), searchIcon, 20);
//		GenericMethods.fn_WebElement_Highlight("Web", searchIcon);
//		searchIcon.click();
		
		//deleteIcon
		GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), deleteIcon, 20);
		GenericMethods.fn_WebElement_Highlight("Web", deleteIcon);
		deleteIcon.click();
		GenericMethods.fnwait(2);
		GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), btnDelete_Confirm_Yes, 20);
		GenericMethods.fn_WebElement_Highlight("Web", btnDelete_Confirm_Yes);
		btnDelete_Confirm_Yes.click();
		
		
		/*String Maintable_XPath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";

		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strBrandName,
				Maintable_XPath, 1) == false) {
			//fnWriteSteps("Pass", "record deleted successfully");
		} else {
			//fnWriteSteps("Fail", "record did not delete");
		}*/
		
		DriverManager.getWebDriver().switchTo().parentFrame();
		
		
	}
	
	
	public void clickOnEditIcon() {
		try {
			
			GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), editIcon, 20);
			editIcon.click();
			//BaseTest.getLogger(getClass()).info("edit icon clicked successfully after searching brand");
		} catch (Exception e) {
			//BaseTest.getLogger(getClass()).error("Failed to clicked edit icon after searching brand");
			throw e;
		}
	}
	
	
	public void newBrandCreation(String strBrandName,String strBrandDescription) {
		//WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(15));
		WebDriverWait wait=new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(15));
		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(5);
		GenericMethods.fn_WebElement_Highlight("Web", btnAdd);
		Click_Add_Button();
		GenericMethods.fnwait(2);
		//GenericMethods.fn_SetTextBoxValue(txtBrand, strBrandName);
		GenericMethods.fn_WebElement_Highlight("Web", txtBrand);
		//wait.until(ExpectedConditions.visibilityOf(txtBrand)).clear();
		GenericMethods.fn_ConditionalWaitForElement("web", txtBrand, 20);
		txtBrand.clear();
	    txtBrand.sendKeys(strBrandName);
		GenericMethods.fnwait(2);
		
		// Description
		GenericMethods.fn_WebElement_Highlight("Web", memoDescription);
	   // wait.until(ExpectedConditions.visibilityOf(memoDescription)).clear();
		GenericMethods.fn_ConditionalWaitForElement("web", memoDescription, 20);
		memoDescription.clear();
	    memoDescription.sendKeys(strBrandDescription);
		//GenericMethods.fn_SetTextBoxValue(memoDescription, strBrandDescription);
		GenericMethods.fnwait(4);
		GenericMethods.fn_WebElement_Highlight("Web", btnSave);
		Click_Save_Button();
		GenericMethods.fnwait(10);

		GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), searchBar, 20);
		GenericMethods.fn_WebElement_Highlight("Web", searchBar);
		searchBar.clear();
		searchBar.sendKeys(strBrandName);
		
		GenericMethods.fnwait(4);
		GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), searchIcon, 20);
		GenericMethods.fn_WebElement_Highlight("Web", searchIcon);
		searchIcon.click();

		//clickOnEditIcon();
		GenericMethods.fnwait(4);
		GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(), editIcon, 20);
		GenericMethods.fn_WebElement_Highlight("Web", editIcon);
		editIcon.click();
		
		Assert.assertEquals(txtBrandEdit.getAttribute("value"), strBrandName, "Brand mismatch");
		Assert.assertEquals(memoBrandDescriptionEdit.getAttribute("value"), strBrandDescription, "Description mismatch");
		 
		GenericMethods.fnwait(2);
		 wait.until(ExpectedConditions.elementToBeClickable(btnClose)).click();
	     wait.until(ExpectedConditions.invisibilityOf(btnClose)); // Ensures modal is closed
	     
	 //BaseTest.getLogger(getClass()).info("brand created and validation also completed");
	       DriverManager.getWebDriver().switchTo().parentFrame();
		
	}

	public void fn_Verify_New_Brand_Creation(String strBrandName, String strManufacturerName, String strDiscount,
			String strFilePathToUpload, String strBrandDescription) {

		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(5);
		Click_Add_Button();

		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txtBrand, strBrandName);
		GenericMethods.fnwait(1);
		GenericMethods.fn_SetTextBoxValue(txtManufacturer, strManufacturerName);
		GenericMethods.fnwait(1);
		GenericMethods.fn_SetDropdownBoxValue(lookupDiscountName, strDiscount);
		//GenericMethods.fnwait(2);
		//GenericMethods.fn_UploadFile(imageUploadBox, strFilePathToUpload);
		GenericMethods.fnwait(2);
		GenericMethods.fn_SetTextBoxValue(memoDescription, strBrandDescription);
		GenericMethods.fnwait(1);
		Click_Save_Button();

		GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
		GenericMethods.fnwait(2);

		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strBrandName,
				"//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']", 1) == true) {
			//BaseTest.getLogger(getClass()).info("brand display after search");
			//fn_Search_And_Edit_Record_From_MasterData(strBrandName);
			GenericMethods.fnwait(1);
			clickOnEditIcon();
			//BaseTest.getLogger(getClass()).info("brand display after search");
			GenericMethods.fnwait(1);
			if (txtBrandEdit.isDisplayed()) {
				if (txtBrandEdit.getAttribute("value").equals(strBrandName)) {
					//fnWriteSteps("Pass", "Brand field value is saved successfully");
				} else {
					//fnWriteSteps("Fail", "Brand field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
					Assert.fail("Brand field value is not saved");

				}
			} else {
				//fnWriteSteps("Fail", "Brand field value is not displaying on UI");
				Assert.fail("Brand field value is not displaying on UI");

			}
			GenericMethods.fnwait(1);
			if (txtManufacturerEdit.getAttribute("value").equals(strManufacturerName)) {
				//fnWriteSteps("Pass", "Manufacturer field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "Manufacturer field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("Manufacturer field value is not saved");
			}
			GenericMethods.fnwait(1);
			if (lookupDiscountEdit.getAttribute("value").equals(strDiscount)) {
				//fnWriteSteps("Pass", "Discount Name field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "Discount Name field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("Discount Name field value is not saved");
			}
			GenericMethods.fnwait(1);
			if (memoBrandDescriptionEdit.getAttribute("value").equals(strBrandDescription)) {
				//fnWriteSteps("Pass", "Description field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "Description field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("Description field value is not saved");
			}
			////TakeScreenshots.fn_take_Screenshot_Web("Brand created successfully");
			GenericMethods.fnwait(1);
			Click_Close_Button();
			GenericMethods.fn_ConditionalWaitForElement("Web", Loadingpanel, 20);
			GenericMethods.fnwait(2);
			
			//fnWriteSteps("Pass", "record created successfully");
		} else {
			//fnWriteSteps("Fail", "record did not create");
			Assert.fail("record did not create");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	/*public void fn_Export_Master_Records(String strExportFormat) {
		DriverManager.getWebDriver().switchTo().frame(3);
		switch (strExportFormat.toLowerCase().trim()) {
		case "pdf": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportPDF.click();
			GenericMethods.fnwait(5);

			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\Product Brands.pdf");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in pdf");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in pdf");
			}
		}
			break;
		case "excel all columns": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelAllColumns.click();
			GenericMethods.fnwait(5);

			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\Product Brands.xlsx");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in excel");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in excel");
			}
		}
			break;
		case "excel current view": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelCurrentView.click();
			GenericMethods.fnwait(5);

			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\Product Brands (1).xlsx");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in excel");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in excel");
			}
		}
			break;
		case "xml": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportXML.click();
			GenericMethods.fnwait(5);

			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\ProductBrands.xml");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in xml");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in xml");
			}
		}
			break;
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

}
*/


public void fn_Export_Master_Records(String strExportFormat) {
    DriverManager.getWebDriver().switchTo().frame(3);
    String downloadPath = "C:\\Users\\EffiaSoft\\Downloads\\";
    String expectedFilePrefix = "Product Brands";
    String fileExtension = "";
    
    switch (strExportFormat.toLowerCase().trim()) {
        case "pdf":
            Click_Export_Button();
            GenericMethods.fnwait(2);
            btnExportPDF.click();
            fileExtension = ".pdf";
            break;

        case "excel all columns":
            Click_Export_Button();
            GenericMethods.fnwait(2);
            btnExportExcelAllColumns.click();
            fileExtension = ".xlsx";
            break;

        case "excel current view":
            Click_Export_Button();
            GenericMethods.fnwait(2);
            btnExportExcelCurrentView.click();
            fileExtension = ".xlsx";
            break;

        case "xml":
            Click_Export_Button();
            GenericMethods.fnwait(2);
            btnExportXML.click();
            fileExtension = ".xml";
            break;
    }

    GenericMethods.fnwait(5); // Wait for download to complete

    boolean fileFound = false;
    File folder = new File(downloadPath);
    File[] files = folder.listFiles();

    if (files != null) {
        for (File file : files) {
            if (file.getName().startsWith(expectedFilePrefix) && file.getName().endsWith(fileExtension)) {
                fileFound = true;
                break;
            }
        }
    }

    if (fileFound) {
        //fnWriteSteps("Pass", "Master records have been exported in " + strExportFormat);
    } else {
        //fnWriteSteps("Fail", "Master records have NOT been exported in " + strExportFormat);
    }

    DriverManager.getWebDriver().switchTo().parentFrame();
}

}

