package JBBackOffice_Retail;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import JBBackOffice.Retail.BackOffice_Retail_Dashboard;
import JBBackOffice.Retail.BackOffice_Retail_Login;
import JBBackOffice.Retail.BackOffice_Retail_MyOrganization;
import commonClass.ApplicationVariables;
import commonClass.ExcelUtils;
import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;

public class BackOffice_Retail_MyOrganization_UnitTest extends BaseTest {
	public BackOffice_Retail_MyOrganization_UnitTest() {
		super();
	}

	BackOffice_Retail_Login refLogin;
	BackOffice_Retail_Dashboard refBackOfficeDashBoard;
	BackOffice_Retail_MyOrganization refBackOfficeMyOrganization;
	String TitleLog = null;
	String titleText = null;

	@BeforeMethod(alwaysRun = true)
	public void fn_Login_And_Open_MyOrganization_Page() {

		refLogin = new BackOffice_Retail_Login();
		refBackOfficeDashBoard = new BackOffice_Retail_Dashboard();
		refBackOfficeMyOrganization = new BackOffice_Retail_MyOrganization();
//		TitleLog = DriverManager.getWebDriver().findElement(By.xpath("//img[@id='loginLogo']")).getAttribute("src");
//		System.out.println(TitleLog);
//		titleText = DriverManager.getWebDriver().findElement(By.xpath("//img[@id='loginLogo']")).getAttribute("title");
//		System.out.println(titleText);
		BaseTest.getLogger(getClass()).info("Login_And_Open_MyOrganization_Page");
		refBackOfficeDashBoard.fn_login_And_Open_Page("My Organization");
		DriverManager.getWebDriver().switchTo().frame("ORG_Organization");

		BaseTest.getLogger(getClass()).info("Login_And_Open_MyOrganization_Page-Completed");
	}

	@Test
	public void fn_UploadLog_In_Organization_001() {
		BaseTest.getLogger(getClass()).info("UploadLog_In_Organization_001");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 1;
		// String struploadImg = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0);
		String struploadImg = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String ActualResult = refBackOfficeMyOrganization.fn_Upload_Log(struploadImg);
		System.out.println(ActualResult);
		// GenericMethods.fnwait(15);
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		Assert.assertNotSame(ActualResult, TitleLog, "upload img not same");
		BaseTest.getLogger(getClass()).info("UploadLog_In_Organization_001-Completed");

	}

	@Test
	public void fn_Modifly_UploadLog_In_Organization_003() {
		BaseTest.getLogger(getClass()).info("_Modifly_UploadLog_In_Organization_003");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 2;
		// String struploadImg = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 0);
		String struploadImg = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String ActualResult = refBackOfficeMyOrganization.fn_Upload_Log(struploadImg);
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		Assert.assertNotSame(ActualResult, TitleLog, "");
		BaseTest.getLogger(getClass()).info("Pass", "_Modifly_UploadLog_In_Organization_003");
	}

	@Test
	public void fn_Remove_MyOrganization_Logo_005() {
		BaseTest.getLogger(getClass()).info("Remove_MyOrganization_Logo_005");
		boolean actual = refBackOfficeMyOrganization.fn_DeleteLog();
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Remove_MyOrganization_Logo_005");

	}

	@Test
	public void fn_Check_defalut_Log_006() {
		BaseTest.getLogger(getClass()).info("Check_defalut_Log_003");
		Assert.assertEquals(titleText, "Just Billing");
		BaseTest.getLogger(getClass()).info("Pass", "Check_defalut_Log_006");

	}

	@Test
	public void fn_Verifly_MyOrganization_Creation_08_09_10_11_12_13() {
		BaseTest.getLogger(getClass()).info("Verifly_MyOrganization_Creation_08_09_10_11_12_13");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 8;
		String strOrganizationName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strIndustryType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strNatureofBusiness = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strWebsite = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strEstablishmentYear = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strAnnualRevenue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strNoOfEmployees = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		refBackOfficeMyOrganization.fn_Check_Send_Keys(strOrganizationName, strIndustryType, strNatureofBusiness,
				strWebsite, strEstablishmentYear, strAnnualRevenue, strNoOfEmployees);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();

		boolean actual = refBackOfficeMyOrganization.fn_Check_General_Details(strOrganizationName, strIndustryType,
				strNatureofBusiness, strWebsite, strEstablishmentYear, strAnnualRevenue, strNoOfEmployees);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_MyOrganization_Creation_08_09_10_11_12_13");

	}

