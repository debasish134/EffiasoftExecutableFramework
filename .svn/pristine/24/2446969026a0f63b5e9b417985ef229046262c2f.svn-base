package mobilePages.Transaction.DeliveryOrders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.pagefactory.AndroidBy;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Master.Customers.CustomerCreationPage;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;
import webPages.Home.Master.ProductManagement.Products.ProductCreationPage;

public class DeliveryOrdersPage extends WebDriverUtility {
	String className = Thread.currentThread().getStackTrace()[1].getClassName();


	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Return\"]")
    private WebElement returnBtn;

	
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_dispatch") 
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"DISPATCH\"]")
    private WebElement dispatchBtn;
    
    
    //Priyanka zingoni 20-1-2026
    @AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")
    private WebElement yesBtnOndispatchPopUp;

    
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"‎‏‎‎‎‎‎‏‎‏‏‏‎‎‎‎‎‎‏‎‎‏‎‎‎‎‏‏‏‏‏‏‏‏‏‏‎‏‎‎‎‏‏‎‏‎‎‎‏‏‎‎‎‏‏‏‏‎‏‎‎‎‎‏‏‎‏‏‎‏‎‎‏‎‎‏‎‎‎‎‎‎‏‎‏‎‎‎‎‏‏‏‎‎‎‎‎Navigate up‎‏‎‎‏‎\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
    private WebElement backIcon;
    
    @AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Delivery Person']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[5]/XCUIElementTypeOther/XCUIElementTypeButton")
    private WebElement deliveryPerson;
    
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/search_box']") 
    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\"Type here to search\"]")
    private WebElement deliveryPersonSearchBar;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
    private WebElement saveButton;
    
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
    private WebElement saveButtonOnDispaatchDetails;
    
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvMsg\"]")
    private WebElement warningMsg;
    
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Just Billing\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
    private WebElement okButton;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/txt_bill_number") private WebElement invoiceNumber;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_add")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsAddWhite\"]")
    private WebElement addIcon;
    
    
    @AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/btn_add_batch_serial\")")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"POS BatchSerial\"]")
    private WebElement BatchAndSerialIocn;
    
    
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_selected_quantity']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField")
    private WebElement BatchQuantityTextField;
    
    
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']") private WebElement SaveHeader;
    
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/btn_save']/android.widget.FrameLayout")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
    private WebElement SaveBTN;
    
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive") private WebElement BatchAndSerialpopupSaveIocn;
    @AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/chk_serial_number")
    private WebElement serialNoRadioBtn;
    
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"trialCheckbox unchecked\"]")
private WebElement radioBtnStockOutPage;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"trialCheckbox unchecked\" and @visible=\"true\"]")
	private WebElement radioBtnStockOutPageForHomeDelivery;
	
	
	//Priyanka Z
	//23-12-2025
	@AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"cloud.effiasoft.justbillingstd:id/tvTitle\"]")
private	WebElement SearchedAgent;
	
	
	//Priyanka Z 12-2-2026
	
