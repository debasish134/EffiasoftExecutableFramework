package webPages.Master.VariantMasters;

import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import commonClass.GenericMethods;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class VariantMasterCreationPage extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	//Creation of option name
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_efnew_OptionName_I")
	WebElement optName;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_ef0_OptionName_0_I")
	WebElement editOptName;
	@FindBy(xpath = "(//div[@class='dxbButton_MetropolisCustom dxgvCBTR dxbButtonSys dxbTSys'])[1]")
	WebElement optSaveBtn;
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_efnew_DXCBtn3_CD")
	WebElement optcloseBtn;
	
	//Creation of option value
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXPEForm_efnew_OptionValue_I")
	WebElement optValName;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXPEForm_efnew_DXCBtn3_CD")
	WebElement optValSaveBtn;
	@FindBy(id = "body_parentCallbackPanel_splitter_ChildCallbackPanel_PageControlChild_optionGrid_appGrid_DXPEForm_efnew_DXCBtn4_CD")
	WebElement optValCloseBtn;
	
	@FindBy(id = "body_parentCallbackPanel_splitter_ParentGrid_appGrid_DXPEForm_DXEditingErrorItem")
	private WebElement optionnameMandatoryErrorMessage;

	// Created By Deepshikha 24-03-2026
	
	public VariantMasterCreationPage() {
		PageFactory.initElements(DriverManager.getWebDriver(), this);
	}

	// Created By Deepshikha 24-03-2026
	public void enterDataIntoOptionName(String optionName) {
		try {
		waitForElementVisibility(optName, TIMEOUT, DriverManager.getWebDriver());
		GenericMethods.fn_WebElement_Highlight("Web", optName);
		sendKeys(optName, "passingdataintooptionname", optionName, TIMEOUT, DriverManager.getWebDriver());
		BaseTest.getLogger(VariantMasterCreationPage.class).info (CLASS_NAME + "-" + "Successfully entered optionname");
		} catch(Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "- " + "Failed to enter optionname",e);
			throw e;
		}
	}
	
	// Created By Deepshikha 24-03-2026
	public void clickOnSaveButton() {
	    WebDriver driver = DriverManager.getWebDriver();

	    try {
	    	
	        // 🔁 Re-initialize elements to avoid stale reference
	        //PageFactory.initElements(driver, this);

	        waitForElementVisibility(optSaveBtn, TIMEOUT, driver);

	        GenericMethods.fn_WebElement_Highlight("Web", optSaveBtn);

	        clickCustom(optSaveBtn, "clickingonsavebutton", TIMEOUT, driver);

	        BaseTest.getLogger(VariantMasterCreationPage.class)
	                .info(CLASS_NAME + " - Successfully saved optionname");

	    } catch (StaleElementReferenceException e) {

	        // 🔁 Retry once if element becomes stale (common on second run)
	        try {
	            //PageFactory.initElements(driver, this);

	            waitForElementVisibility(optSaveBtn, TIMEOUT, driver);

	            GenericMethods.fn_WebElement_Highlight("Web", optSaveBtn);

	            clickCustom(optSaveBtn, "clickingonsavebutton", TIMEOUT, driver);

	        } catch (Exception ex) {
	            BaseTest.getErrorLogger()
	                    .error(CLASS_NAME + " - Failed to save optionname after retry");
	            throw ex;
	        }

	    } catch (Exception e) {
	        BaseTest.getErrorLogger()
	                .error(CLASS_NAME + " - Failed to save optionname");
	        throw e;
	    }
	
	}
	
	// Created By Deepshikha 27-03-2026
	public void editOptionName(String optionName) {
		try {
			//waitForElementVisibility(optName, TIMEOUT, DriverManager.getWebDriver());
			GenericMethods.fn_WebElement_Highlight("Web", editOptName);
			clearCustom(editOptName, "clearingoptionname", TIMEOUT, DriverManager.getWebDriver());
			sendKeys(editOptName, "passingdataintooptionname", optionName, TIMEOUT, DriverManager.getWebDriver());
			BaseTest.getLogger(VariantMasterCreationPage.class).info (CLASS_NAME + "-" + "Successfully entered optionname");
			} catch(Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "- " + "Failed to enter optionname",e);
				throw e;
			}
	}
	
	}