package mobilePages.Settinigs.AppSettings;
 
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
 
public class AppSettingsPage extends WebDriverUtility {
	
	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();
	
	 @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Sales\")")
	 private WebElement sales;
	
	 @AndroidFindBy(xpath= "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/txt_other_payment_modes\"]")
	 private WebElement  otherPaymentModeOption;
	 String OtherPaymentModeOptionText= "Other Payment Modes";
	
	 @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.widget.Switch\").instance(3)")
	  private WebElement  adjustAdvancePaidToggle;
	 @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"cloud.effiasoft.justbillingstd:id/img_back\"]")
	 private WebElement backIcon;
	 
	 
	 @AndroidFindBy(xpath= "//android.widget.TextView[@resource-id='cloud.effiasoft.justbillingstd:id/tabTitle' and @text='CRM']")
	 private WebElement  crmSection;
	 
	 @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/swtch_allow_dept_kot")
	 private WebElement kotByDepartmentToggle;
	 
	 
	 //Created By Priyanka Z on 8-1-2026
	 @AndroidFindBy(xpath="//android.widget.ImageView[@resource-id=\"cloud.effiasoft.justbillingstd:id/imgDisc\"]")private WebElement discountRuleType;
	@AndroidFindBy(xpath="//android.widget.Button[@resource-id=\"cloud.effiasoft.justbillingstd:id/action_discountSelection_save\"]")private WebElement discountRuleTypeSaveIcon;
	@AndroidFindBy(xpath="//android.widget.CheckBox[@resource-id=\"cloud.effiasoft.justbillingstd:id/cb_select_discount\"]")private WebElement disocuntCheckBox;
	    PropertyFileUtility propertyFileUtility = new PropertyFileUtility();
	    String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);
 
	    public AppSettingsPage() {
	        PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	    }
	    
	    
	  //Created By Debasish On 19/02/2026
	    public void clickOnKOTByDepartmentToggle() {
	        try {
	            
	            clickCustom(kotByDepartmentToggle, "kotByDepartmentToggle", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + " kotByDepartmentToggle clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click kotByDepartmentToggle", e);
	            throw e;
	       
	        }
	    }
	    
	    //Created By Debasish On 19/02/2026
	    public void clickOnCRMSection() {
	        try {
	            
	            clickCustom(crmSection, "crmSection", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + " crmSection clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click crmSection", e);
	            throw e;
	        }
	    }
	     
	    
	    
	    
	    
	    
	    public void clickOnSales() {
	        clickCustom(sales, "sales", TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + "successfully clicked sales");
	      //  threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
	    }
 
	
	
	    public void clickOnAppOtherPaymentModes() {
	        try {
	            scrollToElementByText(OtherPaymentModeOptionText, DriverManager.getMobileDriver());
	            BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + "scroll to Other Payment Modes Text");
	            clickCustom(otherPaymentModeOption, "Other Payment Modes", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + " otherPaymentModeOption clicked successfully clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click otherPaymentModeOption", e);
	            throw e;
	        }
	    }
	     
	        
	        
	        
		    public void clickOnAdjustAdvancePaidToggle() {
		        clickCustom(adjustAdvancePaidToggle, "adjustAdvancePaidToggle", TIMEOUT, DriverManager.getMobileDriver());
		        BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + "successfully clicked Adjust Advance Paid Toggle");
		       // threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		    }
		    
 
		   
	        
	        
	        
		    public void clickOnBackIcon() {
				try {
					clickCustom(backIcon, " back icon", TIMEOUT, DriverManager.getMobileDriver());
					BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + CLASS_NAME+"-"+"Supplier back icon clicked successfully");
				} catch (Exception e) {
					try {
						DriverManager.getMobileDriver().navigate().back();
						BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + "back icon clicked successfully using navigate back");
		
					}catch (Exception ex) {
						BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "back icon not clicked", ex.getMessage());
						throw ex;
					}
				}
		    }
		    
		    
		    
		    
			  //Priyanka Z ---->8-1-2026
		    public void clickDiscountRuleType() {
		        clickCustom(discountRuleType, "Discount Rule Type", TIMEOUT, DriverManager.getMobileDriver());
		        BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + "successfully clicked DiscountRuleType");
		      //  threadSleep(propertyFileUtility.getPropertyFileData("threadSleeptime", IpathConstant.propertyFIlepath));
		    }

		    
		    
		    
		  //Priyanka Z ---->8-1-2026
			public void clickOnSearchedRuleType(String ruleTypeName) {
				try {
					scrollToElementByText(ruleTypeName, DriverManager.getMobileDriver());
					waitForElementVisibility(
							DriverManager.getMobileDriver()
									.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + ruleTypeName + "']")),
							TIMEOUT, DriverManager.getMobileDriver());
					WebElement ele = DriverManager.getMobileDriver()
							.findElement(AppiumBy.xpath("//android.widget.TextView[@text='" + ruleTypeName + "']"));
					clickCustom(ele, "rule Type Option", TIMEOUT, DriverManager.getMobileDriver());

				} catch (Exception e) {
					BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter rule Tye=pe name value", e);
					throw e;
				}
			}
		    
			  //Priyanka Z ---->8-1-2026

			   public void clickOnDiscountRuleTypeSaveIcon() {
					try {
						clickCustom(discountRuleTypeSaveIcon, " save icon", TIMEOUT, DriverManager.getMobileDriver());
						BaseTest.getLogger(AppSettingsPage.class).info(CLASS_NAME + "-" + CLASS_NAME+"-"+"save icon clicked successfully");
					}catch (Exception ex) {
							BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "save icon not clicked", ex.getMessage());
							throw ex;
						}
					}
			   
			 
			   
			   //Priyanka Z on 13-1-2026

			   public void clearSelectedDiscountRules() {
				    try {
				        List<WebElement> selectedRules = DriverManager.getMobileDriver()
				                .findElements(AppiumBy.xpath("//android.widget.CheckBox[@checked='true']"));

				        for (WebElement chk : selectedRules) {
				            chk.click();
				        }

				        BaseTest.getLogger(AppSettingsPage.class)
				                .info(CLASS_NAME + "- Existing selected discount rules cleared");

				    } catch (Exception e) {
				        BaseTest.getErrorLogger()
				                .error(CLASS_NAME + "- Failed to clear selected discount rules", e);
				        throw e;
				    }
				}

			    
				  // Created Priyanka Z ---->8-1-2026
			   //Modified PRIYANKA z ----> 13-1-2026
			   public void selectDiscountFromAppSetting(String ruleTypeName)
			   {
			       clickOnSales();
			       clickDiscountRuleType();

			       clearSelectedDiscountRules();     // <-- New
			       clickOnSearchedRuleType(ruleTypeName);     // <-- New

			       clickOnDiscountRuleTypeSaveIcon();
			       clickOnBackIcon();
			   }

		    
		    
		    
		    
		    
		    
		    
		    
}