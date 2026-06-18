package JBBackOffice.Masters;

import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.DriverManager;


public class BackOffice_PriceCatalogs  {

	// Page object listing - App Grid objects
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")
	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnDelete_CD']")
	WebElement btnDelete;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")
	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")
	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;

	// EntryPageObjects
	@FindBy(xpath = "//input[@id='body_txt_PriceListName_I']")
	WebElement txtPriceCatalogName;
	@FindBy(xpath = "//input[@id='body_lookup_BasePriceListID_callbackFields_txt_TextField_I']")
	WebElement lookupRoundingMethod;
	@FindBy(xpath = "//input[@id='body_txt_Factor_I']")
	WebElement txtFactor;
	@FindBy(xpath = "//input[@id='body_lookup_BasePriceListID_callbackFields_txt_TextField_I']")
	WebElement lookupBasePriceCatalog;
	@FindBy(xpath = "//input[@id='body_date_ValidFrom_I']")
	WebElement dteValidFrom;
	@FindBy(xpath = "//input[@id='body_date_ValidTo_I']")
	WebElement dteValidTo;
	@FindBy(xpath = "//textarea[@id='body_txt_Remarks_I']")
	WebElement memoRemarks;
	@FindBy(xpath = "//input[@id='body_txt_PriceListCode_I']")
	WebElement txtPriceCatalogCode;
	@FindBy(xpath = "//span[@id='body_chk_SalesPriceList_S_D']")
	WebElement chkSalesPriceCatalog;
	@FindBy(xpath = "//span[@id='body_chk_PurchasePriceList_S_D']")
	WebElement chkPurchasePriceCatalog;

	// Popup Footer element
/*	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Save']")
	WebElement btnSave;*/
	@FindBy(xpath = "//div[@id = 'body_btnSave']") WebElement btnSave;
	@FindBy(xpath = "//div[@id = 'body_btnClose']") WebElement btnClose;
/*	@FindBy(xpath = "//div[@class = 'dxb']//img[@title = 'Close']")
	WebElement btnClose;*/

	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXPEForm_HCB-1']")
	WebElement btnPopupClose;

	// Record Delete Element
	@FindBy(xpath = "//div[@id = 'body_appConfirm_btnConfirm']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject']")
	WebElement btnDelete_Confirm_No;