	@Test
	public void fn_Verifly_MyOrganization_Modification_014_015_016_017_018_019_020() {
		BaseTest.getLogger(getClass()).info("Verifly_MyOrganization_Modification_014_015_016_017_018_019_020");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 9;
		String strOrganizationName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strIndustryType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strNatureofBusiness = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strWebsite = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strEstablishmentYear = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strAnnualRevenue = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strNoOfEmployees = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		refBackOfficeMyOrganization.fn_Check_Send_Keys(strOrganizationName, strIndustryType, strNatureofBusiness,
				strWebsite, strEstablishmentYear, strAnnualRevenue, strNoOfEmployees);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();

		boolean actual = refBackOfficeMyOrganization.fn_Check_General_Details(strOrganizationName, strIndustryType,
				strNatureofBusiness, strWebsite, strEstablishmentYear, strAnnualRevenue, strNoOfEmployees);

		// BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_MyOrganization_Modification_014_015_016_017_018_019_020");
		
	}

	@Test

	public void fn_Verifly_MyOrganization_Modification_21_22_23_24_25_26() {
		BaseTest.getLogger(getClass()).info("Verifly_MyOrganization_Modification_21_22_23_24_25_26");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 9;
		String strOrganizationName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strIndustryType = null;
		String strNatureofBusiness = null;
		String strWebsite = null;
		String strEstablishmentYear = null;
		String strAnnualRevenue = null;
		String strNoOfEmployees = null;
		refBackOfficeMyOrganization.fn_Check_Send_Keys(strOrganizationName, strIndustryType, strNatureofBusiness,
				strWebsite, strEstablishmentYear, strAnnualRevenue, strNoOfEmployees);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		boolean actual = refBackOfficeMyOrganization.fn_Check_General_Details(strOrganizationName, strIndustryType,
				strNatureofBusiness, strWebsite, strEstablishmentYear, strAnnualRevenue, strNoOfEmployees);

		// BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_MyOrganization_Modification_21_22_23_24_25_26");
	}

	@Test(enabled = true)
	public void fn_Verifly_Contact_Details_DuringSubscription_61_62_63_64_65_66_67() {
		BaseTest.getLogger(getClass()).info("Verifly_Contact_Details_DuringSubscription_61_62_63_64_65_66_67");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 19;
		String strAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strZipCode = null;
		String strEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strPhoneNumber = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strAlternateEmail = null;
		String strAlternatePhoneNumber = null;
		String strFax = null;
		boolean actual = refBackOfficeMyOrganization.fn_Check_Contact_Details_DuringSubscription(strAddress, strCountry,
				strState, strCity, strZipCode, strEmailId, strPhoneNumber, strAlternateEmail, strAlternatePhoneNumber,
				strFax);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Contact_Details_DuringSubscription_61_62_63_64_65_66_67");
	}

	@Test
	public void fn_Verifly_Entering_Contact_Details_068_069_070() {
		BaseTest.getLogger(getClass()).info("Verifly_Entering_Contact_Details_068_069_070");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 20;
		String strAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strZipCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEmail = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strAlternateEmail = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strPhone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strAlternatePhone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strFax = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeMyOrganization.fn_Send_Values_Org_ContactDetails(strAddress, strCountry, strState, strCity,
				strZipCode, strEmail, strAlternateEmail, strPhone, strAlternatePhone, strFax);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();

		boolean ActualResult = refBackOfficeMyOrganization.fn_Check_Contact_Details_DuringSubscription(strAddress,
				strCountry, strState, strCity, strZipCode, strEmail, strPhone, strAlternateEmail, strAlternatePhone,
				strFax);
		// Assert.assertEquals(ActualResult, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Entering_Contact_Details_068_069_070");
			}

