package webTests.Master.TableMaster;

import java.io.File;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import JBBackOffice.Masters.BackOffice_Products;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.TableMaster.TableMasterCreationPage;
import webPages.Master.TableMaster.TableMasterListPage;

public class BackOffice_TableMasterTest extends BaseTest{
	
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	BackOffice_Products refProductsBackOffice;
	WebDriverUtility webDriverUtility;
	TableMasterListPage tableMasterListPage;
	TableMasterCreationPage tableMasterCreationPage;
	ExcelFileUtility eutil;
	
	@BeforeMethod(alwaysRun = true)
	
	public void fn_Do_Login_And_Open_TableMaster_page() {
		
		webDriverUtility = new WebDriverUtility();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		
		String tableMaster= PropertyFileUtility.readDataFromJson(IpathConstant.excelFIleFolder + File.separator+ "backofficeScreen.json", "TableMaster");
		
		refDashboardBackOffice.fn_Login_And_Open_Page(tableMaster);
		tableMasterCreationPage =new TableMasterCreationPage();
		tableMasterListPage= new TableMasterListPage();
		eutil = new ExcelFileUtility();
        
	}
	
	//Created By Harika on 25/03/2026
	
	@Test
	
	public void verifyVisibiltyofElementsinTableMasterListScreen() {
		
		webDriverUtility.frameByIndex(3);
		
		tableMasterListPage.elementVisibilityInList();
		
		DriverManager.getWebDriver().switchTo().parentFrame();
	}
	
	//Created By Harika on 25/03/2026
	
@Test
	
	public void verifyVisibiltyofElementsinTableMasterCreationScreen() {
		
		webDriverUtility.frameByIndex(3);
		
		tableMasterListPage.clickOnAddButton();
		
		tableMasterCreationPage.elementVisibilityinCreationScreen();
		
		DriverManager.getWebDriver().switchTo().parentFrame();
	}

//Created By Harika on 25/03/2026

	@Test
	public void verifyCreatingGeneralTableMasterwithMandatoryDetails() {
		

		String randomChracter = webDriverUtility.randomString(2);
		
		String table = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 2)+randomChracter;
		String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 17, 1);
		String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 17, 6);
		
		webDriverUtility.frameByIndex(3);
		
		tableMasterListPage.clickOnAddButton();
		
		tableMasterCreationPage.creationOfTableWithMandatoryDetails(table, tableType, branch);
	
		tableMasterListPage.enterDataIntoSearchBar(table);
		
		tableMasterListPage.validateCreatedTableMaster(table);
		
		DriverManager.getWebDriver().switchTo().parentFrame();
		
	}
	
	//Created By Harika on 25/03/2026
	
	@Test
	public void verifyCreatingFamilyTableMasterwithMandatoryDetails() {
		

		String randomChracter = webDriverUtility.randomString(2);
		
		String table = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 2)+randomChracter;
		String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 1);
		String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 17, 6);
		
		webDriverUtility.frameByIndex(3);
		
		
		tableMasterListPage.clickOnAddButton();
		
		tableMasterCreationPage.creationOfTableWithMandatoryDetails(table, tableType, branch);
	
		tableMasterListPage.enterDataIntoSearchBar(table);
		
		tableMasterListPage.validateCreatedTableMaster(table);
		
		DriverManager.getWebDriver().switchTo().parentFrame();
		
	}
	
	//Created By Harika on 25/03/2026
	
	@Test
	
	public void verifyCreatingGeneralTablewithAllDetails() {
		
		String randomcharacter= webDriverUtility.randomString(1);
		
		int randomnumber= webDriverUtility.random();
		
		
		String table= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 2) + randomcharacter;
		
		String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 1);
		
		String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 6);
		
		String maxim= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 4);
		
		String sequence= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 3)+ randomnumber;
		
		String description1= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 5);
		
		
         webDriverUtility.frameByIndex(3);
		
		
		tableMasterListPage.clickOnAddButton();
		
		tableMasterCreationPage.creationOfTableWithAllDetails(table, tableType, branch, maxim, sequence, description1);
		
		tableMasterListPage.enterDataIntoSearchBar(table);
		
		tableMasterListPage.validateCreatedTableMaster(table);
		
		DriverManager.getWebDriver().switchTo().parentFrame();
			
	}
	
	//Created By Harika on 25/03/2026
	
@Test
	
	public void verifyCreatingFamilyTablewithAllDetails() {
		
		String randomcharacter= webDriverUtility.randomString(1);
		
		int randomnumber= webDriverUtility.random();
		
		
		String table= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 2) + randomcharacter;
		
		String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 18, 1);
		
		String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 6);
		
		String maxim= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 4);
		
		String sequence= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 3)+ randomnumber;
		
		String description1= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 5);
		
		
         webDriverUtility.frameByIndex(3);
		
		
		tableMasterListPage.clickOnAddButton();
		
		tableMasterCreationPage.creationOfTableWithAllDetails(table, tableType, branch, maxim, sequence, description1);
		
		tableMasterListPage.enterDataIntoSearchBar(table);
		
		tableMasterListPage.validateCreatedTableMaster(table);
		
		DriverManager.getWebDriver().switchTo().parentFrame();
			
	}

