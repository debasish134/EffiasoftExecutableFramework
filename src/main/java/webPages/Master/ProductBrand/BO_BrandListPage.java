package webPages.Master.ProductBrand;

import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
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

public class BO_BrandListPage extends WebDriverUtility {
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	// Created By Priyanka Z 10-03-2026
	// Header elements
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnAdd_CD']")
	WebElement btnAdd;
	@FindBy(xpath = "//input[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I']")
	WebElement txtSearchBox;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1']")
	WebElement imgSearchIcon;
	@FindBy(xpath = "//td[@id = 'body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B0']")
	WebElement clearSearchIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_refreshCallback_btnRefresh_CD']")
	WebElement btnRefresh;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuSettings_DXI0_T']")
	WebElement btnSetting;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0_T']")
	WebElement btnExport;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuUtilities_DXI0_T']")
	WebElement btnMisc;
	// Created By Priyanka Z 10-03-2026
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_txt_CustomSearch_I")
	private WebElement searchBar;
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_txt_CustomSearch_B1Img")
	private WebElement searchIcon;

	// Created By Priyanka Z 10-03-2026
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_cell0_6_Brand_0")
	private WebElement searchedBrand;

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
	@FindBy(id = "body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn0Img")
	private WebElement editIcon;

	// Created By Priyanka Z 11-03-2026
	// Record Delete Element
	@FindBy(xpath="//img[@id='body_parentCallbackPanel_ParentGrid_appGrid_DXCBtn1Img']") WebElement deleteIcon;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_btnConfirm']")
	WebElement btnDelete_Confirm_Yes;
	@FindBy(xpath = "//div[@id= 'body_parentCallbackPanel_ParentGrid_btnReject']")
	WebElement btnDelete_Confirm_No;

	// Created By Priyanka Z 11-03-2026
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i0_T']")
	WebElement btnExportPDF;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i1_T']")
	WebElement btnExportExcelAllColumns;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i2_T']")
	WebElement btnExportExcelCurrentView;
	@FindBy(xpath = "//div[@id = 'body_parentCallbackPanel_ParentGrid_menuExport_DXI0i3_T']")
	WebElement btnExportXML;
	
	@FindBy(xpath="//span[text()='View change history']")WebElement viewChangeHistory;
	@FindBy(xpath="//span[text()='please select a record']") WebElement pleaseSelectRecordErrorMesg;
	
	
	public BO_BrandListPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	// Created By Priyanka Z 10-03-2026
	public void clickOnBrandAddIcon() {
		try {
			threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));

