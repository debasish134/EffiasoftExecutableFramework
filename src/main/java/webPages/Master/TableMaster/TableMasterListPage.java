package webPages.Master.TableMaster;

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

public class TableMasterListPage extends WebDriverUtility{
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	//Header elements
	
	@FindBy(xpath= "//div[@id=\"body_ParentGrid_btnAdd\"]")WebElement addBtn;
	
	@FindBy(id= "body_ParentGrid_txt_CustomSearch_I")WebElement searchBar;
	
	@FindBy(id= "body_ParentGrid_txt_CustomSearch_B1")WebElement searchIcon;
	
	@FindBy(id= "body_ParentGrid_refreshCallback_btnRefresh_CD")WebElement btnRefresh;
	
	@FindBy(id = "body_ParentGrid_menuSettings_DXI0_")WebElement btnSettings;
	
	@FindBy(id = "body_ParentGrid_menuExport_DXI0_")WebElement btnExport;
	
	@FindBy(id = "body_ParentGrid_menuUtilities_DXI0_")WebElement btnGrid;
	
	//search result
	
	@FindBy (id= "body_ParentGrid_appGrid_tccell0_7")WebElement createdTable;
	
	//Edit record
	
	@FindBy(xpath = "//a[@id= \"body_ParentGrid_appGrid_DXCBtn0\"]") WebElement editIcon;
	
	//Delete record
	
	@FindBy(id= "body_ParentGrid_appGrid_DXCBtn1")WebElement deleteIcon;
	
	@FindBy (id= "body_ParentGrid_btnConfirm_CD") WebElement btnDelete_confirm_Yes;
	
	@FindBy (id= "body_ParentGrid_btnReject_CD")WebElement btnDelete_confirm_No;
	
	

	
	public TableMasterListPage() {
		
		PageFactory.initElements(DriverManager.getWebDriver(), this);
		
	}
	
	//Created By Harika on 23/03/2026
	public void clickOnAddButton() {
		
		try {
		
		waitForElementVisibility(addBtn, TIMEOUT, DriverManager.getWebDriver());
			
		GenericMethods.fn_WebElement_Highlight("Web", addBtn);
			
	     clickCustom(addBtn,"Add Button", TIMEOUT, DriverManager.getWebDriver());
	     
	     BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+"-"+"clicked on Add Button Sucessfully");
	     
		}
		