//Created By Harika on 27/03/2026

@Test
public void editExistingTableMasterRecordModifyandValidate() {
	
	String randomChracter = webDriverUtility.randomString(2);
	
	String table = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 2)+randomChracter;
	String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 1);
	String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 17, 6);
	String table1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 2)+randomChracter;
	
	webDriverUtility.frameByIndex(3);

	tableMasterListPage.clickOnAddButton();
	
	tableMasterCreationPage.creationOfTableWithMandatoryDetails(table, tableType, branch);

	tableMasterListPage.enterDataIntoSearchBar(table);
	
	tableMasterListPage.validateCreatedTableMaster(table);
	
	tableMasterListPage.clickOnEditIcon();
	
	tableMasterCreationPage.clearDataInTableNo();
	
	tableMasterCreationPage.editTableMasterRecord(table1);
	
	tableMasterListPage.enterDataIntoSearchBar(table1);
	
	tableMasterListPage.validateCreatedTableMaster(table1);
	
	DriverManager.getWebDriver().switchTo().parentFrame();
	
	
}

//Created By Harika on 26/03/2026

@Test

public void validateMandatoryErrorMessages() {
	
	
	webDriverUtility.frameByIndex(3);
	
	tableMasterListPage.clickOnAddButton();

	tableMasterCreationPage.clickOnSaveButton();
	
	tableMasterCreationPage.mandatoryErrorMessageValidation();
	
	DriverManager.getWebDriver().switchTo().parentFrame();
	
}

//Created By Harika on 27/03/2026

@Test

public void validateMandatoryerrorForSameTableName() {
	
	String randomChracter = webDriverUtility.randomString(2);
	
	String table = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 2)+randomChracter;
	String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 1);
	String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 17, 6);
	
	
	webDriverUtility.frameByIndex(3);
	
	tableMasterListPage.clickOnAddButton();
	
	tableMasterCreationPage.creationOfTableWithMandatoryDetails(table, tableType, branch);
	
	tableMasterListPage.enterDataIntoSearchBar(table);
	
	tableMasterListPage.validateCreatedTableMaster(table);

	tableMasterListPage.clickOnAddButton();
	
	tableMasterCreationPage.creationOfTableWithMandatoryDetails(table, tableType, branch);
	
	tableMasterCreationPage.mandatoryErrorMessageValidationForSameTableNo();
	
	DriverManager.getWebDriver().switchTo().parentFrame();
}

//Created By Harika on 30/03/2026

@Test

public void verifyDeleteTableMasterRecordandValidate() {
	
String randomChracter = webDriverUtility.randomString(2);
	
	String table = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 2)+randomChracter;
	String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 18, 1);
	String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath, "Table", 17, 6);
	
	
	webDriverUtility.frameByIndex(3);
	
	tableMasterListPage.clickOnAddButton();
	
	tableMasterCreationPage.creationOfTableWithMandatoryDetails(table, tableType, branch);
	
	tableMasterListPage.enterDataIntoSearchBar(table);
	
	tableMasterListPage.validateCreatedTableMaster(table);
	
	tableMasterListPage.clickOnDeleteIcon();
	
	tableMasterListPage.clickOnDelete_Confirm_YesButton();
	
	tableMasterListPage.tableMasterValidationAfterDelete(table, false);	
}
//Created By Harika on 30/03/2026

@Test

public void validateMandatoryerrorForSameSequenceNumber() {
	
	int randomnumber= webDriverUtility.random();
	String randomChracter = webDriverUtility.randomString(2);
	
	String table= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 2) + randomChracter;
	
	String tableType= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 1);
	
	String branch= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 6);
	
	String maxim= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 4);
	
	String sequence= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 3)+ randomnumber;
	
	String description1= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 17, 5);
	
	String table1= eutil.fetchExcelData(IpathConstant.excelFIlepath,"Table", 18, 2) + randomChracter;
	
     webDriverUtility.frameByIndex(3);
	
	
	tableMasterListPage.clickOnAddButton();
	
	tableMasterCreationPage.creationOfTableWithAllDetails(table, tableType, branch, maxim, sequence, description1);
	
	tableMasterListPage.enterDataIntoSearchBar(table);
	
	tableMasterListPage.validateCreatedTableMaster(table);
	
	tableMasterListPage.clickOnAddButton();
	
	tableMasterCreationPage.creationOfTableWithAllDetails(table, tableType, branch, maxim, sequence, description1);
	
    tableMasterCreationPage.mandatoryErrorMessageValidationForSameSequenceNo();
	
	DriverManager.getWebDriver().switchTo().parentFrame();
	
}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		webDriverUtility.defaultFrame();
		refDashboardBackOffice.fn_Verify_Logout_Process();
		
		
	}
	
}