@AndroidFindBy(uiAutomator = "new UiSelector().resourceId(\"cloud.effiasoft.justbillingstd:id/btnReadyDelivery\").instance(0)")
private WebElement readyToDeliverButton;
@AndroidFindBy(id="cloud.effiasoft.justbillingstd:id/fbPositive")
private WebElement yesBtnOnReadyToDeliverPopUp;

    
    
    public DeliveryOrdersPage() {
        PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
    }

    String timeout = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

    public void clickOnBackIcon(String platform) throws Exception {
    	if(platform.equalsIgnoreCase("android"))
    	{
        try {
            waitForElementVisibility(backIcon, timeout, DriverManager.getMobileDriver());
            clickCustom(backIcon, "Back Button", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Back button clicked successfully");
        } catch (Exception e) {
        	try {
				DriverManager.getMobileDriver().navigate().back();
				BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "back icon clicked successfully using navigate back");

			}catch (Exception ex) {
				BaseTest.getErrorLogger().error(className + "-" + "back icon not clicked", ex.getMessage());
				throw ex;
			} 
          }
    	}
    	else {
    		
    		try {
                clickCustom(backIcon, "Back Button", timeout, DriverManager.getMobileDriver());
                BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Back button clicked successfully");
            } catch (Exception ex) {
    				BaseTest.getErrorLogger().error(className + "-" + "back icon not clicked", ex.getMessage());
    				throw ex;
         }
    	}  	
       }
    
    
    
    
    
    public void clickOnReturnButton() {
        try {
            clickCustom(returnBtn, "returnBtn", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "returnBtn dropdown clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click returnBtn ", e);
            throw e;
        }
    }

    public void clickOnDispatchButton() throws Exception {
        try {
            clickCustom(dispatchBtn, "Dispatch Button", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Dispatch button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click Dispatch Icon", e);
            throw e;
        }
    }

    
    //Priyanka zingoni 20-1-2026
    public void ClickOnYesButtonOnDispatchPopUp() throws Exception {
        try {
            clickCustom(yesBtnOndispatchPopUp, "Yes Button on Dispatch Pop up", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Yes Button on Dispatch Pop upclicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click Yes Button on Dispatch Pop up", e);
            throw e;
        }
    }
    
    public void clickOnOrder(String orderNumber, String Platform) throws Exception {
    	if (Platform.equalsIgnoreCase("android"))
    	{
    		try {
    			String uiScroll =
    				    "new UiScrollable(new UiSelector().scrollable(true))" +
    				    ".scrollIntoView(new UiSelector().text(\"" + orderNumber + "\"))";

    				WebElement orderElement =
    				        DriverManager.getMobileDriver().findElement(
    				                AppiumBy.androidUIAutomator(uiScroll)
    				        );

    				clickCustom(orderElement, "searched order", timeout, DriverManager.getMobileDriver());

    		    BaseTest.getLogger(CustomerCreationPage.class)
    		            .info(className + "- Searched order " + orderNumber + " clicked successfully");

    		} catch (Exception e) {
    		    BaseTest.getErrorLogger()
    		            .error(className + "- Failed to click on searched order '" + orderNumber + "'", e);
    		    throw e;
    		}

    		
    	}
    	
    	
    	else {
        try {
            By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ orderNumber +"']");
            waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), timeout, DriverManager.getMobileDriver());
            WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
            clickCustom(ele, "searched order", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(CustomerCreationPage.class).info(className + "-" + "Searched order " + orderNumber + " clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click on searched order '" + orderNumber + "'", e);
            throw e;
        }
    	}
    }

    
    
    
    public void clickOnDeliveryPerson() throws Exception {
        try {
            clickCustom(deliveryPerson, "DeliveryPerson", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "DeliveryPerson dropdown clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click DeliveryPerson dropdown", e);
            throw e;
        }
    }

    public void enterDataAgentSearchiconField(String agentName) throws Exception {
        try {
            waitForElementVisibility(deliveryPersonSearchBar, timeout, DriverManager.getMobileDriver());
            sendKeys(deliveryPersonSearchBar, "searchbar", agentName, timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Agent name entered successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to enter agent name", e);
            throw e;
        }
    }

    public void selectAgentFromList(String agentName, String platform) throws Exception {
    	if(platform.equalsIgnoreCase("android"))
    	{
        try {
            By customerLocator = By.xpath("//android.widget.TextView[@text='" + agentName + "']");
            waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), timeout, DriverManager.getMobileDriver());
            WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
            clickCustom(ele, "searched agent", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(CustomerCreationPage.class).info(className + "-" + "Searched agent " + agentName + " clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click on searched agent '" + agentName + "'", e);
            throw e;
        }
    	}
    	else
    	{ try {
            By customerLocator = By.xpath("//XCUIElementTypeStaticText[@name='" + agentName + "']");
            waitForElementVisibility(DriverManager.getMobileDriver().findElement(customerLocator), timeout, DriverManager.getMobileDriver());
            WebElement ele = DriverManager.getMobileDriver().findElement(customerLocator);
            clickCustom(ele, "searched agent", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(CustomerCreationPage.class).info(className + "-" + "Searched agent " + agentName + " clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click on searched agent '" + agentName + "'", e);
            throw e;
        }
    		
    	}
    }
    
    
   
    //priyanka Z 23-12-2025
    public void clickOnSearchedAgnrt() {
		try {
			clickCustom(SearchedAgent, "searchedValue", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(ProductCreationPage.class).info(className+"-"+"product category searchedValue clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className+"-"+"failed to category click searchedValue",e);
			throw e;
		}
	}
    
   

    public void clickOnSaveBtn() throws Exception {
        try {
            clickCustom(saveButton, "save button", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Save button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click save button", e);
            throw e;
        }
    }
    
    public void clickOnSaveBtnOnDispaatchDetails() throws Exception {
        try {
            clickCustom(saveButtonOnDispaatchDetails, "save button", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Save button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click save button", e);
            throw e;
        }
    }
    
    
    

    public void clickOnOkBtn() throws Exception {
        try {
            clickCustom(okButton, "ok button", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "OK button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click OK button", e);
            throw e;
        }
    }

    public void clickOnAddIcon() throws Exception {
        try {
            clickCustom(addIcon, "add icon", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Add icon clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click add icon", e);
            throw e;
        }
    }

    public void validateMsg(String orderNo, String platform) {
    	if(platform.equalsIgnoreCase("android"))
    	{
        try {
            String warTxt = getAttributeValue(warningMsg, DriverManager.getMobileDriver(), timeout, "text");
            Assert.assertTrue(warTxt.contains(orderNo));
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Order number matched in warning message");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to match order number", e);
            throw e;
        }
    	}
    	
    	else
    	{try {
    		
    		WebElement warningMsg=DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[@name='Please add stock for this product(s) in order(s) "+orderNo+"']"));
            String warTxt = getAttributeValue(warningMsg, DriverManager.getMobileDriver(), timeout, "name");
            Assert.assertTrue(warTxt.contains(orderNo));
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Order number matched in warning message");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to match order number", e);
            throw e;
        }
    		
    		
    	}
    }

    public void clickOnSerialRadioBtn() throws Exception {
        try {
            clickCustom(serialNoRadioBtn, "serialNoRadioBtn", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "SerialNoRadioBtn clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click serialNoRadioBtn", e);
            throw e;
        }
    }
    public void clickOnRadioBtnStockOutPage() {
		try {
			clickCustom(radioBtnStockOutPage, "RadioBtn", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class).info(className + "-" + "serialNoRadioBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "failed to click RadioBtn", e);
			throw e;
		}
	}
    
    public void clickOnRadioBtnStockOutPageForHomeDelivery() {
  		try {
  			clickCustom(radioBtnStockOutPageForHomeDelivery, "RadioBtn", timeout, DriverManager.getMobileDriver());
  			BaseTest.getLogger(ExpensesListPage.class).info(className + "-" + "serialNoRadioBtn clicked successfully");
  		} catch (Exception e) {
  			BaseTest.getErrorLogger().error(className + "-" + "failed to click RadioBtn", e);
  			throw e;
  		}
  	}
      
    
    
    
    
    
    
    public String fetchInvoiceNumber(String platfrom) {
    	if(platfrom.equalsIgnoreCase("android"))
    	{
        try {
            String invoiceText = getAttributeValue(invoiceNumber, DriverManager.getMobileDriver(), timeout, "text");
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Invoice number fetched successfully: " + invoiceText);
            return invoiceText;
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Invoice number fetching failed", e);
            return null;
        }
    	}else {
    		 try {
    		        // Locate the element whose name starts with "Purchase#"
    		        WebElement Estimationtext =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'INV')]"));

    		        // Get the name attribute (e.g. "Purchase# PUR/B1/1/24")
    		        String invoiceText = Estimationtext.getText();
    		        BaseTest.getLogger(InvoiceCompletedPage.class).info(className + " - Purchase number fetched successfully: " + invoiceText);

    		        return invoiceText;

    		    } catch (Exception e) {
    		        BaseTest.getErrorLogger().error(className + " - Invoice number fetching failed", e);
    		        return null;
    		    }	
		}
    }
    
    
    
    
    

    public void clickOnBatchAndSerialicon() throws Exception {
        try {
            clickCustom(BatchAndSerialIocn, "BatchAndSerialIocn", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "BatchAndSerial icon clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click BatchAndSerial icon", e);
            throw e;
        }
    }

    public void enterDataIntoSelectedQuantityField(String quantity) throws Exception {
        try {
            sendKeys(BatchQuantityTextField, "BatchQuantityTextField", quantity, timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Quantity value entered successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to enter quantity", e);
            throw e;
        }
    }

    public void SaveBtnHeaderValidation() {
        try {
            String categorynametext = getAttributeValue(SaveHeader, DriverManager.getMobileDriver(), timeout, "text");
            Assert.assertEquals(categorynametext, "Save");
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Save header validation successful");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Save header validation failed", e);
            throw e;
        }
    }

    public void clickOnSaveIconToAddStockToBatch() throws Exception {
        try {
            clickCustom(SaveBTN, "SaveBTN", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Save icon clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click Save icon", e);
            throw e;
        }
    }

    public void clickOnSaveIconInBatchAndSerialPopup() throws Exception {
        try {
            clickCustom(BatchAndSerialpopupSaveIocn, "BatchAndSerialpopupSaveIocn", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "BatchAndSerialpopupSaveIocn clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click BatchAndSerialpopupSaveIocn", e);
            throw e;
        }
    }

    public void orderDispatch(String orderNo, String agent) throws Exception {
        try {
            clickOnOrder(orderNo, BaseTest.platform);
            clickOnDispatchButton();
            clickOnDeliveryPerson();
            enterDataAgentSearchiconField(agent);
            selectAgentFromList(agent, BaseTest.platform);
            clickOnSaveBtn();
            clickOnAddIcon();
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Order dispatch failed for orderNo: " + orderNo + ", agent: " + agent, e);
            throw e;
        }
    }
    
    
    
    
    
    //Priyanka Z 12-2-2026
    public void clickOnReadyToDeliverBtn() throws Exception {
        try {
            clickCustom(readyToDeliverButton, "Ready To Deliver Button", timeout, DriverManager.getMobileDriver());
            BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Ready To Deliver Button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(className + "-" + "Failed to click Ready To Deliver Button", e);
            throw e;
        }
    }
        
        
        //Priyanka Z 12-2-2026
        public void clickOnYesBtnOnReadyToDeliver() throws Exception {
            try {
                clickCustom(yesBtnOnReadyToDeliverPopUp, "Yes button of Ready To Deliver ", timeout, DriverManager.getMobileDriver());
                BaseTest.getLogger(DeliveryOrdersPage.class).info(className + "-" + "Yes button  clicked successfully");
            } catch (Exception e) {
                BaseTest.getErrorLogger().error(className + "-" + "Failed to click Yes Button", e);
                throw e;
            }
    }

    
    
    
    
    
    
    
}
