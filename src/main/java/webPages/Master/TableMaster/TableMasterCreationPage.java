package webPages.Master.TableMaster;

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
import webPages.Master.ProductCategories.ProductCategoryCreationPage;

public class TableMasterCreationPage extends WebDriverUtility{
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
	
	//Elements
	
	@FindBy(xpath="//input[@id=\"body_ParentGrid_appGrid_DXPEForm_efnew_TableNo_I\"]")WebElement tableNo;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_MaximumCapacity_I")WebElement maximumCapacity;
	
	@FindBy(xpath= "//input[@id=\"body_ParentGrid_appGrid_DXPEForm_efnew_TableTypeID_callbackFields_txt_TextField_I\"]")WebElement tableTypeIDDropdown;
	
	@FindBy(xpath= "//input[@id=\"body_ParentGrid_appGrid_DXPEForm_efnew_UserOrgBranchID_callbackFields_txt_TextField_I\"]")WebElement branchDropdown;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_SequenceNo_I")WebElement sequenceNo;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_Description_I")WebElement description;
	
	@FindBy(xpath="//span[normalize-space()='SAVE']")WebElement btnSave;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_DXCBtn5_CD")WebElement btnClose;
	
	//@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem")WebElement errors;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem")WebElement mandatoryError;
	
	
	//Field level validation elements
	
@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_ctl04")WebElement tableNoField;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_ctl10")WebElement maximumCapacityField;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_ctl16")WebElement tableTypeIDDropdownText;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_ctl22")WebElement branchDropdownText;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_ctl34")WebElement sequenceNoField;
	
	@FindBy(id= "body_ParentGrid_appGrid_DXPEForm_efnew_ctl46")WebElement descriptionField;
	
	@FindBy(xpath="//span[text()='SAVE']")WebElement btnSaveText;
	
	@FindBy(xpath= "//span[text()='Close']")WebElement btnCloseText;
	
	//Edit record element
	
	@FindBy(xpath="//input[@id=\"body_ParentGrid_appGrid_DXPEForm_ef0_TableNo_0_I\"]")WebElement editTableNo;
	
	
	
	public TableMasterCreationPage() {
		
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	//Methods
	//Created By Harika on 23/03/2026
	public void enterDataIntoTableNo(String table){
		
		try {
			
		GenericMethods.fn_WebElement_Highlight("Web", tableNo);
		
		sendKeys(tableNo, "Table No", table , TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Data entered successfully in TableNo field");
		
	}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to enter data in Table No field");
			
			throw e;
		}
		
	}
	//Created By Harika on 23/03/2026
    public void enterDataIntoMaxiumCapacityfield(String maxim){
		
		try {
			
		GenericMethods.fn_WebElement_Highlight("Web", maximumCapacity);
		
		sendKeys(maximumCapacity, "Maximum Capacity", maxim , TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Data entered successfully in Maximum capacity field");
		
	}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to enter data in Maximum capacity field");
			
			throw e;
		}
		
	}
	
  //Created By Harika on 23/03/2026
    public void clickOnTableTypeIdDropdown(String tableType) {
	
	try {
		
		threadSleep(
				new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		
		new GenericMethods().backOffice_SetDropdownBoxValue(tableTypeIDDropdown, tableType);
		
		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Table Type Id selected successfully");
	}
	
	catch(Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to select Table Type ID");
		
		throw e;
		
	}
}
  //Created By Harika on 23/03/2026
    public void clickOnBranchDropdown(String branch) {
	
	try {
		
		threadSleep(
				new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		
		new GenericMethods().backOffice_SetDropdownBoxValue(branchDropdown, branch);
		
		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Branch selected successfully");
	}
	
	catch(Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to select Branch");
		
		throw e;

}
}
  //Created By Harika on 23/03/2026
 public void enterDataIntoSequenceNofield(String sequence){
		
		try {
			
		GenericMethods.fn_WebElement_Highlight("Web", sequenceNo);
		
		sendKeys(sequenceNo, "SequenceNo", sequence , TIMEOUT, DriverManager.getWebDriver());
		
		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Data entered successfully in SequenceNo field");
		
	}
		
		catch (Exception e) {
			
			BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to enter data in SequenceNo field");
			
			throw e;
		}
		
	}
//Created By Harika on 24/03/2026
    public void enterDataintoDescriptionField(String description1) {
    	
    	try {
    		
    		sendKeys(description, "Description", description1, TIMEOUT, DriverManager.getWebDriver());
    		
    		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Data entered successfully in Description field");
    	}
    	
    	catch (Exception e) {
    		
    		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to enter data in Description field");
    		
    		throw e;
    	}
    }
    
  //Created By Harika on 24/03/2026
    public void clickOnSaveButton() {
    	
    	try {
    		
    		clickCustom(btnSave, "Save button", TIMEOUT, DriverManager.getWebDriver());
    		
    		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Save button clicked successfully");
    	}
    	
    	catch (Exception e) {
    		
    		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "Failed to click on Save button");
    		
    		throw e;
    	
    	}
    }
  //Created By Harika on 24/03/2026
public void clickOnCloseButton() {
    	
    	try {
    		
    		clickCustom(btnClose, "close button", TIMEOUT, DriverManager.getWebDriver());
    		
    		BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Close button clicked successfully");
    	}
    	
    	catch (Exception e) {
    		
    		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "Failed to click on Close button");
    		
    		throw e;
    	
    	}
    }
//Created By Harika on 24/03/2026
public void enterDataIntoTableNoafterEdit(String table1){
	
	try {
		
		threadSleep(
				new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		
	GenericMethods.fn_WebElement_Highlight("Web", editTableNo);
	
	sendKeys(editTableNo, "Edit Table No", table1 , TIMEOUT, DriverManager.getWebDriver());
	
	BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Data entered successfully in TableNo field");
	
}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME+ "_"+ "Failed to enter data in Table No field");
		
		throw e;
	}
	
}


