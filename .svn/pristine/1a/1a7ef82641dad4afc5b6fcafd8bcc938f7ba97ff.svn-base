package JBBackOffice.Masters;

import java.io.File;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.GenericMethods;
import reusableComponents.DriverManager;


public class BackOffice_ProductCategories  {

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
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_CategoryTypeCode_callbackFields_txt_TextField_I']")
	WebElement lookupCategoryType;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Category_I']")
	WebElement txtCategory;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_ParentCategoryID_callbackFields_txt_TextField_I']")
	WebElement lookupParentCategory;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_DiscountRuleID_callbackFields_txt_TextField_I']")
	WebElement lookupDiscount;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_SeqNo_I']")
	WebElement txtSequenceNo;
	@FindBy(xpath = "//textarea[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Description_I']")
	WebElement memoDescription;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_Browse0']")
	WebElement btnImageBrowse;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Photo_Photo_TextBox0_Input']")
	WebElement imageUploadBox;
	@FindBy(xpath = "//span[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_Active_S_D']")
	WebElement ChkActive;

	// footerElement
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

	// Edit mode element
	//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[3]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_CategoryTypeCode_0_callbackFields_0_txt_TextField_0_I")
	WebElement lookupCategoryTypeEdit;
	
	//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[3]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Category_0_I")
	WebElement txtCategoryEdit;
	
	//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[5]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_ParentCategoryID_0_callbackFields_0_txt_TextField_0_I")
	WebElement lookupParentCategoryTypeEdit;
	
	//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[7]/div[2]/div[1]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_DiscountRuleID_0_callbackFields_0_txt_TextField_0_I")
	WebElement lookupDiscountEdit;
	
	//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[10]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/input[1]")
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_SeqNo_0_I")
	WebElement txtSequenceNoEdit;
	
	//@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_PWC-1']/div[1]/div[1]/div[14]/div[2]/table[1]/tbody[1]/tr[1]/td[1]/textarea[1]")
	@FindBy(css = "#body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_ef0_Description_0_I")
	WebElement memoDescriptionEdit;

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

	public BackOffice_ProductCategories() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", txtCategory, 20);
				if(!txtCategory.isDisplayed()) {
					//fnWriteSteps("Fail", "Add button did not work");
				}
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
			if(btnAdd.isDisplayed()) {
				//fnWriteSteps("Pass", "Page got refreshed");
			}else {
				//fnWriteSteps("Fail", "Page didn't get refreshed");
			}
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

	public void Click_Popup_Close_Button() {
		if (btnPopupClose.isDisplayed()) {
			btnPopupClose.click();
		} else {
			//fnWriteSteps("Fail", "Popup close button is not displayed");
		}
	}

	public void fn_Search_And_Edit_Record_From_MasterData(String strSearchKeyword) {

		String Maintable_XPath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_Search_And_Edit_Record_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 2);

	}

	public void fn_Search_And_Delete_Record_From_MasterData(String strSearchKeyword) {

		DriverManager.getWebDriver().switchTo().frame(3);
		String Maintable_XPath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_Search_And_Delete_Record_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 2);

		btnDelete_Confirm_Yes.click();
		GenericMethods.fnwait(10);
		
		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1) == false) {
			//fnWriteSteps("Pass", "record deleted successfully");
		} else {
			//fnWriteSteps("Fail", "record did not delete");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	//TestMethod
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
	
	public void fn_Verify_New_Category_Creation(String strCategoryType, String strCategory, String strParentCategory,
			String strDiscount, String strSeqNo, String strFilePath, String strCategoryDescription,
			String strCheckStatus) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();

		GenericMethods.fnwait(5);
		GenericMethods.fn_SetDropdownBoxValue(lookupCategoryType, strCategoryType);
		GenericMethods.fnwait(2);
		GenericMethods.fn_SetTextBoxValue(txtCategory, strCategory);
		GenericMethods.fnwait(1);
		if (strParentCategory != null) {
			GenericMethods.fn_SetDropdownBoxValue(lookupParentCategory, strParentCategory);
			GenericMethods.fnwait(2);
		} 
		GenericMethods.fn_SetDropdownBoxValue(lookupDiscount, strDiscount);
		GenericMethods.fnwait(2);
		GenericMethods.fn_SetTextBoxValue(txtSequenceNo, strSeqNo);
		GenericMethods.fnwait(1);
		
		/*String strImagePath = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "Categories", 1,
				3);*/
		//System.out.println(strImagePath);
		//GenericMethods.fn_UploadFile(imageUploadBox, strFilePath);
		
		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(memoDescription, strCategoryDescription);
		GenericMethods.fnwait(1);
		//GenericMethods.fn_SetActionOnCheckBoxTypeField(ChkActive, strCheckStatus);
		GenericMethods.fnwait(1);

		Click_Save_Button();
		GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
		GenericMethods.fnwait(10);

		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strCategory,
				"//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']", 2) == true) {
			System.out.println("created category record exist");
			fn_Search_And_Edit_Record_From_MasterData(strCategory);
			System.out.println("clicked edit icon");
			if (lookupCategoryTypeEdit.getAttribute("value").toLowerCase().equals(strCategoryType.toLowerCase())) {
				//fnWriteSteps("Pass", "Category Type field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "Category Type field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("Category Type field value is not saved");
			}

			if (txtCategoryEdit.getAttribute("value").equals(strCategory)) {
				//fnWriteSteps("Pass", "Category field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "Category field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("Category field value is not saved");
			}

		/*	if (strParentCategory != null) {
				if (lookupParentCategoryTypeEdit.getAttribute("value").equalsIgnoreCase(strParentCategory)) {
					//fnWriteSteps("Pass", "Parent Category field value is saved successfully");
				} else {
					//fnWriteSteps("Fail", "Parent Category field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
					Assert.fail("Parent Category field value is not saved");
				}
			}*/

			if (lookupDiscountEdit.getAttribute("value").equals(strDiscount)) {
				//fnWriteSteps("Pass", "Discount field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "Discount field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("Discount field value is not saved");
			}

			if (txtSequenceNoEdit.getAttribute("value").equals(strSeqNo)) {
				//fnWriteSteps("Pass", "SeqNo field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "SeqNo field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("SeqNo field value is not saved");
			}

			if (memoDescriptionEdit.getAttribute("value").equals(strCategoryDescription)) {
				//fnWriteSteps("Pass", "Category Description field value is saved successfully");
			} else {
				//fnWriteSteps("Fail", "Category Description field value is not saved");
				//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				Assert.fail("Category Description field value is not saved");
			}
			Click_Close_Button();
			GenericMethods.fnwait(10);
			
			//fnWriteSteps("Pass", "record created successfully");
		} else {
			//fnWriteSteps("Fail", "record did not create");
			Assert.fail("record did not create");
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Export_Master_Records(String strExportFormat) {
	    DriverManager.getWebDriver().switchTo().frame(3);
	    String downloadPath = "C:\\Users\\EffiaSoft\\Downloads\\";
	    String expectedFilePrefix = "Product Categories";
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
