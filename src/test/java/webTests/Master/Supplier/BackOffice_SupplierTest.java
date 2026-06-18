package webTests.Master.Supplier;

import java.io.File;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Masters.BackOffice_Dashboard;
import JBBackOffice.Masters.BackOffice_Login;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Master.Supplier.BO_SupplierCreationPage;
import webPages.Master.Supplier.BO_SupplierListPage;


//Created By Priyanka Z 11-03-2026
public class BackOffice_SupplierTest extends BaseTest {
	
	BackOffice_Login refLoginBackOffice;
	BackOffice_Dashboard refDashboardBackOffice;
	WebDriverUtility webDriverUtility;
	ExcelFileUtility eutil;
	BO_SupplierListPage bO_SupplierListPage;
	BO_SupplierCreationPage bO_SupplierCreationPage;
	

	@BeforeMethod(alwaysRun = true)
	public void fn_Do_Login_And_Open_Brand_page() {
		bO_SupplierListPage=new BO_SupplierListPage();
		bO_SupplierCreationPage= new BO_SupplierCreationPage();
		webDriverUtility = new WebDriverUtility();
		refLoginBackOffice = new BackOffice_Login();
		refDashboardBackOffice = new BackOffice_Dashboard();
		
		String supplierScreen = PropertyFileUtility.readDataFromJson(
				IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "supplierScreen");
		refDashboardBackOffice.fn_Login_And_Open_Page(supplierScreen);
		eutil = new ExcelFileUtility();

	}
	
	
	//Created By Priyanka Z 11-03-2026
		@Test(priority=0)
		public void verifyElementsOnSupplierListPageTest()
		{
			
			bO_SupplierListPage.Check_Element_Display();
			DriverManager.getWebDriver().switchTo().parentFrame();

		}
		
		
		
