package JBBackOffice.Masters;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import commonClass.ApplicationVariables;
import commonClass.Enumerators;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.DriverManager;

public class BackOffice_Products {

	// Page object listing - App Grid objects
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnAdd']")
	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnUpdate_CD']")
	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btnDelete']")
	WebElement btnDelete;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btn_ViewReq_CD']")
	WebElement btnProductView;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_ctl00_btn_CopyProduct_CD']")
	WebElement btnCopyProduct;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuFilters_DXI0_T']")
	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']/div[2]")
	WebElement btnMiscs;

	// EntryPageObjects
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

	// Export element
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']")
	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_T']")
	WebElement btnExportExcelAllColumns;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportExcelCurrentView;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i3_T']")
	WebElement btnExportXML;

	public BackOffice_Products() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	public void Check_Element_Enable() {

		if (btnAdd.isEnabled()) {
			// fnWriteSteps("Pass", "Add button is enable");
		} else {
			// fnWriteSteps("Fail", "Add button is not enable");
		}

		if (btnEdit.isEnabled()) {
			// fnWriteSteps("Pass", "Edit button is enable");
		} else {
			// fnWriteSteps("Fail", "Edit button is not enable");
		}

		if (btnDelete.isEnabled()) {
			// fnWriteSteps("Pass", "Delete button is enable");
		} else {
			// fnWriteSteps("Fail", "Delete button is not enable");
		}

		if (btnCopyProduct.isEnabled()) {
			// fnWriteSteps("Pass", "CopyProduct button is enable");
		} else {
			// fnWriteSteps("Fail", "CopyProduct button is not enable");
		}

		if (btnProductView.isEnabled()) {
			// fnWriteSteps("Pass", "ProductView button is enable");
		} else {
			// fnWriteSteps("Fail", "ProductView button is not enable");
		}

		if (txtSearchBox.isEnabled()) {
			// fnWriteSteps("Pass", "Search field is enable");
		} else {
			// fnWriteSteps("Fail", "Search field is not enable");
		}

		if (imgSearchIcon.isEnabled()) {
			// fnWriteSteps("Pass", "Search Button is enable");
		} else {
			// fnWriteSteps("Fail", "Search Button is not enable");
		}

		if (imgSearchCancelIcon.isEnabled()) {
			// fnWriteSteps("Pass", "Search Cancellation button is enable");
		} else {
			// fnWriteSteps("Fail", "Search Cancellation button is not enable");
		}

		if (btnRefresh.isEnabled()) {
			// fnWriteSteps("Pass", "Refresh button is enable");
		} else {
			// fnWriteSteps("Fail", "Refresh button is not enable");
		}

		if (btnSetting.isEnabled()) {
			// fnWriteSteps("Pass", "Setting button is enable");
		} else {
			// fnWriteSteps("Fail", "Setting button is not enable");
		}

		if (btnFilter.isEnabled()) {
			// fnWriteSteps("Pass", "Filter button is enable");
		} else {
			// fnWriteSteps("Fail", "Filter button is not enable");
		}

		if (btnExport.isEnabled()) {
			// fnWriteSteps("Pass", "Export button is enable");
		} else {
			// fnWriteSteps("Fail", "Export button is not enable");
		}

		if (btnMisc.isEnabled()) {
			// fnWriteSteps("Pass", "Misc button is enable");
		} else {
			// fnWriteSteps("Fail", "Misc button is not enable");
		}
	}

	public void Check_Element_Display() {
		if (btnAdd.isDisplayed()) {
			// fnWriteSteps("Pass", "Add button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Add button is not displayed on screen");
		}

		if (btnEdit.isDisplayed()) {
			// fnWriteSteps("Pass", "Edit button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Edit button is not displayed on screen");
		}

		if (btnDelete.isDisplayed()) {
			// fnWriteSteps("Pass", "Delete button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Delete button is not displayed on screen");
		}

		if (btnCopyProduct.isDisplayed()) {
			// fnWriteSteps("Pass", "CopyProduct button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "CopyProduct button is not displayed on screen");
		}

		if (btnProductView.isDisplayed()) {
			// fnWriteSteps("Pass", "ProductView button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "ProductView button is not displayed on screen");
		}

		if (txtSearchBox.isDisplayed()) {
			// fnWriteSteps("Pass", "Search field is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Search field is not displayed on screen");
		}

		if (imgSearchIcon.isDisplayed()) {
			// fnWriteSteps("Pass", "Search Button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Search Button is not displayed on screen");
		}

		if (imgSearchCancelIcon.isDisplayed()) {
			// fnWriteSteps("Pass", "Search Cancellation button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Search Cancellation button is not displayed on
			// screen");
		}

		if (btnRefresh.isDisplayed()) {
			// fnWriteSteps("Pass", "Refresh button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Refresh button is not displayed on screen");
		}

		if (btnSetting.isDisplayed()) {
			// fnWriteSteps("Pass", "Setting button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Setting button is not displayed on screen");
		}

		if (btnFilter.isDisplayed()) {
			// fnWriteSteps("Pass", "Filter button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Filter button is not displayed on screen");
		}

		if (btnExport.isDisplayed()) {
			// fnWriteSteps("Pass", "Export button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Export button is not displayed on screen");
		}

		if (btnMisc.isDisplayed()) {
			// fnWriteSteps("Pass", "Misc button is displayed on screen");
		} else {
			// fnWriteSteps("Fail", "Misc button is not displayed on screen");
		}
	}

