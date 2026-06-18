package mobileTests.SetUpInventory;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import mobilePages.Dashboard.DashboardPage;
import mobilePages.ProductLibrary.ProductLibrarySearchresultPage;
import mobilePages.ProductLibrary.ProductLibraryWelcomePage;

import mobilePages.Registration.SignInPage;
import mobilePages.SetUpInvetory.SetUpInventoryPage;

import reusableComponents.BaseTest;

public class VerifySetUpInventoryThroughProductLibraryTest extends BaseTest {
	SignInPage sp;
	DashboardPage dp;
	SetUpInventoryPage sip;
	ProductLibraryWelcomePage plwp;
	ProductLibrarySearchresultPage plsrp;
	
	@BeforeMethod
	public void record() {
		srutil.startRecording();
	}
	
	@Test
	public void validateproductAddingthroughProductLibraryTest() {
		sp=new SignInPage();
		
		//Clicked on signin button
		sp.clickOnSignInBtn();
		
		dp=new DashboardPage();
		
		//clicked on menu icon
		dp.clickOnMenu();
		
		//scroll and click on import data feature
		dp.ClickInventorySetup();
		
		sip=new SetUpInventoryPage();
		
		//click on product library radio button
		sip.clickChooseFromourProductLibraryRadioBTN();
		
		plwp=new ProductLibraryWelcomePage();
		
		//search products
		plwp.searchproduct("mid break");
		
		plsrp=new ProductLibrarySearchresultPage();
		
		//click on add product button to add product into review screen
		plsrp.AddProductForReview1();
		
		//click on review product button
		plsrp.clickOnReviewProductBtn();
		plsrp.clickOnCompleteSetup();
		plsrp.clickOnGoToDashboard();
		
	    dp.clickOnMenu();
		dp.signoutJbApp();
		
		
	}
	
	@AfterMethod(alwaysRun = true)
	public void stoprecord() {
		srutil.stopRecording("validateproductAddingthroughProductLibrary");
	}

}