	// Export element
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i0_T']")	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i1_T']")	WebElement btnExportExcel;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuExport_DXI0i2_T']")	WebElement btnExportXML;


	public BackOffice_PriceCatalogs() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Click methods
	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
				//GenericMethods.fn_ConditionalWaitForElement("Web", txtPriceCatalogName, 20);
			} else {
				//fnWriteSteps("Fail", "Add button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Add button is not displayed");
		}
	}

	public void Click_Edit_Button() {
		if (btnEdit.isDisplayed()) {
			if (btnEdit.isEnabled()) {
				btnEdit.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", txtPriceCatalogName, 20);
			} else {
				//fnWriteSteps("Fail", "Edit button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Edit button is not displayed");
		}
	}

	public void Click_Delete_Button() {
		if (btnDelete.isDisplayed()) {
			if (btnDelete.isEnabled()) {
				btnDelete.click();
			} else {
				//fnWriteSteps("Fail", "Delete button is not enabled");
			}
		} else {
			//fnWriteSteps("Fail", "Delete button is not displayed");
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

	public void Click_Filter_Button() {
		if (btnFilter.isDisplayed()) {
			btnFilter.click();
		} else {
			//fnWriteSteps("Fail", "Filter button is not displayed");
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

	public void Check_Element_Enable() {

		if (btnAdd.isEnabled()) {
			//fnWriteSteps("Pass", "Add button is enable");
		} else {
			//fnWriteSteps("Fail", "Add button is not enable");
		}

		if (btnEdit.isEnabled()) {
			//fnWriteSteps("Pass", "Edit button is enable");
		} else {
			//fnWriteSteps("Fail", "Edit button is not enable");
		}

		if (btnDelete.isEnabled()) {
			//fnWriteSteps("Pass", "Delete button is enable");
		} else {
			//fnWriteSteps("Fail", "Delete button is not enable");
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

		if (btnFilter.isEnabled()) {
			//fnWriteSteps("Pass", "Filter button is enable");
		} else {
			//fnWriteSteps("Fail", "Filter button is not enable");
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

		if (btnEdit.isDisplayed()) {
			//fnWriteSteps("Pass", "Edit button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Edit button is not displayed on screen");
		}

		if (btnDelete.isDisplayed()) {
			//fnWriteSteps("Pass", "Delete button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Delete button is not displayed on screen");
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

		if (btnFilter.isDisplayed()) {
			//fnWriteSteps("Pass", "Filter button is displayed on screen");
		} else {
			//fnWriteSteps("Fail", "Filter button is not displayed on screen");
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

/*	public void fn_Export_Master_Records(String strFormat) {
		DriverManager.getWebDriver().switchTo().frame(3);
		switch (strFormat.toLowerCase().trim()) {
		case "pdf": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportPDF.click();
			GenericMethods.fnwait(5);
			
			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\ProductPriceLists.pdf");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in pdf");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in pdf");
			}
		}
			break;
		case "excel": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcel.click();
			GenericMethods.fnwait(5);
			
			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\ProductPriceLists.xlsx");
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
			
			File refFile = new File("C:\\Users\\EffiaSoft\\Downloads\\ProductPriceLists.xml");
			if (refFile.exists()) {
				//fnWriteSteps("Pass", "Master records has exported in xml");
			} else {
				//fnWriteSteps("Fail", "Master records has not exported in xml");
			}
		}
			break;
		}
		// Moving to parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}*/

	
	
	
	public void fn_Export_Master_Records(String strExportFormat) {
	    DriverManager.getWebDriver().switchTo().frame(3);
	    String downloadPath = "C:\\Users\\EffiaSoft\\Downloads\\";
	    String expectedFilePrefix = "ProductPriceLists";
	    String fileExtension = "";
	    
	    switch (strExportFormat.toLowerCase().trim()) {
	        case "pdf":
	            Click_Export_Button();
	            GenericMethods.fnwait(2);
	            btnExportPDF.click();
	            fileExtension = ".pdf";
	            break;

	        case "excel":
	            Click_Export_Button();
	            GenericMethods.fnwait(2);
				btnExportExcel.click();
	            fileExtension = ".xlsx";
	            break;

//	        case "excel current view":
//	            Click_Export_Button();
//	            GenericMethods.fnwait(2);
//	            btnExportExcelCurrentView.click();
//	            fileExtension = ".xlsx";
//	            break;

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
	
	
	
	public void fn_search_and_Select_Product(String strProductCode) {

		txtSearchBox.click();
		GenericMethods.fnwait(2);
		txtSearchBox.clear();
		GenericMethods.fnwait(10);
		txtSearchBox.sendKeys(strProductCode);
		GenericMethods.fnwait(10);
		imgSearchIcon.click();
		GenericMethods.fnwait(5);

		WebElement MasterRecordTable = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		List<WebElement> arrayMasterRecrodTableRow = MasterRecordTable.findElements(By.tagName("tr"));

		for (int rowcount = 2; rowcount <= arrayMasterRecrodTableRow.size(); rowcount++) {

			WebElement SelectDesiredRow = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[" + rowcount + "]//td[1]"));

			String RowColValue = SelectDesiredRow.getText();

			if (RowColValue.toLowerCase().equals(strProductCode.toLowerCase().trim())) {

				SelectDesiredRow.click();

				Click_Edit_Button();
			}
		}
	}

	public void fn_search_and_delete_Product(String strProductCode) {

		DriverManager.getWebDriver().switchTo().frame(3);

		txtSearchBox.click();
		GenericMethods.fnwait(2);
		txtSearchBox.clear();
		GenericMethods.fnwait(10);
		txtSearchBox.sendKeys(strProductCode);
		GenericMethods.fnwait(10);
		imgSearchIcon.click();
		GenericMethods.fnwait(5);

		WebElement MasterRecordTable = DriverManager.getWebDriver()
				.findElement(By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']"));

		List<WebElement> arrayMasterRecrodTableRow = MasterRecordTable.findElements(By.tagName("tr"));

		for (int rowcount = 2; rowcount <= arrayMasterRecrodTableRow.size(); rowcount++) {

			WebElement SelectDesiredRow = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_ParentGrid_appGrid_DXMainTable']//tr[" + rowcount + "]//td[1]"));

			String RowColValue = SelectDesiredRow.getText();

			if (RowColValue.toLowerCase().equals(strProductCode.toLowerCase().trim())) {
				SelectDesiredRow.click();
				GenericMethods.fnwait(2);
				btnDelete.click();
				GenericMethods.fnwait(5);
				btnDelete_Confirm_Yes.click();
				GenericMethods.fnwait(10);
				break;
			}
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Verify_New_Price_Catalog_Creation_From_Excel(int StartNumber, int NoOfRecords) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();

		for (int recordCnt = StartNumber; recordCnt < (StartNumber + NoOfRecords); recordCnt++) {
			DriverManager.getWebDriver().switchTo().frame(0);

			GenericMethods.fnwait(10);

			/*if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					0) != null) {
				if (txtPriceCatalogName.isDisplayed()) {
					if (txtPriceCatalogName.isEnabled()) {

						txtPriceCatalogName.click();
						GenericMethods.fnwait(2);
						txtPriceCatalogName.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt, 0));
						GenericMethods.fnwait(5);
					} else {
						//fnWriteSteps("Fail", "PriceCatalogName field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("PriceCatalogName field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "PriceCatalogName field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("PriceCatalogName field is not displayed");
				}
			} else {
				//fnWriteSteps("Fail", "PriceCatalogName field can not be null");
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					1) != null) {
				if (lookupRoundingMethod.isDisplayed()) {
					if (lookupRoundingMethod.isEnabled()) {
						lookupRoundingMethod.click();
						GenericMethods.fnwait(5);
						lookupRoundingMethod.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt, 1));
						GenericMethods.fnwait(5);
						lookupRoundingMethod.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(2);
						lookupRoundingMethod.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(5);
					} else {
						//fnWriteSteps("Fail", "RoundingMethod field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("RoundingMethod field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "RoundingMethod field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("RoundingMethod field is not displayed");
				}
			} else {
				//fnWriteSteps("Fail", "RoundingMethod field can not be null");
			}*/

/*			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					2) != null) {
				if (txtFactor.isDisplayed()) {
					if (txtFactor.isEnabled()) {
						txtFactor.click();
						txtFactor.clear();
						txtFactor.sendKeys(ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath,
								"PriceCatalogs", recordCnt, 2));
						GenericMethods.fnwait(2);
					} else {
						//fnWriteSteps("Fail", "Factor field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("Factor field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "Factor field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("Factor field is not displayed");
				}
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					3) != null) {
				if (lookupBasePriceCatalog.isDisplayed()) {
					if (lookupBasePriceCatalog.isEnabled()) {
						lookupBasePriceCatalog.click();
						GenericMethods.fnwait(2);
						lookupBasePriceCatalog.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt, 3));
						GenericMethods.fnwait(5);
						lookupBasePriceCatalog.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(2);
						lookupBasePriceCatalog.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						//fnWriteSteps("Fail", "BasePriceCatalog field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("BasePriceCatalog field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "BasePriceCatalog field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("BasePriceCatalog field is not displayed");
				}
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					4) != null) {
				if (dteValidFrom.isDisplayed()) {
					if (dteValidFrom.isEnabled()) {
						dteValidFrom.click();
						dteValidFrom.sendKeys(String.valueOf(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt, 4)));
						GenericMethods.fnwait(2);
					} else {
						//fnWriteSteps("Fail", "ValidFrom field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("ValidFrom field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "ValidFrom field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("ValidFrom field is not displayed");
				}
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					5) != null) {
				if (dteValidTo.isDisplayed()) {
					if (dteValidTo.isEnabled()) {
						dteValidTo.click();
						dteValidTo.sendKeys(String.valueOf(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt, 5)));
						GenericMethods.fnwait(2);
					} else {
						//fnWriteSteps("Fail", "ValidTo field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("ValidTo field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "ValidTo field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("ValidTo field is not displayed");
				}
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					6) != null) {
				if (memoRemarks.isDisplayed()) {
					if (memoRemarks.isEnabled()) {
						memoRemarks.click();
						memoRemarks.sendKeys(String.valueOf(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt, 6)));
						GenericMethods.fnwait(2);
					} else {
						//fnWriteSteps("Fail", "Remarks field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("Remarks field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "Remarks field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("Remarks field is not displayed");
				}
			}*/

			/*if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					7) != null) {
				if (txtPriceCatalogCode.isDisplayed()) {
					if (txtPriceCatalogCode.isEnabled()) {
						txtPriceCatalogCode.click();
						GenericMethods.fnwait(2);
						txtPriceCatalogCode.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt, 7));
						GenericMethods.fnwait(5);
						txtPriceCatalogCode.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(1);
						txtPriceCatalogCode.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						//fnWriteSteps("Fail", "PriceCatalogCode field is not enable");
						//TakeScreenshots.fn_take_Screenshot_Web("PriceCatalogCode field is not enable");
					}
				} else {
					//fnWriteSteps("Fail", "PriceCatalogCode field is not displayed in UI");
					//TakeScreenshots.fn_take_Screenshot_Web("PriceCatalogCode field is not displayed");
				}
			} else {
				//fnWriteSteps("Fail", "PriceCatalogCode field can not be null");
			}*/

/*			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					8) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath,
						"PriceCatalogs", recordCnt, 8);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkSalesPriceCatalog.isSelected()) {
					} else {
						chkSalesPriceCatalog.click();
					}
					break;
				case "no":
					if (chkSalesPriceCatalog.isSelected()) {
						chkSalesPriceCatalog.click();
					}
					break;
				}
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath, "PriceCatalogs", recordCnt,
					9) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath,
						"PriceCatalogs", recordCnt, 9);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkPurchasePriceCataBaseTest.getLogger(getClass()).isSelected()) {
					} else {
						chkPurchasePriceCataBaseTest.getLogger(getClass()).click();
					}
					break;
				case "no":
					if (chkPurchasePriceCataBaseTest.getLogger(getClass()).isSelected()) {
						chkPurchasePriceCataBaseTest.getLogger(getClass()).click();
					}
					break;
				}
			}*/

			/*GenericMethods.fnwait(10);

			btnSave.click();
			//Click_Save_Button();
			GenericMethods.fnwait(10);*/

			btnClose.click();
			System.out.println("close button clicked");
			GenericMethods.fnwait(1);
			// Moving to parent frame
			System.out.println("ready to comeout from frame");
			DriverManager.getWebDriver().switchTo().frame(3);
			System.out.println("Cameout from frame");
		}
		// loop closed & at the end below mentioned condition will be checked
		if (btnAdd.isDisplayed()) {
			//fnWriteSteps("Pass", "Successful Price Catalog created");
		} else {
			//fnWriteSteps("Fail", "Price Catalog not created");
		}

		// Moving to parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Verify_Created_Records(int StartNumber, int NoOfRecords) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(3);

		for (int recordCnt = StartNumber; recordCnt < (StartNumber + NoOfRecords); recordCnt++) {

			fn_search_and_Select_Product(ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"PriceCatalogs", recordCnt, 0));
			GenericMethods.fnwait(15);
			Click_Edit_Button();

			if (txtPriceCatalogName.isDisplayed()) {
				if (txtPriceCatalogName.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 0))) {
					//fnWriteSteps("Pass",
						//	"For record " + recordCnt + "PriceCatalogName field value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "PriceCatalogName field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "PriceCatalogName field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("PriceCatalogName field is not displayed");
			}

			if (lookupRoundingMethod.isDisplayed()) {
				if (lookupRoundingMethod.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 1))) {
					
					//fnWriteSteps("Pass",
						//	"For record " + recordCnt + "RoundingMethod field value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "RoundingMethod field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "RoundingMethod field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("RoundingMethod field is not displayed");
			}

			if (txtFactor.isDisplayed()) {
				if (txtFactor.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 2))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Factor field value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Factor field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Factor is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Factor is not displayed");
			}

			if (lookupBasePriceCatalog.isDisplayed()) {
				if (lookupBasePriceCatalog.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 3))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "BasePriceCatalog value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "BasePriceCatalog value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "BasePriceCatalog field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("BasePriceCatalog field is not displayed");
			}

			if (dteValidFrom.isDisplayed()) {
				if (dteValidFrom.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 4))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ValidFrom value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ValidFrom value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ValidFrom field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ValidFrom field is not displayed");
			}

			if (dteValidTo.isDisplayed()) {
				if (dteValidTo.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 5))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ValidTo value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ValidTo value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ValidTo field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ValidTo field is not displayed");
			}

			if (memoRemarks.isDisplayed()) {
				if (memoRemarks.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 6))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Remarks value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Remarks value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Remarks field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Remarks field is not displayed");
			}

			if (txtPriceCatalogCode.isDisplayed()) {
				if (txtPriceCatalogCode.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 7))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "PriceCatalogCode value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "PriceCatalogCode value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "PriceCatalogCode field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("PriceCatalogCode field is not displayed");
			}

			if (chkSalesPriceCatalog.isDisplayed()) {
				if (chkSalesPriceCatalog.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 8))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "SalesPriceCatalog value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "SalesPriceCatalog value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "SalesPriceCatalog field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("SalesPriceCatalog field is not displayed");
			}

			if (chkPurchasePriceCatalog.isDisplayed()) {
				if (chkPurchasePriceCatalog.getAttribute("value").equals(ExcelUtils.fnGetExcelCellValue(
						ApplicationVariables.bOTestMasterExcelPath, "PriceCatalogs", recordCnt, 9))) {
					//fnWriteSteps("Pass",
						//	"For record " + recordCnt + "chkPurchasePriceCatalog value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "chkPurchasePriceCatalog value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "chkPurchasePriceCatalog field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("chkPurchasePriceCatalog field is not displayed");
			}
			GenericMethods.fnwait(10);
			Click_Close_Button();
			GenericMethods.fnwait(10);
		}
		// Moving to parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Entry_Page_Element_Visibility() {
		
		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();
		
		int size = DriverManager.getWebDriver().findElements(By.tagName("iframe")).size();
		System.out.println(size);
		
		DriverManager.getWebDriver().switchTo().frame(0);
		
		if(btnClose.isDisplayed()) {
			//fnWriteSteps("pass", "btnClose is displayed");
			System.out.println("btnClose is displayed");
			btnClose.click();
			GenericMethods.fnwait(10);
		}else {
			//fnWriteSteps("Fail", "btnClose is not displayed");
		}
		
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	
	
	public void fn_Search_And_Edit_Record_From_MasterData(String strSearchKeyword) {
		
		String Maintable_XPath = "//table[@id = 'body_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_Search_And_Select_Row_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1);
		
		btnEdit.click();
		GenericMethods.fnwait(5);
	}
	
	public void fn_Search_And_Delete_Record_From_MasterData(String strSearchKeyword) {
		
		String Maintable_XPath = "//table[@id = 'body_ParentGrid_appGrid_DXMainTable']";

		GenericMethods.fn_Search_And_Select_Row_From_MasterDataGrid(txtSearchBox, imgSearchIcon, strSearchKeyword,
				Maintable_XPath, 1);
		
		GenericMethods.fnwait(2);
		btnDelete.click();
		GenericMethods.fnwait(5);
		btnDelete_Confirm_Yes.click();
		GenericMethods.fnwait(10);
	}
	
	public void fn_Verify_New_PriceCatalog_Creations(String strPriceCatalogName, String strRoundingMethod,
			String strFactor, String strBasePriceCatalog, String dateValidFrom, String dateValidTo,
			String strPriceCatalogRemarks, String strPriceCatalogCode, String chkStatusSalesPriceCatalog,
			String chkStatusPurchasePriceCatalog) {

		DriverManager.getWebDriver().switchTo().frame(3);
		Click_Add_Button();
		GenericMethods.fnwait(4);
		DriverManager.getWebDriver().switchTo().frame("body_popupControl_CIF-1");
		GenericMethods.fn_SetTextBoxValue(txtPriceCatalogName, strPriceCatalogName);
		GenericMethods.fn_SetDropdownBoxValue(lookupRoundingMethod, strRoundingMethod);
		GenericMethods.fn_SetTextBoxValue(txtFactor, strFactor);
		GenericMethods.fn_SetDropdownBoxValue(lookupBasePriceCatalog, strBasePriceCatalog);
		GenericMethods.fn_SetTextBoxValue(dteValidFrom, dateValidFrom);
		GenericMethods.fn_SetTextBoxValue(dteValidTo, dateValidTo);
		GenericMethods.fn_SetTextBoxValue(memoRemarks, strPriceCatalogRemarks);
		GenericMethods.fn_SetTextBoxValue(txtPriceCatalogCode, strPriceCatalogCode);
		GenericMethods.fn_SetActionOnCheckBoxTypeField(chkSalesPriceCatalog, chkStatusSalesPriceCatalog);
		GenericMethods.fn_SetActionOnCheckBoxTypeField(chkPurchasePriceCatalog, chkStatusPurchasePriceCatalog);
		GenericMethods.fnwait(5);
		btnSave.click();
		GenericMethods.fnwait(6);
		btnClose.click();
		GenericMethods.fnwait(1);
		DriverManager.getWebDriver().switchTo().defaultContent();

	}

}
