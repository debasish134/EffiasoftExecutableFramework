package webPages.Master.Supplier;

import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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


//Created By Priyanka Z 11-03-2026
public class BO_SupplierListPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	//Created By Priyanka Z 11-03-2026
	// Page object listing - App Grid objects
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnAdd']")	WebElement btnAdd;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnEdit_CD']")	WebElement btnEdit;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btnPrint_CD']")	WebElement btnPrint;
	@FindBy(xpath = "//input[@id = 'body_ParentGrid_txt_CustomSearch_I']")	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B0']")	WebElement imgSearchCancelIcon;
	@FindBy(xpath = "//td[@id = 'body_ParentGrid_txt_CustomSearch_B1']")	WebElement imgSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_btnRefresh_CD']")	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuFilters_DXI0_T']")	WebElement btnFilter;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuSettings_DXI0_T']")	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_ParentGrid_menuUtilities_DXI0_T']")	WebElement btnMisc;
	@FindBy(xpath="//div[@id='body_ParentGrid_ctl00_btnPayment_CD']") WebElement paymentDistributionBtn;
	
	//16-03/2026
	@FindBy(xpath="//div[@id='body_ParentGrid_ctl00_btnAccntStmt']")private WebElement accountStatement;
	@FindBy(xpath="//input[@id='body_popupAccntStmtReport_fromDate_I']")private WebElement accountFromDate;
	@FindBy(xpath="//input[@id=\"body_popupAccntStmtReport_toDate_I\"]")private WebElement accountToDate;
	@FindBy(xpath="//div[@id=\"body_popupAccntStmtReport_TPCFCm1_btnShowReports_CD\"]") private WebElement accStatemnetShowReport;
	@FindBy(xpath = "//div[contains(@id,'body_popupReport')]//div[contains(@class,'dxpc-closeButton')]")
	private WebElement closeReportBtn;  
	@FindBy(xpath="//div[@id=\"body_popupAccntStmtReport_HCB-1\"]") private WebElement accStatementclosetBtn; 

	// Created By Priyanka Z 12-03-2026
		@FindBy(xpath ="//td[@id=\"body_ParentGrid_txt_CustomSearch_B0\"]")
		private WebElement clearSearchBar;
		@FindBy(xpath="//td[@id='body_ParentGrid_txt_CustomSearch_B1']")
		private WebElement searchIcon;

		// Created By Priyanka Z 12-03-2026
		@FindBy(id = "body_ParentGrid_appGrid_cell0_1_Supplier_0")
		private WebElement searchedSupplier;		
		@FindBy(xpath="//tr[@id='body_ParentGrid_appGrid_DXDataRow0']") private WebElement selectFirstRow;
		@FindBy(xpath="(//td[@class='dxgvCommandColumn_MetropolisCustom dxgv'])[1]") private WebElement selectFirstRowCheckBox;

		@FindBy(xpath="(//td[@class=\"dxgvCommandColumn_MetropolisCustom dxgv\"])[2]") private WebElement secondFirstRow;
		@FindBy(xpath="//span[text()='Please select a single record for this operation']")private WebElement errorMesgForAccountStatement;

		
		//Delete record elements Priyanka Z13-3-2026
		@FindBy(xpath = "//div[@id = 'body_ParentGrid_ctl00_btn_Delete_CD']")	WebElement btnDelete;
		@FindBy(xpath = "//div[@id = 'body_appConfirm_btnConfirm_CD']")
		WebElement btnDelete_Confirm_Yes;
		@FindBy(xpath = "//div[@id= 'body_appConfirm_btnReject_CD']")
		WebElement btnDelete_Confirm_No;
		
		// Created by  Priyanka Z 13-3-2026
		@FindBy(xpath="//span[text()='please select a record']") private WebElement pleaseSelectRecordErrorMesg;

		//Created By Priyanka 16-03-2026
		@FindBy(xpath = "(//div[@class=\"appToolbarItem\"])[5]")
		WebElement btnExport;
		@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']")
		WebElement btnExportPDF;
		@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_T']")
		WebElement btnExportExcelAllColumns;
		@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_T']")
		WebElement btnExportExcelCurrentView;
		@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i3_T']")
		WebElement btnExportXML;
		
		@FindBy(xpath="//div[@id='body_popupReport_HCB-1']")private WebElement printCloseButton;

	public BO_SupplierListPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	
	
	
	
	// Created By Priyanka Z 11-03-2026
		public void Check_Element_Display() {
			frameByIndex(3);
			try {

				waitForElementVisibility(btnAdd, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Add Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Add Button is not displaying", e);
				throw e;
			}

			try {

				waitForElementVisibility(btnEdit, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Edit Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Edit Button is not displaying", e);
				throw e;
			}
			
			try {

				waitForElementVisibility(btnDelete, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Delete Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Delete Button is not displaying", e);
				throw e;
			}
			
			try {

				waitForElementVisibility(btnPrint, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Print Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Print Button is not displaying", e);
				throw e;
			}
			
			try {

				waitForElementVisibility(paymentDistributionBtn, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Payment Distribution Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Payment Distribution Button is not displaying", e);
				throw e;
			}
			
			try {

				waitForElementVisibility(accountStatement, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Account Statement Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Account Statement Button is not displaying", e);
				throw e;
			}
			try {

				waitForElementVisibility(txtSearchBox, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "SearchBox Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " SearchBoxis not displaying", e);
				throw e;
			}

			try {

				waitForElementVisibility(imgSearchIcon, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "SearchIcon Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Image Search Icon not displaying", e);
				throw e;
			}

			try {

				waitForElementVisibility(imgSearchCancelIcon, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class)
						.info(CLASS_NAME + "-" + "Image Search Cancel Icon  is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Image Search Cancel Icon not displaying", e);
				throw e;
			}

			try {

				waitForElementVisibility(btnRefresh, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Refresh Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Refresh Button not displaying", e);
				throw e;
			}
			try {

				waitForElementVisibility(btnSetting, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Setting Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Setting Button not displaying", e);
				throw e;
			}

			try {

				waitForElementVisibility(btnExport, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Export Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Export Button not displaying", e);
				throw e;
			}

			try {

				waitForElementVisibility(btnMisc, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "Misc Button is displaying ");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Misc Button not displaying", e);
				throw e;
			}
		}
	
	
		// Created By Priyanka Z 10-03-2026
		public void clickOnSupplierAddIcon() {
			try {
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				clickCustom(btnAdd, "Add Button", TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + " Add Button clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Add Button ", e);
				throw e;
			}
		}
	
		// Created By Priyanka Z 10-03-2026
		public void enterDataIntoSearchBar(String discountOption) {
			try {
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				new GenericMethods().fn_WebElement_Highlight("Web", txtSearchBox);
				sendKeys(txtSearchBox, "txtSearchBox", discountOption, TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "txtSearchBox value entered successful");

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter txtSearchBox value", e);
				throw e;
			}
		}

		// Created By Priyanka Z 13-03-2026
				public void clearSearchBar() {
					try {
						threadSleep(
								new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						new GenericMethods().fn_WebElement_Highlight("Web", txtSearchBox);
						clearCustom(txtSearchBox, "clear search Bar", TIMEOUT,DriverManager.getWebDriver() );
						BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "txtSearchBox value entered successful");

					} catch (Exception e) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter txtSearchBox value", e);
						throw e;
					}
				}

	
		// Created By Priyanka Z 10-03-2026
		public void clickOnSearchIcon() {
			try {
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				new GenericMethods().fn_WebElement_Highlight("Web", searchIcon);

				clickCustom(searchIcon, " Search Icon", TIMEOUT, DriverManager.getWebDriver());
				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + " Search Icon clicked successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Search Icon", e);
				throw e;
			}
		}
	
	
		// Created By Priyanka Z 12-03-2026
		public void validatedCreatedSupplier(String supplier) {

			try {
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				threadSleep(
						new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				new GenericMethods().fn_WebElement_Highlight("Web", searchedSupplier);
				String actual = getElementText(searchedSupplier, DriverManager.getWebDriver(), TIMEOUT);
				Assert.assertEquals(actual, supplier);

				BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME + "-" + "successfully verified Supplier");
				DriverManager.getWebDriver().switchTo().parentFrame();

			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Supplier ", e);
				throw e;
			}

		}
	
	
		// Created By Priyanka Z 12-03-2026	
		 public void selectFirstRow()
		 {
			 try {
				 threadSleep(
							new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
				 clickCustom(selectFirstRow, "select first row", TIMEOUT, DriverManager.getWebDriver());
				 BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+ "first row Clicked Successfully");				 
			 }catch(Exception e){
				 BaseTest.getErrorLogger().error(CLASS_NAME+ "Failed to Clicked First Row Successfully");
				 throw e;
			 }			 
		 }
		// Created By Priyanka Z 12-03-2026	
				 public void clickOnFirstRowCheckBox()
				 {
					 try {
						 threadSleep(
									new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						 clickCustom(selectFirstRowCheckBox, "select first row", TIMEOUT, DriverManager.getWebDriver());
						 BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+ "first row Clicked Successfully");				 
					 }catch(Exception e){
						 BaseTest.getErrorLogger().error(CLASS_NAME+ "Failed to Clicked First Row Successfully");
						 throw e;
					 }			 
				 }
				 

			// Created By Priyanka Z 12-03-2026	
			 public void selectSecondRow()
			 {
				 try {
					 threadSleep(
								new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
					 clickCustom(secondFirstRow, "select second row", TIMEOUT, DriverManager.getWebDriver());
					 BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+ "second row Clicked Successfully");				 
				 }catch(Exception e){
					 BaseTest.getErrorLogger().error(CLASS_NAME+ "Failed to Clicked second Row Successfully");
					 throw e;
				 }			 
			 }
		
		
			// Created By Priyanka Z 12-03-2026
	 public void clickOnEditButton()
	 {	 
		 try { 
			 clickCustom(btnEdit, "Edit Button", TIMEOUT, DriverManager.getWebDriver());
			 BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+ "Edit Button Clicked Successfully");		 
		 }
		 catch(Exception e) {
		 BaseTest.getErrorLogger().error(CLASS_NAME+ "Failed Clicked  Edit Button Successfully");
			 throw e;
		 }	 
	 }
	
	
	
	
		// Created By Priyanka Z 13-03-2026
	 public void clickOnDeleteButton()
	 {	 
		 try { 
			 clickCustom(btnDelete, "Delete Button", TIMEOUT, DriverManager.getWebDriver());
			 BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+ "Delete Button Clicked Successfully");		 
		 }
		 catch(Exception e) {
		 BaseTest.getErrorLogger().error(CLASS_NAME+ "Failed Clicked  Delete Button Successfully");
			 throw e;
		 }	 
	 }
	
	
	
	 
	 
	// Created By Priyanka Z 13-03-2026
		public void clickOnYesBtnForDeleteSupplier() {
								try {
									   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
									clickCustom(btnDelete_Confirm_Yes, " Yes Button for delete record", TIMEOUT, DriverManager.getWebDriver());
									BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+"  Yes Button for delete record clicked successfully");
								} catch (Exception e) {
									BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click   Yes Button for delete record",e);
									throw e;
								}
							}

//		
//		//Created By Priyanka Z 13-03-2026	
//		public void brandValidationAfterDelete(String supplier, boolean shouldExist) {
//		        try {
//		            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
//		            By categoryLocator = By.xpath("//tr[@id='body_ParentGrid_appGrid_DXEmptyRow']");
//
//		            List<WebElement> elements = DriverManager.getWebDriver().findElements(categoryLocator);
//
//		            if (shouldExist) {
//		                // Validation for created category (it should exist)
//		                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
//		                    String actualText = getElementText(elements.get(0), DriverManager.getWebDriver(), TIMEOUT);
//		                    Assert.assertEquals(actualText, supplier, "Brand name mismatch after creation!");
//		                    BaseTest.getLogger(BO_SupplierListPage.class)
//		                            .info(CLASS_NAME + " - supplier '" + supplier + "' is displayed as expected.");
//		                } else {
//		                    Assert.fail("supplier '" + supplier + "' not found after creation!");
//		                }
//		            } else {
//		                // Validation for deleted category (it should not exist)
//		                if (elements.isEmpty()) {
//		                    BaseTest.getLogger(BO_SupplierListPage.class)
//		                            .info(CLASS_NAME + " - supplier '" + supplier + "' is successfully deleted and not visible.");
//		                } else {
//		                    Assert.fail("supplier '" + supplier + "' is still visible after deletion!");
//		                }
//		            }
//
//		        } catch (Exception e) {
//		            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for Supplier: " + supplier, e);
//		            throw e;
//		        }
//							
//		}	
		
	 
		
		//Created By Priyanka Z 13-03-2026
		public void supplierValidationAfterDelete(String supplier, boolean shouldExist) {
		    try {

		        threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		        // locator for supplier name in grid
		        By supplierLocator = By.xpath("//td[contains(text(),'" + supplier + "')]");

		        List<WebElement> elements = DriverManager.getWebDriver().findElements(supplierLocator);

		        if (shouldExist) {

		            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {

		                String actualText = elements.get(0).getText().trim();
		                Assert.assertEquals(actualText, supplier);

		                BaseTest.getLogger(BO_SupplierListPage.class)
		                        .info(CLASS_NAME + " - Supplier '" + supplier + "' is displayed as expected.");

		            } else {

		                Assert.fail("Supplier '" + supplier + "' not found after creation!");

		            }

		        } else {

		            // supplier should not exist after deletion
		            if (elements.isEmpty()) {

		                BaseTest.getLogger(BO_SupplierListPage.class)
		                        .info(CLASS_NAME + " - Supplier '" + supplier + "' successfully deleted.");

		            } else {

		                Assert.fail("Supplier '" + supplier + "' is still visible after deletion!");

		            }

		        }

		    } catch (Exception e) {

		        BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for Supplier: " + supplier, e);
		        throw e;

		    }
		}
		
		//Created By Priyanka Z 13-03-2026
		public void recordSelectionErrorMessage () {
				
				
				try {
					 GenericMethods.fn_WebElement_Highlight("Web", pleaseSelectRecordErrorMesg);
					String strErrorMsg = getElementText(pleaseSelectRecordErrorMesg, DriverManager.getWebDriver(), TIMEOUT);;
						Assert.assertEquals(strErrorMsg.trim(), "please select a record");
					BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"please select a record message validation successful");
				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"please select a record message validation fail",e);
					throw e;
				}
				}
		
		 
		// Created By Priyanka Z 16-03-2026
			public void clickOnAccountStatementBtn() {
			try {
	   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		 GenericMethods.fn_WebElement_Highlight("Web", accountStatement);

		clickCustom(accountStatement, "Account Statement button", TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+"  Account Statement button clicked successfully");
			} catch (Exception e)
			{
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Account Statement button",e);
				throw e;
					}
				}
			
			
			
			// Created By Priyanka Z 16-03-2026
			public void selectAccountFromDateAndToDate(String fromDate, String toDate) {
			try {
	   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		 GenericMethods.fn_WebElement_Highlight("Web", accountFromDate);

		clickCustom(accountFromDate, "Account From Date  button", TIMEOUT, DriverManager.getWebDriver());
		clearCustom(accountFromDate, "Account From Date  button", TIMEOUT, DriverManager.getWebDriver());
        sendKeys(accountFromDate, "Account From Date  button", fromDate, TIMEOUT, DriverManager.getWebDriver());		
        accountFromDate.sendKeys(Keys.TAB);
		BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+"  Account  From Date Entered successfully");
		
			} catch (Exception e)
			{
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to Enter  Account From Date",e);
				throw e;
					}
			
			
				try {
					   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
						 GenericMethods.fn_WebElement_Highlight("Web", accountToDate);

						clickCustom(accountToDate, "Account To Date  button", TIMEOUT, DriverManager.getWebDriver());
						clearCustom(accountToDate, "Account To Date  button", TIMEOUT, DriverManager.getWebDriver());
				        sendKeys(accountToDate, "Account To Date  button", toDate, TIMEOUT, DriverManager.getWebDriver());		
				        accountToDate.sendKeys(Keys.TAB);
						BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+"  Account  To Date Entered successfully");
			} catch(Exception e)
			{
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to Enter  Account Statement button",e);
				throw e;
			}
				}
			
			// Created By Priyanka Z 16-03-2026
			public void clickOnAccountStatementShowReportBtn() {
			try {
	   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		 GenericMethods.fn_WebElement_Highlight("Web", accStatemnetShowReport);

		clickCustom(accStatemnetShowReport, "Account Statement Show Report button", TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+"  Account Statement Show Report button clicked successfully");
			} catch (Exception e)
			{
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Account Statement  Show Report button",e);
				throw e;
					}
				}
			
			
			// Created By Priyanka Z 16-03-2026
			public void clickOnAccountStatementCloseReportBtn() {
			try {
	   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

		 GenericMethods.fn_WebElement_Highlight("Web", closeReportBtn);

		clickCustom(closeReportBtn, "Account Statement Close Report button", TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+"  Account Statement Close Report button clicked successfully");
			} catch (Exception e)
			{
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Account Statement  Close Report button",e);
				throw e;
					}
				}
			
			

			// Created By Priyanka Z 16-03-2026
			public void clickOnAccountStatementCloseBtn() {
			try {
	   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		 GenericMethods.fn_WebElement_Highlight("Web", accStatementclosetBtn);

		clickCustom(accStatementclosetBtn, "Account Statement Close  button", TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(BO_SupplierListPage.class).info(CLASS_NAME+"-"+"  Account Statement Close  button clicked successfully");
			} catch (Exception e)
			{
				BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click  Account Statement  Close  button",e);
				throw e;
					}
				}
			// Created By Priyanka Z 16-03-2026
			public void click_Export_Button() {
				try {
					
					waitForElementVisibility(btnExport, TIMEOUT, DriverManager.getWebDriver());
					clickCustom(btnExport, "Export Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());

				}catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export Button: "  , e);
		            throw e;
		        }
				
				
			}
			
			
			// Created By Priyanka Z 16-03-2026
			public void click_Export_PDF_Button() {
				try {
					
					waitForElementVisibility(btnExportPDF, TIMEOUT, DriverManager.getWebDriver());
					clickCustom(btnExportPDF, "Export PDF Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());

				}catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export PDF Button: "  , e);
		            throw e;
		        }
				
				
			}
			
			// Created By Priyanka Z 16-03-2026
			public void click_Export_Excel_AllColumns() {
				try {
					
					waitForElementVisibility(btnExportExcelAllColumns, TIMEOUT, DriverManager.getWebDriver());
					clickCustom(btnExportExcelAllColumns, "Export All Columns  Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());

				}catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export All Column Button: "  , e);
		            throw e;
		        }
				
				
			}
			
			
			// Created By Priyanka Z 16-03-2026
			public void click_Export_Excel_CurrentView() {
				try {
					
					waitForElementVisibility(btnExportExcelCurrentView, TIMEOUT, DriverManager.getWebDriver());
					clickCustom(btnExportExcelCurrentView, "Export Excel Current View Click Successfully", TIMEOUT, DriverManager.getWebDriver());

				}catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export Excel Current View Button: "  , e);
		            throw e;
		        }	
			}
			
			// Created By Priyanka Z 16-03-2026
			public void click_Export_XML() {
				try {
					
					waitForElementVisibility(btnExportXML, TIMEOUT, DriverManager.getWebDriver());
					clickCustom(btnExportXML, "Export XML Click Successfully", TIMEOUT, DriverManager.getWebDriver());

				}catch (Exception e) {
		            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export XML Button: "  , e);
		            throw e;
		        }
			}
			

			// Created By Priyanka Z 16-03-2026
		public void fn_Export_Master_Records(String strExportFormat) {
			
		    DriverManager.getWebDriver().switchTo().frame(3);
		    String downloadPath = PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "downloadPathforSystem");
		        String expectedFilePrefix =  PropertyFileUtility.readDataFromJson(
					IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "productBrandScreen");
		    String fileExtension = "";
		    
		    switch (strExportFormat.toLowerCase().trim()) {
		        case "pdf":
		            click_Export_Button();
		            GenericMethods.fnwait(2);
		            click_Export_PDF_Button();
		            fileExtension = ".pdf";
		            break;

		        case "excel all columns":
		            click_Export_Button();
		            GenericMethods.fnwait(2);
		            click_Export_Excel_AllColumns();
		            fileExtension = ".xlsx";
		            break;

		        case "excel current view":
		            click_Export_Button();
		            GenericMethods.fnwait(2);
		            click_Export_Excel_CurrentView();
		            fileExtension = ".xlsx";
		            break;

		        case "xml":
		            click_Export_Button();
		            GenericMethods.fnwait(2);
		            click_Export_XML();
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



			
			
			
			
		//Created By Priyanka Z 16-03-2026
				public void accountStatementErrorMessage () {
						
						
						try {
							 GenericMethods.fn_WebElement_Highlight("Web", errorMesgForAccountStatement);
							String strErrorMsg = getElementText(errorMesgForAccountStatement, DriverManager.getWebDriver(), TIMEOUT);;
								Assert.assertEquals(strErrorMsg.trim(), "Please select a single record for this operation");
							BaseTest.getLogger(BO_BrandCreationPage.class).info(CLASS_NAME+"-"+"please select a record message validation successful");
						} catch (Exception e) {
							BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"please select a record message validation fail",e);
							throw e;
						}
						}
			
				
				// Created By Priyanka Z 16-03-2026
				public void clickOnPrintButton() {
					try {
						 GenericMethods.fn_WebElement_Highlight("Web", btnPrint);

						waitForElementVisibility(btnPrint, TIMEOUT, DriverManager.getWebDriver());
						clickCustom(btnPrint, "Print Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());
						   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
							 GenericMethods.fn_WebElement_Highlight("Web", printCloseButton);
;
							clickCustom(printCloseButton, "Print Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());


					}catch (Exception e) {
			            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Print Button: "  , e);
			            throw e;
			        }	
				}
				 
			
			
			
			
			
}