//Created By Harika on 24/03/2026
public void clearDataInTableNo() {

try {
	waitForElementVisibility(editTableNo, TIMEOUT, DriverManager.getWebDriver());
	
	//clickCustom(TableNo, "Table number", TIMEOUT, DriverManager.getWebDriver());
	
	//threadSleep(new PropertyFileUtility().getPropertyFileData("threadsleeptime", IpathConstant.propertyFIlepath));
	
	clearCustom(editTableNo, "Clear search", TIMEOUT, DriverManager.getWebDriver());
	
	BaseTest.getLogger(TableMasterListPage.class).info(CLASS_NAME + "_"+ "data cleared in Table No  Sucessfully");
}

catch (Exception e) {
	
	BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "Failed to clear data in Table No");
	
	throw e;
}
}
//Created By Harika on 25/03/2026
     public void elementVisibilityinCreationScreen() {
    	 
    	 try {
    		 
    		 waitForElementVisibility(tableNoField, TIMEOUT, DriverManager.getWebDriver());
    		 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Table NO field is visible");
     	}
     	
     	catch (Exception e) {
     		
     		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "Table NO field is not visible");
     		
     		throw e;
    	 }
    	 
 try {
    		 
    		 waitForElementVisibility(maximumCapacityField, TIMEOUT, DriverManager.getWebDriver());
    		 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "MaximumCapacity field is visible");
     	}
     	
     	catch (Exception e) {
     		
     		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "MaximumCapacity field is not visible");
     		
     		throw e;
    	 }
 
 try {
	 
	 waitForElementVisibility(tableTypeIDDropdownText, TIMEOUT, DriverManager.getWebDriver());
	 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "TableTypeIDDropdown field is visible");
	}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "TableTypeIDDropdown field is not visible");
		
		throw e;
 }
 
 try {
	 
	 waitForElementVisibility(branchDropdownText, TIMEOUT, DriverManager.getWebDriver());
	 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "BranchDropdown field is visible");
	}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "BranchDropdown field is not visible");
		
		throw e;
 }
 
 
 try {
	 
	 waitForElementVisibility(sequenceNoField, TIMEOUT, DriverManager.getWebDriver());
	 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "SequenceNo field is visible");
	}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "SequenceNo field is not visible");
		
		throw e;
 }
 
 
 try {
	 
	 waitForElementVisibility(descriptionField, TIMEOUT, DriverManager.getWebDriver());
	 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Description field is visible");
	}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "Description field is not visible");
		
		throw e;
 }
 
 
 try {
	 
	 waitForElementVisibility(btnSaveText, TIMEOUT, DriverManager.getWebDriver());
	 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Save button is visible");
	}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "Save button is not visible");
		
		throw e;
 }
 
 
 try {
	 
	 waitForElementVisibility(btnCloseText, TIMEOUT, DriverManager.getWebDriver());
	 BaseTest.getLogger(TableMasterCreationPage.class).info(CLASS_NAME + "_"+ "Close Button is visible");
	}
	
	catch (Exception e) {
		
		BaseTest.getErrorLogger().error(CLASS_NAME + "_"+ "TClose button is not visible");
		
		throw e;
 }
 
 
     }

   //Created By Harika on 24/03/2026
      public void creationOfTableWithMandatoryDetails(String table, String tableType, String branch) {
    	  
    	  enterDataIntoTableNo(table);
    	  
    	  clickOnTableTypeIdDropdown(tableType) ;
    	  
    	  clickOnBranchDropdown(branch);
    	  
    	  clickOnSaveButton();
      }
    //Created By Harika on 24/03/2026
      