	// Click methods
	public void Click_Add_Button() {
		if (btnAdd.isDisplayed()) {
			if (btnAdd.isEnabled()) {
				btnAdd.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", btnAdd, 20);
				if (!txtProductName.isDisplayed()) {
					// fnWriteSteps("Fail", "Add button did not work");
				}
			} else {
				// fnWriteSteps("Fail", "Add button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "Add button is not displayed");
		}
	}

	public void Click_Edit_Button() {
		if (btnEdit.isDisplayed()) {
			if (btnEdit.isEnabled()) {
				btnEdit.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", btnEdit, 20);
				if (!txtProductName.isDisplayed()) {
					// fnWriteSteps("Fail", "Edit button did not work");
				}
			} else {
				// fnWriteSteps("Fail", "Edit button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "Edit button is not displayed");
		}
	}

	public void Click_Delete_Button() {
		if (btnDelete.isDisplayed()) {
			if (btnDelete.isEnabled()) {
				btnDelete.click();
			} else {
				// fnWriteSteps("Fail", "Delete button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "Delete button is not displayed");
		}
	}

	public void Click_CopyProduct_Button() {
		if (btnCopyProduct.isDisplayed()) {
			if (btnCopyProduct.isEnabled()) {
				btnCopyProduct.click();
				GenericMethods.fn_ConditionalWaitForElement("Web", btnCopyProduct, 20);
				if (!txtProductName.isDisplayed()) {
					// fnWriteSteps("Fail", "CopyProduct button did not work");
				}
			} else {
				// fnWriteSteps("Fail", "CopyProduct button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "CopyProduct button is not displayed");
		}
	}

	public void Click_ProductView_Button() {
		if (btnProductView.isDisplayed()) {
			if (btnProductView.isEnabled()) {
				btnProductView.click();
			} else {
				// fnWriteSteps("Fail", "ProductView button is not enabled");
			}
		} else {
			// fnWriteSteps("Fail", "ProductView button is not displayed");
		}
	}

	public void Click_Search_Button() {
		if (imgSearchIcon.isDisplayed()) {
			imgSearchIcon.click();
		} else {
			// fnWriteSteps("Fail", "Search Icon is not displayed");
		}
	}

	public void Click_Cancel_Search_Button() {
		if (imgSearchCancelIcon.isDisplayed()) {
			imgSearchCancelIcon.click();
		} else {
			// fnWriteSteps("Fail", "Search cancel button is not displayed");
		}
	}

	public void Click_Refresh_Button() {
		if (btnRefresh.isDisplayed()) {
			btnRefresh.click();
		} else {
			// fnWriteSteps("Fail", "Refresh button is not displayed");
		}
	}

	public void Click_Setting_Button() {
		if (btnSetting.isDisplayed()) {
			btnSetting.click();
		} else {
			// fnWriteSteps("Fail", "Setting button is not displayed");
		}
	}

	public void Click_Filter_Button() {
		if (btnFilter.isDisplayed()) {
			btnFilter.click();
		} else {
			// fnWriteSteps("Fail", "Filter button is not displayed");
		}
	}

	public void Click_Export_Button() {
		if (btnExport.isDisplayed()) {
			btnExport.click();
		} else {
			// fnWriteSteps("Fail", "Export button is not displayed");
		}
	}

	public void Click_Misc_Button() {
		if (btnMisc.isDisplayed()) {
			btnMisc.click();
		} else {
			// fnWriteSteps("Fail", "Misc button is not displayed");
		}
	}

	public void Click_Save_Button() {
		if (btnSave.isDisplayed()) {
			btnSave.click();
		} else {
			// fnWriteSteps("Fail", "Save button is not displayed");
		}
	}

	public void Click_Close_Button() {
		if (btnClose.isDisplayed()) {
			btnClose.click();
		} else {
			// fnWriteSteps("Fail", "Close button is not displayed");
		}
	}

	public void Click_SaveandCreateNew_Button() {
		if (btnSaveandCreateNew.isDisplayed()) {
			btnSaveandCreateNew.click();
		} else {
			// fnWriteSteps("Fail", "Save & Create new button is not displayed");
		}
	}

	public void fn_search_and_Select_Product(String strProductCode) {

		// entering search keyword & getting the result
		txtSearchBox.click();
		GenericMethods.fnwait(2);
		txtSearchBox.clear();
		GenericMethods.fnwait(10);
		txtSearchBox.sendKeys(strProductCode);
		GenericMethods.fnwait(10);
		imgSearchIcon.click();

		// Wait for record to be filtered based on entered keyword
		GenericMethods.fnwait(5);

		/*
		 * // find the parent table WebElement ParentGroupTable =
		 * DriverManager.getWebDriver() .findElement(By.
		 * xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']"
		 * ));
		 * 
		 * // find the parent table row WebElement ParentGroupTableRow =
		 * DriverManager.getWebDriver().findElement( By.
		 * xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr[2]"
		 * ));
		 */

		// find the group expand button
		WebElement btnGroupRowExpand = DriverManager.getWebDriver().findElement(
				By.xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr[2]/td[1]"));

		// Perform expand event on group button
		btnGroupRowExpand.click();
		// Wait to complete the performed action
		GenericMethods.fnwait(5);

		for (int GroupRowCount = 3; GroupRowCount <= 20; GroupRowCount++) {

			// find the child row number
			WebElement ChildTableRowElement = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr["
							+ GroupRowCount + "]"));

			// find the child row number - Column number for Product code
			WebElement ChildTableRowColumnElement = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr["
							+ GroupRowCount + "]/td[3]/div[1]/div[1]"));

			String strElementtext = ChildTableRowColumnElement.getText();

			System.out.println(strElementtext);

			if (strElementtext.toLowerCase().equals(strProductCode.toLowerCase().trim())) {
				GenericMethods.fnwait(5);

				// Select the child element
				ChildTableRowElement.click();

				// Wait to complete the performed action
				GenericMethods.fnwait(5);
				break;
			}
		}
	}

	public void fn_search_and_delete_Product(String strProductCode) {

		DriverManager.getWebDriver().switchTo().frame(2);

		// entering search keyword & getting the result
		txtSearchBox.click();
		GenericMethods.fnwait(2);
		txtSearchBox.clear();
		GenericMethods.fnwait(10);
		txtSearchBox.sendKeys(strProductCode);
		GenericMethods.fnwait(10);
		imgSearchIcon.click();

		// Wait for record to be filtered based on entered keyword
		GenericMethods.fnwait(5);

		/*
		 * // find the parent table WebElement ParentGroupTable =
		 * DriverManager.getWebDriver() .findElement(By.
		 * xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']"
		 * ));
		 * 
		 * // find the parent table row WebElement ParentGroupTableRow =
		 * DriverManager.getWebDriver().findElement( By.
		 * xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr[2]"
		 * ));
		 */

		// find the group expand button
		WebElement btnGroupRowExpand = DriverManager.getWebDriver().findElement(
				By.xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr[2]/td[1]"));

		// Perform expand event on group button
		btnGroupRowExpand.click();
		// Wait to complete the performed action
		GenericMethods.fnwait(5);

		for (int GroupRowCount = 3; GroupRowCount <= 20; GroupRowCount++) {

			// find the child row number
			WebElement ChildTableRowElement = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr["
							+ GroupRowCount + "]"));

			// find the child row number - Column number for Product code
			WebElement ChildTableRowColumnElement = DriverManager.getWebDriver().findElement(
					By.xpath("//table[@id = 'body_parentCallbackPanel_ParentGrid_appGrid_DXMainTable']//tr["
							+ GroupRowCount + "]/td[3]/div[1]/div[1]"));

			String strElementtext = ChildTableRowColumnElement.getText();

			System.out.println(strElementtext);

			if (strElementtext.toLowerCase().equals(strProductCode.toLowerCase().trim())) {
				GenericMethods.fnwait(5);

				// Select the child element
				ChildTableRowElement.click();

				// Wait to complete the performed action
				GenericMethods.fnwait(5);

				// performing an action
				btnDelete.click();
				// Wait to open the delete pop-up
				GenericMethods.fnwait(5);
				// performing an action
				btnDeleteYesXpath.click();
				// Wait for record to open in edit mode
				GenericMethods.fnwait(10);

				// Wait to complete the performed action
				GenericMethods.fnwait(10);
				break;
			}
		}
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Verify_New_Product_Creation_From_Excel(int StartNumber, int NoOfRecords) {

		DriverManager.getWebDriver().switchTo().frame(2);
		for (int recordCnt = StartNumber; recordCnt < (StartNumber + NoOfRecords); recordCnt++) {

			Click_Add_Button();

			GenericMethods.fnwait(10);

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					0) != null) {
				if (lookupProductType.isDisplayed()) {
					if (lookupProductType.isEnabled()) {
						lookupProductType.clear();
						GenericMethods.fnwait(2);
						lookupProductType.click();
						GenericMethods.fnwait(2);
						lookupProductType.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 0));
						GenericMethods.fnwait(5);
						lookupProductType.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(2);
						lookupProductType.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(5);
					} else {
						// fnWriteSteps("Fail", "Product Type field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Product Type field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Product Type field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Product Type field is not
					// displayed");
				}
			} else {
				// fnWriteSteps("Fail", "Product Type field can not be null");
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					1) != null) {
				if (lookupCategory.isDisplayed()) {
					if (lookupCategory.isEnabled()) {
						lookupCategory.click();
						GenericMethods.fnwait(5);
						lookupCategory.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 1));
						GenericMethods.fnwait(5);
						lookupCategory.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(2);
						lookupCategory.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(5);
					} else {
						// fnWriteSteps("Fail", "Category field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Category field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Category field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Category field is not displayed");
				}
			} else {
				// fnWriteSteps("Fail", "Category field can not be null");
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					2) != null) {
				if (txtProductCode.isDisplayed()) {
					if (txtProductCode.isEnabled()) {
						txtProductCode.click();
						txtProductCode.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 2));
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Product code field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Product code field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Product code field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Product code field is not
					// displayed");
				}
			} else {
				// fnWriteSteps("Fail", "Product code field can not be null");
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					3) != null) {
				if (txtProductName.isDisplayed()) {
					if (txtProductName.isEnabled()) {
						txtProductName.click();
						txtProductName.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 3));
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Product name field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Product name field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Product name field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Product name field is not
					// displayed");
				}
			} else {
				// fnWriteSteps("Fail", "Product name field can not be null");
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					4) != null) {
				if (lookupUnit.isDisplayed()) {
					if (lookupUnit.isEnabled()) {
						lookupUnit.click();
						GenericMethods.fnwait(2);
						lookupUnit.sendKeys(ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
								"Products", recordCnt, 4));
						GenericMethods.fnwait(5);
						lookupUnit.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(2);
						lookupUnit.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Unit field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Unit field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Unit field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Unit field is not displayed");
				}
			} else {
				// fnWriteSteps("Fail", "Unit field can not be null");
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					5) != null) {
				if (txtDefaultPrice.isDisplayed()) {
					if (txtDefaultPrice.isEnabled()) {
						txtDefaultPrice.click();
						txtDefaultPrice.sendKeys(String.valueOf(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 5)));
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Default Price field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Default Price field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Default Price field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Default Price field is not
					// displayed");
				}
			} else {
				// fnWriteSteps("Fail", "Default Price field can not be null");
			}

			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					6) != null) {
				if (lookupTaxGroup.isDisplayed()) {
					if (lookupTaxGroup.isEnabled()) {
						lookupTaxGroup.click();
						GenericMethods.fnwait(2);
						lookupTaxGroup.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 6));
						GenericMethods.fnwait(5);
						lookupTaxGroup.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(1);
						lookupTaxGroup.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Tax group field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Tax group field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Tax group field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Tax group field is not displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(txtUPCGS1EAN);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					7) != null) {
				if (txtUPCGS1EAN.isDisplayed()) {
					if (txtUPCGS1EAN.isEnabled()) {
						// txtUPCGS1EAN.click();
						txtUPCGS1EAN.sendKeys(String
								.valueOf(ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
										"Products", recordCnt, 7).toString()));
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "UPCGS1EAN field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("UPCGS1EAN field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "UPCGS1EAN field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("UPCGS1EAN field is not displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(txtHSNCode);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					8) != null) {
				if (txtHSNCode.isDisplayed()) {
					if (txtHSNCode.isEnabled()) {
						txtHSNCode.click();
						txtHSNCode.sendKeys(String
								.valueOf(ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
										"Products", recordCnt, 8).toString()));
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "HSNCode field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("HSNCode field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "HSNCode field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("HSNCode field is not displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(lookupParentProductCode);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					9) != null) {
				if (lookupParentProductCode.isDisplayed()) {
					if (lookupParentProductCode.isEnabled()) {
						lookupParentProductCode.click();
						GenericMethods.fnwait(2);
						lookupParentProductCode.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 9));
						GenericMethods.fnwait(5);
						lookupParentProductCode.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(1);
						lookupParentProductCode.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Parent Product Code field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Parent Product Code field is not
						// enable");
					}
				} else {
					// fnWriteSteps("Fail", "Parent Product Code field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Parent Product Code field is not
					// displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(lookupDepartment);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					10) != null) {
				if (lookupDepartment.isDisplayed()) {
					if (lookupDepartment.isEnabled()) {
						lookupDepartment.click();
						GenericMethods.fnwait(2);
						lookupDepartment.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 10));
						GenericMethods.fnwait(5);
						lookupDepartment.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(1);
						lookupDepartment.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Department field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Department field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Department field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Department field is not displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(lookupBrand);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					11) != null) {
				if (lookupBrand.isDisplayed()) {
					if (lookupBrand.isEnabled()) {
						lookupBrand.click();
						GenericMethods.fnwait(2);
						lookupBrand.sendKeys(ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
								"Products", recordCnt, 11));
						GenericMethods.fnwait(5);
						lookupBrand.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(1);
						lookupBrand.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Brand field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Brand field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Brand field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Brand field is not displayed");
				}
			}

			/*
			 * GenericMethods.fn_Scroll_Web_Page(comboModeOfTransport); if
			 * (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.BOTestMasterExcelPath,
			 * "Products", recordCnt, 12) != null) { if (comboModeOfTransport.isDisplayed())
			 * { if (comboModeOfTransport.isEnabled()) { comboModeOfTransport.click();
			 * GenericMethods.fnwait(2);
			 * comboModeOfTransport.sendKeys(ExcelUtils.fnGetExcelCellValue(
			 * ApplicationVariables.BOTestMasterExcelPath, "Products", recordCnt, 12));
			 * GenericMethods.fnwait(5); comboModeOfTransport.sendKeys(Keys.ARROW_DOWN);
			 * GenericMethods.fnwait(1); comboModeOfTransport.sendKeys(Keys.RETURN);
			 * GenericMethods.fnwait(5); } else { //fnWriteSteps("Fail",
			 * "Mode Of Transport field is not enable"); //TakeScreenshots.
			 * fn_take_Screenshot_Web("Mode Of Transport field is not enable"); } } else {
			 * //fnWriteSteps("Fail", "Mode Of Transport field is not displayed in UI");
			 * //TakeScreenshots.
			 * fn_take_Screenshot_Web("Mode Of Transport field is not displayed"); } }
			 */

			GenericMethods.fn_Scroll_Web_Page(memoDescription);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					13) != null) {
				if (memoDescription.isDisplayed()) {
					if (memoDescription.isEnabled()) {
						memoDescription.click();
						memoDescription.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 13));
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "Description field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("Description field is not enable");
					}
				} else {
					// fnWriteSteps("Fail", "Description field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("Description field is not displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(lookupProcurementMethod);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					14) != null) {
				if (lookupProcurementMethod.isDisplayed()) {
					if (lookupProcurementMethod.isEnabled()) {
						lookupProcurementMethod.clear();
						GenericMethods.fnwait(2);
						lookupProcurementMethod.click();
						GenericMethods.fnwait(2);
						lookupProcurementMethod.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 14));
						GenericMethods.fnwait(5);
						lookupProcurementMethod.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(1);
						lookupProcurementMethod.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "ProcurementMethod field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("ProcurementMethod field is not
						// enable");
					}
				} else {
					// fnWriteSteps("Fail", "ProcurementMethod field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("ProcurementMethod field is not
					// displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(lookupValuationMethod);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					15) != null) {
				if (lookupValuationMethod.isDisplayed()) {
					if (lookupValuationMethod.isEnabled()) {
						lookupValuationMethod.clear();
						GenericMethods.fnwait(2);
						lookupValuationMethod.click();
						GenericMethods.fnwait(2);
						lookupValuationMethod.sendKeys(ExcelUtils.fnGetExcelCellValue(
								ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 15));
						GenericMethods.fnwait(5);
						lookupValuationMethod.sendKeys(Keys.ARROW_DOWN);
						GenericMethods.fnwait(1);
						lookupValuationMethod.sendKeys(Keys.RETURN);
						GenericMethods.fnwait(2);
					} else {
						// fnWriteSteps("Fail", "ValuationMethod field is not enable");
						// TakeScreenshots.fn_take_Screenshot_Web("ValuationMethod field is not
						// enable");
					}
				} else {
					// fnWriteSteps("Fail", "ValuationMethod field is not displayed in UI");
					// TakeScreenshots.fn_take_Screenshot_Web("ValuationMethod field is not
					// displayed");
				}
			}

			GenericMethods.fn_Scroll_Web_Page(chkAllowNegativeStock);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					16) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products",
						recordCnt, 16);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkAllowNegativeStock.isSelected()) {
					} else {
						chkAllowNegativeStock.click();
					}
					break;
				case "no":
					if (chkAllowNegativeStock.isSelected()) {
						chkAllowNegativeStock.click();
					}
					break;
				}
			}

			GenericMethods.fn_Scroll_Web_Page(chkPurchaseItems);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					17) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products",
						recordCnt, 17);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkPurchaseItems.isSelected()) {
					} else {
						chkPurchaseItems.click();
					}
					break;
				case "no":
					if (chkPurchaseItems.isSelected()) {
						chkPurchaseItems.click();
					}
					break;
				}
			}

			GenericMethods.fn_Scroll_Web_Page(chkSalesItems);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					18) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products",
						recordCnt, 18);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkSalesItems.isSelected()) {
					} else {
						chkSalesItems.click();
					}
					break;
				case "no":
					if (chkSalesItems.isSelected()) {
						chkSalesItems.click();
					}
					break;
				}
			}

			GenericMethods.fn_Scroll_Web_Page(chkReturnAllowed);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					19) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products",
						recordCnt, 19);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkReturnAllowed.isSelected()) {
					} else {
						chkReturnAllowed.click();
					}
					break;
				case "no":
					if (chkReturnAllowed.isSelected()) {
						chkReturnAllowed.click();
					}
					break;
				}
			}

			GenericMethods.fn_Scroll_Web_Page(chkActive);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					20) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products",
						recordCnt, 20);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkActive.isSelected()) {
					} else {
						chkActive.click();
					}
					break;
				case "no":
					if (chkActive.isSelected()) {
						chkActive.click();
					}
					break;
				}
			}

			GenericMethods.fn_Scroll_Web_Page(chkApplicableForAllBranch);
			if (ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt,
					21) != null) {
				String chkValue = ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products",
						recordCnt, 21);
				switch (chkValue.toLowerCase().trim()) {
				case "yes":
					if (chkApplicableForAllBranch.isSelected()) {
					} else {
						chkApplicableForAllBranch.click();
					}
					break;
				case "no":
					if (chkApplicableForAllBranch.isSelected()) {
						chkApplicableForAllBranch.click();
					}
					break;
				}
			}

			GenericMethods.fnwait(10);

			Click_Save_Button();

			GenericMethods.fnwait(10);

			Click_Close_Button();

			GenericMethods.fnwait(10);

		}
		// loop closed & at the end below mentioned condition will be checked
		if (btnAdd.isDisplayed()) {
			// fnWriteSteps("Pass", "Successful Product created");
		} else {
			// fnWriteSteps("Fail", "Product not created");
		}
		// Moving to parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Verify_Created_Records(int StartNumber, int NoOfRecords) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(2);

		for (int recordCnt = StartNumber; recordCnt < (StartNumber + NoOfRecords); recordCnt++) {

			fn_search_and_Select_Product(ExcelUtils.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath,
					"Products", recordCnt, 3));
			GenericMethods.fnwait(15);
			Click_Edit_Button();

			if (lookupProductType.isDisplayed()) {
				if (lookupProductType.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 0))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Product Type field value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Product Type field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Product Type field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Product Type field is not displayed");
			}

			if (lookupCategory.isDisplayed()) {
				if (lookupCategory.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 1))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Category field value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Category field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Category field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Category field is not displayed");
			}

			if (txtProductCode.isDisplayed()) {
				if (txtProductCode.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 2))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Product Code field value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Product Code field value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Product Code is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Product Code is not displayed");
			}

			if (txtProductName.isDisplayed()) {
				if (txtProductName.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 3))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ProductName value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ProductName value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ProductName field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ProductName field is not displayed");
			}

			if (lookupUnit.isDisplayed()) {
				if (lookupUnit.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 4))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Unit value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Unit value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Unit field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Unit field is not displayed");
			}

			if (txtDefaultPrice.isDisplayed()) {
				if (txtDefaultPrice.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 5))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "DefaultPrice value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "DefaultPrice value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "DefaultPrice field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("DefaultPrice field is not displayed");
			}

			if (lookupTaxGroup.isDisplayed()) {
				if (lookupTaxGroup.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 6))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "TaxGroup value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "TaxGroup value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "TaxGroup field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("TaxGroup field is not displayed");
			}

			if (txtUPCGS1EAN.isDisplayed()) {
				if (txtUPCGS1EAN.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 7))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "UPCGS1EAN value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "UPCGS1EAN value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "UPCGS1EAN field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("UPCGS1EAN field is not displayed");
			}

			if (txtHSNCode.isDisplayed()) {
				if (txtHSNCode.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 8))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "HSNCode value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "HSNCode value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "HSNCode field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("HSNCode field is not displayed");
			}

			if (lookupParentProductCode.isDisplayed()) {
				if (lookupParentProductCode.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 9))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ParentProductCode value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ParentProductCode value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ParentProductCode field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ParentProductCode field is not displayed");
			}

			if (lookupDepartment.isDisplayed()) {
				if (lookupDepartment.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 10))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Department value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Department value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Department field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Department field is not displayed");
			}

			if (lookupBrand.isDisplayed()) {
				if (lookupBrand.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 11))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Brand value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Brand value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Brand field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Brand field is not displayed");
			}

			if (comboModeOfTransport.isDisplayed()) {
				if (comboModeOfTransport.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 12))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ModeOfTransport value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ModeOfTransport value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ModeOfTransport field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ModeOfTransport field is not displayed");
			}

			if (memoDescription.isDisplayed()) {
				if (memoDescription.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 13))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Description value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Description value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Description field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Description field is not displayed");
			}

			if (lookupProcurementMethod.isDisplayed()) {
				if (lookupProcurementMethod.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 14))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ProcurementMethod value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ProcurementMethod value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ProcurementMethod field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ProcurementMethod field is not displayed");
			}

			if (lookupValuationMethod.isDisplayed()) {
				if (lookupValuationMethod.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 15))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ValuationMethod value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ValuationMethod value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ValuationMethod field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ValuationMethod field is not displayed");
			}

			if (chkAllowNegativeStock.isDisplayed()) {
				if (chkAllowNegativeStock.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 16))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "AllowNegativeStock value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "AllowNegativeStock value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "AllowNegativeStock field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("AllowNegativeStock field is not displayed");
			}

			if (chkPurchaseItems.isDisplayed()) {
				if (chkPurchaseItems.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 17))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "PurchaseItems value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "PurchaseItems value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "PurchaseItems field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("PurchaseItems field is not displayed");
			}

			if (chkSalesItems.isDisplayed()) {
				if (chkSalesItems.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 18))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "SalesItems value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "SalesItems value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "SalesItems field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("SalesItems field is not displayed");
			}

			if (chkReturnAllowed.isDisplayed()) {
				if (chkReturnAllowed.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 19))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "ReturnAllowed value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ReturnAllowed value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ReturnAllowed field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ReturnAllowed field is not displayed");
			}

			if (chkActive.isDisplayed()) {
				if (chkActive.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 20))) {
					//fnWriteSteps("Pass", "For record " + recordCnt + "Active value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "Active value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "Active field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("Active field is not displayed");
			}

			if (chkApplicableForAllBranch.isDisplayed()) {
				if (chkApplicableForAllBranch.getAttribute("value").equals(ExcelUtils
						.fnGetExcelCellValue(ApplicationVariables.bOTestMasterExcelPath, "Products", recordCnt, 21))) {
					//fnWriteSteps("Pass",
						//	"For record " + recordCnt + "ApplicableForAllBranch value is saved successfully");
					//TakeScreenshots.fn_take_Screenshot_Web("Value saved successfully");
				} else {
					//fnWriteSteps("Fail", "For record " + recordCnt + "ApplicableForAllBranch value is not saved");
					//TakeScreenshots.fn_take_Screenshot_Web("Value didn't save successfully");
				}
			} else {
				//fnWriteSteps("Fail", "ApplicableForAllBranch field is not displayed on screen");
				//TakeScreenshots.fn_take_Screenshot_Web("ApplicableForAllBranch field is not displayed");
			}

			GenericMethods.fnwait(10);
			Click_Close_Button();
			GenericMethods.fnwait(10);
		}
		// Moving to parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();

	}

	public void fn_edit_record(String strProductCode, String strFieldName, String strNewValue) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(2);

		fn_search_and_Select_Product(strProductCode);

		switch (strFieldName.toLowerCase().trim()) {
		case "product type":
			if (lookupProductType.isDisplayed()) {
				if (lookupProductType.isEnabled()) {
					lookupProductType.clear();
					GenericMethods.fnwait(2);
					lookupProductType.click();
					GenericMethods.fnwait(2);
					lookupProductType.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupProductType.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(2);
					lookupProductType.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(5);
					GenericMethods.fn_WebElement_Highlight("Web", lookupProductType);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "ProductType field is not enabled.");
					// TakeScreenshots.fn_take_Screenshot_Web("ProductType field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "ProductType field is not displayed.");
				// TakeScreenshots.fn_take_Screenshot_Web("ProductType field is not displayed");
			}
			break;
		case "category":
			if (lookupCategory.isDisplayed()) {
				if (lookupCategory.isEnabled()) {
					lookupCategory.click();
					GenericMethods.fnwait(5);
					lookupCategory.clear();
					GenericMethods.fnwait(5);
					lookupCategory.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupCategory.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(2);
					lookupCategory.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(5);
					GenericMethods.fn_WebElement_Highlight("Web", lookupCategory);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "Category field is not enabled.");
					// TakeScreenshots.fn_take_Screenshot_Web("Category field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "Category field is not displayed");
				// TakeScreenshots.fn_take_Screenshot_Web("Category field is not displayed");
			}
			break;
		case "product code":
			if (txtProductCode.isDisplayed()) {
				if (txtProductCode.isEnabled()) {
					txtProductCode.click();
					txtProductCode.clear();
					txtProductCode.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", txtProductCode);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "ProductCode field is not enabled.");
					// TakeScreenshots.fn_take_Screenshot_Web("ProductCode field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "ProductCode field is not displayed on UI.");
				// TakeScreenshots.fn_take_Screenshot_Web("ProductCode field is not displayed in
				// UI");
			}
			break;
		case "product name":
			if (txtProductName.isDisplayed()) {
				if (txtProductName.isEnabled()) {
					txtProductName.click();
					txtProductName.clear();
					txtProductName.sendKeys(strNewValue.trim());
					GenericMethods.fn_WebElement_Highlight("Web", txtProductName);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "ProductName field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("ProductName field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "ProductName field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("ProductName field is not displayed in
				// UI");
			}
			break;
		case "unit":
			if (lookupUnit.isDisplayed()) {
				if (lookupUnit.isEnabled()) {
					lookupUnit.click();
					GenericMethods.fnwait(2);
					lookupUnit.clear();
					GenericMethods.fnwait(2);
					lookupUnit.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupUnit.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(2);
					lookupUnit.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", lookupUnit);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "Unit field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("Unit field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "Unit field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("Unit field is not displayed in UI");
			}
			break;
		case "default price":
			if (txtDefaultPrice.isDisplayed()) {
				if (txtDefaultPrice.isEnabled()) {
					txtDefaultPrice.click();
					txtDefaultPrice.clear();
					txtDefaultPrice.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", txtDefaultPrice);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "DefaultPrice field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("DefaultPrice field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "DefaultPrice field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("DefaultPrice field is not displayed
				// in UI");
			}
			break;
		case "taxgroup":
			if (lookupTaxGroup.isDisplayed()) {
				if (lookupTaxGroup.isEnabled()) {
					lookupTaxGroup.click();
					GenericMethods.fnwait(2);
					lookupTaxGroup.clear();
					GenericMethods.fnwait(2);
					lookupTaxGroup.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupTaxGroup.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupTaxGroup.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", lookupTaxGroup);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "TaxGroup field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("TaxGroup field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "TaxGroup field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("TaxGroup field is not displayed in
				// UI");
			}
			break;
		case "upcgs1ean":
			if (txtUPCGS1EAN.isDisplayed()) {
				if (txtUPCGS1EAN.isEnabled()) {
					txtUPCGS1EAN.click();
					txtUPCGS1EAN.clear();
					txtUPCGS1EAN.sendKeys(strNewValue.trim());
					GenericMethods.fn_WebElement_Highlight("Web", txtUPCGS1EAN);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "UPCGS1EAN field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("UPCGS1EAN field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "UPCGS1EAN field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("UPCGS1EAN field is not displayed in
				// UI");
			}
			break;
		case "hsn code":
			if (txtHSNCode.isDisplayed()) {
				if (txtHSNCode.isEnabled()) {
					txtHSNCode.click();
					txtHSNCode.clear();
					txtHSNCode.sendKeys(strNewValue.trim());
					GenericMethods.fn_WebElement_Highlight("Web", txtHSNCode);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "HSNCode field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("HSNCode field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "HSNCode field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("HSNCode field is not displayed in
				// UI");
			}
			break;
		case "parent product code":
			if (lookupParentProductCode.isDisplayed()) {
				if (lookupParentProductCode.isEnabled()) {
					lookupParentProductCode.click();
					GenericMethods.fnwait(2);
					lookupParentProductCode.clear();
					GenericMethods.fnwait(2);
					lookupParentProductCode.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupParentProductCode.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupParentProductCode.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", lookupParentProductCode);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "ParentProductCode field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("ParentProductCode field is not
					// enable");
				}
			} else {
				// fnWriteSteps("Fail", "ParentProductCode field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("ParentProductCode field is not
				// displayed in UI");
			}
			break;
		case "department":
			if (lookupDepartment.isDisplayed()) {
				if (lookupDepartment.isEnabled()) {
					lookupDepartment.click();
					GenericMethods.fnwait(2);
					lookupDepartment.clear();
					GenericMethods.fnwait(2);
					lookupDepartment.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupDepartment.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupDepartment.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", lookupDepartment);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "Department field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("Department field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "Department field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("Department field is not displayed in
				// UI");
			}
			break;
		case "brand":
			if (lookupBrand.isDisplayed()) {
				if (lookupBrand.isEnabled()) {
					lookupBrand.click();
					GenericMethods.fnwait(2);
					lookupBrand.clear();
					GenericMethods.fnwait(2);
					lookupBrand.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupBrand.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupBrand.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", lookupBrand);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "Brand field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("Brand field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "Brand field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("Brand field is not displayed in UI");
			}
			break;
		case "mode of transport":
			if (comboModeOfTransport.isDisplayed()) {
				if (comboModeOfTransport.isEnabled()) {
					comboModeOfTransport.click();
					GenericMethods.fnwait(2);
					comboModeOfTransport.clear();
					GenericMethods.fnwait(2);
					comboModeOfTransport.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					comboModeOfTransport.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					comboModeOfTransport.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(5);
					GenericMethods.fn_WebElement_Highlight("Web", comboModeOfTransport);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "ModeOfTransport field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("ModeOfTransport field is not
					// enable");
				}
			} else {
				// fnWriteSteps("Fail", "ModeOfTransport field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("ModeOfTransport field is not
				// displayed in UI");
			}
			break;
		case "description":
			if (memoDescription.isDisplayed()) {
				if (memoDescription.isEnabled()) {
					memoDescription.click();
					memoDescription.clear();
					memoDescription.sendKeys(strNewValue.trim());
					GenericMethods.fn_WebElement_Highlight("Web", memoDescription);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "Description field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("Description field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "Description field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("Description field is not displayed in
				// UI");
			}
			break;
		case "procurement method":
			if (lookupProcurementMethod.isDisplayed()) {
				if (lookupProcurementMethod.isEnabled()) {
					lookupProcurementMethod.clear();
					GenericMethods.fnwait(2);
					lookupProcurementMethod.click();
					GenericMethods.fnwait(2);
					lookupProcurementMethod.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupProcurementMethod.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupProcurementMethod.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", lookupProcurementMethod);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "ProcurementMethod field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("ProcurementMethod field is not
					// enable");
				}
			} else {
				// fnWriteSteps("Fail", "ProcurementMethod field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("ProcurementMethod field is not
				// displayed in UI");
			}
			break;
		case "valuation method":
			if (lookupValuationMethod.isDisplayed()) {
				if (lookupValuationMethod.isEnabled()) {
					lookupValuationMethod.clear();
					GenericMethods.fnwait(2);
					lookupValuationMethod.click();
					GenericMethods.fnwait(2);
					lookupValuationMethod.sendKeys(strNewValue.trim());
					GenericMethods.fnwait(5);
					lookupValuationMethod.sendKeys(Keys.ARROW_DOWN);
					GenericMethods.fnwait(1);
					lookupValuationMethod.sendKeys(Keys.RETURN);
					GenericMethods.fnwait(2);
					GenericMethods.fn_WebElement_Highlight("Web", lookupValuationMethod);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "ValuationMethod field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("ValuationMethod field is not
					// enable");
				}
			} else {
				// fnWriteSteps("Fail", "ValuationMethod field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("ValuationMethod field is not
				// displayed in UI");
			}
			break;
		case "allow negative stock":
			if (chkAllowNegativeStock.isDisplayed()) {
				if (chkAllowNegativeStock.isEnabled()) {
					switch (strNewValue.trim().toLowerCase()) {
					case "yes":
						if (chkAllowNegativeStock.isSelected()) {
							GenericMethods.DoubleClickAction("Web", chkAllowNegativeStock);
						} else {
							chkAllowNegativeStock.click();
						}
					case "no":
						if (chkAllowNegativeStock.isSelected()) {
							chkAllowNegativeStock.click();
						} else {
							GenericMethods.DoubleClickAction("Web", chkAllowNegativeStock);
						}
					}
					GenericMethods.fn_WebElement_Highlight("Web", chkAllowNegativeStock);
					GenericMethods.fnwait(2);
				} else {
					// fnWriteSteps("Fail", "AllowNegativeStock field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("AllowNegativeStock field is not
					// enable");
				}
			} else {
				// fnWriteSteps("Fail", "AllowNegativeStock field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("AllowNegativeStock field is not
				// displayed in UI");
			}
			break;
		case "purchase item":
			if (chkPurchaseItems.isDisplayed()) {
				if (chkPurchaseItems.isEnabled()) {
					switch (strNewValue.trim().toLowerCase()) {
					case "yes":
						if (chkPurchaseItems.isSelected()) {
							GenericMethods.DoubleClickAction("Web", chkPurchaseItems);
						} else {
							chkPurchaseItems.click();
						}
					case "no":
						if (chkPurchaseItems.isSelected()) {
							chkPurchaseItems.click();
						} else {
							GenericMethods.DoubleClickAction("Web", chkPurchaseItems);
						}
						GenericMethods.fn_WebElement_Highlight("Web", chkPurchaseItems);
						GenericMethods.fnwait(2);
					}
				} else {
					// fnWriteSteps("Fail", "PurchaseItems field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("PurchaseItems field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "PurchaseItems field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("PurchaseItems field is not displayed
				// in UI");
			}
			break;
		case "sales item":
			if (chkSalesItems.isDisplayed()) {
				if (chkSalesItems.isEnabled()) {
					switch (strNewValue.trim().toLowerCase()) {
					case "yes":
						if (chkSalesItems.isSelected()) {
							GenericMethods.DoubleClickAction("Web", chkSalesItems);
						} else {
							chkSalesItems.click();
						}
					case "no":
						if (chkSalesItems.isSelected()) {
							chkSalesItems.click();
						} else {
							GenericMethods.DoubleClickAction("Web", chkSalesItems);
						}
						GenericMethods.fn_WebElement_Highlight("Web", chkSalesItems);
						GenericMethods.fnwait(2);
					}
				} else {
					// fnWriteSteps("Fail", "SalesItems field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("SalesItems field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "SalesItems field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("SalesItems field is not displayed in
				// UI");
			}
			break;
		case "return allowed":
			if (chkReturnAllowed.isDisplayed()) {
				if (chkReturnAllowed.isEnabled()) {
					switch (strNewValue.trim().toLowerCase()) {
					case "yes":
						if (chkReturnAllowed.isSelected()) {
							GenericMethods.DoubleClickAction("Web", chkReturnAllowed);
						} else {
							chkReturnAllowed.click();
						}
					case "no":
						if (chkReturnAllowed.isSelected()) {
							chkReturnAllowed.click();
						} else {
							GenericMethods.DoubleClickAction("Web", chkReturnAllowed);
						}
						GenericMethods.fn_WebElement_Highlight("Web", chkReturnAllowed);
						GenericMethods.fnwait(2);
					}
				} else {
					// fnWriteSteps("Fail", "ReturnAllowed field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("ReturnAllowed field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "ReturnAllowed field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("ReturnAllowed field is not displayed
				// in UI");
			}
			break;
		case "active":
			if (chkActive.isDisplayed()) {
				if (chkActive.isEnabled()) {
					switch (strNewValue.trim().toLowerCase()) {
					case "yes":
						if (chkActive.isSelected()) {
							GenericMethods.DoubleClickAction("Web", chkActive);
						} else {
							chkActive.click();
						}
					case "no":
						if (chkActive.isSelected()) {
							chkActive.click();
						} else {
							GenericMethods.DoubleClickAction("Web", chkActive);
						}
						GenericMethods.fn_WebElement_Highlight("Web", chkActive);
						GenericMethods.fnwait(2);
					}
				} else {
					// fnWriteSteps("Fail", "Active field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("Active field is not enable");
				}
			} else {
				// fnWriteSteps("Fail", "Active field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("Active field is not displayed in
				// UI");
			}
			break;
		case "applicable for all branch":
			if (chkApplicableForAllBranch.isDisplayed()) {
				if (chkApplicableForAllBranch.isEnabled()) {
					switch (strNewValue.trim().toLowerCase()) {
					case "yes":
						if (chkApplicableForAllBranch.isSelected()) {
							GenericMethods.DoubleClickAction("Web", chkApplicableForAllBranch);
						} else {
							chkApplicableForAllBranch.click();
						}
					case "no":
						if (chkApplicableForAllBranch.isSelected()) {
							chkApplicableForAllBranch.click();
						} else {
							GenericMethods.DoubleClickAction("Web", chkApplicableForAllBranch);
						}
						GenericMethods.fn_WebElement_Highlight("Web", chkApplicableForAllBranch);
						GenericMethods.fnwait(2);
					}
				} else {
					// fnWriteSteps("Fail", "ApplicableForAllBranch field is not Enabled");
					// TakeScreenshots.fn_take_Screenshot_Web("ApplicableForAllBranch field is not
					// enable");
				}
			} else {
				// fnWriteSteps("Fail", "ApplicableForAllBranch field is not displayed in UI");
				// TakeScreenshots.fn_take_Screenshot_Web("ApplicableForAllBranch field is not
				// displayed in UI");
			}
			break;

		}
		// TakeScreenshots.fn_take_Screenshot_Web("Successfully done. Field name is " +
		// strFieldName);
		Click_Save_Button();
		GenericMethods.fnwait(10);
		Click_Close_Button();
		GenericMethods.fnwait(10);

		if (btnAdd.isDisplayed()) {
			// fnWriteSteps("Pass", "Record successfully edited");
		} else {
			// fnWriteSteps("Fail", "Record not successfully edited");
			// TakeScreenshots.fn_take_Screenshot_Web("Edit product details not
			// successful.");
		}

		// Moving to Parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_verify_edit_record_saved_or_not(String strProductCode, String strFieldName, String strNewValue) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(2);

		fn_search_and_Select_Product(strProductCode);
		Click_Edit_Button();

		switch (strFieldName.toLowerCase().trim()) {
		case "product type":
			if (lookupProductType.isDisplayed()) {
				if (lookupProductType.isEnabled()) {
					if (lookupProductType.getAttribute("value").toLowerCase()
							.equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupProductType);
						//fnWriteSteps("Pass", "ProductType field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "ProductType field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "ProductType field is not enabled.");
					//TakeScreenshots.fn_take_Screenshot_Web("ProductType field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "ProductType field is not displayed on UI.");
				//TakeScreenshots.fn_take_Screenshot_Web("ProductType field is not displayed in UI");
			}
			break;
		case "category":
			if (lookupCategory.isDisplayed()) {
				if (lookupCategory.isEnabled()) {
					if (lookupCategory.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupCategory);
						//fnWriteSteps("Pass", "Category field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "Category field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "Category field is not enabled.");
					//TakeScreenshots.fn_take_Screenshot_Web("Category field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "Manufacturer field is not displayed on UI.");
				//TakeScreenshots.fn_take_Screenshot_Web("Manufacturer field is not displayed in UI");
			}
			break;
		case "product code":
			if (txtProductCode.isDisplayed()) {
				if (txtProductCode.isEnabled()) {
					if (txtProductCode.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", txtProductCode);
						//fnWriteSteps("Pass", "ProductCode field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "ProductCode field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "ProductCode field is not enabled.");
					//TakeScreenshots.fn_take_Screenshot_Web("ProductCode field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "ProductCode field is not displayed on UI.");
				//TakeScreenshots.fn_take_Screenshot_Web("ProductCode field is not displayed in UI");
			}
			break;
		case "product name":
			if (txtProductName.isDisplayed()) {
				if (txtProductName.isEnabled()) {
					if (txtProductName.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", txtProductName);
						//fnWriteSteps("Pass", "ProductName field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "ProductName field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "ProductName field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("ProductName field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "ProductName field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("ProductName field is not displayed in UI");
			}
			break;
		case "unit":
			if (lookupUnit.isDisplayed()) {
				if (lookupUnit.isEnabled()) {
					if (lookupUnit.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupUnit);
						//fnWriteSteps("Pass", "Unit field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "Unit field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "Unit field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("Unit field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "Unit field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("Unit field is not displayed in UI");
			}
			break;
		case "default price":
			if (txtDefaultPrice.isDisplayed()) {
				if (txtDefaultPrice.isEnabled()) {
					if (txtDefaultPrice.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", txtDefaultPrice);
						//fnWriteSteps("Pass", "DefaultPrice field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
						//		"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "DefaultPrice field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "DefaultPrice field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("DefaultPrice field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "DefaultPrice field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("DefaultPrice field is not displayed in UI");
			}
			break;
		case "taxgroup":
			if (lookupTaxGroup.isDisplayed()) {
				if (lookupTaxGroup.isEnabled()) {
					if (lookupTaxGroup.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupTaxGroup);
						//fnWriteSteps("Pass", "TaxGroup field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "TaxGroup field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "TaxGroup field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("TaxGroup field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "TaxGroup field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("TaxGroup field is not displayed in UI");
			}
			break;
		case "upcgs1ean":
			if (txtUPCGS1EAN.isDisplayed()) {
				if (txtUPCGS1EAN.isEnabled()) {
					if (txtUPCGS1EAN.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", txtUPCGS1EAN);
						//fnWriteSteps("Pass", "UPCGS1EAN field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "UPCGS1EAN field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "UPCGS1EAN field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("UPCGS1EAN field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "UPCGS1EAN field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("UPCGS1EAN field is not displayed in UI");
			}
			break;
		case "hsn code":
			if (txtHSNCode.isDisplayed()) {
				if (txtHSNCode.isEnabled()) {
					if (txtHSNCode.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", txtHSNCode);
						//fnWriteSteps("Pass", "HSNCode field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "HSNCode field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "HSNCode field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("HSNCode field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "HSNCode field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("HSNCode field is not displayed in UI");
			}
			break;
		case "parent product code":
			if (lookupParentProductCode.isDisplayed()) {
				if (lookupParentProductCode.isEnabled()) {
					if (lookupParentProductCode.getAttribute("value").toLowerCase()
							.equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupParentProductCode);
						//fnWriteSteps("Pass", "ParentProductCode field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "ParentProductCode field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "ParentProductCode field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("ParentProductCode field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "ParentProductCode field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("ParentProductCode field is not displayed in UI");
			}
			break;
		case "department":
			if (lookupDepartment.isDisplayed()) {
				if (lookupDepartment.isEnabled()) {
					if (lookupDepartment.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupDepartment);
						//fnWriteSteps("Pass", "Department field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "Department field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "Department field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("Department field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "Department field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("Department field is not displayed in UI");
			}
			break;
		case "brand":
			if (lookupBrand.isDisplayed()) {
				if (lookupBrand.isEnabled()) {
					if (lookupBrand.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupBrand);
						//fnWriteSteps("Pass", "Brand field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "Brand field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "Brand field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("Brand field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "Brand field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("Brand field is not displayed in UI");
			}
			break;
		case "mode of transport":
			if (comboModeOfTransport.isDisplayed()) {
				if (comboModeOfTransport.isEnabled()) {
					if (comboModeOfTransport.getAttribute("value").toLowerCase()
							.equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", comboModeOfTransport);
						//fnWriteSteps("Pass", "ModeOfTransport field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "ModeOfTransport field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "ModeOfTransport field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("ModeOfTransport field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "ModeOfTransport field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("ModeOfTransport field is not displayed in UI");
			}
			break;
		case "description":
			if (memoDescription.isDisplayed()) {
				if (memoDescription.isEnabled()) {
					if (memoDescription.getAttribute("value").toLowerCase().equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", memoDescription);
						//fnWriteSteps("Pass", "Description field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "Description field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "Description field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("Description field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "Description field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("Description field is not displayed in UI");
			}
			break;
		case "procurement method":
			if (lookupProcurementMethod.isDisplayed()) {
				if (lookupProcurementMethod.isEnabled()) {
					if (lookupProcurementMethod.getAttribute("value").toLowerCase()
							.equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupProcurementMethod);
						//fnWriteSteps("Pass", "ProcurementMethod field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "ProcurementMethod field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "ProcurementMethod field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("ProcurementMethod field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "ProcurementMethod field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("ProcurementMethod field is not displayed in UI");
			}
			break;
		case "valuation method":
			if (lookupValuationMethod.isDisplayed()) {
				if (lookupValuationMethod.isEnabled()) {
					if (lookupValuationMethod.getAttribute("value").toLowerCase()
							.equals(strNewValue.trim().toLowerCase())) {
						GenericMethods.fn_WebElement_Highlight("Web", lookupValuationMethod);
						//fnWriteSteps("Pass", "ValuationMethod field value is saved successfully");
					} else {
						//TakeScreenshots.fn_take_Screenshot_Web(
							//	"Field value didn't save successfully. field name is " + strFieldName);
						//fnWriteSteps("Fail", "ValuationMethod field value is not saved successfully");
					}
					GenericMethods.fnwait(2);
				} else {
					//fnWriteSteps("Fail", "ValuationMethod field is not Enabled");
					//TakeScreenshots.fn_take_Screenshot_Web("ValuationMethod field is not enable");
				}
			} else {
				//fnWriteSteps("Fail", "ValuationMethod field is not displayed in UI");
				//TakeScreenshots.fn_take_Screenshot_Web("ValuationMethod field is not displayed in UI");
			}
			break;

		}
		//TakeScreenshots.fn_take_Screenshot_Web("Field value saved successfully. field name is " + strFieldName);
		Click_Close_Button();
		GenericMethods.fnwait(10);
		// Moving to Parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void fn_Export_Master_Records(String strFormat) {
		// Moving into frame
		DriverManager.getWebDriver().switchTo().frame(2);
		switch (strFormat.toLowerCase().trim()) {
		case "pdf": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportPDF.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "excel all columns": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelAllColumns.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "excel current view": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportExcelCurrentView.click();
			GenericMethods.fnwait(5);
		}
			break;
		case "xml": {
			Click_Export_Button();
			GenericMethods.fnwait(2);
			btnExportXML.click();
			GenericMethods.fnwait(5);
		}
			break;
		}
		// Moving to parent frame
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

	public void selectProductCreationOption(String optionName) {

		try {

			By productLocator = By.xpath("//span[normalize-space(text())='" + optionName + "']");// Add Product
			GenericMethods.fn_ConditionalWaitForElement(Enumerators.ApplicationType.BackOffice.getValue(),
					DriverManager.getWebDriver().findElement(productLocator), 20);

			WebElement ele = DriverManager.getWebDriver().findElement(productLocator);
			ele.click();

		} catch (Exception e) {

			throw e;

		}

	}

	public void fn_Check_Created_Field_Values(String strFieldName, String strKeyword, String option) {
		// DriverManager.getWebDriver().switchTo().frame(3);
		DriverManager.getWebDriver().switchTo().frame("INV_Products");

		btnAdd.click();
		GenericMethods.fnwait(1);
		selectProductCreationOption(option);// Add Product
		// ifrmContent
		DriverManager.getWebDriver().switchTo().frame("ifrmContent");
		switch (strFieldName.toLowerCase().trim()) {

		case "product categories":
			// GenericMethods.fn_Scroll_Web_Page(lookupCategory);
			GenericMethods.fn_WebElement_Highlight("Web", lookupCategory);
			GenericMethods.fnwait(1);
			categoryDropdown.click();
			GenericMethods.fnwait(1);
			lookupCategory.sendKeys(strKeyword);
			GenericMethods.fnwait(1);
			lookupCategory.sendKeys(Keys.ARROW_DOWN);
			GenericMethods.fnwait(1);
			lookupCategory.sendKeys(Keys.ENTER);

			String strCategoryFieldValue = lookupCategory.getAttribute("value").toLowerCase().trim();
			System.out.println("field Value is : " + strCategoryFieldValue);
			if (strCategoryFieldValue.equals(strKeyword.toLowerCase().trim())) {
				// fnWriteSteps("Pass", "Created category appeared in product page under
				// category field");
			} else {
				// fnWriteSteps("fail", "Created category did not appear in product page under
				// category field");
				Assert.fail("Created category did not appear in product page under category field");
			}
			break;

		case "brand":
			// GenericMethods.fn_Scroll_Web_Page(lookupBrand);
			GenericMethods.fn_WebElement_Highlight("Web", lookupBrand);
			GenericMethods.fnwait(1);
			BrandDropdown.click();
			GenericMethods.fnwait(1);
			lookupBrand.sendKeys(strKeyword);
			GenericMethods.fnwait(1);
			lookupBrand.sendKeys(Keys.ARROW_DOWN);
			GenericMethods.fnwait(1);
			lookupBrand.sendKeys(Keys.ENTER);

			String strBrandFieldValue = lookupBrand.getAttribute("value").toLowerCase().trim();
			System.out.println("field Value is : " + strBrandFieldValue);
			if (strBrandFieldValue.equals(strKeyword.toLowerCase().trim())) {
				// fnWriteSteps("Pass", "Created brand appeared in product page under brand
				// field");
			} else {
				// fnWriteSteps("fail", "Created brand did not appear in product page under
				// brand field");
				Assert.fail("Created brand did not appear in product page under brand field");

			}

			break;

		case "unit":
			// GenericMethods.fn_Scroll_Web_Page(lookupBrand);
			GenericMethods.fn_WebElement_Highlight("Web", lookupUnit);
			GenericMethods.fnwait(1);
			UnitDropdown.click();
			GenericMethods.fnwait(1);
			lookupUnit.sendKeys(strKeyword);
			GenericMethods.fnwait(1);
			lookupUnit.sendKeys(Keys.ARROW_DOWN);
			GenericMethods.fnwait(1);
			lookupUnit.sendKeys(Keys.ENTER);

			String strUnitFieldValue = lookupUnit.getAttribute("value").toLowerCase().trim();
			System.out.println("field Value is : " + strUnitFieldValue);
			if (strUnitFieldValue.equalsIgnoreCase(strKeyword)) {
				// fnWriteSteps("Pass", "Created unit appeared in product page under unit
				// field");
			} else {
				// fnWriteSteps("fail", "Created unit did not appear in product page under unit
				// field");
				Assert.fail("Created unit did not appear in product page under unit field");

			}

			break;
		}
		DriverManager.getWebDriver().switchTo().defaultContent();
	}

}
