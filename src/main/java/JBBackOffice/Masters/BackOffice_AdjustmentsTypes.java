package JBBackOffice.Masters;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import commonClass.GenericMethods;
//LogClass;
import reusableComponents.DriverManager;

public class BackOffice_AdjustmentsTypes  {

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

	// Footer element
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'SAVE']")
	WebElement btnSave;
	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement btnPopupClose;
	@FindBy(xpath = "//a[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1']")
	WebElement btnGridDelete;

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

	// Add entry popup
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_AdjustmentType_I']")
	WebElement txtAdjustmentType;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_StockInOut_callbackFields_txt_TextField_I']")
	WebElement lookupStockInOut;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_efnew_AdjustmentTypeCode_I']")
	WebElement txtAdjustmentTypeCode;

	public BackOffice_AdjustmentsTypes() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Click methods
	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
				if (!txtAdjustmentType.isDisplayed()) {
					//fnWriteSteps("Fail", "Add button didn't work");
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

	public void Click_Popup_Close_Button() {
		if (btnPopupClose.isDisplayed()) {
			btnPopupClose.click();
		} else {
			//fnWriteSteps("Fail", "Popup close button is not displayed");
		}
	}

	public void fn_Search_And_Delete_Record_From_MasterDataGrid(String strSearchKeyword) {

		DriverManager.getWebDriver().switchTo().frame(3);
		String MainTableGrid_Xpath = "//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_SearchRecordFromList(txtSearchBox, imgSearchIcon, strSearchKeyword);

		String elementMainTableRowID = MainTableGrid_Xpath + "//tr[1]";
		WebElement elementTableGrid = DriverManager.getWebDriver().findElement(By.xpath(MainTableGrid_Xpath));
		WebElement elementTableRow = DriverManager.getWebDriver().findElement(By.xpath(elementMainTableRowID));
		List<WebElement> arrayTableRow = elementTableGrid.findElements(By.tagName("tr"));
		List<WebElement> arrayTableColumn = elementTableRow.findElements(By.tagName("td"));

		int intRowActionColumnPosition = arrayTableColumn.size();
		for (int RowNum = 1; RowNum <= arrayTableRow.size(); RowNum++) {
			String rowWiseXpathID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td[1]";
			WebElement rowColumnElement = elementTableGrid.findElement(By.xpath(rowWiseXpathID));
			if (rowColumnElement.getText().toLowerCase().equals(strSearchKeyword.toLowerCase().trim())) {
				String rowColumnElementID = MainTableGrid_Xpath + "//tr[" + RowNum + "]//td["
						+ intRowActionColumnPosition + "]//a[1]";
				WebElement btnDelete = elementTableGrid.findElement(By.xpath(rowColumnElementID));
				btnDelete.click();
				GenericMethods.fnwait(2);
				btnDelete_Confirm_Yes.click();
				GenericMethods.fnwait(10);
				
				if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strSearchKeyword,
						MainTableGrid_Xpath, 1) == false) {
					//fnWriteSteps("Pass", "record deleted successfully");
				} else {
					//fnWriteSteps("Fail", "record did not delete");
				}
			}
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	//Test Methods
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
	
	public void newAdjustmentTypeCreation(String strAdjustmentType, String strStockInOut,
			String strAdjustmentTypeCode) {
		WebDriverWait wait = new WebDriverWait(DriverManager.getWebDriver(), Duration.ofSeconds(15));
		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(5);
		GenericMethods.fn_WebElement_Highlight("Web", btnAdd);
		//wait.until(ExpectedConditions.visibilityOf(btnAdd));
		GenericMethods.fn_ConditionalWaitForElement("web", btnAdd, 20);
		//Click_Add_Button();
		btnAdd.click();
		
		GenericMethods.fnwait(2);
		//GenericMethods.fn_SetTextBoxValue(txtBrand, strBrandName);
		GenericMethods.fn_WebElement_Highlight("Web", txtAdjustmentType);
		//wait.until(ExpectedConditions.visibilityOf(txtAdjustmentType)).clear();
		GenericMethods.fn_ConditionalWaitForElement("web", txtAdjustmentType, 20);
		txtAdjustmentType.clear();
		txtAdjustmentType.sendKeys(strAdjustmentType);
		GenericMethods.fnwait(2);
		
		/*GenericMethods.fn_WebElement_Highlight("Web", lookupStockInOut);
	    wait.until(ExpectedConditions.visibilityOf(lookupStockInOut)).clear();
	    lookupStockInOut.sendKeys(strStockInOut);*/
		
		GenericMethods.fn_SetDropdownBoxValue(lookupStockInOut, strStockInOut);
	    
	    GenericMethods.fn_WebElement_Highlight("Web", txtAdjustmentTypeCode);
	  //  wait.until(ExpectedConditions.visibilityOf(txtAdjustmentTypeCode)).clear();
		GenericMethods.fn_ConditionalWaitForElement("web", txtAdjustmentTypeCode, 20);
		txtAdjustmentTypeCode.clear();
	    txtAdjustmentTypeCode.sendKeys(strAdjustmentTypeCode);
		//GenericMethods.fn_SetTextBoxValue(memoDescription, strBrandDescription);
		GenericMethods.fnwait(4);
		GenericMethods.fn_WebElement_Highlight("Web", btnSave);
		GenericMethods.fnwait(5);
		Click_Save_Button();
		GenericMethods.fnwait(7);
		
		//BaseTest.getLogger(getClass()).info("Adjustment type created successfully");
	       DriverManager.getWebDriver().switchTo().parentFrame();
		
	}
	
	
	
	public void fn_Verify_New_AdjustmentTypes_Creation(String strAdjustmentType, String strStockInOut,
			String strAdjustmentTypeCode) {

		DriverManager.getWebDriver().switchTo().frame(3);
		GenericMethods.fnwait(5);
		Click_Add_Button();

		GenericMethods.fnwait(5);
		GenericMethods.fn_SetTextBoxValue(txtAdjustmentType, strAdjustmentType);
		GenericMethods.fnwait(1);
		GenericMethods.fn_SetDropdownBoxValue(lookupStockInOut, strStockInOut);
		GenericMethods.fnwait(1);
		GenericMethods.fn_SetTextBoxValue(txtAdjustmentTypeCode, strAdjustmentTypeCode);
		GenericMethods.fnwait(2);

		Click_Save_Button();
		GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
		GenericMethods.fnwait(10);
		
		if (GenericMethods.fn_Search_And_Verify_Record_Exist_Or_Not(txtSearchBox, imgSearchIcon, strAdjustmentType,
				"//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']", 1) == true) {
			//fnWriteSteps("Pass", "record created successfully");
		} else {
			//fnWriteSteps("Fail", "record did not create");
		}

		GenericMethods.fnwait(2);
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	
	
	
	
	public void fn_Export_Master_Records(String strExportFormat) {
	    DriverManager.getWebDriver().switchTo().frame(3);
	    String downloadPath = "C:\\Users\\EffiaSoft\\Downloads\\";
	    String expectedFilePrefix = "Adjustment Types";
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