public void creationOfTableWithAllDetails(String table, String tableType, String branch, String maxim, String sequence, String description1) {
    	  
    	  enterDataIntoTableNo(table);
    	  
    	  clickOnTableTypeIdDropdown(tableType) ;
    	  
    	  clickOnBranchDropdown(branch);
    	  
    	  enterDataIntoMaxiumCapacityfield(maxim);
    	  
    	  enterDataIntoSequenceNofield(sequence);
    	  
    	  enterDataintoDescriptionField(description1);
    	  
    	  clickOnSaveButton();
      }
//Created By Harika on 27/03/2026
public void editTableMasterRecord(String table1 ) {
	
	
	enterDataIntoTableNoafterEdit(table1);
	
	  clickOnSaveButton();
	
}

//Created By Harika on 26/03/2026
public void mandatoryErrorMessageValidation() {
	try {
		threadSleep(
				new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		GenericMethods.fn_WebElement_Highlight("Web", mandatoryError);

		String actual = getElementText(mandatoryError, DriverManager.getWebDriver(), TIMEOUT);

		Assert.assertTrue(actual.contains("Field  'Table No.' must be entered."));
		Assert.assertTrue(actual.contains("Field  'Table Type ID' must be selected."));
		Assert.assertTrue(actual.contains("Field  'Branch' must be selected."));

		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "successfully verified department mandatory error message");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Department mandatory error message", e);
		throw e;
	}

}
//Created By Harika on 26/03/2026
public void mandatoryErrorMessageValidationForSameTableNo() {
	try {
		threadSleep(
				new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		GenericMethods.fn_WebElement_Highlight("Web", mandatoryError);

		String actual = getElementText(mandatoryError, DriverManager.getWebDriver(), TIMEOUT);

		Assert.assertTrue(actual.contains("Table no. already exists"));
		

		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "successfully verified department mandatory error message");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Department mandatory error message", e);
		throw e;
	}

}
//Created By Harika on 30/03/2026
public void mandatoryErrorMessageValidationForSameSequenceNo() {
	try {
		threadSleep(
				new PropertyFileUtility().getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		GenericMethods.fn_WebElement_Highlight("Web", mandatoryError);

		String actual = getElementText(mandatoryError, DriverManager.getWebDriver(), TIMEOUT);

		Assert.assertTrue(actual.contains("Sequence no. already exists."));
		

		BaseTest.getLogger(ProductCategoryCreationPage.class)
				.info(CLASS_NAME + "-" + "successfully verified department mandatory error message");

	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to verify Department mandatory error message", e);
		throw e;
	}

}
}