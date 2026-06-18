package webPages.SalesManagement.ConsumerCustomer;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import reusableComponents.DriverManager;
import reusableComponents.ExcelFileUtility;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class CustomerPage extends WebDriverUtility{
	PropertyFileUtility putil=new PropertyFileUtility();
	ExcelFileUtility eutil=new ExcelFileUtility();
	public CustomerPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	
	/**
	 * This method will fill all necessary customer details and it will click save then close
	 * @param driver
	 * @param CustomerNm
	 * @param phoneNO
	 * @throws IOException 
	 */
	public void newCustomerDetails(String CustomerNm, String phoneNO,String name,String middlename,
			String workphoneNo,String AltPhoneNumber,String AlternateemailId,String AdharNo,
			String panN0,String Area,String pincode,String street,String door,String address) throws IOException {
		//thread();
		//frame_index(driver, "CRM_CustomersB2C");
		
		threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
		frameByIndex( 2);
		WebElement Add_Icon = DriverManager.getWebDriver().findElement(By.xpath("//span[.='Add']"));
		//highlight_Field(driver, Add_Icon);
		Add_Icon.click();
		// WebElement element = driver.findElement(By.id("body_upd_Photo_UploadFile_Browse0"));
		//new WebDriverUtility().uploadFile(IpathConstant.uploadImage, element, driver);
		//driver.findElement(By.id("body_upd_Photo_UploadFile_Browse0")).click();
		//new Java_Utility().file_Upload();
		WebElement customerName = DriverManager.getWebDriver().findElement(By.id("body_txt_FirstName_I"));
		WebElement middleName = DriverManager.getWebDriver().findElement(By.id("body_txt_MiddleName_I"));
		WebElement lastName = DriverManager.getWebDriver().findElement(By.id("body_txt_LastName_I"));//body_txt_Phone_I
		WebElement workphone = DriverManager.getWebDriver().findElement(By.id("body_txt_Phone_I"));
		WebElement altPhoneNo = DriverManager.getWebDriver().findElement(By.id("body_txt_AltPhone_I"));
		WebElement workfax = DriverManager.getWebDriver().findElement(By.id("body_txt_Fax_I"));
		WebElement phoneNumber = DriverManager.getWebDriver().findElement(By.id("body_txt_Mobile_I"));
		WebElement panNumber = DriverManager.getWebDriver().findElement(By.id("body_txt_PAN_I"));
		WebElement adharNumber = DriverManager.getWebDriver().findElement(By.id("body_txt_Aadhaar_I"));
		WebElement email = DriverManager.getWebDriver().findElement(By.id("body_txt_Email_I"));
		WebElement altEmail = DriverManager.getWebDriver().findElement(By.id("body_txt_AltEmail_I"));
		WebElement area = DriverManager.getWebDriver().findElement(By.id("body_txt_Area_I"));
		WebElement zipcode = DriverManager.getWebDriver().findElement(By.id("body_txt_ZipCode_I"));
		WebElement streetName = DriverManager.getWebDriver().findElement(By.id("body_txt_StreetName_I"));
		WebElement doorNo = DriverManager.getWebDriver().findElement(By.id("body_txt_DoorNo_I"));
		WebElement addressEle = DriverManager.getWebDriver().findElement(By.id("body_txt_Address_I"));
		WebElement saveBtn = DriverManager.getWebDriver().findElement(By.id("body_btnSaveImg"));
		
		
			
			threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
			customerName.sendKeys(name);
			middleName.sendKeys(middlename);
			lastName.sendKeys(CustomerNm);
			workphone.sendKeys(workphoneNo);
			altPhoneNo.sendKeys(AltPhoneNumber);
		//	workfax.sendKeys("(123) 456-7890");
			phoneNumber.sendKeys(phoneNO);
			panNumber.sendKeys(panN0);
			//AdharNumber.sendKeys(AdharNo);
			email.sendKeys(CustomerNm+"@gmail.com");
			altEmail.sendKeys(AlternateemailId);
			area.sendKeys(Area);
			zipcode.sendKeys(pincode);
			streetName.sendKeys(street);
			doorNo.sendKeys(door);
			addressEle.sendKeys(address);
		
		
		
		saveBtn.click();
		threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));//body_btnCloseImg
		//WebElement closeBtn = DriverManager.getWebDriver().findElement(By.id("body_btnClose_CD"));
		//closeBtn.click();
		defaultFrame();
	}
	
	/**
	 * This method will validate the created consumer customer
	 * @param driver
	 * @param CustomerNm
	 * @return
	 */
	public String validateCreatedCustomer(String phoneNumber ) {
		threadSleep(putil.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		frameByIndex( 2);
		threadSleep(putil.getPropertyFileData("timeout", IpathConstant.propertyFIlepath));
		String text = DriverManager.getWebDriver().findElement(By.xpath("//div[text()='"+phoneNumber+"']")).getText();
		defaultFrame();
		return text;
	}
	
	public void waitForLoaderToDisappear(WebDriver driver,int timeInSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	    By loaderLocator = By.xpath("//span[contains(text(),'Loading') and contains(@id,'LoadingPanel')]");
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(loaderLocator));
	}

}