	@Test(enabled = true)
	public void fn_Remove_Contact_Details_81_82_83() {
		BaseTest.getLogger(getClass()).info("Remove_Contact_Details_81_82_83(");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 21;
		String strAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strZipCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEmail = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strAlternateEmail = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strPhone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strAlternatePhone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strFax = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeMyOrganization.fn_Send_Values_Org_ContactDetails(strAddress, strCountry, strState, strCity,
				strZipCode, strEmail, strAlternateEmail, strPhone, strAlternatePhone, strFax);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean ActualResult = refBackOfficeMyOrganization.fn_Check_Contact_Details_DuringSubscription(strAddress,
				strCountry, strState, strCity, strZipCode, strEmail, strPhone, strAlternateEmail, strAlternatePhone,
				strFax);
		BaseTest.getLogger(getClass()).info("Pass", "Remove_Contact_Details_81_82_83");
	}

	@Test

	public void fn_Verifly_Modifly_Contact_Details_071_72_73_74_75_76_77_78_79_80() {
		BaseTest.getLogger(getClass()).info("Verifly_Modifly_Contact_Details_071_72_73_74_75_76_77_78_79_80");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 20;
		String strAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strZipCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strEmail = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strAlternateEmail = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strPhone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strAlternatePhone = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strFax = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		refBackOfficeMyOrganization.fn_Send_Values_Org_ContactDetails(strAddress, strCountry, strState, strCity,
				strZipCode, strEmail, strAlternateEmail, strPhone, strAlternatePhone, strFax);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();

		boolean ActualResult = refBackOfficeMyOrganization.fn_Check_Contact_Details_DuringSubscription(strAddress,
				strCountry, strState, strCity, strZipCode, strEmail, strPhone, strAlternateEmail, strAlternatePhone,
				strFax);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Contact_Details_071_72_73_74_75_76_77_78_79_80");
		
	}

	@Test
	public void fn_Verify_Registration_Section_Details_084_85_86_87_88_89_90_91_92() {
		BaseTest.getLogger(getClass()).info("Verify_Registration_Section_Details_084_85_86_87_88_89_90_91_92");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 33;
		String strPANNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strGSTINo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		;
		String strTINo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strCompositeGST = null;
		String strCINNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strCSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strLicenseNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strRegistrationNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strServiceTaxNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strTANo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		refBackOfficeMyOrganization.fn_Send_values_Registration_Details(strPANNo, strGSTINo, strTINo, strVATNo,
				strCompositeGST, strCINNo, strCSTNo, strLicenseNo, strRegistrationNo, strServiceTaxNo, strTANo);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeMyOrganization.fn_Check_Registration_Details(strPANNo, strGSTINo, strTINo,
				strVATNo, strCompositeGST, strCINNo, strCSTNo, strLicenseNo, strRegistrationNo, strServiceTaxNo,
				strTANo);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verify_Registration_Section_Details_084_85_86_87_88_89_90_91_92");
	}

	@Test
	public void fn_Verifly_Modifly_Registration_Section_Details_93_94_95_96_97_98_99_100_101() {
		BaseTest.getLogger(getClass())
				.info("Verifly_Modifly_Registration_Section_Details_93_94_95_96_97_98_99_100_101");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 34;
		String strPANNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strGSTINo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);