		catch(Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Unable to click on Add Button");
			
			throw e;
			
		}
	}
	
	//Created By Harika on 23/03/2026
	public void enterDataIntoSearchBar (String Data) {
		
		try {
			
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getWebDriver());
			
			clearCustom(searchBar, "Clear search", TIMEOUT, DriverManager.getWebDriver());
	
			sendKeys(searchBar, "Search Bar", Data , TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME + "_"+ "data entered into search bar Sucessfully");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "Failed to enter data into Search Bar");
			
			throw e;
		}
	}
	
	//Created By Harika on 23/03/2026
     public void clickOnSearchIcon() {
		
		try {
			
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			
			clickCustom(searchIcon, "click on search icon", TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on search icon successfully");
		}
		
		catch (Exception e){
			
			BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on search icon in search bar");
			
			throw e;
		}
	}
     
   //Created By Harika on 23/03/2026
     
  public void clickOnRefreshButton() {
	
	try {
		
		clickCustom(btnRefresh, "Refresh page icon", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on Refresh button successfully");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on Refersh button");
		
		throw e;
	}
}

//Created By Harika on 23/03/2026
  
   public void clickOnSettingsButton() {
	
	try {
		
		clickCustom(btnSettings, "Refresh page icon", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on Settings button successfully");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on Settings button");
		
		throw e;
	}
}

 //Created By Harika on 23/03/2026
   
   public void clickOnExportButton() {
	
	try {
		
		clickCustom(btnExport, "Export icon", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on Export button successfully");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on Export button");
		
		throw e;
	}
}
 //Created By Harika on 23/03/2026

  public void clickOnGridButton() {
	
	try {
		
		clickCustom(btnGrid, "Grid icon", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on Grid button successfully");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on Grid button");
		
		throw e;
	}
}

//Created By Harika on 23/03/2026
  public void clickOnEditIcon() {
	
	try {
		
		waitForElementVisibility(editIcon, TIMEOUT, DriverManager.getWebDriver());
		
		threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		
		threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		
		threadSleep(new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		
		clickCustom(editIcon, "Edit icon", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on Edit Icon successfully");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on Edit Icon");
		
		throw e;
	}
}

  //Created By Harika on 23/03/2026
  
  public void clickOnDeleteIcon() {
	
	try {
		
		clickCustom(deleteIcon, "Refresh page icon", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on Delete Icon successfully");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on Delete Icon");
		
		throw e;
	}
}
  //Created By Harika on 23/03/2026

  public void clickOnDelete_Confirm_YesButton() {
	
	try {
		
		clickCustom(btnDelete_confirm_Yes, "Yes button in confirm popup", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on Yes button successfully in Confirm Popup");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on Yes button in Confirm Popup");
		
		throw e;
	}
}

   //Created By Harika on 23/03/2026
   public void clickOnDelete_Confirm_NoButton() {
	
	try {
		
		clickCustom(btnDelete_confirm_No, "No button in confirm popup", TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Clicked on No button successfully in Confirm Popup");
	}
	
	catch (Exception e){
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to click on No button in Confirm Popup");
		
		throw e;
	}
}
  //Created By Harika on 25/03/2026
   public void validateCreatedTableMaster(String expectedTable) {
		
		try {
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			threadSleep(
					new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
			GenericMethods.fn_WebElement_Highlight("Web", createdTable);

			String actual = getElementText(createdTable, DriverManager.getWebDriver(), TIMEOUT);
			Assert.assertEquals(actual, expectedTable);

			BaseTest.getLogger(TableMasterListPage.class)
					.info(CLASS_NAME + "-" + "successfully verified Table");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Table ", e);
			throw e;
		}
}

 //Created By Harika on 26/03/2026
public void elementVisibilityInList() {
	
	try {
		
		waitForElementVisibility(addBtn, TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Add button is visbile");
	}
	
	catch(Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Add button is not visible ");
		throw e;
	}
	
	try {
		
      waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Search Bar is visbile");
	}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Search Bar is not visible ");
		throw e;
		
	}
	
	try {
		
	      waitForElementVisibility(searchIcon, TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Search Icon is visbile");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Search Icon is not visible ");
			throw e;
			
		}
	
	try {
		
	      waitForElementVisibility(btnRefresh, TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Refresh button is visbile");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Refresh Button is not visible ");
			throw e;
			
		}
	
	try {
		
	      waitForElementVisibility(btnSettings, TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Settings button is visbile");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Settings button is not visible ");
			throw e;
			
		}
	
	
	try {
		
	      waitForElementVisibility(btnExport, TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Export button is visbile");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Export button is not visible ");
			throw e;
			
		}
	
	try {
		
	      waitForElementVisibility(btnGrid, TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Grid button is visbile");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Grid button is not visible ");
			throw e;
			
		}
	
	try {
		
	      waitForElementVisibility(editIcon, TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"edit icon is visbile");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "edit icon is not visible ");
			throw e;
			
		}
	
	try {
		
	      waitForElementVisibility(deleteIcon, TIMEOUT, DriverManager.getWebDriver());
			
			BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME+ "_"+"Delete Icon is visbile");
		}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Delete Icon is not visible ");
			throw e;
			
		}
}

  //Created By Harika on 30/03/2026
  public void tableMasterValidationAfterDelete(String tables, boolean shouldExist) {
    try {
        threadSleep(new PropertyFileUtility().getPropertyFileData("payment", IpathConstant.propertyFIlepath));
        By TablesLocator = By.xpath("//span[@text='" + tables + "']");
 
        List<WebElement> elements = DriverManager.getWebDriver().findElements(TablesLocator);
 
        if (shouldExist) {
            // Validation for created Department (it should exist)
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                String actualText = getElementText(elements.get(0), DriverManager.getWebDriver(), TIMEOUT);
                Assert.assertEquals(actualText, tables, "Tables name mismatch after creation!");
                BaseTest.getLogger(TableMasterListPage.class)
                        .info(CLASS_NAME + " - Tables '" + tables + "' is displayed as expected.");
            } else {
                Assert.fail("Department '" + tables + "' not found after creation!");
            }
        } else {
            // Validation for deleted category (it should not exist)
            if (elements.isEmpty()) {
                BaseTest.getLogger(TableMasterListPage.class)
                        .info(CLASS_NAME + " - Tables '" + tables + "' is successfully deleted and not visible.");
            } else {
                Assert.fail("Tables '" + tables + "' is still visible after deletion!");
            }
        }
 
    } catch (Exception e) {
        BaseTest.getErrorLogger().error(CLASS_NAME + " - Validation failed for Tables: " + tables, e);
        throw e;
    }
				
}			

}