		//Created By Priyanka Z 12-03-2026
		@Test(priority=1)
		 public void createSupplierWithMandatoryDetailsAndSearchValidationTest ()
		 {
			 webDriverUtility.frameByIndex(3);
			 bO_SupplierListPage.clickOnSupplierAddIcon();
				String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

				bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
				//bO_SupplierListPage.clearSerachBar();
				bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
				bO_SupplierListPage.clickOnSearchIcon();
				bO_SupplierListPage.validatedCreatedSupplier(suplierName);


		 }
	
	
		//Created By Priyanka Z 12-03-2026
		@Test(priority=2)
		public void supplierMandatoryFieldValidationTest()
		{
			 webDriverUtility.frameByIndex(3);
			 bO_SupplierListPage.clickOnSupplierAddIcon();
			 bO_SupplierCreationPage.clickOnSupplierSaveButton();
			 bO_SupplierCreationPage.supllierNameMandatoryFieldValidation();
			 bO_SupplierCreationPage.clickOnSupplierCloseButton();
			DriverManager.getWebDriver().switchTo().parentFrame();
			
		}
		
		
		//Created By Priyanka Z 12-03-2026
		@Test(priority=3)
		public void VerifySupplierCreationWithNotesTest()
		{				
			String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);
			String noteSubject = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 7, 0);
			String noteContain = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 7, 1);

			 webDriverUtility.frameByIndex(3);
			 bO_SupplierListPage.clickOnSupplierAddIcon();
				bO_SupplierCreationPage.createSupplierWithNotes(suplierName,noteSubject,noteContain);
				bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
				bO_SupplierListPage.clickOnSearchIcon();
				bO_SupplierListPage.validatedCreatedSupplier(suplierName);


		}
		
		
		//Created By Priyanka Z 12-03-2026
				@Test(priority=4)
				public void VerifySupplierCreationWithDocumentsTest()
				{				
					String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);
					String documentFilePath = PropertyFileUtility.readDataFromJson(
							IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "documentFilePath");

					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						bO_SupplierCreationPage.createSupplierWithDocuments(suplierName, documentFilePath);
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);


				}
				
		

				//Created By Priyanka Z 12-03-2026
				@Test(priority=5)
				 public void createSupplierWithAllDetailsAndSearchValidationTest ()
				 {
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 0)+ webDriverUtility.randomString(3);
						String shortName=suplierName+ webDriverUtility.randomString(3);
						String segment = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 2);
						String accountManager=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 3);
						String industry=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 4);
						String priority=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 5);
						String paymentTerms=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 6);
						String creditLimits=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 7);
						String creditDays=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 8);
						String initialOutsatnding=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 9);
						String partyLedger=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 10);
						String phoneNumber=webDriverUtility.generateRandomMobileNumber();
						String alternatePhoneNumber=webDriverUtility.generateRandomMobileNumber();
						String fax=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 13);
						String email=webDriverUtility.generateRandomEmail();
						String alternateEmail=webDriverUtility.generateRandomEmail();
						String website=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 16);
						String remarks=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 17);
						String facebook=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 18);
						String twitter=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 19);
						String linkedI=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 20);
						String country=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 21);
						String state=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 22);
						String city=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 23);
						String area=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 24);
						String zipCode=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 25);
						String StreetName=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 26);
						String doorNo=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 27);
						String address=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 28);
						String regNumber=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 29);
						String licenseNumber=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 30);
						String tinNum=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 31);
						String panNum=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 32);
						String cstNum=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 33);
						String vatNum=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 34);
						String gstinNum=eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 10, 35);
						String documentFilePath = PropertyFileUtility.readDataFromJson(
								IpathConstant.excelFIleFolder + File.separator + "backofficeScreen.json", "documentFilePath");
						String noteSubject = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 7, 0);
						String noteContain = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 7, 1);
						bO_SupplierCreationPage.createSupplierAllDetails(suplierName,shortName,segment,accountManager,industry,priority,paymentTerms,creditLimits,creditDays,
								initialOutsatnding,partyLedger,phoneNumber,alternatePhoneNumber,fax,email,alternateEmail,website,remarks,facebook,twitter,
								linkedI,country,state,city,area,zipCode,StreetName,doorNo,address,regNumber,licenseNumber,tinNum,panNum,cstNum,vatNum,gstinNum,
								documentFilePath,noteSubject,noteContain);						
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);


				 }
				
				
				//Created By Priyanka Z 13-03-2026
				@Test(priority=6)
				public void verifyEditSupplierRecordTest()
				{
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

						bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
						//bO_SupplierListPage.clearSerachBar();
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);
						 webDriverUtility.frameByIndex(3);
							String suplierName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);
                         bO_SupplierListPage.selectFirstRow();
						 bO_SupplierListPage.clickOnEditButton();
						 bO_SupplierCreationPage.editSupplierWithMandatoryDetails(suplierName1);
						 bO_SupplierListPage.clearSearchBar();
						 bO_SupplierListPage.enterDataIntoSearchBar(suplierName1);
							bO_SupplierListPage.clickOnSearchIcon();
							bO_SupplierListPage.validatedCreatedSupplier(suplierName1);
					
				}
				
				
				//Created By Priyanka Z 13-03-2026
				@Test(priority=7)
				public void verifyDeletingNewSupplierRecord()
				{
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

						bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
						//bO_SupplierListPage.clearSerachBar();
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);
						 webDriverUtility.frameByIndex(3);
                         bO_SupplierListPage.selectFirstRow();
                         bO_SupplierListPage.clickOnDeleteButton();
                         bO_SupplierListPage.clickOnYesBtnForDeleteSupplier();
                         bO_SupplierListPage.clearSearchBar();
						 bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						 bO_SupplierListPage.clickOnSearchIcon();
						 bO_SupplierListPage.supplierValidationAfterDelete(suplierName, false);
							DriverManager.getWebDriver().switchTo().parentFrame();
				}
				
				
				//Created By Priyanka Z 13-03-2026
				@Test(priority=8)
				public void verifyDeleteMultipleSupplierRecordsAndValidateErrorMessageTest()
				{
					
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

						bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
						//bO_SupplierListPage.clearSerachBar();
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);
						 webDriverUtility.frameByIndex(3);
                        // bO_SupplierListPage.selectFirstRow();

						 
						 String suplierName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);
						 bO_SupplierListPage.clickOnSupplierAddIcon();
     					bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName1);
                        bO_SupplierListPage.clearSearchBar();
     					bO_SupplierListPage.enterDataIntoSearchBar(suplierName1);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName1);
						 webDriverUtility.frameByIndex(3);
						 
						 
						 String suplierName2 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);
						 bO_SupplierListPage.clickOnSupplierAddIcon();
     					bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName2);
                        bO_SupplierListPage.clearSearchBar();
     					bO_SupplierListPage.enterDataIntoSearchBar(suplierName2);
						bO_SupplierListPage.clickOnSearchIcon();
						//bO_SupplierListPage.validatedCreatedSupplier(suplierName2);
						// webDriverUtility.frameByIndex(3);
                         bO_SupplierListPage.clickOnFirstRowCheckBox();
                         
                       bO_SupplierListPage.clearSearchBar();
					 bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						 bO_SupplierListPage.clickOnSearchIcon();
                         bO_SupplierListPage.clickOnFirstRowCheckBox();
                         
                         bO_SupplierListPage.clearSearchBar();
    					 bO_SupplierListPage.enterDataIntoSearchBar(suplierName1);
    						 bO_SupplierListPage.clickOnSearchIcon();
                             bO_SupplierListPage.clickOnFirstRowCheckBox();
                             bO_SupplierListPage.clearSearchBar();

                         bO_SupplierListPage.clickOnDeleteButton();
                         bO_SupplierListPage.clickOnYesBtnForDeleteSupplier();
                         bO_SupplierListPage.recordSelectionErrorMessage();
					    DriverManager.getWebDriver().switchTo().parentFrame();
					
				}
				
				
				//Created By Priyanka Z 13-03-2026
				@Test(priority=9)
				 public void createSupplierWithExstingOraganizationNameAndSearchValidateErrorMessageTest ()
				 {
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

						bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
						//bO_SupplierListPage.clearSerachBar();
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);
						 webDriverUtility.frameByIndex(3);
						 bO_SupplierListPage.clickOnSupplierAddIcon();
						bO_SupplierCreationPage.enterdataIntoOrganizationField(suplierName);
						bO_SupplierCreationPage.clickOnSupplierSaveButton();
						bO_SupplierCreationPage.supllierOranizationNameALreadyExistErrorMessage();
						bO_SupplierCreationPage.clickOnSupplierCloseButton();
					    DriverManager.getWebDriver().switchTo().parentFrame();

				 }
			
				
				//Created By Priyanka Z 16-03-2026
				@Test(priority=10)
				 public void verifyAccountStatementFunctionality ()
				 {
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

						bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
						//bO_SupplierListPage.clearSerachBar();
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);
						 webDriverUtility.frameByIndex(3);
                         bO_SupplierListPage.selectFirstRow();
                         bO_SupplierListPage.clickOnAccountStatementBtn();
                         String accFromDate="05-Mar-2026";
                         String accToDate="30-Mar-2026";
                        bO_SupplierListPage.selectAccountFromDateAndToDate(accFromDate, accToDate);
                         bO_SupplierListPage.clickOnAccountStatementShowReportBtn();
                         bO_SupplierListPage.clickOnAccountStatementCloseReportBtn();
                         bO_SupplierListPage.clickOnAccountStatementCloseBtn();
                         DriverManager.getWebDriver().switchTo().parentFrame();

				 }
				
				
				//Created By Priyanka Z 16-03-2026
				@Test(priority=11)
				 public void verifyErrorMessageForAccountStatementFunctionality ()
				 {
					 webDriverUtility.frameByIndex(3);
					
                         bO_SupplierListPage.selectFirstRow();
                         bO_SupplierListPage.selectSecondRow();
                         bO_SupplierListPage.clickOnAccountStatementBtn();
                         bO_SupplierListPage.accountStatementErrorMessage();
                         
                         DriverManager.getWebDriver().switchTo().parentFrame();

				 }
				
				
				//Created By Priyanka Z 16-03-2026
				@Test(priority=12)
				public void fn_Verify_Export_Master_Records() {


					bO_SupplierListPage.fn_Export_Master_Records("pdf");
					bO_SupplierListPage.fn_Export_Master_Records("excel all columns");
					bO_SupplierListPage.fn_Export_Master_Records("excel current view");
					bO_SupplierListPage.fn_Export_Master_Records("xml");

				}
				
				

				//Created By Priyanka Z 16-03-2026
				@Test(priority=13)
				public void verifyEditMultipleSupplierRecordsAndValidateErrorMessageTest()
				{
					
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

						bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
						//bO_SupplierListPage.clearSerachBar();
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);
						 webDriverUtility.frameByIndex(3);
                        // bO_SupplierListPage.selectFirstRow();

						 
						 String suplierName1 = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);
						 bO_SupplierListPage.clickOnSupplierAddIcon();
     					bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName1);
                        bO_SupplierListPage.clearSearchBar();
     					bO_SupplierListPage.enterDataIntoSearchBar(suplierName1);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName1);
						 webDriverUtility.frameByIndex(3);
                         bO_SupplierListPage.selectFirstRow();
                         
                       bO_SupplierListPage.clearSearchBar();
					 bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						 bO_SupplierListPage.clickOnSearchIcon();
                         bO_SupplierListPage.clickOnFirstRowCheckBox();
                         bO_SupplierListPage.clickOnEditButton();
                         bO_SupplierListPage.recordSelectionErrorMessage();
					    DriverManager.getWebDriver().switchTo().parentFrame();
					
				}
				
				

				//Created By Priyanka Z 16-03-2026
				@Test(priority=13)
				public void verifySupplierPrintFunctionality()
				{
					
					 webDriverUtility.frameByIndex(3);
					 bO_SupplierListPage.clickOnSupplierAddIcon();
						String suplierName = eutil.fetchExcelData(IpathConstant.excelFIlepath, "Supplier", 1, 1)+ webDriverUtility.randomString(3);

						bO_SupplierCreationPage.createSupplierWithMandatoryDetails(suplierName);
						//bO_SupplierListPage.clearSerachBar();
						bO_SupplierListPage.enterDataIntoSearchBar(suplierName);
						bO_SupplierListPage.clickOnSearchIcon();
						bO_SupplierListPage.validatedCreatedSupplier(suplierName);
						 webDriverUtility.frameByIndex(3);
                        bO_SupplierListPage.selectFirstRow();
                        bO_SupplierListPage.clickOnPrintButton();
					    DriverManager.getWebDriver().switchTo().parentFrame();

						 
						
					
				}
				
				
				
				
				
				
	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application() {
		refDashboardBackOffice.fn_Verify_Logout_Process();
	}

}
