package mobilePages.Transaction.Inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import mobilePages.Transaction.Expenses.ExpensesListPage;
import mobilePages.Transaction.Invoices.InvoiceBillingPage;
import mobilePages.Transaction.Invoices.InvoiceCompletedPage;
import mobilePages.Transaction.Purchases.PurchaseBillingPage;
import reusableComponents.BaseTest;
import reusableComponents.DriverManager;
import reusableComponents.IpathConstant;
import reusableComponents.PropertyFileUtility;
import reusableComponents.WebDriverUtility;

public class InventoryAdjustmentBillingScreen extends WebDriverUtility {

	String CLASS_NAME = Thread.currentThread().getStackTrace()[1].getClassName();

	@AndroidFindBy(xpath = "//android.widget.Spinner[@content-desc='Adjustments']/child::android.widget.RelativeLayout[@resource-id='cloud.effiasoft.justbillingstd:id/rootView']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeButton")
	private WebElement adjustmentTypeDropdown;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")	
	private WebElement atateSearchIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/search_box")	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Type here to search']")
	private WebElement adjustmentTypeSearchBar;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbPositive")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='forward white']")
	private WebElement okBtn;

	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/fbNegative")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsCloseDark\"]")
	private WebElement cancelBtn;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsCloseDark\"]")
	private WebElement noBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgBack")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsBackDark\"]")
	private WebElement backIocn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/imgSearch")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsDarkSearch\"]")
	private WebElement searchIocn;
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/etSearchView")
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Search product by name/code']")
	private WebElement searchBar;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsCloseDark\"]")
	private WebElement clearSearchBar;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/text_price_billing_items")
	private WebElement productStock;
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='cloud.effiasoft.justbillingstd:id/ll_plus']/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeApplication[@name=\"JustBilling\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther[3]/XCUIElementTypeButton")
	private WebElement plusBtn;
	
	@AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='cloud.effiasoft.justbillingstd:id/ll_minus']/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeApplication[@name=\"JustBilling\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther[1]/XCUIElementTypeButton")
	private WebElement minusBtn;
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Apply']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Apply\"]")
	private WebElement applyHeader;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btnApply")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"forward white\"])[2]")
	private WebElement applyButton;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add_batch_or_serial")
	private WebElement addBatchOrSerialBTN;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add_batch_or_serial")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='ADD BATCH']")
	private WebElement addBatchBTN;  
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/action_add_batch_or_serial")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"ADD SERIAL\"]")
	private WebElement addSerialBTN;  

	
	
	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Batch No']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Batch No']")
	private WebElement batchNoHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_batch_no']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=\" \"]")
	private WebElement batchNoTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Lot Size']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Lot Size\"]")
	private WebElement lotSizeHeader;
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_lot_size']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeCell/XCUIElementTypeTextField[1]")
	private WebElement lotSizeTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Serial No']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"title-label\" and @label=\"Serial No\"]")
	private WebElement serialNoHeader;
	
	
	@AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='cloud.effiasoft.justbillingstd:id/edt_serial_no']")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value=' ']")
	private WebElement serialNoTextField;

	@AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']")
	@iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"SAVE\"])[2]")
	private WebElement saveHeader;
	@AndroidFindBy(xpath = "//android.widget.LinearLayout[@resource-id='cloud.effiasoft.justbillingstd:id/btn_save']/android.widget.FrameLayout")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='iconsForwardWhite']")
	private WebElement saveBTN;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsPerformanceWhite\"]")
	private WebElement saveBtnForSerialProduct;

	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Return\"]")
	private WebElement returnKeypadBtn;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_proceed_to_cart")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
	private WebElement checkoutBTN;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/llCheckOut")
	private WebElement proceedBTN;
	
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"iconsForwardWhite\"]")
	private WebElement nextAdjustment;

	
	
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/tvStockInHand")
	@iOSXCUITFindBy(xpath="	//XCUIElementTypeStaticText[starts-with(@name, 'Stock in Hand:')]")
	private WebElement stockInhand;

	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/btn_proceed_to_cart")
	@iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"forward white\"]")
    private WebElement proceedBtn;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/text_price_billing_items")
	  private WebElement soh;
	
	@AndroidFindBy(id = "cloud.effiasoft.justbillingstd:id/text_price_billing_items")
    private WebElement stockOnHandText;
	
	
	

	public InventoryAdjustmentBillingScreen() {
		PageFactory.initElements(new AppiumFieldDecorator(DriverManager.getMobileDriver()), this);
	}

	String TIMEOUT = new PropertyFileUtility().getPropertyFileData("timeout", IpathConstant.propertyFIlepath);

	public void clickOnCancelButton() throws Exception {
        try {
            clickCustom(cancelBtn, "Cancel button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InventoryAdjustmentBillingScreen.class).info(CLASS_NAME + "-" + "Cancel button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Cancel button", e.getMessage());
            throw e;
        }
    }

	public void clickOnNoButton() throws Exception {
        try {
            clickCustom(noBtn, "No button", TIMEOUT, DriverManager.getMobileDriver());
            BaseTest.getLogger(InventoryAdjustmentBillingScreen.class).info(CLASS_NAME + "-" + "Cancel button clicked successfully");
        } catch (Exception e) {
            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Cancel button", e.getMessage());
            throw e;
        }
    }
	
	public void clickAdjustmentTypeDropdown() {
		try {
			clickCustom(adjustmentTypeDropdown, "AdjustmentTypeDropdown", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + " AdjustmentTypeDropdown clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AdjustmentTypeDropdown ",
					e);
			throw e;
		}
	}

	
	public void clickOnNextAdjustment() {
		try {
			clickCustom(nextAdjustment, "nextAdjustment", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + " nextAdjustment clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click nextAdjustment ",
					e);
			throw e;
		}
	}

	public void enterAdjustmentTypeOptionIntoSearchField(String AdjustmentType) {
		try {
			sendKeys(adjustmentTypeSearchBar, "searchbar", AdjustmentType, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + "AdjustmentType value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter AdjustmentType ", e);
			throw e;
		}
	}

	public void selectDropdownOption(String AdjustmentType,String platform) {
		
		
		if(platform.equalsIgnoreCase("android")) {
			try {
			By productLocator = By.xpath("//android.widget.TextView[@text='"+ AdjustmentType +"']");
			
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "State", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + "State Selected from the dropdown successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to select state '" + AdjustmentType + "' from the dropdown", e);
			throw e;
		}
	}
		else {
		try {
			By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ AdjustmentType +"']");
		
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "State", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + "State Selected from the dropdown successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger()
					.error(CLASS_NAME + "-" + "Failed to select state '" + AdjustmentType + "' from the dropdown", e);
			throw e;

		}
		}
	}

	
	public void clickPopupOKBtn() {
		try {
			clickCustom(okBtn, "OkBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + " OkBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click OkBtn ", e);
			throw e;
		}
	}
	
	public void clickPopupcancelBtn() {
		try {
			clickCustom(cancelBtn, "CancelBtn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + " CancelBtn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click CancelBtn ", e);
			throw e;
		}
	}

	/*public void clickOnProductSearchIcon() {
		try {
			clickCustom(searchIocn, "searchIocn", timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(className + "-" + "searchIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "failed to click searchIocn", e);
		}
	}

	public void enterDataProductSearchiconField(String productName) {
		try {
			sendKeys(searchbar, "searchbar", productName, timeout, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(className + "-" + "productName value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "failed to enter productName ", e);
		}
	}*/
	
	public String getStonkOnHandTxt() {
	    try {
	    	
	    	
	        String invoiceText = stockInhand.getText();
	        
	        System.out.println("totall number of stock" +invoiceText);

	        // Remove "Invoice# " prefix if present
	        //Stock in Hand : 2
	        String cleanedInvoice = invoiceText.replace("Stock in Hand: ", "").trim();

	        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"Invoice number fetched successfully: " + cleanedInvoice);
	        return cleanedInvoice;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice number fetching failed", e);
	        return null;
	    }
	}
	
	
	public void clickOnProductSearchIcon() {
	    try {
	        clickCustom(searchIocn, "searchIcon", TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(InventoryAdjustmentBillingScreen.class).info(CLASS_NAME + "-" +"searchIcon clicked successfully");
	        // Wait for the search bar to be visible after the click
	        waitForElementVisibility(searchBar, TIMEOUT, DriverManager.getMobileDriver());
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME + "-" +"Failed to click searchIcon: " + e);
	        throw e;
	    }
	}
	 
	
	
	public void enterDataProductSearchiconField(String productName) {
	    try {
	        
	        sendKeys(searchBar, "searchbar", productName, TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"productName value entered successfully");
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to enter productName: " + e);
	        throw e;
	    }
	}
	
	
	
	public void clearSearchBar() {
	    try {
	    	
	        clickCustom(clearSearchBar, "clearSearchbar", TIMEOUT, DriverManager.getMobileDriver());
	        BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"productName value entered successfully");
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Failed to enter productName: " + e);
	        throw e;
	    }
	}
	
	
	
	
	
	
	
	