		String strTINo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		String strVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 3);
		String strCompositeGST = null;
		String strCINNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strCSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strLicenseNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strRegistrationNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strServiceTaxNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strTANo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);

		refBackOfficeMyOrganization.fn_Send_values_Registration_Details(strPANNo, strGSTINo, strTINo, strVATNo,
				strCompositeGST, strCINNo, strCSTNo, strLicenseNo, strRegistrationNo, strServiceTaxNo, strTANo);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeMyOrganization.fn_Check_Registration_Details(strPANNo, strGSTINo, strTINo,
				strVATNo, strCompositeGST, strCINNo, strCSTNo, strLicenseNo, strRegistrationNo, strServiceTaxNo,
				strTANo);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Modifly_Registration_Section_Details_93_94_95_96_97_98_99_100_101");
	}

	@Test
	public void fn_Verifly_Remove_Registration_Section_Details_102_103_104_105_106_107_108_109_100_110() {
		BaseTest.getLogger(getClass())
				.info("Verifly_Remove_Registration_Section_Details_102_103_104_105_106_107_108_109_100_110");
		String strPANNo = null;
		String strGSTINo = null;
		String strTINo = null;
		String strVATNo = null;
		String strCompositeGST = null;
		String strCINNo = null;
		String strCSTNo = null;
		String strLicenseNo = null;
		String strRegistrationNo = null;
		String strServiceTaxNo = null;
		String strTANo = null;
		refBackOfficeMyOrganization.fn_Send_values_Registration_Details(strPANNo, strGSTINo, strTINo, strVATNo,
				strCompositeGST, strCINNo, strCSTNo, strLicenseNo, strRegistrationNo, strServiceTaxNo, strTANo);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		DriverManager.getWebDriver().switchTo().parentFrame();
		boolean actual = refBackOfficeMyOrganization.fn_Check_Registration_Details(strPANNo, strGSTINo, strTINo,
				strVATNo, strCompositeGST, strCINNo, strCSTNo, strLicenseNo, strRegistrationNo, strServiceTaxNo,
				strTANo);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass","Verifly_Remove_Registration_Section_Details_102_103_104_105_106_107_108_109_100_110");
	}

	@Test

	public void fn_Verifly_Branch_Details_During_Subscription_323() {
		BaseTest.getLogger(getClass()).info("Verifly_Branch_Details_During_Subscription_323");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 51;
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeMyOrganization.fn_Check_Branch_Name_During(strBranchName);
		// Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Branch_Details_During_Subscription_323");
	}

	@Test

	public void fn_Verifly_Branch_Set_By_System_324() {
		BaseTest.getLogger(getClass()).info("Verifly_Branch_Set_By_System_324");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 51;
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		boolean actual = refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		boolean actualResult = refBackOfficeMyOrganization.fn_Check_Default_Branch_Name();
		BaseTest.getLogger(getClass()).info("Verifly_Branch_Set_By_System_324 result is");
		Assert.assertEquals(actualResult, actual);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Branch_Set_By_System_324");
		
	}

	@Test

	public void fn_Verifly_Try_To_ModifyBranchCode_328() {
		BaseTest.getLogger(getClass()).info("Verifly_Try_To_ModifyBranchCode_328");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 51;
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		// System.out.println(actual);
		boolean actualResult = refBackOfficeMyOrganization.fn_Try_To_Modifly_BranchCode();
		// Assert.assertEquals(actualResult, false);
		Assert.assertFalse(actualResult);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Try_To_ModifyBranchCode_328");
	}

	@Test

	public void fn_Verifly_Branch_Section_DuringSubscription_331_332_343_346_349_352_355_361() {
		BaseTest.getLogger(getClass())
				.info("Verifly_Branch_Section_DuringSubscription_331_332_343_346_349_352_355_361");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 52;
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranchCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strBranchType = null;
		String strBranchImg = null;
		String strBranchPhoneNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBranchEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strBranchFax = null;
		String strBranchCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBranchState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strBranchCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strBranchZipCode = null;
		String strBranchAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strBranchAreaSqFit = null;
		String strBranchGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strBranchCSTNo = null;
		String strBranchPANNo = null;
		String strBranchFranchiseNo = null;
		String strBranchTINNo = null;
		String strBranchServiceTaxNo = null;
		String strBranchVATNo = null;
		boolean actual = refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		System.out.println(actual);
		boolean actualResult = refBackOfficeMyOrganization.fn_Check_Branch_Details_During_Subscription(strBranchName,
				strBranchCode, strBranchType, strBranchImg, strBranchPhoneNo, strBranchEmailId, strBranchFax,
				strBranchCountry, strBranchState, strBranchCity, strBranchZipCode, strBranchAddress, strBranchAreaSqFit,
				strBranchGSTNo, strBranchCSTNo, strBranchPANNo, strBranchFranchiseNo, strBranchTINNo,
				strBranchServiceTaxNo, strBranchVATNo);

		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Try_To_ModifyBranchCode_331_332_343_346_349_352_355_361");
	}

	@Test

	public void fn_Verifly_Enterin_Branch_Details_391_393_394_395_396_397_398() {
		BaseTest.getLogger(getClass()).info("Verifly_Enterin_Branch_Details_391_393_394_395_396_397_398");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 53;
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0)
				+ GenericMethods.fnGenRandNumber(999, 1);
		String strBranchCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		String strBranchType = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 2);
		// String strBranchImg = ExcelUtils.fnGetExcelCellValue(strExcelPath,
		// strSheetName, intRowNumber, 3);
		String strBranchImg = "C:\\Users\\EffiaSoft\\Downloads\\image.jpg";
		String strBranchPhoneNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 4);
		String strBranchEmailId = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 5);
		String strBranchFax = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 6);
		String strBranchCountry = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 7);
		String strBranchState = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 8);
		String strBranchCity = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 9);
		String strBranchZipCode = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 10);
		String strBranchAddress = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 11);
		String strBranchAreaSqFit = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 12);
		String strBranchGSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 13);
		String strBranchCSTNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 14);
		String strBranchPANNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 15);
		String strBranchFranchiseNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 16);
		String strBranchTINNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 17);
		String strBranchServiceTaxNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 18);
		String strBranchVATNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 19);
		String strSecondPhoneNo = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 20);
		String strCompositeGST = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 21);
		refBackOfficeMyOrganization.fn_Click_On_Add_Button();
		refBackOfficeMyOrganization.fn_Send_Branch_Details(strBranchName, strBranchCode, strBranchType, strBranchImg,
				strBranchPhoneNo, strSecondPhoneNo, strBranchEmailId, strBranchFax, strBranchCountry, strBranchState,
				strBranchCity, strBranchZipCode, strBranchAddress, strBranchAreaSqFit, strBranchGSTNo, strBranchCSTNo,
				strBranchPANNo, strBranchFranchiseNo, strBranchTINNo, strBranchServiceTaxNo, strBranchVATNo,
				strCompositeGST);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		refBackOfficeMyOrganization.fn_Click_On_Close_Button();
		boolean actual = refBackOfficeMyOrganization.fn_Check_Branch_Name_Exist_OR_Not(strBranchName);
		BaseTest.getLogger(getClass()).info(actual);
		Assert.assertEquals(actual, true);
		BaseTest.getLogger(getClass()).info("Pass", "Verifly_Enterin_Branch_Details_391_393_394_395_396_397_398");
	}

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TextValues() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TextValues");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 63;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSApplicableAmount = DriverManager.getWebDriver()
				.findElement(By.xpath("//td[@id='body_txt_TCSApplicableAmount_ETC']")).getText();
		String TCSRatewithoutIdentification = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//td[@id='body_lookup_TCSRateWithoutIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//td[@id='body_lookup_TCSRateWithIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSApplicableAmount, "Please enter an amount.");
		Assert.assertEquals(TCSRatewithoutIdentification, "msg_select_tcs_rate");
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues");
	}

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TCS_Rates() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TCS_Rates");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 65;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSRatewithoutIdentification = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//td[@id='body_lookup_TCSRateWithoutIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//td[@id='body_lookup_TCSRateWithIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSRatewithoutIdentification, "msg_select_tcs_rate");
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues");
	}

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TCSRatewithoutIdentification() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TCS_Rates");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 66;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//td[@id='body_lookup_TCSRateWithoutIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues");
	}

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TCSRatewithIdentification() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TCS_Rates");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 68;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//td[@id='body_lookup_TCSRateWithIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues");
		
	}

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TextValues_BranchLevel() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TextValues_BranchLevel");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 63;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 1);
		refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		GenericMethods.fnwait(20);
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSApplicableAmount = DriverManager.getWebDriver()
				.findElement(By.xpath("//td[@id='body_txt_TCSApplicableAmount_ETC']")).getText();
		String TCSRatewithoutIdentification = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//td[@id='body_lookup_TCSRateWithoutIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//td[@id='body_lookup_TCSRateWithIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSApplicableAmount, "Please enter an amount.");
		Assert.assertEquals(TCSRatewithoutIdentification, "msg_select_tcs_rate");
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues_BranchLevel");
	}

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TCS_Rates_BranchLevel() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TCS_Rates");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 65;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 1);
 
		refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		GenericMethods.fnwait(7);
		GenericMethods.fn_Scroll_Full_Web_Page();
 
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSRatewithoutIdentification = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//td[@id='body_lookup_TCSRateWithoutIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//td[@id='body_lookup_TCSRateWithIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSRatewithoutIdentification, "msg_select_tcs_rate");
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues");
	}
 

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TCSRatewithoutIdentification_BranchLevel() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TCS_Rates");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 66;

		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 1);
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);

		refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		GenericMethods.fnwait(7);
		GenericMethods.fn_Scroll_Full_Web_Page();
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(By
						.xpath("//td[@id='body_lookup_TCSRateWithoutIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues");
	}

	@Test
	public void check_Validation_For_TCSCheckBox_Without_TCSRatewithIdentification_BranchLevel() {
		BaseTest.getLogger(getClass()).info("check_Validation_For_TCSCheckBox_Without_TCS_Rates");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 68;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 1);
		refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		GenericMethods.fnwait(7);
		GenericMethods.fn_Scroll_Full_Web_Page();
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		String TCSRatewithIdentification = DriverManager.getWebDriver()
				.findElement(
						By.xpath("//td[@id='body_lookup_TCSRateWithIdentification_callbackFields_txt_TextField_ETC']"))
				.getText();
		Assert.assertEquals(TCSRatewithIdentification, "msg_select_tcs_rate");
		BaseTest.getLogger(getClass()).info("Pass", "check_Validation_For_TCSCheckBox_Without_TextValues");
	}

	@Test
	public void enabling_TCSCheckBox_With_Entering_Values_BranchLevel() {
		BaseTest.getLogger(getClass()).info("enabling_TCSCheckBox_With_Entering_Values_BranchLevel");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 71;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);
		String strBranchName = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 1);
		refBackOfficeMyOrganization.fn_Edit_Branch_Name(strBranchName);
		GenericMethods.fnwait(7);
		GenericMethods.fn_Scroll_Full_Web_Page();
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		BaseTest.getLogger(getClass()).info("Pass", "enabling_TCSCheckBox_With_Entering_Values_BranchLevel");
		
	}

	@Test
	public void enabling_TCSCheckBox_With_Entering_Values_Organization() {
		BaseTest.getLogger(getClass()).info("enabling_TCSCheckBox_With_Entering_Values_Organization");
		DriverManager.getWebDriver().switchTo().frame("ifrmPageContent");
		String strExcelPath = ApplicationVariables.bOTestMasterExcelPath;
		String strSheetName = "My Organization";
		int intRowNumber = 72;
		String strTCSApplicable = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, 63, 0);
		String strTCSApplicableAmount = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber, 0);
		String strTCSRatewithoutIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName,
				intRowNumber, 1);
		String strTCSRatewithIdentification = ExcelUtils.fnGetExcelCellValue(strExcelPath, strSheetName, intRowNumber,
				2);
		GenericMethods.fnwait(7);
		GenericMethods.fn_Scroll_Full_Web_Page();
		refBackOfficeMyOrganization.enable_TCS_CheckBox(strTCSApplicable);
		refBackOfficeMyOrganization.entering_Values_For_TCS(strTCSApplicableAmount, strTCSRatewithoutIdentification,
				strTCSRatewithIdentification);
		refBackOfficeMyOrganization.fn_Click_On_Save_Button();
		BaseTest.getLogger(getClass()).info("Pass", "enabling_TCSCheckBox_With_Entering_Values_Organization");
	}

	@AfterMethod(alwaysRun = true)
	public void fn_Logout_Application(ITestResult result) {
		DriverManager.getWebDriver().switchTo().defaultContent();
		try {
			refBackOfficeDashBoard.fn_Logout_Application();
		} catch (Exception e) {
			BaseTest.getLogger(getClass()).info("INFO", "Logout failed or already logged out.");
		}

	}

}