			clickCustom(btnAdd, "New brand creation Add icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class)
					.info(CLASS_NAME + "-" + "New brand creation Add icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click brand creation add icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026
	public void clearSerachBar() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clearCustom(searchBar, "clear Search", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class)
					.info(CLASS_NAME + "-" + "clear Search Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click clear Search Icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026

	public void enterDataIntoSearchBar(String discountOption) {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			sendKeys(searchBar, "txtSearchBox", discountOption, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "txtSearchBox value entered successful");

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
			clickCustom(searchIcon, " Search Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + " Search Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  Search Icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026
	public void clickOnEditIcon() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			clickCustom(editIcon, " edit Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + " edit Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  edit Icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026
	public void Check_Element_Display() {
		frameByIndex(3);
		try {

			waitForElementVisibility(btnAdd, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "Add Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Add Button is not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(txtSearchBox, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "SearchBox Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " SearchBoxis not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(imgSearchIcon, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "SearchIcon Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Image Search Icon not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(clearSearchIcon, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class)
					.info(CLASS_NAME + "-" + "Image Search Cancel Icon  is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Image Search Cancel Icon not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(btnRefresh, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "Refresh Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Refresh Button not displaying", e);
			throw e;
		}
		try {

			waitForElementVisibility(btnSetting, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "Setting Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Setting Button not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(btnExport, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "Export Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Export Button not displaying", e);
			throw e;
		}

		try {

			waitForElementVisibility(btnMisc, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "Misc Button is displaying ");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + " Misc Button not displaying", e);
			throw e;
		}
	}

	// Created By Priyanka Z 10-03-2026
	public void validatedCreatedBrand(String productBrand) {

		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", searchedBrand);

			String actual = getElementText(searchedBrand, DriverManager.getWebDriver(), TIMEOUT);
			Assert.assertEquals(actual, productBrand);

			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + "successfully verified category");
			DriverManager.getWebDriver().switchTo().parentFrame();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify category ", e);
			throw e;
		}

	}

	// Created By Priyanka Z 11-03-2026
	public void clickOnDeleteIcon() {
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			new GenericMethods().fn_WebElement_Highlight("Web", deleteIcon);
			clickCustom(deleteIcon, " delete Icon", TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME + "-" + " delete Icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click  delete Icon", e);
			throw e;
		}
	}

	// Created By Priyanka Z 11-03-2026
	public void clickOnYesBtnForDeleteBrand() {
							try {
								   threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
								clickCustom(btnDelete_Confirm_Yes, " Yes Button for delete record", TIMEOUT, DriverManager.getWebDriver());
								BaseTest.getLogger(BO_BrandListPage.class).info(CLASS_NAME+"-"+"  Yes Button for delete record clicked successfully");
							} catch (Exception e) {
								BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click   Yes Button for delete record",e);
								throw e;
							}
						}

	
	//Created By Priyanka Z 11-03-2026	
	public void brandValidationAfterDelete(String brand, boolean shouldExist) {
	        try {
	            threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
	            By categoryLocator = By.xpath("//span[@text='" + brand + "']");

	            List<WebElement> elements = DriverManager.getWebDriver().findElements(categoryLocator);

	            if (shouldExist) {
	                // Validation for created category (it should exist)
	                if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
	                    String actualText = getElementText(elements.get(0), DriverManager.getWebDriver(), TIMEOUT);
	                    Assert.assertEquals(actualText, brand, "Brand name mismatch after creation!");
	                    BaseTest.getLogger(BO_BrandListPage.class)
	                            .info(CLASS_NAME + " - Brand '" + brand + "' is displayed as expected.");
	                } else {
	                    Assert.fail("Brand '" + brand + "' not found after creation!");
	                }
	            } else {
	                // Validation for deleted category (it should not exist)
	                if (elements.isEmpty()) {
	                    BaseTest.getLogger(BO_BrandListPage.class)
	                            .info(CLASS_NAME + " - Brand '" + brand + "' is successfully deleted and not visible.");
	                } else {
	                    Assert.fail("Brand '" + brand + "' is still visible after deletion!");
	                }
	            }

	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for category: " + brand, e);
	            throw e;
	        }
						
	}	
	
	//Created By Priyanka Z 11-03-2026
	public void click_Export_Button() {
		try {
			
			waitForElementVisibility(btnExport, TIMEOUT, DriverManager.getWebDriver());
			clickCustom(btnExport, "Export Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());

		}catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export Button: "  , e);
            throw e;
        }
		
		
	}
	
	//Created By Priyanka Z 11-03-2026
	public void click_Export_PDF_Button() {
		try {
			
			waitForElementVisibility(btnExportPDF, TIMEOUT, DriverManager.getWebDriver());
			clickCustom(btnExportPDF, "Export PDF Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());

		}catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export PDF Button: "  , e);
            throw e;
        }
		
		
	}
	
	//Created By Priyanka Z 11-03-2026
	public void click_Export_Excel_AllColumns() {
		try {
			
			waitForElementVisibility(btnExportExcelAllColumns, TIMEOUT, DriverManager.getWebDriver());
			clickCustom(btnExportExcelAllColumns, "Export All Columns  Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());

		}catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export All Column Button: "  , e);
            throw e;
        }
		
		
	}
	
	
	//Created By Priyanka Z 11-03-2026
	public void click_Export_Excel_CurrentView() {
		try {
			
			waitForElementVisibility(btnExportExcelCurrentView, TIMEOUT, DriverManager.getWebDriver());
			clickCustom(btnExportExcelCurrentView, "Export Excel Current View Click Successfully", TIMEOUT, DriverManager.getWebDriver());

		}catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export Excel Current View Button: "  , e);
            throw e;
        }	
	}
	
	//Created By Priyanka Z 11-03-2026
	public void click_Export_XML() {
		try {
			
			waitForElementVisibility(btnExportXML, TIMEOUT, DriverManager.getWebDriver());
			clickCustom(btnExportXML, "Export XML Click Successfully", TIMEOUT, DriverManager.getWebDriver());

		}catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on Export XML Button: "  , e);
            throw e;
        }
	}
	

	//Created By Priyanka Z 11-03-2026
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
    	BaseTest.getLogger(BO_BrandListPage.class).info("Master records have been exported in " + strExportFormat);
    } else {
        //fnWriteSteps("Fail", "Master records have NOT been exported in " + strExportFormat);
        BaseTest.getErrorLogger().error(CLASS_NAME + " - Master records have NOT been exported in: "+ strExportFormat);
        Assert.fail();
    }

    DriverManager.getWebDriver().switchTo().parentFrame();
}



//Created By Priyanka Z 11-03-2026
public void click_OnMiscButton() {
	try {
		 GenericMethods.fn_WebElement_Highlight("Web", btnMisc);
		waitForElementVisibility(btnMisc, TIMEOUT, DriverManager.getWebDriver());
		clickCustom(btnMisc, "btnMisc Button Click Successfully", TIMEOUT, DriverManager.getWebDriver());

	}catch (Exception e) {
        BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on btnMisc Button: "  , e);
        throw e;
    }
}

//Created By Priyanka Z 11-03-2026
public void click_OnViewChangeHistory() {
	try {
		 GenericMethods.fn_WebElement_Highlight("Web", viewChangeHistory);
		waitForElementVisibility(viewChangeHistory, TIMEOUT, DriverManager.getWebDriver());
		clickCustom(viewChangeHistory, "View Change History Click Successfully", TIMEOUT, DriverManager.getWebDriver());

	}catch (Exception e) {
        BaseTest.getErrorLogger().error(CLASS_NAME + " - Failed to click on View Change History: "  , e);
        throw e;
    }
}


//Created By Priyanka Z 11-03-2026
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








}


	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
						