/*	public String fetchProductStock() {
		try {
			String invoiceText = getAttributeValue(productStock, DriverManager.getMobileDriver(), timeout, "text");

			// Remove "Invoice# " prefix if present
			String cleanedInvoice = invoiceText.replace("Stock in Hand : ", "").trim();

			BaseTest.getLogger(InvoiceCompletedPage.class)
					.info(className + "-" + "Invoice number fetched successfully: " + cleanedInvoice);
			return cleanedInvoice;
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(className + "-" + "Invoice number fetching failed", e);
			return null;
		}
	}*/
	
	public String fetchProductStock(String PlatformType) {
	    int maxRetries = 3;
	    int retryCount = 0;
	    
	    if(PlatformType.equalsIgnoreCase("android")) {
	    	
//	    	  try {
//	              String stockText = getAttributeValue(productStock, DriverManager.getMobileDriver(), timeout, "text");
//	              String cleanedStock = stockText.replace("Stock in Hand : ", "").trim();
//	              BaseTest.getLogger(InventoryAdjustmentBillingScreen.class).info("Product stock fetched successfully: " + cleanedStock);
//	              return cleanedStock;
//	          } catch (Exception e) {
//	              BaseTest.getErrorLogger().error("Failed to fetch product stock", e.getMessage());
//	              throw e;
//	          }
	    	
	    	
	    	
	    	 while (retryCount < maxRetries) {
	 	        try {
	 	        	
	 		        WebElement dynamicSearchbar =DriverManager.getMobileDriver().findElement(By.id("cloud.effiasoft.justbillingstd:id/text_price_billing_items"));
	 		
	 			        waitForElementVisibility(dynamicSearchbar, TIMEOUT, DriverManager.getMobileDriver());

	 	            // Fetch text from the productStock element
	 	            String invoiceText = dynamicSearchbar.getText();

	 	            // Clean the fetched text
	 	            String cleanedInvoice = invoiceText.replace("Stock in Hand:", "").trim();

	 	            BaseTest.getLogger(InvoiceCompletedPage.class)
	 	                    .info(CLASS_NAME + " - Invoice number fetched successfully: " + cleanedInvoice);
	 	            return cleanedInvoice;

	 	        } catch (org.openqa.selenium.StaleElementReferenceException staleEx) {
	 	            retryCount++;
	 	            BaseTest.getLogger(InvoiceCompletedPage.class)
	 	                    .warn(CLASS_NAME + " - StaleElementReferenceException occurred, retrying " + retryCount + "/" + maxRetries);
	 	            try {
	 	                Thread.sleep(1000); // Small wait before retrying
	 	            } catch (InterruptedException ie) {
	 	                Thread.currentThread().interrupt();
	 	            }
	 	        } catch (Exception e) {
	 	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed", e);
	 	            return null;
	 	        }
	    	
	    	
	    }
	    	 BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed after retries due to stale element");
	 	    return null;
	    }
	    
	    
	    else {

	    while (retryCount < maxRetries) {
	        try {
	        	
		        WebElement dynamicSearchbar =DriverManager.getMobileDriver().findElement(By.xpath("//XCUIElementTypeStaticText[starts-with(@name, 'Stock in Hand:')]"));
		
			        waitForElementVisibility(dynamicSearchbar, TIMEOUT, DriverManager.getMobileDriver());

	            // Fetch text from the productStock element
	            String invoiceText = dynamicSearchbar.getText();

	            // Clean the fetched text
	            String cleanedInvoice = invoiceText.replace("Stock in Hand:", "").trim();

	            BaseTest.getLogger(InvoiceCompletedPage.class)
	                    .info(CLASS_NAME + " - Invoice number fetched successfully: " + cleanedInvoice);
	            return cleanedInvoice;

	        } catch (org.openqa.selenium.StaleElementReferenceException staleEx) {
	            retryCount++;
	            BaseTest.getLogger(InvoiceCompletedPage.class)
	                    .warn(CLASS_NAME + " - StaleElementReferenceException occurred, retrying " + retryCount + "/" + maxRetries);
	            try {
	                Thread.sleep(1000); // Small wait before retrying
	            } catch (InterruptedException ie) {
	                Thread.currentThread().interrupt();
	            }
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed", e);
	            return null;
	        }
	    }

	    BaseTest.getErrorLogger().error(CLASS_NAME + " - Invoice number fetching failed after retries due to stale element");
	    return null;
	}
	}


	
	
	
	public void clickOnBackIcon() {
		try {
			clickCustom(backIocn, "backIocn", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InventoryAdjustmentBillingScreen.class)
					.info(CLASS_NAME + "-" + "backIocn clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click backIocn", e);
			throw e;
		}
	}

	public void addProductIntoCart(String productName,String platform) {
		
		if(platform.equalsIgnoreCase("android")) {
			try {
				By productLocator = By.xpath("//android.widget.TextView[@text='"+ productName +"']");
				
				waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
						DriverManager.getMobileDriver());
				WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
				clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
				BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product added into cart successfully");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + productName + "' to cart", e);
				throw e;

			}
		}
		else {
		try {
			By productLocator = By.xpath("//XCUIElementTypeStaticText[@name='"+ productName +"']");
			
			waitForElementVisibility(DriverManager.getMobileDriver().findElement(productLocator), TIMEOUT,
					DriverManager.getMobileDriver());
			WebElement ele = DriverManager.getMobileDriver().findElement(productLocator);
			clickCustom(ele, "product", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(InvoiceBillingPage.class).info(CLASS_NAME + "-" + "product added into cart successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to add product '" + productName + "' to cart", e);
			throw e;

		}
	}
	}

	public void clickOnPlusIconToIncreaseProductInModifyScreen() {
		try {
			clickCustom(plusBtn, "plusBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "plusBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click plusBtn icon", e);
			throw e;
		}
	}
	
	public void clickOnMinusIconToIncreaseProductInModifyScreen() {
		try {
			clickCustom(minusBtn, "MinusBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "MinusBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click MinusBtn icon", e);
			throw e;
		}
	}

public void applyHeaderValidation(String platform) {
	if(platform.equalsIgnoreCase("android"))
	{
		
		try {
			String categorynametext=getAttributeValue(applyHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Apply");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"Apply name validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Apply name validation fail",e);
			throw e;
		}
	}
	else
	{try {
		String categorynametext=getAttributeValue(applyHeader, DriverManager.getMobileDriver(), TIMEOUT, "name");
		Assert.assertEquals(categorynametext, "Apply");
		BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"Apply name validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Apply name validation fail",e);
		throw e;
	}}
		
	}



public void clickOnApplyicon() {
	try {
		clickCustom(applyButton, "ApplyBTN", TIMEOUT, DriverManager.getMobileDriver());
		BaseTest.getLogger(ExpensesListPage.class).info(CLASS_NAME+"-"+"ApplyBTN clicked successfully");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"failed to click ApplyBTN",e);
		throw e;
	}
}

	public void clickOnAddbatchicon() {
		try {
			clickCustom(addBatchBTN, "AddBatchOrSerialBTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + "AddBatchOrSerialBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AddBatchOrSerialBTN", e);
			throw e;
		}
	}
	
	public void clickOnAddSerialicon() {
		try {
			clickCustom(addSerialBTN, "Add Serial BTN", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(ExpensesListPage.class)
					.info(CLASS_NAME + "-" + " AddSerialBTN clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click AddBatchOrSerialBTN", e);
			throw e;
		}
	}

public void batchNoHeaderHeaderValidation(String platform) {
	
	if(platform.equalsIgnoreCase("android"))
	{
		
		try {
			String categorynametext=getAttributeValue(batchNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Batch No");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"BatchNoHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"BatchNoHeader validation fail",e);
			throw e;
		}
	}
	else {try {
		String categorynametext=getAttributeValue(batchNoHeader, DriverManager.getMobileDriver(), TIMEOUT, "label");
		Assert.assertEquals(categorynametext, "Batch No");
		BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME+"-"+"BatchNoHeader validation successful");
	} catch (Exception e) {
		BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"BatchNoHeader validation fail",e);
		throw e;
	}
   }
  }
		
	
	public void enterDataIntoLotSizeField(String lotSize) {
		try {
			
			
			sendKeys(lotSizeTextField, "lotSize", lotSize, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "lotSize value entered successful");
			//clickOnReturnButtonOnKeypad();

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter lotSize ", e);
			throw e;
		}
	}

	public void lotSizeHeaderHeaderValidation(String platform) {
		if(platform.equalsIgnoreCase("androoid"))
		{

		try {
			String categorynametext = getAttributeValue(lotSizeHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Lot Size");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "BatchNoHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "BatchNoHeader validation fail", e);
			throw e;
		}
		}
		else
		{try {
			String categorynametext = getAttributeValue(lotSizeHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"name");
			Assert.assertEquals(categorynametext, "Lot Size");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "BatchNoHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "BatchNoHeader validation fail", e);
			throw e;
		}
			
			
		}

	}

	public void enterDataIntoBatchNoField(String batchNo) {
		try {
			sendKeys(batchNoTextField, "searchbar", batchNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "batchNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter batchNo ", e);
			throw e;
		}
	}

	public void serialNoHeaderHeaderValidation(String platfrom) {
		if(platfrom.equalsIgnoreCase("android"))
		{

		try {
			
			String categorynametext = getAttributeValue(serialNoHeader, DriverManager.getMobileDriver(), TIMEOUT,
					"text");
			Assert.assertEquals(categorynametext, "Serial No");
			BaseTest.getLogger(PurchaseBillingPage.class)
					.info(CLASS_NAME + "-" + "SerialNoHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "SerialNoHeader validation fail", e);
			throw e;
		}
		}
		else {
			
			try {
				
				String SerialnameText = getAttributeValue(serialNoHeader, DriverManager.getMobileDriver(), TIMEOUT,
						"label");
				Assert.assertEquals(SerialnameText, "Serial No");
				BaseTest.getLogger(PurchaseBillingPage.class)
						.info(CLASS_NAME + "-" + "SerialNoHeader validation successful");
			} catch (Exception e) {
				BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "SerialNoHeader validation fail", e);
				throw e;
			}
		}

	}

	public void enterDataIntoSerialNoField(String SerialNo) {
		try {
			sendKeys(serialNoTextField, "serialNo", SerialNo, TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "SerialNo value entered successful");

		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to enter SerialNo ", e);
			throw e;
		}
	}

	public void SaveBtnHeaderValidation() {

		try {
			String categorynametext = getAttributeValue(saveHeader, DriverManager.getMobileDriver(), TIMEOUT, "text");
			Assert.assertEquals(categorynametext, "Save");
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "BatchNoHeader validation successful");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "BatchNoHeader validation fail", e);
			throw e;
		}

	}

	public void clickOnSaveIconToAddStockToBatch() {
		try {
			
			//clickOnReturnButtonOnKeypad();

			clickCustom(saveBTN, "SaveBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "SaveBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click SaveBTN icon", e);
			throw e;
		}
	}
	
	public void clickOnSaveIconToAddStockToSerial() {
		try {
			

			clickCustom(saveBtnForSerialProduct, "SaveBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class).info(CLASS_NAME + "-" + "SaveBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click SaveBTN icon", e);
			throw e;
		}
	}
	public void clickOnReturnButtonOnKeypad() {
		try {
			clickCustom(returnKeypadBtn, "returnKeypadBtn  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class)
					.info(CLASS_NAME + "-" + "returnKeypadBtn icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click returnKeypadBtn icon", e);
			throw e;
		}
	}
	

	public void clickOnProductCheckoutIcon() {
		try {
			clickCustom(checkoutBTN, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class)
					.info(CLASS_NAME + "-" + "checkoutBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click checkoutBTN icon", e);
			throw e;
		}
	}
	
	
	
	public void clickOnProceedIcon() {
		try {
			clickCustom(proceedBTN, "checkoutBTN  icon", TIMEOUT, DriverManager.getMobileDriver());
			BaseTest.getLogger(PurchaseBillingPage.class)
					.info(CLASS_NAME + "-" + "checkoutBTN icon clicked successfully");
		} catch (Exception e) {
			BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "failed to click checkoutBTN icon", e);
			throw e;
		}
	}
	
	
	public String fetchSOHNumber() {
	    try {
	    	
	    	
	        String invoiceText = stockInhand.getText();
	        
	        System.out.println("totall number of stock" +invoiceText);

	        // Remove "Invoice# " prefix if present
	        //Stock in Hand : 2
	        String cleanedInvoice = invoiceText.replace("Stock in Hand : ", "").trim();

	        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"Invoice number fetched successfully: " + cleanedInvoice);
	        return cleanedInvoice;
	    } catch (Exception e) {
	        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice number fetching failed", e);
	        return null;
	    }
	    
	}
	
	
	  public void clickOnProceedButton() throws Exception {
	        try {
	            clickCustom(proceedBtn, "Proceed button", TIMEOUT, DriverManager.getMobileDriver());
	            BaseTest.getLogger(InventoryAdjustmentBillingScreen.class).info(CLASS_NAME + "-" + "Proceed button clicked successfully");
	        } catch (Exception e) {
	            BaseTest.getErrorLogger().error(CLASS_NAME + "-" + "Failed to click Proceed button", e.getMessage());
	            throw e;
	        }
	    }
	  
	  public String getSOH() throws Exception {
		  try {
		    	
		    	
		        String invoiceText = stockInhand.getText();
		        
		        System.out.println("totall number of stock" +invoiceText);

		        // Remove "Invoice# " prefix if present
		        //Stock in Hand : 2
		        String cleanedInvoice = invoiceText.replace("Stock in Hand: ", "").trim();

		        BaseTest.getLogger(InvoiceCompletedPage.class).info(CLASS_NAME+"-"+"Invoice number fetched successfully: " + cleanedInvoice);
		        return cleanedInvoice;
		    } catch (Exception e) {
		        BaseTest.getErrorLogger().error(CLASS_NAME+"-"+"Invoice number fetching failed", e);
		        return null;
		    }
	    }

	public void selectAdjustmentTypeFromPopup(String AdjustmentType) {
		clickAdjustmentTypeDropdown();
		enterAdjustmentTypeOptionIntoSearchField(AdjustmentType);
		selectDropdownOption(AdjustmentType,BaseTest.platformType);
		clickPopupOKBtn();
	}

}
